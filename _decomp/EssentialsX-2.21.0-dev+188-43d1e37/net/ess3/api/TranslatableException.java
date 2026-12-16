// 
// Decompiled by Procyon v0.6.0
// 

package net.ess3.api;

import com.earth2me.essentials.I18n;

public class TranslatableException extends Exception
{
    private final String tlKey;
    private final Object[] args;
    
    public TranslatableException(final String tlKey, final Object... args) {
        this(null, tlKey, args);
    }
    
    public TranslatableException(final Throwable cause, final String tlKey, final Object... args) {
        this.tlKey = tlKey;
        this.args = args;
        if (cause != null) {
            this.initCause(cause);
        }
    }
    
    public TranslatableException setCause(final Throwable cause) {
        this.initCause(cause);
        return this;
    }
    
    public String getTlKey() {
        return this.tlKey;
    }
    
    public Object[] getArgs() {
        return this.args;
    }
    
    @Override
    public String getMessage() {
        return I18n.tlLiteral(this.tlKey, this.args);
    }
}
