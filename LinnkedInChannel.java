package jp3;

public class LinnkedInChannel extends Channel {
    public LinnkedInChannel(int channelId) {
        super(channelId, "LinkedIn", 10);
    }

    @Override
    public boolean validatePost(Post post) {
        return post.getContent().length() <= 1000;
    }

    @Override
    public boolean publishPost(Post post) {
        if (validatePost(post)) {
            System.out.println("✅ Published on LinkedIn: " + post.getContent());
            post.setStatus("Published");
            return true;
        }
        System.out.println("❌ Failed to publish on LinkedIn (content too long).");
        post.setStatus("Failed");
        return false;
    }
}
