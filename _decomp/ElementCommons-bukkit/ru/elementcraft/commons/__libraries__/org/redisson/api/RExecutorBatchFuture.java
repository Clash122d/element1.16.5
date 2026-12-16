// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.List;

public interface RExecutorBatchFuture extends RFuture<Void>
{
    List<RExecutorFuture<?>> getTaskFutures();
}
