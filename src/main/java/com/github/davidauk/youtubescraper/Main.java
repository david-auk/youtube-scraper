package com.github.davidauk.youtubescraper;

import java.time.Duration;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.github.davidauk.youtubescraper.client.YoutubeClient;
import com.github.davidauk.youtubescraper.model.ChannelOverviewResponse;
import com.github.davidauk.youtubescraper.model.ChannelRequest;
import com.github.davidauk.youtubescraper.model.ChannelSort;
import com.github.davidauk.youtubescraper.model.content.ContentType;
import com.github.davidauk.youtubescraper.model.content.PartialVideo;

public final class Main {

        private static final Logger LOGGER = LoggerFactory.getLogger(Main.class);

        public static void main(String[] args) throws Exception {
                YoutubeClient client = new YoutubeClient(LOGGER);

                ChannelOverviewResponse result = client.getChannel("UCNz5474yx24nxVygk6kunLQ", new ChannelRequest(
                                5,
                                Duration.ofSeconds(1),
                                null,
                                ChannelSort.POPULAR,
                                ContentType.VIDEOS));

                for (PartialVideo partialVideo : result.partialVideos()) {
                        System.out.println(partialVideo);
                        System.out.println(partialVideo.getVideo(client));
                        return;
                }
        }
}
