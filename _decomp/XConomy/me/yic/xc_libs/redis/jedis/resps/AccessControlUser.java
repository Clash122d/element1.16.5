// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.resps;

import java.util.Collection;
import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;

public class AccessControlUser
{
    private final List<String> flags;
    private final List<String> keys;
    private final List<String> passwords;
    private final List<String> channels;
    private String commands;
    
    public AccessControlUser() {
        this.flags = new ArrayList<String>();
        this.keys = new ArrayList<String>();
        this.passwords = new ArrayList<String>();
        this.channels = new ArrayList<String>();
    }
    
    public void addFlag(final String flag) {
        this.flags.add(flag);
    }
    
    public List<String> getFlags() {
        return this.flags;
    }
    
    public void addKey(final String key) {
        this.keys.add(key);
    }
    
    public List<String> getKeys() {
        return this.keys;
    }
    
    public void addKeys(final String keys) {
        if (!keys.isEmpty()) {
            this.keys.addAll(Arrays.asList(keys.split(" ")));
        }
    }
    
    public void addPassword(final String password) {
        this.passwords.add(password);
    }
    
    public List<String> getPassword() {
        return this.passwords;
    }
    
    public void addChannel(final String channel) {
        this.channels.add(channel);
    }
    
    public List<String> getChannels() {
        return this.channels;
    }
    
    public void addChannels(final String channels) {
        if (!channels.isEmpty()) {
            this.channels.addAll(Arrays.asList(channels.split(" ")));
        }
    }
    
    public String getCommands() {
        return this.commands;
    }
    
    public void setCommands(final String commands) {
        this.commands = commands;
    }
    
    @Override
    public String toString() {
        return "AccessControlUser{flags=" + this.flags + ", passwords=" + this.passwords + ", commands='" + this.commands + "', keys='" + this.keys + "', channels='" + this.channels + "'}";
    }
}
