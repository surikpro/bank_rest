package com.example.bankcards.service.impl;

import com.example.bankcards.dto.bankCard.BankCardDto;
import com.example.bankcards.dto.user.UserDto;
import com.example.bankcards.dto.user.UserUpdateDto;
import com.example.bankcards.entity.User;
import com.example.bankcards.exception.UserFoundNotException;
import com.example.bankcards.repository.BankCardRepository;
import com.example.bankcards.repository.UserRepository;
import com.example.bankcards.service.UsersService;
import com.example.bankcards.util.mappers.BankCardMapper;
import com.example.bankcards.util.mappers.UserMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UsersServiceImpl implements UsersService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final BankCardRepository bankCardRepository;
    private final BankCardMapper bankCardMapper;

    @Override
    public List<BankCardDto> findAllBankCardsOfUser(Long userId) {
        return Optional.of(userId)
                .map(bankCardRepository::findAllByUserUserId)
                .filter(list -> !list.isEmpty())
                .orElseGet(Collections::emptyList)
                .stream()
                .map(bankCardMapper::toBankCardDto)
                .collect(Collectors.toList());
    }

    // TODO not finished yet
    @Override
    public List<BankCardDto> assignBankCardToUser(Long taskId, Long newUserId) {
        return null;
    }

    @Override
    public UserDto findUserByUserId(Long userId) {
        return Optional.of(userId)
                .map(userRepository::findById)
                .filter(Optional::isPresent)
                .map(Optional::get)
                .map(userMapper::toUserDto)
                .orElseThrow(() -> new UserFoundNotException(userId));
    }

    @Override
    public UserDto update(Long userId, UserUpdateDto userUpdateDto) {
        return userMapper.toUserDto(
                Optional.of(userUpdateDto)
                        .map(userMapper::fromUserUpdateDto)
                        .map(it -> userMapper.merge(userRepository.findById(userId).get(), it))
                        .map(userRepository::save)
                        .orElseThrow(() -> new UserFoundNotException(userId)));
    }

    @Override
    public void delete(Long userId) {
        final User userToDelete = userRepository.findById(userId)
                .orElseThrow(() -> new UserFoundNotException(userId));
        userRepository.delete(userToDelete);
    }
}
