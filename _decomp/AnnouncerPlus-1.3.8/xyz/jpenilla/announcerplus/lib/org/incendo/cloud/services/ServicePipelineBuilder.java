// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.services;

import java.util.Objects;
import java.util.concurrent.Executors;
import java.util.concurrent.Executor;

public final class ServicePipelineBuilder
{
    private Executor executor;
    
    ServicePipelineBuilder() {
        this.executor = Executors.newSingleThreadExecutor();
    }
    
    public ServicePipeline build() {
        return new ServicePipeline(this.executor);
    }
    
    public ServicePipelineBuilder withExecutor(final Executor executor) {
        this.executor = Objects.requireNonNull(executor, "Executor may not be null");
        return this;
    }
}
