// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.beanvalidation;

import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import java.util.Iterator;
import jakarta.validation.Validator;
import jakarta.validation.TraversableResolver;
import jakarta.validation.ConstraintViolationException;
import jakarta.validation.ConstraintViolation;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.RepresentationMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.NullnessUtil;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PreCollectionUpdateEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PreUpsertEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PreDeleteEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PreUpdateEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PreInsertEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.ClassLoaderAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.internal.ClassLoaderAccessImpl;
import jakarta.validation.Validation;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoaderService;
import java.util.Map;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import java.util.concurrent.ConcurrentHashMap;
import jakarta.validation.ValidatorFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PreCollectionUpdateEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PreUpsertEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PreDeleteEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PreUpdateEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PreInsertEventListener;

public class BeanValidationEventListener implements PreInsertEventListener, PreUpdateEventListener, PreDeleteEventListener, PreUpsertEventListener, PreCollectionUpdateEventListener
{
    private static final CoreMessageLogger LOG;
    private ValidatorFactory factory;
    private final ConcurrentHashMap<EntityPersister, Set<String>> associationsPerEntityPersister;
    private GroupsPerOperation groupsPerOperation;
    boolean initialized;
    
    public BeanValidationEventListener(final ValidatorFactory factory, final Map<String, Object> settings, final ClassLoaderService classLoaderService) {
        this.associationsPerEntityPersister = new ConcurrentHashMap<EntityPersister, Set<String>>();
        this.init(factory, settings, classLoaderService);
    }
    
    public void initialize(final Map<String, Object> settings, final ClassLoaderService classLoaderService) {
        if (!this.initialized) {
            final ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
            this.init(factory, settings, classLoaderService);
        }
    }
    
    private void init(final ValidatorFactory factory, final Map<String, Object> settings, final ClassLoaderService classLoaderService) {
        this.factory = factory;
        this.groupsPerOperation = GroupsPerOperation.from(settings, new ClassLoaderAccessImpl(classLoaderService));
        this.initialized = true;
    }
    
    @Override
    public boolean onPreInsert(final PreInsertEvent event) {
        this.validate(event.getEntity(), event.getPersister(), event.getFactory(), GroupsPerOperation.Operation.INSERT);
        return false;
    }
    
    @Override
    public boolean onPreUpdate(final PreUpdateEvent event) {
        this.validate(event.getEntity(), event.getPersister(), event.getFactory(), GroupsPerOperation.Operation.UPDATE);
        return false;
    }
    
    @Override
    public boolean onPreDelete(final PreDeleteEvent event) {
        this.validate(event.getEntity(), event.getPersister(), event.getFactory(), GroupsPerOperation.Operation.DELETE);
        return false;
    }
    
    @Override
    public boolean onPreUpsert(final PreUpsertEvent event) {
        this.validate(event.getEntity(), event.getPersister(), event.getFactory(), GroupsPerOperation.Operation.UPSERT);
        return false;
    }
    
    @Override
    public void onPreUpdateCollection(final PreCollectionUpdateEvent event) {
        final Object entity = NullnessUtil.castNonNull(event.getCollection().getOwner());
        this.validate(entity, event.getSession().getEntityPersister(event.getAffectedOwnerEntityName(), entity), event.getFactory(), GroupsPerOperation.Operation.UPDATE);
    }
    
    private <T> void validate(final T object, final EntityPersister persister, final SessionFactoryImplementor sessionFactory, final GroupsPerOperation.Operation operation) {
        if (object == null || persister.getRepresentationStrategy().getMode() != RepresentationMode.POJO) {
            return;
        }
        final TraversableResolver tr = (TraversableResolver)new HibernateTraversableResolver(persister, this.associationsPerEntityPersister, sessionFactory);
        final Validator validator = this.factory.usingContext().traversableResolver(tr).getValidator();
        final Class<?>[] groups = this.groupsPerOperation.get(operation);
        if (groups.length > 0) {
            final Set<ConstraintViolation<T>> constraintViolations = validator.validate((Object)object, (Class[])groups);
            if (constraintViolations.size() > 0) {
                final Set<ConstraintViolation<?>> propagatedViolations = (Set<ConstraintViolation<?>>)CollectionHelper.setOfSize(constraintViolations.size());
                final Set<String> classNames = new HashSet<String>();
                for (final ConstraintViolation<?> violation : constraintViolations) {
                    BeanValidationEventListener.LOG.trace(violation);
                    propagatedViolations.add(violation);
                    classNames.add(violation.getLeafBean().getClass().getName());
                }
                final StringBuilder builder = new StringBuilder();
                builder.append("Validation failed for classes ");
                builder.append(classNames);
                builder.append(" during ");
                builder.append(operation.getName());
                builder.append(" time for groups ");
                builder.append(this.toString(groups));
                builder.append("\nList of constraint violations:[\n");
                for (final ConstraintViolation<?> violation2 : constraintViolations) {
                    builder.append("\t").append(violation2.toString()).append("\n");
                }
                builder.append("]");
                throw new ConstraintViolationException(builder.toString(), (Set)propagatedViolations);
            }
        }
    }
    
    private String toString(final Class<?>[] groups) {
        final StringBuilder toString = new StringBuilder("[");
        for (final Class<?> group : groups) {
            toString.append(group.getName()).append(", ");
        }
        toString.append("]");
        return toString.toString();
    }
    
    static {
        LOG = Logger.getMessageLogger(CoreMessageLogger.class, BeanValidationEventListener.class.getName());
    }
}
