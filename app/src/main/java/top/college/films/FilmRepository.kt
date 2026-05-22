package top.college.films

import androidx.lifecycle.LiveData
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class FilmRepository(private val filmDao: FilmDao) {
    private val coroutineScope = CoroutineScope(Dispatchers.Main)

    val filmList: LiveData<List<Film>> = filmDao.getAll()

    fun addFilm(film: Film) {
        coroutineScope.launch(Dispatchers.IO) {
            filmDao.insert(film)
        }
    }

    fun deleteFilm(id: Int) {
        coroutineScope.launch(Dispatchers.IO) {
            filmDao.delete(id)
        }
    }
}