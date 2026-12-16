// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry.jul;

import java.text.MessageFormat;
import java.util.Iterator;
import java.util.Map;
import de.Keyle.MyPet.api.util.logger.slf4j.MDC;
import de.Keyle.MyPet.util.sentry.event.interfaces.ExceptionInterface;
import de.Keyle.MyPet.util.sentry.event.interfaces.SentryInterface;
import de.Keyle.MyPet.util.sentry.event.interfaces.MessageInterface;
import java.util.Date;
import de.Keyle.MyPet.util.sentry.event.EventBuilder;
import de.Keyle.MyPet.util.sentry.Sentry;
import de.Keyle.MyPet.util.sentry.environment.SentryEnvironment;
import java.util.logging.LogRecord;
import java.util.logging.LogManager;
import java.util.ArrayList;
import java.util.List;
import de.Keyle.MyPet.util.sentry.event.Event;
import java.util.logging.Level;
import java.util.logging.Filter;
import java.util.logging.Handler;

public class SentryHandler extends Handler
{
    public static final String THREAD_ID = "Sentry-ThreadId";
    protected boolean printfStyle;
    
    public SentryHandler() {
        this.retrieveProperties();
        this.setFilter(new DropSentryFilter());
    }
    
    protected static Event.Level getLevel(final Level level) {
        if (level.intValue() >= Level.SEVERE.intValue()) {
            return Event.Level.ERROR;
        }
        if (level.intValue() >= Level.WARNING.intValue()) {
            return Event.Level.WARNING;
        }
        if (level.intValue() >= Level.INFO.intValue()) {
            return Event.Level.INFO;
        }
        if (level.intValue() >= Level.ALL.intValue()) {
            return Event.Level.DEBUG;
        }
        return null;
    }
    
    protected static List<String> formatMessageParameters(final Object[] parameters) {
        final List<String> formattedParameters = new ArrayList<String>(parameters.length);
        for (final Object parameter : parameters) {
            formattedParameters.add((parameter != null) ? parameter.toString() : null);
        }
        return formattedParameters;
    }
    
    protected void retrieveProperties() {
        final LogManager manager = LogManager.getLogManager();
        final String className = SentryHandler.class.getName();
        this.setPrintfStyle(Boolean.valueOf(manager.getProperty(className + ".printfStyle")));
        this.setLevel(this.parseLevelOrDefault(manager.getProperty(className + ".level")));
    }
    
    private Level parseLevelOrDefault(final String levelName) {
        try {
            return Level.parse(levelName.trim());
        }
        catch (final RuntimeException e) {
            return Level.WARNING;
        }
    }
    
    @Override
    public void publish(final LogRecord record) {
        if (!this.isLoggable(record) || SentryEnvironment.isManagingThread()) {
            return;
        }
        SentryEnvironment.startManagingThread();
        try {
            final EventBuilder eventBuilder = this.createEventBuilder(record);
            Sentry.capture(eventBuilder);
        }
        catch (final RuntimeException e) {
            this.reportError("An exception occurred while creating a new event in Sentry", e, 1);
        }
        finally {
            SentryEnvironment.stopManagingThread();
        }
    }
    
    protected EventBuilder createEventBuilder(final LogRecord record) {
        final EventBuilder eventBuilder = new EventBuilder().withSdkIntegration("java.util.logging").withLevel(getLevel(record.getLevel())).withTimestamp(new Date(record.getMillis())).withLogger(record.getLoggerName());
        String message = record.getMessage();
        if (record.getResourceBundle() != null && record.getResourceBundle().containsKey(record.getMessage())) {
            message = record.getResourceBundle().getString(record.getMessage());
        }
        String topLevelMessage = message;
        if (record.getParameters() == null) {
            eventBuilder.withSentryInterface(new MessageInterface(message));
        }
        else {
            final List<String> parameters = formatMessageParameters(record.getParameters());
            String formatted;
            try {
                formatted = (topLevelMessage = this.formatMessage(message, record.getParameters()));
            }
            catch (final RuntimeException e) {
                formatted = null;
            }
            eventBuilder.withSentryInterface(new MessageInterface(message, parameters, formatted));
        }
        eventBuilder.withMessage(topLevelMessage);
        final Throwable throwable = record.getThrown();
        if (throwable != null) {
            eventBuilder.withSentryInterface(new ExceptionInterface(throwable));
        }
        final Map<String, String> mdc = MDC.getMDCAdapter().getCopyOfContextMap();
        if (mdc != null) {
            for (final Map.Entry<String, String> mdcEntry : mdc.entrySet()) {
                if (Sentry.getStoredClient().getMdcTags().contains(mdcEntry.getKey())) {
                    eventBuilder.withTag(mdcEntry.getKey(), mdcEntry.getValue());
                }
                else {
                    eventBuilder.withExtra(mdcEntry.getKey(), mdcEntry.getValue());
                }
            }
        }
        eventBuilder.withExtra("Sentry-ThreadId", record.getThreadID());
        return eventBuilder;
    }
    
    protected String formatMessage(final String message, final Object[] parameters) {
        String formatted;
        if (this.printfStyle) {
            formatted = String.format(message, parameters);
        }
        else {
            formatted = MessageFormat.format(message, parameters);
        }
        return formatted;
    }
    
    @Override
    public void flush() {
    }
    
    @Override
    public void close() throws SecurityException {
        SentryEnvironment.startManagingThread();
        try {
            Sentry.close();
        }
        catch (final RuntimeException e) {
            this.reportError("An exception occurred while closing the Sentry connection", e, 3);
        }
        finally {
            SentryEnvironment.stopManagingThread();
        }
    }
    
    public void setPrintfStyle(final boolean printfStyle) {
        this.printfStyle = printfStyle;
    }
    
    private class DropSentryFilter implements Filter
    {
        @Override
        public boolean isLoggable(final LogRecord record) {
            final String loggerName = record.getLoggerName();
            return loggerName == null || !loggerName.startsWith("de.Keyle.MyPet.util.sentry");
        }
    }
}
