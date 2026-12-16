// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.options;

import ru.elementcraft.commons.__libraries__.org.redisson.api.IdGenerator;
import java.time.Duration;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;

public interface ExecutorOptions extends CodecOptions<ExecutorOptions, Codec>
{
    default ExecutorOptions name(final String name) {
        return new ExecutorParams(name);
    }
    
    ExecutorOptions taskRetryInterval(final Duration p0);
    
    ExecutorOptions idGenerator(final IdGenerator p0);
}
