// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.snakeyaml.emitter;

import java.io.IOException;
import us.ajg0702.leaderboards.libs.snakeyaml.events.Event;

public interface Emitable
{
    void emit(final Event p0) throws IOException;
}
