// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.nbtapi;

import ru.elementcraft.commons.__libraries__.nbtapi.utils.MinecraftVersion;

public class NbtApiException extends RuntimeException
{
    private static final long serialVersionUID = -993309714559452334L;
    public static Boolean confirmedBroken;
    
    public NbtApiException() {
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
            return "[?][" + MinecraftVersion.getNBTAPIVersion() + "]" + message;
        }
        if (!NbtApiException.confirmedBroken) {
            return "[Selfchecked][" + MinecraftVersion.getNBTAPIVersion() + "]" + message;
        }
        return "[" + MinecraftVersion.getVersion() + "][" + MinecraftVersion.getNBTAPIVersion() + "]There were errors detected during the server self-check! Please, make sure that NBT-API is up to date. Error message: " + message;
    }
    
    static {
        NbtApiException.confirmedBroken = null;
    }
}
