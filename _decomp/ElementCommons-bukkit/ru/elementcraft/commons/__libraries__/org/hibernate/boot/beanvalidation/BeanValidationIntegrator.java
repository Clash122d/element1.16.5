// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.beanvalidation;

import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.SessionFactoryServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceRegistryImplementor;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoaderService;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.config.spi.ConfigurationService;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.BootstrapContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.Metadata;
import java.lang.reflect.Method;
import java.lang.reflect.InvocationTargetException;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.integrator.spi.Integrator;

public class BeanValidationIntegrator implements Integrator
{
    private static final CoreMessageLogger LOG;
    public static final String APPLY_CONSTRAINTS = "hibernate.validator.apply_to_ddl";
    public static final String JAKARTA_BV_CHECK_CLASS = "jakarta.validation.ConstraintViolation";
    public static final String MODE_PROPERTY = "javax.persistence.validation.mode";
    public static final String JAKARTA_MODE_PROPERTY = "ru.elementcraft.commons.__libraries__.jakarta.persistence.validation.mode";
    private static final String ACTIVATOR_CLASS_NAME = "ru.elementcraft.commons.__libraries__.org.hibernate.boot.beanvalidation.TypeSafeActivator";
    private static final String VALIDATE_SUPPLIED_FACTORY_METHOD_NAME = "validateSuppliedFactory";
    private static final String ACTIVATE_METHOD_NAME = "activate";
    
    public static void validateFactory(final Object object) {
        try {
            final Class<?> activatorClass = BeanValidationIntegrator.class.getClassLoader().loadClass("ru.elementcraft.commons.__libraries__.org.hibernate.boot.beanvalidation.TypeSafeActivator");
            try {
                final Method validateMethod = activatorClass.getMethod("validateSuppliedFactory", Object.class);
                try {
                    validateMethod.invoke(null, object);
                }
                catch (final InvocationTargetException e) {
                    if (e.getTargetException() instanceof HibernateException) {
                        throw (HibernateException)e.getTargetException();
                    }
                    throw new HibernateException("Unable to check validity of passed ValidatorFactory", e);
                }
                catch (final IllegalAccessException e2) {
                    throw new HibernateException("Unable to check validity of passed ValidatorFactory", e2);
                }
            }
            catch (final HibernateException e3) {
                throw e3;
            }
            catch (final Exception e4) {
                throw new HibernateException("Could not locate method needed for ValidatorFactory validation", e4);
            }
        }
        catch (final HibernateException e5) {
            throw e5;
        }
        catch (final Exception e6) {
            throw new HibernateException("Could not locate TypeSafeActivator class", e6);
        }
    }
    
    @Override
    public void integrate(final Metadata metadata, final BootstrapContext bootstrapContext, final SessionFactoryImplementor sessionFactory) {
        final ServiceRegistryImplementor serviceRegistry = sessionFactory.getServiceRegistry();
        final ConfigurationService cfgService = serviceRegistry.requireService(ConfigurationService.class);
        Object modeSetting = cfgService.getSettings().get("ru.elementcraft.commons.__libraries__.jakarta.persistence.validation.mode");
        if (modeSetting == null) {
            modeSetting = cfgService.getSettings().get("javax.persistence.validation.mode");
        }
        final Set<ValidationMode> modes = ValidationMode.getModes(modeSetting);
        if (modes.size() > 1) {
            BeanValidationIntegrator.LOG.multipleValidationModes(ValidationMode.loggable(modes));
        }
        if (modes.size() == 1 && modes.contains(ValidationMode.NONE)) {
            return;
        }
        final ClassLoaderService classLoaderService = serviceRegistry.requireService(ClassLoaderService.class);
        if (this.isBeanValidationApiAvailable(classLoaderService)) {
            try {
                final Class<?> typeSafeActivatorClass = this.loadTypeSafeActivatorClass(classLoaderService);
                final Method activateMethod = typeSafeActivatorClass.getMethod("activate", ActivationContext.class);
                final ActivationContext activationContext = new ActivationContext() {
                    @Override
                    public Set<ValidationMode> getValidationModes() {
                        return modes;
                    }
                    
                    @Override
                    public Metadata getMetadata() {
                        return metadata;
                    }
                    
                    @Override
                    public SessionFactoryImplementor getSessionFactory() {
                        return sessionFactory;
                    }
                    
                    @Override
                    public SessionFactoryServiceRegistry getServiceRegistry() {
                        return (SessionFactoryServiceRegistry)serviceRegistry;
                    }
                };
                try {
                    activateMethod.invoke(null, activationContext);
                }
                catch (final InvocationTargetException e) {
                    if (e.getTargetException() instanceof HibernateException) {
                        throw (HibernateException)e.getTargetException();
                    }
                    throw new IntegrationException("Error activating Bean Validation integration", e.getTargetException());
                }
                catch (final Exception e2) {
                    throw new IntegrationException("Error activating Bean Validation integration", e2);
                }
                return;
            }
            catch (final NoSuchMethodException e3) {
                throw new HibernateException("Unable to locate TypeSafeActivator#activate method", e3);
            }
        }
        this.validateMissingBeanValidationApi(modes);
    }
    
    private boolean isBeanValidationApiAvailable(final ClassLoaderService classLoaderService) {
        try {
            classLoaderService.classForName("jakarta.validation.ConstraintViolation");
        }
        catch (final Exception e) {
            return false;
        }
        return true;
    }
    
    private void validateMissingBeanValidationApi(final Set<ValidationMode> modes) {
        if (modes.contains(ValidationMode.CALLBACK)) {
            throw new IntegrationException("Bean Validation API was not available, but 'callback' validation was requested");
        }
        if (modes.contains(ValidationMode.DDL)) {
            throw new IntegrationException("Bean Validation API was not available, but 'ddl' validation was requested");
        }
    }
    
    private Class<?> loadTypeSafeActivatorClass(final ClassLoaderService classLoaderService) {
        try {
            return classLoaderService.classForName("ru.elementcraft.commons.__libraries__.org.hibernate.boot.beanvalidation.TypeSafeActivator");
        }
        catch (final Exception e) {
            throw new HibernateException("Unable to load TypeSafeActivator class", e);
        }
    }
    
    @Override
    public void disintegrate(final SessionFactoryImplementor sessionFactory, final SessionFactoryServiceRegistry serviceRegistry) {
    }
    
    static {
        LOG = Logger.getMessageLogger(CoreMessageLogger.class, BeanValidationIntegrator.class.getName());
    }
}
