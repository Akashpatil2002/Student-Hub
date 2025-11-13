package in.sp.main.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.sp.main.entity.Student;
import in.sp.main.repository.StudentRepo;

@Service
public class StudentServiceImpl implements StudentService {

 

	@Autowired
	StudentRepo studentRepo;

   

	@Override
	public boolean saveStudent(Student student) {
		boolean status=false;

		try {

			studentRepo.save(student);
			status=true;
		}
		catch(Exception e) {
			e.printStackTrace();
			status=false;
		}
		return status;

	}

	@Override
	public List<Student> getAllStudents() {
		
		return studentRepo.findAll();
	}

	@Override
	public void deleteStudentByID(int id) {
		
		studentRepo.deleteById(id);
		
	}

	@Override
	public Student findStudentById(int id) {
		
	Optional<Student>opt=studentRepo.findById(id);
	if(opt.isPresent()) {
		return opt.get();
	}
	
		return null;
	}


}
