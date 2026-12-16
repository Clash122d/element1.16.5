// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.libs.configurate.yaml.internal.snakeyaml.emitter;

import java.io.IOException;
import com.earth2me.essentials.libs.configurate.yaml.internal.snakeyaml.events.Event;

public interface Emitable
{
    void emit(final Event p0) throws IOException;
}
