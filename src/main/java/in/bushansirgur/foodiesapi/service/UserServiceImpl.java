package in.bushansirgur.foodiesapi.service;

import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import in.bushansirgur.foodiesapi.entity.UserEntity;
import in.bushansirgur.foodiesapi.io.UserRequest;
import in.bushansirgur.foodiesapi.io.UserResponse;
import in.bushansirgur.foodiesapi.repository.UserRepository;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class UserServiceImpl implements UserService {

  final private UserRepository userRepo;
  private final PasswordEncoder passwordEncoder;
  private final AuthenticationFacade authenticationFacade;

  @Override
  public UserResponse registerUser(UserRequest request) {
    if (userRepo.findByEmail(request.getEmail()).isPresent()) {
      throw new RuntimeException("User Already Exist. Try on different Email");
    }
    UserEntity newUser = convertToEntity(request);
    newUser = userRepo.save(newUser);
    return convertToResponse(newUser);
  }

  private UserEntity convertToEntity(UserRequest request) {
    return UserEntity.builder()
        .email(request.getEmail())
        .password(passwordEncoder.encode(request.getPassword()))
        .name(request.getName()).build();
  }

  private UserResponse convertToResponse(UserEntity entity) {
    return UserResponse.builder()
        .email(entity.getEmail())
        .name(entity.getName())
        .id(entity.getId()).build();
  }

  @Override
  public String findByUserId() {
    String logginUserEmail = authenticationFacade.getAuthentication().getName();
    UserEntity logginUser = userRepo.findByEmail(logginUserEmail).orElseThrow(()->new UsernameNotFoundException("User Not Found"));
    return logginUser.getId();
  }
}
