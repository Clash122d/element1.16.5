// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.google.gson.internal;

import java.io.IOException;
import net.skinsrestorer.shadow.google.gson.stream.JsonReader;

public abstract class JsonReaderInternalAccess
{
    public static JsonReaderInternalAccess INSTANCE;
    
    public abstract void promoteNameToValue(final JsonReader p0) throws IOException;
}
