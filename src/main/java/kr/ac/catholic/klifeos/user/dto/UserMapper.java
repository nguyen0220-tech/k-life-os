package kr.ac.catholic.klifeos.user.dto;

import kr.ac.catholic.klifeos.user.data.User;

public class UserMapper {
    public static UserDTO userToUserDTO(User user) {
        UserDTO userDTO = new UserDTO();
        userDTO.setId(user.getId());
        userDTO.setUsername(user.getUsername());
        userDTO.setFirstName(user.getFirstName());
        userDTO.setLastName(user.getLastName());
        userDTO.setEmail(user.getEmail());
        userDTO.setPhone(user.getPhone());
        userDTO.setRole(user.getRole());
        userDTO.setVisa(user.getVisa());
        userDTO.setVisaExpire(user.getVisaExpire());
        userDTO.setTopikLevel(user.getTopikLevel());
        userDTO.setGpa(user.getGpa());
        userDTO.setBlocked(userDTO.isBlocked());
        userDTO.setEnabled(user.isEnabled());
        userDTO.setCreatedAt(user.getCreatedAt());

        return userDTO;
    }
}
