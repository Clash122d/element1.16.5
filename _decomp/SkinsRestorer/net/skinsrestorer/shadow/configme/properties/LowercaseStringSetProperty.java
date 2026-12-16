// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.configme.properties;

import java.util.Collections;
import java.util.function.Supplier;
import java.util.LinkedHashSet;
import java.util.stream.Stream;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.Set;
import java.util.stream.Collector;
import java.util.Collection;
import java.util.Arrays;
import net.skinsrestorer.shadow.jbannotations.NotNull;

public class LowercaseStringSetProperty extends StringSetProperty
{
    public LowercaseStringSetProperty(@NotNull final String path, @NotNull final String... defaultEntries) {
        super(path, toLowercaseLinkedHashSet(Arrays.stream(defaultEntries)));
    }
    
    public LowercaseStringSetProperty(@NotNull final String path, @NotNull final Collection<String> defaultEntries) {
        super(path, toLowercaseLinkedHashSet(defaultEntries.stream()));
    }
    
    @NotNull
    @Override
    protected Collector<String, ?, Set<String>> setCollector() {
        final Function<String, String> toLowerCaseFn = (Function<String, String>)(value -> String.valueOf(value).toLowerCase());
        return Collectors.mapping((Function<? super String, ?>)toLowerCaseFn, (Collector<? super Object, ?, Set<String>>)super.setCollector());
    }
    
    @NotNull
    protected static Set<String> toLowercaseLinkedHashSet(@NotNull final Stream<String> valuesStream) {
        final Set<String> valuesLowercase = valuesStream.map((Function<? super String, ?>)String::toLowerCase).collect((Collector<? super Object, ?, Set<String>>)Collectors.toCollection((Supplier<R>)LinkedHashSet::new));
        return Collections.unmodifiableSet((Set<? extends String>)valuesLowercase);
    }
}
