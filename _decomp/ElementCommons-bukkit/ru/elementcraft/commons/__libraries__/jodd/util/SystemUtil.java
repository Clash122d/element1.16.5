// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.util;

import java.security.AccessController;
import java.util.Objects;

public class SystemUtil
{
    private static final SystemInfo systemInfo;
    
    public static String get(final String name) {
        return get(name, null);
    }
    
    public static String get(final String name, final String defaultValue) {
        Objects.requireNonNull(name);
        String value = null;
        try {
            if (System.getSecurityManager() == null) {
                value = System.getProperty(name);
            }
            else {
                value = AccessController.doPrivileged(() -> System.getProperty(name));
            }
        }
        catch (final Exception ex) {}
        if (value == null) {
            return defaultValue;
        }
        return value;
    }
    
    public static boolean getBoolean(final String name, final boolean defaultValue) {
        String value = get(name);
        if (value == null) {
            return defaultValue;
        }
        final String lowerCase;
        value = (lowerCase = value.trim().toLowerCase());
        switch (lowerCase) {
            case "true":
            case "yes":
            case "1":
            case "on": {
                return true;
            }
            case "false":
            case "no":
            case "0":
            case "off": {
                return false;
            }
            default: {
                return defaultValue;
            }
        }
    }
    
    public static long getInt(final String name, final int defaultValue) {
        String value = get(name);
        if (value == null) {
            return defaultValue;
        }
        value = value.trim().toLowerCase();
        try {
            return Integer.parseInt(value);
        }
        catch (final NumberFormatException nfex) {
            return defaultValue;
        }
    }
    
    public static long getLong(final String name, final long defaultValue) {
        String value = get(name);
        if (value == null) {
            return defaultValue;
        }
        value = value.trim().toLowerCase();
        try {
            return Long.parseLong(value);
        }
        catch (final NumberFormatException nfex) {
            return defaultValue;
        }
    }
    
    public static SystemInfo info() {
        return SystemUtil.systemInfo;
    }
    
    static {
        systemInfo = new SystemInfo();
    }
}
