package com.example.demo;

import com.squareup.okhttp.OkHttpClient;
import com.squareup.okhttp.Request;
import com.squareup.okhttp.Response;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import retrofit2.Call;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

import java.io.IOException;

@Component
public class HttpCommandLineRunner implements CommandLineRunner {
    @Override
    public void run(String... args) throws Exception {

        OkHttpClient client = new OkHttpClient();
        Request request = new Request.Builder().url("https://jsonplaceholder.typicode.com/todos/1").build();

        try{
            Response response = client.newCall(request).execute();
            if(!response.isSuccessful()){
                throw new IOException("Unable to get Response");
            }
            System.out.println("Okhttp response :"+response.body().string());

        }catch(Exception e){
            e.printStackTrace();
        }

        //Doing API call vai Retrofit

        //OkHttpClient.Builder httpClient = new OkHttpClient.Builder();
        Retrofit retrofit = new Retrofit.Builder().baseUrl("https://jsonplaceholder.typicode.com")
                            .addConverterFactory(GsonConverterFactory.create())
                            .build();

        RetrofitRunner retrofitRunner = retrofit.create(RetrofitRunner.class);
        Call<Todo> callSync =retrofitRunner.getTodoById("1");
        try{
            retrofit2.Response<Todo> response = callSync.execute();
            Todo todo = response.body();
            System.out.println("Retrofit response : "+todo.toString());
        }catch(Exception e){

        }

    }
}
