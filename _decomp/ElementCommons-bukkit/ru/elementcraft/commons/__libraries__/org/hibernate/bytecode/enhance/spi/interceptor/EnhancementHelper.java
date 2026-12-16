// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.interceptor;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.FlushMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.SessionFactoryRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.LazyInitializationException;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import java.util.function.BiFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Value;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.ManyToOne;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.ToOne;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Property;

public class EnhancementHelper
{
    public static boolean includeInBaseFetchGroup(final Property bootMapping, final boolean isEnhanced, final InheritanceChecker inheritanceChecker, final boolean collectionsInDefaultFetchGroupEnabled) {
        final Value value = bootMapping.getValue();
        if (!isEnhanced) {
            if (value instanceof ToOne && ((ToOne)value).isUnwrapProxy()) {
                BytecodeInterceptorLogging.MESSAGE_LOGGER.debugf("To-one property `%s#%s` was mapped with LAZY + NO_PROXY but the class was not enhanced", bootMapping.getPersistentClass().getEntityName(), bootMapping.getName());
            }
            return true;
        }
        if (!(value instanceof ToOne)) {
            return (collectionsInDefaultFetchGroupEnabled && value instanceof Collection) || !bootMapping.isLazy();
        }
        final ToOne toOne = (ToOne)value;
        if (!toOne.isLazy()) {
            return true;
        }
        if (bootMapping.getLazyGroup() != null) {
            BytecodeInterceptorLogging.MESSAGE_LOGGER.lazyGroupIgnoredForToOne(bootMapping.getPersistentClass().getEntityName(), bootMapping.getName(), bootMapping.getLazyGroup());
        }
        if (!toOne.isReferenceToPrimaryKey()) {
            return false;
        }
        if (toOne.getColumnSpan() == 0) {
            return false;
        }
        final boolean unwrapExplicitlyRequested = toOne.isUnwrapProxy() && !toOne.isUnwrapProxyImplicit();
        if (inheritanceChecker.hasSubclasses(toOne.getReferencedEntityName())) {
            if (unwrapExplicitlyRequested) {
                BytecodeInterceptorLogging.LOGGER.debugf("`%s#%s` was mapped with LAZY and explicit NO_PROXY but the associated entity (`%s`) has subclasses", bootMapping.getPersistentClass().getEntityName(), bootMapping.getName(), toOne.getReferencedEntityName());
            }
            return true;
        }
        if (toOne instanceof ManyToOne && ((ManyToOne)toOne).isIgnoreNotFound() && unwrapExplicitlyRequested) {
            BytecodeInterceptorLogging.LOGGER.debugf("%s#%s specified NotFoundAction.IGNORE & LazyToOneOption.NO_PROXY; skipping FK selection to more efficiently handle NotFoundAction.IGNORE", bootMapping.getPersistentClass().getEntityName(), bootMapping.getName());
            return false;
        }
        return !unwrapExplicitlyRequested || true;
    }
    
    public static <T> T performWork(final BytecodeLazyAttributeInterceptor interceptor, final BiFunction<SharedSessionContractImplementor, Boolean, T> work, final String entityName, final String attributeName) {
        SharedSessionContractImplementor session = interceptor.getLinkedSession();
        boolean isTempSession = false;
        boolean isJta = false;
        if (session == null) {
            if (interceptor.allowLoadOutsideTransaction()) {
                session = openTemporarySessionForLoading(interceptor, entityName, attributeName);
                isTempSession = true;
            }
            else {
                throwLazyInitializationException(Cause.NO_SESSION, entityName, attributeName);
            }
        }
        else if (!session.isOpen()) {
            if (interceptor.allowLoadOutsideTransaction()) {
                session = openTemporarySessionForLoading(interceptor, entityName, attributeName);
                isTempSession = true;
            }
            else {
                throwLazyInitializationException(Cause.CLOSED_SESSION, entityName, attributeName);
            }
        }
        else if (!session.isConnected()) {
            if (interceptor.allowLoadOutsideTransaction()) {
                session = openTemporarySessionForLoading(interceptor, entityName, attributeName);
                isTempSession = true;
            }
            else {
                throwLazyInitializationException(Cause.DISCONNECTED_SESSION, entityName, attributeName);
            }
        }
        if (isTempSession) {
            BytecodeInterceptorLogging.LOGGER.debug("Enhancement interception Helper#performWork started temporary Session");
            isJta = session.getTransactionCoordinator().getTransactionCoordinatorBuilder().isJta();
            if (!isJta) {
                BytecodeInterceptorLogging.LOGGER.debug("Enhancement interception Helper#performWork starting transaction on temporary Session");
                session.beginTransaction();
            }
        }
        try {
            return work.apply(session, isTempSession);
        }
        finally {
            if (isTempSession) {
                try {
                    if (!isJta) {
                        BytecodeInterceptorLogging.LOGGER.debug("Enhancement interception Helper#performWork committing transaction on temporary Session");
                        session.getTransaction().commit();
                    }
                }
                catch (final Exception e) {
                    BytecodeInterceptorLogging.LOGGER.warn("Unable to commit JDBC transaction on temporary session used to load lazy collection associated to no session");
                }
                try {
                    BytecodeInterceptorLogging.LOGGER.debug("Enhancement interception Helper#performWork closing temporary Session");
                    session.close();
                }
                catch (final Exception e) {
                    BytecodeInterceptorLogging.LOGGER.warn("Unable to close temporary session used to load lazy collection associated to no session");
                }
            }
        }
    }
    
    private static void throwLazyInitializationException(final Cause cause, final String entityName, final String attributeName) {
        String reason = null;
        switch (cause) {
            case NO_SESSION: {
                reason = "no session and settings disallow loading outside the Session";
                break;
            }
            case CLOSED_SESSION: {
                reason = "session is closed and settings disallow loading outside the Session";
                break;
            }
            case DISCONNECTED_SESSION: {
                reason = "session is disconnected and settings disallow loading outside the Session";
                break;
            }
            case NO_SF_UUID: {
                reason = "could not determine SessionFactory UUId to create temporary Session for loading";
                break;
            }
            default: {
                reason = "<should never get here>";
                break;
            }
        }
        final String message = String.format(Locale.ROOT, "Unable to perform requested lazy initialization [%s.%s] - %s", entityName, attributeName, reason);
        throw new LazyInitializationException(message);
    }
    
    private static SharedSessionContractImplementor openTemporarySessionForLoading(final BytecodeLazyAttributeInterceptor interceptor, final String entityName, final String attributeName) {
        if (interceptor.getSessionFactoryUuid() == null) {
            throwLazyInitializationException(Cause.NO_SF_UUID, entityName, attributeName);
        }
        final SessionFactoryImplementor sf = SessionFactoryRegistry.INSTANCE.getSessionFactory(interceptor.getSessionFactoryUuid());
        final SharedSessionContractImplementor session = sf.openSession();
        session.getPersistenceContextInternal().setDefaultReadOnly(true);
        session.setHibernateFlushMode(FlushMode.MANUAL);
        return session;
    }
    
    enum Cause
    {
        NO_SESSION, 
        CLOSED_SESSION, 
        DISCONNECTED_SESSION, 
        NO_SF_UUID;
    }
    
    @FunctionalInterface
    public interface InheritanceChecker
    {
        boolean hasSubclasses(final String p0);
    }
}
