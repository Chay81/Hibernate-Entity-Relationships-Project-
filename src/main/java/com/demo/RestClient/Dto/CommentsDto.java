package com.demo.RestClient.Dto;

public record CommentsDto(Integer postId, Integer id, String name, String email, String body) {
}
