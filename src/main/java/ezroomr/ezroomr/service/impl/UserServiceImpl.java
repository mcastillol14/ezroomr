package ezroomr.ezroomr.service.impl;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import ezroomr.ezroomr.dto.UserRequestDTO;
import ezroomr.ezroomr.dto.UserResponseDTO;
import ezroomr.ezroomr.exception.UserExceptions;
import ezroomr.ezroomr.mapper.UserMapper;
import ezroomr.ezroomr.model.User;
import ezroomr.ezroomr.repository.UserRepository;
import ezroomr.ezroomr.service.UserService;
import ezroomr.ezroomr.util.Constants;

@Service
@Transactional
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public UserResponseDTO createUser(UserRequestDTO userRequestDTO) {
        // Validamos que el email no exista
        if (userRepository.existsByEmail(userRequestDTO.getEmail())) {
            throw new UserExceptions.EmailAlready(Constants.EMAIL_ALREADY_EXISTS);
        }

        // Validamos que el username no exista
        if (userRepository.existsByUsername(userRequestDTO.getUsername())) {
            throw new UserExceptions.UserAlready(Constants.USER_ALREADY_EXISTS);
        }

        // Convertimos DTO a Entity
        User user = userMapper.toEntity(userRequestDTO);

        // Encriptamos la contraseña
        user.setPassword(passwordEncoder.encode(userRequestDTO.getPassword()));

        User savedUser = userRepository.save(user);

        // Convertimos Entity a DTO de respuesta
        return userMapper.toDTO(savedUser);
    }

    @Override
    @Transactional(readOnly = true)
    public UserResponseDTO getUserById(Integer id) {
        User user = userRepository.findById(id).orElseThrow(
                () -> new UserExceptions.UserNotFound(Constants.USER_NOT_FOUND_BY_ID + id));
        return userMapper.toDTO(user);
    }

    @Override
    @Transactional(readOnly = true)
    public UserResponseDTO getUserByUsername(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UserExceptions.UserNotFound(
                        Constants.USER_NOT_FOUND_BY_USERNAME + username));
        return userMapper.toDTO(user);
    }

    @Override
    @Transactional(readOnly = true)
    public UserResponseDTO getUserByEmail(String email) {
        User user = userRepository.findByEmail(email).orElseThrow(
                () -> new UserExceptions.EmailNotFound(Constants.EMAIL_NOT_FOUND + email));
        return userMapper.toDTO(user);
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserResponseDTO> getAllUsers() {
        return userRepository.findAll().stream().map(userMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public UserResponseDTO updateUser(Integer id, UserRequestDTO userRequestDTO) {
        // Verificamos que el usuario exista
        User user = userRepository.findById(id).orElseThrow(
                () -> new UserExceptions.UserNotFound(Constants.USER_NOT_FOUND_BY_ID + id));

        // Validamos email único
        if (!user.getEmail().equals(userRequestDTO.getEmail())
                && userRepository.existsByEmail(userRequestDTO.getEmail())) {
            throw new UserExceptions.EmailAlready(Constants.EMAIL_ALREADY_EXISTS);
        }

        // Validamos username único
        if (!user.getUsername().equals(userRequestDTO.getUsername())
                && userRepository.existsByUsername(userRequestDTO.getUsername())) {
            throw new UserExceptions.UserAlready(Constants.USER_ALREADY_EXISTS);
        }

        // Actualizamos campos
        user.setName(userRequestDTO.getName());
        user.setUsername(userRequestDTO.getUsername());
        user.setEmail(userRequestDTO.getEmail());

        // Encriptamos la contraseña
        user.setPassword(passwordEncoder.encode(userRequestDTO.getPassword()));

        user.setUpdatedAt(new Date());

        User updatedUser = userRepository.save(user);
        return userMapper.toDTO(updatedUser);
    }

    @Override
    public void deleteUser(Integer id) {
        // Verificamos que el usuario exista
        User user = userRepository.findById(id).orElseThrow(
                () -> new UserExceptions.UserNotFound(Constants.USER_NOT_FOUND_BY_ID + id));

        // Soft Delete: desactivamos en lugar de eliminar
        user.setActive(false);
        user.setUpdatedAt(new Date());
        userRepository.save(user);
    }

    @Override
    public void activateUser(Integer id) {
        // Verificamos que el usuario exista
        User user = userRepository.findById(id).orElseThrow(
                () -> new UserExceptions.UserNotFound(Constants.USER_NOT_FOUND_BY_ID + id));

        // Activamos usuario
        user.setActive(true);
        user.setUpdatedAt(new Date());
        userRepository.save(user);
    }
}
