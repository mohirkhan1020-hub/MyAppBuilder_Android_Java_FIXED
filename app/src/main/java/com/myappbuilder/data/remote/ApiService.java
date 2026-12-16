package com.myappbuilder.data.remote;

import java.util.Map;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

public interface ApiService {
    @POST("builds/trigger")
    Call<Map<String, Object>> triggerCloudBuild(@Body Map<String, String> payload);
}
