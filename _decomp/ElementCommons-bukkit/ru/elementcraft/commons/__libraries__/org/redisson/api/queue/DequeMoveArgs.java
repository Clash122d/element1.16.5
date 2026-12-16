// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.queue;

public interface DequeMoveArgs
{
    default DequeMoveDestination pollLast() {
        return new DequeMoveParams(DequeMoveParams.Direction.RIGHT);
    }
    
    default DequeMoveDestination pollFirst() {
        return new DequeMoveParams(DequeMoveParams.Direction.LEFT);
    }
}
