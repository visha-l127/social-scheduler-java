package jp3;

public class TwitterChannel extends Channel {
    public TwitterChannel(int channelId) {
        super(channelId, "Twitter", 5);
    }

    @Override
    public boolean validatePost(Post post) {
        return post.getContent().length() <= 280;
    }

    @Override
    public boolean publishPost(Post post) {
        if (validatePost(post)) {
            System.out.println("✅ Published on Twitter: " + post.getContent());
            post.setStatus("Published");
            return true;
        }
        System.out.println("❌ Failed to publish on Twitter (content too long).");
        post.setStatus("Failed");
        return false;
    }
}
