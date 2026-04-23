package com.ericbouchut.java.springboot.bankapp.accounts.repository;

import com.ericbouchut.java.springboot.bankapp.accounts.model.Account;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AccountRepository extends CrudRepository<Account, Integer> {
    List<Account> findByCustomerId(int customerId);
}
