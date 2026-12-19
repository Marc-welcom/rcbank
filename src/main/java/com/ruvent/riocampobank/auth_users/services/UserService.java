package com.ruvent.riocampobank.auth_users.services;

import com.ruvent.riocampobank.auth_users.dtos.UpdatePasswordRequest;
import com.ruvent.riocampobank.auth_users.dtos.UserDTO;
import com.ruvent.riocampobank.auth_users.entity.User;
import com.ruvent.riocampobank.res.Response;
import org.springframework.data.domain.Page;
import org.springframework.web.multipart.MultipartFile;

public interface UserService {

    User getCurrentLoggedInUser();

    Response<UserDTO> getMyProfile();

    Response<Page<UserDTO>> getAllUsers(int page, int size);

    Response<?> updatePassword(UpdatePasswordRequest updatePasswordRequest);

    Response<?> uploadProfilePicture(MultipartFile file);
}
