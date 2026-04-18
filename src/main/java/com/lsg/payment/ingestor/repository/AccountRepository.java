package com.lsg.payment.ingestor.repository;

import com.lsg.payment.ingestor.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository extends JpaRepository<Account, String> {
}
