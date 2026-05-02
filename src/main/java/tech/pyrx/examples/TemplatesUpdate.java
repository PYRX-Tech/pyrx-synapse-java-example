package tech.pyrx.examples;

import tech.pyrx.synapse.SynapseClient;
import tech.pyrx.synapse.SynapseConfig;
import tech.pyrx.synapse.model.TemplateCreateParams;
import tech.pyrx.synapse.model.TemplateUpdateParams;
import tech.pyrx.synapse.model.TemplateResponse;

public class TemplatesUpdate {
    public static void main(String[] args) {
        String baseUrl = System.getenv("SYNAPSE_API_URL");
        if (baseUrl == null) baseUrl = "https://synapse-api.pyrx.tech";

        SynapseClient client = new SynapseClient(new SynapseConfig()
            .apiKey(System.getenv("SYNAPSE_API_KEY"))
            .workspaceId(System.getenv("SYNAPSE_WORKSPACE_ID"))
            .baseUrl(baseUrl)
        );

        String slug = "tpl-update-" + System.currentTimeMillis();

        // Create first
        client.templates.create(TemplateCreateParams.builder()
            .slug(slug)
            .name("Update Test")
            .subject("Original subject")
            .bodyHtml("<h1>Hi</h1>")
            .senderName("Synapse")
            .fromEmail("noreply@example.com")
            .build()
        );

        TemplateResponse updated = client.templates.update(slug, TemplateUpdateParams.builder()
            .subject("Your order is confirmed!")
            .build()
        );
        System.out.println("Updated: " + updated);

        // Cleanup
        client.templates.delete(slug);
    }
}
