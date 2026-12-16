// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.connection;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisClient;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.RedisURI;

public class NodeSource
{
    private Integer slot;
    private RedisURI addr;
    private RedisClient redisClient;
    private Redirect redirect;
    private MasterSlaveEntry entry;
    
    public NodeSource(final NodeSource nodeSource, final RedisClient redisClient) {
        this.slot = nodeSource.slot;
        this.addr = nodeSource.addr;
        this.redisClient = redisClient;
        this.redirect = nodeSource.getRedirect();
        this.entry = nodeSource.getEntry();
    }
    
    public NodeSource(final MasterSlaveEntry entry) {
        this.entry = entry;
    }
    
    public NodeSource(final Integer slot) {
        this.slot = slot;
    }
    
    public NodeSource(final MasterSlaveEntry entry, final RedisClient redisClient) {
        this.entry = entry;
        this.redisClient = redisClient;
    }
    
    public NodeSource(final RedisClient redisClient) {
        this.redisClient = redisClient;
    }
    
    public NodeSource(final Integer slot, final RedisClient redisClient) {
        this.slot = slot;
        this.redisClient = redisClient;
    }
    
    public NodeSource(final Integer slot, final RedisURI addr, final Redirect redirect) {
        this.slot = slot;
        this.addr = addr;
        this.redirect = redirect;
    }
    
    public MasterSlaveEntry getEntry() {
        return this.entry;
    }
    
    public Redirect getRedirect() {
        return this.redirect;
    }
    
    public Integer getSlot() {
        return this.slot;
    }
    
    public RedisClient getRedisClient() {
        return this.redisClient;
    }
    
    public RedisURI getAddr() {
        return this.addr;
    }
    
    @Override
    public String toString() {
        return "NodeSource [slot=" + this.slot + ", addr=" + this.addr + ", redisClient=" + this.redisClient + ", redirect=" + this.redirect + ", entry=" + this.entry + "]";
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final NodeSource that = (NodeSource)o;
        return Objects.equals(this.slot, that.slot) && Objects.equals(this.addr, that.addr) && Objects.equals(this.redisClient, that.redisClient) && this.redirect == that.redirect && Objects.equals(this.entry, that.entry);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.slot, this.addr, this.redisClient, this.redirect, this.entry);
    }
    
    public enum Redirect
    {
        MOVED, 
        ASK;
    }
}
