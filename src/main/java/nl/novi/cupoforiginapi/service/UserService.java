package nl.novi.cupoforiginapi.service;

import nl.novi.cupoforiginapi.dto.UserRequestDTO;
import nl.novi.cupoforiginapi.dto.UserDTO;
import nl.novi.cupoforiginapi.model.User;
import nl.novi.cupoforiginapi.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<UserDTO> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    public UserDTO createUser(UserRequestDTO request) {
        User user = new User(
                request.getName(),
                request.getEmail(),
                request.getPassword(),
                "USER"
        );
        userRepository.save(user);
        return toDTO(user);
    }

    private UserDTO toDTO(User user) {
        return new UserDTO(user.getId(), user.getName(), user.getEmail(), user.getRole());
    }
}
