package com.thetestingacademy.modules;

import com.github.javafaker.Faker;
import com.google.gson.Gson;
import com.thetestingacademy.pojos.requestPOJO.Auth;
import com.thetestingacademy.pojos.requestPOJO.Booking;
import com.thetestingacademy.pojos.requestPOJO.BookingDates;
import com.thetestingacademy.pojos.responsePOJO.BookingResponse;
import com.thetestingacademy.pojos.responsePOJO.InvalidTokenResponse;
import com.thetestingacademy.pojos.responsePOJO.TokenResponse;

public class PayloadManager {

    Gson gson;
    Faker faker;
    //Convert Java Object into JSON string to use as a payload.
    //Serialization

    public String createPayloadBookingAsString(){
        gson= new Gson();

        Booking booking=new Booking();
        booking.setFirstname("Himaja");
        booking.setLastname("R");
        booking.setTotalprice(2334);
        booking.setDepositpaid(true);

        BookingDates bookingdates= new BookingDates();
        bookingdates.setCheckin("2024-01-02");
        bookingdates.setCheckout("2024-01-05");
        booking.setBookingdates(bookingdates);
        booking.setAdditionalneeds("Breakfast");

        System.out.println(booking);


        return gson.toJson(booking);
    }
    public String createPayloadBookingAsStringWrongBody(){
        Booking booking = new Booking();
        booking.setFirstname("会意; 會意");
        booking.setLastname("会意; 會意");
        booking.setTotalprice(112);
        booking.setDepositpaid(false);

        BookingDates bookingdates = new BookingDates();
        bookingdates.setCheckin("5025-02-01");
        bookingdates.setCheckout("5025-02-01");
        booking.setBookingdates(bookingdates);
        booking.setAdditionalneeds("会意; 會意");

        System.out.println(booking);

        // Java Object -> JSON
        gson = new Gson();
        return gson.toJson(booking);

    }
    public String createPayloadBookingFakerJS(){
        //  This option is you dynamically generate the first name,
        //  last name and other variables.
        faker = new Faker();
        Booking booking = new Booking();
        booking.setFirstname(faker.name().firstName());
        booking.setLastname(faker.name().lastName());
        booking.setTotalprice(faker.random().nextInt(1, 1000));
        booking.setDepositpaid(faker.random().nextBoolean());

        BookingDates bookingdates = new BookingDates();
        bookingdates.setCheckin("2024-02-01");
        bookingdates.setCheckout("2024-02-01");
        booking.setBookingdates(bookingdates);
        booking.setAdditionalneeds("Breakfast");

        System.out.println(booking);

        // Java Object -> JSON
        gson = new Gson();
        return gson.toJson(booking);

        // method with the dynamic data we use,
        // we will fetch the data from excel file.
        // Apache POI
        // String the value, firstName, lastName, and everything, and then we will verify from the response.


    }

    //deserialization (JSON String to Java Object)
    //Convert JSON string to Java Object so that we can verify response body

    public BookingResponse bookingResponseJava(String responseString){
        gson = new Gson();
        BookingResponse bookingResponse=gson.fromJson(responseString, BookingResponse.class);
        return bookingResponse;
    }

    public String setAuthPayload(){
        Auth auth= new Auth();
        auth.setUsername("admin");
        auth.setPassword("password123");
        gson = new Gson();
        String jsonPayloadString = gson.toJson(auth);
        System.out.println("Payload set to the -->"+jsonPayloadString);
        return  jsonPayloadString;
    }
    //Deserialization (JSON String --> Java object)
    public String getTokenFromJSON(String responseString){
        Gson gson= new Gson();
        TokenResponse tokenResponse=gson.fromJson(responseString,TokenResponse.class);
        return  tokenResponse.getToken();

    }
    public String getInvalidResponse(String invalidTokenResponse){
        gson = new Gson();
        InvalidTokenResponse tokenResponse=gson.fromJson(invalidTokenResponse, InvalidTokenResponse.class);
        return tokenResponse.getReason();
    }



}
