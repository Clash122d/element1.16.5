// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.channel;

import org.slf4j.LoggerFactory;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.DiscardEvent;
import io.netty.util.Attribute;
import io.netty.channel.Channel;
import io.netty.util.AttributeKey;
import org.slf4j.Logger;

public class Channels
{
    private static final Logger LOGGER;
    private static final AttributeKey<Object> DEFAULT_ATTRIBUTE;
    private static final AttributeKey<Active> ACTIVE_TOKEN_ATTRIBUTE;
    
    public static Object getAttribute(final Channel channel) {
        final Attribute<Object> attr = (Attribute<Object>)channel.attr((AttributeKey)Channels.DEFAULT_ATTRIBUTE);
        return (attr != null) ? attr.get() : null;
    }
    
    public static void setAttribute(final Channel channel, final Object o) {
        channel.attr((AttributeKey)Channels.DEFAULT_ATTRIBUTE).set(o);
    }
    
    public static void setDiscard(final Channel channel) {
        setAttribute(channel, DiscardEvent.DISCARD);
    }
    
    public static boolean isChannelActive(final Channel channel) {
        return channel != null && channel.isActive();
    }
    
    public static void setActiveToken(final Channel channel) {
        channel.attr((AttributeKey)Channels.ACTIVE_TOKEN_ATTRIBUTE).set((Object)Active.INSTANCE);
    }
    
    public static boolean isActiveTokenSet(final Channel channel) {
        return channel != null && channel.attr((AttributeKey)Channels.ACTIVE_TOKEN_ATTRIBUTE).getAndSet((Object)null) != null;
    }
    
    public static void silentlyCloseChannel(final Channel channel) {
        try {
            if (channel != null && channel.isActive()) {
                channel.close();
            }
        }
        catch (final Throwable t) {
            Channels.LOGGER.debug("Failed to close channel", t);
        }
    }
    
    static {
        LOGGER = LoggerFactory.getLogger((Class)Channels.class);
        DEFAULT_ATTRIBUTE = AttributeKey.valueOf("default");
        ACTIVE_TOKEN_ATTRIBUTE = AttributeKey.valueOf("activeToken");
    }
    
    private enum Active
    {
        INSTANCE;
    }
}
