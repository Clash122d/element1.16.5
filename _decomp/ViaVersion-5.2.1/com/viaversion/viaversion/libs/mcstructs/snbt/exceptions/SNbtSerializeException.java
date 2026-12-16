// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.libs.mcstructs.snbt.exceptions;

import com.viaversion.nbt.tag.Tag;

public class SNbtSerializeException extends Exception
{
    public SNbtSerializeException(final Tag type) {
        super("Unable to serialize nbt type " + type.getClass().getSimpleName());
    }
}
