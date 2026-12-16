// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.libs.rosegarden.command.argument;

import java.util.Collection;
import java.util.ArrayList;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.InputIterator;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.Argument;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.CommandContext;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Comparator;
import java.util.TreeMap;
import java.util.function.Function;
import java.util.List;
import java.util.Map;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.ArgumentHandler;

public class ValuesArgumentHandler<T> extends ArgumentHandler<T>
{
    private final Map<String, T> values;
    
    protected ValuesArgumentHandler(final Class<T> clazz, final List<T> values) {
        super(clazz);
        this.values = values.stream().collect((Collector<? super Object, ?, Map<String, T>>)Collectors.toMap((Function<? super Object, ?>)Object::toString, (Function<? super Object, ?>)Function.identity(), (t, t2) -> {
            throw new IllegalStateException("Duplicate toString values not allowed");
        }, () -> new TreeMap((Comparator<? super Object>)String.CASE_INSENSITIVE_ORDER)));
    }
    
    @Override
    public T handle(final CommandContext context, final Argument argument, final InputIterator inputIterator) throws HandledArgumentException {
        final String input = inputIterator.next();
        final T value = this.values.get(input);
        if (value == null) {
            throw new HandledArgumentException("argument-handler-value");
        }
        return value;
    }
    
    @Override
    public List<String> suggest(final CommandContext context, final Argument argument, final String[] args) {
        return new ArrayList<String>(this.values.keySet());
    }
}
