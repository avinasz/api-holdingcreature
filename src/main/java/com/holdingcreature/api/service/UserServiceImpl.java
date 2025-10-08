package com.holdingcreature.api.service;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.apache.shiro.crypto.RandomNumberGenerator;
import org.apache.shiro.crypto.SecureRandomNumberGenerator;
import org.apache.shiro.crypto.hash.DefaultHashService;
import org.apache.shiro.crypto.hash.Hash;
import org.apache.shiro.crypto.hash.HashRequest;
import org.apache.shiro.crypto.hash.Sha256Hash;
import org.apache.shiro.crypto.hash.SimpleHashRequest;
import org.apache.shiro.util.ByteSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.holdingcreature.api.constant.ErrorCode;
import com.holdingcreature.api.exception.InvalidDataException;
import com.holdingcreature.api.exception.NotFoundException;
import com.holdingcreature.api.model.User;
import com.holdingcreature.api.repository.UserRepository;
import com.holdingcreature.api.util.MiscUtil;
import com.holdingcreature.api.util.PasswordValidator;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
import io.jsonwebtoken.Jwts;
@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final String baseSalt;
    private final Integer numberOfIterations;
    private final String jwtKey;
   // private final SmsService smsService;
   // @Autowired
   // private OtpRepository otpRepository;

    @Autowired
    private MiscUtil miscUtil;
    
    @Value("${path.image}")
    private String imageUploadPath;


    @Autowired
    public UserServiceImpl(UserRepository userRepository, @Value("${baseSalt}") String baseSalt,
                           @Value("#{T(java.lang.Integer).parseInt('${numberOfIterations}')}") Integer numberOfIterations,
                            @Value("${jwtKey}") String jwtKey) {
        this.userRepository = userRepository;
        this.baseSalt = baseSalt;
        this.numberOfIterations = numberOfIterations;
        this.jwtKey = jwtKey;
       // this.smsService = smsService;
    }
//
    @Transactional(readOnly = true)
    public User getUserByUsername(String username) {
        User user = userRepository.getUserByUsername(username);
        if (user == null) {
            throw new NotFoundException(ErrorCode.NOT_FOUND.getCode(), ErrorCode.NOT_FOUND.name(), ErrorCode.NOT_FOUND.getMessage());
        }
        return user;
    }

    @Transactional
    public User saveUser(User user) {
        RandomNumberGenerator randomNumberGenerator = new SecureRandomNumberGenerator();
        if (user.getSalt() == null) {
            String userSalt = randomNumberGenerator.nextBytes().toBase64();
            user.setSalt(userSalt);
            user.setPassword(hashPassword(userSalt, user.getPassword()));
        } else {
            user.setPassword(hashPassword(user.getSalt(), user.getPassword()));
        }
        return userRepository.save(user);
    }

    @Transactional
    public void deleteUser(String id) {
        userRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public Page<User> getUsers(int pageNumber, int perPage, Map<String, String> sortingParameters) {
        List<Sort.Order> sortOrders = new ArrayList<Sort.Order>();
        for (Map.Entry<String, String> pair : sortingParameters.entrySet()) {
            if (pair.getValue().equalsIgnoreCase("asc") || pair.getValue().equalsIgnoreCase("desc")) {
                Sort.Order sortOrder = new Sort.Order(
                        pair.getValue().equalsIgnoreCase("asc") ? Direction.ASC : Direction.DESC, pair.getKey());
                sortOrders.add(sortOrder);
            }
        }
        Pageable pageable = null;
        if (!sortOrders.isEmpty()) {
            Sort sort = Sort.by(sortOrders);
            pageable = PageRequest.of(pageNumber, perPage, sort);
        } else {
            Sort.Order sortOrder = new Sort.Order(Direction.ASC, "id");
            sortOrders.add(sortOrder);
            Sort sort = Sort.by(sortOrders);
            pageable = PageRequest.of(pageNumber, perPage, sort);
        }
        return userRepository.findAll(pageable);
    }

    public String hashPassword(String userSalt, String enteredPassword) {
        ByteSource baseSaltByte = ByteSource.Util.bytes(this.baseSalt);
        DefaultHashService hasher = new DefaultHashService();
        hasher.setPrivateSalt(baseSaltByte);
        ByteSource salt = ByteSource.Util.bytes(userSalt);
        HashRequest request = new SimpleHashRequest(Sha256Hash.ALGORITHM_NAME, ByteSource.Util.bytes(enteredPassword),
                salt, this.numberOfIterations);
        Hash response = hasher.computeHash(request);
        return response.toHex();
    }

    @Transactional(readOnly = true)
    public User getUserById(String id) {
        Optional<User> user = userRepository.findById(id);
        System.out.println(user.isPresent());
        if (user.isPresent()) {
            return user.get();
        }
        throw new NotFoundException(ErrorCode.NOT_FOUND.getCode(), ErrorCode.NOT_FOUND.name(), String.format(ErrorCode.NOT_FOUND.getMessage(), "UserId"));
    }

    @Transactional(readOnly = true)
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Transactional(readOnly = true)
    public User getUserByUsernameAndPassword(String username, String password) {
        User user = getUserByUsername(username);
        if (user != null && user.getPassword().equals(hashPassword(user.getSalt(), password))) {
            return user;
        }
        return null;
    }

    @Override
    public Boolean userExistByUsername(String username) {
        User user = userRepository.getUserByUsername(username);
        return user != null;
    }

    @Transactional(readOnly = true)
    public User login(String username, String password) {
        User user = getUserByUsername(username);
        if (user != null && user.getPassword().equals(hashPassword(user.getSalt(), password))) {
            user.getPetBusiness();
            return user;
        }
        throw new InvalidDataException(ErrorCode.INVALID_CREDENTIAL.getCode(), ErrorCode.INVALID_CREDENTIAL.name(),
                ErrorCode.INVALID_CREDENTIAL.getMessage());
    }

    @Transactional
    @Override
    public User changePassword(String userId, String oldPassword, String newPassword) {
        User user = getUserById(userId);
        if (user != null) {
            if (!PasswordValidator.isValidPassword(newPassword)) {
                throw new InvalidDataException(ErrorCode.PASSWORD_QUALITY_NOT_MET.getCode(),
                        ErrorCode.PASSWORD_QUALITY_NOT_MET.name(), ErrorCode.PASSWORD_QUALITY_NOT_MET.getMessage());
            }
            String userOldPassword = user.getPassword();
            String userEnteredNewPassword = hashPassword(user.getSalt(), newPassword);
            if (userOldPassword.equals(hashPassword(user.getSalt(), oldPassword))) {
                user.setPassword(userEnteredNewPassword);
                return user;
            } else {
                throw new InvalidDataException(ErrorCode.INVALID_CREDENTIAL.getCode(),
                        ErrorCode.INVALID_CREDENTIAL.name(), ErrorCode.INVALID_CREDENTIAL.getMessage());
            }
        }
        throw new NotFoundException(ErrorCode.NOT_FOUND.getCode(), ErrorCode.NOT_FOUND.name(),
                String.format(ErrorCode.NOT_FOUND.getMessage(), "userName"));
    }

	@Override
	 public String verifyJwt(String token) {
        Jws<Claims> claims = Jwts.parser()
                .setSigningKey(jwtKey.getBytes())
                .parseClaimsJws(token);
        return claims.getBody().getSubject();
    }

	@Override
	public User verifyAccount(String username, String clientId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public User upLoadImage(String userId, MultipartFile imageFile) throws IOException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public User uploadCover(String userId, MultipartFile coverImage) throws IOException {
		// TODO Auto-generated method stub
		return null;
	}

	

	

//    @Override
//    public User verifyAccount(String username, String clientId) {
//        User user = getUserByUsername(username);
//        if (user != null) {
//            String code = "0000";
//            Otp otp = new Otp();
//            otp.setId(miscUtil.generateId());
//            otp.setClientId(clientId);
//            otp.setPhoneNumber(user.getPhoneNumber());
//            otp.setCode(code);
//            otp.setCreated(LocalDateTime.now());
//            SmsResponse smsResponse = null;
//            try {
//                smsResponse = smsService.sendSms(user.getPhoneNumber(), code);
//            } catch (JsonProcessingException e) {
//                e.printStackTrace();
//            }
//            if (smsResponse.getResponseCode() == 200) {
//                otpRepository.save(otp);
//            } else {
//                SError sparrowError = SError.getErrorDetail(smsResponse.getResponseCode());
//                if (sparrowError != null) {
//                    throw new OtpException(sparrowError.getCode(), sparrowError.getErrorDescription(),
//                            ErrorCode.INTERNAL_SERVER_ERROR.getMessage());
//                }
//            }
//            return user;
//        }
//        throw new NotFoundException(ErrorCode.NOT_FOUND.getCode(), ErrorCode.NOT_FOUND.name(),
//                String.format(ErrorCode.NOT_FOUND.getMessage(), "userName"));
//    }
//
//    @Transactional
//    public User verifyCode(String username, VerifyCodeDto verifyCodeDto) {
//        User user = getUserByUsername(username);
//        if (user != null) {
//            OtpVerifyRequestDto otpVerifyRequestDto = new OtpVerifyRequestDto();
//            otpVerifyRequestDto.setClientId(verifyCodeDto.getClientId());
//            otpVerifyRequestDto.setCode(verifyCodeDto.getCode());
//            otpVerifyRequestDto.setPhoneNumber(user.getPhoneNumber());
//            boolean otpVerified = smsService.verifyOtp(otpVerifyRequestDto);
//            // if(true)
//            if (otpVerified) {
//                return user;
//            } else {
//                throw new OtpException(ErrorCode.INVALID_OTP.getCode(), ErrorCode.INVALID_OTP.name(),
//                        String.format(ErrorCode.NOT_FOUND.getMessage(), "otp"));
//            }
//        } else
//            throw new NotFoundException(ErrorCode.NOT_FOUND.getCode(), ErrorCode.NOT_FOUND.name(),
//                    String.format(ErrorCode.NOT_FOUND.getMessage(), "user"));
//    }
//
//    @Transactional
//    public User resetPassword(String username, ResetPasswordDto resetPasswordDto) {
//        User user = getUserByUsername(username);
//        if (user != null) {
//            if (!PasswordValidator.isValidPassword(resetPasswordDto.getNewPassword())) {
//                throw new InvalidDataException(ErrorCode.PASSWORD_QUALITY_NOT_MET.getCode(),
//                        ErrorCode.PASSWORD_QUALITY_NOT_MET.name(), ErrorCode.PASSWORD_QUALITY_NOT_MET.getMessage());
//            }
//            user.setPassword(hashPassword(user.getSalt(), resetPasswordDto.getNewPassword()));
//            return user;
//        } else {
//            throw new NotFoundException(ErrorCode.NOT_FOUND.getCode(), ErrorCode.NOT_FOUND.name(),
//                    String.format(ErrorCode.NOT_FOUND.getMessage(), "user"));
//        }
//    }
//
//    @Transactional
//    public User updateGeneralInformation(String userId, UserGeneralInfoDto userGeneralInfo) {
//        Optional<User> user = userRepository.findById(userId);
//        if (user.isPresent()) {
//            User userToBeUpdated = user.get();
//            userToBeUpdated.setPhoneNumber(userGeneralInfo.getPhoneNumber());
//            userToBeUpdated.setName(userGeneralInfo.getName());
//            return userToBeUpdated;
//        }
//        throw new NotFoundException(ErrorCode.NOT_FOUND.getCode(), ErrorCode.NOT_FOUND.name(),
//                String.format(ErrorCode.NOT_FOUND.getMessage(), "UserId"));
//    }
//
//
//    public String verifyJwt(String token) {
//        Jws<Claims> claims = Jwts.parser()
//                .setSigningKey(jwtKey.getBytes())
//                .parseClaimsJws(token);
//        return claims.getBody().getSubject();
//    }
//    
//    @Override
//    public User upLoadImage(String userId, MultipartFile imageFile) throws IOException {
//
//        User user = userRepository.findByUserId(userId);
//        if (!(user == null || user.toString().isEmpty())) {
//            if(imageFile!=null) {
//            	if(isImageValid(imageFile)) {
//           		 String imagePath = writeImage(imageFile);
//                    user.setProfilePicUrl(imagePath);
//                    userRepository.save(user);
//                    return user;
//            	}
//                throw  new IllegalAttemptException(ErrorCode.INVALID_DATA.getCode(),ErrorCode.INVALID_DATA.name(),String.format(ErrorCode.INVALID_DATA.getMessage(),"Name"));
//            }
//        }
//        throw  new DuplicateValueException(ErrorCode.ALREADY_EXISTS.getCode(),ErrorCode.ALREADY_EXISTS.name(),String.format(ErrorCode.ALREADY_EXISTS.getMessage(),"Name"));
//
//    }
//    
//    @Override
//	public User uploadCover(String userId, MultipartFile coverImage) throws IOException {
//		 User user = userRepository.findByUserId(userId);
//	        if (!(user == null || user.toString().isEmpty())) {
//	            if(coverImage!=null) {
//	            	if(isImageValid(coverImage)) {
//	           		 String imagePath = writeImage(coverImage);
//	                    user.setCoverPicUrl(imagePath);
//	                    userRepository.save(user);
//	                    return user;
//	            	}
//	                throw  new IllegalAttemptException(ErrorCode.INVALID_DATA.getCode(),ErrorCode.INVALID_DATA.name(),String.format(ErrorCode.INVALID_DATA.getMessage(),"Name"));
//	            }
//	        }
//	        throw  new DuplicateValueException(ErrorCode.ALREADY_EXISTS.getCode(),ErrorCode.ALREADY_EXISTS.name(),String.format(ErrorCode.ALREADY_EXISTS.getMessage(),"Name"));
//	}
//
//    public String writeImage(MultipartFile image) throws IOException {
//        if (image.getSize() != 0) {
//            String imagePath = imageUploadPath + image.getOriginalFilename();
//            try (InputStream inputStream = image.getInputStream()) {
//                Files.copy(inputStream, Paths.get(imagePath),
//                        StandardCopyOption.REPLACE_EXISTING);
//            }
//            return imagePath;
//        }
//        return "";
//    }
//    
//    public boolean isImageValid(MultipartFile file) {
//    	final Tika tika = new Tika();
//    	try {
//    		String dataType = tika.detect(file.getInputStream());
//    		if(dataType.startsWith("image/")) {
//    			if(isSafeImage(file)){
//    				return true;
//    			}
//    		}
//    	}catch(IOException exception) {
//    		System.out.println("IMAGE SEEMS NOT VALID"+exception.getMessage());
//    	}
//    	return false;
//    	
//    }
//    
//    public boolean isSafeImage(MultipartFile file) {
//    	boolean isSizeCorrect = file.getSize() <= 6 * 1024 * 1024; //6MB
//    	
//    	return isSizeCorrect;
//    }
}
