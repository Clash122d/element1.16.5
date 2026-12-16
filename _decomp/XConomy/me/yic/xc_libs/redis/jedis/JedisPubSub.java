// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis;

import java.util.List;
import me.yic.xc_libs.redis.jedis.util.SafeEncoder;
import java.util.Arrays;
import me.yic.xc_libs.redis.jedis.exceptions.JedisException;
import me.yic.xc_libs.redis.jedis.commands.ProtocolCommand;
import me.yic.xc_libs.redis.jedis.exceptions.JedisConnectionException;

public abstract class JedisPubSub
{
    private static final String JEDIS_SUBSCRIPTION_MESSAGE = "JedisPubSub is not subscribed to a Jedis instance.";
    private int subscribedChannels;
    private volatile Connection client;
    
    public JedisPubSub() {
        this.subscribedChannels = 0;
    }
    
    public void onMessage(final String channel, final String message) {
    }
    
    public void onPMessage(final String pattern, final String channel, final String message) {
    }
    
    public void onSubscribe(final String channel, final int subscribedChannels) {
    }
    
    public void onUnsubscribe(final String channel, final int subscribedChannels) {
    }
    
    public void onPUnsubscribe(final String pattern, final int subscribedChannels) {
    }
    
    public void onPSubscribe(final String pattern, final int subscribedChannels) {
    }
    
    public void onPong(final String pattern) {
    }
    
    public void unsubscribe() {
        if (this.client == null) {
            throw new JedisConnectionException("JedisPubSub is not subscribed to a Jedis instance.");
        }
        this.client.sendCommand(Protocol.Command.UNSUBSCRIBE);
        this.client.flush();
    }
    
    public void unsubscribe(final String... channels) {
        if (this.client == null) {
            throw new JedisConnectionException("JedisPubSub is not subscribed to a Jedis instance.");
        }
        this.client.sendCommand(Protocol.Command.UNSUBSCRIBE, channels);
        this.client.flush();
    }
    
    public void subscribe(final String... channels) {
        if (this.client == null) {
            throw new JedisConnectionException("JedisPubSub is not subscribed to a Jedis instance.");
        }
        this.client.sendCommand(Protocol.Command.SUBSCRIBE, channels);
        this.client.flush();
    }
    
    public void psubscribe(final String... patterns) {
        if (this.client == null) {
            throw new JedisConnectionException("JedisPubSub is not subscribed to a Jedis instance.");
        }
        this.client.sendCommand(Protocol.Command.PSUBSCRIBE, patterns);
        this.client.flush();
    }
    
    public void punsubscribe() {
        if (this.client == null) {
            throw new JedisConnectionException("JedisPubSub is not subscribed to a Jedis instance.");
        }
        this.client.sendCommand(Protocol.Command.PUNSUBSCRIBE);
        this.client.flush();
    }
    
    public void punsubscribe(final String... patterns) {
        if (this.client == null) {
            throw new JedisConnectionException("JedisPubSub is not subscribed to a Jedis instance.");
        }
        this.client.sendCommand(Protocol.Command.PUNSUBSCRIBE, patterns);
        this.client.flush();
    }
    
    public void ping() {
        if (this.client == null) {
            throw new JedisConnectionException("JedisPubSub is not subscribed to a Jedis instance.");
        }
        this.client.sendCommand(Protocol.Command.PING);
        this.client.flush();
    }
    
    public void ping(final String argument) {
        if (this.client == null) {
            throw new JedisConnectionException("JedisPubSub is not subscribed to a Jedis instance.");
        }
        this.client.sendCommand(Protocol.Command.PING, argument);
        this.client.flush();
    }
    
    public boolean isSubscribed() {
        return this.subscribedChannels > 0;
    }
    
    public void proceedWithPatterns(final Connection client, final String... patterns) {
        (this.client = client).setTimeoutInfinite();
        try {
            this.psubscribe(patterns);
            this.process();
        }
        finally {
            this.client.rollbackTimeout();
        }
    }
    
    public void proceed(final Connection client, final String... channels) {
        (this.client = client).setTimeoutInfinite();
        try {
            this.subscribe(channels);
            this.process();
        }
        finally {
            this.client.rollbackTimeout();
        }
    }
    
    private void process() {
        do {
            final List<Object> reply = this.client.getUnflushedObjectMultiBulkReply();
            final Object firstObj = reply.get(0);
            if (!(firstObj instanceof byte[])) {
                throw new JedisException("Unknown message type: " + firstObj);
            }
            final byte[] resp = (byte[])firstObj;
            if (Arrays.equals(Protocol.ResponseKeyword.SUBSCRIBE.getRaw(), resp)) {
                this.subscribedChannels = reply.get(2).intValue();
                final byte[] bchannel = reply.get(1);
                final String strchannel = (bchannel == null) ? null : SafeEncoder.encode(bchannel);
                this.onSubscribe(strchannel, this.subscribedChannels);
            }
            else if (Arrays.equals(Protocol.ResponseKeyword.UNSUBSCRIBE.getRaw(), resp)) {
                this.subscribedChannels = reply.get(2).intValue();
                final byte[] bchannel = reply.get(1);
                final String strchannel = (bchannel == null) ? null : SafeEncoder.encode(bchannel);
                this.onUnsubscribe(strchannel, this.subscribedChannels);
            }
            else if (Arrays.equals(Protocol.ResponseKeyword.MESSAGE.getRaw(), resp)) {
                final byte[] bchannel = reply.get(1);
                final byte[] bmesg = reply.get(2);
                final String strchannel2 = (bchannel == null) ? null : SafeEncoder.encode(bchannel);
                final String strmesg = (bmesg == null) ? null : SafeEncoder.encode(bmesg);
                this.onMessage(strchannel2, strmesg);
            }
            else if (Arrays.equals(Protocol.ResponseKeyword.PMESSAGE.getRaw(), resp)) {
                final byte[] bpattern = reply.get(1);
                final byte[] bchannel2 = reply.get(2);
                final byte[] bmesg2 = reply.get(3);
                final String strpattern = (bpattern == null) ? null : SafeEncoder.encode(bpattern);
                final String strchannel3 = (bchannel2 == null) ? null : SafeEncoder.encode(bchannel2);
                final String strmesg2 = (bmesg2 == null) ? null : SafeEncoder.encode(bmesg2);
                this.onPMessage(strpattern, strchannel3, strmesg2);
            }
            else if (Arrays.equals(Protocol.ResponseKeyword.PSUBSCRIBE.getRaw(), resp)) {
                this.subscribedChannels = reply.get(2).intValue();
                final byte[] bpattern = reply.get(1);
                final String strpattern2 = (bpattern == null) ? null : SafeEncoder.encode(bpattern);
                this.onPSubscribe(strpattern2, this.subscribedChannels);
            }
            else if (Arrays.equals(Protocol.ResponseKeyword.PUNSUBSCRIBE.getRaw(), resp)) {
                this.subscribedChannels = reply.get(2).intValue();
                final byte[] bpattern = reply.get(1);
                final String strpattern2 = (bpattern == null) ? null : SafeEncoder.encode(bpattern);
                this.onPUnsubscribe(strpattern2, this.subscribedChannels);
            }
            else {
                if (!Arrays.equals(Protocol.ResponseKeyword.PONG.getRaw(), resp)) {
                    throw new JedisException("Unknown message type: " + firstObj);
                }
                final byte[] bpattern = reply.get(1);
                final String strpattern2 = (bpattern == null) ? null : SafeEncoder.encode(bpattern);
                this.onPong(strpattern2);
            }
        } while (this.isSubscribed());
    }
    
    public int getSubscribedChannels() {
        return this.subscribedChannels;
    }
}
