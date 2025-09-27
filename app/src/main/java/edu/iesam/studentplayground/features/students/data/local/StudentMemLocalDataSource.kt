package edu.iesam.studentplayground.features.students.data.local

import edu.iesam.studentplayground.features.students.domain.Student

class StudentMemLocalDataSource {

    private val dataSource : MutableMap<String, Student> = mutableMapOf()

    fun saveStudent(student: Student) {
        dataSource.put(student.exp, student)
    }

    fun getStudents(): List<Student> {
        return dataSource.values.toList()
    }

    fun deleteStudent(exp: String) {
        dataSource.remove(exp)

    }

    fun updateStudent(student: Student) {
        dataSource.put(student.exp, student)

    }
}