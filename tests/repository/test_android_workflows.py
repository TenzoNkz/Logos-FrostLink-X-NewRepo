from __future__ import annotations

import re
import unittest
from pathlib import Path


ROOT = Path(__file__).resolve().parents[2]


class AndroidWorkflowContractTests(unittest.TestCase):
    def _read(self, relative: str) -> str:
        return (ROOT / relative).read_text(encoding="utf-8")

    def test_source_validation_does_not_dispatch_or_require_legacy_history(self):
        workflow = self._read(".github/workflows/android-validation.yml")
        self.assertNotIn("actions: write", workflow)
        self.assertNotIn("gh workflow run import-legacy-history.yml", workflow)
        self.assertNotIn("Dispatch history compatibility preflight", workflow)
        self.assertNotIn(".github/workflows/import-legacy-history.yml", workflow)

    def test_debug_apk_starts_only_from_successful_main_source_validation_event(self):
        workflow = self._read(".github/workflows/android-debug-apk.yml")
        self.assertIn("workflow_run:", workflow)
        self.assertIn('workflows: ["FrostLink X — Android Source Validation"]', workflow)
        self.assertIn("branches: [main]", workflow)
        self.assertIn("types: [completed]", workflow)
        self.assertIn("github.event.workflow_run.conclusion == 'success'", workflow)
        self.assertIn("github.event.workflow_run.head_branch == 'main'", workflow)
        self.assertIn("github.event.workflow_run.head_sha", workflow)
        self.assertNotIn("workflow_dispatch:", workflow)
        self.assertNotIn("inputs.source_sha", workflow)

    def test_debug_requires_exact_successful_documentation_validation_on_same_sha(self):
        workflow = self._read(".github/workflows/android-debug-apk.yml")
        self.assertIn("documentation-validation.yml/runs", workflow)
        self.assertIn(".head_sha, .head_branch, .event, .id", workflow)
        self.assertIn("$1 == source_sha && $2 == \"main\" && $3 == \"push\"", workflow)
        self.assertIn("awk -F", workflow)
        self.assertIn('.conclusion == "success"', workflow)
        self.assertIn("sleep 30", workflow)
        self.assertIn("seq 1 20", workflow)
        self.assertIn("DOC_RUN", workflow)
        self.assertIn("DOC_JOB", workflow)
        self.assertIn("Documentation Validation run/job/result", workflow)

    def test_debug_workflow_filters_sha_and_artifact_names_without_unsupported_gh_api_flags(self):
        workflow = self._read(".github/workflows/android-debug-apk.yml")
        self.assertEqual(3, workflow.count(" | @tsv"))
        self.assertEqual(3, workflow.count("awk -F"))
        self.assertIn('-v source_sha="$SOURCE_SHA"', workflow)
        self.assertIn('-v artifact_name="$ARTIFACT_NAME"', workflow)
        self.assertIn('$1 == source_sha && $2 == "main" && $3 == "push"', workflow)
        self.assertIn('$1 == artifact_name { print $2; exit }', workflow)
        self.assertNotIn("--arg sha", workflow)
        self.assertNotIn("--arg name", workflow)

    def test_debug_waits_for_one_exact_ready_task_with_source_and_docs_provenance(self):
        workflow = self._read(".github/workflows/android-debug-apk.yml")
        self.assertIn("seq 1 30", workflow)
        self.assertIn("sleep 30", workflow)
        self.assertIn("READY_FOR_BUILD_COMMAND", workflow)
        self.assertIn("Exact source SHA", workflow)
        self.assertIn("Exact source tree SHA", workflow)
        self.assertIn("Source Validation run/job/result", workflow)
        self.assertIn("Documentation Validation run/job/result", workflow)
        self.assertIn("git merge-base --is-ancestor", workflow)

    def test_duplicate_source_events_do_not_create_duplicate_apk_artifacts(self):
        workflow = self._read(".github/workflows/android-debug-apk.yml")
        self.assertIn("frostlink-debug-apk-", workflow)
        self.assertIn("github.event.workflow_run.head_sha", workflow)
        self.assertIn("actions/artifacts?per_page=100", workflow)
        self.assertIn("refusing a duplicate build", workflow)

    def test_debug_artifact_checks_identity_count_size_hash_and_round_trip(self):
        workflow = self._read(".github/workflows/android-debug-apk.yml")
        self.assertIn("com.horizon.logoss10ultra.debug", workflow)
        self.assertIn("grep -c .", workflow)
        self.assertIn("sha256sum", workflow)
        self.assertIn('cmp "$APK_PATH" "$DOWNLOADED"', workflow)
        self.assertIn("retention-days: 7", workflow)

    def test_all_direct_actions_remain_pinned_to_full_commit_shas(self):
        for relative in (
            ".github/workflows/android-validation.yml",
            ".github/workflows/android-debug-apk.yml",
            ".github/workflows/documentation-validation.yml",
        ):
            workflow = self._read(relative)
            for action in re.findall(r"(?m)^\s+uses:\s*([^\s]+)", workflow):
                self.assertRegex(action, r"^[^@]+@[0-9a-f]{40}$", f"{relative}: {action}")

    def test_history_request_remains_owner_decision_and_no_import_action_is_enabled(self):
        request = self._read("archive/import-request.md")
        workflow = self._read(".github/workflows/android-validation.yml")
        debug = self._read(".github/workflows/android-debug-apk.yml")
        self.assertIn("- Import Status: WAITING_OWNER_DECISION", request)
        self.assertIn("No import, snapshot, squash, history rewrite or legacy repository mutation is authorized", request)
        self.assertNotIn("Import Status: VERIFIED", debug)
        self.assertNotIn("import-legacy-history.yml", workflow)


    def test_emulator_readiness_and_boot_have_finite_deadlines_and_cleanup(self):
        workflow = self._read(".github/workflows/android-validation.yml")
        self.assertIn("timeout --signal=TERM --kill-after=10s 300s adb wait-for-device", workflow)
        self.assertIn("boot_deadline=$((SECONDS + 600))", workflow)
        self.assertIn("Capture emulator and Compose instrumentation diagnostics on failure", workflow)
        self.assertIn("Stop emulator and ADB", workflow)
        self.assertIn("if: always()", workflow)
        self.assertIn("adb kill-server", workflow)

    def test_avd_creation_uses_explicit_home_and_verifies_metadata(self):
        workflow = self._read(".github/workflows/android-validation.yml")
        self.assertIn("sudo chown \"$(id -u):$(id -g)\" /dev/kvm", workflow)
        self.assertIn("test -r /dev/kvm && test -w /dev/kvm", workflow)
        self.assertIn("-accel on -avd frostlink-api36", workflow)
        self.assertIn('avd_home="$HOME/.android/avd"', workflow)
        self.assertIn('export ANDROID_AVD_HOME="$avd_home"', workflow)
        self.assertIn('--path "$avd_path"', workflow)
        self.assertIn('test -s "$avd_home/frostlink-api36.ini"', workflow)
        self.assertIn('test -s "$avd_path/config.ini"', workflow)
        self.assertIn('timeout 10s "$ANDROID_HOME/emulator/emulator" -list-avds', workflow)
        self.assertIn('export ANDROID_SDK_HOME="$HOME/.android"', workflow)

    def test_every_adb_boot_diagnostic_and_cleanup_call_is_bounded(self):
        workflow = self._read(".github/workflows/android-validation.yml")
        self.assertIn("timeout --signal=TERM --kill-after=2s 8s adb shell getprop sys.boot_completed", workflow)
        self.assertIn("timeout 10s adb devices -l", workflow)
        self.assertIn("timeout 20s adb -s emulator-5554 logcat -d -t 6000", workflow)
        self.assertIn("timeout 10s cat /tmp/frostlink-emulator.log", workflow)
        self.assertIn("timeout 10s adb kill-server", workflow)

    def test_compose_failure_collects_and_uploads_results_after_instrumentation(self):
        workflow = self._read(".github/workflows/android-validation.yml")
        instrumentation = workflow.index("Run Compose instrumentation tests")
        diagnostics = workflow.index("Capture emulator and Compose instrumentation diagnostics on failure")
        upload = workflow.index("Upload Compose instrumentation reports")
        cleanup = workflow.index("Stop emulator and ADB")
        self.assertLess(instrumentation, diagnostics)
        self.assertLess(diagnostics, upload)
        self.assertLess(upload, cleanup)
        self.assertIn("app/build/outputs/androidTest-results/connected", workflow)
        self.assertIn("app/build/reports/androidTests/connected", workflow)
        self.assertIn("FAILED TEST:", workflow)
        self.assertIn("actions/upload-artifact@ea165f8d65b6e75b540449e92b4886f43607fa02", workflow)

    def test_local_simulator_remains_offline_and_debug_identity_is_separate(self):
        readme = self._read("README.md")
        manifest = self._read("app/src/main/AndroidManifest.xml")
        app_gradle = self._read("app/build.gradle.kts")
        self.assertIn("local-only simulator", readme)
        self.assertIn("SIM °C", readme)
        self.assertIn("SIM W", readme)
        self.assertNotIn("android.permission.INTERNET", manifest)
        self.assertNotIn("android.permission.BLUETOOTH", manifest)
        self.assertIn('applicationIdSuffix = ".debug"', app_gradle)
        self.assertNotIn("signingConfig", app_gradle)


    def test_stable_androidx_pins_match_the_supported_toolchain(self):
        catalog = self._read("gradle/libs.versions.toml")
        wrapper = self._read("gradle/wrapper/gradle-wrapper.properties")
        for expected in (
            'coreKtx = "1.20.0"',
            'activityCompose = "1.13.1"',
            'agp = "9.4.1"',
            'kotlin = "2.5.0"',
            'composeBom = "2026.12.00"',
        ):
            with self.subTest(expected=expected):
                self.assertIn(expected, catalog)
        self.assertNotIn("lifecycle =", catalog)
        self.assertNotIn("coroutines =", catalog)
        self.assertIn("gradle-9.8.1-bin.zip", wrapper)
        self.assertIn(
            "distributionSha256Sum=dce76f55f8e251a3a1f130eb120f30b3d271de2b76c9b0729d316b5a1b6dc01f",
            wrapper,
        )

    def test_debug_ready_gate_targets_the_new_dependency_refresh_task(self):
        workflow = self._read(".github/workflows/android-debug-apk.yml")
        checkpoint = self._read("brain/operations/CHAT_TRANSFER.md")
        self.assertIn(
            'marker = "### BUILD_APP_TASK — LOGOS-FROSTLINK-ANDROID-DEBUG-004"',
            workflow,
        )
        self.assertNotIn("LOGOS-FROSTLINK-ANDROID-DEBUG-001", workflow)
        self.assertIn(
            "### BUILD_APP_TASK — LOGOS-FROSTLINK-ANDROID-DEBUG-004",
            checkpoint,
        )
        self.assertIn(
            "Status: BLOCKED — AWAITING SAME-SHA DOCUMENTATION AND ANDROID SOURCE VALIDATION.",
            checkpoint,
        )
        self.assertIn("WRITE_SCOPE: NONE", checkpoint)

    def test_debug_documentation_job_lookup_is_pipefail_safe(self):
        workflow = self._read(".github/workflows/android-debug-apk.yml")
        doc_job_lookup = next(
            line for line in workflow.splitlines()
            if line.strip().startswith("DOC_JOB=")
        )
        self.assertIn('[.jobs[] | select(.name == "validate" and .conclusion == "success") | .id][0] // empty', doc_job_lookup)
        self.assertNotIn("| head -n1", doc_job_lookup)

    def test_debug_artifact_readiness_is_bounded_and_downloads_by_exact_id(self):
        workflow = self._read(".github/workflows/android-debug-apk.yml")
        upload = workflow.index("- name: Upload one Debug APK")
        readiness = workflow.index("- name: Wait for uploaded artifact visibility")
        download = workflow.index("- name: Download and verify artifact round trip")
        self.assertLess(upload, readiness)
        self.assertLess(readiness, download)
        self.assertIn("seq 1 20", workflow)
        self.assertIn("sleep 5", workflow)
        self.assertIn("EXPECTED_ARTIFACT_ID: ${{ steps.upload.outputs.artifact-id }}", workflow)
        self.assertIn("EXPECTED_RUN_ID: ${{ github.run_id }}", workflow)
        self.assertIn(".workflow_run.id", workflow)
        self.assertIn("artifact-ids: ${{ steps.upload.outputs.artifact-id }}", workflow)
        self.assertIn("expired", workflow)
        self.assertIn("artifact_id", workflow)


if __name__ == "__main__":
    unittest.main()
