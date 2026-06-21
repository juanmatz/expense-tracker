package com.personal.project.repository;

import com.personal.project.model.Expense;
import org.springframework.data.jpa.repository.JpaRepository;


public interface ExpenseRepository extends JpaRepository<Expense,Long> {

}
