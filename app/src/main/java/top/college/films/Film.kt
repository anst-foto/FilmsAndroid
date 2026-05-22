package top.college.films

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "table_films")
class Film {
    @PrimaryKey(autoGenerate = true)
    var id: Int = 0
    var title: String? = null
    var year: Int? = null

    constructor() {}

    constructor(id: Int, title: String, year: Int) {
        this.id = id
        this.year = year
        this.title = title
    }
    constructor(title: String, year: Int) {
        this.title = title
        this.year = year
    }
}