// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.JAXBException;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.config.ConfigurationException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.internal.stax.JpaOrmXmlEventReader;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.UnsupportedOrmXsdVersionException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbEntityMappings;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.internal.stax.MappingEventReader;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.log.DeprecationLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.transform.HbmXmlTransformer;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.JaxbLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.xsd.MappingXsdSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmHibernateMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.internal.stax.HbmEventReader;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.spi.Binding;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.Origin;
import javax.xml.stream.events.StartElement;
import javax.xml.stream.XMLEventReader;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.config.spi.ConfigurationService;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceRegistryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoaderService;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.config.spi.StandardConverters;
import java.util.Objects;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.ResourceStreamLocator;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.JAXBContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.transform.UnsupportedFeatureHandling;
import java.util.function.Supplier;
import javax.xml.stream.XMLEventFactory;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.spi.BindableMappingDescriptor;

public class MappingBinder extends AbstractBinder<BindableMappingDescriptor>
{
    private static final Logger log;
    private final XMLEventFactory xmlEventFactory;
    private final Supplier<Options> optionsAccess;
    private final Supplier<UnsupportedFeatureHandling> unsupportedHandlingAccess;
    private JAXBContext hbmJaxbContext;
    private JAXBContext entityMappingsJaxbContext;
    public static final Options VALIDATING;
    public static final Options NON_VALIDATING;
    
    public MappingBinder(final ResourceStreamLocator resourceStreamLocator, final Supplier<Options> optionsAccess, final Supplier<UnsupportedFeatureHandling> unsupportedHandlingAccess) {
        super(resourceStreamLocator);
        this.xmlEventFactory = XMLEventFactory.newInstance();
        this.optionsAccess = optionsAccess;
        this.unsupportedHandlingAccess = unsupportedHandlingAccess;
    }
    
    private MappingBinder(final ResourceStreamLocator resourceStreamLocator, final Options options, final UnsupportedFeatureHandling unsupportedHandling) {
        this(resourceStreamLocator, () -> options, () -> unsupportedHandling);
    }
    
    public MappingBinder(final ResourceStreamLocator resourceStreamLocator, final Function<String, Object> settingsAccess) {
        ResourceStreamLocator resourceStreamLocator2;
        if (resourceStreamLocator == null) {
            final ClassLoader classLoader = MappingBinder.class.getClassLoader();
            Objects.requireNonNull(classLoader);
            resourceStreamLocator2 = classLoader::getResourceAsStream;
        }
        else {
            resourceStreamLocator2 = resourceStreamLocator;
        }
        super(resourceStreamLocator2);
        this.xmlEventFactory = XMLEventFactory.newInstance();
        if (settingsAccess == null) {
            this.optionsAccess = (() -> MappingBinder.VALIDATING);
            this.unsupportedHandlingAccess = (() -> UnsupportedFeatureHandling.ERROR);
        }
        else {
            this.optionsAccess = (Supplier<Options>)(() -> new Options() {
                final /* synthetic */ Function val$settingsAccess;
                
                @Override
                public boolean validateMappings() {
                    final Object setting = this.val$settingsAccess.apply("hibernate.validate_xml");
                    return setting != null && StandardConverters.BOOLEAN.convert(setting);
                }
                
                @Override
                public boolean transformHbmMappings() {
                    final Object setting = this.val$settingsAccess.apply("hibernate.transform_hbm_xml.enabled");
                    return setting != null && StandardConverters.BOOLEAN.convert(setting);
                }
            });
            this.unsupportedHandlingAccess = (() -> {
                final Object setting = settingsAccess.apply("hibernate.transform_hbm_xml.unsupported_feature_handling");
                return UnsupportedFeatureHandling.fromSetting(setting, UnsupportedFeatureHandling.ERROR);
            });
        }
    }
    
    public MappingBinder(final ServiceRegistry serviceRegistry) {
        this((ResourceStreamLocator)serviceRegistry.getService(ClassLoaderService.class), settingName -> {
            ConfigurationService configurationService;
            if (serviceRegistry instanceof ServiceRegistryImplementor) {
                final ServiceRegistryImplementor serviceRegistryImplementor = (ServiceRegistryImplementor)serviceRegistry;
                configurationService = serviceRegistryImplementor.fromRegistryOrChildren(ConfigurationService.class);
            }
            else {
                configurationService = serviceRegistry.getService(ConfigurationService.class);
            }
            return (configurationService == null) ? null : configurationService.getSettings().get(settingName);
        });
    }
    
    public MappingBinder(final ResourceStreamLocator resourceStreamLocator, final UnsupportedFeatureHandling unsupportedHandling) {
        this(resourceStreamLocator, new Options() {
            @Override
            public boolean validateMappings() {
                return false;
            }
            
            @Override
            public boolean transformHbmMappings() {
                return false;
            }
        }, unsupportedHandling);
    }
    
    public MappingBinder(final ResourceStreamLocator resourceStreamLocator, final Options options) {
        this(resourceStreamLocator, options, UnsupportedFeatureHandling.ERROR);
    }
    
    @Override
    public boolean isValidationEnabled() {
        return this.optionsAccess.get().validateMappings();
    }
    
    @Override
    protected <X extends BindableMappingDescriptor> Binding<X> doBind(final XMLEventReader staxEventReader, final StartElement rootElementStartEvent, final Origin origin) {
        final String rootElementLocalName = rootElementStartEvent.getName().getLocalPart();
        if ("hibernate-mapping".equals(rootElementLocalName)) {
            if (MappingBinder.log.isDebugEnabled()) {
                MappingBinder.log.debugf("Performing JAXB binding of hbm.xml document : %s", origin.toString());
            }
            final XMLEventReader hbmReader = new HbmEventReader(staxEventReader, this.xmlEventFactory);
            final JaxbHbmHibernateMapping hbmBindings = this.jaxb(hbmReader, MappingXsdSupport.INSTANCE.hbmXsd().getSchema(), this.hbmJaxbContext(), origin);
            if (this.optionsAccess.get().transformHbmMappings()) {
                JaxbLogger.JAXB_LOGGER.tracef("Performing on-the-fly hbm.xml -> mapping.xml transformation - %s ", origin);
                final JaxbHbmHibernateMapping hbmXmlMapping = hbmBindings;
                final Supplier<UnsupportedFeatureHandling> unsupportedHandlingAccess = this.unsupportedHandlingAccess;
                Objects.requireNonNull(unsupportedHandlingAccess);
                return new Binding<X>(HbmXmlTransformer.transform(hbmXmlMapping, origin, unsupportedHandlingAccess::get), origin);
            }
            DeprecationLogger.DEPRECATION_LOGGER.logDeprecatedHbmXmlProcessing(origin.getType(), origin.getName());
            return new Binding<X>((X)hbmBindings, origin);
        }
        else {
            assert "entity-mappings".equals(rootElementLocalName);
            try {
                MappingBinder.log.debugf("Performing JAXB binding of orm.xml document : %s", origin.toString());
                final XMLEventReader reader = new MappingEventReader(staxEventReader, this.xmlEventFactory);
                final JaxbEntityMappings bindingRoot = this.jaxb(reader, MappingXsdSupport.latestDescriptor().getSchema(), this.mappingJaxbContext(), origin);
                return new Binding<X>((X)bindingRoot, origin);
            }
            catch (final JpaOrmXmlEventReader.BadVersionException e) {
                throw new UnsupportedOrmXsdVersionException(e.getRequestedVersion(), origin);
            }
        }
    }
    
    private JAXBContext hbmJaxbContext() {
        if (this.hbmJaxbContext == null) {
            try {
                this.hbmJaxbContext = JAXBContext.newInstance(JaxbHbmHibernateMapping.class);
            }
            catch (final JAXBException e) {
                throw new ConfigurationException("Unable to build hbm.xml JAXBContext", e);
            }
        }
        return this.hbmJaxbContext;
    }
    
    @Internal
    public JAXBContext mappingJaxbContext() {
        if (this.entityMappingsJaxbContext == null) {
            try {
                this.entityMappingsJaxbContext = JAXBContext.newInstance(JaxbEntityMappings.class);
            }
            catch (final JAXBException e) {
                throw new ConfigurationException("Unable to build orm.xml JAXBContext", e);
            }
        }
        return this.entityMappingsJaxbContext;
    }
    
    static {
        log = Logger.getLogger(MappingBinder.class);
        VALIDATING = new Options() {
            @Override
            public boolean validateMappings() {
                return true;
            }
            
            @Override
            public boolean transformHbmMappings() {
                return false;
            }
        };
        NON_VALIDATING = new Options() {
            @Override
            public boolean validateMappings() {
                return true;
            }
            
            @Override
            public boolean transformHbmMappings() {
                return false;
            }
        };
    }
    
    public interface Options
    {
        boolean validateMappings();
        
        boolean transformHbmMappings();
    }
}
