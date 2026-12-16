// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.snakeyaml.events;

import net.skinsrestorer.shadow.snakeyaml.error.Mark;

public abstract class CollectionEndEvent extends Event
{
    public CollectionEndEvent(final Mark startMark, final Mark endMark) {
        super(startMark, endMark);
    }
}
