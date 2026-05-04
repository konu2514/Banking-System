package com.manjunath.banking_system.repository;

import com.manjunath.banking_system.model.Account;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository extends JpaRepository<Account, Long> {

}
