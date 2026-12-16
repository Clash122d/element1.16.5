// 
// Decompiled by Procyon v0.6.0
// 

package fr.k0bus.creativemanager_libs.tr7zw.lib.nbtapi;

import fr.k0bus.creativemanager_libs.tr7zw.lib.nbtapi.utils.MinecraftVersion;

public class NbtApiException extends RuntimeException
{
    private static final long serialVersionUID = -993309714559452334L;
    public static Boolean confirmedBroken;
    
    public NbtApiException() {
    }
    
    public NbtApiException(final String message, final Throwable cause, final boolean enableSuppression, final boolean writableStackTrace) {
        super(generateMessage(message), cause, enableSuppression, writableStackTrace);
    }
    
    public NbtApiException(final String message, final Throwable cause) {
        super(generateMessage(message), cause);
    }
    
    public NbtApiException(final String message) {
        super(generateMessage(message));
    }
    
    public NbtApiException(final Throwable cause) {
        super(generateMessage((cause == null) ? null : cause.toString()), cause);
    }
    
    private static String generateMessage(final String message) {
        if (message == null) {
            return null;
        }
        if (NbtApiException.confirmedBroken == null) {
            return "[?]" + message;
        }
        if (!NbtApiException.confirmedBroken) {
            return "[Selfchecked]" + message;
        }
        return "[" + MinecraftVersion.getVersion() + "]There were errors detected during the server self-check! Please, make sure that NBT-API is up to date. Error message: " + message;
    }
    
    static {
        NbtApiException.confirmedBroken = null;
    }
}
