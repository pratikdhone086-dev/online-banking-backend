
package com.bank.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.bank.entity.TraHistory;

@Repository
public interface TransactionRepository extends JpaRepository<TraHistory, Integer> {

    List<TraHistory> findByAccount_Accno(Long accno);
}
