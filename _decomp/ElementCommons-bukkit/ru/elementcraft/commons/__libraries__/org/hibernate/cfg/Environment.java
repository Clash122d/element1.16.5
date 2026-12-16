// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.cfg;

import java.io.InputStream;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.config.ConfigurationHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.ConfigHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.Version;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import java.util.Map;
import java.util.Properties;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;

@Internal
public final class Environment implements AvailableSettings
{
    private static final CoreMessageLogger LOG;
    private static final Properties GLOBAL_PROPERTIES;
    
    private Environment() {
    }
    
    public static Properties getProperties() {
        final Properties copy = new Properties();
        copy.putAll(Environment.GLOBAL_PROPERTIES);
        return copy;
    }
    
    static {
        LOG = Logger.getMessageLogger(CoreMessageLogger.class, Environment.class.getName());
        Version.logVersion();
        GLOBAL_PROPERTIES = new Properties();
        try {
            final InputStream stream = ConfigHelper.getResourceAsStream("/hibernate.properties");
            try {
                Environment.GLOBAL_PROPERTIES.load(stream);
                Environment.LOG.propertiesLoaded(ConfigurationHelper.maskOut(Environment.GLOBAL_PROPERTIES, "hibernate.connection.password"));
            }
            catch (final Exception e) {
                Environment.LOG.unableToLoadProperties();
                try {
                    stream.close();
                }
                catch (final IOException ioe) {
                    Environment.LOG.unableToCloseStreamError(ioe);
                }
            }
            finally {
                try {
                    stream.close();
                }
                catch (final IOException ioe2) {
                    Environment.LOG.unableToCloseStreamError(ioe2);
                }
            }
        }
        catch (final HibernateException he) {
            Environment.LOG.propertiesNotFound();
        }
        try {
            final Properties systemProperties = System.getProperties();
            synchronized (systemProperties) {
                Environment.GLOBAL_PROPERTIES.putAll(systemProperties);
            }
        }
        catch (final SecurityException se) {
            Environment.LOG.unableToCopySystemProperties();
        }
    }
}
