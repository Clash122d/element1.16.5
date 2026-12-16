// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands.arguments;

import java.util.Collection;
import java.util.Set;
import ru.cwcode.commands.api.Sender;
import java.util.stream.Collector;
import java.util.function.Supplier;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.HashMap;
import java.util.stream.Stream;
import java.util.Map;
import ru.cwcode.commands.Argument;

public class EnumArg extends Argument
{
    private final String name;
    private Map<String, Enum> values;
    
    public EnumArg(final Enum[] values, final String name) {
        this.name = name;
        this.values = Stream.of((Enum[])values).collect((Collector<? super Enum, ?, Map<String, Enum>>)Collectors.toMap((Function<? super Enum, ?>)Enum::name, anEnum -> anEnum, (o, o2) -> o, (Supplier<R>)HashMap::new));
    }
    
    @Override
    public boolean valid(final String s) {
        return this.values.containsKey(s);
    }
    
    @Override
    public Set<String> completions(final Sender commandSender) {
        return this.values.keySet();
    }
    
    @Override
    public Object map() {
        return this.values.get(this.raw);
    }
    
    @Override
    public String argumentName() {
        return this.name;
    }
}
