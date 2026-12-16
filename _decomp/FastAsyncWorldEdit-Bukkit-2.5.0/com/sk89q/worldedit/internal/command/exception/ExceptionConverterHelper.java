// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.internal.command.exception;

import java.util.Iterator;
import java.lang.reflect.InvocationTargetException;
import org.enginehub.piston.Command;
import org.enginehub.piston.exception.CommandExecutionException;
import com.google.common.collect.ImmutableList;
import org.enginehub.piston.exception.CommandException;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.ArrayList;
import java.util.List;

public abstract class ExceptionConverterHelper implements ExceptionConverter
{
    private final List<ExceptionHandler> handlers;
    
    public ExceptionConverterHelper() {
        final List<ExceptionHandler> handlers = new ArrayList<ExceptionHandler>();
        for (final Method method : this.getClass().getMethods()) {
            if (method.getAnnotation(ExceptionMatch.class) != null) {
                final Class<?>[] parameters = method.getParameterTypes();
                if (parameters.length == 1) {
                    final Class<?> cls = parameters[0];
                    if (Throwable.class.isAssignableFrom(cls)) {
                        handlers.add(new ExceptionHandler((Class<? extends Throwable>)cls, method));
                    }
                }
            }
        }
        Collections.sort(handlers);
        this.handlers = handlers;
    }
    
    @Override
    public void convert(final Throwable t) throws CommandException {
        final Class<?> throwableClass = t.getClass();
        for (final ExceptionHandler handler : this.handlers) {
            if (handler.cls.isAssignableFrom(throwableClass)) {
                try {
                    handler.method.invoke(this, t);
                }
                catch (final InvocationTargetException e) {
                    if (e.getCause() instanceof final CommandException ex) {
                        throw ex;
                    }
                    if (e.getCause() instanceof com.sk89q.minecraft.util.commands.CommandException) {
                        throw new CommandExecutionException(e.getCause(), (ImmutableList<Command>)ImmutableList.of());
                    }
                    throw new CommandExecutionException(e, (ImmutableList<Command>)ImmutableList.of());
                }
                catch (final IllegalArgumentException | IllegalAccessException e2) {
                    throw new CommandExecutionException(e2, (ImmutableList<Command>)ImmutableList.of());
                }
            }
        }
    }
    
    private static class ExceptionHandler implements Comparable<ExceptionHandler>
    {
        final Class<? extends Throwable> cls;
        final Method method;
        
        private ExceptionHandler(final Class<? extends Throwable> cls, final Method method) {
            this.cls = cls;
            this.method = method;
        }
        
        @Override
        public int compareTo(final ExceptionHandler o) {
            if (this.cls.equals(o.cls)) {
                return 0;
            }
            if (this.cls.isAssignableFrom(o.cls)) {
                return 1;
            }
            if (o.cls.isAssignableFrom(this.cls)) {
                return -1;
            }
            return this.cls.getCanonicalName().compareTo(o.cls.getCanonicalName());
        }
    }
}
