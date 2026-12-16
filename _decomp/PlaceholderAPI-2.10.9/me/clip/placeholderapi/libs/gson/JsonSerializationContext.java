// 
// Decompiled by Procyon v0.6.0
// 

package me.clip.placeholderapi.libs.gson;

import java.lang.reflect.Type;

public interface JsonSerializationContext
{
    JsonElement serialize(final Object p0);
    
    JsonElement serialize(final Object p0, final Type p1);
}
