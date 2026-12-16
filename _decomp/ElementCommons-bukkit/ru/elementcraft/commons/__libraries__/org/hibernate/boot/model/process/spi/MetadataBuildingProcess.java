// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.process.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.AuxiliaryDatabaseObject;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Sequence;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Namespace;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Table;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.spi.Binding;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmHibernateMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.spi.BindableMappingDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.Origin;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.SourceType;
import java.io.InputStream;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbEntityMappings;
import java.util.List;
import java.time.ZonedDateTime;
import java.time.OffsetDateTime;
import java.time.OffsetTime;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.spi.JavaTypeRegistry;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.internal.NamedBasicTypeImpl;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.sql.spi.DdlTypeRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicTypeRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.spi.JdbcTypeRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.StandardServiceRegistry;
import java.time.Instant;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.sql.DdlType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.sql.internal.DdlTypeImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.XmlAsStringJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JsonAsStringJdbcType;
import java.time.Duration;
import java.util.UUID;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.config.ConfigurationHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.TypeContributor;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcServices;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.StandardBasicTypes;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.CharacterArrayJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.ByteArrayJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.WrapperArrayHandling;
import ru.elementcraft.commons.__libraries__.org.hibernate.usertype.CompositeUserType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.AttributeConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.TypeContributions;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.internal.hbm.EntityHierarchySourceImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.internal.hbm.ModelBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.internal.hbm.MappingDocument;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.internal.hbm.EntityHierarchyBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.AdditionalJaxbMappingProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.AdditionalMappingContributions;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.AdditionalMappingContributor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.ResourceStreamLocator;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.internal.MappingBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.convert.spi.ConverterDescriptor;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataContributor;
import java.util.HashSet;
import java.util.Set;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.cfg.MetadataSourceType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.internal.hbm.HbmMetadataSourceProcessorImpl;
import ru.elementcraft.commons.__libraries__.org.jboss.jandex.IndexView;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.internal.annotations.AnnotationMetadataSourceProcessorImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.MetadataSourceProcessor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import java.util.function.Consumer;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.internal.MetadataBuildingContextRootImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoaderService;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.InFlightMetadataCollector;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.internal.InFlightMetadataCollectorImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.process.internal.ScanningCoordinator;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.config.spi.StandardConverters;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.config.spi.ConfigurationService;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.process.internal.ManagedResourcesImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.BootstrapContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.MetadataSources;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;

public class MetadataBuildingProcess
{
    private static final Logger log;
    
    public static MetadataImplementor build(final MetadataSources sources, final BootstrapContext bootstrapContext, final MetadataBuildingOptions options) {
        return complete(prepare(sources, bootstrapContext), bootstrapContext, options);
    }
    
    public static ManagedResources prepare(final MetadataSources sources, final BootstrapContext bootstrapContext) {
        final ManagedResourcesImpl managedResources = ManagedResourcesImpl.baseline(sources, bootstrapContext);
        final ConfigurationService configService = bootstrapContext.getServiceRegistry().requireService(ConfigurationService.class);
        final boolean xmlMappingEnabled = configService.getSetting("hibernate.xml_mapping_enabled", StandardConverters.BOOLEAN, true);
        ScanningCoordinator.INSTANCE.coordinateScan(managedResources, bootstrapContext, xmlMappingEnabled ? sources.getXmlMappingBinderAccess() : null);
        return managedResources;
    }
    
    public static MetadataImplementor complete(final ManagedResources managedResources, final BootstrapContext bootstrapContext, final MetadataBuildingOptions options) {
        final InFlightMetadataCollectorImpl metadataCollector = new InFlightMetadataCollectorImpl(bootstrapContext, options);
        handleTypes(bootstrapContext, options, metadataCollector);
        final ClassLoaderService classLoaderService = options.getServiceRegistry().requireService(ClassLoaderService.class);
        final MetadataBuildingContextRootImpl rootMetadataBuildingContext = new MetadataBuildingContextRootImpl("orm", bootstrapContext, options, metadataCollector);
        final Collection<ConverterDescriptor> attributeConverterDescriptors = managedResources.getAttributeConverterDescriptors();
        final InFlightMetadataCollectorImpl obj = metadataCollector;
        Objects.requireNonNull(obj);
        attributeConverterDescriptors.forEach(obj::addAttributeConverter);
        bootstrapContext.getTypeConfiguration().scope(rootMetadataBuildingContext);
        final IndexView jandexView = bootstrapContext.getJandexView();
        final MetadataSourceProcessor processor = new MetadataSourceProcessor() {
            private final MetadataSourceProcessor hbmProcessor = options.isXmlMappingEnabled() ? new HbmMetadataSourceProcessorImpl(managedResources, rootMetadataBuildingContext) : new NoOpMetadataSourceProcessorImpl();
            private final AnnotationMetadataSourceProcessorImpl annotationProcessor = new AnnotationMetadataSourceProcessorImpl(managedResources, rootMetadataBuildingContext, jandexView);
            
            @Override
            public void prepare() {
                this.hbmProcessor.prepare();
                this.annotationProcessor.prepare();
            }
            
            @Override
            public void processTypeDefinitions() {
                this.hbmProcessor.processTypeDefinitions();
                this.annotationProcessor.processTypeDefinitions();
            }
            
            @Override
            public void processQueryRenames() {
                this.hbmProcessor.processQueryRenames();
                this.annotationProcessor.processQueryRenames();
            }
            
            @Override
            public void processNamedQueries() {
                this.hbmProcessor.processNamedQueries();
                this.annotationProcessor.processNamedQueries();
            }
            
            @Override
            public void processAuxiliaryDatabaseObjectDefinitions() {
                this.hbmProcessor.processAuxiliaryDatabaseObjectDefinitions();
                this.annotationProcessor.processAuxiliaryDatabaseObjectDefinitions();
            }
            
            @Override
            public void processIdentifierGenerators() {
                this.hbmProcessor.processIdentifierGenerators();
                this.annotationProcessor.processIdentifierGenerators();
            }
            
            @Override
            public void processFilterDefinitions() {
                this.hbmProcessor.processFilterDefinitions();
                this.annotationProcessor.processFilterDefinitions();
            }
            
            @Override
            public void processFetchProfiles() {
                this.hbmProcessor.processFetchProfiles();
                this.annotationProcessor.processFetchProfiles();
            }
            
            @Override
            public void prepareForEntityHierarchyProcessing() {
                for (final MetadataSourceType metadataSourceType : options.getSourceProcessOrdering()) {
                    if (metadataSourceType == MetadataSourceType.HBM) {
                        this.hbmProcessor.prepareForEntityHierarchyProcessing();
                    }
                    if (metadataSourceType == MetadataSourceType.CLASS) {
                        this.annotationProcessor.prepareForEntityHierarchyProcessing();
                    }
                }
            }
            
            @Override
            public void processEntityHierarchies(final Set<String> processedEntityNames) {
                for (final MetadataSourceType metadataSourceType : options.getSourceProcessOrdering()) {
                    if (metadataSourceType == MetadataSourceType.HBM) {
                        this.hbmProcessor.processEntityHierarchies(processedEntityNames);
                    }
                    if (metadataSourceType == MetadataSourceType.CLASS) {
                        this.annotationProcessor.processEntityHierarchies(processedEntityNames);
                    }
                }
            }
            
            @Override
            public void postProcessEntityHierarchies() {
                for (final MetadataSourceType metadataSourceType : options.getSourceProcessOrdering()) {
                    if (metadataSourceType == MetadataSourceType.HBM) {
                        this.hbmProcessor.postProcessEntityHierarchies();
                    }
                    if (metadataSourceType == MetadataSourceType.CLASS) {
                        this.annotationProcessor.postProcessEntityHierarchies();
                    }
                }
            }
            
            @Override
            public void processResultSetMappings() {
                this.hbmProcessor.processResultSetMappings();
                this.annotationProcessor.processResultSetMappings();
            }
            
            @Override
            public void finishUp() {
                this.hbmProcessor.finishUp();
                this.annotationProcessor.finishUp();
            }
        };
        processor.prepare();
        processor.processTypeDefinitions();
        processor.processQueryRenames();
        processor.processAuxiliaryDatabaseObjectDefinitions();
        processor.processIdentifierGenerators();
        processor.processFilterDefinitions();
        processor.processFetchProfiles();
        final Set<String> processedEntityNames = new HashSet<String>();
        processor.prepareForEntityHierarchyProcessing();
        processor.processEntityHierarchies(processedEntityNames);
        processor.postProcessEntityHierarchies();
        processor.processResultSetMappings();
        for (final MetadataContributor contributor : classLoaderService.loadJavaServices(MetadataContributor.class)) {
            MetadataBuildingProcess.log.tracef("Calling MetadataContributor : %s", contributor);
            contributor.contribute(metadataCollector, jandexView);
        }
        metadataCollector.processSecondPasses(rootMetadataBuildingContext);
        processor.processNamedQueries();
        processor.finishUp();
        processAdditionalMappingContributions(metadataCollector, options, classLoaderService, rootMetadataBuildingContext);
        processAdditionalJaxbMappingProducer(metadataCollector, options, jandexView, classLoaderService, rootMetadataBuildingContext);
        applyExtraQueryImports(managedResources, metadataCollector);
        return metadataCollector.buildMetadataInstance(rootMetadataBuildingContext);
    }
    
    private static void processAdditionalMappingContributions(final InFlightMetadataCollectorImpl metadataCollector, final MetadataBuildingOptions options, final ClassLoaderService classLoaderService, final MetadataBuildingContextRootImpl rootMetadataBuildingContext) {
        MappingBinder mappingBinder;
        if (options.isXmlMappingEnabled()) {
            mappingBinder = new MappingBinder(classLoaderService, new MappingBinder.Options() {
                @Override
                public boolean validateMappings() {
                    return false;
                }
                
                @Override
                public boolean transformHbmMappings() {
                    return false;
                }
            });
        }
        else {
            mappingBinder = null;
        }
        final AdditionalMappingContributionsImpl contributions = new AdditionalMappingContributionsImpl(metadataCollector, options, mappingBinder, rootMetadataBuildingContext);
        final Collection<AdditionalMappingContributor> additionalMappingContributors = classLoaderService.loadJavaServices(AdditionalMappingContributor.class);
        additionalMappingContributors.forEach(contributor -> {
            contributions.setCurrentContributor(contributor.getContributorName());
            try {
                contributor.contribute(contributions, metadataCollector, classLoaderService, rootMetadataBuildingContext);
            }
            finally {
                contributions.setCurrentContributor(null);
            }
            return;
        });
        contributions.complete();
    }
    
    private static void processAdditionalJaxbMappingProducer(final InFlightMetadataCollectorImpl metadataCollector, final MetadataBuildingOptions options, final IndexView jandexView, final ClassLoaderService classLoaderService, final MetadataBuildingContextRootImpl rootMetadataBuildingContext) {
        if (options.isXmlMappingEnabled()) {
            final Iterable<AdditionalJaxbMappingProducer> producers = classLoaderService.loadJavaServices(AdditionalJaxbMappingProducer.class);
            if (producers != null) {
                final EntityHierarchyBuilder hierarchyBuilder = new EntityHierarchyBuilder();
                final MappingBinder mappingBinder = new MappingBinder(classLoaderService, new MappingBinder.Options() {
                    @Override
                    public boolean validateMappings() {
                        return false;
                    }
                    
                    @Override
                    public boolean transformHbmMappings() {
                        return false;
                    }
                });
                for (final AdditionalJaxbMappingProducer producer : producers) {
                    MetadataBuildingProcess.log.tracef("Calling AdditionalJaxbMappingProducer : %s", producer);
                    final Collection<MappingDocument> additionalMappings = producer.produceAdditionalMappings(metadataCollector, jandexView, mappingBinder, rootMetadataBuildingContext);
                    for (final MappingDocument mappingDocument : additionalMappings) {
                        hierarchyBuilder.indexMappingDocument(mappingDocument);
                    }
                }
                final ModelBinder binder = ModelBinder.prepare(rootMetadataBuildingContext);
                for (final EntityHierarchySourceImpl entityHierarchySource : hierarchyBuilder.buildHierarchies()) {
                    binder.bindEntityHierarchy(entityHierarchySource);
                }
            }
        }
    }
    
    private static void applyExtraQueryImports(final ManagedResources managedResources, final InFlightMetadataCollectorImpl metadataCollector) {
        final Map<String, Class<?>> extraQueryImports = managedResources.getExtraQueryImports();
        if (extraQueryImports == null || extraQueryImports.isEmpty()) {
            return;
        }
        for (final Map.Entry<String, Class<?>> entry : extraQueryImports.entrySet()) {
            metadataCollector.addImport(entry.getKey(), entry.getValue().getName());
        }
    }
    
    private static void handleTypes(final BootstrapContext bootstrapContext, final MetadataBuildingOptions options, final InFlightMetadataCollector metadataCollector) {
        final ClassLoaderService classLoaderService = options.getServiceRegistry().requireService(ClassLoaderService.class);
        final TypeConfiguration typeConfiguration = bootstrapContext.getTypeConfiguration();
        final StandardServiceRegistry serviceRegistry = bootstrapContext.getServiceRegistry();
        final JdbcTypeRegistry jdbcTypeRegistry = typeConfiguration.getJdbcTypeRegistry();
        final TypeContributions typeContributions = new TypeContributions() {
            @Override
            public TypeConfiguration getTypeConfiguration() {
                return typeConfiguration;
            }
            
            @Override
            public void contributeAttributeConverter(final Class<? extends AttributeConverter<?, ?>> converterClass) {
                metadataCollector.getConverterRegistry().addAttributeConverter(converterClass);
            }
            
            @Override
            public void contributeType(final CompositeUserType<?> type) {
                options.getCompositeUserTypes().add(type);
            }
        };
        if (options.getWrapperArrayHandling() == WrapperArrayHandling.LEGACY) {
            typeConfiguration.getJavaTypeRegistry().addDescriptor(ByteArrayJavaType.INSTANCE);
            typeConfiguration.getJavaTypeRegistry().addDescriptor(CharacterArrayJavaType.INSTANCE);
            final BasicTypeRegistry basicTypeRegistry = typeConfiguration.getBasicTypeRegistry();
            basicTypeRegistry.addTypeReferenceRegistrationKey(StandardBasicTypes.CHARACTER_ARRAY.getName(), Character[].class.getName(), "Character[]");
            basicTypeRegistry.addTypeReferenceRegistrationKey(StandardBasicTypes.BINARY_WRAPPER.getName(), Byte[].class.getName(), "Byte[]");
        }
        final Dialect dialect = options.getServiceRegistry().requireService(JdbcServices.class).getDialect();
        dialect.contribute(typeContributions, options.getServiceRegistry());
        final JdbcType dialectArrayDescriptor = jdbcTypeRegistry.findDescriptor(2003);
        for (final TypeContributor contributor : classLoaderService.loadJavaServices(TypeContributor.class)) {
            contributor.contribute(typeContributions, options.getServiceRegistry());
        }
        final int preferredSqlTypeCodeForUuid = ConfigurationHelper.getPreferredSqlTypeCodeForUuid(serviceRegistry);
        if (preferredSqlTypeCodeForUuid != 3000) {
            adaptToPreferredSqlTypeCode(typeConfiguration, jdbcTypeRegistry, preferredSqlTypeCodeForUuid, UUID.class, StandardBasicTypes.UUID.getName(), "ru.elementcraft.commons.__libraries__.org.hibernate.type.PostgresUUIDType", "uuid", "pg-uuid");
        }
        else {
            addFallbackIfNecessary(jdbcTypeRegistry, 3000, -2);
        }
        final int preferredSqlTypeCodeForArray = ConfigurationHelper.getPreferredSqlTypeCodeForArray(serviceRegistry);
        if (preferredSqlTypeCodeForArray != 2003) {
            adaptToPreferredSqlTypeCode(jdbcTypeRegistry, dialectArrayDescriptor, 2003, preferredSqlTypeCodeForArray);
        }
        else {
            addFallbackIfNecessary(jdbcTypeRegistry, 2003, -3);
        }
        final int preferredSqlTypeCodeForDuration = ConfigurationHelper.getPreferredSqlTypeCodeForDuration(serviceRegistry);
        if (preferredSqlTypeCodeForDuration != 3100) {
            adaptToPreferredSqlTypeCode(typeConfiguration, jdbcTypeRegistry, preferredSqlTypeCodeForDuration, Duration.class, StandardBasicTypes.DURATION.getName(), "ru.elementcraft.commons.__libraries__.org.hibernate.type.DurationType");
        }
        else {
            addFallbackIfNecessary(jdbcTypeRegistry, 3100, 3015);
        }
        addFallbackIfNecessary(jdbcTypeRegistry, 3002, -3);
        addFallbackIfNecessary(jdbcTypeRegistry, 3200, -3);
        addFallbackIfNecessary(jdbcTypeRegistry, 3201, -3);
        addFallbackIfNecessary(jdbcTypeRegistry, 3250, 3200);
        jdbcTypeRegistry.addDescriptorIfAbsent(JsonAsStringJdbcType.VARCHAR_INSTANCE);
        jdbcTypeRegistry.addDescriptorIfAbsent(XmlAsStringJdbcType.VARCHAR_INSTANCE);
        addFallbackIfNecessary(jdbcTypeRegistry, 3004, 2004);
        addFallbackIfNecessary(jdbcTypeRegistry, 3005, 2005);
        addFallbackIfNecessary(jdbcTypeRegistry, 3006, 2011);
        final DdlTypeRegistry ddlTypeRegistry = typeConfiguration.getDdlTypeRegistry();
        final DdlType geometryType = ddlTypeRegistry.getDescriptor(3200);
        if (geometryType != null) {
            ddlTypeRegistry.addDescriptorIfAbsent(new DdlTypeImpl(3250, geometryType.getTypeName(null, null, (Integer)null), dialect));
        }
        typeConfiguration.addBasicTypeRegistrationContributions(options.getBasicTypeRegistrations());
        for (final CompositeUserType<?> compositeUserType : options.getCompositeUserTypes()) {
            metadataCollector.registerCompositeUserType(compositeUserType.returnedClass(), compositeUserType.getClass());
        }
        final JdbcType timestampWithTimeZoneOverride = getTimestampWithTimeZoneOverride(options, jdbcTypeRegistry);
        if (timestampWithTimeZoneOverride != null) {
            adaptTimestampTypesToDefaultTimeZoneStorage(typeConfiguration, timestampWithTimeZoneOverride);
        }
        final JdbcType timeWithTimeZoneOverride = getTimeWithTimeZoneOverride(options, jdbcTypeRegistry);
        if (timeWithTimeZoneOverride != null) {
            adaptTimeTypesToDefaultTimeZoneStorage(typeConfiguration, timeWithTimeZoneOverride);
        }
        final int preferredSqlTypeCodeForInstant = ConfigurationHelper.getPreferredSqlTypeCodeForInstant(serviceRegistry);
        if (preferredSqlTypeCodeForInstant != 3003) {
            adaptToPreferredSqlTypeCode(typeConfiguration, jdbcTypeRegistry, preferredSqlTypeCodeForInstant, Instant.class, StandardBasicTypes.INSTANT.getName(), "ru.elementcraft.commons.__libraries__.org.hibernate.type.InstantType", "instant");
        }
    }
    
    private static void adaptToPreferredSqlTypeCode(final JdbcTypeRegistry jdbcTypeRegistry, final JdbcType dialectUuidDescriptor, final int defaultSqlTypeCode, final int preferredSqlTypeCode) {
        if (jdbcTypeRegistry.findDescriptor(defaultSqlTypeCode) == dialectUuidDescriptor) {
            jdbcTypeRegistry.addDescriptor(defaultSqlTypeCode, jdbcTypeRegistry.getDescriptor(preferredSqlTypeCode));
        }
    }
    
    private static void adaptToPreferredSqlTypeCode(final TypeConfiguration typeConfiguration, final JdbcTypeRegistry jdbcTypeRegistry, final int preferredSqlTypeCode, final Class<?> javaType, final String name, final String... additionalKeys) {
        final JavaTypeRegistry javaTypeRegistry = typeConfiguration.getJavaTypeRegistry();
        final BasicTypeRegistry basicTypeRegistry = typeConfiguration.getBasicTypeRegistry();
        final BasicType<?> basicType = new NamedBasicTypeImpl<Object>(javaTypeRegistry.getDescriptor(javaType), jdbcTypeRegistry.getDescriptor(preferredSqlTypeCode), name);
        final String[] keys = Arrays.copyOf(additionalKeys, additionalKeys.length + 2);
        keys[additionalKeys.length] = javaType.getSimpleName();
        keys[additionalKeys.length + 1] = javaType.getName();
        basicTypeRegistry.register(basicType, keys);
    }
    
    private static void adaptTimeTypesToDefaultTimeZoneStorage(final TypeConfiguration typeConfiguration, final JdbcType timestampWithTimeZoneOverride) {
        final JavaTypeRegistry javaTypeRegistry = typeConfiguration.getJavaTypeRegistry();
        final BasicTypeRegistry basicTypeRegistry = typeConfiguration.getBasicTypeRegistry();
        final BasicType<?> offsetDateTimeType = new NamedBasicTypeImpl<Object>(javaTypeRegistry.getDescriptor(OffsetTime.class), timestampWithTimeZoneOverride, "OffsetTime");
        basicTypeRegistry.register(offsetDateTimeType, "ru.elementcraft.commons.__libraries__.org.hibernate.type.OffsetTimeType", OffsetTime.class.getSimpleName(), OffsetTime.class.getName());
    }
    
    private static void adaptTimestampTypesToDefaultTimeZoneStorage(final TypeConfiguration typeConfiguration, final JdbcType timestampWithTimeZoneOverride) {
        final JavaTypeRegistry javaTypeRegistry = typeConfiguration.getJavaTypeRegistry();
        final BasicTypeRegistry basicTypeRegistry = typeConfiguration.getBasicTypeRegistry();
        final BasicType<?> offsetDateTimeType = new NamedBasicTypeImpl<Object>(javaTypeRegistry.getDescriptor(OffsetDateTime.class), timestampWithTimeZoneOverride, "OffsetDateTime");
        final BasicType<?> zonedDateTimeType = new NamedBasicTypeImpl<Object>(javaTypeRegistry.getDescriptor(ZonedDateTime.class), timestampWithTimeZoneOverride, "ZonedDateTime");
        basicTypeRegistry.register(offsetDateTimeType, "ru.elementcraft.commons.__libraries__.org.hibernate.type.OffsetDateTimeType", OffsetDateTime.class.getSimpleName(), OffsetDateTime.class.getName());
        basicTypeRegistry.register(zonedDateTimeType, "ru.elementcraft.commons.__libraries__.org.hibernate.type.ZonedDateTimeType", ZonedDateTime.class.getSimpleName(), ZonedDateTime.class.getName());
    }
    
    private static JdbcType getTimeWithTimeZoneOverride(final MetadataBuildingOptions options, final JdbcTypeRegistry jdbcTypeRegistry) {
        switch (options.getDefaultTimeZoneStorage()) {
            case NORMALIZE: {
                return jdbcTypeRegistry.getDescriptor(92);
            }
            case NORMALIZE_UTC: {
                return jdbcTypeRegistry.getDescriptor(3007);
            }
            default: {
                return null;
            }
        }
    }
    
    private static JdbcType getTimestampWithTimeZoneOverride(final MetadataBuildingOptions options, final JdbcTypeRegistry jdbcTypeRegistry) {
        switch (options.getDefaultTimeZoneStorage()) {
            case NORMALIZE: {
                return jdbcTypeRegistry.getDescriptor(93);
            }
            case NORMALIZE_UTC: {
                return jdbcTypeRegistry.getDescriptor(3003);
            }
            default: {
                return null;
            }
        }
    }
    
    private static void addFallbackIfNecessary(final JdbcTypeRegistry jdbcTypeRegistry, final int typeCode, final int fallbackTypeCode) {
        if (!jdbcTypeRegistry.hasRegisteredDescriptor(typeCode)) {
            jdbcTypeRegistry.addDescriptor(typeCode, jdbcTypeRegistry.getDescriptor(fallbackTypeCode));
        }
    }
    
    static {
        log = Logger.getLogger(MetadataBuildingProcess.class);
    }
    
    private static class AdditionalMappingContributionsImpl implements AdditionalMappingContributions
    {
        private final InFlightMetadataCollectorImpl metadataCollector;
        private final MetadataBuildingOptions options;
        private final MappingBinder mappingBinder;
        private final MetadataBuildingContextRootImpl rootMetadataBuildingContext;
        private final EntityHierarchyBuilder hierarchyBuilder;
        private List<Class<?>> additionalEntityClasses;
        private List<JaxbEntityMappings> additionalJaxbMappings;
        private boolean extraHbmXml;
        private String currentContributor;
        
        public AdditionalMappingContributionsImpl(final InFlightMetadataCollectorImpl metadataCollector, final MetadataBuildingOptions options, final MappingBinder mappingBinder, final MetadataBuildingContextRootImpl rootMetadataBuildingContext) {
            this.hierarchyBuilder = new EntityHierarchyBuilder();
            this.extraHbmXml = false;
            this.metadataCollector = metadataCollector;
            this.options = options;
            this.mappingBinder = mappingBinder;
            this.rootMetadataBuildingContext = rootMetadataBuildingContext;
        }
        
        public void setCurrentContributor(final String contributor) {
            this.currentContributor = ((contributor == null) ? "orm" : contributor);
        }
        
        @Override
        public void contributeEntity(final Class<?> entityType) {
            if (this.additionalEntityClasses == null) {
                this.additionalEntityClasses = new ArrayList<Class<?>>();
            }
            this.additionalEntityClasses.add(entityType);
        }
        
        @Override
        public void contributeBinding(final InputStream xmlStream) {
            final Origin origin = new Origin(SourceType.INPUT_STREAM, null);
            final Binding<BindableMappingDescriptor> binding = this.mappingBinder.bind(xmlStream, origin);
            final BindableMappingDescriptor bindingRoot = binding.getRoot();
            if (bindingRoot instanceof JaxbHbmHibernateMapping) {
                this.contributeBinding((JaxbHbmHibernateMapping)bindingRoot);
            }
            else {
                this.contributeBinding((JaxbEntityMappings)bindingRoot);
            }
        }
        
        @Override
        public void contributeBinding(final JaxbEntityMappings mappingJaxbBinding) {
            if (!this.options.isXmlMappingEnabled()) {
                return;
            }
            if (this.additionalJaxbMappings == null) {
                this.additionalJaxbMappings = new ArrayList<JaxbEntityMappings>();
            }
            this.additionalJaxbMappings.add(mappingJaxbBinding);
        }
        
        @Override
        public void contributeBinding(final JaxbHbmHibernateMapping hbmJaxbBinding) {
            if (!this.options.isXmlMappingEnabled()) {
                return;
            }
            this.extraHbmXml = true;
            this.hierarchyBuilder.indexMappingDocument(new MappingDocument(this.currentContributor, hbmJaxbBinding, new Origin(SourceType.OTHER, null), this.rootMetadataBuildingContext));
        }
        
        @Override
        public void contributeTable(final Table table) {
            final Namespace namespace = this.metadataCollector.getDatabase().locateNamespace(table.getCatalogIdentifier(), table.getSchemaIdentifier());
            namespace.registerTable(table.getNameIdentifier(), table);
            this.metadataCollector.addTableNameBinding(table.getNameIdentifier(), table);
        }
        
        @Override
        public void contributeSequence(final Sequence sequence) {
            final Namespace namespace = this.metadataCollector.getDatabase().locateNamespace(sequence.getName().getCatalogName(), sequence.getName().getSchemaName());
            namespace.registerSequence(sequence.getName().getSequenceName(), sequence);
        }
        
        @Override
        public void contributeAuxiliaryDatabaseObject(final AuxiliaryDatabaseObject auxiliaryDatabaseObject) {
            this.metadataCollector.addAuxiliaryDatabaseObject(auxiliaryDatabaseObject);
        }
        
        public void complete() {
            if (this.additionalEntityClasses != null || this.additionalJaxbMappings != null) {
                AnnotationMetadataSourceProcessorImpl.processAdditionalMappings(this.additionalEntityClasses, this.additionalJaxbMappings, this.rootMetadataBuildingContext);
            }
            if (this.extraHbmXml) {
                final ModelBinder binder = ModelBinder.prepare(this.rootMetadataBuildingContext);
                for (final EntityHierarchySourceImpl entityHierarchySource : this.hierarchyBuilder.buildHierarchies()) {
                    binder.bindEntityHierarchy(entityHierarchySource);
                }
            }
        }
    }
}
