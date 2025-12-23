package com.example.assignment04;

import retrofit2.Call;
import retrofit2.http.GET;

public interface ApiService {
    @GET("posts")
    Call<PostResponse> getPosts(); // Now returns the Response Wrapper
}