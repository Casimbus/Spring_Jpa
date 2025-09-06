package app.controller;

import app.model.Post;
import app.model.User;
import app.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/users")
    public User createUser(@RequestBody User user) {
        return userService.createUser(user);
    }

    @PostMapping("/posts")
    public Post createPost(@RequestBody Post post) {
        return userService.createPost(post);
    }

    @GetMapping("/users/by-name/{name}")
    public List<User> getUsersByName(@PathVariable String name) {
        return userService.getUsersByName(name);
    }

    @GetMapping("/users/by-domain/{domain}")
    public List<User> getUsersByDomain(@PathVariable String domain) {
        return userService.getUsersByDomain("@" + domain);
    }

    @GetMapping("/users/{userId}/posts")
    public List<Post> getPostsByUser(@PathVariable Long userId) {
        return userService.getPostsByUserId(userId);
    }
}

