package tech.pyrx.examples;

import tech.pyrx.synapse.SynapseClient;
import tech.pyrx.synapse.SynapseConfig;
import tech.pyrx.synapse.model.IdentifyParams;

public class ContactsDelete {
    public static void main(String[] args) {
        String baseUrl = System.getenv("SYNAPSE_API_URL");
        if (baseUrl == null) baseUrl = "https://synapse-api.pyrx.tech";

        SynapseClient client = new SynapseClient(new SynapseConfig()
            .apiKey(System.getenv("SYNAPSE_API_KEY"))
            .workspaceId(System.getenv("SYNAPSE_WORKSPACE_ID"))
            .baseUrl(baseUrl)
        );

        String extId = "del_test_" + System.currentTimeMillis();

        // Create contact first
        client.identify(IdentifyParams.builder()
            .externalId(extId)
            .email(extId + "@test.com")
            .build()
        );

        client.contacts.delete(extId);
        System.out.println("Contact deleted");
    }
}
