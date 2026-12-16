// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.common.util;

import java.lang.instrument.Instrumentation;
import me.lucko.spark.lib.bytebuddy.agent.ByteBuddyAgent;
import java.util.HashMap;
import java.util.Map;

public class ClassFinder
{
    private final Map<String, Class<?>> classes;
    
    public ClassFinder() {
        this.classes = new HashMap<String, Class<?>>();
        Instrumentation instrumentation;
        try {
            instrumentation = ByteBuddyAgent.install();
        }
        catch (final Exception e) {
            return;
        }
        if (instrumentation == null) {
            return;
        }
        for (final Class<?> loadedClass : instrumentation.getAllLoadedClasses()) {
            this.classes.put(loadedClass.getName(), loadedClass);
        }
    }
    
    public Class<?> findClass(final String className) {
        final Class<?> clazz = this.classes.get(className);
        if (clazz != null) {
            return clazz;
        }
        try {
            return Class.forName(className);
        }
        catch (final Throwable t) {
            return null;
        }
    }
}
