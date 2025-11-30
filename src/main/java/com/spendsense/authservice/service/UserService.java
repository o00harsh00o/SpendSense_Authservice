package com.spendsense.authservice.service;

import com.spendsense.authservice.common.LoggerFactory;
import com.spendsense.authservice.common.LoggerFactory.LogType;
import com.spendsense.authservice.dto.UserRequestDto;
import com.spendsense.authservice.dto.UserResponseDto;
import com.spendsense.authservice.entity.UserEntity;
import com.spendsense.authservice.exception.AppException;
import com.spendsense.authservice.exception.AppException.ErrorType;
import com.spendsense.authservice.mappers.UserMapper;
import com.spendsense.authservice.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
public class UserService {

	private final UserMapper userMapper;
	private final UserRepository userRepository;
	private final RedisService redisService;

	public UserService(UserRepository userRepository, UserMapper userMapper, RedisService redisService) {
		this.userRepository = userRepository;
		this.userMapper = userMapper;
		this.redisService = redisService;
	}

	public boolean isUserExistsByPhoneNumber(String phoneNumber) {
		return userRepository.existsByPhoneNumber(phoneNumber);
	}

	public String generateOtp(String phoneNumber) {
		String otp = String.valueOf((int) (Math.random() * 9000) + 1000);

		try {
			redisService.saveOtp(phoneNumber, otp);
		} catch (RuntimeException e) {
			LoggerFactory.getLogger(LogType.ERROR).log(
					"Error in generating OTP for phone Number: " + phoneNumber + " with message : " + e.getMessage());
			e.printStackTrace();
			throw new AppException(ErrorType.OTP_ERROR, "Some issue encountered while generating OTP",e);
		}

		return otp;

	}

	public void sendOtp(String phoneNumber, String otp) {
		System.out.println("Phone Number : " + phoneNumber + " OTP : " + otp);
	}
	
	public boolean validateOtp(String phoneNumber, String otp) {
		try {
			return Objects.equals(otp, redisService.getOtp(phoneNumber));
		} catch (RuntimeException e) {
			LoggerFactory.getLogger(LogType.ERROR).log(
					"Error in getting OTP for phone Number: " + phoneNumber + " with message : " + e.getMessage());
			e.printStackTrace();
			throw new AppException(ErrorType.OTP_ERROR, "Some issue encountered while validating OTP",e);
		}
	}

	public List<UserResponseDto> findAll() {
		return userRepository.findAll().stream().map(e -> {
			UserResponseDto d = new UserResponseDto();
			d.setId(e.getId());
			d.setName(e.getName());
			d.setEmail(e.getEmail());
			return d;
		}).collect(Collectors.toList());
	}

	public UserResponseDto create(UserRequestDto dto) {
		UserEntity e = new UserEntity();
		e.setName(dto.getName());
		e.setEmail(dto.getEmail());
		e = userRepository.save(e);

		return userMapper.toResponse(e);
	}
}
