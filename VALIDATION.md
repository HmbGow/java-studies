# Validation

Validated on 2026-12-07, macOS ARM64.

## Actual results

- .NET SDKs available: 10.0.300 and 11.0.100; build invoked the default installed SDK, targeting net10.0.
- Java runtime/compiler: 21.0.13.1.
- Both complete projects compiled successfully.
- `python3 verify.py --skip-http` passed **43 exact scenario transcripts per language: 86 runnable implementations**.
- Listing, short numeric selection, and invalid-selection exit code were checked for each runner.
- The shell helper was additionally exercised with `./run.sh both 30`.
- HTTP lesson 38 compiled, but runtime execution was blocked by the environment's prohibition on local socket binding. It is not claimed runtime-verified. Run `python3 verify.py` on a machine that permits loopback listeners to include both HTTP implementations.

The verifier checks output against the catalog, including intentionally different generic-type, stream-reuse, and scheduling-model output. Concurrency examples assert deterministic final invariants rather than relying on timing benchmarks.

## Limits

PowerShell and optional Maven packaging were not executed here. The canonical build uses dotnet and javac, with no external package dependencies. Exercises and the capstone are proposed work, not part of the implemented/tested scenario set. The in-memory transaction and idempotency examples do not validate database or distributed guarantees.
