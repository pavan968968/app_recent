package com.example.mainactivity;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

public interface SignLanguageAPI {
    @POST("predict-gesture") // Base URL should be set in Retrofit instance
    Call<ApiResponse> predictSignLanguage(@Body ImageRequest imageRequest);
}