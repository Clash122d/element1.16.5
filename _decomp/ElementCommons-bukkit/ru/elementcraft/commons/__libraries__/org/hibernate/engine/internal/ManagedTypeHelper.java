// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.Managed;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CompositeOwner;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CompositeTracker;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.HibernateProxy;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.ManagedEntity;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SelfDirtinessTracker;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistentAttributeInterceptable;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PrimeAmongSecondarySupertypes;

public final class ManagedTypeHelper
{
    private static final ClassValue<TypeMeta> typeMetaCache;
    
    public static boolean isManagedType(final Class type) {
        return ManagedTypeHelper.typeMetaCache.get(type).isManagedType;
    }
    
    public static boolean isSelfDirtinessTrackerType(final Class type) {
        return ManagedTypeHelper.typeMetaCache.get(type).isSelfDirtinessTrackerType;
    }
    
    public static boolean isPersistentAttributeInterceptableType(final Class type) {
        return ManagedTypeHelper.typeMetaCache.get(type).isPersistentAttributeInterceptable;
    }
    
    public static boolean isManagedEntity(final Object entity) {
        if (entity instanceof PrimeAmongSecondarySupertypes) {
            final PrimeAmongSecondarySupertypes t = (PrimeAmongSecondarySupertypes)entity;
            return t.asManagedEntity() != null;
        }
        return false;
    }
    
    public static boolean isHibernateProxy(final Object entity) {
        if (entity instanceof PrimeAmongSecondarySupertypes) {
            final PrimeAmongSecondarySupertypes t = (PrimeAmongSecondarySupertypes)entity;
            return t.asHibernateProxy() != null;
        }
        return false;
    }
    
    public static boolean isPersistentAttributeInterceptable(final Object entity) {
        if (entity instanceof PrimeAmongSecondarySupertypes) {
            final PrimeAmongSecondarySupertypes t = (PrimeAmongSecondarySupertypes)entity;
            return t.asPersistentAttributeInterceptable() != null;
        }
        return false;
    }
    
    public static boolean isSelfDirtinessTracker(final Object entity) {
        if (entity instanceof PrimeAmongSecondarySupertypes) {
            final PrimeAmongSecondarySupertypes t = (PrimeAmongSecondarySupertypes)entity;
            return t.asSelfDirtinessTracker() != null;
        }
        return false;
    }
    
    public static boolean isCompositeOwner(final Object entity) {
        if (entity instanceof PrimeAmongSecondarySupertypes) {
            final PrimeAmongSecondarySupertypes t = (PrimeAmongSecondarySupertypes)entity;
            return t.asCompositeOwner() != null;
        }
        return false;
    }
    
    public static boolean isCompositeTracker(final Object entity) {
        if (entity instanceof PrimeAmongSecondarySupertypes) {
            final PrimeAmongSecondarySupertypes t = (PrimeAmongSecondarySupertypes)entity;
            return t.asCompositeTracker() != null;
        }
        return false;
    }
    
    public static <T> void processIfPersistentAttributeInterceptable(final Object entity, final PersistentAttributeInterceptableAction<T> action, final T optionalParam) {
        if (entity instanceof PrimeAmongSecondarySupertypes) {
            final PrimeAmongSecondarySupertypes t = (PrimeAmongSecondarySupertypes)entity;
            final PersistentAttributeInterceptable e = t.asPersistentAttributeInterceptable();
            if (e != null) {
                action.accept(e, optionalParam);
            }
        }
    }
    
    public static void processIfSelfDirtinessTracker(final Object entity, final SelfDirtinessTrackerConsumer action) {
        if (entity instanceof PrimeAmongSecondarySupertypes) {
            final PrimeAmongSecondarySupertypes t = (PrimeAmongSecondarySupertypes)entity;
            final SelfDirtinessTracker e = t.asSelfDirtinessTracker();
            if (e != null) {
                action.accept(e);
            }
        }
    }
    
    public static void processIfManagedEntity(final Object entity, final ManagedEntityConsumer action) {
        if (entity instanceof PrimeAmongSecondarySupertypes) {
            final PrimeAmongSecondarySupertypes t = (PrimeAmongSecondarySupertypes)entity;
            final ManagedEntity e = t.asManagedEntity();
            if (e != null) {
                action.accept(e);
            }
        }
    }
    
    public static <T> void processIfSelfDirtinessTracker(final Object entity, final SelfDirtinessTrackerAction<T> action, final T optionalParam) {
        if (entity instanceof PrimeAmongSecondarySupertypes) {
            final PrimeAmongSecondarySupertypes t = (PrimeAmongSecondarySupertypes)entity;
            final SelfDirtinessTracker e = t.asSelfDirtinessTracker();
            if (e != null) {
                action.accept(e, optionalParam);
            }
        }
    }
    
    public static PersistentAttributeInterceptable asPersistentAttributeInterceptable(final Object entity) {
        Objects.requireNonNull(entity);
        if (entity instanceof PrimeAmongSecondarySupertypes) {
            final PrimeAmongSecondarySupertypes t = (PrimeAmongSecondarySupertypes)entity;
            final PersistentAttributeInterceptable e = t.asPersistentAttributeInterceptable();
            if (e != null) {
                return e;
            }
        }
        throw new ClassCastException("Object of type '" + entity.getClass() + "' can't be cast to PersistentAttributeInterceptable");
    }
    
    public static PersistentAttributeInterceptable asPersistentAttributeInterceptableOrNull(final Object entity) {
        if (entity instanceof PrimeAmongSecondarySupertypes) {
            final PrimeAmongSecondarySupertypes t = (PrimeAmongSecondarySupertypes)entity;
            return t.asPersistentAttributeInterceptable();
        }
        return null;
    }
    
    public static HibernateProxy asHibernateProxy(final Object entity) {
        Objects.requireNonNull(entity);
        if (entity instanceof PrimeAmongSecondarySupertypes) {
            final PrimeAmongSecondarySupertypes t = (PrimeAmongSecondarySupertypes)entity;
            final HibernateProxy e = t.asHibernateProxy();
            if (e != null) {
                return e;
            }
        }
        throw new ClassCastException("Object of type '" + entity.getClass() + "' can't be cast to HibernateProxy");
    }
    
    public static ManagedEntity asManagedEntity(final Object entity) {
        Objects.requireNonNull(entity);
        if (entity instanceof PrimeAmongSecondarySupertypes) {
            final PrimeAmongSecondarySupertypes t = (PrimeAmongSecondarySupertypes)entity;
            final ManagedEntity e = t.asManagedEntity();
            if (e != null) {
                return e;
            }
        }
        throw new ClassCastException("Object of type '" + entity.getClass() + "' can't be cast to ManagedEntity");
    }
    
    public static CompositeTracker asCompositeTracker(final Object entity) {
        Objects.requireNonNull(entity);
        if (entity instanceof PrimeAmongSecondarySupertypes) {
            final PrimeAmongSecondarySupertypes t = (PrimeAmongSecondarySupertypes)entity;
            final CompositeTracker e = t.asCompositeTracker();
            if (e != null) {
                return e;
            }
        }
        throw new ClassCastException("Object of type '" + entity.getClass() + "' can't be cast to CompositeTracker");
    }
    
    public static CompositeOwner asCompositeOwner(final Object entity) {
        Objects.requireNonNull(entity);
        if (entity instanceof PrimeAmongSecondarySupertypes) {
            final PrimeAmongSecondarySupertypes t = (PrimeAmongSecondarySupertypes)entity;
            final CompositeOwner e = t.asCompositeOwner();
            if (e != null) {
                return e;
            }
        }
        throw new ClassCastException("Object of type '" + entity.getClass() + "' can't be cast to CompositeOwner");
    }
    
    public static SelfDirtinessTracker asSelfDirtinessTracker(final Object entity) {
        Objects.requireNonNull(entity);
        if (entity instanceof PrimeAmongSecondarySupertypes) {
            final PrimeAmongSecondarySupertypes t = (PrimeAmongSecondarySupertypes)entity;
            final SelfDirtinessTracker e = t.asSelfDirtinessTracker();
            if (e != null) {
                return e;
            }
        }
        throw new ClassCastException("Object of type '" + entity.getClass() + "' can't be cast to SelfDirtinessTracker");
    }
    
    public static SelfDirtinessTracker asSelfDirtinessTrackerOrNull(final Object entity) {
        Objects.requireNonNull(entity);
        if (entity instanceof PrimeAmongSecondarySupertypes) {
            final PrimeAmongSecondarySupertypes t = (PrimeAmongSecondarySupertypes)entity;
            return t.asSelfDirtinessTracker();
        }
        return null;
    }
    
    public static HibernateProxy asHibernateProxyOrNull(final Object entity) {
        return (entity instanceof PrimeAmongSecondarySupertypes) ? ((PrimeAmongSecondarySupertypes)entity).asHibernateProxy() : null;
    }
    
    static {
        typeMetaCache = new ClassValue<TypeMeta>() {
            @Override
            protected TypeMeta computeValue(final Class<?> type) {
                return new TypeMeta(type);
            }
        };
    }
    
    private static final class TypeMeta
    {
        final boolean isManagedType;
        final boolean isSelfDirtinessTrackerType;
        final boolean isPersistentAttributeInterceptable;
        
        TypeMeta(final Class<?> type) {
            Objects.requireNonNull(type);
            this.isManagedType = Managed.class.isAssignableFrom(type);
            this.isSelfDirtinessTrackerType = SelfDirtinessTracker.class.isAssignableFrom(type);
            this.isPersistentAttributeInterceptable = PersistentAttributeInterceptable.class.isAssignableFrom(type);
        }
    }
    
    @FunctionalInterface
    public interface SelfDirtinessTrackerAction<T>
    {
        void accept(final SelfDirtinessTracker p0, final T p1);
    }
    
    @FunctionalInterface
    public interface ManagedEntityConsumer
    {
        void accept(final ManagedEntity p0);
    }
    
    @FunctionalInterface
    public interface SelfDirtinessTrackerConsumer
    {
        void accept(final SelfDirtinessTracker p0);
    }
    
    @FunctionalInterface
    public interface PersistentAttributeInterceptableAction<T>
    {
        void accept(final PersistentAttributeInterceptable p0, final T p1);
    }
}
