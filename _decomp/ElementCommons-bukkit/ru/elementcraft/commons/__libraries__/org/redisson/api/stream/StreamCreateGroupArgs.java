// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.stream;

import ru.elementcraft.commons.__libraries__.org.redisson.api.StreamMessageId;

public interface StreamCreateGroupArgs
{
    StreamCreateGroupArgs entriesRead(final int p0);
    
    StreamCreateGroupArgs makeStream();
    
    StreamCreateGroupArgs id(final StreamMessageId p0);
    
    default StreamCreateGroupArgs name(final String value) {
        return new StreamCreateGroupParams(value);
    }
}
