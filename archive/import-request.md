# One-time legacy history import request

- Import Status: BLOCKED
- Source repository: TenzoNkz/Logos-S10-App
- Legacy main commit-ID length: 40 characters; Git SHA-1 object format.
- Successor repository: TenzoNkz/Logos-FrostLink-X-NewRepo
- Successor main object format: Git SHA-256; 64-character object IDs.
- Blocker: Git rejects direct fetch between these object formats with a mismatched-algorithms error, reproduced locally.
- Required acceptance: non-squashed source main commit is an ancestor of the successor commit graph and imported subtree tree is identical. These checks cannot be met with the current object-format pair.
- No subtree import, snapshot, squash, history rewrite or legacy repository mutation was performed.
- Resolution requires a separately owner-authorized preservation design compatible with both object formats.
