// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.util;

import de.Keyle.MyPet.util.gson.JsonObject;

public interface JsonStorage
{
    JsonObject save();
    
    void load(final JsonObject p0);
}
