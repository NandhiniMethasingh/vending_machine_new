package com.vending.repository;

import com.vending.entity.TbLoginCookie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TbLoginCookieRepository
        extends JpaRepository<TbLoginCookie, Long> {

    Optional<TbLoginCookie> findByLoginCustomerId(String loginCustomerId);
}
