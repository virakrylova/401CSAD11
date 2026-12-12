#!/usr/bin/env bash
set -euo pipefail

git --version
java -version
mvn -v
mvn -B -ntp clean verify
java -jar build/hello.jar
