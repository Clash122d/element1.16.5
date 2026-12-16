// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.minimessage.tag;

import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.internal.Internals;
import xyz.jpenilla.announcerplus.lib.net.kyori.examination.Examinable;

abstract class AbstractTag implements Tag, Examinable
{
    @Override
    public final String toString() {
        return Internals.toString(this);
    }
}
