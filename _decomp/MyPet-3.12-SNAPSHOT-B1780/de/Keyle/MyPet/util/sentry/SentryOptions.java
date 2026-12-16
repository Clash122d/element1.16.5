// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry;

import de.Keyle.MyPet.api.util.logger.slf4j.LoggerFactory;
import de.Keyle.MyPet.util.sentry.dsn.Dsn;
import de.Keyle.MyPet.util.sentry.util.Util;
import de.Keyle.MyPet.util.sentry.util.Objects;
import de.Keyle.MyPet.util.sentry.util.Nullable;
import de.Keyle.MyPet.util.sentry.config.ResourceLoader;
import de.Keyle.MyPet.util.sentry.config.Lookup;
import de.Keyle.MyPet.api.util.logger.slf4j.Logger;

public final class SentryOptions
{
    private static final Logger logger;
    private Lookup lookup;
    private SentryClientFactory sentryClientFactory;
    private String dsn;
    @Deprecated
    private ResourceLoader resourceLoader;
    
    public SentryOptions(final Lookup lookup, @Nullable final String dsn, @Nullable final SentryClientFactory sentryClientFactory) {
        this.lookup = Objects.requireNonNull(lookup, "lookup");
        this.dsn = resolveDsn(lookup, dsn);
        this.sentryClientFactory = ((sentryClientFactory == null) ? SentryClientFactory.instantiateFrom(this.lookup, this.dsn) : sentryClientFactory);
        this.resourceLoader = null;
        if (this.sentryClientFactory == null) {
            SentryOptions.logger.error("Failed to find a Sentry client factory in the provided configuration. Will continue with a dummy implementation that will send no data.");
            this.sentryClientFactory = new InvalidSentryClientFactory();
        }
    }
    
    public static SentryOptions from(final Lookup lookup) {
        return from(lookup, null, null);
    }
    
    public static SentryOptions from(final Lookup lookup, @Nullable final String dsn) {
        return from(lookup, dsn, null);
    }
    
    public static SentryOptions from(final Lookup lookup, @Nullable final String dsn, @Nullable final SentryClientFactory factory) {
        return new SentryOptions(lookup, dsn, factory);
    }
    
    public static SentryOptions defaults() {
        return defaults(null);
    }
    
    public static SentryOptions defaults(@Nullable final String dsn) {
        return from(Lookup.getDefault(), dsn, null);
    }
    
    public SentryClientFactory getSentryClientFactory() {
        return this.sentryClientFactory;
    }
    
    public void setSentryClientFactory(@Nullable final SentryClientFactory clientFactory) {
        this.sentryClientFactory = ((clientFactory == null) ? SentryClientFactory.instantiateFrom(this.getLookup(), this.getDsn()) : clientFactory);
    }
    
    public String getDsn() {
        return this.dsn;
    }
    
    public void setDsn(@Nullable final String dsn) {
        this.dsn = resolveDsn(this.getLookup(), dsn);
    }
    
    public Lookup getLookup() {
        return this.lookup;
    }
    
    public void setLookup(final Lookup lookup) {
        this.lookup = Objects.requireNonNull(lookup);
    }
    
    @Deprecated
    public ResourceLoader getResourceLoader() {
        return this.resourceLoader;
    }
    
    @Deprecated
    public void setResourceLoader(@Nullable final ResourceLoader resourceLoader) {
        this.resourceLoader = resourceLoader;
    }
    
    private static String resolveDsn(final Lookup lookup, @Nullable String dsn) {
        try {
            if (Util.isNullOrEmpty(dsn)) {
                dsn = Dsn.dsnFrom(lookup);
            }
            return dsn;
        }
        catch (final RuntimeException e) {
            SentryOptions.logger.error("Error creating valid DSN from: '{}'.", dsn, e);
            throw e;
        }
    }
    
    static {
        logger = LoggerFactory.getLogger(SentryOptions.class);
    }
    
    private final class InvalidSentryClientFactory extends SentryClientFactory
    {
        private InvalidSentryClientFactory() {
            super(SentryOptions.this.getLookup());
        }
        
        @Override
        public SentryClient createSentryClient(final Dsn newDsn) {
            return null;
        }
    }
}
