// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.concurrent;

import java.util.Collections;
import java.util.Set;
import java.util.NoSuchElementException;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.HashMap;
import java.util.Map;

public class MultiBackgroundInitializer extends BackgroundInitializer<MultiBackgroundInitializerResults>
{
    private final Map<String, BackgroundInitializer<?>> childInitializers;
    
    public MultiBackgroundInitializer() {
        this.childInitializers = new HashMap<String, BackgroundInitializer<?>>();
    }
    
    public MultiBackgroundInitializer(final ExecutorService exec) {
        super(exec);
        this.childInitializers = new HashMap<String, BackgroundInitializer<?>>();
    }
    
    public void addInitializer(final String name, final BackgroundInitializer<?> backgroundInitializer) {
        Objects.requireNonNull(name, "name");
        Objects.requireNonNull(backgroundInitializer, "backgroundInitializer");
        synchronized (this) {
            if (this.isStarted()) {
                throw new IllegalStateException("addInitializer() must not be called after start()!");
            }
            this.childInitializers.put(name, backgroundInitializer);
        }
    }
    
    @Override
    public void close() throws ConcurrentException {
        ConcurrentException exception = null;
        for (final BackgroundInitializer<?> child : this.childInitializers.values()) {
            try {
                child.close();
            }
            catch (final Exception e) {
                if (exception == null) {
                    exception = new ConcurrentException();
                }
                if (e instanceof ConcurrentException) {
                    exception.addSuppressed(e.getCause());
                }
                else {
                    exception.addSuppressed(e);
                }
            }
        }
        if (exception != null) {
            throw exception;
        }
    }
    
    @Override
    protected int getTaskCount() {
        return 1 + this.childInitializers.values().stream().mapToInt(BackgroundInitializer::getTaskCount).sum();
    }
    
    @Override
    protected MultiBackgroundInitializerResults initialize() throws Exception {
        final Map<String, BackgroundInitializer<?>> inits;
        synchronized (this) {
            inits = new HashMap<String, BackgroundInitializer<?>>(this.childInitializers);
        }
        final ExecutorService exec = this.getActiveExecutor();
        inits.values().forEach(bi -> {
            if (bi.getExternalExecutor() == null) {
                bi.setExternalExecutor(exec);
            }
            bi.start();
            return;
        });
        final Map<String, Object> results = new HashMap<String, Object>();
        final Map<String, ConcurrentException> excepts = new HashMap<String, ConcurrentException>();
        inits.forEach((k, v) -> {
            try {
                results.put(k, v.get());
            }
            catch (final ConcurrentException cex) {
                excepts.put(k, cex);
            }
            return;
        });
        return new MultiBackgroundInitializerResults((Map)inits, (Map)results, (Map)excepts);
    }
    
    @Override
    public boolean isInitialized() {
        return !this.childInitializers.isEmpty() && this.childInitializers.values().stream().allMatch(BackgroundInitializer::isInitialized);
    }
    
    public static class MultiBackgroundInitializerResults
    {
        private final Map<String, BackgroundInitializer<?>> initializers;
        private final Map<String, Object> resultObjects;
        private final Map<String, ConcurrentException> exceptions;
        
        private MultiBackgroundInitializerResults(final Map<String, BackgroundInitializer<?>> inits, final Map<String, Object> results, final Map<String, ConcurrentException> excepts) {
            this.initializers = inits;
            this.resultObjects = results;
            this.exceptions = excepts;
        }
        
        private BackgroundInitializer<?> checkName(final String name) {
            final BackgroundInitializer<?> init = this.initializers.get(name);
            if (init == null) {
                throw new NoSuchElementException("No child initializer with name " + name);
            }
            return init;
        }
        
        public ConcurrentException getException(final String name) {
            this.checkName(name);
            return this.exceptions.get(name);
        }
        
        public BackgroundInitializer<?> getInitializer(final String name) {
            return this.checkName(name);
        }
        
        public Object getResultObject(final String name) {
            this.checkName(name);
            return this.resultObjects.get(name);
        }
        
        public Set<String> initializerNames() {
            return Collections.unmodifiableSet((Set<? extends String>)this.initializers.keySet());
        }
        
        public boolean isException(final String name) {
            this.checkName(name);
            return this.exceptions.containsKey(name);
        }
        
        public boolean isSuccessful() {
            return this.exceptions.isEmpty();
        }
    }
}
