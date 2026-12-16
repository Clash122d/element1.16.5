// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry;

import de.Keyle.MyPet.api.util.logger.slf4j.LoggerFactory;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import de.Keyle.MyPet.util.sentry.util.Util;
import de.Keyle.MyPet.util.sentry.dsn.Dsn;
import de.Keyle.MyPet.util.sentry.util.Nullable;
import de.Keyle.MyPet.util.sentry.util.Objects;
import de.Keyle.MyPet.util.sentry.config.Lookup;
import de.Keyle.MyPet.api.util.logger.slf4j.Logger;

public abstract class SentryClientFactory
{
    private static final Logger logger;
    protected final Lookup lookup;
    
    protected SentryClientFactory(final Lookup lookup) {
        this.lookup = Objects.requireNonNull(lookup);
    }
    
    protected SentryClientFactory() {
        this(Lookup.getDefault());
    }
    
    @Nullable
    public static SentryClient sentryClient() {
        return sentryClient(null, null);
    }
    
    @Nullable
    public static SentryClient sentryClient(@Nullable final String dsn) {
        return sentryClient(dsn, null);
    }
    
    @Nullable
    public static SentryClient sentryClient(@Nullable final String dsn, @Nullable final SentryClientFactory sentryClientFactory) {
        final Lookup lookup = Lookup.getDefault();
        final String realDsn = dsnOrLookedUp(dsn, lookup);
        final SentryClientFactory factory = (sentryClientFactory == null) ? instantiateFrom(lookup, realDsn) : sentryClientFactory;
        return (factory == null) ? null : factory.createClient(realDsn);
    }
    
    @Nullable
    public static SentryClientFactory instantiateFrom(final Lookup lookup, @Nullable final String dsn) {
        final Dsn realDsn = new Dsn(dsnOrLookedUp(dsn, lookup));
        final String sentryClientFactoryName = lookup.get("factory", realDsn);
        SentryClientFactory sentryClientFactory;
        if (Util.isNullOrEmpty(sentryClientFactoryName)) {
            sentryClientFactory = new DefaultSentryClientFactory(lookup);
        }
        else {
            try {
                final Class<?> factoryClass = Class.forName(sentryClientFactoryName);
                Constructor<?> ctor = null;
                try {
                    ctor = factoryClass.getConstructor(Lookup.class);
                    sentryClientFactory = (SentryClientFactory)ctor.newInstance(lookup);
                }
                catch (final NoSuchMethodException e) {
                    sentryClientFactory = (SentryClientFactory)factoryClass.newInstance();
                }
                catch (final InvocationTargetException e2) {
                    SentryClientFactory.logger.warn("Failed to instantiate SentryClientFactory using " + ctor + ". Falling back to using the default constructor, if any.");
                    sentryClientFactory = (SentryClientFactory)factoryClass.newInstance();
                }
            }
            catch (final ClassNotFoundException | IllegalAccessException | InstantiationException e3) {
                SentryClientFactory.logger.error("Error creating SentryClient using factory class: '" + sentryClientFactoryName + "'.", e3);
                return null;
            }
        }
        return sentryClientFactory;
    }
    
    private static String dsnOrLookedUp(@Nullable String dsn, final Lookup lookup) {
        if (dsn == null) {
            dsn = Dsn.dsnFrom(lookup);
        }
        return dsn;
    }
    
    public abstract SentryClient createSentryClient(final Dsn p0);
    
    public SentryClient createClient(@Nullable final String dsn) {
        final Dsn realDsn = new Dsn((dsn == null) ? Dsn.dsnFrom(this.lookup) : dsn);
        return this.createSentryClient(realDsn);
    }
    
    @Override
    public String toString() {
        return "SentryClientFactory{name='" + this.getClass().getName() + '\'' + '}';
    }
    
    static {
        logger = LoggerFactory.getLogger(SentryClientFactory.class);
    }
}
