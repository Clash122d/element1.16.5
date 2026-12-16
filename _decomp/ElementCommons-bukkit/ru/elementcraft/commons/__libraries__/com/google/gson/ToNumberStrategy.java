// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.gson;

import java.io.IOException;
import ru.elementcraft.commons.__libraries__.com.google.gson.stream.JsonReader;

public interface ToNumberStrategy
{
    Number readNumber(final JsonReader p0) throws IOException;
}
