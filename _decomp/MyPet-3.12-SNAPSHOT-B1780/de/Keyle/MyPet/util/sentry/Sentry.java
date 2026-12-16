// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry;

import de.Keyle.MyPet.api.util.logger.slf4j.LoggerFactory;
import de.Keyle.MyPet.util.sentry.event.User;
import de.Keyle.MyPet.util.sentry.event.Breadcrumb;
import de.Keyle.MyPet.util.sentry.event.EventBuilder;
import de.Keyle.MyPet.util.sentry.event.Event;
import de.Keyle.MyPet.util.sentry.context.Context;
import de.Keyle.MyPet.util.sentry.config.Lookup;
import de.Keyle.MyPet.util.sentry.util.Nullable;
import de.Keyle.MyPet.util.sentry.config.ResourceLoader;
import de.Keyle.MyPet.api.util.logger.slf4j.Logger;

public final class Sentry
{
    private static final Logger logger;
    private static final Object STORED_CLIENT_ACCESS;
    private static SentryClient storedClient;
    @Deprecated
    private static ResourceLoader resourceLoader;
    
    private Sentry() {
    }
    
    public static SentryClient init() {
        return init((String)null);
    }
    
    public static SentryClient init(@Nullable final SentryClientFactory sentryClientFactory) {
        return init(SentryOptions.from(Lookup.getDefault(), null, sentryClientFactory));
    }
    
    public static SentryClient init(@Nullable final String dsn) {
        return init(SentryOptions.defaults(dsn));
    }
    
    public static SentryClient init(@Nullable final String dsn, @Nullable final SentryClientFactory sentryClientFactory) {
        final SentryOptions options = SentryOptions.defaults(dsn);
        options.setSentryClientFactory(sentryClientFactory);
        return init(options);
    }
    
    public static SentryClient init(final SentryOptions sentryOptions) {
        Sentry.resourceLoader = sentryOptions.getResourceLoader();
        final SentryClient client = sentryOptions.getSentryClientFactory().createClient(sentryOptions.getDsn());
        setStoredClient(client);
        return client;
    }
    
    public static boolean isInitialized() {
        return Sentry.storedClient != null;
    }
    
    public static SentryClient getStoredClient() {
        synchronized (Sentry.STORED_CLIENT_ACCESS) {
            if (isInitialized()) {
                return Sentry.storedClient;
            }
            init(SentryOptions.defaults());
        }
        return Sentry.storedClient;
    }
    
    @Deprecated
    public static ResourceLoader getResourceLoader() {
        return Sentry.resourceLoader;
    }
    
    public static Context getContext() {
        return getStoredClient().getContext();
    }
    
    public static void clearContext() {
        getStoredClient().clearContext();
    }
    
    public static void setStoredClient(final SentryClient client) {
        synchronized (Sentry.STORED_CLIENT_ACCESS) {
            if (isInitialized()) {
                Sentry.logger.warn("Overwriting statically stored SentryClient instance {} with {}.", Sentry.storedClient, client);
            }
            Sentry.storedClient = client;
        }
    }
    
    public static void capture(final Event event) {
        getStoredClient().sendEvent(event);
    }
    
    public static void capture(final Throwable throwable) {
        getStoredClient().sendException(throwable);
    }
    
    public static void capture(final String message) {
        getStoredClient().sendMessage(message);
    }
    
    public static void capture(final EventBuilder eventBuilder) {
        getStoredClient().sendEvent(eventBuilder);
    }
    
    @Deprecated
    public static void record(final Breadcrumb breadcrumb) {
        getStoredClient().getContext().recordBreadcrumb(breadcrumb);
    }
    
    @Deprecated
    public static void setUser(final User user) {
        getStoredClient().getContext().setUser(user);
    }
    
    public static void close() {
        synchronized (Sentry.STORED_CLIENT_ACCESS) {
            if (!isInitialized()) {
                return;
            }
            Sentry.storedClient.closeConnection();
            Sentry.storedClient = null;
        }
    }
    
    static {
        logger = LoggerFactory.getLogger(Sentry.class);
        STORED_CLIENT_ACCESS = new Object();
        Sentry.storedClient = null;
    }
}
