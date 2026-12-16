// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.protection.flags;

import com.sk89q.worldguard.WorldGuard;
import com.google.common.collect.Maps;
import javax.annotation.Nullable;
import com.sk89q.worldguard.LocalPlayer;
import java.util.Map;
import com.sk89q.worldedit.extension.platform.Actor;

public final class FlagContext
{
    private final Actor sender;
    private final String input;
    private Map<String, Object> context;
    
    private FlagContext(final Actor sender, final String input, final Map<String, Object> values) {
        this.sender = sender;
        this.input = input;
        this.context = values;
    }
    
    public static FlagContextBuilder create() {
        return new FlagContextBuilder();
    }
    
    public void put(final String name, final Object value) {
        this.context.put(name, value);
    }
    
    public Actor getSender() {
        return this.sender;
    }
    
    public String getUserInput() {
        return this.input;
    }
    
    public LocalPlayer getPlayerSender() throws InvalidFlagFormat {
        if (this.sender.isPlayer() && this.sender instanceof LocalPlayer) {
            return (LocalPlayer)this.sender;
        }
        throw new InvalidFlagFormat("Not a player");
    }
    
    public Integer getUserInputAsInt() throws InvalidFlagFormat {
        try {
            return Integer.parseInt(this.input);
        }
        catch (final NumberFormatException e) {
            throw new InvalidFlagFormat("Not a number: " + this.input);
        }
    }
    
    public Double getUserInputAsDouble() throws InvalidFlagFormat {
        try {
            return Double.parseDouble(this.input);
        }
        catch (final NumberFormatException e) {
            throw new InvalidFlagFormat("Not a number: " + this.input);
        }
    }
    
    @Nullable
    public Object get(final String name) {
        return this.get(name, null);
    }
    
    @Nullable
    public Object get(final String name, final Object defaultValue) {
        final Object obj;
        return ((obj = this.context.get(name)) != null || this.context.containsKey(name)) ? obj : defaultValue;
    }
    
    public FlagContext copyWith(@Nullable final Actor commandSender, @Nullable final String s, @Nullable final Map<String, Object> values) {
        final Map<String, Object> map = Maps.newHashMap();
        map.putAll(this.context);
        if (values != null) {
            map.putAll(values);
        }
        return new FlagContext((commandSender == null) ? this.sender : commandSender, (s == null) ? this.input : s, map);
    }
    
    public static class FlagContextBuilder
    {
        private Actor sender;
        private String input;
        private Map<String, Object> map;
        
        public FlagContextBuilder() {
            this.map = Maps.newHashMap();
        }
        
        public FlagContextBuilder setSender(final Actor sender) {
            this.sender = sender;
            return this;
        }
        
        public FlagContextBuilder setInput(final String input) {
            this.input = input;
            return this;
        }
        
        public FlagContextBuilder setObject(final String key, final Object value) {
            this.map.put(key, value);
            return this;
        }
        
        public boolean tryAddToMap(final String key, final Object value) {
            if (this.map.containsKey(key)) {
                return false;
            }
            this.map.put(key, value);
            return true;
        }
        
        public FlagContext build() {
            WorldGuard.getInstance().getPlatform().notifyFlagContextCreate(this);
            return new FlagContext(this.sender, this.input, this.map, null);
        }
    }
}
