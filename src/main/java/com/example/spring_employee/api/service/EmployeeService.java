package com.example.spring_employee.api.service;


import com.example.spring_employee.api.dto.EmployeeDTO;
import com.example.spring_employee.api.entities.EmployeeEntity;
import com.example.spring_employee.api.exceptions.ResourceNotFoundException;
import com.example.spring_employee.api.repositories.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.util.ReflectionUtils;
import org.springframework.stereotype.Service;
import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;


@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final ModelMapper modelMapper;

    public EmployeeService(EmployeeRepository employeeRepository, ModelMapper modelMapper) {
        this.employeeRepository = employeeRepository;
        this.modelMapper = modelMapper;
    }

    public Optional<EmployeeDTO> getEmployeeById(Long id) {
//        Optional<EmployeeEntity> employeeEntity= employeeRepository.findById(id);

//        return employeeEntity.map(employeeEntity1->modelMapper.map(employeeEntity1, EmployeeDTO.class));
        return employeeRepository.findById(id).map(employeeEntity-> modelMapper.map(
                employeeEntity, EmployeeDTO.class
        ));

    }

    public List<EmployeeDTO> getAllEmployees() {
        List <EmployeeEntity> employeeEntities= employeeRepository.findAll();
        return employeeEntities
                .stream()
                .map(employeeEntity -> modelMapper.map(employeeEntity, EmployeeDTO.class))
                .collect(Collectors.toList());
    }

    public EmployeeDTO createNewEmployee(EmployeeDTO inputEmployee) {
        EmployeeEntity toSaveEntity=modelMapper.map(inputEmployee, EmployeeEntity.class);
        EmployeeEntity savedEmployeeEntity= employeeRepository.save(toSaveEntity);
        return modelMapper.map(savedEmployeeEntity,EmployeeDTO.class);
    }

    public EmployeeDTO updateEmployeeById(Long employeeId, EmployeeDTO employeeDTO) {
        EmployeeEntity employeeEntity=modelMapper.map(employeeDTO,EmployeeEntity.class);
        existsById(employeeId);
        employeeEntity.setId(employeeId);
        EmployeeEntity savedEmployeeEntity=employeeRepository.save(employeeEntity);
        return modelMapper.map(savedEmployeeEntity, EmployeeDTO.class);
    }
    public void existsById(Long employeeId){
        boolean exists= employeeRepository.existsById(employeeId);
        if(!exists) {
            throw new ResourceNotFoundException("employee with this id not found : " + employeeId);
        }


    }

    public boolean deleteEmployeeById(Long employeeId) {
       existsById(employeeId);

        employeeRepository.deleteById(employeeId);
        return true;
    }

    public EmployeeDTO updatePartialEmployeeId(Long employeeId, Map<String, Object> updates) {
        existsById(employeeId);
        EmployeeEntity employeeEntity= employeeRepository.findById(employeeId).get();
        updates.forEach((field, value) -> {
            Field fieldToBeUpdated = ReflectionUtils.findField(EmployeeEntity.class, field);
            if (fieldToBeUpdated != null) {
                ReflectionUtils.makeAccessible(fieldToBeUpdated);
                ReflectionUtils.setField(fieldToBeUpdated, employeeEntity, value);
            }
        });
    return modelMapper.map(employeeRepository.save(employeeEntity), EmployeeDTO.class);
    }
}
