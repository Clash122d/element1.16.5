// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.reflect;

import java.util.HashMap;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.Map;

public class ObjectWriter
{
    private static final Map<Class<?>, StructureModifier<Object>> CACHE;
    
    private StructureModifier<Object> getModifier(final Class<?> type) {
        StructureModifier<Object> modifier = ObjectWriter.CACHE.get(type);
        if (modifier == null) {
            final StructureModifier<Object> value = new StructureModifier<Object>(type, null, false);
            modifier = ObjectWriter.CACHE.putIfAbsent(type, value);
            if (modifier == null) {
                modifier = value;
            }
        }
        return modifier;
    }
    
    public void copyTo(final Object source, final Object destination, final Class<?> commonType) {
        this.copyToInternal(source, destination, commonType, true);
    }
    
    protected void transformField(final StructureModifier<Object> modifierSource, final StructureModifier<Object> modifierDest, final int fieldIndex) {
        final Object value = modifierSource.read(fieldIndex);
        modifierDest.write(fieldIndex, value);
    }
    
    private void copyToInternal(final Object source, final Object destination, final Class<?> commonType, final boolean copyPublic) {
        final StructureModifier<Object> modifier = this.getModifier(commonType);
        final StructureModifier<Object> modifierSource = modifier.withTarget(source);
        final StructureModifier<Object> modifierDest = modifier.withTarget(destination);
        try {
            for (int i = 0; i < modifierSource.size(); ++i) {
                final Field field = modifierSource.getField(i);
                final int mod = field.getModifiers();
                if (!Modifier.isStatic(mod) && (!Modifier.isPublic(mod) || copyPublic)) {
                    this.transformField(modifierSource, modifierDest, i);
                }
            }
            final Class<?> superclass = commonType.getSuperclass();
            if (superclass != null && !superclass.equals(Object.class)) {
                this.copyToInternal(source, destination, superclass, false);
            }
        }
        catch (final Exception e) {
            throw new RuntimeException("Unable to copy fields from " + commonType.getName(), e);
        }
    }
    
    static {
        CACHE = new HashMap<Class<?>, StructureModifier<Object>>();
    }
}
