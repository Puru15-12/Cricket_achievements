package com.cricket.repository.entities;

import lombok.Getter;

@Getter
public enum SocialMediaPlatform {

    TWITTER("Twitter"),
    FACEBOOK("Facebook"),
    INSTAGRAM("Instagram"),
    YOUTUBE("YouTube");

    private final String displayName;

    SocialMediaPlatform(String displayName) {
        this.displayName = displayName;
    }
}
