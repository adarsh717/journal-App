package com.adarsh.journal.api.response;

import lombok.Data;

@Data
public class FlightInfo {

    private String flight_date;
    private String flight_status;
    private Airline airline;
    private FlightDetails flight;
}