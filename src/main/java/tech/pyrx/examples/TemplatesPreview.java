package tech.pyrx.examples;

import tech.pyrx.synapse.SynapseClient;
import tech.pyrx.synapse.SynapseConfig;
import tech.pyrx.synapse.model.TemplateCreateParams;
import tech.pyrx.synapse.model.TemplatePreviewParams;
import tech.pyrx.synapse.model.TemplatePreviewResponse;

import java.util.Map;

public class TemplatesPreview {
    public static void main(String[] args) {
        String baseUrl = System.getenv("SYNAPSE_API_URL");
        if (baseUrl == null) baseUrl = "https://synapse-api.pyrx.tech";

        SynapseClient client = new SynapseClient(new SynapseConfig()
            .apiKey(System.getenv("SYNAPSE_API_KEY"))
            .workspaceId(System.getenv("SYNAPSE_WORKSPACE_ID"))
            .baseUrl(baseUrl)
        );

        String slug = "sdk-preview-test-" + System.currentTimeMillis();

        // Create a template to preview
        client.templates.create(TemplateCreateParams.builder()
            .slug(slug)
            .name("Preview Test")
            .subject("Hi {{first_name}}")
            .bodyHtml("<p>Hello {{first_name}}</p>")
            .senderName("Test")
            .fromEmail("test@example.com")
            .build()
        );

        TemplatePreviewResponse preview = client.templates.preview(slug, TemplatePreviewParams.builder()
            .contact(Map.of("email", "jane@example.com", "first_name", "Jane"))
            .build()
        );
        System.out.println("Preview: " + preview);

        // Cleanup
        client.templates.delete(slug);
    }
}
