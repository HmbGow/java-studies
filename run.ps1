param([ValidateSet("csharp","java","both")][string]$Language = "both", [string]$Selection = "list")
$ErrorActionPreference = "Stop"
Push-Location $PSScriptRoot
try {
  if ($Language -in @("csharp", "both")) {
    dotnet build CSharpExamples/CSharpExamples.csproj --nologo --verbosity quiet --disable-build-servers
    if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }
    dotnet CSharpExamples/bin/Debug/net10.0/CSharpExamples.dll $Selection
    if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }
  }
  if ($Language -in @("java", "both")) {
    New-Item -ItemType Directory -Force JavaExamples/target/classes | Out-Null
    $sources = Get-ChildItem JavaExamples/src/main/java/comparison/*.java | ForEach-Object { $_.FullName }
    javac --release 21 -encoding UTF-8 -d JavaExamples/target/classes $sources
    if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }
    java -cp JavaExamples/target/classes comparison.Main $Selection
    if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }
  }
} finally { Pop-Location }
