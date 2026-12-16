// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;

public enum FunctionResult
{
    BOOLEAN((RedisCommand<?>)RedisCommands.FCALL_BOOLEAN_SAFE), 
    LONG((RedisCommand<?>)RedisCommands.FCALL_LONG), 
    LIST((RedisCommand<?>)RedisCommands.FCALL_LIST), 
    STRING((RedisCommand<?>)RedisCommands.FCALL_STRING), 
    VALUE((RedisCommand<?>)RedisCommands.FCALL_OBJECT), 
    MAPVALUE((RedisCommand<?>)RedisCommands.FCALL_MAP_VALUE), 
    MAPVALUELIST((RedisCommand<?>)RedisCommands.FCALL_MAP_VALUE_LIST);
    
    private final RedisCommand<?> command;
    
    private FunctionResult(final RedisCommand<?> command) {
        this.command = command;
    }
    
    public RedisCommand<?> getCommand() {
        return this.command;
    }
}
