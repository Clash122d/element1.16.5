// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.handler;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.LongFunction;
import java.util.stream.LongStream;
import io.netty.buffer.ByteBufUtil;
import ru.elementcraft.commons.__libraries__.org.redisson.client.ChannelName;
import io.netty.buffer.Unpooled;
import io.netty.buffer.EmptyByteBuf;
import io.netty.buffer.ByteBufAllocator;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelPromise;
import io.netty.channel.ChannelHandlerContext;
import org.slf4j.LoggerFactory;
import io.netty.util.CharsetUtil;
import ru.elementcraft.commons.__libraries__.org.redisson.config.CommandMapper;
import java.util.List;
import org.slf4j.Logger;
import io.netty.channel.ChannelHandler;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.CommandData;
import io.netty.handler.codec.MessageToByteEncoder;

@ChannelHandler.Sharable
public class CommandEncoder extends MessageToByteEncoder<CommandData<?, ?>>
{
    private final Logger log;
    private static final char ARGS_PREFIX = '*';
    private static final char BYTES_PREFIX = '$';
    private static final byte[] CRLF;
    private static final Integer LONG_TO_STRING_CACHE_SIZE;
    private static final List<byte[]> LONG_TO_STRING_CACHE;
    private CommandMapper commandMapper;
    
    public static byte[] longToString(final long number) {
        if (number < CommandEncoder.LONG_TO_STRING_CACHE.size()) {
            return CommandEncoder.LONG_TO_STRING_CACHE.get((int)number);
        }
        return Long.toString(number).getBytes(CharsetUtil.US_ASCII);
    }
    
    public CommandEncoder(final CommandMapper commandMapper) {
        this.log = LoggerFactory.getLogger((Class)this.getClass());
        this.commandMapper = commandMapper;
    }
    
    public void write(final ChannelHandlerContext ctx, final Object msg, final ChannelPromise promise) throws Exception {
        if (this.acceptOutboundMessage(msg) && !promise.setUncancellable()) {
            return;
        }
        try {
            super.write(ctx, msg, promise);
        }
        catch (final Exception e) {
            promise.tryFailure((Throwable)e);
            throw e;
        }
    }
    
    protected void encode(final ChannelHandlerContext ctx, final CommandData<?, ?> msg, final ByteBuf out) throws Exception {
        try {
            out.writeByte(42);
            int len = 1 + msg.getParams().length;
            if (msg.getCommand().getSubName() != null) {
                ++len;
            }
            out.writeBytes(longToString(len));
            out.writeBytes(CommandEncoder.CRLF);
            final String name = this.commandMapper.map(msg.getCommand().getName());
            this.writeArgument(out, name.getBytes(CharsetUtil.UTF_8));
            if (msg.getCommand().getSubName() != null) {
                this.writeArgument(out, msg.getCommand().getSubName().getBytes(CharsetUtil.UTF_8));
            }
            for (final Object param : msg.getParams()) {
                final ByteBuf buf = this.encode(param);
                this.writeArgument(out, buf);
                if (!(param instanceof ByteBuf)) {
                    buf.release();
                }
            }
            if (this.log.isTraceEnabled()) {
                String info = out.toString(CharsetUtil.UTF_8);
                if (RedisCommands.AUTH.equals(msg.getCommand())) {
                    info = info.substring(0, info.indexOf(RedisCommands.AUTH.getName()) + RedisCommands.AUTH.getName().length()) + "(password masked)";
                }
                this.log.trace("channel: {} message: {}", (Object)ctx.channel(), (Object)info);
            }
        }
        catch (final Exception e) {
            msg.tryFailure(e);
            throw e;
        }
    }
    
    private ByteBuf encode(final Object in) {
        if (in == null) {
            return (ByteBuf)new EmptyByteBuf(ByteBufAllocator.DEFAULT);
        }
        if (in instanceof byte[]) {
            return Unpooled.wrappedBuffer((byte[])in);
        }
        if (in instanceof ByteBuf) {
            return (ByteBuf)in;
        }
        if (in instanceof ChannelName) {
            return Unpooled.wrappedBuffer(((ChannelName)in).getName());
        }
        final String payload = in.toString();
        final ByteBuf buf = ByteBufAllocator.DEFAULT.buffer(ByteBufUtil.utf8MaxBytes((CharSequence)payload));
        ByteBufUtil.writeUtf8(buf, (CharSequence)payload);
        return buf;
    }
    
    private void writeArgument(final ByteBuf out, final byte[] arg) {
        out.writeByte(36);
        out.writeBytes(longToString(arg.length));
        out.writeBytes(CommandEncoder.CRLF);
        out.writeBytes(arg);
        out.writeBytes(CommandEncoder.CRLF);
    }
    
    private void writeArgument(final ByteBuf out, final ByteBuf arg) {
        out.writeByte(36);
        out.writeBytes(longToString(arg.readableBytes()));
        out.writeBytes(CommandEncoder.CRLF);
        out.writeBytes(arg, arg.readerIndex(), arg.readableBytes());
        out.writeBytes(CommandEncoder.CRLF);
    }
    
    static {
        CRLF = "\r\n".getBytes();
        LONG_TO_STRING_CACHE_SIZE = 1000;
        LONG_TO_STRING_CACHE = LongStream.range(0L, CommandEncoder.LONG_TO_STRING_CACHE_SIZE).mapToObj((LongFunction<?>)Long::toString).map(s -> s.getBytes(CharsetUtil.US_ASCII)).collect((Collector<? super Object, ?, List<byte[]>>)Collectors.toList());
    }
}
