#!/usr/bin/env bash
set -uo pipefail
RED='\033[0;31m'; GREEN='\033[0;32m'; NC='\033[0m'
PASS=0; FAIL=0

export JAVA_HOME="${JAVA_HOME:-$(/usr/libexec/java_home -v 17 2>/dev/null || echo /Library/Java/JavaVirtualMachines/jdk-17.0.2.jdk/Contents/Home)}"
# Prefer IPv6 so Java HttpClient resolves localhost to ::1 (required for Docker on macOS)
export MAVEN_OPTS="${MAVEN_OPTS:-} -Djava.net.preferIPv6Addresses=true"

[[ -z "${SYNAPSE_API_KEY:-}" ]] && echo "Set SYNAPSE_API_KEY" && exit 1

SCRIPT_DIR="$(cd "$(dirname "$0")" && pwd)"
SDK_DIR="$SCRIPT_DIR/../pyrx-synapse-java"
MVN="$SDK_DIR/mvnw"

cd "$SCRIPT_DIR"

echo "Building SDK..."
cd "$SDK_DIR" && ./mvnw install -q -DskipTests > /dev/null 2>&1
cd "$SCRIPT_DIR"

echo "Compiling examples..."
$MVN compile -q > /dev/null 2>&1

run_script() {
  local name="$1" class="$2"
  if $MVN -q exec:java -Dexec.mainClass="tech.pyrx.examples.$class" > /dev/null 2>&1; then
    echo -e "  ${GREEN}✓${NC} $name"
    ((PASS++)) || true
  else
    echo -e "  ${RED}✗${NC} $name"
    ((FAIL++)) || true
  fi
}

echo "Running all scripts..."

echo "── Core ──"
run_script "track_event" "TrackEvent"
run_script "track_batch" "TrackBatch"
run_script "identify_contact" "IdentifyContact"
run_script "identify_batch" "IdentifyBatch"
run_script "send_email" "SendEmail"

echo "── Contacts ──"
run_script "contacts_list" "ContactsList"
run_script "contacts_get" "ContactsGet"
run_script "contacts_update" "ContactsUpdate"
run_script "contacts_delete" "ContactsDelete"

echo "── Templates ──"
run_script "templates_list" "TemplatesList"
run_script "templates_get" "TemplatesGet"
run_script "templates_create" "TemplatesCreate"
run_script "templates_update" "TemplatesUpdate"
run_script "templates_preview" "TemplatesPreview"
run_script "templates_delete" "TemplatesDelete"

echo ""
echo "Results: $PASS passed, $FAIL failed"
[[ $FAIL -eq 0 ]] && echo -e "${GREEN}All passed!${NC}" || echo -e "${RED}$FAIL failed${NC}"
exit $FAIL
