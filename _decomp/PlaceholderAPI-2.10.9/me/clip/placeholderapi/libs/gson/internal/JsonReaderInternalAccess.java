// 
// Decompiled by Procyon v0.6.0
// 

package me.clip.placeholderapi.libs.gson.internal;

import java.io.IOException;
import me.clip.placeholderapi.libs.gson.stream.JsonReader;

public abstract class JsonReaderInternalAccess
{
    public static JsonReaderInternalAccess INSTANCE;
    
    public abstract void promoteNameToValue(final JsonReader p0) throws IOException;
}
