// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.commands;

import me.yic.xc_libs.redis.jedis.params.CommandListFilterByParams;
import me.yic.xc_libs.redis.jedis.resps.CommandInfo;
import me.yic.xc_libs.redis.jedis.util.KeyValue;
import java.util.List;
import me.yic.xc_libs.redis.jedis.resps.CommandDocument;
import java.util.Map;

public interface CommandCommands
{
    long commandCount();
    
    Map<String, CommandDocument> commandDocs(final String... p0);
    
    List<String> commandGetKeys(final String... p0);
    
    List<KeyValue<String, List<String>>> commandGetKeysAndFlags(final String... p0);
    
    Map<String, CommandInfo> commandInfo(final String... p0);
    
    List<String> commandList();
    
    List<String> commandListFilterBy(final CommandListFilterByParams p0);
}
