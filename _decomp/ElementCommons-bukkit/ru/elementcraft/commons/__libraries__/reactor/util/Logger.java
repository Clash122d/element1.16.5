// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.util;

public interface Logger
{
    String getName();
    
    boolean isTraceEnabled();
    
    void trace(final String p0);
    
    void trace(final String p0, final Object... p1);
    
    void trace(final String p0, final Throwable p1);
    
    boolean isDebugEnabled();
    
    void debug(final String p0);
    
    void debug(final String p0, final Object... p1);
    
    void debug(final String p0, final Throwable p1);
    
    boolean isInfoEnabled();
    
    void info(final String p0);
    
    void info(final String p0, final Object... p1);
    
    void info(final String p0, final Throwable p1);
    
    default void infoOrDebug(final ChoiceOfMessageSupplier messageSupplier) {
        if (this.isDebugEnabled()) {
            this.debug(messageSupplier.get(true));
        }
        else if (this.isInfoEnabled()) {
            this.info(messageSupplier.get(false));
        }
    }
    
    default void infoOrDebug(final ChoiceOfMessageSupplier messageSupplier, final Throwable cause) {
        if (this.isDebugEnabled()) {
            this.debug(messageSupplier.get(true), cause);
        }
        else if (this.isInfoEnabled()) {
            this.info(messageSupplier.get(false), cause);
        }
    }
    
    boolean isWarnEnabled();
    
    void warn(final String p0);
    
    void warn(final String p0, final Object... p1);
    
    void warn(final String p0, final Throwable p1);
    
    default void warnOrDebug(final ChoiceOfMessageSupplier messageSupplier) {
        if (this.isDebugEnabled()) {
            this.debug(messageSupplier.get(true));
        }
        else if (this.isWarnEnabled()) {
            this.warn(messageSupplier.get(false));
        }
    }
    
    default void warnOrDebug(final ChoiceOfMessageSupplier messageSupplier, final Throwable cause) {
        if (this.isDebugEnabled()) {
            this.debug(messageSupplier.get(true), cause);
        }
        else if (this.isWarnEnabled()) {
            this.warn(messageSupplier.get(false), cause);
        }
    }
    
    boolean isErrorEnabled();
    
    void error(final String p0);
    
    void error(final String p0, final Object... p1);
    
    void error(final String p0, final Throwable p1);
    
    default void errorOrDebug(final ChoiceOfMessageSupplier messageSupplier) {
        if (this.isDebugEnabled()) {
            this.debug(messageSupplier.get(true));
        }
        else if (this.isErrorEnabled()) {
            this.error(messageSupplier.get(false));
        }
    }
    
    default void errorOrDebug(final ChoiceOfMessageSupplier messageSupplier, final Throwable cause) {
        if (this.isDebugEnabled()) {
            this.debug(messageSupplier.get(true), cause);
        }
        else if (this.isErrorEnabled()) {
            this.error(messageSupplier.get(false), cause);
        }
    }
    
    @FunctionalInterface
    public interface ChoiceOfMessageSupplier
    {
        String get(final boolean p0);
    }
}
