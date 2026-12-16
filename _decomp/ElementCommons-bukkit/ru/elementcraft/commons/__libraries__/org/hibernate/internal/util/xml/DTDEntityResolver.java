// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.xml;

import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.ConfigHelper;
import java.io.InputStream;
import org.xml.sax.InputSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import java.io.Serializable;
import org.xml.sax.EntityResolver;

@Deprecated
public class DTDEntityResolver implements EntityResolver, Serializable
{
    private static final CoreMessageLogger LOG;
    private static final String HIBERNATE_NAMESPACE = "http://www.hibernate.org/dtd/";
    private static final String OLD_HIBERNATE_NAMESPACE = "http://hibernate.sourceforge.net/";
    private static final String USER_NAMESPACE = "classpath://";
    
    @Override
    public InputSource resolveEntity(final String publicId, final String systemId) {
        InputSource source = null;
        if (systemId != null) {
            DTDEntityResolver.LOG.debugf("Trying to resolve system-id [%s]", systemId);
            if (systemId.startsWith("http://www.hibernate.org/dtd/")) {
                DTDEntityResolver.LOG.debug("Recognized hibernate namespace; attempting to resolve on classpath under org/hibernate/");
                source = this.resolveOnClassPath(publicId, systemId, "http://www.hibernate.org/dtd/");
            }
            else if (systemId.startsWith("http://hibernate.sourceforge.net/")) {
                DTDEntityResolver.LOG.recognizedObsoleteHibernateNamespace("http://hibernate.sourceforge.net/", "http://www.hibernate.org/dtd/");
                DTDEntityResolver.LOG.debug("Attempting to resolve on classpath under org/hibernate/");
                source = this.resolveOnClassPath(publicId, systemId, "http://hibernate.sourceforge.net/");
            }
            else if (systemId.startsWith("classpath://")) {
                DTDEntityResolver.LOG.debug("Recognized local namespace; attempting to resolve on classpath");
                final String path = systemId.substring("classpath://".length());
                final InputStream stream = this.resolveInLocalNamespace(path);
                if (stream == null) {
                    DTDEntityResolver.LOG.debugf("Unable to locate [%s] on classpath", systemId);
                }
                else {
                    DTDEntityResolver.LOG.debugf("Located [%s] on classpath", systemId);
                    source = new InputSource(stream);
                    source.setPublicId(publicId);
                    source.setSystemId(systemId);
                }
            }
        }
        return source;
    }
    
    private InputSource resolveOnClassPath(final String publicId, final String systemId, final String namespace) {
        InputSource source = null;
        final String path = "ru/elementcraft/commons/__libraries__/org/hibernate/" + systemId.substring(namespace.length());
        final InputStream dtdStream = this.resolveInHibernateNamespace(path);
        if (dtdStream == null) {
            DTDEntityResolver.LOG.debugf("Unable to locate [%s] on classpath", systemId);
            if (systemId.substring(namespace.length()).contains("2.0")) {
                DTDEntityResolver.LOG.usingOldDtd();
            }
        }
        else {
            DTDEntityResolver.LOG.debugf("Located [%s] on classpath", systemId);
            source = new InputSource(dtdStream);
            source.setPublicId(publicId);
            source.setSystemId(systemId);
        }
        return source;
    }
    
    protected InputStream resolveInHibernateNamespace(final String path) {
        return this.getClass().getClassLoader().getResourceAsStream(path);
    }
    
    protected InputStream resolveInLocalNamespace(final String path) {
        try {
            return ConfigHelper.getUserResourceAsStream(path);
        }
        catch (final Throwable t) {
            return null;
        }
    }
    
    static {
        LOG = Logger.getMessageLogger(CoreMessageLogger.class, DTDEntityResolver.class.getName());
    }
}
