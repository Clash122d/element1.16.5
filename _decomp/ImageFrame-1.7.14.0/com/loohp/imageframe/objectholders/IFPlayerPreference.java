// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.objectholders;

import java.util.concurrent.ConcurrentHashMap;
import java.util.Objects;
import java.util.Collections;
import java.util.Collection;
import com.google.gson.JsonElement;
import java.util.function.Function;
import java.util.Map;

public class IFPlayerPreference<T>
{
    private static final Map<String, IFPlayerPreference<?>> VALUES;
    public static final IFPlayerPreference<BooleanState> VIEW_ANIMATED_MAPS;
    private final String name;
    private final String jsonName;
    private final Class<T> type;
    private final Map<String, T> suggestedValues;
    private final Function<IFPlayer, T> defaultValue;
    private final Function<T, JsonElement> serializer;
    private final Function<JsonElement, T> deserializer;
    private final Function<String, StringDeserializerResult<T>> stringDeserializer;
    
    public static void register(final IFPlayerPreference<?> preference) {
        IFPlayerPreference.VALUES.put(preference.name(), preference);
    }
    
    public static Collection<IFPlayerPreference<?>> values() {
        return Collections.unmodifiableCollection((Collection<? extends IFPlayerPreference<?>>)IFPlayerPreference.VALUES.values());
    }
    
    public static IFPlayerPreference<?> valueOf(final String name) {
        return IFPlayerPreference.VALUES.get(name);
    }
    
    IFPlayerPreference(final String name, final String jsonName, final Class<T> type, final Map<String, T> suggestedValues, final Function<IFPlayer, T> defaultValue, final Function<T, JsonElement> serializer, final Function<JsonElement, T> deserializer, final Function<String, StringDeserializerResult<T>> stringDeserializer) {
        this.name = name;
        this.jsonName = jsonName;
        this.type = type;
        this.suggestedValues = Collections.unmodifiableMap((Map<? extends String, ? extends T>)suggestedValues);
        this.defaultValue = defaultValue;
        this.serializer = serializer;
        this.deserializer = deserializer;
        this.stringDeserializer = stringDeserializer;
    }
    
    public String name() {
        return this.name;
    }
    
    public String getJsonName() {
        return this.jsonName;
    }
    
    public Class<T> getType() {
        return this.type;
    }
    
    public Map<String, T> getSuggestedValues() {
        return this.suggestedValues;
    }
    
    public Function<T, JsonElement> getSerializer() {
        return this.serializer;
    }
    
    public <E> Function<E, JsonElement> getSerializer(final Class<E> type) {
        return (Function<E, JsonElement>)this.serializer;
    }
    
    public Function<JsonElement, T> getDeserializer() {
        return this.deserializer;
    }
    
    public <E> Function<JsonElement, E> getDeserializer(final Class<E> type) {
        return (Function<JsonElement, E>)this.deserializer;
    }
    
    public Function<String, StringDeserializerResult<T>> getStringDeserializer() {
        return this.stringDeserializer;
    }
    
    public <E> Function<String, StringDeserializerResult<E>> getStringDeserializer(final Class<E> type) {
        return (Function<String, StringDeserializerResult<E>>)this.stringDeserializer;
    }
    
    public T getDefaultValue(final IFPlayer ifPlayer) {
        return this.defaultValue.apply(ifPlayer);
    }
    
    public <E> E getDefaultValue(final IFPlayer ifPlayer, final Class<E> type) {
        return (E)this.defaultValue.apply(ifPlayer);
    }
    
    @Override
    public String toString() {
        return this.name();
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final IFPlayerPreference<?> that = (IFPlayerPreference<?>)o;
        return Objects.equals(this.name, that.name);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.name);
    }
    
    static {
        VALUES = new ConcurrentHashMap<String, IFPlayerPreference<?>>();
        register(VIEW_ANIMATED_MAPS = new IFPlayerPreference<BooleanState>("VIEW_ANIMATED_MAPS", "viewAnimatedMaps", BooleanState.class, BooleanState.STRING_VALUES_MAP, i -> BooleanState.UNSET, v -> v.getJsonValue(), j -> BooleanState.fromJsonValue(j), s -> StringDeserializerResult.accepted(BooleanState.fromString(s))));
    }
    
    public static class StringDeserializerResult<T>
    {
        public static StringDeserializerResult<?> REJECTED_INSTANCE;
        private final boolean accepted;
        private final T value;
        
        public static <T> StringDeserializerResult<T> rejected() {
            return (StringDeserializerResult<T>)StringDeserializerResult.REJECTED_INSTANCE;
        }
        
        public static <T> StringDeserializerResult<T> accepted(final T result) {
            return new StringDeserializerResult<T>(true, result);
        }
        
        private StringDeserializerResult(final boolean accepted, final T value) {
            this.accepted = accepted;
            this.value = value;
        }
        
        public boolean isAccepted() {
            return this.accepted;
        }
        
        public T getValue() {
            return this.value;
        }
        
        static {
            StringDeserializerResult.REJECTED_INSTANCE = new StringDeserializerResult<Object>(false, null);
        }
    }
}
