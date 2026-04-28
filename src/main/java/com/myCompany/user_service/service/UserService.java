package com.myCompany.user_service.service;

import com.myCompany.user_service.context.TenantContext;
import com.myCompany.user_service.entity.User;
import com.myCompany.user_service.repository.UserRepository;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
@AllArgsConstructor
@Data
public class UserService {

    private final UserRepository repo;


    public User createUser(User user){

        log.info("Creating user {} for tenant {}",
                user.getUsername(),
                TenantContext.getTenant()
        );

        User saved=repo.save(user);

        log.info("User saved with id {}",saved.getId());

        return saved;

    }



    public List<User> allUsers(){

        log.info("Fetching users for tenant {}",
                TenantContext.getTenant()
        );

        return repo.findAll();

    }

}
