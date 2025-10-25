# Balanced Trees

A compact portfolio of balanced search tree implementations and a minimal benchmark harness, extracted and cleaned from a thesis project. The code is dependency‑free Java and runnable from the command line or any IDE.

## What’s inside

- Red-Black Tree (`redblack`)
  - Insert, delete, search, in-order print
  - Rotations and color-fix logic to maintain balancing
- Splay Tree (`splay`)
  - Insert, delete, find/search, in-order print
  - Zig/Zig-Zig/Zig-Zag splaying and rotations
- Zip Tree (`zip`)
  - Randomized-rank BST (treap-like) with zip/unzip operations
  - Insert, delete, search, in-order print
- ZipZip Tree (`zipzip`)
  - Dual-rank randomized BST variant (research/experimental)
  - Insert, delete, search, in-order print
- Demo entrypoint (`main.App`)
  - Builds small example trees and prints traversals
- Micro-benchmark harness (`bench.BenchApp`)
  - Compares insertion, search, and deletion across trees for various sizes and key orders

## Folder layout

- `src/`
  - `main/` — simple demo entrypoint (`main.App`)
  - `bench/` — micro-benchmark runner (`bench.BenchApp`)
  - `redblack/` — Red-Black Tree implementation
  - `splay/` — Splay Tree implementation
  - `zip/` — Zip Tree implementation
  - `zipzip/` — ZipZip Tree implementation
- `assets/`
  - `plots/` — result plots (PNG) suitable for README/screenshots
  - `papers/` — reference PDFs cited in the thesis context

## Requirements

- Java JDK 8+ (no external libraries)

## Build & run

Windows PowerShell:

```powershell
# from repo root
$files = Get-ChildItem -Recurse src -Filter *.java | % FullName
javac -d out $files

# Run the simple demo
java -cp out main.App

# Run the micro-benchmarks
java -cp out bench.BenchApp
```

macOS/Linux (bash):

```bash
# from repo root
javac -d out $(find src -name "*.java")

# Run the simple demo
java -cp out main.App

# Run the micro-benchmarks
java -cp out bench.BenchApp
```

## Assets

- Plots: see `assets/plots/` for PNGs that visualize operation costs (e.g., insert/search/delete). These are illustrative; reproduce with `bench.BenchApp` and external plotting tools if desired.
- Papers: key references are included for convenience:
  - `assets/papers/zip-trees.pdf`
  - `assets/papers/zip-zip-trees.pdf`

## Notes

- These implementations prioritize clarity and educational value over micro-optimizations.
- The benchmark harness provides coarse timing; use a proper framework (e.g., JMH) for rigorous evaluation.

## Contributing

Suggestions and improvements are welcome (style cleanups, clearer docs, additional tests/examples).

## License

MIT — see `LICENSE`.
