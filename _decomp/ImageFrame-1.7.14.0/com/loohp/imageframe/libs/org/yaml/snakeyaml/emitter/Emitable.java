// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.libs.org.yaml.snakeyaml.emitter;

import java.io.IOException;
import com.loohp.imageframe.libs.org.yaml.snakeyaml.events.Event;

public interface Emitable
{
    void emit(final Event p0) throws IOException;
}
