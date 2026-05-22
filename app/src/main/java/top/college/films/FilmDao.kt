package top.college.films

import androidx.lifecycle.LiveData
import androidx.room.*

@Dao
interface FilmDao {
    @Insert
    fun insert(film: Film)

    @Query("SELECT * FROM table_films")
    fun getAll(): LiveData<List<Film>>

    @Query("DELETE FROM table_films WHERE id = :id")
    fun delete(id:Int)
}