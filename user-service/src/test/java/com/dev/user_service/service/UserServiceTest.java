package com.dev.user_service.service;

import com.dev.user_service.DTO.CreateUserDTO;
import com.dev.user_service.DTO.ResponseUserAuthDTO;
import com.dev.user_service.DTO.ResponseUserDTO;
import com.dev.user_service.DTO.UpdateUserDTO;
import com.dev.user_service.entity.User;
import com.dev.user_service.repository.UserRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private BCryptPasswordEncoder passwordEncoder;

    @InjectMocks
    private UserService userService;

    @Captor
    private ArgumentCaptor<User> userArgumentCaptor;

    @Captor
    private ArgumentCaptor<UUID> uuidArgumentCaptor;

    @Nested
    class CreateUser {

        @Test
        @DisplayName("Should create a user successfully")
        void shouldCreateAUser() {
            // Arrange
            User user = User
                    .builder()
                    .name("testUser")
                    .email("teste@email.com")
                    .password(passwordEncoder.encode("testPassword"))
                    .build();

            doReturn(user).when(userRepository).save(userArgumentCaptor.capture());

            CreateUserDTO userDTO = new CreateUserDTO(
                    "testUser",
                    "teste@email.com",
                    "testPassword"
            );

            // Act
            ResponseUserDTO userOutput = userService.createUser(userDTO);

            // Assert
            User capturedUser = userArgumentCaptor.getValue();

            assertEquals(user.getName(), capturedUser.getName());
            assertEquals(user.getEmail(), capturedUser.getEmail());
            assertEquals(user.getPassword(), capturedUser.getPassword());

            assertNotNull(userOutput);
            assertEquals(user.getId(), userOutput.id());
            assertEquals(capturedUser.getId(), userOutput.id());
            assertEquals(capturedUser.getName(), userOutput.name());
            assertEquals(capturedUser.getEmail(), userOutput.email());
            verify(userRepository, times(1)).save(capturedUser);
        }

        @Test
        @DisplayName("Should throw an exception when user already exists")
        void shouldThrowExceptionWhenUserAlreadyExists() {
            // Arrange
            CreateUserDTO userDTO = new CreateUserDTO(
                    "testUser",
                    "teste@email.com",
                    "testPassword"
            );

            doThrow(new RuntimeException("User already exists"))
                    .when(userRepository)
                    .save(any());

            // Act + Assert
            assertThrows(RuntimeException.class, () -> userService.createUser(userDTO));
            verify(userRepository, times(1)).save(any());
        }
    }

    @Nested
    class GetUserById {

        @Test
        @DisplayName("Should get a user by id successfully")
        void shouldGetUserByIdSuccessfully() {
            // Arrange
            User user = User
                    .builder()
                    .name("testUser")
                    .email("teste@email.com")
                    .password(passwordEncoder.encode("testPassword"))
                    .build();

            doReturn(Optional.of(user)).when(userRepository).findById(uuidArgumentCaptor.capture());

            // Act
            ResponseUserDTO outputUser = userService.getUserById(user.getId());

            // Assert
            assertNotNull(outputUser);
            assertEquals(user.getId(), outputUser.id());
            assertEquals(user.getId(), uuidArgumentCaptor.getValue());
            assertEquals(user.getName(), outputUser.name());
            verify(userRepository, times(1)).findById(uuidArgumentCaptor.getValue());
        }

        @Test
        @DisplayName("Should throw an exception when user is not found")
        void shouldThrowExceptionWhenUserNotFound() {
            // Arrange
            UUID userId = UUID.randomUUID();
            doReturn(Optional.empty()).when(userRepository).findById(uuidArgumentCaptor.capture());

            // Act + Assert
            assertThrows(RuntimeException.class, () -> userService.getUserById(userId));
            verify(userRepository, times(1)).findById(uuidArgumentCaptor.getValue());
        }
    }

    @Nested
    class GetAllUsers {

        @Test
        @DisplayName("Should get all users successfully")
        void shouldGetAllUsersSuccessfully() {
            // Arrange
            User user1 = User
                    .builder()
                    .name("testUser1")
                    .email("teste1@email.com")
                    .password(passwordEncoder.encode("testPassword1"))
                    .build();

            User user2 = User
                    .builder()
                    .name("testUser2")
                    .email("teste2@email.com")
                    .password(passwordEncoder.encode("testPassword2"))
                    .build();

            List<User> userList = List.of(user1, user2);

            doReturn(userList).when(userRepository).findAll();

            // Act
            List<ResponseUserDTO> users = userService.getAllUsers();

            // Assert
            assertNotNull(users);
            assertEquals(2, users.size());
            assertEquals(user1.getId(), users.get(0).id());
            assertEquals(user1.getName(), users.get(0).name());
            assertEquals(user1.getEmail(), users.get(0).email());
            assertEquals(user2.getId(), users.get(1).id());
            assertEquals(user2.getName(), users.get(1).name());
            assertEquals(user2.getEmail(), users.get(1).email());
            verify(userRepository, times(1)).findAll();
        }

        @Test
        @DisplayName("Should throw an exception when no users are found")
        void shouldThrowExceptionWhenNoUsersFound() {
            // Arrange
            doReturn(List.of()).when(userRepository).findAll();

            // Act + Assert
            assertThrows(RuntimeException.class, () -> userService.getAllUsers());
            verify(userRepository, times(1)).findAll();
        }
    }

    @Nested
    class UpdateUser {

        @Test
        @DisplayName("Should update user name successfully")
        void shouldUpdateUserNameSuccessfully() {
            // Arrange
            User user = User
                    .builder()
                    .name("oldName")
                    .email("teste@email.com")
                    .password(passwordEncoder.encode("testPassword"))
                    .build();

            UpdateUserDTO updatedUserDTO = new UpdateUserDTO(
                    "newName",
                    ""
            );

            doReturn(Optional.of(user)).when(userRepository).findById(uuidArgumentCaptor.capture());
            doReturn(user).when(userRepository).save(userArgumentCaptor.capture());

            // Act
            userService.updateUser(user.getId(), updatedUserDTO);

            // Assert
            UUID idCaptured = uuidArgumentCaptor.getValue();
            User userCaptured = userArgumentCaptor.getValue();

            assertEquals(user.getId(), idCaptured);
            assertEquals(user.getId(), userCaptured.getId());
            assertEquals("newName", userCaptured.getName());
            assertEquals("teste@email.com", userCaptured.getEmail());
            verify(userRepository, times(1)).findById(idCaptured);
            verify(userRepository, times(1)).save(userCaptured);
        }

        @Test
        @DisplayName("Should update user email successfully")
        void shouldUpdateUserEmailSuccessfully() {
            // Arrange
            User user = User
                    .builder()
                    .name("oldName")
                    .email("teste@email.com")
                    .password(passwordEncoder.encode("testPassword"))
                    .build();

            UpdateUserDTO updatedUserDTO = new UpdateUserDTO(
                    "",
                    "newemail@email.com"
            );

            doReturn(Optional.of(user)).when(userRepository).findById(uuidArgumentCaptor.capture());
            doReturn(user).when(userRepository).save(userArgumentCaptor.capture());

            // Act
            userService.updateUser(user.getId(), updatedUserDTO);

            // Assert
            UUID idCaptured = uuidArgumentCaptor.getValue();
            User userCaptured = userArgumentCaptor.getValue();

            assertEquals(user.getId(), idCaptured);
            assertEquals(user.getId(), userCaptured.getId());
            assertEquals("oldName", userCaptured.getName());
            assertEquals("newemail@email.com", userCaptured.getEmail());
            verify(userRepository, times(1)).findById(idCaptured);
            verify(userRepository, times(1)).save(userCaptured);
        }

        @Test
        @DisplayName("Should update both name and email successfully")
        void shouldUpdateBothNameAndEmailSuccessfully() {
            // Arrange
            User user = User
                    .builder()
                    .name("oldName")
                    .email("teste@email.com")
                    .password(passwordEncoder.encode("testPassword"))
                    .build();

            UpdateUserDTO updatedUserDTO = new UpdateUserDTO(
                    "newname",
                    "newemail@email.com"
            );

            doReturn(Optional.of(user)).when(userRepository).findById(uuidArgumentCaptor.capture());
            doReturn(user).when(userRepository).save(userArgumentCaptor.capture());

            // Act
            userService.updateUser(user.getId(), updatedUserDTO);

            // Assert
            UUID idCaptured = uuidArgumentCaptor.getValue();
            User userCaptured = userArgumentCaptor.getValue();

            assertEquals(user.getId(), idCaptured);
            assertEquals(user.getId(), userCaptured.getId());
            assertEquals("newname", userCaptured.getName());
            assertEquals("newemail@email.com", userCaptured.getEmail());
            verify(userRepository, times(1)).findById(idCaptured);
            verify(userRepository, times(1)).save(userCaptured);
        }

        @Test
        @DisplayName("Should throw an exception when user is not found")
        void shouldThrowExceptionWhenUserNotFound() {
            // Arrange
            UUID userId = UUID.randomUUID();
            doReturn(Optional.empty()).when(userRepository).findById(uuidArgumentCaptor.capture());

            UpdateUserDTO updateDTO = new UpdateUserDTO("newName", "newemail@email.com");

            // Act + Assert
            assertThrows(RuntimeException.class, () -> userService.updateUser(userId, updateDTO));
            verify(userRepository, times(1)).findById(uuidArgumentCaptor.getValue());
            verify(userRepository, never()).save(any());
        }
    }

    @Nested
    class GetUserByEmail {

        @Test
        @DisplayName("Should get a user by email successfully")
        void shouldGetUserByEmailSuccessfully() {
            // Arrange
            User user = User
                    .builder()
                    .name("testUser")
                    .email("teste@email.com")
                    .password(passwordEncoder.encode("testPassword"))
                    .build();

            doReturn(Optional.of(user)).when(userRepository).findByEmail("teste@email.com");

            // Act
            ResponseUserAuthDTO outputUser = userService.getUserByEmail("teste@email.com");

            // Assert
            assertNotNull(outputUser);
            assertEquals(user.getEmail(), outputUser.email());
            assertEquals(user.getPassword(), outputUser.password());
            verify(userRepository, times(1)).findByEmail("teste@email.com");
        }

        @Test
        @DisplayName("Should throw an exception when user is not found by email")
        void shouldThrowExceptionWhenUserNotFoundByEmail() {
            // Arrange
            String email = "notfound@email.com";
            doReturn(Optional.empty()).when(userRepository).findByEmail(email);

            // Act + Assert
            assertThrows(RuntimeException.class, () -> userService.getUserByEmail(email));
            verify(userRepository, times(1)).findByEmail(email);
        }

        @Test
        @DisplayName("Should return correct user credentials when found by email")
        void shouldReturnCorrectUserCredentialsWhenFoundByEmail() {
            // Arrange
            String hashedPassword = passwordEncoder.encode("senha123");
            User user = User
                    .builder()
                    .id(UUID.randomUUID())
                    .name("João Silva")
                    .email("joao@email.com")
                    .password(hashedPassword)
                    .build();

            doReturn(Optional.of(user)).when(userRepository).findByEmail("joao@email.com");

            // Act
            ResponseUserAuthDTO result = userService.getUserByEmail("joao@email.com");

            // Assert
            assertNotNull(result);
            assertEquals("joao@email.com", result.email());
            assertEquals(hashedPassword, result.password());
            verify(userRepository, times(1)).findByEmail("joao@email.com");
        }
    }

    @Nested
    class DeleteUser {

        @Test
        @DisplayName("Should delete a user successfully")
        void shouldDeleteAUserSuccessfully() {
            // Arrange
            User user = User
                    .builder()
                    .name("testUser")
                    .email("teste@email.com")
                    .password(passwordEncoder.encode("testPassword"))
                    .build();

            doReturn(Optional.of(user)).when(userRepository).findById(uuidArgumentCaptor.capture());
            doNothing().when(userRepository).delete(userArgumentCaptor.capture());

            // Act
            userService.deleteUser(user.getId());

            // Assert
            assertEquals(user.getId(), uuidArgumentCaptor.getValue());
            assertEquals(user, userArgumentCaptor.getValue());
            verify(userRepository, times(1)).findById(uuidArgumentCaptor.getValue());
            verify(userRepository, times(1)).delete(userArgumentCaptor.getValue());
        }

        @Test
        @DisplayName("Should throw an exception when user is not found")
        void shouldThrowExceptionWhenUserNotFound() {
            // Arrange
            UUID userId = UUID.randomUUID();
            doReturn(Optional.empty()).when(userRepository).findById(uuidArgumentCaptor.capture());

            // Act + Assert
            assertThrows(RuntimeException.class, () -> userService.deleteUser(userId));
            verify(userRepository, times(1)).findById(uuidArgumentCaptor.getValue());
            verify(userRepository, never()).delete(any());
        }
    }
}