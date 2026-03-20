package com.darknightcoder.blogging.service.impl;

import com.darknightcoder.blogging.entity.Comment;
import com.darknightcoder.blogging.entity.Post;
import com.darknightcoder.blogging.exception.BlogApiException;
import com.darknightcoder.blogging.exception.ResourceNotFoundException;
import com.darknightcoder.blogging.payload.CommentDto;
import com.darknightcoder.blogging.repository.CommentRepository;
import com.darknightcoder.blogging.repository.PostRepository;
import com.darknightcoder.blogging.service.CommentService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CommentServiceImpl implements CommentService {

    private CommentRepository commentRepository;
    private PostRepository postRepository;

    public CommentServiceImpl(CommentRepository commentRepository, PostRepository postRepository) {
        this.commentRepository = commentRepository;
        this.postRepository = postRepository;
    }

    @Override
    public CommentDto createComment(long postId, CommentDto commentDto) {
        Comment comment = mapToEntity(commentDto);

        //Retrieve post entity by id
        Post post = getPostById(postId);

        //set post to comment entity
        comment.setPost(post);

        //comment entity to DB
        Comment newComment = commentRepository.save(comment);

        return mapToDto(newComment);
    }

    @Override
    public List<CommentDto> getCommentsByPostId(long postId) {

        List<Comment> comments = commentRepository.findByPostId(postId);
        //convert list of comment into list of comment DTO
        return comments.stream().map(this::mapToDto).collect(Collectors.toList());


    }

    @Override
    public CommentDto getCommentByPostId(long postId, long commentId) {
        //Retrieve post entity by id
        Post post =getPostById(postId);

        //Retrieve comment entity by id
        Comment comment = getCommentById(commentId);
        //check if comment belong to the post
        if (isCommentNotBelongToPost(comment,post)) {
            throw new BlogApiException(HttpStatus.BAD_REQUEST,"comment does not belong to this post");
        }
        return mapToDto(comment);
    }

    @Override
    public CommentDto updateComment(long postId, long commentId, CommentDto commentDto) {
        //Retrieve post entity by id
        Post post =getPostById(postId);

        //Retrieve comment entity by id
        Comment comment = getCommentById(commentId);
        //check if comment belong to the post
        if (isCommentNotBelongToPost(comment,post)) {
            throw new BlogApiException(HttpStatus.BAD_REQUEST,"comment does not belong to this post");
        }
        comment.setName(commentDto.getName());
        comment.setEmail(commentDto.getEmail());
        comment.setBody(commentDto.getBody());
        Comment updatedComment = commentRepository.save(comment);
        return mapToDto(updatedComment);
    }

    @Override
    public void deleteComment(long postId, long commentId) {
        //Retrieve post entity by id
        Post post =getPostById(postId);

        //Retrieve comment entity by id
        Comment comment = getCommentById(commentId);
        //check if comment belong to the post
        if (isCommentNotBelongToPost(comment,post)) {
            throw new BlogApiException(HttpStatus.BAD_REQUEST,"comment does not belong to this post");
        }
        commentRepository.delete(comment);
    }
    private Post getPostById (long postId) {
        return postRepository.findById(postId).orElseThrow(
                () -> new ResourceNotFoundException("post","id",postId));
    }
    private Comment getCommentById (long commentId) {
        return commentRepository.findById(commentId).orElseThrow(
                () -> new ResourceNotFoundException("comment","id",commentId));
    }
    private boolean isCommentNotBelongToPost (Comment comment, Post post) {
        return comment.getPost().getId() != post.getId();
    }

    private CommentDto mapToDto(Comment comment) {
        CommentDto commentDto = new CommentDto();
        commentDto.setId(comment.getId());
        commentDto.setName(comment.getName());
        commentDto.setEmail(comment.getEmail());
        commentDto.setBody(comment.getBody());
        return commentDto;
    }

    private Comment mapToEntity(CommentDto commentDto) {
        Comment comment = new Comment();
        comment.setId(commentDto.getId());
        comment.setName(commentDto.getName());
        comment.setEmail(commentDto.getEmail());
        comment.setBody(commentDto.getBody());
        return comment;
    }
}
