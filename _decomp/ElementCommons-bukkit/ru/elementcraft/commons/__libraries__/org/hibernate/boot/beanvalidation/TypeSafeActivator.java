// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.beanvalidation;

import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.SessionFactoryOptions;
import jakarta.validation.Validation;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import java.util.StringTokenizer;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Digits;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.SingleTableSubclass;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.CheckConstraint;
import jakarta.validation.constraints.Max;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Column;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Selectable;
import jakarta.validation.constraints.Min;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Property;
import jakarta.validation.metadata.BeanDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Component;
import jakarta.validation.metadata.ConstraintDescriptor;
import jakarta.validation.metadata.PropertyDescriptor;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoadingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import java.util.HashSet;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.ClassLoaderAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.internal.ClassLoaderAccessImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcServices;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.config.spi.StandardConverters;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.SessionFactoryServiceRegistry;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PreCollectionUpdateEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PreUpsertEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PreDeleteEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PreUpdateEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PreInsertEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventType;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.service.spi.DuplicationStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.service.spi.EventListenerRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoaderService;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.config.spi.ConfigurationService;
import jakarta.validation.ValidatorFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;

class TypeSafeActivator
{
    private static final CoreMessageLogger LOG;
    
    public static void validateSuppliedFactory(final Object object) {
        if (!(object instanceof ValidatorFactory)) {
            throw new IntegrationException("Given object was not an instance of " + ValidatorFactory.class.getName() + "[" + object.getClass().getName());
        }
    }
    
    public static void activate(final ActivationContext activationContext) {
        ValidatorFactory factory;
        try {
            factory = getValidatorFactory(activationContext);
        }
        catch (final IntegrationException e) {
            if (activationContext.getValidationModes().contains(ValidationMode.CALLBACK)) {
                throw new IntegrationException("Bean Validation provider was not available, but 'callback' validation was requested", e);
            }
            if (activationContext.getValidationModes().contains(ValidationMode.DDL)) {
                throw new IntegrationException("Bean Validation provider was not available, but 'ddl' validation was requested", e);
            }
            TypeSafeActivator.LOG.debug("Unable to acquire Bean Validation ValidatorFactory, skipping activation");
            return;
        }
        applyRelationalConstraints(factory, activationContext);
        applyCallbackListeners(factory, activationContext);
    }
    
    public static void applyCallbackListeners(final ValidatorFactory validatorFactory, final ActivationContext activationContext) {
        final Set<ValidationMode> modes = activationContext.getValidationModes();
        if (!modes.contains(ValidationMode.CALLBACK) && !modes.contains(ValidationMode.AUTO)) {
            return;
        }
        final SessionFactoryServiceRegistry serviceRegistry = activationContext.getServiceRegistry();
        final ConfigurationService cfgService = serviceRegistry.requireService(ConfigurationService.class);
        final ClassLoaderService classLoaderService = serviceRegistry.requireService(ClassLoaderService.class);
        final EventListenerRegistry listenerRegistry = serviceRegistry.requireService(EventListenerRegistry.class);
        if (cfgService.getSettings().get("hibernate.check_nullability") == null) {
            activationContext.getSessionFactory().getSessionFactoryOptions().setCheckNullability(false);
        }
        final BeanValidationEventListener listener = new BeanValidationEventListener(validatorFactory, cfgService.getSettings(), classLoaderService);
        listenerRegistry.addDuplicationStrategy(DuplicationStrategyImpl.INSTANCE);
        listenerRegistry.appendListeners(EventType.PRE_INSERT, listener);
        listenerRegistry.appendListeners(EventType.PRE_UPDATE, listener);
        listenerRegistry.appendListeners(EventType.PRE_DELETE, listener);
        listenerRegistry.appendListeners(EventType.PRE_UPSERT, listener);
        listenerRegistry.appendListeners(EventType.PRE_COLLECTION_UPDATE, listener);
        listener.initialize(cfgService.getSettings(), classLoaderService);
    }
    
    private static void applyRelationalConstraints(final ValidatorFactory factory, final ActivationContext activationContext) {
        final SessionFactoryServiceRegistry serviceRegistry = activationContext.getServiceRegistry();
        final ConfigurationService cfgService = serviceRegistry.requireService(ConfigurationService.class);
        if (!cfgService.getSetting("hibernate.validator.apply_to_ddl", StandardConverters.BOOLEAN, true)) {
            TypeSafeActivator.LOG.debug("Skipping application of relational constraints from legacy Hibernate Validator");
            return;
        }
        final Set<ValidationMode> modes = activationContext.getValidationModes();
        if (!modes.contains(ValidationMode.DDL) && !modes.contains(ValidationMode.AUTO)) {
            return;
        }
        applyRelationalConstraints(factory, activationContext.getMetadata().getEntityBindings(), cfgService.getSettings(), serviceRegistry.requireService(JdbcServices.class).getDialect(), new ClassLoaderAccessImpl(null, serviceRegistry.getService(ClassLoaderService.class)));
    }
    
    public static void applyRelationalConstraints(final ValidatorFactory factory, final Collection<PersistentClass> persistentClasses, final Map<String, Object> settings, final Dialect dialect, final ClassLoaderAccess classLoaderAccess) {
        final Class<?>[] groupsArray = GroupsPerOperation.buildGroupsForOperation(GroupsPerOperation.Operation.DDL, settings, classLoaderAccess);
        final Set<Class<?>> groups = new HashSet<Class<?>>(Arrays.asList(groupsArray));
        for (final PersistentClass persistentClass : persistentClasses) {
            final String className = persistentClass.getClassName();
            if (className != null) {
                if (className.isEmpty()) {
                    continue;
                }
                Class<?> clazz;
                try {
                    clazz = classLoaderAccess.classForName(className);
                }
                catch (final ClassLoadingException e) {
                    throw new AssertionFailure("Entity class not found", e);
                }
                try {
                    applyDDL("", persistentClass, clazz, factory, groups, true, dialect);
                }
                catch (final Exception e2) {
                    TypeSafeActivator.LOG.unableToApplyConstraints(className, e2);
                }
            }
        }
    }
    
    private static void applyDDL(final String prefix, final PersistentClass persistentClass, final Class<?> clazz, final ValidatorFactory factory, final Set<Class<?>> groups, final boolean activateNotNull, final Dialect dialect) {
        final BeanDescriptor descriptor = factory.getValidator().getConstraintsForClass((Class)clazz);
        for (PropertyDescriptor propertyDesc : descriptor.getConstrainedProperties()) {
            final Property property = findPropertyByName(persistentClass, prefix + propertyDesc.getPropertyName());
            if (property != null) {
                final boolean hasNotNull = applyConstraints(propertyDesc.getConstraintDescriptors(), property, propertyDesc, groups, activateNotNull, dialect);
                if (!property.isComposite() || !propertyDesc.isCascaded()) {
                    continue;
                }
                final Component component = (Component)property.getValue();
                final boolean canSetNotNullOnColumns = activateNotNull && hasNotNull;
                applyDDL(prefix + propertyDesc.getPropertyName(), persistentClass, component.getComponentClass(), factory, groups, canSetNotNullOnColumns, dialect);
            }
        }
    }
    
    private static boolean applyConstraints(final Set<ConstraintDescriptor<?>> constraintDescriptors, final Property property, final PropertyDescriptor propertyDesc, final Set<Class<?>> groups, final boolean canApplyNotNull, final Dialect dialect) {
        boolean hasNotNull = false;
        for (final ConstraintDescriptor<?> descriptor : constraintDescriptors) {
            if (groups != null && Collections.disjoint(descriptor.getGroups(), groups)) {
                continue;
            }
            if (canApplyNotNull) {
                hasNotNull = (hasNotNull || applyNotNull(property, descriptor));
            }
            applyDigits(property, descriptor);
            applySize(property, descriptor, propertyDesc);
            applyMin(property, descriptor, dialect);
            applyMax(property, descriptor, dialect);
            applyLength(property, descriptor, propertyDesc);
            final boolean hasNotNullFromComposingConstraints = applyConstraints(descriptor.getComposingConstraints(), property, propertyDesc, null, canApplyNotNull, dialect);
            hasNotNull = (hasNotNull || hasNotNullFromComposingConstraints);
        }
        return hasNotNull;
    }
    
    private static void applyMin(final Property property, final ConstraintDescriptor<?> descriptor, final Dialect dialect) {
        if (Min.class.equals(descriptor.getAnnotation().annotationType())) {
            final ConstraintDescriptor<Min> minConstraint = (ConstraintDescriptor<Min>)descriptor;
            final long min = ((Min)minConstraint.getAnnotation()).value();
            for (Selectable selectable : property.getSelectables()) {
                if (selectable instanceof Column) {
                    final Column col = (Column)selectable;
                    final String checkConstraint = col.getQuotedName(dialect) + ">=" + min;
                    applySQLCheck(col, checkConstraint);
                }
            }
        }
    }
    
    private static void applyMax(final Property property, final ConstraintDescriptor<?> descriptor, final Dialect dialect) {
        if (Max.class.equals(descriptor.getAnnotation().annotationType())) {
            final ConstraintDescriptor<Max> maxConstraint = (ConstraintDescriptor<Max>)descriptor;
            final long max = ((Max)maxConstraint.getAnnotation()).value();
            for (Selectable selectable : property.getSelectables()) {
                if (selectable instanceof Column) {
                    final Column col = (Column)selectable;
                    final String checkConstraint = col.getQuotedName(dialect) + "<=" + max;
                    applySQLCheck(col, checkConstraint);
                }
            }
        }
    }
    
    private static void applySQLCheck(final Column col, final String checkConstraint) {
        for (final CheckConstraint constraint : col.getCheckConstraints()) {
            if (constraint.getConstraint().equalsIgnoreCase(checkConstraint)) {
                return;
            }
        }
        col.addCheckConstraint(new CheckConstraint(checkConstraint));
    }
    
    private static boolean applyNotNull(final Property property, final ConstraintDescriptor<?> descriptor) {
        boolean hasNotNull = false;
        final Class<? extends Annotation> annotationType = descriptor.getAnnotation().annotationType();
        if (NotNull.class.equals(annotationType) || NotEmpty.class.equals(annotationType) || NotBlank.class.equals(annotationType)) {
            if (!(property.getPersistentClass() instanceof SingleTableSubclass) && !property.isComposite()) {
                for (final Selectable selectable : property.getSelectables()) {
                    if (selectable instanceof Column) {
                        ((Column)selectable).setNullable(false);
                    }
                    else {
                        TypeSafeActivator.LOG.debugf("@NotNull was applied to attribute [%s] which is defined (at least partially) by formula(s); formula portions will be skipped", property.getName());
                    }
                }
            }
            hasNotNull = true;
        }
        property.setOptional(!hasNotNull);
        return hasNotNull;
    }
    
    private static void applyDigits(final Property property, final ConstraintDescriptor<?> descriptor) {
        if (Digits.class.equals(descriptor.getAnnotation().annotationType())) {
            final ConstraintDescriptor<Digits> digitsConstraint = (ConstraintDescriptor<Digits>)descriptor;
            final int integerDigits = ((Digits)digitsConstraint.getAnnotation()).integer();
            final int fractionalDigits = ((Digits)digitsConstraint.getAnnotation()).fraction();
            for (final Selectable selectable : property.getSelectables()) {
                if (selectable instanceof Column) {
                    final Column col = (Column)selectable;
                    col.setPrecision(integerDigits + fractionalDigits);
                    col.setScale(fractionalDigits);
                }
            }
        }
    }
    
    private static void applySize(final Property property, final ConstraintDescriptor<?> descriptor, final PropertyDescriptor propertyDescriptor) {
        if (Size.class.equals(descriptor.getAnnotation().annotationType()) && String.class.equals(propertyDescriptor.getElementClass())) {
            final ConstraintDescriptor<Size> sizeConstraint = (ConstraintDescriptor<Size>)descriptor;
            final int max = ((Size)sizeConstraint.getAnnotation()).max();
            for (final Column col : property.getColumns()) {
                if (max < Integer.MAX_VALUE) {
                    col.setLength(max);
                }
            }
        }
    }
    
    private static void applyLength(final Property property, final ConstraintDescriptor<?> descriptor, final PropertyDescriptor propertyDescriptor) {
        if ("ru.elementcraft.commons.__libraries__.org.hibernate.validator.constraints.Length".equals(descriptor.getAnnotation().annotationType().getName()) && String.class.equals(propertyDescriptor.getElementClass())) {
            final int max = descriptor.getAttributes().get("max");
            for (final Selectable selectable : property.getSelectables()) {
                if (selectable instanceof Column) {
                    final Column col = (Column)selectable;
                    if (max >= Integer.MAX_VALUE) {
                        continue;
                    }
                    col.setLength(max);
                }
            }
        }
    }
    
    private static Property findPropertyByName(final PersistentClass associatedClass, String propertyName) {
        Property property = null;
        final Property idProperty = associatedClass.getIdentifierProperty();
        final String idName = (idProperty != null) ? idProperty.getName() : null;
        try {
            if (propertyName == null || propertyName.isEmpty() || propertyName.equals(idName)) {
                property = idProperty;
            }
            else {
                if (propertyName.indexOf(idName) == 0) {
                    property = idProperty;
                    propertyName = propertyName.substring(idName.length() + 1);
                }
                final StringTokenizer st = new StringTokenizer(propertyName, ".", false);
                while (st.hasMoreElements()) {
                    final String element = (String)st.nextElement();
                    if (property == null) {
                        property = associatedClass.getProperty(element);
                    }
                    else {
                        if (!property.isComposite()) {
                            return null;
                        }
                        property = ((Component)property.getValue()).getProperty(element);
                    }
                }
            }
        }
        catch (final MappingException e) {
            try {
                if (associatedClass.getIdentifierMapper() == null) {
                    return null;
                }
                final StringTokenizer st2 = new StringTokenizer(propertyName, ".", false);
                while (st2.hasMoreElements()) {
                    final String element2 = (String)st2.nextElement();
                    if (property == null) {
                        property = associatedClass.getIdentifierMapper().getProperty(element2);
                    }
                    else {
                        if (!property.isComposite()) {
                            return null;
                        }
                        property = ((Component)property.getValue()).getProperty(element2);
                    }
                }
                return property;
            }
            catch (final MappingException ee) {
                return null;
            }
        }
        return property;
    }
    
    private static ValidatorFactory getValidatorFactory(final ActivationContext activationContext) {
        ValidatorFactory factory = resolveProvidedFactory(activationContext.getSessionFactory().getSessionFactoryOptions());
        if (factory != null) {
            return factory;
        }
        factory = resolveProvidedFactory(activationContext.getServiceRegistry().requireService(ConfigurationService.class));
        if (factory != null) {
            return factory;
        }
        try {
            return Validation.buildDefaultValidatorFactory();
        }
        catch (final Exception e) {
            throw new IntegrationException("Unable to build the default ValidatorFactory", e);
        }
    }
    
    private static ValidatorFactory resolveProvidedFactory(final SessionFactoryOptions options) {
        final Object validatorFactoryReference = options.getValidatorFactoryReference();
        if (validatorFactoryReference == null) {
            return null;
        }
        try {
            return (ValidatorFactory)validatorFactoryReference;
        }
        catch (final ClassCastException e) {
            throw new IntegrationException(String.format(Locale.ENGLISH, "ValidatorFactory reference (provided via %s) was not castable to %s : %s", SessionFactoryOptions.class.getName(), ValidatorFactory.class.getName(), validatorFactoryReference.getClass().getName()));
        }
    }
    
    private static ValidatorFactory resolveProvidedFactory(final ConfigurationService cfgService) {
        return cfgService.getSetting("javax.persistence.validation.factory", value -> {
            try {
                return (Object)value;
            }
            catch (final ClassCastException e) {
                new IntegrationException(String.format(Locale.ENGLISH, "ValidatorFactory reference (provided via `%s` setting) was not castable to %s : %s", "javax.persistence.validation.factory", ValidatorFactory.class.getName(), value.getClass().getName()));
                throw;
            }
        }, cfgService.getSetting("ru.elementcraft.commons.__libraries__.jakarta.persistence.validation.factory", value -> {
            try {
                return (Object)value;
            }
            catch (final ClassCastException e2) {
                new IntegrationException(String.format(Locale.ENGLISH, "ValidatorFactory reference (provided via `%s` setting) was not castable to %s : %s", "ru.elementcraft.commons.__libraries__.jakarta.persistence.validation.factory", ValidatorFactory.class.getName(), value.getClass().getName()));
                throw;
            }
        }, null));
    }
    
    static {
        LOG = Logger.getMessageLogger(CoreMessageLogger.class, TypeSafeActivator.class.getName());
    }
}
