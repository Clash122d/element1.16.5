// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.minedi.exception;

import java.util.function.Function;
import java.util.Collection;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;

public class CircularDependencyException extends RuntimeException
{
    final List<Class<?>> stack;
    
    public <T> CircularDependencyException(final Class<T> clazz, final LinkedHashSet<Class<?>> classes) {
        (this.stack = new ArrayList<Class<?>>(classes)).add(clazz);
    }
    
    @Override
    public String getMessage() {
        return "Circular dependency detected: [%s]".formatted(this.stack.stream().map((Function<? super Object, ? extends String>)Class::getSimpleName).reduce("", (acc, c) -> acc + " <- " + c).substring(4));
    }
}
