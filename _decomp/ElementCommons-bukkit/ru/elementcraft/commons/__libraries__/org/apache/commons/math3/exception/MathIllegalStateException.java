// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.math3.exception;

import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.exception.util.LocalizedFormats;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.exception.util.Localizable;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.exception.util.ExceptionContext;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.exception.util.ExceptionContextProvider;

public class MathIllegalStateException extends IllegalStateException implements ExceptionContextProvider
{
    private static final long serialVersionUID = -6024911025449780478L;
    private final ExceptionContext context;
    
    public MathIllegalStateException(final Localizable pattern, final Object... args) {
        (this.context = new ExceptionContext(this)).addMessage(pattern, args);
    }
    
    public MathIllegalStateException(final Throwable cause, final Localizable pattern, final Object... args) {
        super(cause);
        (this.context = new ExceptionContext(this)).addMessage(pattern, args);
    }
    
    public MathIllegalStateException() {
        this(LocalizedFormats.ILLEGAL_STATE, new Object[0]);
    }
    
    public ExceptionContext getContext() {
        return this.context;
    }
    
    @Override
    public String getMessage() {
        return this.context.getMessage();
    }
    
    @Override
    public String getLocalizedMessage() {
        return this.context.getLocalizedMessage();
    }
}
