// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.AnyType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchTiming;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.AbstractCollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CollectionType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.EntityType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchStyle;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.AssociationType;
import ru.elementcraft.commons.__libraries__.org.hibernate.FetchMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;

public final class FetchOptionsHelper
{
    private static final CoreMessageLogger LOG;
    
    private FetchOptionsHelper() {
    }
    
    public static FetchStyle determineFetchStyleByMetadata(final FetchMode mappingFetchMode, final AssociationType type, final SessionFactoryImplementor sessionFactory) {
        if (!(type instanceof EntityType) && !(type instanceof CollectionType)) {
            return FetchStyle.SELECT;
        }
        if (mappingFetchMode == FetchMode.JOIN) {
            return FetchStyle.JOIN;
        }
        if (type instanceof EntityType) {
            final EntityPersister persister = (EntityPersister)type.getAssociatedJoinable(sessionFactory);
            if (persister.isBatchLoadable()) {
                return FetchStyle.BATCH;
            }
            if (mappingFetchMode == FetchMode.SELECT) {
                return FetchStyle.SELECT;
            }
            if (!persister.hasProxy()) {
                return FetchStyle.JOIN;
            }
        }
        else {
            final CollectionPersister persister2 = (CollectionPersister)type.getAssociatedJoinable(sessionFactory);
            if (persister2 instanceof AbstractCollectionPersister && persister2.isSubselectLoadable()) {
                return FetchStyle.SUBSELECT;
            }
            if (persister2.getBatchSize() > 0) {
                return FetchStyle.BATCH;
            }
        }
        return FetchStyle.SELECT;
    }
    
    public static FetchTiming determineFetchTiming(final FetchStyle style, final AssociationType type, final SessionFactoryImplementor sessionFactory) {
        switch (style) {
            case JOIN: {
                return FetchTiming.IMMEDIATE;
            }
            default: {
                return isSubsequentSelectDelayed(type, sessionFactory) ? FetchTiming.DELAYED : FetchTiming.IMMEDIATE;
            }
        }
    }
    
    public static FetchTiming determineFetchTiming(final FetchStyle style, final AssociationType type, final boolean lazy, final String role, final SessionFactoryImplementor sessionFactory) {
        switch (style) {
            case JOIN: {
                if (lazy) {
                    FetchOptionsHelper.LOG.fetchModeJoinWithLazyWarning(role);
                    return FetchTiming.DELAYED;
                }
                return FetchTiming.IMMEDIATE;
            }
            default: {
                return isSubsequentSelectDelayed(type, sessionFactory) ? FetchTiming.DELAYED : FetchTiming.IMMEDIATE;
            }
        }
    }
    
    private static boolean isSubsequentSelectDelayed(final AssociationType type, final SessionFactoryImplementor sessionFactory) {
        if (type instanceof AnyType) {
            return false;
        }
        if (type instanceof EntityType) {
            final EntityPersister entityPersister = (EntityPersister)type.getAssociatedJoinable(sessionFactory);
            return entityPersister.getEntityMetamodel().isLazy();
        }
        final CollectionPersister cp = (CollectionPersister)type.getAssociatedJoinable(sessionFactory);
        return cp.isLazy() || cp.isExtraLazy();
    }
    
    public static boolean isJoinFetched(final FetchOptions fetchOptions) {
        return fetchOptions.getTiming() == FetchTiming.IMMEDIATE && fetchOptions.getStyle() == FetchStyle.JOIN;
    }
    
    static {
        LOG = CoreLogging.messageLogger(FetchOptionsHelper.class);
    }
}
