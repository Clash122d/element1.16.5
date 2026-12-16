// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry;

import de.Keyle.MyPet.api.util.logger.slf4j.LoggerFactory;
import de.Keyle.MyPet.util.sentry.connection.EventSendCallback;
import de.Keyle.MyPet.util.sentry.context.Context;
import java.io.IOException;
import java.util.Collections;
import de.Keyle.MyPet.util.sentry.event.interfaces.SentryInterface;
import de.Keyle.MyPet.util.sentry.event.interfaces.ExceptionInterface;
import de.Keyle.MyPet.util.sentry.util.Util;
import de.Keyle.MyPet.util.sentry.connection.TooManyRequestsException;
import de.Keyle.MyPet.util.sentry.connection.LockedDownException;
import de.Keyle.MyPet.util.sentry.event.Event;
import java.util.Iterator;
import de.Keyle.MyPet.util.sentry.event.EventBuilder;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.HashSet;
import java.util.HashMap;
import de.Keyle.MyPet.util.sentry.context.ContextManager;
import de.Keyle.MyPet.util.sentry.event.helper.EventBuilderHelper;
import java.util.List;
import de.Keyle.MyPet.util.sentry.connection.Connection;
import de.Keyle.MyPet.util.sentry.event.helper.ShouldSendEventCallback;
import java.util.Set;
import java.util.Map;
import de.Keyle.MyPet.api.util.logger.slf4j.Logger;

public class SentryClient
{
    private static final Logger logger;
    private static final Logger lockdownLogger;
    protected String release;
    protected String dist;
    protected String environment;
    protected String serverName;
    protected Map<String, String> tags;
    protected Set<String> mdcTags;
    protected Map<String, Object> extra;
    private final Set<ShouldSendEventCallback> shouldSendEventCallbacks;
    private final Connection connection;
    private final List<EventBuilderHelper> builderHelpers;
    private final ContextManager contextManager;
    private SentryUncaughtExceptionHandler uncaughtExceptionHandler;
    
    public SentryClient(final Connection connection, final ContextManager contextManager) {
        this.tags = new HashMap<String, String>();
        this.mdcTags = new HashSet<String>();
        this.extra = new HashMap<String, Object>();
        this.shouldSendEventCallbacks = new HashSet<ShouldSendEventCallback>();
        this.builderHelpers = new CopyOnWriteArrayList<EventBuilderHelper>();
        this.connection = connection;
        this.contextManager = contextManager;
    }
    
    public void runBuilderHelpers(final EventBuilder eventBuilder) {
        for (final EventBuilderHelper builderHelper : this.builderHelpers) {
            builderHelper.helpBuildingEvent(eventBuilder);
        }
    }
    
    public void sendEvent(final Event event) {
        if (event == null) {
            return;
        }
        for (final ShouldSendEventCallback shouldSendEventCallback : this.shouldSendEventCallbacks) {
            if (!shouldSendEventCallback.shouldSend(event)) {
                SentryClient.logger.trace("Not sending Event because of ShouldSendEventCallback: {}", shouldSendEventCallback);
                return;
            }
        }
        try {
            this.connection.send(event);
        }
        catch (final LockedDownException | TooManyRequestsException e) {
            SentryClient.logger.debug("Dropping an Event due to lockdown: " + event);
        }
        catch (final RuntimeException e) {
            SentryClient.logger.error("An exception occurred while sending the event to Sentry.", e);
        }
        finally {
            this.getContext().setLastEventId(event.getId());
        }
    }
    
    public void sendEvent(final EventBuilder eventBuilder) {
        if (eventBuilder == null) {
            return;
        }
        final Event event = this.buildEvent(eventBuilder);
        this.sendEvent(event);
    }
    
    Event buildEvent(final EventBuilder eventBuilder) {
        final Event workingEvent = eventBuilder.getEvent();
        if (!Util.isNullOrEmpty(this.release) && workingEvent.getRelease() == null) {
            eventBuilder.withRelease(this.release.trim());
            if (!Util.isNullOrEmpty(this.dist)) {
                eventBuilder.withDist(this.dist.trim());
            }
        }
        if (!Util.isNullOrEmpty(this.environment) && workingEvent.getEnvironment() == null) {
            eventBuilder.withEnvironment(this.environment.trim());
        }
        if (!Util.isNullOrEmpty(this.serverName) && workingEvent.getServerName() == null) {
            eventBuilder.withServerName(this.serverName.trim());
        }
        for (final Map.Entry<String, String> tagEntry : this.tags.entrySet()) {
            final Map<String, String> workingTags = workingEvent.getTags();
            final String currentValue = workingTags.put(tagEntry.getKey(), tagEntry.getValue());
            if (currentValue != null) {
                workingTags.put(tagEntry.getKey(), currentValue);
            }
        }
        for (final Map.Entry<String, Object> extraEntry : this.extra.entrySet()) {
            final Map<String, Object> workingExtra = workingEvent.getExtra();
            final Object currentValue2 = workingExtra.put(extraEntry.getKey(), extraEntry.getValue());
            if (currentValue2 != null) {
                workingExtra.put(extraEntry.getKey(), currentValue2);
            }
        }
        this.runBuilderHelpers(eventBuilder);
        return eventBuilder.build();
    }
    
    public void sendMessage(final String message) {
        if (message == null) {
            return;
        }
        final EventBuilder eventBuilder = new EventBuilder().withMessage(message).withLevel(Event.Level.INFO);
        this.sendEvent(eventBuilder);
    }
    
    public void sendException(final Throwable throwable) {
        if (throwable == null) {
            return;
        }
        final EventBuilder eventBuilder = new EventBuilder().withMessage(throwable.getMessage()).withLevel(Event.Level.ERROR).withSentryInterface(new ExceptionInterface(throwable));
        this.sendEvent(eventBuilder);
    }
    
    public void removeBuilderHelper(final EventBuilderHelper builderHelper) {
        SentryClient.logger.debug("Removing '{}' from the list of builder helpers.", builderHelper);
        this.builderHelpers.remove(builderHelper);
    }
    
    public void addBuilderHelper(final EventBuilderHelper builderHelper) {
        SentryClient.logger.debug("Adding '{}' to the list of builder helpers.", builderHelper);
        this.builderHelpers.add(builderHelper);
    }
    
    public List<EventBuilderHelper> getBuilderHelpers() {
        return Collections.unmodifiableList((List<? extends EventBuilderHelper>)this.builderHelpers);
    }
    
    public void closeConnection() {
        if (this.uncaughtExceptionHandler != null) {
            this.uncaughtExceptionHandler.disable();
        }
        try {
            this.connection.close();
        }
        catch (final IOException e) {
            throw new RuntimeException("Couldn't close the Sentry connection", e);
        }
    }
    
    public void clearContext() {
        this.contextManager.clear();
    }
    
    public Context getContext() {
        return this.contextManager.getContext();
    }
    
    public String getRelease() {
        return this.release;
    }
    
    public String getDist() {
        return this.dist;
    }
    
    public String getEnvironment() {
        return this.environment;
    }
    
    public String getServerName() {
        return this.serverName;
    }
    
    public Map<String, String> getTags() {
        return Collections.unmodifiableMap((Map<? extends String, ? extends String>)this.tags);
    }
    
    public Set<String> getMdcTags() {
        return Collections.unmodifiableSet((Set<? extends String>)this.mdcTags);
    }
    
    public Map<String, Object> getExtra() {
        return this.extra;
    }
    
    public void setRelease(final String release) {
        this.release = release;
    }
    
    public void setDist(final String dist) {
        this.dist = dist;
    }
    
    public void setEnvironment(final String environment) {
        this.environment = environment;
    }
    
    public void setServerName(final String serverName) {
        this.serverName = serverName;
    }
    
    public void addTag(final String name, final String value) {
        this.tags.put(name, value);
    }
    
    public void setTags(final Map<String, String> tags) {
        if (tags == null) {
            this.tags = new HashMap<String, String>();
        }
        else {
            this.tags = tags;
        }
    }
    
    @Deprecated
    public void setExtraTags(final Set<String> extraTags) {
        this.setMdcTags(extraTags);
    }
    
    public void setMdcTags(final Set<String> mdcTags) {
        if (mdcTags == null) {
            this.mdcTags = new HashSet<String>();
        }
        else {
            this.mdcTags = mdcTags;
        }
    }
    
    @Deprecated
    public void addExtraTag(final String extraName) {
        this.addMdcTag(extraName);
    }
    
    public void addMdcTag(final String tagName) {
        this.mdcTags.add(tagName);
    }
    
    public void addExtra(final String name, final Object value) {
        this.extra.put(name, value);
    }
    
    public void setExtra(final Map<String, Object> extra) {
        if (extra == null) {
            this.extra = new HashMap<String, Object>();
        }
        else {
            this.extra = extra;
        }
    }
    
    public void addEventSendCallback(final EventSendCallback eventSendCallback) {
        this.connection.addEventSendCallback(eventSendCallback);
    }
    
    public void addShouldSendEventCallback(final ShouldSendEventCallback shouldSendEventCallback) {
        this.shouldSendEventCallbacks.add(shouldSendEventCallback);
    }
    
    Connection getConnection() {
        return this.connection;
    }
    
    protected void setupUncaughtExceptionHandler() {
        this.uncaughtExceptionHandler = SentryUncaughtExceptionHandler.setup();
    }
    
    @Override
    public String toString() {
        return "SentryClient{release='" + this.release + '\'' + ", dist='" + this.dist + '\'' + ", environment='" + this.environment + '\'' + ", serverName='" + this.serverName + '\'' + ", tags=" + this.tags + ", mdcTags=" + this.mdcTags + ", extra=" + this.extra + ", connection=" + this.connection + ", builderHelpers=" + this.builderHelpers + ", contextManager=" + this.contextManager + ", uncaughtExceptionHandler=" + this.uncaughtExceptionHandler + '}';
    }
    
    static {
        logger = LoggerFactory.getLogger(SentryClient.class);
        lockdownLogger = LoggerFactory.getLogger(SentryClient.class.getName() + ".lockdown");
    }
}
