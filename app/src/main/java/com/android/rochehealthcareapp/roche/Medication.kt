package com.android.rochehealthcareapp.roche

import androidx.room.*
import androidx.room.Entity

@Entity data class Medication(@PrimaryKey val id: String, val name: String, val dosage: String, val timesPerDay: Int)
@Dao interface MedDao { @Query("SELECT * FROM Medication") fun all(): kotlinx.coroutines.flow.Flow<List<Medication>>; @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun upsertAll(list: List<Medication>) }
@Database(entities=[Medication::class], version=1) abstract class MedDb: RoomDatabase(){ abstract fun dao(): MedDao }