package com.example.studentmgmt;
import com.example.studentmgmt.config.AppConfig;
import com.example.studentmgmt.service.*;
import com.example.studentmgmt.model.Student;
import org.junit.jupiter.api.Test;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.WebApplicationType;

import static org.junit.jupiter.api.Assertions.*;

class StudentIntegrationTest {
 @Test void createAndPayAndRefund() {
  try (var context = new SpringApplicationBuilder(AppConfig.class).web(WebApplicationType.NONE).run("--spring.datasource.url=jdbc:h2:mem:studenttest;DB_CLOSE_DELAY=-1", "--spring.jpa.hibernate.ddl-auto=create-drop")) {
  StudentService students=context.getBean(StudentService.class); FeeService fees=context.getBean(FeeService.class);
  students.addStudent("Test Student", 500);
  Student s=students.viewAllStudents().get(0);
  fees.makePayment(s.getStudentId(), 100);
  assertEquals(400,students.viewAllStudents().get(0).getBalance());
  fees.refundPayment(s.getStudentId(),40);
  assertEquals(440,students.viewAllStudents().get(0).getBalance());
  assertThrows(IllegalArgumentException.class,()->fees.makePayment(s.getStudentId(),-1));
  students.deleteStudent(s.getStudentId());
  assertTrue(students.viewAllStudents().isEmpty());
  }
 }
}
