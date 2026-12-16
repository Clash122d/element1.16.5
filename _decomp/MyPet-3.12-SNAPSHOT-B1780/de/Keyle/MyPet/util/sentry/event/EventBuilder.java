// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry.event;

import de.Keyle.MyPet.api.util.logger.slf4j.LoggerFactory;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import de.Keyle.MyPet.util.sentry.time.SystemClock;
import java.net.InetAddress;
import java.util.concurrent.Callable;
import de.Keyle.MyPet.util.sentry.time.Clock;
import java.util.concurrent.atomic.AtomicBoolean;
import de.Keyle.MyPet.api.util.logger.slf4j.Logger;
import java.util.concurrent.TimeUnit;
import java.util.Collection;
import java.util.ArrayList;
import de.Keyle.MyPet.util.sentry.event.interfaces.SentryStackTraceElement;
import java.util.Iterator;
import de.Keyle.MyPet.util.sentry.event.interfaces.SentryInterface;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Collections;
import java.util.Date;
import java.util.zip.Checksum;
import java.util.zip.CRC32;
import java.nio.charset.StandardCharsets;
import java.util.HashSet;
import java.util.UUID;
import java.util.Set;

public class EventBuilder
{
    public static final String DEFAULT_PLATFORM = "java";
    public static final String DEFAULT_HOSTNAME = "unavailable";
    public static final long HOSTNAME_CACHE_DURATION;
    static final HostnameCache HOSTNAME_CACHE;
    private final Event event;
    private boolean alreadyBuilt;
    private Set<String> sdkIntegrations;
    
    public EventBuilder() {
        this(UUID.randomUUID());
    }
    
    public EventBuilder(final UUID eventId) {
        this.alreadyBuilt = false;
        this.sdkIntegrations = new HashSet<String>();
        this.event = new Event(eventId);
    }
    
    private static String calculateChecksum(final String string) {
        final byte[] bytes = string.getBytes(StandardCharsets.UTF_8);
        final Checksum checksum = new CRC32();
        checksum.update(bytes, 0, bytes.length);
        return Long.toHexString(checksum.getValue()).toUpperCase();
    }
    
    private void autoSetMissingValues() {
        if (this.event.getTimestamp() == null) {
            this.event.setTimestamp(new Date());
        }
        if (this.event.getPlatform() == null) {
            this.event.setPlatform("java");
        }
        if (this.event.getSdk() == null) {
            this.event.setSdk(new Sdk("sentry-java", "1.7.30-7a445", this.sdkIntegrations));
        }
        if (this.event.getServerName() == null) {
            this.event.setServerName(EventBuilder.HOSTNAME_CACHE.getHostname());
        }
    }
    
    private void makeImmutable() {
        this.event.setTags(Collections.unmodifiableMap((Map<? extends String, ? extends String>)this.event.getTags()));
        this.event.setBreadcrumbs(Collections.unmodifiableList((List<? extends Breadcrumb>)this.event.getBreadcrumbs()));
        final Map<String, Map<String, Object>> tempContexts = new HashMap<String, Map<String, Object>>();
        for (final Map.Entry<String, Map<String, Object>> contextEntry : this.event.getContexts().entrySet()) {
            tempContexts.put(contextEntry.getKey(), Collections.unmodifiableMap((Map<? extends String, ?>)contextEntry.getValue()));
        }
        this.event.setContexts(Collections.unmodifiableMap((Map<? extends String, ? extends Map<String, Object>>)tempContexts));
        this.event.setExtra(Collections.unmodifiableMap((Map<? extends String, ?>)this.event.getExtra()));
        this.event.setSentryInterfaces(Collections.unmodifiableMap((Map<? extends String, ? extends SentryInterface>)this.event.getSentryInterfaces()));
    }
    
    public EventBuilder withMessage(final String message) {
        this.event.setMessage(message);
        return this;
    }
    
    public EventBuilder withTimestamp(final Date timestamp) {
        this.event.setTimestamp(timestamp);
        return this;
    }
    
    public EventBuilder withLevel(final Event.Level level) {
        this.event.setLevel(level);
        return this;
    }
    
    public EventBuilder withRelease(final String release) {
        this.event.setRelease(release);
        return this;
    }
    
    public EventBuilder withDist(final String dist) {
        this.event.setDist(dist);
        return this;
    }
    
    public EventBuilder withEnvironment(final String environment) {
        this.event.setEnvironment(environment);
        return this;
    }
    
    public EventBuilder withLogger(final String logger) {
        this.event.setLogger(logger);
        return this;
    }
    
    public EventBuilder withPlatform(final String platform) {
        this.event.setPlatform(platform);
        return this;
    }
    
    public EventBuilder withSdkIntegration(final String integration) {
        this.sdkIntegrations.add(integration);
        return this;
    }
    
    @Deprecated
    public EventBuilder withCulprit(final SentryStackTraceElement frame) {
        return this.withCulprit(this.buildCulpritString(frame.getModule(), frame.getFunction(), frame.getFileName(), frame.getLineno()));
    }
    
    @Deprecated
    public EventBuilder withCulprit(final StackTraceElement frame) {
        return this.withCulprit(this.buildCulpritString(frame.getClassName(), frame.getMethodName(), frame.getFileName(), frame.getLineNumber()));
    }
    
    private String buildCulpritString(final String className, final String methodName, final String fileName, final int lineNumber) {
        final StringBuilder sb = new StringBuilder();
        sb.append(className).append(".").append(methodName);
        if (fileName != null && !fileName.isEmpty()) {
            sb.append("(").append(fileName);
            if (lineNumber >= 0) {
                sb.append(":").append(lineNumber);
            }
            sb.append(")");
        }
        return sb.toString();
    }
    
    @Deprecated
    public EventBuilder withCulprit(final String culprit) {
        this.event.setCulprit(culprit);
        return this;
    }
    
    public EventBuilder withTransaction(final String transaction) {
        this.event.setTransaction(transaction);
        return this;
    }
    
    public EventBuilder withTag(final String tagKey, final String tagValue) {
        this.event.getTags().put(tagKey, tagValue);
        return this;
    }
    
    public EventBuilder withBreadcrumbs(final List<Breadcrumb> breadcrumbs) {
        this.event.setBreadcrumbs(breadcrumbs);
        return this;
    }
    
    public EventBuilder withContexts(final Map<String, Map<String, Object>> contexts) {
        this.event.setContexts(contexts);
        return this;
    }
    
    public EventBuilder withServerName(final String serverName) {
        this.event.setServerName(serverName);
        return this;
    }
    
    public EventBuilder withExtra(final String extraName, final Object extraValue) {
        this.event.getExtra().put(extraName, extraValue);
        return this;
    }
    
    public EventBuilder withFingerprint(final String... fingerprint) {
        final List<String> list = new ArrayList<String>(fingerprint.length);
        Collections.addAll(list, fingerprint);
        this.event.setFingerprint(list);
        return this;
    }
    
    public EventBuilder withFingerprint(final List<String> fingerprint) {
        this.event.setFingerprint(fingerprint);
        return this;
    }
    
    public EventBuilder withChecksumFor(final String contentToChecksum) {
        return this.withChecksum(calculateChecksum(contentToChecksum));
    }
    
    public EventBuilder withChecksum(final String checksum) {
        this.event.setChecksum(checksum);
        return this;
    }
    
    public EventBuilder withSentryInterface(final SentryInterface sentryInterface) {
        return this.withSentryInterface(sentryInterface, true);
    }
    
    public EventBuilder withSentryInterface(final SentryInterface sentryInterface, final boolean replace) {
        if (replace || !this.event.getSentryInterfaces().containsKey(sentryInterface.getInterfaceName())) {
            this.event.getSentryInterfaces().put(sentryInterface.getInterfaceName(), sentryInterface);
        }
        return this;
    }
    
    public synchronized Event build() {
        if (this.alreadyBuilt) {
            throw new IllegalStateException("A message can't be built twice");
        }
        this.autoSetMissingValues();
        this.makeImmutable();
        this.alreadyBuilt = true;
        return this.event;
    }
    
    public Event getEvent() {
        return this.event;
    }
    
    @Override
    public String toString() {
        return "EventBuilder{event=" + this.event + ", alreadyBuilt=" + this.alreadyBuilt + '}';
    }
    
    static {
        HOSTNAME_CACHE_DURATION = TimeUnit.HOURS.toMillis(5L);
        HOSTNAME_CACHE = new HostnameCache(EventBuilder.HOSTNAME_CACHE_DURATION);
    }
    
    static final class HostnameCache
    {
        static final long GET_HOSTNAME_TIMEOUT;
        private static final Logger logger;
        final long cacheDuration;
        volatile String hostname;
        volatile long expirationTimestamp;
        private AtomicBoolean updateRunning;
        private final Clock clock;
        private final Callable<InetAddress> getLocalhost;
        
        private HostnameCache(final long cacheDuration) {
            this(cacheDuration, new SystemClock(), new Callable<InetAddress>() {
                @Override
                public InetAddress call() throws Exception {
                    return InetAddress.getLocalHost();
                }
            });
        }
        
        HostnameCache(final long cacheDuration, final Clock clock, final Callable<InetAddress> getLocalhost) {
            this.hostname = "unavailable";
            this.updateRunning = new AtomicBoolean(false);
            this.cacheDuration = cacheDuration;
            this.clock = clock;
            this.getLocalhost = getLocalhost;
        }
        
        String getHostname() {
            if (this.expirationTimestamp < this.clock.millis() && this.updateRunning.compareAndSet(false, true)) {
                this.updateCache();
            }
            return this.hostname;
        }
        
        void updateCache() {
            final Callable<Void> hostRetriever = new Callable<Void>() {
                @Override
                public Void call() throws Exception {
                    try {
                        HostnameCache.this.hostname = HostnameCache.this.getLocalhost.call().getCanonicalHostName();
                        HostnameCache.this.expirationTimestamp = HostnameCache.this.clock.millis() + HostnameCache.this.cacheDuration;
                    }
                    finally {
                        HostnameCache.this.updateRunning.set(false);
                    }
                    return null;
                }
            };
            try {
                HostnameCache.logger.debug("Updating the hostname cache");
                final FutureTask<Void> futureTask = new FutureTask<Void>(hostRetriever);
                new Thread(futureTask).start();
                futureTask.get(HostnameCache.GET_HOSTNAME_TIMEOUT, TimeUnit.MILLISECONDS);
            }
            catch (final InterruptedException e) {
                Thread.currentThread().interrupt();
                this.handleCacheUpdateFailure(e);
            }
            catch (final ExecutionException | TimeoutException | RuntimeException e2) {
                this.handleCacheUpdateFailure(e2);
            }
        }
        
        private void handleCacheUpdateFailure(final Exception failure) {
            this.expirationTimestamp = this.clock.millis() + TimeUnit.SECONDS.toMillis(1L);
            HostnameCache.logger.debug("Localhost hostname lookup failed, keeping the value '{}'. If this persists it may mean your DNS is incorrectly configured and you may want to hardcode your server name: https://docs.sentry.io/clients/java/config/", this.hostname, failure);
        }
        
        void reset(final long newExpirationTimestamp) {
            this.hostname = "unavailable";
            this.expirationTimestamp = newExpirationTimestamp;
        }
        
        static {
            GET_HOSTNAME_TIMEOUT = TimeUnit.SECONDS.toMillis(1L);
            logger = LoggerFactory.getLogger(HostnameCache.class);
        }
    }
}
