// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.logger;

public class VelocityLogger implements Logger
{
    private final org.slf4j.Logger logger;
    
    public VelocityLogger(final org.slf4j.Logger logger) {
        this.logger = logger;
    }
    
    @Override
    public void info(final String message) {
        this.logger.info(message);
    }
    
    @Override
    public void warn(final String message) {
        this.logger.warn(message);
    }
    
    @Override
    public void error(final String message) {
        this.logger.error(message);
    }
}
