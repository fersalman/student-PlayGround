package edu.iesam.studentplayground.features.students.data

import edu.iesam.studentplayground.features.students.data.remote.StudentApiRemoteDataSource
import edu.iesam.studentplayground.features.students.data.local.StudentMemLocalDataSource
import edu.iesam.studentplayground.features.students.data.local.StudentXmlLocalDataSource
import edu.iesam.studentplayground.features.students.domain.Student
import edu.iesam.studentplayground.features.students.domain.StudentRepository

class StudentDataRepository(
    private val xmlLocalDataSource: StudentXmlLocalDataSource,
    private val memLocalDataSource: StudentMemLocalDataSource,
    private val apiRemoteDataSource: StudentApiRemoteDataSource
) : StudentRepository {

    override fun saveStudent(student: Student) {
        memLocalDataSource.saveStudent(student)
    }

    override fun getStudents(): List<Student> {
        return memLocalDataSource.getStudents()
    }

    override fun deleteStudent(exp: String) {
        memLocalDataSource.deleteStudent(exp)
    }

    override fun updateStudent(student: Student) {
        memLocalDataSource.saveStudent(student)
    }


}