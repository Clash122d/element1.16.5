// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.google.gson;

import java.lang.reflect.Type;

public interface JsonDeserializationContext
{
     <T> T deserialize(final JsonElement p0, final Type p1) throws JsonParseException;
}
