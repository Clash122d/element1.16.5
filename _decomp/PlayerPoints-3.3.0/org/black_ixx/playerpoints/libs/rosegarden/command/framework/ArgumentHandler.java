// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.libs.rosegarden.command.framework;

import org.black_ixx.playerpoints.libs.rosegarden.utils.StringPlaceholders;
import java.util.List;

public abstract class ArgumentHandler<T>
{
    private final Class<T> handledType;
    
    public ArgumentHandler(final Class<T> handledType) {
        this.handledType = handledType;
    }
    
    public abstract T handle(final CommandContext p0, final Argument p1, final InputIterator p2) throws HandledArgumentException;
    
    public abstract List<String> suggest(final CommandContext p0, final Argument p1, final String[] p2);
    
    public Class<T> getHandledType() {
        return this.handledType;
    }
    
    public static class HandledArgumentException extends Exception
    {
        private final StringPlaceholders placeholders;
        
        public HandledArgumentException(final String messageKey, final StringPlaceholders placeholders) {
            super(messageKey);
            this.placeholders = placeholders;
        }
        
        public HandledArgumentException(final String messageKey) {
            this(messageKey, StringPlaceholders.empty());
        }
        
        public StringPlaceholders getPlaceholders() {
            return this.placeholders;
        }
    }
}
