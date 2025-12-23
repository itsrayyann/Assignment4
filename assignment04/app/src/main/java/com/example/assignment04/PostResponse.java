package com.example.assignment04;

import java.util.List;

public class PostResponse {
    private final List<Post> posts;

    public PostResponse(List<Post> posts) {
        this.posts = posts;
    }

    public List<Post> getPosts() {
        return posts;
    }

}