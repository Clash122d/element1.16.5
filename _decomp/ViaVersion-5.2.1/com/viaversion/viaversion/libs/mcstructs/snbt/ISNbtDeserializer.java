// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.libs.mcstructs.snbt;

import com.viaversion.viaversion.libs.mcstructs.snbt.exceptions.SNbtDeserializeException;
import com.viaversion.nbt.tag.Tag;

public interface ISNbtDeserializer<T extends Tag>
{
    T deserialize(final String p0) throws SNbtDeserializeException;
    
    Tag deserializeValue(final String p0) throws SNbtDeserializeException;
}
