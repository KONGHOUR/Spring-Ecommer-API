package co.istadhour.a01m1springwebmvc.exception;

import lombok.Builder;

import java.time.Instant;

@Builder
public record RestResponse(
        String message,
        Integer code,
        String status,
        Instant timestamp,
        Object errorDetail
){
}
