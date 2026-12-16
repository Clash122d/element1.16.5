// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.formatting.text.util;

import java.util.Optional;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.function.Function;
import java.util.Map;

public final class NameMap<E extends Enum<E>>
{
    private final Map<String, E> nameToValue;
    private final Map<E, String> valueToName;
    
    private NameMap(final Map<String, E> nameToValue, final Map<E, String> valueToName) {
        this.nameToValue = nameToValue;
        this.valueToName = valueToName;
    }
    
    public static <E extends Enum<E>> NameMap<E> create(final Class<E> type, final Function<E, String> namer) {
        final E[] constants = type.getEnumConstants();
        final int length = constants.length;
        final Map<String, E> nameToValue = new HashMap<String, E>(length);
        final Map<E, String> valueToName = new EnumMap<E, String>(type);
        for (final E constant : constants) {
            final String name = namer.apply(constant);
            nameToValue.put(name, constant);
            valueToName.put(constant, name);
        }
        return new NameMap<E>(Collections.unmodifiableMap((Map<? extends String, ? extends E>)nameToValue), Collections.unmodifiableMap((Map<? extends E, ? extends String>)valueToName));
    }
    
    @Deprecated
    public static <E extends Enum<E>> NameMap<E> create(final E[] constants, final Function<E, String> namer) {
        final int length = constants.length;
        final Map<String, E> nameToValue = new HashMap<String, E>(length);
        final Map<E, String> valueToName = new HashMap<E, String>(length);
        for (final E constant : constants) {
            final String name = namer.apply(constant);
            nameToValue.put(name, constant);
            valueToName.put(constant, name);
        }
        return new NameMap<E>(Collections.unmodifiableMap((Map<? extends String, ? extends E>)nameToValue), Collections.unmodifiableMap((Map<? extends E, ? extends String>)valueToName));
    }
    
    public String name(final E value) {
        return this.valueToName.get(value);
    }
    
    public Optional<E> value(final String name) {
        return Optional.ofNullable(this.nameToValue.get(name));
    }
    
    @Deprecated
    public Optional<E> get(final String name) {
        return this.value(name);
    }
}
