// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis;

import java.util.List;
import java.util.Arrays;
import me.yic.xc_libs.redis.jedis.exceptions.JedisException;
import me.yic.xc_libs.redis.jedis.commands.ProtocolCommand;

public abstract class BinaryJedisPubSub
{
    private int subscribedChannels;
    private Connection client;
    
    public BinaryJedisPubSub() {
        this.subscribedChannels = 0;
    }
    
    public void onMessage(final byte[] channel, final byte[] message) {
    }
    
    public void onPMessage(final byte[] pattern, final byte[] channel, final byte[] message) {
    }
    
    public void onSubscribe(final byte[] channel, final int subscribedChannels) {
    }
    
    public void onUnsubscribe(final byte[] channel, final int subscribedChannels) {
    }
    
    public void onPUnsubscribe(final byte[] pattern, final int subscribedChannels) {
    }
    
    public void onPSubscribe(final byte[] pattern, final int subscribedChannels) {
    }
    
    public void onPong(final byte[] pattern) {
    }
    
    public void unsubscribe() {
        this.client.sendCommand(Protocol.Command.UNSUBSCRIBE);
        this.client.flush();
    }
    
    public void unsubscribe(final byte[]... channels) {
        this.client.sendCommand(Protocol.Command.UNSUBSCRIBE, channels);
        this.client.flush();
    }
    
    public void subscribe(final byte[]... channels) {
        this.client.sendCommand(Protocol.Command.SUBSCRIBE, channels);
        this.client.flush();
    }
    
    public void psubscribe(final byte[]... patterns) {
        this.client.sendCommand(Protocol.Command.PSUBSCRIBE, patterns);
        this.client.flush();
    }
    
    public void punsubscribe() {
        this.client.sendCommand(Protocol.Command.PUNSUBSCRIBE);
        this.client.flush();
    }
    
    public void punsubscribe(final byte[]... patterns) {
        this.client.sendCommand(Protocol.Command.PUNSUBSCRIBE, patterns);
        this.client.flush();
    }
    
    public void ping() {
        this.client.sendCommand(Protocol.Command.PING);
        this.client.flush();
    }
    
    public void ping(final byte[] argument) {
        this.client.sendCommand(Protocol.Command.PING, new byte[][] { argument });
        this.client.flush();
    }
    
    public boolean isSubscribed() {
        return this.subscribedChannels > 0;
    }
    
    public void proceedWithPatterns(final Connection client, final byte[]... patterns) {
        (this.client = client).setTimeoutInfinite();
        try {
            this.psubscribe(patterns);
            this.process();
        }
        finally {
            this.client.rollbackTimeout();
        }
    }
    
    public void proceed(final Connection client, final byte[]... channels) {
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
                this.onSubscribe(bchannel, this.subscribedChannels);
            }
            else if (Arrays.equals(Protocol.ResponseKeyword.UNSUBSCRIBE.getRaw(), resp)) {
                this.subscribedChannels = reply.get(2).intValue();
                final byte[] bchannel = reply.get(1);
                this.onUnsubscribe(bchannel, this.subscribedChannels);
            }
            else if (Arrays.equals(Protocol.ResponseKeyword.MESSAGE.getRaw(), resp)) {
                final byte[] bchannel = reply.get(1);
                final byte[] bmesg = reply.get(2);
                this.onMessage(bchannel, bmesg);
            }
            else if (Arrays.equals(Protocol.ResponseKeyword.PMESSAGE.getRaw(), resp)) {
                final byte[] bpattern = reply.get(1);
                final byte[] bchannel2 = reply.get(2);
                final byte[] bmesg2 = reply.get(3);
                this.onPMessage(bpattern, bchannel2, bmesg2);
            }
            else if (Arrays.equals(Protocol.ResponseKeyword.PSUBSCRIBE.getRaw(), resp)) {
                this.subscribedChannels = reply.get(2).intValue();
                final byte[] bpattern = reply.get(1);
                this.onPSubscribe(bpattern, this.subscribedChannels);
            }
            else if (Arrays.equals(Protocol.ResponseKeyword.PUNSUBSCRIBE.getRaw(), resp)) {
                this.subscribedChannels = reply.get(2).intValue();
                final byte[] bpattern = reply.get(1);
                this.onPUnsubscribe(bpattern, this.subscribedChannels);
            }
            else {
                if (!Arrays.equals(Protocol.ResponseKeyword.PONG.getRaw(), resp)) {
                    throw new JedisException("Unknown message type: " + firstObj);
                }
                final byte[] bpattern = reply.get(1);
                this.onPong(bpattern);
            }
        } while (this.isSubscribed());
    }
    
    public int getSubscribedChannels() {
        return this.subscribedChannels;
    }
}
