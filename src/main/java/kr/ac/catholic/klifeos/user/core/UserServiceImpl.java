package kr.ac.catholic.klifeos.user.core;

import kr.ac.catholic.klifeos.commom.response.GraphQLResponse;
import kr.ac.catholic.klifeos.commom.response.PageDetails;
import kr.ac.catholic.klifeos.user.api.UserService;
import kr.ac.catholic.klifeos.user.data.User;
import kr.ac.catholic.klifeos.user.data.UserRepository;
import kr.ac.catholic.klifeos.user.dto.UserDTO;
import kr.ac.catholic.klifeos.user.dto.UserMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public GraphQLResponse<UserDTO> getAllUsers(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "id"));
        Page<User> pages = userRepository.findAll(pageable);

        Page<UserDTO> userDTOPageDTO = pages.map(UserMapper::userToUserDTO);
        List<UserDTO> userDTOList = userDTOPageDTO.getContent();

        return new GraphQLResponse<>(
                userDTOList,
                new PageDetails(page, size, pages.hasNext()));
    }
}
