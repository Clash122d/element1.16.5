// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.executors;

import me.yic.xc_libs.redis.jedis.CommandObject;

public interface CommandExecutor extends AutoCloseable
{
     <T> T executeCommand(final CommandObject<T> p0);
}
