package com.fithub.fithub.Repository;

import com.fithub.fithub.Model.UserInfo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AuthRepo extends JpaRepository<UserInfo ,Long> {

    boolean existsByEmail(String email);

    UserInfo findByEmail(String email);
}
