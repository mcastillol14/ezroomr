package ezroomr.ezroomr.mapper;

import java.text.SimpleDateFormat;
import java.util.Date;

import org.springframework.stereotype.Component;

import ezroomr.ezroomr.dto.UserRequestDTO;
import ezroomr.ezroomr.dto.UserResponseDTO;
import ezroomr.ezroomr.enums.Role;
import ezroomr.ezroomr.model.User;
import ezroomr.ezroomr.util.Constants;

@Component
public class UserMapper {

    private static final SimpleDateFormat dateFormat = new SimpleDateFormat(Constants.DATE_FORMAT);


    // Convertimos el usuario a un DTO para
    public User toEntity(UserRequestDTO dto) {
        User user = new User();
        user.setName(dto.getName());
        user.setUsername(dto.getUsername());
        user.setEmail(dto.getEmail());
        user.setPassword(dto.getPassword());
        user.setRole(Role.USER);
        user.setActive(true);
        user.setCreatedAt(new Date());
        user.setUpdatedAt(new Date());
        return user;
    }

    // Convertimos el usuario a un DTO para mostrarlo al cliente
    public UserResponseDTO toDTO(User user) {
        UserResponseDTO dto = new UserResponseDTO();
        dto.setId(user.getId());
        dto.setName(user.getName());
        dto.setUsername(user.getUsername());
        dto.setEmail(user.getEmail());
        dto.setRole(user.getRole().name());
        dto.setActive(user.isActive());
        dto.setCreatedAt(dateFormat.format(user.getCreatedAt()));
        dto.setUpdatedAt(dateFormat.format(user.getUpdatedAt()));
        return dto;
    }
}
