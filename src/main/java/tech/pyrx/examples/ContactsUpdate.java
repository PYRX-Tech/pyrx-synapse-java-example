package tech.pyrx.examples;

import tech.pyrx.synapse.SynapseClient;
import tech.pyrx.synapse.SynapseConfig;
import tech.pyrx.synapse.model.IdentifyParams;
import tech.pyrx.synapse.model.ContactUpdateParams;
import tech.pyrx.synapse.model.ContactResponse;

import java.util.Map;

public class ContactsUpdate {
    public static void main(String[] args) {
        String baseUrl = System.getenv("SYNAPSE_API_URL");
        if (baseUrl == null) baseUrl = "https://synapse-api.pyrx.tech";

        SynapseClient client = new SynapseClient(new SynapseConfig()
            .apiKey(System.getenv("SYNAPSE_API_KEY"))
            .workspaceId(System.getenv("SYNAPSE_WORKSPACE_ID"))
            .baseUrl(baseUrl)
        );

        // Identify first to ensure contact exists
        client.identify(IdentifyParams.builder()
            .externalId("sdk_update_test")
            .email("update@example.com")
            .build()
        );

        ContactResponse updated = client.contacts.update("sdk_update_test", ContactUpdateParams.builder()
            .properties(Map.of("plan", "growth"))
            .build()
        );
        System.out.println("Updated: " + updated);
    }
}
