// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.util;

import java.util.logging.Level;
import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.api.protocol.Protocol;
import java.util.logging.Logger;

public class ProtocolLogger
{
    private final Logger logger;
    private final String name;
    
    public ProtocolLogger(final Class<? extends Protocol> protocol) {
        this(Via.getPlatform().getLogger(), protocol);
    }
    
    public ProtocolLogger(final Logger logger, final Class<? extends Protocol> protocol) {
        this.logger = logger;
        this.name = ProtocolUtil.toNiceName(protocol);
    }
    
    public void log(final Level level, final String msg) {
        this.logger.log(level, this.formatMessage(msg));
    }
    
    public void log(final Level level, final String msg, final Throwable thrown) {
        this.logger.log(level, this.formatMessage(msg), thrown);
    }
    
    public void warning(final String msg) {
        this.logger.warning(this.formatMessage(msg));
    }
    
    public void severe(final String msg) {
        this.logger.severe(this.formatMessage(msg));
    }
    
    private String formatMessage(final String msg) {
        return "(" + this.name + ") " + msg;
    }
}
