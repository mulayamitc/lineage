package com.cts.linosapps.lineage;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class EmployeeService {
	
	@Autowired
	private EmployeeRepository repository;
	
	public Employee saveData(
            Long id,
            String name,
            String address,
            String designation,
            MultipartFile file) throws IOException {

        Employee employee = new Employee();

        employee.setId(id);
        employee.setName(name);
        employee.setAddress(address);
        employee.setDesignation(designation);

        employee.setFileName(file.getOriginalFilename());

        String xmlData =
                new String(file.getBytes(),
                        StandardCharsets.UTF_8);

        employee.setXmlContent(xmlData);

        return repository.save(employee);
    }
}
