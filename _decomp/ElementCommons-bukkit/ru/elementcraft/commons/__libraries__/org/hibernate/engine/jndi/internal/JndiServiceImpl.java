// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jndi.internal;

import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import javax.naming.event.NamingListener;
import javax.naming.event.EventContext;
import javax.naming.event.NamespaceChangeListener;
import javax.naming.NameNotFoundException;
import javax.naming.InvalidNameException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jndi.JndiNameException;
import java.net.URISyntaxException;
import java.net.URI;
import javax.naming.Name;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jndi.JndiException;
import javax.naming.Context;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.NullnessUtil;
import java.util.Map;
import java.util.Hashtable;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jndi.spi.JndiService;

final class JndiServiceImpl implements JndiService
{
    private static final CoreMessageLogger LOG;
    private final Hashtable<String, Object> initialContextSettings;
    
    public JndiServiceImpl(final Map<?, ?> configurationValues) {
        this.initialContextSettings = extractJndiProperties(configurationValues);
    }
    
    private static Hashtable<String, Object> extractJndiProperties(final Map<?, ?> configurationValues) {
        final Hashtable<String, Object> jndiProperties = new Hashtable<String, Object>();
        for (final Map.Entry<?, ?> entry : configurationValues.entrySet()) {
            if (!(entry.getKey() instanceof String)) {
                continue;
            }
            final String propertyName = (String)entry.getKey();
            final Object propertyValue = entry.getValue();
            if (!propertyName.startsWith("hibernate.jndi")) {
                continue;
            }
            if ("hibernate.jndi.class".equals(propertyName)) {
                if (propertyValue == null) {
                    continue;
                }
                jndiProperties.put("java.naming.factory.initial", propertyValue);
            }
            else if ("hibernate.jndi.url".equals(propertyName)) {
                if (propertyValue == null) {
                    continue;
                }
                jndiProperties.put("java.naming.provider.url", propertyValue);
            }
            else {
                final String passThruPropertyName = propertyName.substring("hibernate.jndi".length() + 1);
                jndiProperties.put(passThruPropertyName, NullnessUtil.castNonNull(propertyValue));
            }
        }
        return jndiProperties;
    }
    
    @Override
    public Object locate(final String jndiName) {
        final InitialContext initialContext = this.buildInitialContext();
        final Name name = this.parseName(jndiName, initialContext);
        try {
            return initialContext.lookup(name);
        }
        catch (final NamingException e) {
            throw new JndiException("Unable to lookup JNDI name [" + jndiName, (Throwable)e);
        }
        finally {
            this.cleanUp(initialContext);
        }
    }
    
    private InitialContext buildInitialContext() {
        try {
            return (this.initialContextSettings.size() == 0) ? new InitialContext() : new InitialContext(this.initialContextSettings);
        }
        catch (final NamingException e) {
            throw new JndiException("Unable to open InitialContext", e);
        }
    }
    
    private Name parseName(final String jndiName, final Context context) {
        try {
            final URI uri = new URI(jndiName);
            final String scheme = uri.getScheme();
            if (scheme != null && !allowedScheme(scheme)) {
                throw new JndiException("JNDI lookups for scheme '" + scheme + "' are not allowed");
            }
        }
        catch (final URISyntaxException ex) {}
        try {
            return context.getNameParser("").parse(jndiName);
        }
        catch (final InvalidNameException e) {
            throw new JndiNameException("JNDI name [" + jndiName + "] was not valid", (Throwable)e);
        }
        catch (final NamingException e2) {
            throw new JndiException("Error parsing JNDI name [" + jndiName, (Throwable)e2);
        }
    }
    
    private static boolean allowedScheme(final String scheme) {
        switch (scheme) {
            case "java":
            case "osgi": {
                return true;
            }
            default: {
                return false;
            }
        }
    }
    
    private void cleanUp(final InitialContext initialContext) {
        try {
            initialContext.close();
        }
        catch (final NamingException e) {
            JndiServiceImpl.LOG.unableToCloseInitialContext(e.toString());
        }
    }
    
    @Override
    public void bind(final String jndiName, final Object value) {
        final InitialContext initialContext = this.buildInitialContext();
        final Name name = this.parseName(jndiName, initialContext);
        try {
            this.bind(name, value, initialContext);
        }
        finally {
            this.cleanUp(initialContext);
        }
    }
    
    private void bind(Name name, final Object value, final Context context) {
        try {
            JndiServiceImpl.LOG.tracef("Binding : %s", name);
            context.rebind(name, value);
        }
        catch (final Exception initialException) {
            if (name.size() == 1) {
                throw new JndiException("Error performing bind [" + name, (Throwable)initialException);
            }
            Context intermediateContextBase = context;
            while (name.size() > 1) {
                final String intermediateContextName = name.get(0);
                Context intermediateContext = null;
                try {
                    JndiServiceImpl.LOG.tracev("Intermediate lookup: {0}", intermediateContextName);
                    intermediateContext = (Context)intermediateContextBase.lookup(intermediateContextName);
                }
                catch (final NameNotFoundException ex) {}
                catch (final NamingException e) {
                    throw new JndiException("Unanticipated error doing intermediate lookup", e);
                }
                if (intermediateContext != null) {
                    JndiServiceImpl.LOG.tracev("Found intermediate context: {0}", intermediateContextName);
                }
                else {
                    JndiServiceImpl.LOG.tracev("Creating sub-context: {0}", intermediateContextName);
                    try {
                        intermediateContext = intermediateContextBase.createSubcontext(intermediateContextName);
                    }
                    catch (final NamingException e) {
                        throw new JndiException("Error creating intermediate context [" + intermediateContextName, (Throwable)e);
                    }
                }
                intermediateContextBase = intermediateContext;
                name = name.getSuffix(1);
            }
            JndiServiceImpl.LOG.tracev("Binding : {0}", name);
            try {
                intermediateContextBase.rebind(name, value);
            }
            catch (final NamingException e2) {
                throw new JndiException("Error performing intermediate bind [" + name, (Throwable)e2);
            }
        }
        JndiServiceImpl.LOG.debugf("Bound name: %s", name);
    }
    
    @Override
    public void unbind(final String jndiName) {
        final InitialContext initialContext = this.buildInitialContext();
        final Name name = this.parseName(jndiName, initialContext);
        try {
            initialContext.unbind(name);
        }
        catch (final Exception e) {
            throw new JndiException("Error performing unbind [" + name, (Throwable)e);
        }
        finally {
            this.cleanUp(initialContext);
        }
    }
    
    @Override
    public void addListener(final String jndiName, final NamespaceChangeListener listener) {
        final InitialContext initialContext = this.buildInitialContext();
        final Name name = this.parseName(jndiName, initialContext);
        try {
            ((EventContext)initialContext).addNamingListener(name, 0, listener);
        }
        catch (final Exception e) {
            throw new JndiException("Unable to bind listener to namespace [" + name, (Throwable)e);
        }
        finally {
            this.cleanUp(initialContext);
        }
    }
    
    static {
        LOG = Logger.getMessageLogger(CoreMessageLogger.class, JndiServiceImpl.class.getName());
    }
}
