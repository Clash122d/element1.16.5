// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.queue;

public interface DequeMoveDestination extends DequeMoveArgs
{
    DequeMoveArgs addFirstTo(final String p0);
    
    DequeMoveArgs addLastTo(final String p0);
}
