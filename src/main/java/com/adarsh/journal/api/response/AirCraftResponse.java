package com.adarsh.journal.api.response;

import lombok.Data;
import java.util.List;

@Data
public class AirCraftResponse {

    private List<FlightInfo> data;
}