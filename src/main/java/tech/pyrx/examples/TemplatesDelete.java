package tech.pyrx.examples;

import tech.pyrx.synapse.SynapseClient;
import tech.pyrx.synapse.SynapseConfig;
import tech.pyrx.synapse.model.TemplateCreateParams;

public class TemplatesDelete {
    public static void main(String[] args) {
        String baseUrl = System.getenv("SYNAPSE_API_URL");
        if (baseUrl == null) baseUrl = "https://synapse-api.pyrx.tech";

        SynapseClient client = new SynapseClient(new SynapseConfig()
            .apiKey(System.getenv("SYNAPSE_API_KEY"))
            .workspaceId(System.getenv("SYNAPSE_WORKSPACE_ID"))
            .baseUrl(baseUrl)
        );

        String slug = "sdk-del-test-" + System.currentTimeMillis();

        // Create then delete
        client.templates.create(TemplateCreateParams.builder()
            .slug(slug)
            .name("Del Test")
            .subject("Test")
            .bodyHtml("<p>Hi</p>")
            .senderName("Test")
            .fromEmail("test@example.com")
            .build()
        );

        client.templates.delete(slug);
        System.out.println("Template deleted");
    }
}
