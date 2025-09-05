package com.interview.config;

import com.interview.service.GreetingService;
import com.interview.service.impl.GreetingServiceImpl;
import dagger.Binds;
import dagger.Module;

import javax.inject.Singleton;

@Module
public abstract class AppModule {
    
    @Binds
    @Singleton
    abstract GreetingService bindGreetingService(GreetingServiceImpl impl);
}
