// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston.internal;

import java.util.Iterator;
import org.enginehub.piston.CommandParameters;
import org.enginehub.piston.gen.CommandCallListener;
import java.util.List;
import java.lang.reflect.Method;
import java.util.Optional;
import org.enginehub.piston.inject.Key;

public class RegistrationUtil
{
    public static <T> T requireOptional(final Key<T> type, final String name, final Optional<T> optional) {
        return optional.orElseThrow(() -> {
            new IllegalStateException("No injected value for " + name + " (type " + type + ")");
            return;
        });
    }
    
    public static Method getCommandMethod(final Class<?> registrationClass, final String methodName, final Class... parameterTypes) {
        try {
            return registrationClass.getDeclaredMethod(methodName, (Class<?>[])parameterTypes);
        }
        catch (final NoSuchMethodException e) {
            throw new IllegalStateException("Missing command method: " + methodName);
        }
    }
    
    public static void listenersBeforeCall(final List<CommandCallListener> listeners, final Method commandMethod, final CommandParameters parameters) {
        for (final CommandCallListener listener : listeners) {
            listener.beforeCall(commandMethod, parameters);
        }
    }
    
    public static void listenersAfterCall(final List<CommandCallListener> listeners, final Method commandMethod, final CommandParameters parameters) {
        for (final CommandCallListener listener : listeners) {
            listener.afterCall(commandMethod, parameters);
        }
    }
    
    public static void listenersAfterThrow(final List<CommandCallListener> listeners, final Method commandMethod, final CommandParameters parameters, final Throwable error) {
        for (final CommandCallListener listener : listeners) {
            listener.afterThrow(commandMethod, parameters, error);
        }
    }
    
    private RegistrationUtil() {
        throw new RuntimeException();
    }
}
