package com.example.employeehub.`data`.local

import androidx.room.EntityDeleteOrUpdateAdapter
import androidx.room.EntityInsertAdapter
import androidx.room.RoomDatabase
import androidx.room.coroutines.createFlow
import androidx.room.util.getColumnIndexOrThrow
import androidx.room.util.performSuspending
import androidx.sqlite.SQLiteStatement
import javax.`annotation`.processing.Generated
import kotlin.Boolean
import kotlin.Int
import kotlin.String
import kotlin.Suppress
import kotlin.Unit
import kotlin.collections.List
import kotlin.collections.MutableList
import kotlin.collections.mutableListOf
import kotlin.reflect.KClass
import kotlinx.coroutines.flow.Flow

@Generated(value = ["androidx.room.RoomProcessor"])
@Suppress(names = ["UNCHECKED_CAST", "DEPRECATION", "REDUNDANT_PROJECTION", "REMOVAL"])
public class EmployeeDao_Impl(
  __db: RoomDatabase,
) : EmployeeDao {
  private val __db: RoomDatabase

  private val __insertAdapterOfEmployeeEntity: EntityInsertAdapter<EmployeeEntity>

  private val __deleteAdapterOfEmployeeEntity: EntityDeleteOrUpdateAdapter<EmployeeEntity>

  private val __updateAdapterOfEmployeeEntity: EntityDeleteOrUpdateAdapter<EmployeeEntity>
  init {
    this.__db = __db
    this.__insertAdapterOfEmployeeEntity = object : EntityInsertAdapter<EmployeeEntity>() {
      protected override fun createQuery(): String = "INSERT OR REPLACE INTO `employees` (`id`,`name`,`email`,`department`,`role`,`isFavorite`) VALUES (?,?,?,?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: EmployeeEntity) {
        statement.bindLong(1, entity.id.toLong())
        statement.bindText(2, entity.name)
        statement.bindText(3, entity.email)
        statement.bindText(4, entity.department)
        statement.bindText(5, entity.role)
        val _tmp: Int = if (entity.isFavorite) 1 else 0
        statement.bindLong(6, _tmp.toLong())
      }
    }
    this.__deleteAdapterOfEmployeeEntity = object : EntityDeleteOrUpdateAdapter<EmployeeEntity>() {
      protected override fun createQuery(): String = "DELETE FROM `employees` WHERE `id` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: EmployeeEntity) {
        statement.bindLong(1, entity.id.toLong())
      }
    }
    this.__updateAdapterOfEmployeeEntity = object : EntityDeleteOrUpdateAdapter<EmployeeEntity>() {
      protected override fun createQuery(): String = "UPDATE OR ABORT `employees` SET `id` = ?,`name` = ?,`email` = ?,`department` = ?,`role` = ?,`isFavorite` = ? WHERE `id` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: EmployeeEntity) {
        statement.bindLong(1, entity.id.toLong())
        statement.bindText(2, entity.name)
        statement.bindText(3, entity.email)
        statement.bindText(4, entity.department)
        statement.bindText(5, entity.role)
        val _tmp: Int = if (entity.isFavorite) 1 else 0
        statement.bindLong(6, _tmp.toLong())
        statement.bindLong(7, entity.id.toLong())
      }
    }
  }

  public override suspend fun insertAll(items: List<EmployeeEntity>): Unit = performSuspending(__db, false, true) { _connection ->
    __insertAdapterOfEmployeeEntity.insert(_connection, items)
  }

  public override suspend fun delete(item: EmployeeEntity): Unit = performSuspending(__db, false, true) { _connection ->
    __deleteAdapterOfEmployeeEntity.handle(_connection, item)
  }

  public override suspend fun update(item: EmployeeEntity): Unit = performSuspending(__db, false, true) { _connection ->
    __updateAdapterOfEmployeeEntity.handle(_connection, item)
  }

  public override fun observeEmployees(): Flow<List<EmployeeEntity>> {
    val _sql: String = "SELECT * FROM employees ORDER BY name"
    return createFlow(__db, false, arrayOf("employees")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfName: Int = getColumnIndexOrThrow(_stmt, "name")
        val _columnIndexOfEmail: Int = getColumnIndexOrThrow(_stmt, "email")
        val _columnIndexOfDepartment: Int = getColumnIndexOrThrow(_stmt, "department")
        val _columnIndexOfRole: Int = getColumnIndexOrThrow(_stmt, "role")
        val _columnIndexOfIsFavorite: Int = getColumnIndexOrThrow(_stmt, "isFavorite")
        val _result: MutableList<EmployeeEntity> = mutableListOf()
        while (_stmt.step()) {
          val _item: EmployeeEntity
          val _tmpId: Int
          _tmpId = _stmt.getLong(_columnIndexOfId).toInt()
          val _tmpName: String
          _tmpName = _stmt.getText(_columnIndexOfName)
          val _tmpEmail: String
          _tmpEmail = _stmt.getText(_columnIndexOfEmail)
          val _tmpDepartment: String
          _tmpDepartment = _stmt.getText(_columnIndexOfDepartment)
          val _tmpRole: String
          _tmpRole = _stmt.getText(_columnIndexOfRole)
          val _tmpIsFavorite: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfIsFavorite).toInt()
          _tmpIsFavorite = _tmp != 0
          _item = EmployeeEntity(_tmpId,_tmpName,_tmpEmail,_tmpDepartment,_tmpRole,_tmpIsFavorite)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun getFavoriteIds(): List<Int> {
    val _sql: String = "SELECT id FROM employees WHERE isFavorite = 1"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _result: MutableList<Int> = mutableListOf()
        while (_stmt.step()) {
          val _item: Int
          _item = _stmt.getLong(0).toInt()
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun getEmployee(id: Int): EmployeeEntity? {
    val _sql: String = "SELECT * FROM employees WHERE id = ? LIMIT 1"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindLong(_argIndex, id.toLong())
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfName: Int = getColumnIndexOrThrow(_stmt, "name")
        val _columnIndexOfEmail: Int = getColumnIndexOrThrow(_stmt, "email")
        val _columnIndexOfDepartment: Int = getColumnIndexOrThrow(_stmt, "department")
        val _columnIndexOfRole: Int = getColumnIndexOrThrow(_stmt, "role")
        val _columnIndexOfIsFavorite: Int = getColumnIndexOrThrow(_stmt, "isFavorite")
        val _result: EmployeeEntity?
        if (_stmt.step()) {
          val _tmpId: Int
          _tmpId = _stmt.getLong(_columnIndexOfId).toInt()
          val _tmpName: String
          _tmpName = _stmt.getText(_columnIndexOfName)
          val _tmpEmail: String
          _tmpEmail = _stmt.getText(_columnIndexOfEmail)
          val _tmpDepartment: String
          _tmpDepartment = _stmt.getText(_columnIndexOfDepartment)
          val _tmpRole: String
          _tmpRole = _stmt.getText(_columnIndexOfRole)
          val _tmpIsFavorite: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfIsFavorite).toInt()
          _tmpIsFavorite = _tmp != 0
          _result = EmployeeEntity(_tmpId,_tmpName,_tmpEmail,_tmpDepartment,_tmpRole,_tmpIsFavorite)
        } else {
          _result = null
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun toggleFavorite(id: Int) {
    val _sql: String = "UPDATE employees SET isFavorite = NOT isFavorite WHERE id = ?"
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindLong(_argIndex, id.toLong())
        _stmt.step()
      } finally {
        _stmt.close()
      }
    }
  }

  public companion object {
    public fun getRequiredConverters(): List<KClass<*>> = emptyList()
  }
}
