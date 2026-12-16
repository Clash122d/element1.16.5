// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.handler;

import java.util.function.Function;
import java.util.Optional;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.StringCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.MultiDecoder;
import java.nio.charset.Charset;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Decoder;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisException;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisNoReplicasException;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisReadonlyException;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisWaitException;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisBusyException;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisMasterDownException;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisClusterDownException;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisWrongPasswordException;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisAuthRequiredException;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisOutOfMemoryException;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisLoadingException;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisTryAgainException;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisAskException;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisMovedException;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.RedisURI;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.CompletableFuture;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.LogHelper;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.CommandData;
import io.netty.channel.Channel;
import io.netty.util.CharsetUtil;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.CommandsData;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.QueueCommand;
import java.util.List;
import io.netty.buffer.ByteBuf;
import io.netty.util.AttributeKey;
import java.util.Queue;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.QueueCommandHolder;
import io.netty.channel.ChannelHandlerContext;
import org.slf4j.LoggerFactory;
import org.slf4j.Logger;
import io.netty.handler.codec.ReplayingDecoder;

public class CommandDecoder extends ReplayingDecoder<State>
{
    final Logger log;
    private static final char CR = '\r';
    private static final char LF = '\n';
    private static final char ZERO = '0';
    final String scheme;
    
    public CommandDecoder(final String scheme) {
        this.log = LoggerFactory.getLogger((Class)this.getClass());
        this.scheme = scheme;
    }
    
    protected QueueCommandHolder getCommand(final ChannelHandlerContext ctx) {
        final Queue<QueueCommandHolder> queue = (Queue<QueueCommandHolder>)ctx.channel().attr((AttributeKey)CommandsQueue.COMMANDS_QUEUE).get();
        return queue.peek();
    }
    
    protected final void decode(final ChannelHandlerContext ctx, final ByteBuf in, final List<Object> out) throws Exception {
        final QueueCommandHolder holder = this.getCommand(ctx);
        QueueCommand data;
        if (holder != null) {
            data = holder.getCommand();
        }
        else {
            data = null;
        }
        if (this.state() == null) {
            this.state((Object)new State());
        }
        if (data == null) {
            while (in.writerIndex() > in.readerIndex()) {
                final int endIndex = this.skipCommand(in);
                try {
                    this.decode(ctx, in, null, 0, (State)this.state());
                }
                catch (final Exception e) {
                    in.readerIndex(endIndex);
                    throw e;
                }
            }
        }
        else {
            if (holder.getChannelPromise().isDone() && !holder.getChannelPromise().isSuccess()) {
                this.sendNext(ctx.channel());
                in.indexOf(1073741823, Integer.MAX_VALUE, (byte)0);
                return;
            }
            int endIndex;
            if (!(data instanceof CommandsData)) {
                endIndex = this.skipCommand(in);
            }
            else {
                endIndex = this.skipBatchCommand(in, (CommandsData)data);
            }
            if (data.isExecuted()) {
                in.readerIndex(endIndex);
                this.sendNext(ctx.channel());
                return;
            }
            this.decode(ctx, in, data, endIndex, (State)this.state());
        }
    }
    
    private int skipBatchCommand(final ByteBuf in, final CommandsData data) throws IOException {
        int commandsAmount = 1;
        if (!data.isSkipResult()) {
            commandsAmount = data.getCommands().size();
        }
        in.markReaderIndex();
        for (int i = 0; i < commandsAmount; ++i) {
            this.skipDecode(in);
        }
        final int endIndex = in.readerIndex();
        in.resetReaderIndex();
        return endIndex;
    }
    
    private void decode(final ChannelHandlerContext ctx, final ByteBuf in, final QueueCommand data, final int endIndex, final State state) throws Exception {
        if (this.log.isTraceEnabled()) {
            this.log.trace("reply: {}, channel: {}, command: {}", new Object[] { in.toString(0, in.writerIndex(), CharsetUtil.UTF_8), ctx.channel(), data });
        }
        this.decodeCommand(ctx.channel(), in, data, endIndex, state);
    }
    
    protected void sendNext(final Channel channel, final QueueCommand data) {
        if (data != null) {
            if (data.isExecuted()) {
                this.sendNext(channel);
            }
        }
        else {
            this.sendNext(channel);
        }
    }
    
    protected int skipCommand(final ByteBuf in) throws Exception {
        in.markReaderIndex();
        this.skipDecode(in);
        final int res = in.readerIndex();
        in.resetReaderIndex();
        return res;
    }
    
    protected void skipDecode(final ByteBuf in) throws IOException {
        final int code = in.readByte();
        if (code == 95) {
            in.skipBytes(2);
        }
        else if (code == 44) {
            this.skipString(in);
        }
        else if (code == 43) {
            this.skipString(in);
        }
        else if (code == 45) {
            this.skipString(in);
        }
        else if (code == 58) {
            this.skipString(in);
        }
        else if (code == 36) {
            this.skipBytes(in);
        }
        else if (code == 61) {
            this.skipBytes(in);
        }
        else if (code == 37) {
            final long size = this.readLong(in);
            for (int i = 0; i < size * 2L; ++i) {
                this.skipDecode(in);
            }
        }
        else if (code == 42 || code == 62 || code == 126) {
            final long size = this.readLong(in);
            for (int i = 0; i < size; ++i) {
                this.skipDecode(in);
            }
        }
    }
    
    private void skipBytes(final ByteBuf is) throws IOException {
        final long l = this.readLong(is);
        if (l > 2147483647L) {
            throw new IllegalArgumentException("Java only supports arrays up to 2147483647 in size");
        }
        final int size = (int)l;
        if (size == -1) {
            return;
        }
        is.skipBytes(size + 2);
    }
    
    private void skipString(final ByteBuf in) {
        final int len = in.bytesBefore((byte)13);
        in.skipBytes(len + 2);
    }
    
    protected void decodeCommand(final Channel channel, final ByteBuf in, final QueueCommand data, final int endIndex, final State state) throws Exception {
        if (data instanceof CommandData) {
            final CommandData<Object, Object> cmd = (CommandData<Object, Object>)data;
            try {
                this.decode(in, cmd, null, channel, false, null, 0L, state);
                this.sendNext(channel, data);
            }
            catch (final Exception e) {
                this.log.error("Unable to decode data. channel: {}, reply: {}, command: {}", new Object[] { channel, LogHelper.toString(in), LogHelper.toString(data), e });
                in.readerIndex(endIndex);
                this.sendNext(channel);
                cmd.tryFailure(e);
                throw e;
            }
        }
        else if (data instanceof CommandsData) {
            final CommandsData commands = (CommandsData)data;
            try {
                this.decodeCommandBatch(channel, in, commands, state);
            }
            catch (final Exception e) {
                in.readerIndex(endIndex);
                this.sendNext(channel);
                commands.getPromise().completeExceptionally(e);
                throw e;
            }
        }
        else {
            try {
                while (in.writerIndex() > in.readerIndex()) {
                    this.decode(in, null, null, channel, false, null, 0L, state);
                }
                this.sendNext(channel);
            }
            catch (final Exception e2) {
                this.log.error("Unable to decode data. channel: {}, reply: {}", new Object[] { channel, LogHelper.toString(in), e2 });
                this.sendNext(channel);
                throw e2;
            }
        }
    }
    
    protected void sendNext(final Channel channel) {
        final Queue<QueueCommandHolder> queue = (Queue<QueueCommandHolder>)channel.attr((AttributeKey)CommandsQueue.COMMANDS_QUEUE).get();
        queue.poll();
        this.state((Object)null);
    }
    
    private void decodeCommandBatch(final Channel channel, final ByteBuf in, final CommandsData commandBatch, final State state) throws Exception {
        int i = state.getBatchIndex();
        Throwable error = null;
        while (in.writerIndex() > in.readerIndex()) {
            CommandData<Object, Object> commandData = null;
            if (commandBatch.getCommands().size() == i) {
                break;
            }
            this.checkpoint();
            state.setBatchIndex(i);
            final int endIndex = this.skipCommand(in);
            try {
                final RedisCommand<?> cmd = commandBatch.getCommands().get(i).getCommand();
                boolean skipConvertor = commandBatch.isQueued();
                List<CommandData<?, ?>> commandsData = null;
                if (!commandBatch.isAtomic() || RedisCommands.EXEC.getName().equals(cmd.getName()) || RedisCommands.WAIT.getName().equals(cmd.getName()) || RedisCommands.WAITAOF.getName().equals(cmd.getName())) {
                    commandData = commandBatch.getCommands().get(i);
                    if (RedisCommands.EXEC.getName().equals(cmd.getName())) {
                        skipConvertor = false;
                        if (commandBatch.getAttachedCommands() != null) {
                            commandsData = commandBatch.getAttachedCommands();
                        }
                        else {
                            commandsData = commandBatch.getCommands();
                        }
                    }
                }
                this.decode(in, commandData, null, channel, skipConvertor, commandsData, 0L, state);
                if (commandData != null && RedisCommands.EXEC.getName().equals(commandData.getCommand().getName()) && commandData.getPromise().isDone() && !commandData.getPromise().isCompletedExceptionally()) {
                    final List<Object> objects = commandData.getPromise().getNow(null);
                    final Iterator<Object> iter = objects.iterator();
                    boolean multiFound = false;
                    for (final CommandData<?, ?> command : commandBatch.getCommands()) {
                        if (multiFound) {
                            if (!iter.hasNext()) {
                                break;
                            }
                            final Object res = iter.next();
                            this.completeResponse((CommandData<Object, Object>)command, res);
                        }
                        if (RedisCommands.MULTI.getName().equals(command.getCommand().getName())) {
                            multiFound = true;
                        }
                    }
                }
            }
            catch (final Exception e) {
                in.readerIndex(endIndex);
                if (commandData != null) {
                    commandData.tryFailure(e);
                }
            }
            if (i == 0 && commandBatch.isSkipResult() && commandBatch.isSyncSlaves()) {
                this.checkpoint();
                state.setBatchIndex(commandBatch.getCommands().size() - 1);
                return;
            }
            ++i;
            if (commandData == null || commandData.isSuccess()) {
                continue;
            }
            error = commandData.cause();
        }
        if (commandBatch.isSkipResult() || i == commandBatch.getCommands().size()) {
            final CompletableFuture<Void> promise = commandBatch.getPromise();
            if (error != null) {
                promise.completeExceptionally(error);
            }
            else {
                promise.complete(null);
            }
            this.sendNext(channel);
        }
        else {
            this.checkpoint();
            state.setBatchIndex(i);
        }
    }
    
    protected void decode(final ByteBuf in, final CommandData<Object, Object> data, final List<Object> parts, final Channel channel, final boolean skipConvertor, final List<CommandData<?, ?>> commandsData, final long partsSize, final State state) throws IOException {
        final int code = in.readByte();
        if (code == 95) {
            this.readCRLF(in);
            final Object result = null;
            this.handleResult(data, parts, result, false);
        }
        else if (code == 43) {
            final String result2 = this.readString(in, StandardCharsets.UTF_8);
            this.handleResult(data, parts, result2, skipConvertor);
        }
        else if (code == 44) {
            final String str = this.readString(in, StandardCharsets.US_ASCII);
            Double result3 = Double.NaN;
            if (!"nan".equals(str)) {
                result3 = Double.valueOf(str);
            }
            this.handleResult(data, parts, result3, skipConvertor);
        }
        else if (code == 45) {
            final String error = this.readString(in, StandardCharsets.US_ASCII);
            if (error.startsWith("MOVED")) {
                final String[] errorParts = error.split(" ");
                final int slot = Integer.valueOf(errorParts[1]);
                final String addr = errorParts[2];
                if (data != null) {
                    data.tryFailure(new RedisMovedException(slot, new RedisURI(this.scheme + "://" + addr)));
                }
            }
            else if (error.startsWith("ASK")) {
                final String[] errorParts = error.split(" ");
                final int slot = Integer.valueOf(errorParts[1]);
                final String addr = errorParts[2];
                if (data != null) {
                    data.tryFailure(new RedisAskException(slot, new RedisURI(this.scheme + "://" + addr)));
                }
            }
            else if (error.startsWith("TRYAGAIN")) {
                data.tryFailure(new RedisTryAgainException(error + ". channel: " + channel + " data: " + data));
            }
            else if (error.startsWith("LOADING")) {
                data.tryFailure(new RedisLoadingException(error + ". channel: " + channel + " data: " + data));
            }
            else if (error.startsWith("OOM")) {
                data.tryFailure(new RedisOutOfMemoryException(error.split("OOM ")[1] + ". channel: " + channel + " data: " + data));
            }
            else if (error.contains("-OOM ")) {
                data.tryFailure(new RedisOutOfMemoryException(error.split("-OOM ")[1] + ". channel: " + channel + " data: " + data));
            }
            else if (error.startsWith("NOAUTH")) {
                data.tryFailure(new RedisAuthRequiredException(error + ". channel: " + channel + " data: " + data));
            }
            else if (error.startsWith("WRONGPASS")) {
                data.tryFailure(new RedisWrongPasswordException(error + ". channel: " + channel + " data: " + data));
            }
            else if (error.startsWith("CLUSTERDOWN")) {
                data.tryFailure(new RedisClusterDownException(error + ". channel: " + channel + " data: " + data));
            }
            else if (error.startsWith("MASTERDOWN")) {
                data.tryFailure(new RedisMasterDownException(error + ". channel: " + channel + " data: " + data));
            }
            else if (error.startsWith("BUSY")) {
                data.tryFailure(new RedisBusyException(error + ". channel: " + channel + " data: " + data));
            }
            else if (error.startsWith("WAIT") || error.startsWith("ERR WAIT")) {
                data.tryFailure(new RedisWaitException(error + ". channel: " + channel + " data: " + data));
            }
            else if (error.startsWith("READONLY")) {
                data.tryFailure(new RedisReadonlyException(error + ". channel: " + channel + " data: " + data));
            }
            else if (error.startsWith("NOREPLICAS")) {
                data.tryFailure(new RedisNoReplicasException(error + ". channel: " + channel + " data: " + data));
            }
            else if (data != null) {
                data.tryFailure(new RedisException(error + ". channel: " + channel + " command: " + LogHelper.toString(data)));
            }
            else {
                this.onError(channel, error);
            }
        }
        else if (code == 58) {
            final Long result4 = this.readLong(in);
            this.handleResult(data, parts, result4, false);
        }
        else if (code == 61) {
            final ByteBuf buf = this.readBytes(in);
            Object result5 = null;
            if (buf != null) {
                buf.skipBytes(4);
                final Decoder<Object> decoder = this.selectDecoder(data, parts, partsSize, state);
                result5 = decoder.decode(buf, state);
            }
            this.handleResult(data, parts, result5, false);
        }
        else if (code == 36) {
            final ByteBuf buf = this.readBytes(in);
            Object result5 = null;
            if (buf != null) {
                final Decoder<Object> decoder = this.selectDecoder(data, parts, partsSize, state);
                result5 = decoder.decode(buf, state);
            }
            this.handleResult(data, parts, result5, false);
        }
        else if (code == 42 || code == 62 || code == 126) {
            final Long size = this.readLong(in);
            final List<Object> respParts = new ArrayList<Object>(Math.max(size.intValue(), 0));
            state.incLevel();
            this.decodeList(in, data, parts, channel, size, respParts, skipConvertor, commandsData, state);
            state.decLevel();
        }
        else {
            if (code != 37) {
                final String dataStr = in.toString(0, in.writerIndex(), CharsetUtil.UTF_8);
                throw new IllegalStateException("Can't decode replay: " + dataStr);
            }
            final long size2 = this.readLong(in) * 2L;
            final List<Object> respParts2 = new ArrayList<Object>(Math.max((int)size2, 0));
            state.incLevel();
            this.decodeList(in, data, parts, channel, size2, respParts2, skipConvertor, commandsData, state);
            state.decLevel();
        }
    }
    
    protected void onError(final Channel channel, final String error) {
        this.log.error("Error message from Redis: {} channel: {}", (Object)error, (Object)channel);
    }
    
    private String readString(final ByteBuf in, final Charset charset) {
        final int len = in.bytesBefore((byte)13);
        final String result = in.toString(in.readerIndex(), len, charset);
        in.skipBytes(len + 2);
        return result;
    }
    
    private void decodeList(final ByteBuf in, final CommandData<Object, Object> data, final List<Object> parts, final Channel channel, final long size, final List<Object> respParts, final boolean skipConvertor, final List<CommandData<?, ?>> commandsData, final State state) throws IOException {
        if (parts == null && commandsData != null) {
            for (int i = respParts.size(); i < size; ++i) {
                int suffix = 0;
                if (RedisCommands.MULTI.getName().equals(commandsData.get(0).getCommand().getName())) {
                    suffix = 1;
                }
                final CommandData<Object, Object> commandData = commandsData.get(i + suffix);
                this.decode(in, commandData, respParts, channel, skipConvertor, commandsData, size, state);
                if (commandData.getPromise().isDone() && commandData.getPromise().isCompletedExceptionally()) {
                    data.tryFailure(commandData.cause());
                }
            }
        }
        else {
            for (int i = respParts.size(); i < size; ++i) {
                this.decode(in, data, respParts, channel, skipConvertor, null, size, state);
            }
        }
        final MultiDecoder<Object> decoder = this.messageDecoder(data, respParts);
        if (decoder == null) {
            return;
        }
        final Object result = decoder.decode(respParts, state);
        this.decodeResult(data, parts, channel, result);
    }
    
    protected void decodeResult(final CommandData<Object, Object> data, final List<Object> parts, final Channel channel, final Object result) throws IOException {
        this.handleResult(data, parts, result, true);
    }
    
    private void handleResult(final CommandData<Object, Object> data, final List<Object> parts, Object result, final boolean skipConvertor) {
        if (data != null && !skipConvertor) {
            result = data.getCommand().getConvertor().convert(result);
        }
        if (parts != null) {
            parts.add(result);
        }
        else {
            this.completeResponse(data, result);
        }
    }
    
    protected void completeResponse(final CommandData<Object, Object> data, final Object result) {
        if (data != null) {
            data.getPromise().complete(result);
        }
    }
    
    protected MultiDecoder<Object> messageDecoder(final CommandData<Object, Object> data, final List<Object> parts) {
        if (data == null) {
            if (!parts.isEmpty()) {
                this.log.error("No decoder found for decoding: {}", (Object)parts);
            }
            return null;
        }
        return data.getCommand().getReplayMultiDecoder();
    }
    
    protected Decoder<Object> selectDecoder(final CommandData<Object, Object> data, final List<Object> parts, final long size, final State state) {
        if (data == null) {
            return StringCodec.INSTANCE.getValueDecoder();
        }
        final MultiDecoder<Object> multiDecoder = data.getCommand().getReplayMultiDecoder();
        final Integer paramIndex = Optional.ofNullable(parts).map((Function<? super List<Object>, ? extends Integer>)List::size).orElse(0);
        return multiDecoder.getDecoder(data.getCodec(), paramIndex, state, size);
    }
    
    private ByteBuf readBytes(final ByteBuf is) throws IOException {
        final long l = this.readLong(is);
        if (l > 2147483647L) {
            throw new IllegalArgumentException("Java only supports arrays up to 2147483647 in size");
        }
        final int size = (int)l;
        if (size == -1) {
            return null;
        }
        final ByteBuf buffer = is.readSlice(size);
        final int cr = is.readByte();
        final int lf = is.readByte();
        if (cr != 13 || lf != 10) {
            throw new IOException("Improper line ending: " + cr + ", " + lf);
        }
        return buffer;
    }
    
    private void readCRLF(final ByteBuf is) {
        is.skipBytes(2);
    }
    
    private Long readLong(final ByteBuf is) {
        final String value = this.readString(is, StandardCharsets.US_ASCII);
        return Long.parseLong(value);
    }
}
