package com.Cyberbullying_Detection_System.CDS.dto;

public class CommentRequest {

    private String email;
    private String comment;

    public CommentRequest() {
    }

    public CommentRequest(String email, String comment) {
        this.email = email;
        this.comment = comment;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }
}