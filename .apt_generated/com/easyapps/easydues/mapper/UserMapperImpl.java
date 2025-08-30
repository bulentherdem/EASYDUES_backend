package com.easyapps.easydues.mapper;

import com.easyapps.easydues.dto.UserDTO;
import com.easyapps.easydues.model.User;
import javax.annotation.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-30T21:27:58+0300",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 1.4.200.v20220802-0458, environment: Java 19 (Oracle Corporation)"
)
@Component
public class UserMapperImpl implements UserMapper {

    @Override
    public UserDTO toDTO(User user) {
        if ( user == null ) {
            return null;
        }

        UserDTO userDTO = new UserDTO();

        userDTO.setPrimaryPhone( user.getPhoneNumber1() );
        userDTO.setSecondaryPhone( user.getPhoneNumber2() );
        userDTO.setRole( user.getUserType() );
        userDTO.setLoginTime( user.getLastLoginAt() );
        userDTO.setEmail( user.getEmail() );
        userDTO.setFullName( user.getFullName() );
        userDTO.setId( user.getId() );

        return userDTO;
    }

    @Override
    public User toEntity(UserDTO dto) {
        if ( dto == null ) {
            return null;
        }

        User user = new User();

        user.setPhoneNumber1( dto.getPrimaryPhone() );
        user.setPhoneNumber2( dto.getSecondaryPhone() );
        user.setUserType( dto.getRole() );
        user.setLastLoginAt( dto.getLoginTime() );
        user.setId( dto.getId() );
        user.setFullName( dto.getFullName() );
        user.setEmail( dto.getEmail() );

        return user;
    }
}
