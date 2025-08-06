package com.example.demo;

import com.squareup.okhttp.OkHttpClient;
import com.squareup.okhttp.Request;
import com.squareup.okhttp.Response;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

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
            System.out.println(response.body().string());

        }catch(Exception e){
            e.printStackTrace();
        }

    }
}
