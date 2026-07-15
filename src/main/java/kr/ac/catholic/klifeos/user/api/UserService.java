package kr.ac.catholic.klifeos.user.api;

import kr.ac.catholic.klifeos.commom.response.GraphQLResponse;
import kr.ac.catholic.klifeos.user.dto.UserDTO;

public interface UserService {
    GraphQLResponse<UserDTO> getAllUsers(int page, int size);
}
