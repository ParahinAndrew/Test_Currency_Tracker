package test.currency.tracker.core.data.network.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import test.currency.tracker.core.data.network.MainApi
import test.currency.tracker.core.data.network.MainApiImpl
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class NetworkModule {

    @Binds
    @Singleton
    abstract fun bindMainApi(impl: MainApiImpl): MainApi

}