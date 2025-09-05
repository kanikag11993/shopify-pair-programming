package com.interview.config;

import com.interview.Solution;
import dagger.Component;

import javax.inject.Singleton;

@Singleton
@Component(modules = AppModule.class)
public interface AppComponent {
    Solution solution();
}
