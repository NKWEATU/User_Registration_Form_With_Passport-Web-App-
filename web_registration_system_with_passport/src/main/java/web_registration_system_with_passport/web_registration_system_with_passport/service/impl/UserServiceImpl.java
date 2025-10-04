package web_registration_system_with_passport.web_registration_system_with_passport.service.impl;

import org.springframework.stereotype.Service;
import web_registration_system_with_passport.web_registration_system_with_passport.dto.UserDto;
import web_registration_system_with_passport.web_registration_system_with_passport.entity.User;
import web_registration_system_with_passport.web_registration_system_with_passport.mapper.UserMapper;
import web_registration_system_with_passport.web_registration_system_with_passport.repository.UserRepository;
import web_registration_system_with_passport.web_registration_system_with_passport.service.UserService;

@Service
public class UserServiceImpl implements UserService {


    private final UserRepository userRepository;


    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public void createUser(UserDto userDto) {
        User user = UserMapper.mapToUser(userDto);
        userRepository.save(user);
    }

}
