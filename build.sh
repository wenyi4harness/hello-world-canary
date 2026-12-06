#!/usr/bin/env bash
# Build script called by the Harness "code-build" step (same contract as the GitLab code-build job).
# Builds, runs unit tests and packages target/hello-world-canary.jar.
# Maven runs through the wrapper so the build always uses Maven 3.9.x,
# which Harness Build Intelligence requires.
set -euo pipefail

cd "$(dirname "$0")"

APP_VERSION="${APP_VERSION:-$(tr -d '[:space:]' < VERSION)}"
if [ -z "${APP_VERSION}" ]; then
  echo "ERROR: VERSION file is empty" >&2
  exit 1
fi
export APP_VERSION
echo "APP_VERSION=${APP_VERSION}"

chmod +x ./mvnw
./mvnw -B -ntp -Drevision="${APP_VERSION}" clean verify

echo "--- Running the app ---"
RUN_ONCE=true HELLO_USER="${HELLO_USER:-${USER:-$(id -un)}}" java -jar target/hello-world-canary.jar
