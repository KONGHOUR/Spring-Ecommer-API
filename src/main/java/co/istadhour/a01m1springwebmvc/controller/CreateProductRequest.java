package co.istadhour.a01m1springwebmvc.controller;

public record CreateProductRequest(
        String name,
        String description,
        Double price,
        String picture,
        Long categoryId
) {}