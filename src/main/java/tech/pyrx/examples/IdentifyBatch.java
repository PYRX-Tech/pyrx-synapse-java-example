package tech.pyrx.examples;

import tech.pyrx.synapse.SynapseClient;
import tech.pyrx.synapse.SynapseConfig;
import tech.pyrx.synapse.model.IdentifyBatchParams;
import tech.pyrx.synapse.model.IdentifyParams;
import tech.pyrx.synapse.model.BulkContactResponse;

import java.util.List;
import java.util.Map;

public class IdentifyBatch {
    public static void main(String[] args) {
        String baseUrl = System.getenv("SYNAPSE_API_URL");
        if (baseUrl == null) baseUrl = "https://synapse-api.pyrx.tech";

        SynapseClient client = new SynapseClient(new SynapseConfig()
            .apiKey(System.getenv("SYNAPSE_API_KEY"))
            .workspaceId(System.getenv("SYNAPSE_WORKSPACE_ID"))
            .baseUrl(baseUrl)
        );

        BulkContactResponse resp = client.identifyBatch(new IdentifyBatchParams(List.of(
            IdentifyParams.builder().externalId("user_1").email("alice@example.com").properties(Map.of("plan", "starter")).build(),
            IdentifyParams.builder().externalId("user_2").email("bob@example.com").properties(Map.of("plan", "growth")).build()
        )));
        System.out.println("Batch identified: " + resp);
    }
}
