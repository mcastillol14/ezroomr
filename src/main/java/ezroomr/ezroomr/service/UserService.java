package ezroomr.ezroomr.service;

import java.util.List;

import ezroomr.ezroomr.dto.UserRequestDTO;
import ezroomr.ezroomr.dto.UserResponseDTO;

public interface UserService {

    UserResponseDTO createUser(UserRequestDTO userRequestDTO);

    UserResponseDTO getUserById(Integer id);

    UserResponseDTO getUserByUsername(String username);

    UserResponseDTO getUserByEmail(String email);

    List<UserResponseDTO> getAllUsers();

    UserResponseDTO updateUser(Integer id, UserRequestDTO userRequestDTO);

    void deleteUser(Integer id);

    void activateUser(Integer id);
}
