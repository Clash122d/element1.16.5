// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry.config;

import de.Keyle.MyPet.api.util.logger.slf4j.LoggerFactory;
import javax.naming.Context;
import javax.naming.NamingException;
import javax.naming.NoInitialContextException;
import javax.naming.InitialContext;
import de.Keyle.MyPet.api.util.logger.slf4j.Logger;

@Deprecated
public final class JndiLookup
{
    private static final String JNDI_PREFIX = "java:comp/env/sentry/";
    private static final Logger logger;
    
    private JndiLookup() {
    }
    
    public static String jndiLookup(final String key) {
        String value = null;
        try {
            final Context c = new InitialContext();
            value = (String)c.lookup("java:comp/env/sentry/" + key);
        }
        catch (final NoInitialContextException e) {
            JndiLookup.logger.trace("JNDI not configured for Sentry (NoInitialContextEx)");
        }
        catch (final NamingException e2) {
            JndiLookup.logger.trace("No /sentry/" + key + " in JNDI");
        }
        catch (final RuntimeException e3) {
            JndiLookup.logger.warn("Odd RuntimeException while testing for JNDI", e3);
        }
        return value;
    }
    
    static {
        logger = LoggerFactory.getLogger(JndiLookup.class);
    }
}
