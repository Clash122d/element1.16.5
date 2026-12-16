// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry.config.provider;

import de.Keyle.MyPet.api.util.logger.slf4j.LoggerFactory;
import javax.naming.NoInitialContextException;
import javax.naming.NamingException;
import javax.naming.InitialContext;
import javax.naming.Context;
import de.Keyle.MyPet.api.util.logger.slf4j.Logger;

public class JndiConfigurationProvider implements ConfigurationProvider
{
    public static final String DEFAULT_JNDI_PREFIX = "java:comp/env/sentry/";
    private static final Logger logger;
    private final String prefix;
    private final JndiContextProvider contextProvider;
    
    public JndiConfigurationProvider() {
        this("java:comp/env/sentry/", new JndiContextProvider() {
            @Override
            public Context getContext() throws NamingException {
                return new InitialContext();
            }
        });
    }
    
    public JndiConfigurationProvider(final String jndiNamePrefix, final JndiContextProvider contextProvider) {
        this.prefix = jndiNamePrefix;
        this.contextProvider = contextProvider;
    }
    
    @Override
    public String getProperty(final String key) {
        String value = null;
        try {
            final Context ctx = this.contextProvider.getContext();
            value = (String)ctx.lookup(this.prefix + key);
        }
        catch (final NoInitialContextException e) {
            JndiConfigurationProvider.logger.trace("JNDI not configured for Sentry (NoInitialContextEx)");
        }
        catch (final NamingException e2) {
            JndiConfigurationProvider.logger.trace("No " + this.prefix + key + " in JNDI");
        }
        catch (final RuntimeException e3) {
            JndiConfigurationProvider.logger.warn("Odd RuntimeException while testing for JNDI", e3);
        }
        return value;
    }
    
    static {
        logger = LoggerFactory.getLogger(JndiConfigurationProvider.class);
    }
    
    public interface JndiContextProvider
    {
        Context getContext() throws NamingException;
    }
}
