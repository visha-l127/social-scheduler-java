package jp3;

import java.time.LocalDateTime;

public class SchedulerAppMain {
    public static void main(String[] args) {
        User u1 = new User(1, "Alice", "alice@mail.com", "Admin");

        Channel twitter = new TwitterChannel(101);
        Channel linkedin = new LinnkedInChannel(102);

        SchedulerService service = new SchedulerService();

        Post p1 = new Post(1, "Hello Twitter!", LocalDateTime.now(), twitter);
        Post p2 = new Post(2, "Professional post on LinkedIn", LocalDateTime.now(), linkedin);

        service.createPost(p1);
        service.createPost(p2);

        service.schedule(p1);
        service.schedule(p2);

        service.publishAll();

        service.listByChannel("Twitter");
        service.listByChannel("LinkedIn");
    }
}
