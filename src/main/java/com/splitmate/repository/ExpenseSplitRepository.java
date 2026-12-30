package com.splitmate.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.splitmate.entity.ExpenseSplit;

public interface ExpenseSplitRepository extends JpaRepository<ExpenseSplit, Long>{
	

}
