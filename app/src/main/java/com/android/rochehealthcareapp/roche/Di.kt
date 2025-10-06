package com.android.rochehealthcareapp.roche

import android.app.Application
import androidx.room.Room
import dagger.Module; import dagger.Provides; import dagger.hilt.InstallIn; import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
@Module @InstallIn(SingletonComponent::class)
object Di {
    @Provides @Singleton fun db(app: Application) = Room.databaseBuilder(app, MedDb::class.java, "med.db").build()
    @Provides fun dao(db: MedDb) = db.dao()
    @Provides @Singleton fun repo(dao: MedDao) = MedRepo(dao)
}