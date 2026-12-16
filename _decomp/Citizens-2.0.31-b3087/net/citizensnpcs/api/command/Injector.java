// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.command;

import java.lang.reflect.Constructor;
import net.citizensnpcs.api.util.Messaging;
import java.lang.invoke.MethodType;
import java.util.Arrays;
import java.lang.invoke.MethodHandles;
import java.util.List;

public class Injector
{
    private final Class<?>[] argClasses;
    private final List<Object> args;
    private static MethodHandles.Lookup LOOKUP;
    
    public Injector(final Object... args) {
        this.args = Arrays.asList(args);
        this.argClasses = new Class[args.length];
        for (int i = 0; i < args.length; ++i) {
            this.argClasses[i] = args[i].getClass();
        }
    }
    
    public Object getInstance(final Class<?> clazz) {
        try {
            return Injector.LOOKUP.findConstructor(clazz, MethodType.methodType(Void.TYPE, this.argClasses)).invokeWithArguments(this.args);
        }
        catch (final NoSuchMethodException | IllegalAccessException e) {
            try {
                final Constructor<?> ctr = clazz.getDeclaredConstructor((Class<?>[])new Class[0]);
                ctr.setAccessible(true);
                return ctr.newInstance(new Object[0]);
            }
            catch (final Exception ex) {
                Messaging.severe("Error initializing commands class " + clazz + ": ");
                ex.printStackTrace();
                return null;
            }
        }
        catch (final Throwable e2) {
            Messaging.severe("Error initializing commands class " + clazz + ": ");
            e2.printStackTrace();
            return null;
        }
    }
    
    static {
        Injector.LOOKUP = MethodHandles.lookup();
    }
}
