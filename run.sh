#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")"
language="${1:-}"
selection="${2:-list}"
if [[ $# -gt 2 ]]; then echo "Usage: ./run.sh {csharp|java|both} [list|all|number|full-id]" >&2; exit 2; fi
run_csharp() {
  dotnet build CSharpExamples/CSharpExamples.csproj --nologo --verbosity quiet --disable-build-servers >&2
  dotnet CSharpExamples/bin/Debug/net10.0/CSharpExamples.dll "$selection"
}
run_java() {
  mkdir -p JavaExamples/target/classes
  javac --release 21 -encoding UTF-8 -d JavaExamples/target/classes JavaExamples/src/main/java/comparison/*.java
  java -cp JavaExamples/target/classes comparison.Main "$selection"
}
case "$language" in
  csharp) run_csharp ;;
  java) run_java ;;
  both) run_csharp; run_java ;;
  *) echo "Usage: ./run.sh {csharp|java|both} [list|all|number|full-id]" >&2; exit 2 ;;
esac
