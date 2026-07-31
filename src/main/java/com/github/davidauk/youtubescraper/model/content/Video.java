package com.github.davidauk.youtubescraper.model.content;

import java.time.Instant;
import java.util.List;

import com.github.davidauk.youtubescraper.model.Thumbnail;

public class Video extends Content {

        private final String description;
        private final Instant publishedAt;
        private final Integer durationSeconds;
        private final VideoType videoType;
        private final ContentAvailability contentAvailability;
        private final boolean isMembersOnly;

        public Video(
                        String id,
                        String title,
                        String description,
                        Instant publishedAt,
                        Integer durationSeconds,
                        List<Thumbnail> thumbnailOptions,
                        ContentAvailability contentAvailability,
                        VideoType videoType,
                        boolean isMembersOnly) {
                super(id, title, thumbnailOptions);
                this.description = description;
                this.publishedAt = publishedAt;
                this.durationSeconds = durationSeconds;
                this.videoType = videoType;
                this.contentAvailability = contentAvailability;
                this.isMembersOnly = isMembersOnly;
        }

        public VideoType getVideoType() {
                return videoType;
        }

        public String getDescription() {
                return description;
        }

        public Instant getPublishedAt() {
                return publishedAt;
        }

        public Integer getDurationSeconds() {
                return durationSeconds;
        }

        public ContentAvailability getContentAvailability() {
                return contentAvailability;
        }

        public boolean isMembersOnly() {
                return isMembersOnly;
        }

        @Override
        public String toString() {
                return super.toString() +
                                ", description='" + description + '\'' +
                                ", publishedAt=" + publishedAt +
                                ", durationSeconds='" + durationSeconds + '\'' +
                                ", videoType=" + videoType +
                                ", contentAvailability=" + contentAvailability;
        }
}
