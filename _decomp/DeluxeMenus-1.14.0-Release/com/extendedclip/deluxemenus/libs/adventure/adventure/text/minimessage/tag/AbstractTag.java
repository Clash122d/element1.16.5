// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.adventure.adventure.text.minimessage.tag;

import com.extendedclip.deluxemenus.libs.adventure.adventure.internal.Internals;
import com.extendedclip.deluxemenus.libs.adventure.examination.Examinable;

abstract class AbstractTag implements Tag, Examinable
{
    @Override
    public final String toString() {
        return Internals.toString(this);
    }
}
