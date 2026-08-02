package com.demo.RestClient.service;

import com.demo.RestClient.Dto.*;
import com.demo.RestClient.entities.*;
import com.demo.RestClient.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RestClientService {

    private final UserRepository userRepository;
    private final PostRepository postRepository;
    private final CommentsRepository commentsRepository;
    private final AlbumsRepository albumsRepository;
    private final PhotosRepository photosRepository;
    private final TodoRepository todoRepository;
    private final ObjectMapper objectMapper;
    private final HttpClient client;
    // private final RestClient restClient;

    /* Note: The following method is commented out because it uses RestClient,
    Instead, we are using HttpClient for fetching data.

    Notice that you never wrote: objectMapper.readValue(...), HttpRequest, HttpResponse
    or any other Jackson code in your application code.
    Spring Boot already configures Jackson for you.

           URL
            │
            ▼
        RestClient
            │
            ▼
        Spring automatically
          • Sends the request
          • Reads the response
          • Uses Jackson to convert JSON
            │
            ▼
        List<User>
            │
            ▼
        saveAll(users)

    Internally, RestClient receives the JSON response and
    delegates to a MappingJackson2HttpMessageConverter,
    which uses Jackson's ObjectMapper to deserialize the JSON into your Java objects.

    So the conversion still happens—it is just handled by Spring
    instead of by your application code.

    */

    /*

    public void fetchAndSaveUsers() {

        String url = "https://jsonplaceholder.typicode.com/users";

        List<User> users = restClient
                .get()
                .uri(url)
                .retrieve()
                .body(new ParameterizedTypeReference<List<User>>() {});

        userRepository.saveAll(users);
    }
    */

    public void fetchAndSaveUser() throws Exception {

        // String url = "https://jsonplaceholder.typicode.com/users/1"; for single user
        String url = "https://jsonplaceholder.typicode.com/users";

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        HttpResponse<String> response =
                client.send(request, HttpResponse.BodyHandlers.ofString());

        String json = response.body();
        // User user = objectMapper.readValue(json, User.class); for single user
        List<User> users = objectMapper.readValue(
                json,
                new TypeReference<List<User>>() {}
        );

        // userRepository.save(user); for single user
        userRepository.saveAll(users);
    }

    public void fetchAndSavePosts() throws Exception {

        String url = "https://jsonplaceholder.typicode.com/posts";

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        HttpResponse<String> response =
                client.send(request, HttpResponse.BodyHandlers.ofString());

        String json = response.body();
        List<PostDto> posts = objectMapper.readValue(
                json,
                new TypeReference<List<PostDto>>() {}
        );

        // using Java 8 Stream API to save posts
        /*
        List<Post> postEntities = posts.stream()
                .map(PostDto dto) -> {
                    User user = userRepository.findById(dto.userId())
                            .orElseThrow();

                    Post post = new Post();
                    post.setId(dto.id());
                    post.setTitle(dto.title());
                    post.setBody(dto.body());
                    post.setUser(user);

                    return post;
                })
                .toList();

        postRepository.saveAll(postEntities);
        */

        for (PostDto dto : posts) {

            User user = userRepository.findById(dto.userId())
                    .orElseThrow();

            Post post = new Post();
            post.setId(dto.id());
            post.setTitle(dto.title());
            post.setBody(dto.body());
            post.setUser(user);

            postRepository.save(post);
        }
    }

    public void fetchAndSaveComments() throws Exception {

        String url = "https://jsonplaceholder.typicode.com/comments";

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        HttpResponse<String> response =
                client.send(request, HttpResponse.BodyHandlers.ofString());

        String json = response.body();
        List<CommentsDto> comments = objectMapper.readValue(
                json,
                new TypeReference<List<CommentsDto>>() {}
        );

        for (CommentsDto dto : comments) {

            Post post = postRepository.findById(dto.postId())
                    .orElseThrow();

            Comments comment = new Comments();
            comment.setId(dto.id());
            comment.setName(dto.name());
            comment.setEmail(dto.email());
            comment.setBody(dto.body());
            comment.setPost(post);

            commentsRepository.save(comment);
        }
    }

    public void fetchAndSaveAlbums() throws Exception {

        String url = "https://jsonplaceholder.typicode.com/albums";

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        HttpResponse<String> response =
                client.send(request, HttpResponse.BodyHandlers.ofString());

        String json = response.body();
        List<AlbumsDto> albums = objectMapper.readValue(
                json,
                new TypeReference<List<AlbumsDto>>() {}
        );

        for (AlbumsDto dto : albums) {

            User user = userRepository.findById(dto.userId())
                    .orElseThrow();

            Albums album = new Albums();
            album.setId(dto.id());
            album.setTitle(dto.title());
            album.setUser(user);

            albumsRepository.save(album);
        }
    }

    public void fetchAndSavePhotos() throws Exception {

        String url = "https://jsonplaceholder.typicode.com/photos";

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        HttpResponse<String> response =
                client.send(request, HttpResponse.BodyHandlers.ofString());

        String json = response.body();
        List<PhotosDto> photos = objectMapper.readValue(
                json,
                new TypeReference<List<PhotosDto>>() {}
        );

        for (PhotosDto dto : photos) {

            Albums album = albumsRepository.findById(dto.albumId())
                    .orElseThrow();

            Photos photo = new Photos();
            photo.setId(dto.id());
            photo.setTitle(dto.title());
            photo.setUrl(dto.url());
            photo.setThumbnailUrl(dto.thumbnailUrl());
            photo.setAlbums(album);

            photosRepository.save(photo);
        }
    }

    public void fetchAndSaveTodos() throws Exception {

        String url = "https://jsonplaceholder.typicode.com/todos";

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        HttpResponse<String> response =
                client.send(request, HttpResponse.BodyHandlers.ofString());

        String json = response.body();
        List<TodoDto> todos = objectMapper.readValue(
                json,
                new TypeReference<List<TodoDto>>() {}
        );

        for (TodoDto dto : todos) {

            User user = userRepository.findById(dto.userId())
                    .orElseThrow();

            Todos todo = new Todos();
            todo.setId(dto.id());
            todo.setTitle(dto.title());
            todo.setCompleted(dto.completed());
            todo.setUser(user);

            todoRepository.save(todo);
        }
    }
}


