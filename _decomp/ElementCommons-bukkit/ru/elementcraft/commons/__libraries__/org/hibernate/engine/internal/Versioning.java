// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal;

import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.VersionJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.Remove;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.EventType;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityVersionMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;

public final class Versioning
{
    private static final CoreMessageLogger LOG;
    
    private Versioning() {
    }
    
    public static Object seed(final EntityVersionMapping versionMapping, final SharedSessionContractImplementor session) {
        final Object seed = versionMapping.getJavaType().seed(versionMapping.getLength(), (versionMapping.getTemporalPrecision() != null) ? versionMapping.getTemporalPrecision() : versionMapping.getPrecision(), versionMapping.getScale(), session);
        Versioning.LOG.tracef("Seeding: %s", seed);
        return seed;
    }
    
    public static boolean seedVersion(final Object entity, final Object[] fields, final EntityPersister persister, final SharedSessionContractImplementor session) {
        final int versionProperty = persister.getVersionProperty();
        final Object initialVersion = fields[versionProperty];
        if (isNullInitialVersion(initialVersion)) {
            fields[versionProperty] = persister.getVersionGenerator().generate(session, entity, initialVersion, EventType.INSERT);
            return true;
        }
        Versioning.LOG.tracev("Using initial version: {0}", initialVersion);
        return false;
    }
    
    @Deprecated(since = "6.2")
    @Remove
    public static boolean seedVersion(final Object[] fields, final int versionProperty, final EntityVersionMapping versionMapping, final SharedSessionContractImplementor session) {
        final Object initialVersion = fields[versionProperty];
        if (isNullInitialVersion(initialVersion)) {
            fields[versionProperty] = seed(versionMapping, session);
            return true;
        }
        Versioning.LOG.tracev("Using initial version: {0}", initialVersion);
        return false;
    }
    
    public static boolean isNullInitialVersion(final Object initialVersion) {
        return initialVersion == null || (initialVersion instanceof Number && ((Number)initialVersion).longValue() < 0L);
    }
    
    public static Object incrementVersion(final Object entity, final Object currentVersion, final EntityPersister persister, final SharedSessionContractImplementor session) {
        return persister.getVersionGenerator().generate(session, entity, currentVersion, EventType.UPDATE);
    }
    
    public static Object increment(final Object version, final EntityVersionMapping versionMapping, final SharedSessionContractImplementor session) {
        final VersionJavaType<Object> versionType = (VersionJavaType<Object>)versionMapping.getJavaType();
        final Object next = versionType.next(version, versionMapping.getLength(), (versionMapping.getTemporalPrecision() != null) ? versionMapping.getTemporalPrecision() : versionMapping.getPrecision(), versionMapping.getScale(), session);
        if (Versioning.LOG.isTraceEnabled()) {
            Versioning.LOG.tracef("Incrementing: %s to %s", versionType.toString(version), versionType.toString(next));
        }
        return next;
    }
    
    public static void setVersion(final Object[] fields, final Object version, final EntityPersister persister) {
        if (persister.isVersioned()) {
            fields[persister.getVersionProperty()] = version;
        }
    }
    
    public static Object getVersion(final Object[] fields, final EntityPersister persister) {
        return persister.isVersioned() ? fields[persister.getVersionProperty()] : null;
    }
    
    public static boolean isVersionIncrementRequired(final int[] dirtyProperties, final boolean hasDirtyCollections, final boolean[] propertyVersionability) {
        if (hasDirtyCollections) {
            return true;
        }
        if (dirtyProperties != null) {
            for (final int dirtyProperty : dirtyProperties) {
                if (propertyVersionability[dirtyProperty]) {
                    return true;
                }
            }
        }
        return false;
    }
    
    static {
        LOG = Logger.getMessageLogger(CoreMessageLogger.class, Versioning.class.getName());
    }
}
