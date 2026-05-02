package tech.pyrx.examples;

import tech.pyrx.synapse.SynapseClient;
import tech.pyrx.synapse.SynapseConfig;
import tech.pyrx.synapse.model.TrackParams;
import tech.pyrx.synapse.model.TrackResponse;

import java.util.Map;

public class TrackEvent {
    public static void main(String[] args) {
        String baseUrl = System.getenv("SYNAPSE_API_URL");
        if (baseUrl == null) baseUrl = "https://synapse-api.pyrx.tech";

        SynapseClient client = new SynapseClient(new SynapseConfig()
            .apiKey(System.getenv("SYNAPSE_API_KEY"))
            .workspaceId(System.getenv("SYNAPSE_WORKSPACE_ID"))
            .baseUrl(baseUrl)
        );

        TrackResponse resp = client.track(TrackParams.builder()
            .externalId("user_123")
            .eventName("user_signed_up")
            .attributes(Map.of("plan", "starter", "source", "landing_page"))
            .build()
        );
        System.out.println("Event tracked: " + resp);
    }
}
