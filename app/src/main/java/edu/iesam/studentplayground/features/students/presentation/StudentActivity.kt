package edu.iesam.studentplayground

import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import edu.iesam.studentplayground.features.students.data.remote.StudentApiRemoteDataSource
import edu.iesam.studentplayground.features.students.data.StudentDataRepository
import edu.iesam.studentplayground.features.students.data.local.StudentMemLocalDataSource
import edu.iesam.studentplayground.features.students.data.local.StudentXmlLocalDataSource
import edu.iesam.studentplayground.features.students.domain.DeleteStudentUseCase
import edu.iesam.studentplayground.features.students.domain.GetStudentsUseCase
import edu.iesam.studentplayground.features.students.domain.SaveStudentUseCase
import edu.iesam.studentplayground.features.students.domain.UpdateStudentUseCase
import edu.iesam.studentplayground.features.students.presentation.StudentViewModel

class StudentActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        initStudents()
    }

    fun initStudents() {
        val xml = StudentXmlLocalDataSource()
        val mem = StudentMemLocalDataSource()
        val api = StudentApiRemoteDataSource()

        val dataRepository = StudentDataRepository(xml, mem, api)
        val useCase = SaveStudentUseCase(dataRepository)
        val getCase = GetStudentsUseCase(dataRepository)
        val deleteCase = DeleteStudentUseCase(dataRepository)
        val updateCase = UpdateStudentUseCase(dataRepository)

        val viewModel = StudentViewModel(
            useCase,
            getCase,
            deleteCase,
            updateCase
        )

        viewModel.saveClicked("0001", "Fernando Salvador")
        viewModel.saveClicked("0002", "Juan Perez")
        viewModel.saveClicked("0003", "Maria Lopez")
        viewModel.saveClicked("0004", "Pedro Ramirez")
        viewModel.saveClicked("0005", "Ana Garcia")
        Log.d("@dev", "LISTADO DE ALUMNOS")
        viewModel.showStudentsInLog()
        viewModel.deleteClicked(exp = "0004")
        Log.d("@dev", "DESPUÉS DE BORRAR 0004")
        viewModel.showStudentsInLog()
        viewModel.updateClicked(exp = "0002", name = "Juanito Perez")
        Log.d("@dev", "DESPUÉS DE ACTUALIZAR 0002")
        viewModel.showStudentsInLog()
        Log.d("@dev", "FIN")


    }
}