package com.splitmate.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.splitmate.entity.Expense;

public interface ExpenseRepository extends JpaRepository<Expense, Long>{

}
