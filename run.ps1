$ErrorActionPreference = "Stop"
Set-Location -LiteralPath $PSScriptRoot

if (Test-Path -LiteralPath "out") {
    Remove-Item -LiteralPath "out" -Recurse -Force
}

$files = Get-ChildItem -Path "src/main/java" -Recurse -Filter "*.java" |
    ForEach-Object { $_.FullName }
& javac -encoding UTF-8 -cp "lib/reminder-timer.jar" -d out $files
if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }

$sep = [IO.Path]::PathSeparator
& java -cp "out${sep}lib/reminder-timer.jar" com.acme.billing.app.App
exit $LASTEXITCODE
