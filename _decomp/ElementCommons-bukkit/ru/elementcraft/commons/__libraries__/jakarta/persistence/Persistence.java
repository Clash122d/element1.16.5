// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.persistence;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.spi.LoadState;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.spi.PersistenceProviderResolver;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.spi.PersistenceProviderResolverHolder;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.spi.PersistenceProvider;
import java.util.Set;

public class Persistence
{
    @Deprecated
    public static final String PERSISTENCE_PROVIDER = "ru.elementcraft.commons.__libraries__.jakarta.persistence.spi.PersistenceProvider";
    @Deprecated
    protected static final Set<PersistenceProvider> providers;
    
    public static EntityManagerFactory createEntityManagerFactory(final String persistenceUnitName) {
        return createEntityManagerFactory(persistenceUnitName, null);
    }
    
    public static EntityManagerFactory createEntityManagerFactory(final String persistenceUnitName, final Map properties) {
        EntityManagerFactory emf = null;
        final PersistenceProviderResolver resolver = PersistenceProviderResolverHolder.getPersistenceProviderResolver();
        final List<PersistenceProvider> providers = resolver.getPersistenceProviders();
        for (final PersistenceProvider provider : providers) {
            emf = provider.createEntityManagerFactory(persistenceUnitName, properties);
            if (emf != null) {
                break;
            }
        }
        if (emf == null) {
            throw new PersistenceException("No Persistence provider for EntityManager named " + persistenceUnitName);
        }
        return emf;
    }
    
    public static void generateSchema(final String persistenceUnitName, final Map map) {
        final PersistenceProviderResolver resolver = PersistenceProviderResolverHolder.getPersistenceProviderResolver();
        final List<PersistenceProvider> providers = resolver.getPersistenceProviders();
        for (final PersistenceProvider provider : providers) {
            if (provider.generateSchema(persistenceUnitName, map)) {
                return;
            }
        }
        throw new PersistenceException("No Persistence provider to generate schema named " + persistenceUnitName);
    }
    
    public static PersistenceUtil getPersistenceUtil() {
        return new PersistenceUtilImpl();
    }
    
    static {
        providers = new HashSet<PersistenceProvider>();
    }
    
    private static class PersistenceUtilImpl implements PersistenceUtil
    {
        @Override
        public boolean isLoaded(final Object entity, final String attributeName) {
            final PersistenceProviderResolver resolver = PersistenceProviderResolverHolder.getPersistenceProviderResolver();
            final List<PersistenceProvider> providers = resolver.getPersistenceProviders();
            for (final PersistenceProvider provider : providers) {
                final LoadState loadstate = provider.getProviderUtil().isLoadedWithoutReference(entity, attributeName);
                if (loadstate == LoadState.LOADED) {
                    return true;
                }
                if (loadstate == LoadState.NOT_LOADED) {
                    return false;
                }
            }
            for (final PersistenceProvider provider : providers) {
                final LoadState loadstate = provider.getProviderUtil().isLoadedWithReference(entity, attributeName);
                if (loadstate == LoadState.LOADED) {
                    return true;
                }
                if (loadstate == LoadState.NOT_LOADED) {
                    return false;
                }
            }
            return true;
        }
        
        @Override
        public boolean isLoaded(final Object entity) {
            final PersistenceProviderResolver resolver = PersistenceProviderResolverHolder.getPersistenceProviderResolver();
            final List<PersistenceProvider> providers = resolver.getPersistenceProviders();
            for (final PersistenceProvider provider : providers) {
                final LoadState loadstate = provider.getProviderUtil().isLoaded(entity);
                if (loadstate == LoadState.LOADED) {
                    return true;
                }
                if (loadstate == LoadState.NOT_LOADED) {
                    return false;
                }
            }
            return true;
        }
    }
}
