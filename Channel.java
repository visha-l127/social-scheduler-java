package jp3;

public abstract class Channel {
    protected int channelId;
    protected String name;
    protected int rateLimit;
    protected boolean active;

    public Channel(int channelId, String name, int rateLimit) {
        this.channelId = channelId;
        this.name = name;
        this.rateLimit = rateLimit;
        this.active = true;
    }

    // Abstract methods to be implemented in subclasses
    public abstract boolean validatePost(Post post);
    public abstract boolean publishPost(Post post);

    // Getters
    public String getName() { 
        return name; 
    }

    public boolean isActive() { 
        return active; 
    }
}
