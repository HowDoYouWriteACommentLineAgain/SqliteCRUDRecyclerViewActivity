package com.example.genson

import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DatabaseHelper(context: Context) :
    SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        private const val DATABASE_NAME = "UserDatabase.db"
        private const val DATABASE_VERSION = 2
        private const val TABLE_NAME = "users"
        private const val COLUMN_ID = "id"
        private const val COLUMN_FIRST_NAME = "FirstName"
        private const val COLUMN_LAST_NAME = "LastName"
        private const val COLUMN_AGE = "Age"
        private const val COLUMN_GENDER = "Gender"
        private const val COLUMN_COURSE = "Course"
        private const val COLUMN_YEAR_LEVEL = "YearLevel"
        private const val COLUMN_EMAIL = "Email"
        private const val COLUMN_PHONE = "PhoneNumber"
        private const val COLUMN_ADDRESS = "Address"

    }
    // FirstName, LastName, Age, Gender, Course, YearLevel, Email, Phone, and Address
    override fun onCreate(db: SQLiteDatabase) {
        val createTableQuery = ("CREATE TABLE $TABLE_NAME (" +
                "$COLUMN_ID INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "$COLUMN_FIRST_NAME TEXT, " +
                "$COLUMN_LAST_NAME TEXT, " +
                "$COLUMN_AGE TEXT, " +
                "$COLUMN_GENDER TEXT, " +
                "$COLUMN_COURSE TEXT, " +
                "$COLUMN_YEAR_LEVEL TEXT, " +
                "$COLUMN_EMAIL TEXT, " +
                "$COLUMN_PHONE TEXT, " +
                "$COLUMN_ADDRESS TEXT)")
        db.execSQL(createTableQuery)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE_NAME")
        onCreate(db)
    }

    // Insert Data (CREATE)
    fun insertUser(
        firstName: String,
        lastName: String,
        age: String,
        gender: String,
        course: String,
        yearLevel: String,
        email: String,
        phone: String,
        address:String
    ): Long {
        val db = this.writableDatabase
        val values = ContentValues().apply {
            put(COLUMN_FIRST_NAME, firstName)
            put(COLUMN_LAST_NAME, lastName)
            put(COLUMN_AGE, age)
            put(COLUMN_GENDER, gender)
            put(COLUMN_COURSE, course)
            put(COLUMN_YEAR_LEVEL, yearLevel)
            put(COLUMN_EMAIL, email)
            put(COLUMN_PHONE, phone)
            put(COLUMN_ADDRESS, address)
        }
        return db.insert(TABLE_NAME, null, values)
    }

    // Read Data (READ)
    fun getAllUsers(): Cursor {
        val db = this.readableDatabase
        return db.rawQuery("SELECT * FROM $TABLE_NAME", null)
    }

    // Update Data (UPDATE)
    fun updateUser(
        id: Int,
        firstName: String,
        lastName: String,
        age: Int,
        gender: String,
        course: String,
        yearLevel: String,
        email: String,
        phone: String,
        address:String
    ): Int {
        val db = this.writableDatabase
        val values = ContentValues().apply {
            put(COLUMN_FIRST_NAME, firstName)
            put(COLUMN_LAST_NAME, lastName)
            put(COLUMN_AGE, age)
            put(COLUMN_GENDER, gender)
            put(COLUMN_COURSE, course)
            put(COLUMN_YEAR_LEVEL, yearLevel)
            put(COLUMN_EMAIL, email)
            put(COLUMN_PHONE, phone)
            put(COLUMN_ADDRESS, address)
        }
        return db.update(TABLE_NAME, values, "$COLUMN_ID=?", arrayOf(id.toString()))
    }

    // Delete Data (DELETE)
    fun deleteUser(id: Int): Int {
        val db = this.writableDatabase
        return db.delete(TABLE_NAME, "$COLUMN_ID=?", arrayOf(id.toString()))
    }
}
