package com.example.bankcards.util.mappers;

import com.example.bankcards.dto.user.RegisterForm;
import com.example.bankcards.dto.user.UserDto;
import com.example.bankcards.dto.user.UserDto.UserDtoBuilder;
import com.example.bankcards.dto.user.UserUpdateDto;
import com.example.bankcards.entity.BankCard;
import com.example.bankcards.entity.User;
import com.example.bankcards.entity.User.UserBuilder;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-03-25T18:28:22+0300",
    comments = "version: 1.4.2.Final, compiler: javac, environment: Java 21.0.10 (Oracle Corporation)"
)
@Component
public class UserMapperImpl implements UserMapper {

    @Override
    public User toUser(RegisterForm registerForm) {
        if ( registerForm == null ) {
            return null;
        }

        UserBuilder user = User.builder();

        user.firstName( registerForm.getFirstName() );
        user.lastName( registerForm.getLastName() );
        user.email( registerForm.getEmail() );
        user.password( registerForm.getPassword() );

        return user.build();
    }

    @Override
    public UserDto toUserDto(User user) {
        if ( user == null ) {
            return null;
        }

        UserDtoBuilder userDto = UserDto.builder();

        userDto.firstName( user.getFirstName() );
        userDto.lastName( user.getLastName() );
        userDto.email( user.getEmail() );
        userDto.role( user.getRole() );
        userDto.state( user.getState() );

        return userDto.build();
    }

    @Override
    public User fromUserUpdateDto(UserUpdateDto userUpdateDto) {
        if ( userUpdateDto == null ) {
            return null;
        }

        UserBuilder user = User.builder();

        user.firstName( userUpdateDto.getFirstName() );
        user.lastName( userUpdateDto.getLastName() );
        user.email( userUpdateDto.getEmail() );
        user.role( userUpdateDto.getRole() );
        user.state( userUpdateDto.getState() );

        return user.build();
    }

    @Override
    public User merge(User target, User source) {
        if ( source == null ) {
            return null;
        }

        if ( source.getUserId() != null ) {
            target.setUserId( source.getUserId() );
        }
        if ( source.getFirstName() != null ) {
            target.setFirstName( source.getFirstName() );
        }
        if ( source.getLastName() != null ) {
            target.setLastName( source.getLastName() );
        }
        if ( source.getEmail() != null ) {
            target.setEmail( source.getEmail() );
        }
        if ( source.getPassword() != null ) {
            target.setPassword( source.getPassword() );
        }
        if ( source.getRole() != null ) {
            target.setRole( source.getRole() );
        }
        if ( source.getState() != null ) {
            target.setState( source.getState() );
        }
        if ( source.getConfirmUUID() != null ) {
            target.setConfirmUUID( source.getConfirmUUID() );
        }
        if ( source.getCreatedAt() != null ) {
            target.setCreatedAt( source.getCreatedAt() );
        }
        if ( target.getBankCards() != null ) {
            target.getBankCards().clear();
            List<BankCard> list = source.getBankCards();
            if ( list != null ) {
                target.getBankCards().addAll( list );
            }
        }

        return target;
    }
}
