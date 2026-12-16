// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.commands;

import me.yic.xc_libs.redis.jedis.graph.RedisGraphCommands;
import me.yic.xc_libs.redis.jedis.bloom.commands.RedisBloomCommands;
import me.yic.xc_libs.redis.jedis.timeseries.RedisTimeSeriesCommands;
import me.yic.xc_libs.redis.jedis.json.RedisJsonCommands;
import me.yic.xc_libs.redis.jedis.search.RediSearchCommands;

public interface RedisModuleCommands extends RediSearchCommands, RedisJsonCommands, RedisTimeSeriesCommands, RedisBloomCommands, RedisGraphCommands
{
}
