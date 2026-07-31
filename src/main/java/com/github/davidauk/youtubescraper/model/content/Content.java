package com.github.davidauk.youtubescraper.model.content;

import java.util.List;

import com.github.davidauk.youtubescraper.model.Thumbnail;

public abstract class Content {

        private final String id;
        private final String title;
        private final List<Thumbnail> thumbnailOptions;

        public Content(String id, String title, List<Thumbnail> thumbnailOptions) {
                this.id = id;
                this.title = title;
                this.thumbnailOptions = thumbnailOptions;
        }

        public String getId() {
                return id;
        }

        public String getTitle() {
                return title;
        }

        public List<Thumbnail> getThumbnailOptions() {
                return thumbnailOptions;
        }

        @Override
        public String toString() {
                return "id='" + id + '\'' +
                                ", title='" + title + '\'' +
                                ", thumbnailOptions=" + thumbnailOptions +
                                '}';
        }
}
