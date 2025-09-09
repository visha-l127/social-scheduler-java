package jp3;

import java.time.LocalDateTime;

public class Post {
    private int postId;
    private String content;
    private LocalDateTime scheduledTime;
    private Channel channel;
    private String status;

    public Post(int postId, String content, LocalDateTime scheduledTime, Channel channel) {
        this.postId = postId;
        this.content = content;
        this.scheduledTime = scheduledTime;
        this.channel = channel;
        this.status = "Pending";
    }

    public int getPostId() { return postId; }
    public String getContent() { return content; }
    public LocalDateTime getScheduledTime() { return scheduledTime; }
    public Channel getChannel() { return channel; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
