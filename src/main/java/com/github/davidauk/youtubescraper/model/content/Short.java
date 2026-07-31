package com.github.davidauk.youtubescraper.model.content;

import java.util.List;

import com.github.davidauk.youtubescraper.model.Thumbnail;

public class Short extends Content {

        public Short(String id, String title, List<Thumbnail> thumbnailOptions) {
                super(id, title, thumbnailOptions);
        }
}
