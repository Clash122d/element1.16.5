// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.utils;

import org.slf4j.LoggerFactory;
import org.xml.sax.SAXException;
import org.xml.sax.SAXParseException;
import java.security.AccessController;
import org.slf4j.Logger;
import org.xml.sax.ErrorHandler;

public class IgnoreAllErrorHandler implements ErrorHandler
{
    private static final Logger LOG;
    private static final boolean warnOnExceptions;
    private static final boolean throwExceptions;
    
    private static boolean getProperty(final String name) {
        return AccessController.doPrivileged(() -> Boolean.getBoolean(name));
    }
    
    @Override
    public void warning(final SAXParseException ex) throws SAXException {
        if (IgnoreAllErrorHandler.warnOnExceptions) {
            IgnoreAllErrorHandler.LOG.warn("", (Throwable)ex);
        }
        if (IgnoreAllErrorHandler.throwExceptions) {
            throw ex;
        }
    }
    
    @Override
    public void error(final SAXParseException ex) throws SAXException {
        if (IgnoreAllErrorHandler.warnOnExceptions) {
            IgnoreAllErrorHandler.LOG.error("", (Throwable)ex);
        }
        if (IgnoreAllErrorHandler.throwExceptions) {
            throw ex;
        }
    }
    
    @Override
    public void fatalError(final SAXParseException ex) throws SAXException {
        if (IgnoreAllErrorHandler.warnOnExceptions) {
            IgnoreAllErrorHandler.LOG.warn("", (Throwable)ex);
        }
        if (IgnoreAllErrorHandler.throwExceptions) {
            throw ex;
        }
    }
    
    static {
        LOG = LoggerFactory.getLogger((Class)IgnoreAllErrorHandler.class);
        warnOnExceptions = getProperty("org.apache.xml.security.test.warn.on.exceptions");
        throwExceptions = getProperty("org.apache.xml.security.test.throw.exceptions");
    }
}
