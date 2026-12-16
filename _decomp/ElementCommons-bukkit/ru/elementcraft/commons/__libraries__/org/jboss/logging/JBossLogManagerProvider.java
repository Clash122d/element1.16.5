// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.logging;

import org.jboss.logmanager.NDC;
import java.util.Map;
import org.jboss.logmanager.MDC;
import java.util.concurrent.ConcurrentHashMap;
import org.jboss.logmanager.LogContext;
import java.security.AccessController;
import java.util.concurrent.ConcurrentMap;
import org.jboss.logmanager.Logger;

public final class JBossLogManagerProvider implements LoggerProvider
{
    private static final Logger.AttachmentKey<ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger> KEY;
    private static final Logger.AttachmentKey<ConcurrentMap<String, ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger>> LEGACY_KEY;
    
    @Override
    public ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger getLogger(final String name) {
        final SecurityManager sm = System.getSecurityManager();
        if (sm != null) {
            return AccessController.doPrivileged(() -> {
                try {
                    return doGetLogger(name);
                }
                catch (final NoSuchMethodError noSuchMethodError2) {
                    return doLegacyGetLogger(name);
                }
            });
        }
        try {
            return doGetLogger(name);
        }
        catch (final NoSuchMethodError noSuchMethodError) {
            return doLegacyGetLogger(name);
        }
    }
    
    private static ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger doLegacyGetLogger(final String name) {
        final Logger lmLogger = LogContext.getLogContext().getLogger("");
        ConcurrentMap<String, ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger> loggers = (ConcurrentMap<String, ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger>)lmLogger.getAttachment((Logger.AttachmentKey)JBossLogManagerProvider.LEGACY_KEY);
        if (loggers == null) {
            loggers = new ConcurrentHashMap<String, ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger>();
            final ConcurrentMap<String, ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger> appearing = (ConcurrentMap<String, ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger>)lmLogger.attachIfAbsent((Logger.AttachmentKey)JBossLogManagerProvider.LEGACY_KEY, (Object)loggers);
            if (appearing != null) {
                loggers = appearing;
            }
        }
        ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger l = loggers.get(name);
        if (l != null) {
            return l;
        }
        final Logger logger = Logger.getLogger(name);
        l = new JBossLogManagerLogger(name, logger);
        final ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger appearing2 = loggers.putIfAbsent(name, l);
        if (appearing2 == null) {
            return l;
        }
        return appearing2;
    }
    
    private static ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger doGetLogger(final String name) {
        ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger l = (ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger)LogContext.getLogContext().getAttachment(name, (Logger.AttachmentKey)JBossLogManagerProvider.KEY);
        if (l != null) {
            return l;
        }
        final Logger logger = Logger.getLogger(name);
        l = new JBossLogManagerLogger(name, logger);
        final ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger a = (ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger)logger.attachIfAbsent((Logger.AttachmentKey)JBossLogManagerProvider.KEY, (Object)l);
        if (a == null) {
            return l;
        }
        return a;
    }
    
    @Override
    public void clearMdc() {
        MDC.clear();
    }
    
    @Override
    public Object putMdc(final String key, final Object value) {
        return MDC.putObject(key, value);
    }
    
    @Override
    public Object getMdc(final String key) {
        return MDC.getObject(key);
    }
    
    @Override
    public void removeMdc(final String key) {
        MDC.removeObject(key);
    }
    
    @Override
    public Map<String, Object> getMdcMap() {
        return MDC.copyObject();
    }
    
    @Override
    public void clearNdc() {
        NDC.clear();
    }
    
    @Override
    public String getNdc() {
        return NDC.get();
    }
    
    @Override
    public int getNdcDepth() {
        return NDC.getDepth();
    }
    
    @Override
    public String popNdc() {
        return NDC.pop();
    }
    
    @Override
    public String peekNdc() {
        return NDC.get();
    }
    
    @Override
    public void pushNdc(final String message) {
        NDC.push(message);
    }
    
    @Override
    public void setNdcMaxDepth(final int maxDepth) {
        NDC.trimTo(maxDepth);
    }
    
    static {
        KEY = new Logger.AttachmentKey();
        LEGACY_KEY = new Logger.AttachmentKey();
    }
}
