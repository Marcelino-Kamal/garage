package com.spring.garage.DTOs;

public record Response<T>(boolean status ,String msg, T data) {

}
