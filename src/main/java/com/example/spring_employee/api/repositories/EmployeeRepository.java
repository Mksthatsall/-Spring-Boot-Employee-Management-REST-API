package com.example.spring_employee.api.repositories;

import com.example.spring_employee.api.entities.EmployeeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface EmployeeRepository  extends JpaRepository<EmployeeEntity, Long> {


}
