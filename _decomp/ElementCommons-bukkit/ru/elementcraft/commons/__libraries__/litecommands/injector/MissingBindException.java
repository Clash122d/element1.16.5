// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.injector;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.List;

public class MissingBindException extends InjectException
{
    private final List<Class<?>> missing;
    private final String message;
    
    public MissingBindException(final List<Class<?>> missing, final String message) {
        super(message);
        this.missing = missing;
        this.message = message;
    }
    
    @Override
    public String getMessage() {
        return ((this.message != null) ? (this.message + " ") : "Cannot find binds for ") + "[" + this.missing.stream().map((Function<? super Object, ?>)Class::getName).collect((Collector<? super Object, ?, String>)Collectors.joining(", ")) + "]";
    }
}
