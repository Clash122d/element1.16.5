// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.util;

import net.kyori.adventure.text.Component;

public interface ComponentMessageThrowable
{
    default Component getMessage(final Throwable throwable) {
        if (throwable instanceof ComponentMessageThrowable) {
            return ((ComponentMessageThrowable)throwable).componentMessage();
        }
        return null;
    }
    
    default Component getOrConvertMessage(final Throwable throwable) {
        if (throwable instanceof ComponentMessageThrowable) {
            return ((ComponentMessageThrowable)throwable).componentMessage();
        }
        if (throwable != null) {
            final String message = throwable.getMessage();
            if (message != null) {
                return Component.text(message);
            }
        }
        return null;
    }
    
    Component componentMessage();
}
