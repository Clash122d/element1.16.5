// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol;

import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.convertor.EmptyConvertor;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.convertor.Convertor;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.MultiDecoder;

public class RedisCommand<R>
{
    private final String name;
    private final String subName;
    private final MultiDecoder<R> replayMultiDecoder;
    Convertor<R> convertor;
    
    public RedisCommand(final RedisCommand<R> command, final String name) {
        this.convertor = new EmptyConvertor<R>();
        this.name = name;
        this.subName = command.subName;
        this.replayMultiDecoder = command.replayMultiDecoder;
        this.convertor = command.convertor;
    }
    
    public RedisCommand(final RedisCommand<R> command, final String name, final Convertor<R> convertor) {
        this.convertor = new EmptyConvertor<R>();
        this.name = name;
        this.subName = command.subName;
        this.replayMultiDecoder = command.replayMultiDecoder;
        this.convertor = convertor;
    }
    
    public RedisCommand(final String name) {
        this(name, (String)null);
    }
    
    public RedisCommand(final String name, final String subName) {
        this(name, subName, (MultiDecoder)null);
    }
    
    public RedisCommand(final String name, final String subName, final Convertor<R> convertor) {
        this(name, subName);
        this.convertor = convertor;
    }
    
    public RedisCommand(final String name, final Convertor<R> convertor) {
        this(name, null, (MultiDecoder)null);
        this.convertor = convertor;
    }
    
    public RedisCommand(final String name, final MultiDecoder<R> replayMultiDecoder) {
        this(name, null, replayMultiDecoder);
    }
    
    public RedisCommand(final String name, final MultiDecoder<R> replayMultiDecoder, final Convertor<R> convertor) {
        this(name, replayMultiDecoder);
        this.convertor = convertor;
    }
    
    public RedisCommand(final String name, final String subName, final MultiDecoder<R> replayMultiDecoder) {
        this.convertor = new EmptyConvertor<R>();
        this.name = name;
        this.subName = subName;
        if (replayMultiDecoder != null) {
            this.replayMultiDecoder = replayMultiDecoder;
        }
        else {
            this.replayMultiDecoder = (MultiDecoder<R>)((parts, state) -> parts);
        }
    }
    
    public String getSubName() {
        return this.subName;
    }
    
    public String getName() {
        return this.name;
    }
    
    public MultiDecoder<R> getReplayMultiDecoder() {
        return this.replayMultiDecoder;
    }
    
    public Convertor<R> getConvertor() {
        return this.convertor;
    }
    
    public boolean isNoRetry() {
        return RedisCommands.NO_RETRY.contains(this.getName()) || RedisCommands.NO_RETRY_COMMANDS.contains(this);
    }
    
    public boolean isBlockingCommand() {
        return RedisCommands.BLOCKING_COMMAND_NAMES.contains(this.getName()) || RedisCommands.BLOCKING_COMMANDS.contains(this);
    }
    
    @Override
    public String toString() {
        final StringBuilder str = new StringBuilder();
        str.append("(").append(this.name);
        if (this.subName != null) {
            str.append(" ").append(this.subName);
        }
        str.append(")");
        return str.toString();
    }
}
