// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.libs.mcstructs.core.utils;

import java.util.function.Function;
import java.util.function.Predicate;
import java.util.ArrayList;
import java.util.List;

public class ToString
{
    private final Class<?> clazz;
    private final List<String> fields;
    
    public static ToString of(final Object object) {
        return of(object.getClass());
    }
    
    public static ToString of(final Class<?> clazz) {
        return new ToString(clazz);
    }
    
    private ToString(final Class<?> clazz) {
        this.clazz = clazz;
        this.fields = new ArrayList<String>();
    }
    
    public <T> ToString add(final String name, final T value) {
        return this.add(name, value, v -> true);
    }
    
    public <T> ToString add(final String name, final T value, final Predicate<T> condition) {
        return this.add(name, value, condition, String::valueOf);
    }
    
    public <T> ToString add(final String name, final T value, final Predicate<T> condition, final Function<T, String> mapper) {
        if (condition.test(value)) {
            String val = mapper.apply(value);
            if (value instanceof String) {
                val = "'" + val + "'";
            }
            this.fields.add(name + "=" + val);
        }
        return this;
    }
    
    @Override
    public String toString() {
        return this.clazz.getSimpleName() + "{" + String.join(", ", this.fields) + "}";
    }
}
