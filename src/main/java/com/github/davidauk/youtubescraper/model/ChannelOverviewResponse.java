package com.github.davidauk.youtubescraper.model;

import java.util.List;

import com.fasterxml.jackson.databind.JsonNode;
import com.github.davidauk.youtubescraper.model.content.PartialVideo;

public record ChannelOverviewResponse(Channel channel, boolean isVerified, List<PartialVideo> partialVideos,
                List<JsonNode> rawValues) {
}
