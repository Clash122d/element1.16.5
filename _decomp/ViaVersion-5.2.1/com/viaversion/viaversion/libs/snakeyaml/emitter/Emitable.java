// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.libs.snakeyaml.emitter;

import java.io.IOException;
import com.viaversion.viaversion.libs.snakeyaml.events.Event;

public interface Emitable
{
    void emit(final Event p0) throws IOException;
}
