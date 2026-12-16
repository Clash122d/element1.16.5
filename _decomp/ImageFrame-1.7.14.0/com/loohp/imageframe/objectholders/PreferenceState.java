// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.objectholders;

import com.google.gson.JsonElement;

public interface PreferenceState
{
    String name();
    
    JsonElement getJsonValue();
}
