// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.snakeyaml.events;

import us.ajg0702.leaderboards.libs.snakeyaml.error.Mark;

public final class MappingEndEvent extends CollectionEndEvent
{
    public MappingEndEvent(final Mark startMark, final Mark endMark) {
        super(startMark, endMark);
    }
    
    @Override
    public ID getEventId() {
        return ID.MappingEnd;
    }
}
