// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.locale.placeholders;

import java.util.Map;

public interface PlaceholderTypesRegistry
{
    void registerType(final PlaceholderType<?> p0);
    
    PlaceholderType<?> findMatchingType(final Object p0);
    
    Object[] convert(final Map<String, Object> p0);
}
