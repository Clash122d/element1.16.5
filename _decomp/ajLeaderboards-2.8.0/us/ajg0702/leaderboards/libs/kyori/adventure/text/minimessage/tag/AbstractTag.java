// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.kyori.adventure.text.minimessage.tag;

import us.ajg0702.leaderboards.libs.kyori.adventure.internal.Internals;
import us.ajg0702.leaderboards.libs.kyori.examination.Examinable;

abstract class AbstractTag implements Tag, Examinable
{
    @Override
    public final String toString() {
        return Internals.toString(this);
    }
}
