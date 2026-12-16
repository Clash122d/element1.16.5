// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.libs.mcstructs.text.serializer.subtypes;

import com.viaversion.viaversion.libs.mcstructs.text.ATextComponent;
import com.viaversion.viaversion.libs.mcstructs.text.serializer.ITypedSerializer;

public interface ITextComponentSerializer<T> extends ITypedSerializer<T, ATextComponent>
{
    IStyleSerializer<T> getStyleSerializer();
}
