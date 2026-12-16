// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.command.argument;

import org.by1337.blib.command.CommandSyntaxError;
import java.util.stream.Collector;
import org.jetbrains.annotations.Nullable;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Arrays;
import org.by1337.blib.util.OldEnumFixer;
import java.util.List;
import java.util.function.Predicate;
import java.util.Map;

public class ArgumentEnumValue<T> extends ArgumentSetList<T>
{
    private final Map<String, Object> values;
    
    public <E extends Enum<E>> ArgumentEnumValue(final String name, final Class<E> anEnum, final Predicate<E> filter) {
        super(name, process(anEnum, filter));
        this.values = nameToValueMap(anEnum);
    }
    
    public ArgumentEnumValue(final String name, final Class<? extends Enum<?>> anEnum) {
        super(name, process(anEnum, null));
        this.values = nameToValueMap(anEnum);
    }
    
    public ArgumentEnumValue(final String name, final List<String> exx, final Class<? extends Enum<?>> anEnum) {
        super(name, exx, process(anEnum, null));
        this.values = nameToValueMap(anEnum);
    }
    
    private static Map<String, Object> nameToValueMap(final Class<?> anEnum) {
        if (OldEnumFixer.isOldEnum(anEnum)) {
            return OldEnumFixer.getNameToValueMap(anEnum);
        }
        return Arrays.stream(anEnum.getEnumConstants()).collect(Collectors.toMap(v -> ((Enum)v).name(), Function.identity()));
    }
    
    private static <E> List<String> process(final Class<E> anEnum, @Nullable final Predicate<E> filter) {
        final boolean isOldEnum = OldEnumFixer.isOldEnum(anEnum);
        E[] values;
        if (isOldEnum) {
            values = OldEnumFixer.values(anEnum);
        }
        else {
            values = anEnum.getEnumConstants();
        }
        return Arrays.stream(values).filter(v -> filter == null || filter.test(v)).map(v -> {
            if (isOldEnum) {
                return OldEnumFixer.name(v);
            }
            else {
                return ((Enum)v).name();
            }
        }).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
    }
    
    @Override
    public Object process(final T sender, final String str) throws CommandSyntaxError {
        final String val = (String)super.process(sender, str);
        if (val == null || val.isEmpty()) {
            return null;
        }
        return this.values.get(val);
    }
    
    @Override
    public boolean allowAsync() {
        return true;
    }
}
