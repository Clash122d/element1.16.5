// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.internal.exception;

import com.sk89q.worldedit.util.formatting.WorldEditText;
import java.util.Locale;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.util.formatting.text.Component;

public class FaweException extends RuntimeException
{
    public static final FaweException _enableQueue;
    public static final FaweException _disableQueue;
    private final Component message;
    private final Type type;
    
    public FaweException(final String reason) {
        this(TextComponent.of(reason));
    }
    
    public FaweException(final Component reason) {
        this(reason, Type.OTHER);
    }
    
    public FaweException(final Component reason, final Type type) {
        this.message = reason;
        this.type = type;
    }
    
    @Override
    public String getMessage() {
        return WorldEditText.reduceToText(this.message, Locale.ROOT);
    }
    
    public Component getComponent() {
        return this.message;
    }
    
    public Type getType() {
        return this.type;
    }
    
    public static FaweException get(final Throwable e) {
        if (e instanceof final FaweException ex) {
            return ex;
        }
        final Throwable cause = e.getCause();
        if (cause == null) {
            return null;
        }
        return get(cause);
    }
    
    @Override
    public Throwable fillInStackTrace() {
        return this;
    }
    
    static {
        _enableQueue = new FaweException("enableQueue");
        _disableQueue = new FaweException("disableQueue");
    }
    
    public enum Type
    {
        MANUAL, 
        NO_REGION, 
        OUTSIDE_REGION, 
        MAX_CHECKS, 
        MAX_CHANGES, 
        LOW_MEMORY, 
        MAX_ENTITIES, 
        MAX_TILES, 
        MAX_ITERATIONS, 
        BLOCK_BAG, 
        CHUNK, 
        PLAYER_ONLY, 
        ACTOR_REQUIRED, 
        CLIPBOARD, 
        HISTORY, 
        OTHER;
    }
}
