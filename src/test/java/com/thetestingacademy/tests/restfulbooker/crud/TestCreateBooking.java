package com.thetestingacademy.tests.restfulbooker.crud;

import com.thetestingacademy.base.BaseTest;
import com.thetestingacademy.endpoints.APIConstants;
import com.thetestingacademy.pojos.responsePOJO.BookingResponse;
import io.qameta.allure.Description;
import io.qameta.allure.Owner;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.testng.annotations.Test;

public class TestCreateBooking extends BaseTest {
    @Test(groups = "reg",priority = 1)
    @Owner("Himaja Rayapudi")
    @Description("TC#1 - Verify that Booking can be Created")
    public void testCreateBookingPost_Positive(){

        //Part 1 - making the request - setup
        requestSpecification.basePath(APIConstants.CREATE_UPDATE_BOOKING_URL);
        response = RestAssured.given(requestSpecification).when().body(payloadManager.createPayloadBookingAsString()).log().all().post();
        validatableResponse=response.then().log().all();
        validatableResponse.statusCode(200);

        //Part 2 - Extraction

        BookingResponse bookingResponse = payloadManager.bookingResponseJava(response.asString());

        //Part 3-Validation and verification via the AssertJ, TestNG
        assertActions.verifyStatusCode(response,200);
        assertActions.verifyStringKeyNotNull(bookingResponse.getBookingid());
        assertActions.verifyStringKey(bookingResponse.getBooking().getFirstname(),"Himaja");
        assertActions.verifyStringKey(bookingResponse.getBooking().getLastname(), "R");



    }

    @Test(groups = "reg",priority = 2)
    @Owner("Himaja Rayapudi")
    @Description("TC#2 - Verify that booking can't be created, when payload is null")
    public void testCreateBookingPost_Negative(){

        //Part 1 - making the request - setup
        requestSpecification.basePath(APIConstants.CREATE_UPDATE_BOOKING_URL);
        response = RestAssured.given(requestSpecification).when().body("{}").log().all().post();

       validatableResponse =response.then().log().all();
       validatableResponse.statusCode(500);

    }

    @Test(groups = "reg",priority = 3)
    @Owner("Himaja Rayapudi")
    @Description("TC#3 - Verify that booking can be created, when payload is chinese")
    public void testCreateBookingPost_Positive_Chinese(){
        requestSpecification.basePath(APIConstants.CREATE_UPDATE_BOOKING_URL);
        response = RestAssured.given(requestSpecification).when().body(payloadManager.createPayloadBookingAsStringWrongBody()).log().all().post();

        validatableResponse=response.then().log().all();
        validatableResponse.statusCode(200);


        //Part 2 - Extraction

        BookingResponse bookingResponse = payloadManager.bookingResponseJava(response.asString());
        assertActions.verifyStringKeyNotNull(bookingResponse.getBookingid());
    }

    @Test(groups = "reg",priority = 4)
    @Owner("Himaja Rayapudi")
    @Description("TC#4 - Verify that booking can be created, when payload is randomdata")
    public void testCreateBookingPOST_Positive_FAKER_Random_data(){

        requestSpecification.basePath(APIConstants.CREATE_UPDATE_BOOKING_URL);
        response = RestAssured.given(requestSpecification).when().body(payloadManager.createPayloadBookingFakerJS()).log().all().post();
        validatableResponse=response.then().log().all();
        validatableResponse.statusCode(200);

        //Part 2 - Extraction

        BookingResponse bookingResponse = payloadManager.bookingResponseJava(response.asString());

        //Part 3-Validation and verification via the AssertJ, TestNG

        assertActions.verifyStringKeyNotNull(bookingResponse.getBookingid());
        assertActions.verifyStringKeyNotNull(bookingResponse.getBooking().getFirstname());
    }
    @Test(groups = "reg", priority = 5)
    @Owner("Amit Sharma")
    @Description("TC#5 - Verify that the Booking cannot be created, when wrong header is selected")
    public void testCreateBookingPOST_NEGATIVE_WRONGHeader() {
        // Setup and Making a Request.
        requestSpecification.basePath(APIConstants.CREATE_UPDATE_BOOKING_URL);
        requestSpecification.contentType(ContentType.HTML);
        response = RestAssured.given(requestSpecification).when().body(payloadManager.createPayloadBookingFakerJS()).log().all().post();
        System.out.println(response.asString());

        validatableResponse = response.then().log().all();
        validatableResponse.statusCode(500);

    }
    @Test(groups = "reg", priority = 6)
    @Owner("Amit Sharma")
    @Description("TC#6 - Verify that the Booking can't be Created, URL is wrong")
    public void testCreateBookingPOST_NEGATIVE_BASE_URL() {
        // Setup and Making a Request.
        requestSpecification.baseUri(APIConstants.APP_VWO_URL);
        requestSpecification.basePath(APIConstants.CREATE_UPDATE_BOOKING_URL);
        requestSpecification.contentType(ContentType.HTML);
        response = RestAssured.given(requestSpecification).when().body(payloadManager.createPayloadBookingFakerJS()).log().all().post();
        System.out.println(response.asString());

        validatableResponse = response.then().log().all();
        validatableResponse.statusCode(301);
    }
}


