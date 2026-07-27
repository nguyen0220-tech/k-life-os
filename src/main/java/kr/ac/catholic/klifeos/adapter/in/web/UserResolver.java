package kr.ac.catholic.klifeos.adapter.in.web;

import kr.ac.catholic.klifeos.adapter.in.dto.UserDTO;
import kr.ac.catholic.klifeos.adapter.in.web.mapperweb.UserWebMapper;
import kr.ac.catholic.klifeos.adapter.in.dto.GraphQLResponse;
import kr.ac.catholic.klifeos.adapter.in.dto.PageDetails;
import kr.ac.catholic.klifeos.core.usecase.port.in.usermanager.GetUserByIdUseCase;
import kr.ac.catholic.klifeos.core.usecase.port.in.usermanager.GetUsersUseCase;
import kr.ac.catholic.klifeos.core.usecase.result.UserResult;
import kr.ac.catholic.klifeos.core.wrapper.PageResult;
import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;

import java.util.List;
import java.util.stream.Collectors;

@Controller
@RequiredArgsConstructor
public class UserResolver {
    private final GetUsersUseCase getUsersUseCase;
    private final GetUserByIdUseCase getUserByIdUseCase;

    @QueryMapping
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public GraphQLResponse<UserDTO> users(@Argument int page, @Argument int size) {

        PageResult<UserResult> result = getUsersUseCase.execute(page, size);

        List<UserDTO> userDTOList = result.getResults().stream()
                .map(UserWebMapper::userDTO)
                .collect(Collectors.toList());

        return new GraphQLResponse<>(
                userDTOList,
                new PageDetails(result.getPage(), result.getSize(), result.isHasNext())
        );
    }

    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @QueryMapping
    public UserDTO user(@Argument Long id) {
        UserResult result = getUserByIdUseCase.execute(id);
        return UserWebMapper.userDTO(result);
    }
}
