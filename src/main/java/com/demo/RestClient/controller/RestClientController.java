package com.demo.RestClient.controller;

import com.demo.RestClient.service.RestClientService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class RestClientController {

    private final RestClientService restClientService;

    @PostMapping("/fetch")
    public String fetchAndSaveUser() throws Exception {

     restClientService.fetchAndSaveUser();
     return "User saved successfully";
    }

    @PostMapping("/posts")
    public String fetchAndSavePosts() throws Exception {

        restClientService.fetchAndSavePosts();
        return "Posts saved successfully";
    }

    @PostMapping("/comments")
    public String fetchAndSaveComments() throws Exception {

        restClientService.fetchAndSaveComments();
        return "Comments saved successfully";
    }
}
