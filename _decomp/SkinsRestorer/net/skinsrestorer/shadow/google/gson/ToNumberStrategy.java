// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.google.gson;

import java.io.IOException;
import net.skinsrestorer.shadow.google.gson.stream.JsonReader;

public interface ToNumberStrategy
{
    Number readNumber(final JsonReader p0) throws IOException;
}
