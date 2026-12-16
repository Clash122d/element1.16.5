// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.gson;

import java.io.IOException;
import de.Keyle.MyPet.util.gson.stream.JsonReader;

public interface ToNumberStrategy
{
    Number readNumber(final JsonReader p0) throws IOException;
}
