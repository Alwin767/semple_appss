package com.example.sliteconnectiom

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import androidx.core.provider.FontsContractCompat.Columns


class DatabaseHelper(context: Context) : SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        const val DATABASE_NAME = "mydb.db"
        const val DATABASE_VERSION = 1

        const val TABLE_NAME = "mytable"
        const val COLUMN_ID = "_id"
        const val COLUMN_USERNAME = "username"
        const val COLUMN_PASSWORD = "password"

    }

    override fun onCreate(db: SQLiteDatabase?) {
        val createTableUser = """
           CREATE TABLE $TABLE_NAME (
           $COLUMN_ID INTEGER PRIMARY KEY AUTOINCREMENT,
           $COLUMN_USERNAME TEXT NOT NULL,
           $COLUMN_PASSWORD TEXT NOT NULL
           )
       """.trimIndent()
        db?.execSQL(createTableUser)


        val insertdata = """
            INSERT INTO $TABLE_NAME ($COLUMN_USERNAME, $COLUMN_PASSWORD) VALUES ('admin','admin'),('user','user')
        """.trimIndent()

        db?.execSQL(insertdata)
    }

    override fun onUpgrade(db: SQLiteDatabase?, oldVersion: Int, newVersion: Int) {
        db?.execSQL( "DROP TABLE IF EXISTS $TABLE_NAME")
        onCreate(db)
    }

    fun checkUser(username: String, password: String): Boolean{
        val db = this.readableDatabase
        val query = "SELECT * FROM $TABLE_NAME WHERE $COLUMN_USERNAME = ? AND $COLUMN_PASSWORD = ?"
        val cursor = db.rawQuery(query, arrayOf(username, password))
        val exists = cursor.count > 0
        cursor.close()
        return exists


    }
}