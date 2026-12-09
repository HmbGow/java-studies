#!/usr/bin/env python3
"""Compile both projects; verify every complete transcript against the catalog.
No Python dependencies. Run from any directory with Python 3.9+.
"""
import json, subprocess, sys, argparse
parser = argparse.ArgumentParser()
parser.add_argument("--skip-http", action="store_true", help="Explicitly skip loopback HTTP where socket binding is forbidden")
options = parser.parse_args()
from pathlib import Path
ROOT = Path(__file__).resolve().parent
catalog = json.loads((ROOT / "catalog.json").read_text())
def execute(command, timeout=120):
    process = subprocess.run(command, cwd=ROOT, text=True, capture_output=True, timeout=timeout)
    if process.returncode:
        print(process.stdout, end=""); print(process.stderr, end="", file=sys.stderr)
        raise SystemExit(f"Command failed ({process.returncode}): {command}")
    return process.stdout
execute(["dotnet", "build", "CSharpExamples/CSharpExamples.csproj", "--nologo", "--verbosity", "quiet", "--disable-build-servers"])
classes = ROOT / "JavaExamples/target/classes"
classes.mkdir(parents=True, exist_ok=True)
sources = sorted(str(p) for p in (ROOT / "JavaExamples/src/main/java/comparison").glob("*.java"))
execute(["javac", "--release", "21", "-encoding", "UTF-8", "-d", str(classes), *sources])
commands = {
    "CSharp": ["dotnet", "CSharpExamples/bin/Debug/net10.0/CSharpExamples.dll"],
    "Java": ["java", "-cp", str(classes), "comparison.Main"],
}
for language, command in commands.items():
    checked = 0
    for item in catalog:
        if options.skip_http and item["id"] == "38-http":
            print(f"SKIP {language}: 38-http (explicit --skip-http)")
            continue
        expected = ["=== " + item["id"] + " ===", *item["expected" + language]]
        actual = execute(command + [item["id"]], timeout=15).splitlines()
        if actual != expected:
            import difflib
            print("".join(difflib.unified_diff([x+"\n" for x in expected], [x+"\n" for x in actual], fromfile="expected", tofile=language)))
            raise SystemExit(1)
        checked += 1
    listing = execute(command + ["list"]).splitlines()
    assert len(listing) == len(catalog), (language, "catalog/list mismatch")
    individual = execute(command + ["1"]).splitlines()
    assert individual == ["=== " + catalog[0]["id"] + " ===", *catalog[0]["expected"+language]]
    invalid = subprocess.run(command+["not-a-lesson"], cwd=ROOT, capture_output=True, text=True, timeout=10)
    assert invalid.returncode == 2, (language, "invalid selection must fail")
    print(f"PASS {language}: {checked} complete transcripts, list, numeric selection, invalid selection")
print("All selected examples passed. " + ("Loopback HTTP was explicitly skipped." if options.skip_http else "HTTP used loopback only."))
