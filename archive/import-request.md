# One-time legacy history import request

- Import Status: PENDING
- Source repository: TenzoNkz/Logos-S10-App
- Source ref: main (resolve live SHA at import time)
- Destination repository: TenzoNkz/Logos-FrostLink-X-NewRepo
- Exact prefix: archive/legacy/Logos-S10-App/
- Method: non-squashed git subtree; preserve all commits and namespaced tags
- LFS: fetch, verify and transfer every referenced object
- Secret scan: pinned gitleaks across reachable Git history and LFS payloads
- Proof required: source main is an ancestor; archive tree equals source main tree; commit/tag/LFS counts recorded
- Never snapshot, squash, rewrite or mutate the legacy source.
