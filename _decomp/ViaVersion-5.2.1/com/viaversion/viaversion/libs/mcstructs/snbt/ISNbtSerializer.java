// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.libs.mcstructs.snbt;

import com.viaversion.viaversion.libs.mcstructs.snbt.exceptions.SNbtSerializeException;
import com.viaversion.nbt.tag.Tag;

public interface ISNbtSerializer
{
    String serialize(final Tag p0) throws SNbtSerializeException;
}
