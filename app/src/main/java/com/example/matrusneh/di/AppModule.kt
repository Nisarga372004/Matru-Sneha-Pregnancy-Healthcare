package com.example.matrusneh.di

import android.content.Context
import androidx.room.Room
import com.example.matrusneh.data.local.MatruSnehDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): MatruSnehDatabase =
        Room.databaseBuilder(
            context,
            MatruSnehDatabase::class.java,
            "matru_sneh.db",
        ).fallbackToDestructiveMigration()
            .build()

    @Provides
    fun provideKickDao(db: MatruSnehDatabase) = db.kickDao()

    @Provides
    fun provideAppointmentDao(db: MatruSnehDatabase) = db.appointmentDao()

    @Provides
    fun provideUserProfileDao(db: MatruSnehDatabase) = db.userProfileDao()

    @Provides
    fun provideSymptomDao(db: MatruSnehDatabase) = db.symptomDao()
}
