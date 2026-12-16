// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import java.util.Collection;
import java.util.function.Function;
import java.util.List;

public interface RScript extends RScriptAsync
{
     <R> R evalSha(final Mode p0, final String p1, final ReturnType p2, final List<Object> p3, final Object... p4);
    
     <R> R evalSha(final Mode p0, final String p1, final ReturnType p2, final Function<Collection<R>, R> p3, final Object... p4);
    
     <R> R evalSha(final String p0, final Mode p1, final String p2, final ReturnType p3, final List<Object> p4, final Object... p5);
    
     <R> R evalSha(final Mode p0, final String p1, final ReturnType p2);
    
     <R> R eval(final String p0, final Mode p1, final String p2, final ReturnType p3, final List<Object> p4, final Object... p5);
    
     <R> R eval(final Mode p0, final String p1, final ReturnType p2, final Function<Collection<R>, R> p3, final Object... p4);
    
     <R> R eval(final Mode p0, final String p1, final ReturnType p2, final List<Object> p3, final Object... p4);
    
     <R> R eval(final Mode p0, final String p1, final ReturnType p2);
    
    String scriptLoad(final String p0);
    
    List<Boolean> scriptExists(final String... p0);
    
    void scriptKill();
    
    void scriptFlush();
    
    public enum Mode
    {
        READ_ONLY, 
        READ_WRITE;
    }
    
    public enum ReturnType
    {
        BOOLEAN((RedisCommand<?>)RedisCommands.EVAL_BOOLEAN_SAFE), 
        INTEGER((RedisCommand<?>)RedisCommands.EVAL_LONG), 
        MULTI((RedisCommand<?>)RedisCommands.EVAL_LIST), 
        STATUS((RedisCommand<?>)RedisCommands.EVAL_STRING), 
        VALUE((RedisCommand<?>)RedisCommands.EVAL_OBJECT), 
        MAPVALUE((RedisCommand<?>)RedisCommands.EVAL_MAP_VALUE), 
        MAPVALUELIST((RedisCommand<?>)RedisCommands.EVAL_MAP_VALUE_LIST);
        
        private final RedisCommand<?> command;
        
        private ReturnType(final RedisCommand<?> command) {
            this.command = command;
        }
        
        public RedisCommand<?> getCommand() {
            return this.command;
        }
    }
}
