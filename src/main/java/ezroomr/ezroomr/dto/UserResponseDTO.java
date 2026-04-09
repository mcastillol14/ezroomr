package ezroomr.ezroomr.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserResponseDTO {
    private Integer id;
    private String name;
    private String username;
    private String email;
    private String role;
    private boolean isActive;
    private String createdAt;
    private String updatedAt;
    
}
