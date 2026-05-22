package top.college.films

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel

class FilmViewModel(application: Application) : ViewModel() {
    val filmList: LiveData<List<Film>>
    private val repository: FilmRepository
    var filmTitle by mutableStateOf("")
    var filmYear by mutableStateOf(0)

    init {
        val filmDb = AppDatabase.getInstance(application)
        val filmDao = filmDb.userDao()
        repository = FilmRepository(filmDao)
        filmList = repository.filmList
    }

    fun changeTitle(value: String){
        filmTitle = value
    }
    fun changeYear(value: String){
        filmYear = value.toIntOrNull()?:filmYear
    }
    fun addFilm() {
        repository.addFilm(Film(title=filmTitle, year=filmYear ))
    }
    fun deleteFilm(id: Int) {
        repository.deleteFilm(id)
    }
}