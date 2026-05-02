package tech.pyrx.examples;

import tech.pyrx.synapse.SynapseClient;
import tech.pyrx.synapse.SynapseConfig;
import tech.pyrx.synapse.model.TemplateCreateParams;
import tech.pyrx.synapse.model.TemplateResponse;

public class TemplatesGet {
    public static void main(String[] args) {
        String baseUrl = System.getenv("SYNAPSE_API_URL");
        if (baseUrl == null) baseUrl = "https://synapse-api.pyrx.tech";

        SynapseClient client = new SynapseClient(new SynapseConfig()
            .apiKey(System.getenv("SYNAPSE_API_KEY"))
            .workspaceId(System.getenv("SYNAPSE_WORKSPACE_ID"))
            .baseUrl(baseUrl)
        );

        String slug = "sdk-get-test-" + System.currentTimeMillis();

        // Create a template first
        client.templates.create(TemplateCreateParams.builder()
            .slug(slug)
            .name("Get Test")
            .subject("Test")
            .bodyHtml("<p>Hi</p>")
            .senderName("Test")
            .fromEmail("test@example.com")
            .build()
        );

        TemplateResponse template = client.templates.get(slug);
        System.out.println("Template: " + template);

        // Cleanup
        client.templates.delete(slug);
    }
}
