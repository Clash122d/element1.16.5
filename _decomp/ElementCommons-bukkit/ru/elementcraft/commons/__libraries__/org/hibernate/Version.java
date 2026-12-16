// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.build.AllowSysOut;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;

public final class Version
{
    private static final String VERSION;
    
    private static String initVersion() {
        final String version = Version.class.getPackage().getImplementationVersion();
        return (version != null) ? version : "[WORKING]";
    }
    
    private Version() {
    }
    
    public static String getVersionString() {
        return Version.VERSION;
    }
    
    public static void logVersion() {
        Logger.getMessageLogger(CoreMessageLogger.class, Version.class.getName()).version(getVersionString());
    }
    
    @AllowSysOut
    public static void main(final String[] args) {
        System.out.println("Hibernate ORM core version " + getVersionString());
    }
    
    static {
        VERSION = initVersion();
    }
}
