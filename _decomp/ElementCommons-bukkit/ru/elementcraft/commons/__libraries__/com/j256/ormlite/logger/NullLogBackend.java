// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.logger;

public class NullLogBackend implements LogBackend
{
    @Override
    public boolean isLevelEnabled(final Level level) {
        return false;
    }
    
    @Override
    public void log(final Level level, final String msg) {
    }
    
    @Override
    public void log(final Level level, final String msg, final Throwable throwable) {
    }
    
    public static class NullLogBackendFactory implements LogBackendFactory
    {
        private static final NullLogBackend singleton;
        
        @Override
        public LogBackend createLogBackend(final String classLabel) {
            return NullLogBackendFactory.singleton;
        }
        
        static {
            singleton = new NullLogBackend();
        }
    }
}
