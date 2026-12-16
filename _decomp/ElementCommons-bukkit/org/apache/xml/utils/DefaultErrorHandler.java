// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.utils;

import org.apache.xml.res.XMLMessages;
import javax.xml.transform.SourceLocator;
import javax.xml.transform.TransformerException;
import org.xml.sax.SAXException;
import org.xml.sax.SAXParseException;
import java.io.OutputStream;
import java.io.PrintStream;
import java.io.PrintWriter;
import javax.xml.transform.ErrorListener;
import org.xml.sax.ErrorHandler;

public class DefaultErrorHandler implements ErrorHandler, ErrorListener
{
    PrintWriter m_pw;
    boolean m_throwExceptionOnError;
    
    public DefaultErrorHandler(final PrintWriter pw) {
        this.m_throwExceptionOnError = true;
        this.m_pw = pw;
    }
    
    public DefaultErrorHandler(final PrintStream pw) {
        this.m_throwExceptionOnError = true;
        this.m_pw = new PrintWriter(pw, true);
    }
    
    public DefaultErrorHandler() {
        this(true);
    }
    
    public DefaultErrorHandler(final boolean throwExceptionOnError) {
        this.m_throwExceptionOnError = true;
        this.m_throwExceptionOnError = throwExceptionOnError;
    }
    
    public PrintWriter getErrorWriter() {
        if (this.m_pw == null) {
            this.m_pw = new PrintWriter(System.err, true);
        }
        return this.m_pw;
    }
    
    public void warning(final SAXParseException exception) throws SAXException {
        final PrintWriter pw = this.getErrorWriter();
        printLocation(pw, exception);
        pw.println("Parser warning: " + exception.getMessage());
    }
    
    public void error(final SAXParseException exception) throws SAXException {
        throw exception;
    }
    
    public void fatalError(final SAXParseException exception) throws SAXException {
        throw exception;
    }
    
    public void warning(final TransformerException exception) throws TransformerException {
        final PrintWriter pw = this.getErrorWriter();
        printLocation(pw, exception);
        pw.println(exception.getMessage());
    }
    
    public void error(final TransformerException exception) throws TransformerException {
        if (this.m_throwExceptionOnError) {
            throw exception;
        }
        final PrintWriter pw = this.getErrorWriter();
        printLocation(pw, exception);
        pw.println(exception.getMessage());
    }
    
    public void fatalError(final TransformerException exception) throws TransformerException {
        if (this.m_throwExceptionOnError) {
            throw exception;
        }
        final PrintWriter pw = this.getErrorWriter();
        printLocation(pw, exception);
        pw.println(exception.getMessage());
    }
    
    public static void ensureLocationSet(final TransformerException exception) {
        SourceLocator locator = null;
        Throwable cause = exception;
        do {
            if (cause instanceof SAXParseException) {
                locator = new SAXSourceLocator((SAXParseException)cause);
            }
            else if (cause instanceof TransformerException) {
                final SourceLocator causeLocator = ((TransformerException)cause).getLocator();
                if (null != causeLocator) {
                    locator = causeLocator;
                }
            }
            if (cause instanceof TransformerException) {
                cause = ((TransformerException)cause).getCause();
            }
            else if (cause instanceof SAXException) {
                cause = ((SAXException)cause).getException();
            }
            else {
                cause = null;
            }
        } while (null != cause);
        exception.setLocator(locator);
    }
    
    public static void printLocation(final PrintStream pw, final TransformerException exception) {
        printLocation(new PrintWriter(pw), exception);
    }
    
    public static void printLocation(final PrintStream pw, final SAXParseException exception) {
        printLocation(new PrintWriter(pw), exception);
    }
    
    public static void printLocation(final PrintWriter pw, final Throwable exception) {
        SourceLocator locator = null;
        Throwable cause = exception;
        do {
            if (cause instanceof SAXParseException) {
                locator = new SAXSourceLocator((SAXParseException)cause);
            }
            else if (cause instanceof TransformerException) {
                final SourceLocator causeLocator = ((TransformerException)cause).getLocator();
                if (null != causeLocator) {
                    locator = causeLocator;
                }
            }
            if (cause instanceof TransformerException) {
                cause = ((TransformerException)cause).getCause();
            }
            else if (cause instanceof WrappedRuntimeException) {
                cause = ((WrappedRuntimeException)cause).getException();
            }
            else if (cause instanceof SAXException) {
                cause = ((SAXException)cause).getException();
            }
            else {
                cause = null;
            }
        } while (null != cause);
        if (null != locator) {
            final String id = (null != locator.getPublicId()) ? locator.getPublicId() : ((null != locator.getSystemId()) ? locator.getSystemId() : XMLMessages.createXMLMessage("ER_SYSTEMID_UNKNOWN", null));
            pw.print(id + "; " + XMLMessages.createXMLMessage("line", null) + locator.getLineNumber() + "; " + XMLMessages.createXMLMessage("column", null) + locator.getColumnNumber() + "; ");
        }
        else {
            pw.print("(" + XMLMessages.createXMLMessage("ER_LOCATION_UNKNOWN", null) + ")");
        }
    }
}
