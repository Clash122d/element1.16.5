// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston.gen;

import org.enginehub.piston.CommandParameters;
import java.lang.reflect.Method;

public interface CommandCallListener
{
    default void beforeCall(final Method commandMethod, final CommandParameters parameters) {
    }
    
    default void afterCall(final Method commandMethod, final CommandParameters parameters) {
    }
    
    default void afterThrow(final Method commandMethod, final CommandParameters parameters, final Throwable error) {
    }
}
