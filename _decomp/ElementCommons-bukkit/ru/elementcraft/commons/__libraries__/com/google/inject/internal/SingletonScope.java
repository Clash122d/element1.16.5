// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.internal;

import java.util.List;
import java.util.Iterator;
import java.util.Formatter;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.ListMultimap;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Iterables;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.Dependency;
import ru.elementcraft.commons.__libraries__.com.google.inject.ProvisionException;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.ImmutableList;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.Message;
import ru.elementcraft.commons.__libraries__.com.google.common.base.Preconditions;
import ru.elementcraft.commons.__libraries__.com.google.inject.Scopes;
import ru.elementcraft.commons.__libraries__.javax.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.com.google.inject.Provider;
import ru.elementcraft.commons.__libraries__.com.google.inject.Key;
import ru.elementcraft.commons.__libraries__.com.google.inject.Scope;

public class SingletonScope implements Scope
{
    private static final Object NULL;
    private static final CycleDetectingLock.CycleDetectingLockFactory<Key<?>> cycleDetectingLockFactory;
    
    @Override
    public <T> Provider<T> scope(final Key<T> key, final Provider<T> creator) {
        return new Provider<T>(this) {
            volatile Object instance;
            final ConstructionContext<T> constructionContext = new ConstructionContext<T>();
            final CycleDetectingLock<Key<?>> creationLock = SingletonScope.cycleDetectingLockFactory.create(key);
            @Nullable
            final InjectorImpl injector;
            
            {
                if (creator instanceof ProviderToInternalFactoryAdapter) {
                    this.injector = ((ProviderToInternalFactoryAdapter)creator).getInjector();
                }
                else {
                    this.injector = null;
                }
            }
            
            @Override
            public T get() {
                final Object initialInstance = this.instance;
                if (initialInstance == null) {
                    final InternalContext context = (this.injector == null) ? null : this.injector.getLocalContext();
                    final ListMultimap<Thread, Key<?>> locksCycle = this.creationLock.lockOrDetectPotentialLocksCycle();
                    if (locksCycle.isEmpty()) {
                        try {
                            if (this.instance == null) {
                                final T provided = creator.get();
                                final Object providedNotNull = (provided == null) ? SingletonScope.NULL : provided;
                                if (this.instance == null) {
                                    if (Scopes.isCircularProxy(provided)) {
                                        return provided;
                                    }
                                    synchronized (this.constructionContext) {
                                        this.instance = providedNotNull;
                                        this.constructionContext.setProxyDelegates(provided);
                                    }
                                }
                                else {
                                    Preconditions.checkState(this.instance == providedNotNull, (Object)"Singleton is called recursively returning different results");
                                }
                            }
                        }
                        catch (final RuntimeException e) {
                            synchronized (this.constructionContext) {
                                this.constructionContext.finishConstruction();
                            }
                            throw e;
                        }
                        finally {
                            this.creationLock.unlock();
                        }
                    }
                    else {
                        if (context == null) {
                            throw new ProvisionException(ImmutableList.of(this.createCycleDependenciesMessage(locksCycle, null)));
                        }
                        synchronized (this.constructionContext) {
                            if (this.instance == null) {
                                final Dependency<?> dependency = Preconditions.checkNotNull(context.getDependency(), (Object)"internalContext.getDependency()");
                                final Class<?> rawType = dependency.getKey().getTypeLiteral().getRawType();
                                try {
                                    final T proxy = (T)this.constructionContext.createProxy(context.getInjectorOptions(), rawType);
                                    return proxy;
                                }
                                catch (final InternalProvisionException e2) {
                                    final Message proxyCreationError = Iterables.getOnlyElement(e2.getErrors());
                                    final Message cycleDependenciesMessage = this.createCycleDependenciesMessage(locksCycle, proxyCreationError);
                                    throw new ProvisionException(ImmutableList.of(cycleDependenciesMessage, proxyCreationError));
                                }
                            }
                        }
                    }
                    final Object initializedInstance = this.instance;
                    Preconditions.checkState(initializedInstance != null, (Object)"Internal error: Singleton is not initialized contrary to our expectations");
                    final T initializedTypedInstance = (T)initializedInstance;
                    return (initializedInstance == SingletonScope.NULL) ? null : initializedTypedInstance;
                }
                final T typedInitialIntance = (T)initialInstance;
                return (initialInstance == SingletonScope.NULL) ? null : typedInitialIntance;
            }
            
            private Message createCycleDependenciesMessage(final ListMultimap<Thread, Key<?>> locksCycle, @Nullable final Message proxyCreationError) {
                final StringBuilder sb = new StringBuilder();
                final Formatter fmt = new Formatter(sb);
                fmt.format("Encountered circular dependency spanning several threads.", new Object[0]);
                if (proxyCreationError != null) {
                    fmt.format(" %s", proxyCreationError.getMessage());
                }
                fmt.format("\n", new Object[0]);
                for (final Thread lockedThread : locksCycle.keySet()) {
                    final List<Key<?>> lockedKeys = locksCycle.get(lockedThread);
                    fmt.format("%s is holding locks the following singletons in the cycle:\n", lockedThread);
                    for (final Key<?> lockedKey : lockedKeys) {
                        fmt.format("%s\n", Errors.convert(lockedKey));
                    }
                    for (final StackTraceElement traceElement : lockedThread.getStackTrace()) {
                        fmt.format("\tat %s\n", traceElement);
                    }
                }
                fmt.close();
                return new Message(Thread.currentThread(), sb.toString());
            }
            
            @Override
            public String toString() {
                return String.format("%s[%s]", creator, Scopes.SINGLETON);
            }
        };
    }
    
    @Override
    public String toString() {
        return "Scopes.SINGLETON";
    }
    
    static {
        NULL = new Object();
        cycleDetectingLockFactory = new CycleDetectingLock.CycleDetectingLockFactory<Key<?>>();
    }
}
