package edu.iesam.studentplayground.features.students.domain

class DeleteStudentUseCase(private val studentRepository: StudentRepository) {
    operator fun invoke(exp: String) {
        studentRepository.deleteStudent(exp)
    }
}
