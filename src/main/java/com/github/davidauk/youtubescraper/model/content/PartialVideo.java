package com.github.davidauk.youtubescraper.model.content;

import java.io.IOException;
import java.util.List;

import com.github.davidauk.youtubescraper.client.YoutubeClient;
import com.github.davidauk.youtubescraper.model.Thumbnail;

public record PartialVideo(
                String id,
                String title,
                Integer durationSeconds,
                List<Thumbnail> thumbnailOptions,
                ContentAvailability contentAvailability,
                VideoType videoType,
                boolean membersOnly
// boolean verified
// Add any other attributes available in the overview batch
) {

        public Video getVideo(YoutubeClient youtubeClient) throws IOException, InterruptedException {
                return youtubeClient.getVideo(this);
        }
}
