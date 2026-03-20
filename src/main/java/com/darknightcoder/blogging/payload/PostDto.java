package com.darknightcoder.blogging.payload;


import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.util.Set;

@Data
@Schema(title = "POST DTO")
public class PostDto {
    private long id;
    //title cannot be empty
    //title should be at least 2 character

    @NotEmpty
    @Size(min = 2, message = "post title should be at least 2 character.")
    private String title;

    //description cannot be empty
    //description should be at least 10 character
    @NotEmpty
    @Size(min= 10, message = "description should be at least 10 character.")
    private String description;

    //content cannot be empty
    @NotEmpty
    private String content;

    private long categoryId;

    private Set<CommentDto> comments;
}
