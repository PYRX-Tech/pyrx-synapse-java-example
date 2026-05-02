package tech.pyrx.examples;

import tech.pyrx.synapse.SynapseClient;
import tech.pyrx.synapse.SynapseConfig;
import tech.pyrx.synapse.model.TemplateCreateParams;
import tech.pyrx.synapse.model.TemplateResponse;

public class TemplatesCreate {
    public static void main(String[] args) {
        String baseUrl = System.getenv("SYNAPSE_API_URL");
        if (baseUrl == null) baseUrl = "https://synapse-api.pyrx.tech";

        SynapseClient client = new SynapseClient(new SynapseConfig()
            .apiKey(System.getenv("SYNAPSE_API_KEY"))
            .workspaceId(System.getenv("SYNAPSE_WORKSPACE_ID"))
            .baseUrl(baseUrl)
        );

        String slug = "tpl-create-" + System.currentTimeMillis();

        TemplateResponse template = client.templates.create(TemplateCreateParams.builder()
            .slug(slug)
            .name("Create Test")
            .subject("Order confirmed")
            .bodyHtml("<h1>Hi</h1><p>Your order is confirmed.</p>")
            .senderName("Synapse")
            .fromEmail("noreply@example.com")
            .build()
        );
        System.out.println("Created: " + template);

        // Cleanup
        client.templates.delete(slug);
    }
}
