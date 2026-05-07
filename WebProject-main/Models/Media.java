public class Media {
    private String url;
    private String fileName;
    private String format;
    private float size;
    private String imageDescription;

    public Media() {
    }

    public Media(String url, String fileName, String format,
                 float size, String imageDescription) {
        this.url = url;
        this.fileName = fileName;
        this.format = format;
        this.size = size;
        this.imageDescription = imageDescription;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getFormat() {
        return format;
    }

    public void setFormat(String format) {
        this.format = format;
    }

    public float getSize() {
        return size;
    }

    public void setSize(float size) {
        this.size = size;
    }

    public String getImageDescription() {
        return imageDescription;
    }

    public void setImageDescription(String imageDescription) {
        this.imageDescription = imageDescription;
    }
}
