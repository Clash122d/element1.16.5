// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.minimessage.libs.net.kyori.adventure.text.minimessage.tag;

import org.by1337.blib.minimessage.libs.net.kyori.adventure.internal.Internals;
import org.by1337.blib.minimessage.libs.net.kyori.examination.Examinable;

abstract class AbstractTag implements Tag, Examinable
{
    @Override
    public final String toString() {
        return Internals.toString(this);
    }
}
