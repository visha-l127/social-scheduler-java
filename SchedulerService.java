package jp3;

import java.util.*;

public class SchedulerService {
    private List<Post> posts = new ArrayList<>();

    public void createPost(Post post) {
        posts.add(post);
        System.out.println("✅ Post created: " + post.getContent());
    }

    public void schedule(Post post) {
        System.out.println("✅ Scheduled for " + post.getScheduledTime());
    }

    public void schedule(Post post, Date customDate) {
        System.out.println("✅ Scheduled with custom date: " + customDate);
    }

    public void publishAll() {
        for (Post post : posts) {
            if (post.getStatus().equals("Pending")) {
                post.getChannel().publishPost(post);
            }
        }
    }

    public void listByChannel(String channelName) {
        System.out.println("\n✅ Posts for channel: " + channelName);
        for (Post post : posts) {
            if (post.getChannel().getName().equals(channelName)) {
                System.out.println(" - " + post.getContent() + " [" + post.getStatus() + "]");
            }
        }
    }
}
