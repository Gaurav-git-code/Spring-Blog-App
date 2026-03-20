package com.darknightcoder.blogging.controller;

import com.darknightcoder.blogging.payload.PostDto;
import com.darknightcoder.blogging.payload.PostResponse;
import com.darknightcoder.blogging.service.PostService;
import com.darknightcoder.blogging.utils.AppConstant;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/posts")
@Tag(name = "CRUD REST APIs for Post Resources.")
public class PostController {

    private PostService postService;
    public PostController(PostService postService) {
        this.postService = postService;
    }




    //CREATE POSTS
    @Operation(
            summary = "Create Post REST api",
            description = "REST api is used to save posts to the database."
    )
    @ApiResponse(
            responseCode = "201",
            description = "Http status 201 created."
    )
    @SecurityRequirement(name = "Bear Authentication")
    @PostMapping
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<PostDto> createPost(@Valid @RequestBody PostDto postDto) {
        return ResponseEntity.ok(postService.createPost(postDto));
    }




    //GET ALL POSTS
    @Operation(
            summary = "Get all Posts REST api",
            description = "REST api is used to fetch all posts from database."
    )
    @ApiResponse(
            responseCode = "200",
            description = "Http status 200 success."
    )
    @GetMapping
    public PostResponse getAllPost(
            @RequestParam(value = "pageNo", defaultValue = AppConstant.DEFAULT_PAGE_NUMBER, required = false) int pageNo,
            @RequestParam(value = "pageSize",defaultValue = AppConstant.DEFAULT_PAGE_SIZE, required = false) int pageSize,
            @RequestParam(value = "sortBy", defaultValue = AppConstant.DEFAULT_SORT_BY, required = false) String sortBy,
            @RequestParam(value="sortDir", defaultValue = AppConstant.DEFAULT_SORT_DIRECTION, required = false) String sortDir
    ) {
        return postService.getAllPosts(pageNo, pageSize, sortBy,sortDir);
    }



    // GET POST FROM ID
    @Operation(
            summary = "Get Post by post id REST api",
            description = "REST api is used to fetch a particular posts from database."
    )
    @ApiResponse(
            responseCode = "200",
            description = "Http status 200 success."
    )
    @GetMapping("/{id}")
    public ResponseEntity<PostDto> getPostById(@PathVariable long id) {
        return ResponseEntity.ok(postService.getPostById(id));
    }




    // GET POST FROM CATEGORY
    @Operation(
            summary = "Get Posts by category id REST api",
            description = "REST api is used to fetch a all posts from database for that category id."
    )
    @ApiResponse(
            responseCode = "200",
            description = "Http status 200 success."
    )
    @GetMapping("/category/{id}")
    public ResponseEntity<List<PostDto>> getPostByCategoryId(@PathVariable long id){
        List<PostDto> postsFromCategory = postService.getPostsByCategoryId(id);
        return new ResponseEntity<>(postsFromCategory,HttpStatus.OK);
    }



    //UPDATE POSTS
    @Operation(
            summary = "Update Posts REST api",
            description = "REST api is used update posts in database."
    )
    @ApiResponse(
            responseCode = "200",
            description = "Http status 200 success."
    )
    @SecurityRequirement(name = "Bear Authentication")
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<PostDto> updatePost(@Valid @RequestBody PostDto postDto, @PathVariable long id) {
        return ResponseEntity.ok(postService.updatePost(postDto, id));
    }




    //DELETE POSTS
    @Operation(
            summary = "Delete Posts REST api",
            description = "REST api is used delete posts in database."
    )
    @ApiResponse(
            responseCode = "200",
            description = "Http status 200 success."
    )
    @SecurityRequirement(name = "Bear Authentication")
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole(ROLE_ADMIN)")
    public ResponseEntity<String> deletePostById(@PathVariable long id) {
        postService.deletePostById(id);
        return ResponseEntity.ok("Post has been deleted with id: " + id);
    }
}
