package at.winter.safescribe.di

import android.content.Context
import androidx.room.Room
import at.winter.safescribe.data.AppDatabase
import at.winter.safescribe.data.NotesDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class DatabaseModule {
    @Singleton
    @Provides
    fun provideDatabase(@ApplicationContext appContext: Context): AppDatabase {
        return Room.databaseBuilder(
            appContext,
            AppDatabase::class.java,
            name = "appDatabase"
        ).build()
    }

    @Provides
    fun provideUserDao(database: AppDatabase): NotesDao = database.notesDao
}