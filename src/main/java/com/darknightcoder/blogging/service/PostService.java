package com.darknightcoder.blogging.service;

import com.darknightcoder.blogging.payload.PostDto;
import com.darknightcoder.blogging.payload.PostResponse;

import java.util.List;

public interface PostService {
    PostDto createPost(PostDto postDto);

    PostResponse getAllPosts(int pageNo, int pageSize,String sortBy,String sortDir);

    PostDto getPostById(long id);

    List<PostDto> getPostsByCategoryId(long id);

    PostDto updatePost(PostDto postDto, long id);

    void deletePostById(long id);
}
