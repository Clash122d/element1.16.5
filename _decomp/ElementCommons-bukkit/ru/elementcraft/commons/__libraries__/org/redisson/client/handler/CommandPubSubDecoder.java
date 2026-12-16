// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.handler;

import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.StringCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.ByteArrayCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Decoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.ListObjectDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.MultiDecoder;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.pubsub.PubSubMessage;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.pubsub.PubSubPatternMessage;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.pubsub.PubSubStatusMessage;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisConnection;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisPubSubConnection;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.pubsub.Message;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisException;
import java.util.Collection;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.LogHelper;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.QueueCommand;
import io.netty.buffer.ByteBuf;
import io.netty.channel.Channel;
import io.netty.util.AttributeKey;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.QueueCommandHolder;
import io.netty.channel.ChannelHandlerContext;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisClientConfig;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.CommandData;
import ru.elementcraft.commons.__libraries__.org.redisson.client.ChannelName;
import java.util.Map;
import java.util.Set;

public class CommandPubSubDecoder extends CommandDecoder
{
    private static final Set<String> UNSUBSCRIBE_COMMANDS;
    private static final Set<String> SUBSCRIBE_COMMANDS;
    private static final Set<String> MESSAGES;
    private static final Set<String> TYPE_MESSAGES;
    private final Map<ChannelName, PubSubEntry> entries;
    private final Map<PubSubKey, CommandData<Object, Object>> commands;
    private final RedisClientConfig config;
    
    public CommandPubSubDecoder(final RedisClientConfig config) {
        super(config.getAddress().getScheme());
        this.entries = new HashMap<ChannelName, PubSubEntry>();
        this.commands = new ConcurrentHashMap<PubSubKey, CommandData<Object, Object>>();
        this.config = config;
    }
    
    public void addPubSubCommand(final ChannelName channel, final CommandData<Object, Object> data) {
        final String operation = data.getCommand().getName().toLowerCase(Locale.ENGLISH);
        this.commands.put(new PubSubKey(channel, operation), data);
    }
    
    @Override
    protected QueueCommandHolder getCommand(final ChannelHandlerContext ctx) {
        return (QueueCommandHolder)ctx.channel().attr((AttributeKey)CommandsQueuePubSub.CURRENT_COMMAND).get();
    }
    
    @Override
    protected void sendNext(final Channel channel) {
        final CommandsQueuePubSub handler = (CommandsQueuePubSub)channel.pipeline().get((Class)CommandsQueuePubSub.class);
        if (handler != null) {
            handler.sendNextCommand(channel);
        }
        this.state((Object)null);
    }
    
    @Override
    protected void decodeCommand(final Channel channel, final ByteBuf in, QueueCommand data, final int endIndex, final State state) throws Exception {
        try {
            while (in.writerIndex() > in.readerIndex()) {
                if (data != null && ((CommandData)data).getPromise().isDone()) {
                    data = null;
                }
                this.decode(in, (CommandData<Object, Object>)data, null, channel, false, null, 0L, state);
            }
            this.sendNext(channel, data);
        }
        catch (final Exception e) {
            this.log.error("Unable to decode data. channel: {}, reply: {}", new Object[] { channel, LogHelper.toString(in), e });
            if (data != null) {
                data.tryFailure(e);
            }
            this.sendNext(channel);
            throw e;
        }
    }
    
    @Override
    protected void onError(final Channel channel, final String error) {
        final Set<String> cmds = new HashSet<String>(RedisCommands.PUBSUB_COMMANDS);
        cmds.remove(RedisCommands.SUBSCRIBE.getName());
        cmds.remove(RedisCommands.UNSUBSCRIBE.getName());
        String cmd = null;
        final String e = error.toLowerCase(Locale.ENGLISH);
        for (final String value : cmds) {
            if (e.contains(value.toLowerCase(Locale.ENGLISH))) {
                cmd = value;
                break;
            }
        }
        if (cmd == null) {
            if (e.contains(RedisCommands.UNSUBSCRIBE.getName().toLowerCase(Locale.ENGLISH))) {
                cmd = RedisCommands.UNSUBSCRIBE.getName();
            }
            else if (e.contains(RedisCommands.SUBSCRIBE.getName().toLowerCase(Locale.ENGLISH))) {
                cmd = RedisCommands.SUBSCRIBE.getName();
            }
        }
        if (cmd != null) {
            final String c = cmd;
            this.commands.keySet().stream().filter(v -> v.getOperation().equalsIgnoreCase(c)).forEach(v -> {
                final CommandData<Object, Object> dd = this.commands.get(v);
                dd.getPromise().completeExceptionally(new RedisException(error));
            });
        }
        else {
            super.onError(channel, error);
        }
    }
    
    @Override
    protected void decodeResult(final CommandData<Object, Object> data, final List<Object> parts, final Channel channel, final Object result) throws IOException {
        try {
            if (this.config.getExecutor().isShutdown()) {
                return;
            }
        }
        catch (final IllegalStateException ex) {}
        if (result instanceof Message) {
            this.checkpoint();
            final RedisPubSubConnection pubSubConnection = RedisConnection.getFrom(channel);
            ChannelName channelName = ((Message)result).getChannel();
            if (result instanceof PubSubStatusMessage) {
                final String operation = ((PubSubStatusMessage)result).getType().name().toLowerCase(Locale.ENGLISH);
                final PubSubKey key = new PubSubKey(channelName, operation);
                final CommandData<Object, Object> d = this.commands.get(key);
                if (CommandPubSubDecoder.SUBSCRIBE_COMMANDS.contains(d.getCommand().getName())) {
                    this.commands.remove(key);
                    this.entries.put(channelName, new PubSubEntry(d.getMessageDecoder()));
                }
                if (CommandPubSubDecoder.UNSUBSCRIBE_COMMANDS.contains(d.getCommand().getName())) {
                    this.commands.remove(key);
                    if (result instanceof PubSubPatternMessage) {
                        channelName = ((PubSubPatternMessage)result).getPattern();
                    }
                    final PubSubEntry entry = this.entries.remove(channelName);
                    if (this.config.isKeepPubSubOrder()) {
                        this.enqueueMessage(result, pubSubConnection, entry);
                    }
                }
            }
            if (this.config.isKeepPubSubOrder()) {
                if (result instanceof PubSubPatternMessage) {
                    channelName = ((PubSubPatternMessage)result).getPattern();
                }
                final PubSubEntry entry2 = this.entries.get(channelName);
                if (entry2 != null) {
                    this.enqueueMessage(result, pubSubConnection, entry2);
                }
            }
            else {
                this.config.getExecutor().execute(new Runnable() {
                    @Override
                    public void run() {
                        if (result instanceof PubSubStatusMessage) {
                            pubSubConnection.onMessage((PubSubStatusMessage)result);
                        }
                        else if (result instanceof PubSubMessage) {
                            pubSubConnection.onMessage((PubSubMessage)result);
                        }
                        else if (result instanceof PubSubPatternMessage) {
                            pubSubConnection.onMessage((PubSubPatternMessage)result);
                        }
                    }
                });
            }
        }
        else {
            super.decodeResult(data, parts, channel, result);
        }
    }
    
    private void enqueueMessage(final Object res, final RedisPubSubConnection pubSubConnection, final PubSubEntry entry) {
        if (res != null) {
            entry.getQueue().add((Message)res);
        }
        if (!entry.getSent().compareAndSet(false, true)) {
            return;
        }
        this.config.getExecutor().execute(() -> {
            try {
                while (true) {
                    final Message result = entry.getQueue().poll();
                    if (result != null) {
                        if (result instanceof PubSubStatusMessage) {
                            pubSubConnection.onMessage((PubSubStatusMessage)result);
                        }
                        else if (result instanceof PubSubMessage) {
                            pubSubConnection.onMessage((PubSubMessage)result);
                        }
                        else if (result instanceof PubSubPatternMessage) {
                            pubSubConnection.onMessage((PubSubPatternMessage)result);
                        }
                        else {
                            continue;
                        }
                    }
                    else {
                        break;
                    }
                }
            }
            finally {
                entry.getSent().set(false);
                if (!entry.getQueue().isEmpty()) {
                    this.enqueueMessage(null, pubSubConnection, entry);
                }
            }
        });
    }
    
    @Override
    protected MultiDecoder<Object> messageDecoder(final CommandData<Object, Object> data, final List<Object> parts) {
        if (parts.isEmpty() || parts.get(0) == null) {
            return null;
        }
        if ("invalidate".equals(parts.get(0))) {
            parts.set(0, "message");
            parts.add(1, ChannelName.TRACKING.getName());
        }
        final String command = parts.get(0).toString();
        if (CommandPubSubDecoder.MESSAGES.contains(command)) {
            final ChannelName channelName = new ChannelName(parts.get(1));
            final PubSubKey key = new PubSubKey(channelName, command);
            final CommandData<Object, Object> commandData = this.commands.get(key);
            if (commandData == null) {
                return null;
            }
            return commandData.getCommand().getReplayMultiDecoder();
        }
        else if (CommandPubSubDecoder.TYPE_MESSAGES.contains(command)) {
            final byte[] channelName2 = parts.get(1);
            final PubSubEntry entry = this.entries.get(new ChannelName(channelName2));
            if (entry == null) {
                return null;
            }
            return entry.getDecoder();
        }
        else {
            if ("pong".equals(command) || data == null) {
                return new ListObjectDecoder<Object>(0);
            }
            return data.getCommand().getReplayMultiDecoder();
        }
    }
    
    @Override
    protected Decoder<Object> selectDecoder(final CommandData<Object, Object> data, final List<Object> parts, final long size, final State state) {
        if (parts != null) {
            if (data != null && parts.size() == 1 && "pong".equals(parts.get(0))) {
                return data.getCodec().getValueDecoder();
            }
            if (parts.size() == 1) {
                return ByteArrayCodec.INSTANCE.getValueDecoder();
            }
            if (parts.size() == 2 && "pmessage".equals(parts.get(0))) {
                return ByteArrayCodec.INSTANCE.getValueDecoder();
            }
            if (parts.size() == 2 && CommandPubSubDecoder.TYPE_MESSAGES.contains(parts.get(0))) {
                final byte[] channelName = parts.get(1);
                return this.getDecoder(null, parts, channelName, size);
            }
            if (parts.size() == 3 && "pmessage".equals(parts.get(0))) {
                final byte[] patternName = parts.get(1);
                return this.getDecoder(null, parts, patternName, size);
            }
        }
        if (data != null && data.getCommand().getName().equals(RedisCommands.PING.getName())) {
            return StringCodec.INSTANCE.getValueDecoder();
        }
        return super.selectDecoder(data, parts, size, state);
    }
    
    private Decoder<Object> getDecoder(final Codec codec, final List<Object> parts, final byte[] name, final long size) {
        final PubSubEntry entry = this.entries.get(new ChannelName(name));
        if (entry != null) {
            return entry.getDecoder().getDecoder(codec, parts.size(), (State)this.state(), size);
        }
        return ByteArrayCodec.INSTANCE.getValueDecoder();
    }
    
    static {
        UNSUBSCRIBE_COMMANDS = new HashSet<String>(Arrays.asList(RedisCommands.PUNSUBSCRIBE.getName(), RedisCommands.UNSUBSCRIBE.getName(), RedisCommands.SUNSUBSCRIBE.getName()));
        SUBSCRIBE_COMMANDS = new HashSet<String>(Arrays.asList(RedisCommands.PSUBSCRIBE.getName(), RedisCommands.SUBSCRIBE.getName(), RedisCommands.SSUBSCRIBE.getName()));
        MESSAGES = new HashSet<String>(Arrays.asList("subscribe", "psubscribe", "punsubscribe", "unsubscribe", "ssubscribe", "sunsubscribe"));
        TYPE_MESSAGES = new HashSet<String>(Arrays.asList("message", "smessage", "pmessage"));
    }
}
