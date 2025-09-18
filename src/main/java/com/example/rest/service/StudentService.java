package com.example.rest.service;

import com.example.rest.model.Student;
import com.example.rest.model.Students;
import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import java.io.InputStream;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    public List<Student> loadStudents() {
        try {
            InputStream is = getClass().getClassLoader().getResourceAsStream("students.xml");
            if (is == null) {
                throw new RuntimeException("students.xml not found in resources");
            }
            JAXBContext context = JAXBContext.newInstance(Students.class);
            Students students = (Students) context.createUnmarshaller().unmarshal(is);
            return students.getStudents();
        } catch (JAXBException e) {
            throw new RuntimeException("Error reading students.xml", e);
        }
    }

}
