// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.internal.command;

import org.enginehub.piston.inject.InjectedValueAccess;
import org.enginehub.piston.util.ValueProvider;
import org.enginehub.piston.inject.Key;
import org.enginehub.piston.inject.InjectedValueStore;
import org.enginehub.piston.CommandParameters;
import java.lang.reflect.Method;
import org.enginehub.piston.gen.CommandCallListener;

public class MethodInjector implements CommandCallListener
{
    @Override
    public void beforeCall(final Method commandMethod, final CommandParameters parameters) {
        final InjectedValueStore store = parameters.injectedValue((Key<InjectedValueStore>)Key.of((Class<T>)InjectedValueStore.class)).get();
        store.injectValue((Key<Object>)Key.of((Class<T>)Method.class), (ValueProvider<InjectedValueAccess, Object>)ValueProvider.constant((T)commandMethod));
    }
}
