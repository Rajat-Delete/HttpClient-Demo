package com.example.demo;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;

public interface RetrofitRunner {

    @GET("/todos/{todoId}")
    public Call<Todo> getTodoById(@Path("todoId") String todoId);

}
