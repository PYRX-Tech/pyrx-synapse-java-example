package tech.pyrx.examples;

import tech.pyrx.synapse.SynapseClient;
import tech.pyrx.synapse.SynapseConfig;
import tech.pyrx.synapse.model.SendParams;
import tech.pyrx.synapse.model.SendResponse;

import java.util.Map;

public class SendEmail {
    public static void main(String[] args) {
        String baseUrl = System.getenv("SYNAPSE_API_URL");
        if (baseUrl == null) baseUrl = "https://synapse-api.pyrx.tech";

        SynapseClient client = new SynapseClient(new SynapseConfig()
            .apiKey(System.getenv("SYNAPSE_API_KEY"))
            .workspaceId(System.getenv("SYNAPSE_WORKSPACE_ID"))
            .baseUrl(baseUrl)
        );

        try {
            SendResponse resp = client.send(SendParams.builder()
                .templateSlug("welcome-email")
                .to(Map.of("user_id", "user_123", "email", "jane@example.com"))
                .attributes(Map.of("first_name", "Jane"))
                .build()
            );
            System.out.println("Email sent: " + resp);
        } catch (Exception e) {
            System.out.println("Send failed (expected if template doesn't exist): " + e.getMessage());
        }
    }
}
