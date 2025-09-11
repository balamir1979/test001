package com.bala.test;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class BalamirWorkItemHandlerConfig extends org.kie.kogito.process.impl.DefaultWorkItemHandlerConfig{

    {
        register("BalamirTestFunction", new BalamirWorkItemHandler());
    }
}
