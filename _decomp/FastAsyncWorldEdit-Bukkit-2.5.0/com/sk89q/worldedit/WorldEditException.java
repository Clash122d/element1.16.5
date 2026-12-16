// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit;

import com.sk89q.worldedit.util.formatting.WorldEditText;
import java.util.Locale;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.util.formatting.text.Component;

public abstract class WorldEditException extends RuntimeException
{
    private final Component message;
    
    protected WorldEditException() {
        this.message = null;
    }
    
    @Deprecated
    protected WorldEditException(final String message) {
        super(message);
        this.message = TextComponent.of(message);
    }
    
    protected WorldEditException(final Component message) {
        super(WorldEditText.reduceToText(message, Locale.getDefault()));
        this.message = message;
    }
    
    @Deprecated
    protected WorldEditException(final String message, final Throwable cause) {
        super(message, cause);
        this.message = TextComponent.of(message);
    }
    
    protected WorldEditException(final Component message, final Throwable cause) {
        super(WorldEditText.reduceToText(message, Locale.getDefault()), cause);
        this.message = message;
    }
    
    protected WorldEditException(final Throwable cause) {
        super(cause);
        this.message = null;
    }
    
    public Component getRichMessage() {
        return this.message;
    }
}
