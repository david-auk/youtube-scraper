package com.github.davidauk.youtubescraper.selector;

import java.util.List;

import com.fasterxml.jackson.databind.JsonNode;
import com.github.davidauk.youtubescraper.model.Thumbnail;
import com.github.davidauk.youtubescraper.model.content.ContentAvailability;
import com.github.davidauk.youtubescraper.model.content.ContentType;
import com.github.davidauk.youtubescraper.model.content.PartialVideo;
import com.github.davidauk.youtubescraper.model.content.VideoType;
import com.github.davidauk.youtubescraper.node.YoutubeBadgeNode;
import com.github.davidauk.youtubescraper.node.YoutubeTextNode;
import com.github.davidauk.youtubescraper.util.DurationParser;
import com.github.davidauk.youtubescraper.util.ThumbnailParser;

public record VideoRendererSelectorItemNode(JsonNode raw) implements PartialVideoSelectorItemNode {
        @Override
        public PartialVideo toPartialVideo(ContentType contentType) {

                if (!hasEnoughData()) {
                        return null;
                }

                ContentAvailability contentAvailability = membersOnly() ? ContentAvailability.MEMBERS_ONLY
                                : ContentAvailability.PUBLIC;

                return new PartialVideo(
                                id(),
                                title(),
                                durationSeconds(),
                                thumbnails(),
                                contentAvailability,
                                detectVideoType(contentType),
                                membersOnly());
        }

        public String id() {
                JsonNode field = raw.get("videoId");

                if (field == null || field.isMissingNode() || field.isNull()) {
                        return null;
                }

                return field.asText();
        }

        public String title() {
                return new YoutubeTextNode(raw.get("title")).text();
        }

        public Integer durationSeconds() {
                return DurationParser.parseSeconds(
                                new YoutubeTextNode(raw.get("lengthText")).text());
        }

        public List<Thumbnail> thumbnails() {
                return ThumbnailParser.parse(raw.get("thumbnail").get("thumbnails"));
        }

        public boolean membersOnly() {
                return new YoutubeBadgeNode(raw.get("badges")).hasLabel("Members only");
        }

        public boolean verified() {
                return new YoutubeBadgeNode(raw.get("ownerBadges")).hasLabel("Verified");
        }

        public boolean hasEnoughData() {
                return id() != null || title() != null;
        }

        private VideoType detectVideoType(ContentType contentType) {

                if (contentType == ContentType.VIDEOS) {
                        return VideoType.UPLOADED_VIDEO;
                } else if (contentType == ContentType.STREAMS) {
                        String value = raw.toString();

                        if (value.contains("\"style\":\"LIVE\"")
                                        || value.contains("\"iconType\":\"LIVE\"")
                                        || value.contains(" watching")) {
                                return VideoType.CURRENTLY_LIVE_STREAM;
                        }

                        return VideoType.PAST_LIVE_STREAM;
                }

                return null;
        }
}
