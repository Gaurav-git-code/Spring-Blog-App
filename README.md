# Spring Boot Blogging Application

Spring Boot Blogging application is a set of Rest api's to create Posts, comments on the posts and categories of the post.

## POST Api's

Use the REST Post Api's to create, Read, Update and Delete Posts.

```bash
#create : HTTP METHOD POST
/api/post


#Read   : HTTP METHOD GET
/api/post
/api/post/{id}
/api/post/category/{id}


#Update : HTTP METHOD PUT
/api/post/{id}


#Delete : HTTP METHOD DELETE
/api/post/{id}



```

## COMMENT Api's

Use the REST Comment Api's to create, Read, Update and Delete Posts.

```bash
#create : HTTP METHOD POST
/api/post/{id}/comment


#Read   : HTTP METHOD GET
/api/post/{id}/comment
/api/post/{id}/comment/{comment_id}


#Update : HTTP METHOD PUT
/api/post/{id}/comment/{comment_id}


#Delete : HTTP METHOD DELETE
/api/post/{id}/comment/{comment_id}



```

## CATEGORY Api's

Use the REST Category Api's to create, Read, Update and Delete Posts.

```bash
#create : HTTP METHOD POST
/api/categories/{id}


#Read   : HTTP METHOD GET
/api/categories
/api/categories/{category_id}


#Update : HTTP METHOD PUT
/api/categories/{category_id}


#Delete : HTTP METHOD DELETE
/api/categories/{category_id}



```

## Spring Security 

spring security 6 has been used where we are using stateless authentication with JWT.

## Spring Documentation

spring documentation has been provided with the help of swagger ui, which give details about each method

## DataBase
Postgres has been used as the database configured for the application

### summary

This application uses Rest api call, have a database call for oneToMany, ManyToOne and ManyToMany, it also includes pagination with help of Rest api, providing spring security with help of JWT and Role bases authentication. 

