package com.example.hris.model.response;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;

public final class Responses {

    private Responses() {}

    public static <T> ResponseEntity<DataResponse<T>> created(T data) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new DataResponse<>(ResponseMessage.SUCCESS.name(), "Created", 201, data));
    }

    public static <T> ResponseEntity<DataResponse<T>> fetched(T data) {
        return ResponseEntity.ok(new DataResponse<>(ResponseMessage.SUCCESS.name(), "OK", 200, data));
    }

    public static <T> ResponseEntity<AllDataResponse<T>> fetchedList(List<T> data) {
        return ResponseEntity.ok(new AllDataResponse<>(
                ResponseMessage.SUCCESS.name(), "OK", 200, data, data.size()));
    }

    public static <T> ResponseEntity<DataResponse<T>> updated(T data) {
        return ResponseEntity.ok(new DataResponse<>(ResponseMessage.SUCCESS.name(), "Updated", 200, data));
    }

    public static ResponseEntity<DefaultResponse> deleted() {
        return ResponseEntity.ok(new DefaultResponse(ResponseMessage.SUCCESS.name(), "Deleted", 200));
    }
}