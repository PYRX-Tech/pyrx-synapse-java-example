# Synapse Java Example

All 15 SDK endpoints with [pyrx-synapse-java](https://github.com/pyrx-tech/pyrx-synapse-java).

## Setup

1. Ensure Java 11+ and Maven are installed
2. Copy `.env.example` to `.env` and fill in your credentials
3. Export environment variables: `export $(cat .env | xargs)`

## Examples

### Core
```bash
mvn -q exec:java -Dexec.mainClass="tech.pyrx.examples.TrackEvent"
mvn -q exec:java -Dexec.mainClass="tech.pyrx.examples.TrackBatch"
mvn -q exec:java -Dexec.mainClass="tech.pyrx.examples.IdentifyContact"
mvn -q exec:java -Dexec.mainClass="tech.pyrx.examples.IdentifyBatch"
mvn -q exec:java -Dexec.mainClass="tech.pyrx.examples.SendEmail"
```

### Contacts
```bash
mvn -q exec:java -Dexec.mainClass="tech.pyrx.examples.ContactsList"
mvn -q exec:java -Dexec.mainClass="tech.pyrx.examples.ContactsGet"
mvn -q exec:java -Dexec.mainClass="tech.pyrx.examples.ContactsUpdate"
mvn -q exec:java -Dexec.mainClass="tech.pyrx.examples.ContactsDelete"
```

### Templates
```bash
mvn -q exec:java -Dexec.mainClass="tech.pyrx.examples.TemplatesList"
mvn -q exec:java -Dexec.mainClass="tech.pyrx.examples.TemplatesGet"
mvn -q exec:java -Dexec.mainClass="tech.pyrx.examples.TemplatesCreate"
mvn -q exec:java -Dexec.mainClass="tech.pyrx.examples.TemplatesUpdate"
mvn -q exec:java -Dexec.mainClass="tech.pyrx.examples.TemplatesPreview"
mvn -q exec:java -Dexec.mainClass="tech.pyrx.examples.TemplatesDelete"
```

## Test

```bash
export SYNAPSE_API_KEY=psk_live_...
export SYNAPSE_WORKSPACE_ID=ws_...
bash test.sh
```

- [Synapse Docs](https://synapse.pyrx.tech/developers)
- [Java SDK](https://synapse.pyrx.tech/developers/sdks/java)
