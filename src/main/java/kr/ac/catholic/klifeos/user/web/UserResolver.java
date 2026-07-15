package kr.ac.catholic.klifeos.user.web;

import kr.ac.catholic.klifeos.commom.response.GraphQLResponse;
import kr.ac.catholic.klifeos.user.api.UserService;
import kr.ac.catholic.klifeos.user.dto.UserDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
public class UserResolver {
    private final UserService userService;

    @QueryMapping
    public GraphQLResponse<UserDTO> users(@Argument int page, @Argument int size) {
        return userService.getAllUsers(page, size);
    }
}
