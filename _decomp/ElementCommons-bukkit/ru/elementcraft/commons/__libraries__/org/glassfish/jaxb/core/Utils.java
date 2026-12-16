// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core;

import java.util.logging.Logger;

public final class Utils
{
    private Utils() {
    }
    
    public static Logger getClassLogger() {
        try {
            return Logger.getLogger(StackHelper.getCallerClassName());
        }
        catch (final SecurityException e) {
            return Logger.getLogger("ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core");
        }
    }
    
    public static String getSystemProperty(final String name) {
        try {
            return System.getProperty(name);
        }
        catch (final SecurityException e) {
            return null;
        }
    }
}
