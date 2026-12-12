package com.adarsh.journal.service;

import com.adarsh.journal.api.response.AirCraftResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

@Configuration
public class AirCraftService {

    private static final String apiKey = "2ce63c1547b3735c033eb80a95c8f2b9";
    private static final String API = "https://api.apilayer.net/aviationstack/v1/flights?access_key=API_KEY&limit=2&offset=0";

    @Autowired
    private RestTemplate restTemplate;

    public AirCraftResponse flight(){
        String finalApi = API.replace("API_KEY",apiKey);
        ResponseEntity<AirCraftResponse> response = restTemplate.exchange(finalApi, HttpMethod.GET, null, AirCraftResponse.class);
        System.out.println(response.getBody());
        return response.getBody();

    }

}
