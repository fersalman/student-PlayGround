package edu.iesam.studentplayground.features.students.presentation

import android.util.Log
import androidx.lifecycle.ViewModel
import edu.iesam.studentplayground.features.students.domain.DeleteStudentUseCase
import edu.iesam.studentplayground.features.students.domain.GetStudentsUseCase
import edu.iesam.studentplayground.features.students.domain.SaveStudentUseCase
import edu.iesam.studentplayground.features.students.domain.Student
import edu.iesam.studentplayground.features.students.domain.UpdateStudentUseCase

class StudentViewModel(
    private val saveStudentUseCase: SaveStudentUseCase,
    private val getStudentsUseCase: GetStudentsUseCase,
    private val deleteStudentUseCase: DeleteStudentUseCase,
    private val updateStudentUseCase: UpdateStudentUseCase
) : ViewModel() {

    fun saveClicked(exp: String, name: String) {
        val student = Student(exp, name)
        saveStudentUseCase.invoke(student)
    }

    fun deleteClicked(exp: String) {
        deleteStudentUseCase.invoke(exp)
    }

    fun updateClicked(exp: String, name: String) {
        val student = Student(exp, name)
        updateStudentUseCase.invoke(student)
    }

    fun showStudentsInLog() {
        val students = getStudentsUseCase.invoke()
        students.forEach {
            Log.d("@dev", "Expediente: ${it.exp} - Nombre: ${it.name}")
        }

    }
}