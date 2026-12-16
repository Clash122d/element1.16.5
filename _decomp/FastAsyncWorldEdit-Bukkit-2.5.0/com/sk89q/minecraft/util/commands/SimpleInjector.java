// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.minecraft.util.commands;

import com.sk89q.worldedit.internal.util.LogManagerCompat;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import org.apache.logging.log4j.Logger;

public class SimpleInjector implements Injector
{
    private static final Logger LOGGER;
    private final Object[] args;
    private final Class<?>[] argClasses;
    
    public SimpleInjector(final Object... args) {
        this.args = args;
        this.argClasses = new Class[args.length];
        for (int i = 0; i < args.length; ++i) {
            this.argClasses[i] = args[i].getClass();
        }
    }
    
    @Override
    public Object getInstance(final Class<?> clazz) {
        try {
            final Constructor<?> ctr = clazz.getConstructor(this.argClasses);
            ctr.setAccessible(true);
            return ctr.newInstance(this.args);
        }
        catch (final NoSuchMethodException | IllegalAccessException | InstantiationException | InvocationTargetException e) {
            SimpleInjector.LOGGER.error("Error initializing commands class " + clazz, (Throwable)e);
            return null;
        }
    }
    
    static {
        LOGGER = LogManagerCompat.getLogger();
    }
}
