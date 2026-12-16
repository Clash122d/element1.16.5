// 
// Decompiled by Procyon v0.6.0
// 

package me.jet315.antiafkpro.libs.org.slf4j;

public class LoggerFactoryFriend
{
    public static void reset() {
        LoggerFactory.reset();
    }
    
    public static void setDetectLoggerNameMismatch(final boolean detect_LOGGER_NAME_MISMATCH) {
        LoggerFactory.DETECT_LOGGER_NAME_MISMATCH = detect_LOGGER_NAME_MISMATCH;
    }
}
