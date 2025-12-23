package com.example.movie_project.DTO;

public record ApiResponse<T>(String message, T data){
}
