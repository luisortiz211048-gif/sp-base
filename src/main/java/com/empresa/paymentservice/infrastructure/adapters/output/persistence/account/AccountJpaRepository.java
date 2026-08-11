package com.empresa.paymentservice.infrastructure.adapters.output.persistence.account;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * AccountJpaRepository
 */
@Repository
public interface AccountJpaRepository extends JpaRepository<AccountEntity, Long> {

}