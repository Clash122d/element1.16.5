// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol;

import java.util.List;

public interface QueueCommand
{
    List<CommandData<Object, Object>> getPubSubOperations();
    
    boolean tryFailure(final Throwable p0);
    
    boolean isExecuted();
    
    boolean isBlockingCommand();
}
