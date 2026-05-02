package tech.pyrx.examples;

import tech.pyrx.synapse.SynapseClient;
import tech.pyrx.synapse.SynapseConfig;
import tech.pyrx.synapse.model.ContactListParams;
import tech.pyrx.synapse.model.ContactListResponse;
import tech.pyrx.synapse.model.ContactResponse;

public class ContactsGet {
    public static void main(String[] args) {
        String baseUrl = System.getenv("SYNAPSE_API_URL");
        if (baseUrl == null) baseUrl = "https://synapse-api.pyrx.tech";

        SynapseClient client = new SynapseClient(new SynapseConfig()
            .apiKey(System.getenv("SYNAPSE_API_KEY"))
            .workspaceId(System.getenv("SYNAPSE_WORKSPACE_ID"))
            .baseUrl(baseUrl)
        );

        // List contacts first to get an ID
        ContactListResponse listResp = client.contacts.list(ContactListParams.builder()
            .page(1)
            .perPage(1)
            .build()
        );

        if (listResp.getData() == null || listResp.getData().isEmpty()) {
            System.out.println("No contacts found");
            return;
        }

        String contactId = listResp.getData().get(0).getId();
        ContactResponse contact = client.contacts.get(contactId);
        System.out.println("Contact: " + contact);
    }
}
