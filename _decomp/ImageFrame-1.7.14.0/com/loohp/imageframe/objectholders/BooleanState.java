// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.objectholders;

import java.util.Collections;
import java.util.stream.Collector;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.LinkedHashMap;
import java.util.Arrays;
import com.google.gson.JsonPrimitive;
import java.util.function.BooleanSupplier;
import com.google.gson.JsonElement;
import java.util.Map;

public enum BooleanState implements UnsetState, PreferenceState
{
    TRUE((JsonElement)new JsonPrimitive(Boolean.valueOf(true))), 
    FALSE((JsonElement)new JsonPrimitive(Boolean.valueOf(false))), 
    UNSET((JsonElement)new JsonPrimitive("unset"));
    
    public static final Map<String, BooleanState> STRING_VALUES_MAP;
    private final JsonElement jsonValue;
    
    private BooleanState(final JsonElement jsonValue) {
        this.jsonValue = jsonValue;
    }
    
    @Override
    public String toString() {
        return this.name().toLowerCase();
    }
    
    @Override
    public boolean isUnset() {
        return this.equals(BooleanState.UNSET);
    }
    
    @Override
    public JsonElement getJsonValue() {
        return this.jsonValue;
    }
    
    public Boolean getRawValue() {
        switch (this.ordinal()) {
            case 0: {
                return Boolean.TRUE;
            }
            case 1: {
                return Boolean.FALSE;
            }
            case 2: {
                return null;
            }
            default: {
                return null;
            }
        }
    }
    
    public boolean getRawValue(final boolean unsetIsTrue) {
        switch (this.ordinal()) {
            case 0: {
                return Boolean.TRUE;
            }
            case 1: {
                return Boolean.FALSE;
            }
            case 2: {
                return unsetIsTrue;
            }
            default: {
                return unsetIsTrue;
            }
        }
    }
    
    public boolean getCalculatedValue(final BooleanSupplier unsetValueFunction) {
        switch (this.ordinal()) {
            case 0: {
                return true;
            }
            case 1: {
                return false;
            }
            case 2: {
                return unsetValueFunction.getAsBoolean();
            }
            default: {
                return unsetValueFunction.getAsBoolean();
            }
        }
    }
    
    public static BooleanState fromBoolean(final boolean value) {
        return value ? BooleanState.TRUE : BooleanState.FALSE;
    }
    
    public static BooleanState fromBoolean(final Boolean value) {
        return (value == null) ? BooleanState.UNSET : fromBoolean((boolean)value);
    }
    
    public static BooleanState fromString(final String value) {
        return BooleanState.STRING_VALUES_MAP.getOrDefault(value.toLowerCase(), BooleanState.UNSET);
    }
    
    public static BooleanState fromJsonValue(final JsonElement jsonValue) {
        if (jsonValue.isJsonPrimitive()) {
            final JsonPrimitive jsonPrimitive = jsonValue.getAsJsonPrimitive();
            if (jsonPrimitive.isBoolean()) {
                return fromBoolean(jsonPrimitive.getAsBoolean());
            }
            if (jsonPrimitive.isString()) {
                return fromString(jsonPrimitive.getAsString());
            }
        }
        return BooleanState.UNSET;
    }
    
    static {
        STRING_VALUES_MAP = Collections.unmodifiableMap((Map<? extends String, ? extends BooleanState>)Arrays.stream(values()).collect((Collector<? super BooleanState, ?, Map<? extends K, ? extends V>>)Collectors.toMap(e -> e.toString(), e -> e, (x, y) -> y, (Supplier<R>)LinkedHashMap::new)));
    }
}
