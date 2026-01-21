package com.example.demo.resource;

import java.util.Arrays;
import java.util.List;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("items")
public class ItemsResource {

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<String> getItems() {
        // 動作確認用のデータ
        return Arrays.asList("PC", "Monitor", "Keyboard");
    }
}