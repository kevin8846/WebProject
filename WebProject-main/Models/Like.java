import java.util.Date;

public class Like {
    private User user;
    private Post post;
    private Date date;
    private Comment comment;

    public Like() {
    }

    public Like(User user, Post post, Date date, Comment comment) {
        this.user = user;
        this.post = post;
        this.date = date;
        this.comment = comment;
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

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public Comment getComment() {
        return comment;
    }

    public void setComment(Comment comment) {
        this.comment = comment;
    }
}
