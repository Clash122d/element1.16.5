// 
// Decompiled by Procyon v0.6.0
// 

package com.froobworld.saml.data;

import com.google.gson.JsonParser;
import org.bukkit.persistence.PersistentDataAdapterContext;
import org.bukkit.persistence.PersistentDataType;

public class FrozenEntityDataType implements PersistentDataType<String, FrozenEntityData>
{
    public Class<String> getPrimitiveType() {
        return String.class;
    }
    
    public Class<FrozenEntityData> getComplexType() {
        return FrozenEntityData.class;
    }
    
    public String toPrimitive(final FrozenEntityData freezeData, final PersistentDataAdapterContext persistentDataAdapterContext) {
        return freezeData.toJsonObject().toString();
    }
    
    public FrozenEntityData fromPrimitive(final String string, final PersistentDataAdapterContext persistentDataAdapterContext) {
        return FrozenEntityData.fromJsonObject(new JsonParser().parse(string).getAsJsonObject());
    }
}
