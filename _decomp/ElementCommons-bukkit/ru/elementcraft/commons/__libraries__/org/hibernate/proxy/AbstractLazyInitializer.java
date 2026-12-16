// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.proxy;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistenceContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.SessionException;
import ru.elementcraft.commons.__libraries__.org.hibernate.TransientObjectException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.FlushMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.SessionFactoryRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.LazyInitializationException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.SessionFactoryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.MappingMetamodelImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;

public abstract class AbstractLazyInitializer implements LazyInitializer
{
    private static final CoreMessageLogger LOG;
    private final String entityName;
    private Object id;
    private Object target;
    private boolean initialized;
    private boolean readOnly;
    private boolean unwrap;
    private transient SharedSessionContractImplementor session;
    private Boolean readOnlyBeforeAttachedToSession;
    private String sessionFactoryUuid;
    private String sessionFactoryName;
    private boolean allowLoadOutsideTransaction;
    
    protected AbstractLazyInitializer(final String entityName, final Object id, final SharedSessionContractImplementor session) {
        this.entityName = entityName;
        this.id = id;
        if (session == null) {
            this.unsetSession();
        }
        else {
            this.setSession(session);
        }
    }
    
    @Override
    public final String getEntityName() {
        return this.entityName;
    }
    
    @Override
    public final Object getInternalIdentifier() {
        return this.id;
    }
    
    @Override
    public final Object getIdentifier() {
        if (this.isUninitialized() && this.isInitializeProxyWhenAccessingIdentifier()) {
            this.initialize();
        }
        return this.id;
    }
    
    private MappingMetamodelImplementor getMappingMetamodel() {
        return this.session.getFactory().getRuntimeMetamodels().getMappingMetamodel();
    }
    
    private EntityPersister getEntityDescriptor() {
        return this.getMappingMetamodel().getEntityDescriptor(this.entityName);
    }
    
    private SessionFactoryOptions getSessionFactoryOptions() {
        return this.session.getFactory().getSessionFactoryOptions();
    }
    
    private boolean isInitializeProxyWhenAccessingIdentifier() {
        return this.session != null && this.getSessionFactoryOptions().getJpaCompliance().isJpaProxyComplianceEnabled();
    }
    
    @Override
    public final void setIdentifier(final Object id) {
        this.id = id;
    }
    
    @Override
    public final boolean isUninitialized() {
        return !this.initialized;
    }
    
    @Override
    public final SharedSessionContractImplementor getSession() {
        return this.session;
    }
    
    @Override
    public final void setSession(final SharedSessionContractImplementor session) throws HibernateException {
        if (session != this.session) {
            if (session == null) {
                this.unsetSession();
            }
            else {
                if (this.isConnectedToSession()) {
                    AbstractLazyInitializer.LOG.attemptToAssociateProxyWithTwoOpenSessions(this.entityName, this.id);
                    throw new HibernateException("Illegally attempted to associate proxy [" + this.entityName + "#" + this.id + "] with two open sessions");
                }
                this.session = session;
                if (this.readOnlyBeforeAttachedToSession == null) {
                    this.setReadOnly(session.getPersistenceContext().isDefaultReadOnly() || !this.getEntityDescriptor().isMutable());
                }
                else {
                    this.setReadOnly(this.readOnlyBeforeAttachedToSession);
                    this.readOnlyBeforeAttachedToSession = null;
                }
            }
        }
    }
    
    private static EntityKey generateEntityKeyOrNull(final Object id, final SharedSessionContractImplementor session, final String entityName) {
        if (id == null || session == null || entityName == null) {
            return null;
        }
        final EntityPersister entityDescriptor = session.getFactory().getRuntimeMetamodels().getMappingMetamodel().getEntityDescriptor(entityName);
        return session.generateEntityKey(id, entityDescriptor);
    }
    
    @Override
    public final void unsetSession() {
        this.prepareForPossibleLoadingOutsideTransaction();
        this.session = null;
        this.readOnly = false;
        this.readOnlyBeforeAttachedToSession = null;
    }
    
    @Override
    public final void initialize() throws HibernateException {
        if (!this.initialized) {
            try {
                if (this.allowLoadOutsideTransaction) {
                    this.permissiveInitialization();
                }
                else {
                    if (this.session == null) {
                        throw new LazyInitializationException("Could not initialize proxy [" + this.entityName + "#" + this.id + "] - no session");
                    }
                    if (!this.session.isOpenOrWaitingForAutoClose()) {
                        throw new LazyInitializationException("Could not initialize proxy [" + this.entityName + "#" + this.id + "] - the owning session was closed");
                    }
                    if (!this.session.isConnected()) {
                        throw new LazyInitializationException("Could not initialize proxy [" + this.entityName + "#" + this.id + "] - the owning session is disconnected");
                    }
                    this.target = this.session.immediateLoad(this.entityName, this.id);
                    this.initialized = true;
                    this.checkTargetState(this.session);
                }
            }
            finally {
                if (this.session != null && !this.session.isTransactionInProgress()) {
                    this.session.getJdbcCoordinator().afterTransaction();
                }
            }
        }
        else {
            this.checkTargetState(this.session);
        }
    }
    
    protected void permissiveInitialization() {
        if (this.session == null) {
            if (this.sessionFactoryUuid == null) {
                throw new LazyInitializationException("Could not initialize proxy [" + this.entityName + "#" + this.id + "] - no session");
            }
            try {
                final SessionFactoryImplementor factory = SessionFactoryRegistry.INSTANCE.getSessionFactory(this.sessionFactoryUuid);
                final SharedSessionContractImplementor session = factory.openSession();
                session.getPersistenceContext().setDefaultReadOnly(true);
                session.setHibernateFlushMode(FlushMode.MANUAL);
                final boolean isJTA = session.getTransactionCoordinator().getTransactionCoordinatorBuilder().isJta();
                if (!isJTA) {
                    session.beginTransaction();
                }
                try {
                    this.target = session.immediateLoad(this.entityName, this.id);
                    this.initialized = true;
                    this.checkTargetState(session);
                }
                finally {
                    try {
                        if (!isJTA) {
                            session.getTransaction().commit();
                        }
                        session.close();
                    }
                    catch (final Exception e) {
                        AbstractLazyInitializer.LOG.warn("Unable to close temporary session used to load lazy proxy associated to no session");
                    }
                }
                return;
            }
            catch (final Exception e2) {
                AbstractLazyInitializer.LOG.error("Initialization failure [" + this.entityName + "#" + this.id, (Throwable)e2);
                throw new LazyInitializationException(e2.getMessage());
            }
        }
        if (!this.session.isOpenOrWaitingForAutoClose() || !this.session.isConnected()) {
            throw new LazyInitializationException("Could not initialize proxy [" + this.entityName + "#" + this.id + "] - session was closed or disconnected");
        }
        this.target = this.session.immediateLoad(this.entityName, this.id);
        this.initialized = true;
        this.checkTargetState(this.session);
    }
    
    public final void initializeWithoutLoadIfPossible() {
        if (!this.initialized && this.session != null && this.session.isOpenOrWaitingForAutoClose()) {
            final EntityPersister entityDescriptor = this.getMappingMetamodel().getEntityDescriptor(this.getEntityName());
            final EntityKey key = this.session.generateEntityKey(this.getInternalIdentifier(), entityDescriptor);
            final Object entity = this.session.getPersistenceContextInternal().getEntity(key);
            if (entity != null) {
                this.setImplementation(entity);
            }
        }
    }
    
    protected void prepareForPossibleLoadingOutsideTransaction() {
        if (this.session != null) {
            this.allowLoadOutsideTransaction = this.getSessionFactoryOptions().isInitializeLazyStateOutsideTransactionsEnabled();
            if (this.sessionFactoryUuid == null) {
                this.sessionFactoryUuid = this.session.getFactory().getUuid();
            }
            if (this.sessionFactoryName == null) {
                this.sessionFactoryName = this.session.getFactory().getName();
            }
        }
    }
    
    private void checkTargetState(final SharedSessionContractImplementor session) {
        if (!this.unwrap && this.target == null) {
            session.getFactory().getEntityNotFoundDelegate().handleEntityNotFound(this.entityName, this.id);
        }
    }
    
    protected final boolean isConnectedToSession() {
        return this.getProxyOrNull() != null;
    }
    
    private Object getProxyOrNull() {
        final EntityKey entityKey = generateEntityKeyOrNull(this.getInternalIdentifier(), this.session, this.getEntityName());
        if (entityKey != null && this.session != null && this.session.isOpenOrWaitingForAutoClose()) {
            return this.session.getPersistenceContextInternal().getProxy(entityKey);
        }
        return null;
    }
    
    @Override
    public final Object getImplementation() {
        this.initialize();
        return this.target;
    }
    
    @Override
    public final void setImplementation(final Object target) {
        this.target = target;
        this.initialized = true;
    }
    
    @Override
    public final Object getImplementation(final SharedSessionContractImplementor session) throws HibernateException {
        final EntityKey entityKey = generateEntityKeyOrNull(this.getInternalIdentifier(), session, this.getEntityName());
        return (entityKey == null) ? null : session.getPersistenceContext().getEntity(entityKey);
    }
    
    @Override
    public String getImplementationEntityName() {
        if (this.session == null) {
            throw new LazyInitializationException("Could not retrieve real entity name [" + this.entityName + "#" + this.id + "] - no session");
        }
        if (this.getEntityDescriptor().getEntityMetamodel().hasSubclasses()) {
            this.initialize();
            return this.session.getFactory().bestGuessEntityName(this.target);
        }
        return this.entityName;
    }
    
    protected final Object getTarget() {
        return this.target;
    }
    
    @Override
    public final boolean isReadOnlySettingAvailable() {
        return this.session != null && !this.session.isClosed();
    }
    
    private void errorIfReadOnlySettingNotAvailable() {
        if (this.session == null) {
            throw new TransientObjectException("Proxy for [" + this.entityName + "#" + this.id + "] is not associated with a session (the read-only/modifiable setting is only accessible when the proxy is associated with an open session)");
        }
        if (!this.session.isOpenOrWaitingForAutoClose()) {
            throw new SessionException("Proxy for [" + this.entityName + "#" + this.id + "] is associated with a closed session (the read-only/modifiable setting is only accessible when the proxy is associated with an open session)");
        }
    }
    
    @Override
    public final boolean isReadOnly() {
        this.errorIfReadOnlySettingNotAvailable();
        return this.readOnly;
    }
    
    @Override
    public final void setReadOnly(final boolean readOnly) {
        this.errorIfReadOnlySettingNotAvailable();
        if (this.readOnly != readOnly) {
            final EntityPersister entityDescriptor = this.getEntityDescriptor();
            if (!entityDescriptor.isMutable() && !readOnly) {
                throw new IllegalStateException("Cannot make proxy [" + this.entityName + "#" + this.id + "] for immutable entity modifiable");
            }
            this.readOnly = readOnly;
            if (this.initialized) {
                final EntityKey key = generateEntityKeyOrNull(this.getInternalIdentifier(), this.session, this.getEntityName());
                final PersistenceContext persistenceContext = this.session.getPersistenceContext();
                if (key != null && persistenceContext.containsEntity(key)) {
                    persistenceContext.setReadOnly(this.target, readOnly);
                }
            }
        }
    }
    
    public final Boolean isReadOnlyBeforeAttachedToSession() {
        if (this.isReadOnlySettingAvailable()) {
            throw new IllegalStateException("Cannot call isReadOnlyBeforeAttachedToSession when isReadOnlySettingAvailable == true [" + this.entityName + "#" + this.id);
        }
        return this.readOnlyBeforeAttachedToSession;
    }
    
    protected boolean isAllowLoadOutsideTransaction() {
        return this.allowLoadOutsideTransaction;
    }
    
    protected String getSessionFactoryUuid() {
        return this.sessionFactoryUuid;
    }
    
    protected String getSessionFactoryName() {
        return this.sessionFactoryName;
    }
    
    final void afterDeserialization(final Boolean readOnlyBeforeAttachedToSession, final String sessionFactoryUuid, final String sessionFactoryName, final boolean allowLoadOutsideTransaction) {
        if (this.isReadOnlySettingAvailable()) {
            throw new IllegalStateException("Cannot call afterDeserialization when isReadOnlySettingAvailable == true [" + this.entityName + "#" + this.id);
        }
        this.readOnlyBeforeAttachedToSession = readOnlyBeforeAttachedToSession;
        this.sessionFactoryUuid = sessionFactoryUuid;
        this.sessionFactoryName = sessionFactoryName;
        this.allowLoadOutsideTransaction = allowLoadOutsideTransaction;
    }
    
    @Override
    public boolean isUnwrap() {
        return this.unwrap;
    }
    
    @Override
    public void setUnwrap(final boolean unwrap) {
        this.unwrap = unwrap;
    }
    
    static {
        LOG = CoreLogging.messageLogger(AbstractLazyInitializer.class);
    }
}
