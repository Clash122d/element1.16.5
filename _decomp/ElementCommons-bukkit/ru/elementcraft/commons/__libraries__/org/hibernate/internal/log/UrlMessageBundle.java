// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal.log;

import ru.elementcraft.commons.__libraries__.org.jboss.logging.annotations.Message;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.annotations.LogMessage;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.annotations.Cause;
import java.net.URISyntaxException;
import java.net.URL;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.annotations.ValidIdRange;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.annotations.MessageLogger;

@SubSystemLogging(name = "ru.elementcraft.commons.__libraries__.org.hibernate.orm.url", description = "Logging related to URL handling")
@MessageLogger(projectCode = "HHH")
@ValidIdRange(min = 10000001, max = 10001000)
public interface UrlMessageBundle
{
    public static final String LOGGER_NAME = "ru.elementcraft.commons.__libraries__.org.hibernate.orm.url";
    public static final Logger URL_LOGGER = Logger.getLogger("ru.elementcraft.commons.__libraries__.org.hibernate.orm.url");
    public static final UrlMessageBundle URL_MESSAGE_LOGGER = Logger.getMessageLogger(UrlMessageBundle.class, "ru.elementcraft.commons.__libraries__.org.hibernate.orm.url");
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Malformed URL: %s", id = 10000001)
    void logMalformedUrl(final URL p0, @Cause final URISyntaxException p1);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "File or directory named by URL [%s] could not be found.  URL will be ignored", id = 10000002)
    void logUnableToFindFileByUrl(final URL p0, @Cause final Exception p1);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "File or directory named by URL [%s] did not exist.  URL will be ignored", id = 10000003)
    void logFileDoesNotExist(final URL p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Expecting resource named by URL [%s] to be a directory, but it was not.  URL will be ignored", id = 10000004)
    void logFileIsNotDirectory(final URL p0);
    
    @Message(value = "File [%s] referenced by given URL [%s] does not exist", id = 10000005)
    String fileDoesNotExist(final String p0, final URL p1);
}
