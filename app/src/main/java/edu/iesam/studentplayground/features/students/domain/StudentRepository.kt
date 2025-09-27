package edu.iesam.studentplayground.features.students.domain

interface StudentRepository {

    fun saveStudent(student: Student)
    fun getStudents(): List<Student>

    fun deleteStudent(exp: String)

    fun updateStudent(student: Student)
}