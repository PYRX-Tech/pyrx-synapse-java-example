package tech.pyrx.examples;

import tech.pyrx.synapse.SynapseClient;
import tech.pyrx.synapse.SynapseConfig;
import tech.pyrx.synapse.model.TrackBatchParams;
import tech.pyrx.synapse.model.TrackParams;
import tech.pyrx.synapse.model.BatchTrackResponse;

import java.util.List;
import java.util.Map;

public class TrackBatch {
    public static void main(String[] args) {
        String baseUrl = System.getenv("SYNAPSE_API_URL");
        if (baseUrl == null) baseUrl = "https://synapse-api.pyrx.tech";

        SynapseClient client = new SynapseClient(new SynapseConfig()
            .apiKey(System.getenv("SYNAPSE_API_KEY"))
            .workspaceId(System.getenv("SYNAPSE_WORKSPACE_ID"))
            .baseUrl(baseUrl)
        );

        BatchTrackResponse resp = client.trackBatch(new TrackBatchParams(List.of(
            TrackParams.builder().externalId("user_1").eventName("page_viewed").attributes(Map.of("page", "/pricing")).build(),
            TrackParams.builder().externalId("user_2").eventName("feature_used").attributes(Map.of("feature", "export")).build()
        )));
        System.out.println("Batch tracked: " + resp);
    }
}
