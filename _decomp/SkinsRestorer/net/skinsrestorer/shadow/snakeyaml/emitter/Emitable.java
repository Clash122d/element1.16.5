// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.snakeyaml.emitter;

import java.io.IOException;
import net.skinsrestorer.shadow.snakeyaml.events.Event;

public interface Emitable
{
    void emit(final Event p0) throws IOException;
}
