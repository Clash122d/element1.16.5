// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal.log;

import java.net.URISyntaxException;
import java.net.URL;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import java.io.Serializable;

public class UrlMessageBundle_$logger implements UrlMessageBundle, Serializable
{
    private static final long serialVersionUID = 1L;
    private static final String FQCN;
    protected final Logger log;
    private static final Locale LOCALE;
    
    public UrlMessageBundle_$logger(final Logger log) {
        this.log = log;
    }
    
    protected Locale getLoggingLocale() {
        return UrlMessageBundle_$logger.LOCALE;
    }
    
    @Override
    public final void logMalformedUrl(final URL jarUrl, final URISyntaxException e) {
        this.log.logf(UrlMessageBundle_$logger.FQCN, Logger.Level.WARN, e, this.logMalformedUrl$str(), jarUrl);
    }
    
    protected String logMalformedUrl$str() {
        return "HHH10000001: Malformed URL: %s";
    }
    
    @Override
    public final void logUnableToFindFileByUrl(final URL url, final Exception e) {
        this.log.logf(UrlMessageBundle_$logger.FQCN, Logger.Level.WARN, e, this.logUnableToFindFileByUrl$str(), url);
    }
    
    protected String logUnableToFindFileByUrl$str() {
        return "HHH10000002: File or directory named by URL [%s] could not be found.  URL will be ignored";
    }
    
    @Override
    public final void logFileDoesNotExist(final URL url) {
        this.log.logf(UrlMessageBundle_$logger.FQCN, Logger.Level.WARN, null, this.logFileDoesNotExist$str(), url);
    }
    
    protected String logFileDoesNotExist$str() {
        return "HHH10000003: File or directory named by URL [%s] did not exist.  URL will be ignored";
    }
    
    @Override
    public final void logFileIsNotDirectory(final URL url) {
        this.log.logf(UrlMessageBundle_$logger.FQCN, Logger.Level.WARN, null, this.logFileIsNotDirectory$str(), url);
    }
    
    protected String logFileIsNotDirectory$str() {
        return "HHH10000004: Expecting resource named by URL [%s] to be a directory, but it was not.  URL will be ignored";
    }
    
    protected String fileDoesNotExist$str() {
        return "HHH10000005: File [%s] referenced by given URL [%s] does not exist";
    }
    
    @Override
    public final String fileDoesNotExist(final String filePart, final URL url) {
        return String.format(this.getLoggingLocale(), this.fileDoesNotExist$str(), filePart, url);
    }
    
    static {
        FQCN = UrlMessageBundle_$logger.class.getName();
        LOCALE = Locale.ROOT;
    }
}
