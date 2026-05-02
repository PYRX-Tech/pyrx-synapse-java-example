package tech.pyrx.examples;

import tech.pyrx.synapse.SynapseClient;
import tech.pyrx.synapse.SynapseConfig;
import tech.pyrx.synapse.model.IdentifyParams;
import tech.pyrx.synapse.model.ContactResponse;

import java.util.Map;

public class IdentifyContact {
    public static void main(String[] args) {
        String baseUrl = System.getenv("SYNAPSE_API_URL");
        if (baseUrl == null) baseUrl = "https://synapse-api.pyrx.tech";

        SynapseClient client = new SynapseClient(new SynapseConfig()
            .apiKey(System.getenv("SYNAPSE_API_KEY"))
            .workspaceId(System.getenv("SYNAPSE_WORKSPACE_ID"))
            .baseUrl(baseUrl)
        );

        ContactResponse resp = client.identify(IdentifyParams.builder()
            .externalId("user_123")
            .email("jane@example.com")
            .properties(Map.of("plan", "pro", "signup_source", "website"))
            .build()
        );
        System.out.println("Contact identified: " + resp);
    }
}
