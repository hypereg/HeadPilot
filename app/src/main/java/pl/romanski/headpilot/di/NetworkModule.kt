package pl.romanski.headpilot.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import pl.romanski.headpilot.data.remote.HeadscaleApi
import retrofit2.Retrofit
import javax.inject.Inject
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    @Provides
    @Singleton
    fun provideRetroFit() : Retrofit {
        return Retrofit.Builder()
            .baseUrl("https://headscale.com/api/")
            .build()
    }

    @Provides
    @Singleton
    fun provideHeadscaleApi(retrofit: Retrofit) : HeadscaleApi {
        return retrofit.create(HeadscaleApi::class.java)
    }

}