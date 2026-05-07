import java.util.Date;
import java.util.List;

public class Post {
    private String title;
    private String content;
    private Date date;
    private boolean visible;
    private String slug;
    private User user;
    private Category category;
    private List<Tag> tags;

    public Post() {
    }

    public Post(String title, String content, Date date, boolean visible, String slug,
                User user, Category category, List<Tag> tags) {
        this.title = title;
        this.content = content;
        this.date = date;
        this.visible = visible;
        this.slug = slug;
        this.user = user;
        this.category = category;
        this.tags = tags;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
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

    public boolean isVisible() {
        return visible;
    }

    public void setVisible(boolean visible) {
        this.visible = visible;
    }

    public String getSlug() {
        return slug;
    }

    public void setSlug(String slug) {
        this.slug = slug;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public List<Tag> getTags() {
        return tags;
    }

    public void setTags(List<Tag> tags) {
        this.tags = tags;
    }
}
