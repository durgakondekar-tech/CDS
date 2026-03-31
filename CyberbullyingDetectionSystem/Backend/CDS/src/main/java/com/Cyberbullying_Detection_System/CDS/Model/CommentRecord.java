package com.Cyberbullying_Detection_System.CDS.Model;

import jakarta.persistence.*;

@Entity
@Table(name = "comments")
public class CommentRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String commentText;
    private boolean bullying;
    private String imageName;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    public CommentRecord() {
    }

    public CommentRecord(Long id, String commentText, boolean bullying, String imageName, User user) {
        this.id = id;
        this.commentText = commentText;
        this.bullying = bullying;
        this.imageName = imageName;
        this.user = user;
    }

    public Long getId() {
        return id;
    }

    public String getCommentText() {
        return commentText;
    }

    public boolean isBullying() {
        return bullying;
    }

    public String getImageName() {
        return imageName;
    }

    public User getUser() {
        return user;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setCommentText(String commentText) {
        this.commentText = commentText;
    }

    public void setBullying(boolean bullying) {
        this.bullying = bullying;
    }

    public void setImageName(String imageName) {
        this.imageName = imageName;
    }

    public void setUser(User user) {
        this.user = user;
    }
}