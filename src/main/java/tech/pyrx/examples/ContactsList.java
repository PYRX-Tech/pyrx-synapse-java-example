package tech.pyrx.examples;

import tech.pyrx.synapse.SynapseClient;
import tech.pyrx.synapse.SynapseConfig;
import tech.pyrx.synapse.model.ContactListParams;
import tech.pyrx.synapse.model.ContactListResponse;

public class ContactsList {
    public static void main(String[] args) {
        String baseUrl = System.getenv("SYNAPSE_API_URL");
        if (baseUrl == null) baseUrl = "https://synapse-api.pyrx.tech";

        SynapseClient client = new SynapseClient(new SynapseConfig()
            .apiKey(System.getenv("SYNAPSE_API_KEY"))
            .workspaceId(System.getenv("SYNAPSE_WORKSPACE_ID"))
            .baseUrl(baseUrl)
        );

        ContactListResponse resp = client.contacts.list(ContactListParams.builder()
            .page(1)
            .perPage(10)
            .build()
        );
        System.out.println("Contacts: " + resp);
    }
}
