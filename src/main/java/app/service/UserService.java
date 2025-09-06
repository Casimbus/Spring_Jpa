package app.service;

import app.model.Post;
import app.model.User;
import app.repository.PostRepository;
import app.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final PostRepository postRepository;

    public UserService(UserRepository userRepository, PostRepository postRepository) {
        this.userRepository = userRepository;
        this.postRepository = postRepository;
    }
    @Transactional
    public User createUser(User user) {
        return userRepository.save(user);
    }

    @Transactional
    public Post createPost(Post post) {
        return postRepository.save(post);
    }

    public List<User> getUsersByName(String name) {
        return userRepository.findByName(name);
    }
    public List<User> getUsersByDomain(String domain) {
        return userRepository.findByEmail(domain);
    }

    public List<Post> getPostsByUserId(Long userId) {
        return postRepository.findByUserId(userId);
    }
}

