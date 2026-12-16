// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry.event;

import de.Keyle.MyPet.api.util.logger.slf4j.LoggerFactory;
import java.util.Iterator;
import java.io.ObjectOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.ArrayList;
import java.util.HashMap;
import de.Keyle.MyPet.util.sentry.event.interfaces.SentryInterface;
import java.util.List;
import java.util.Map;
import java.util.Date;
import java.util.UUID;
import de.Keyle.MyPet.api.util.logger.slf4j.Logger;
import java.io.Serializable;

public class Event implements Serializable
{
    private static final Logger _logger;
    private final UUID id;
    private String message;
    private Date timestamp;
    private Level level;
    private String logger;
    private String platform;
    private Sdk sdk;
    private String culprit;
    private String transaction;
    private Map<String, String> tags;
    private List<Breadcrumb> breadcrumbs;
    private Map<String, Map<String, Object>> contexts;
    private String release;
    private String dist;
    private String environment;
    private String serverName;
    private transient Map<String, Object> extra;
    private List<String> fingerprint;
    private String checksum;
    private Map<String, SentryInterface> sentryInterfaces;
    
    Event(final UUID id) {
        this.tags = new HashMap<String, String>();
        this.breadcrumbs = new ArrayList<Breadcrumb>();
        this.contexts = new HashMap<String, Map<String, Object>>();
        this.extra = new HashMap<String, Object>();
        this.sentryInterfaces = new HashMap<String, SentryInterface>();
        if (id == null) {
            throw new IllegalArgumentException("The id can't be null");
        }
        this.id = id;
    }
    
    public UUID getId() {
        return this.id;
    }
    
    public String getMessage() {
        return this.message;
    }
    
    void setMessage(final String message) {
        this.message = message;
    }
    
    public Date getTimestamp() {
        return (this.timestamp != null) ? ((Date)this.timestamp.clone()) : null;
    }
    
    void setTimestamp(final Date timestamp) {
        this.timestamp = timestamp;
    }
    
    public Level getLevel() {
        return this.level;
    }
    
    void setLevel(final Level level) {
        this.level = level;
    }
    
    public String getLogger() {
        return this.logger;
    }
    
    void setLogger(final String logger) {
        this.logger = logger;
    }
    
    public String getPlatform() {
        return this.platform;
    }
    
    void setPlatform(final String platform) {
        this.platform = platform;
    }
    
    public Sdk getSdk() {
        return this.sdk;
    }
    
    public void setSdk(final Sdk sdk) {
        this.sdk = sdk;
    }
    
    public String getCulprit() {
        return this.culprit;
    }
    
    @Deprecated
    void setCulprit(final String culprit) {
        this.culprit = culprit;
    }
    
    public String getTransaction() {
        return this.transaction;
    }
    
    void setTransaction(final String transaction) {
        this.transaction = transaction;
    }
    
    public List<Breadcrumb> getBreadcrumbs() {
        return this.breadcrumbs;
    }
    
    void setBreadcrumbs(final List<Breadcrumb> breadcrumbs) {
        this.breadcrumbs = breadcrumbs;
    }
    
    public Map<String, Map<String, Object>> getContexts() {
        return this.contexts;
    }
    
    public void setContexts(final Map<String, Map<String, Object>> contexts) {
        this.contexts = contexts;
    }
    
    public Map<String, String> getTags() {
        return this.tags;
    }
    
    void setTags(final Map<String, String> tags) {
        this.tags = tags;
    }
    
    public String getServerName() {
        return this.serverName;
    }
    
    void setServerName(final String serverName) {
        this.serverName = serverName;
    }
    
    public String getRelease() {
        return this.release;
    }
    
    void setRelease(final String release) {
        this.release = release;
    }
    
    public String getDist() {
        return this.dist;
    }
    
    public void setDist(final String dist) {
        this.dist = dist;
    }
    
    public String getEnvironment() {
        return this.environment;
    }
    
    void setEnvironment(final String environment) {
        this.environment = environment;
    }
    
    public Map<String, Object> getExtra() {
        if (this.extra == null) {
            this.extra = new HashMap<String, Object>();
            Event._logger.warn("`extra` field was null, deserialization must not have been called, please check your ProGuard (or other obfuscation) configuration.");
        }
        return this.extra;
    }
    
    void setExtra(final Map<String, Object> extra) {
        this.extra = extra;
    }
    
    public List<String> getFingerprint() {
        return this.fingerprint;
    }
    
    public void setFingerprint(final List<String> fingerprint) {
        this.fingerprint = fingerprint;
    }
    
    public String getChecksum() {
        return this.checksum;
    }
    
    void setChecksum(final String checksum) {
        this.checksum = checksum;
    }
    
    public Map<String, SentryInterface> getSentryInterfaces() {
        return this.sentryInterfaces;
    }
    
    void setSentryInterfaces(final Map<String, SentryInterface> sentryInterfaces) {
        this.sentryInterfaces = sentryInterfaces;
    }
    
    private void readObject(final ObjectInputStream stream) throws IOException, ClassNotFoundException {
        stream.defaultReadObject();
        this.extra = (Map)stream.readObject();
    }
    
    private void writeObject(final ObjectOutputStream stream) throws IOException {
        stream.defaultWriteObject();
        stream.writeObject(convertToSerializable(this.extra));
    }
    
    private static HashMap<String, ? super Serializable> convertToSerializable(final Map<String, Object> objectMap) {
        final HashMap<String, ? super Serializable> serializableMap = new HashMap<String, Object>(objectMap.size());
        for (final Map.Entry<String, Object> objectEntry : objectMap.entrySet()) {
            if (objectEntry.getValue() == null) {
                serializableMap.put(objectEntry.getKey(), null);
            }
            else if (objectEntry.getValue() instanceof Serializable) {
                serializableMap.put(objectEntry.getKey(), objectEntry.getValue());
            }
            else {
                serializableMap.put(objectEntry.getKey(), objectEntry.getValue().toString());
            }
        }
        return serializableMap;
    }
    
    @Override
    public boolean equals(final Object o) {
        return this == o || (o != null && this.getClass() == o.getClass() && this.id.equals(((Event)o).id));
    }
    
    @Override
    public int hashCode() {
        return this.id.hashCode();
    }
    
    @Override
    public String toString() {
        return "Event{level=" + this.level + ", message='" + this.message + '\'' + ", logger='" + this.logger + '\'' + '}';
    }
    
    static {
        _logger = LoggerFactory.getLogger(Event.class);
    }
    
    public enum Level
    {
        FATAL, 
        ERROR, 
        WARNING, 
        INFO, 
        DEBUG;
    }
}
