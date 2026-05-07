import java.util.Date;

public class Comment {
    private String content;
    private Date date;
    private User user;
    private Post post;
    private Comment parentComment; // reply to another comment
    private Like like;

    public Comment() {
    }

    public Comment(String content, Date date, User user, Post post,
                   Comment parentComment, Like like) {
        this.content = content;
        this.date = date;
        this.user = user;
        this.post = post;
        this.parentComment = parentComment;
        this.like = like;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Post getPost() {
        return post;
    }

    public void setPost(Post post) {
        this.post = post;
    }

    public Comment getParentComment() {
        return parentComment;
    }

    public void setParentComment(Comment parentComment) {
        this.parentComment = parentComment;
    }

    public Like getLike() {
        return like;
    }

    public void setLike(Like like) {
        this.like = like;
    }
}
