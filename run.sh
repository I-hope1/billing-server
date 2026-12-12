#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")"

rm -rf out
javac -encoding UTF-8 -cp lib/reminder-timer.jar -d out $(find src/main/java -name '*.java')
java -cp "out:lib/reminder-timer.jar" com.acme.billing.app.App
