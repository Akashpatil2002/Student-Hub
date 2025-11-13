package in.sp.main.service;

import java.util.List;

import in.sp.main.entity.Student;

public interface StudentService {
	
 public boolean saveStudent(Student student);
 public  List<Student> getAllStudents();
 public void deleteStudentByID(int id);
  public Student findStudentById(int id);

	

}
