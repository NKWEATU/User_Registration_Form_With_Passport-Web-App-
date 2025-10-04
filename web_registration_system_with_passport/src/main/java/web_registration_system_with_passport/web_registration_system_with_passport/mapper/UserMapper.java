package web_registration_system_with_passport.web_registration_system_with_passport.mapper;

import web_registration_system_with_passport.web_registration_system_with_passport.dto.UserDto;
import web_registration_system_with_passport.web_registration_system_with_passport.entity.User;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

public class UserMapper {

    private UserMapper() {
        // prevent instantiation
    }

    public static UserDto mapToUserDto(User user) {
        UserDto userDto = new UserDto();
        userDto.setId(user.getId());
        userDto.setFirstName(user.getFirstName());
        userDto.setLastName(user.getLastName());
        userDto.setPhoneNumber(user.getPhoneNumber());
        userDto.setEmail(user.getEmail());

        // Set image bytes to the dto (you can't set a MultipartFile here)
        userDto.setPassportImageBytes(user.getPassportImage());

        return userDto;
    }

    public static User mapToUser(UserDto userDto) {
        byte[] imageBytes = null;

        MultipartFile uploadedFile = userDto.getPassportImage();
        try {
            if (uploadedFile != null && !uploadedFile.isEmpty()) {
                imageBytes = uploadedFile.getBytes();
            } else if (userDto.getPassportImageBytes() != null) {
                imageBytes = userDto.getPassportImageBytes(); // fallback
            }
        } catch (IOException e) {
            e.printStackTrace(); // Consider proper logging
        }

        return new User(
                userDto.getId(),
                userDto.getFirstName(),
                userDto.getLastName(),
                userDto.getPhoneNumber(),
                userDto.getEmail(),
                imageBytes
        );
    }
}
