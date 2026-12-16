// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry.config.provider;

import de.Keyle.MyPet.api.util.logger.slf4j.LoggerFactory;
import de.Keyle.MyPet.util.sentry.dsn.Dsn;
import de.Keyle.MyPet.api.util.logger.slf4j.Logger;

public final class JndiSupport
{
    private static final Logger logger;
    
    private JndiSupport() {
    }
    
    public static boolean isAvailable() {
        try {
            Class.forName("javax.naming.InitialContext", false, Dsn.class.getClassLoader());
            return true;
        }
        catch (final ClassNotFoundException | NoClassDefFoundError e) {
            JndiSupport.logger.trace("JNDI is not available: " + e.getMessage());
            return false;
        }
    }
    
    static {
        logger = LoggerFactory.getLogger(JndiSupport.class);
    }
}
