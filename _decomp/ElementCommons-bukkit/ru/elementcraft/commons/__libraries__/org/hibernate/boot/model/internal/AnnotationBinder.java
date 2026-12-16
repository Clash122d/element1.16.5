// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.InheritanceType;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.MetadataSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.SecondPass;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.FetchMode;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.FetchType;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.FetchProfiles;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.FetchProfile;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.ReflectionManager;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.convert.spi.RegisteredConversion;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.ConverterRegistrations;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.ConverterRegistration;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.TypeRegistrations;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.TypeRegistration;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.CompositeTypeRegistrations;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.CompositeTypeRegistration;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.EmbeddableInstantiatorRegistrations;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.EmbeddableInstantiatorRegistration;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.BasicJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.internal.FallbackBeanInstanceProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.CollectionTypeRegistrations;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.CollectionTypeRegistration;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.JdbcTypeRegistrations;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.JdbcTypeRegistration;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.JavaTypeRegistrations;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.JavaTypeRegistration;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.spi.ManagedBeanRegistry;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Inheritance;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Table;
import ru.elementcraft.commons.__libraries__.org.hibernate.AnnotationException;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Entity;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.MappedSuperclass;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Imported;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XClass;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.NamedNativeQueries;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.NamedQueries;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.SqlResultSetMappings;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.GenericGenerators;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.GenericGenerator;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XPackage;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XAnnotatedElement;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoaderService;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.IdentifierGeneratorDefinition;
import java.util.Iterator;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.NamedStoredProcedureQueries;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.NamedStoredProcedureQuery;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.SqlResultSetMapping;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.NamedNativeQuery;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.NamedQuery;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.SequenceGenerators;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TableGenerators;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TableGenerator;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.SequenceGenerator;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;

public final class AnnotationBinder
{
    private static final CoreMessageLogger LOG;
    
    private AnnotationBinder() {
    }
    
    public static void bindDefaults(final MetadataBuildingContext context) {
        final Map<?, ?> defaults = context.getBootstrapContext().getReflectionManager().getDefaults();
        final List<SequenceGenerator> generators = (List<SequenceGenerator>)defaults.get(SequenceGenerator.class);
        if (generators != null) {
            for (final SequenceGenerator sequenceGenerator : generators) {
                final IdentifierGeneratorDefinition idGen = GeneratorBinder.buildIdGenerator(sequenceGenerator, context);
                if (idGen != null) {
                    context.getMetadataCollector().addDefaultIdentifierGenerator(idGen);
                }
            }
        }
        final List<TableGenerator> generators2 = (List<TableGenerator>)defaults.get(TableGenerator.class);
        if (generators2 != null) {
            for (final TableGenerator tableGenerator : generators2) {
                final IdentifierGeneratorDefinition idGen = GeneratorBinder.buildIdGenerator(tableGenerator, context);
                if (idGen != null) {
                    context.getMetadataCollector().addDefaultIdentifierGenerator(idGen);
                }
            }
        }
        final List<TableGenerators> generators3 = (List<TableGenerators>)defaults.get(TableGenerators.class);
        if (generators3 != null) {
            generators3.forEach(tableGenerators -> {
                tableGenerators.value();
                final TableGenerator[] array;
                int i = 0;
                for (int length = array.length; i < length; ++i) {
                    final TableGenerator tableGenerator2 = array[i];
                    final IdentifierGeneratorDefinition idGen2 = GeneratorBinder.buildIdGenerator(tableGenerator2, context);
                    if (idGen2 != null) {
                        context.getMetadataCollector().addDefaultIdentifierGenerator(idGen2);
                    }
                }
                return;
            });
        }
        final List<SequenceGenerators> generators4 = (List<SequenceGenerators>)defaults.get(SequenceGenerators.class);
        if (generators4 != null) {
            generators4.forEach(sequenceGenerators -> {
                sequenceGenerators.value();
                final SequenceGenerator[] array2;
                int j = 0;
                for (int length2 = array2.length; j < length2; ++j) {
                    final SequenceGenerator sequenceGenerator2 = array2[j];
                    final IdentifierGeneratorDefinition idGen3 = GeneratorBinder.buildIdGenerator(sequenceGenerator2, context);
                    if (idGen3 != null) {
                        context.getMetadataCollector().addDefaultIdentifierGenerator(idGen3);
                    }
                }
                return;
            });
        }
        final List<NamedQuery> queries = (List<NamedQuery>)defaults.get(NamedQuery.class);
        if (queries != null) {
            for (final NamedQuery ann : queries) {
                QueryBinder.bindQuery(ann, context, true);
            }
        }
        final List<NamedNativeQuery> nativeQueries = (List<NamedNativeQuery>)defaults.get(NamedNativeQuery.class);
        if (nativeQueries != null) {
            for (final NamedNativeQuery ann2 : nativeQueries) {
                QueryBinder.bindNativeQuery(ann2, context, true);
            }
        }
        final List<SqlResultSetMapping> mappings = (List<SqlResultSetMapping>)defaults.get(SqlResultSetMapping.class);
        if (mappings != null) {
            for (final SqlResultSetMapping annotation : mappings) {
                QueryBinder.bindSqlResultSetMapping(annotation, context, true);
            }
        }
        final List<NamedStoredProcedureQuery> storedProcedureQueries = (List<NamedStoredProcedureQuery>)defaults.get(NamedStoredProcedureQuery.class);
        if (storedProcedureQueries != null) {
            for (final NamedStoredProcedureQuery annotation2 : storedProcedureQueries) {
                bindNamedStoredProcedureQuery(annotation2, context, true);
            }
        }
        final List<NamedStoredProcedureQueries> storedProcedureQueries2 = (List<NamedStoredProcedureQueries>)defaults.get(NamedStoredProcedureQueries.class);
        if (storedProcedureQueries2 != null) {
            for (final NamedStoredProcedureQueries annotation3 : storedProcedureQueries2) {
                bindNamedStoredProcedureQueries(annotation3, context, true);
            }
        }
    }
    
    public static void bindPackage(final ClassLoaderService cls, final String packageName, final MetadataBuildingContext context) {
        final Package pack = cls.packageForNameOrNull(packageName);
        if (pack == null) {
            return;
        }
        final XPackage annotatedPackage = context.getBootstrapContext().getReflectionManager().toXPackage(pack);
        handleIdGenerators(annotatedPackage, context);
        bindTypeDescriptorRegistrations(annotatedPackage, context);
        bindEmbeddableInstantiatorRegistrations(annotatedPackage, context);
        bindUserTypeRegistrations(annotatedPackage, context);
        bindCompositeUserTypeRegistrations(annotatedPackage, context);
        bindConverterRegistrations(annotatedPackage, context);
        bindGenericGenerators(annotatedPackage, context);
        bindQueries(annotatedPackage, context);
        FilterDefBinder.bindFilterDefs(annotatedPackage, context);
    }
    
    private static void handleIdGenerators(final XPackage annotatedPackage, final MetadataBuildingContext context) {
        if (annotatedPackage.isAnnotationPresent(SequenceGenerator.class)) {
            final SequenceGenerator sequenceGenerator = annotatedPackage.getAnnotation(SequenceGenerator.class);
            final IdentifierGeneratorDefinition idGen = GeneratorBinder.buildIdGenerator(sequenceGenerator, context);
            context.getMetadataCollector().addIdentifierGenerator(idGen);
            if (AnnotationBinder.LOG.isTraceEnabled()) {
                AnnotationBinder.LOG.tracev("Add sequence generator with name: {0}", idGen.getName());
            }
        }
        if (annotatedPackage.isAnnotationPresent(SequenceGenerators.class)) {
            final SequenceGenerators sequenceGenerators = annotatedPackage.getAnnotation(SequenceGenerators.class);
            for (final SequenceGenerator tableGenerator : sequenceGenerators.value()) {
                context.getMetadataCollector().addIdentifierGenerator(GeneratorBinder.buildIdGenerator(tableGenerator, context));
            }
        }
        if (annotatedPackage.isAnnotationPresent(TableGenerator.class)) {
            final TableGenerator tableGenerator2 = annotatedPackage.getAnnotation(TableGenerator.class);
            final IdentifierGeneratorDefinition idGen = GeneratorBinder.buildIdGenerator(tableGenerator2, context);
            context.getMetadataCollector().addIdentifierGenerator(idGen);
        }
        if (annotatedPackage.isAnnotationPresent(TableGenerators.class)) {
            final TableGenerators tableGenerators = annotatedPackage.getAnnotation(TableGenerators.class);
            for (final TableGenerator tableGenerator3 : tableGenerators.value()) {
                context.getMetadataCollector().addIdentifierGenerator(GeneratorBinder.buildIdGenerator(tableGenerator3, context));
            }
        }
    }
    
    private static void bindGenericGenerators(final XAnnotatedElement annotatedElement, final MetadataBuildingContext context) {
        final GenericGenerator genericGenerator = annotatedElement.getAnnotation(GenericGenerator.class);
        final GenericGenerators genericGenerators = annotatedElement.getAnnotation(GenericGenerators.class);
        if (genericGenerator != null) {
            bindGenericGenerator(genericGenerator, context);
        }
        if (genericGenerators != null) {
            for (final GenericGenerator generator : genericGenerators.value()) {
                bindGenericGenerator(generator, context);
            }
        }
    }
    
    private static void bindGenericGenerator(final GenericGenerator def, final MetadataBuildingContext context) {
        context.getMetadataCollector().addIdentifierGenerator(GeneratorBinder.buildIdGenerator(def, context));
    }
    
    private static void bindNamedJpaQueries(final XAnnotatedElement annotatedElement, final MetadataBuildingContext context) {
        QueryBinder.bindSqlResultSetMapping(annotatedElement.getAnnotation(SqlResultSetMapping.class), context, false);
        QueryBinder.bindSqlResultSetMappings(annotatedElement.getAnnotation(SqlResultSetMappings.class), context, false);
        QueryBinder.bindQuery(annotatedElement.getAnnotation(NamedQuery.class), context, false);
        QueryBinder.bindQueries(annotatedElement.getAnnotation(NamedQueries.class), context, false);
        QueryBinder.bindNativeQuery(annotatedElement.getAnnotation(NamedNativeQuery.class), context, false);
        QueryBinder.bindNativeQueries(annotatedElement.getAnnotation(NamedNativeQueries.class), context, false);
    }
    
    public static void bindQueries(final XAnnotatedElement annotatedElement, final MetadataBuildingContext context) {
        bindNamedJpaQueries(annotatedElement, context);
        QueryBinder.bindQuery(annotatedElement.getAnnotation(ru.elementcraft.commons.__libraries__.org.hibernate.annotations.NamedQuery.class), context);
        QueryBinder.bindQueries(annotatedElement.getAnnotation(ru.elementcraft.commons.__libraries__.org.hibernate.annotations.NamedQueries.class), context);
        QueryBinder.bindNativeQuery(annotatedElement.getAnnotation(ru.elementcraft.commons.__libraries__.org.hibernate.annotations.NamedNativeQuery.class), context);
        QueryBinder.bindNativeQueries(annotatedElement.getAnnotation(ru.elementcraft.commons.__libraries__.org.hibernate.annotations.NamedNativeQueries.class), context);
        bindNamedStoredProcedureQuery(annotatedElement.getAnnotation(NamedStoredProcedureQuery.class), context, false);
        bindNamedStoredProcedureQueries(annotatedElement.getAnnotation(NamedStoredProcedureQueries.class), context, false);
    }
    
    private static void bindNamedStoredProcedureQueries(final NamedStoredProcedureQueries annotation, final MetadataBuildingContext context, final boolean isDefault) {
        if (annotation != null) {
            for (final NamedStoredProcedureQuery queryAnnotation : annotation.value()) {
                bindNamedStoredProcedureQuery(queryAnnotation, context, isDefault);
            }
        }
    }
    
    private static void bindNamedStoredProcedureQuery(final NamedStoredProcedureQuery annotation, final MetadataBuildingContext context, final boolean isDefault) {
        if (annotation != null) {
            QueryBinder.bindNamedStoredProcedureQuery(annotation, context, isDefault);
        }
    }
    
    public static void bindClass(final XClass annotatedClass, final Map<XClass, InheritanceState> inheritanceStatePerClass, final MetadataBuildingContext context) throws MappingException {
        detectMappedSuperclassProblems(annotatedClass);
        bindQueries(annotatedClass, context);
        handleImport(annotatedClass, context);
        FilterDefBinder.bindFilterDefs(annotatedClass, context);
        bindTypeDescriptorRegistrations(annotatedClass, context);
        bindEmbeddableInstantiatorRegistrations(annotatedClass, context);
        bindUserTypeRegistrations(annotatedClass, context);
        bindCompositeUserTypeRegistrations(annotatedClass, context);
        bindConverterRegistrations(annotatedClass, context);
        final Map<String, IdentifierGeneratorDefinition> generators = GeneratorBinder.buildGenerators(annotatedClass, context);
        if (context.getMetadataCollector().getClassType(annotatedClass) == AnnotatedClassType.ENTITY) {
            EntityBinder.bindEntityClass(annotatedClass, inheritanceStatePerClass, generators, context);
        }
    }
    
    private static void handleImport(final XClass annotatedClass, final MetadataBuildingContext context) {
        if (annotatedClass.isAnnotationPresent(Imported.class)) {
            final String qualifiedName = annotatedClass.getName();
            final String name = StringHelper.unqualify(qualifiedName);
            final String rename = annotatedClass.getAnnotation(Imported.class).rename();
            context.getMetadataCollector().addImport(rename.isEmpty() ? name : rename, qualifiedName);
        }
    }
    
    private static void detectMappedSuperclassProblems(final XClass annotatedClass) {
        if (annotatedClass.isAnnotationPresent(MappedSuperclass.class)) {
            if (annotatedClass.isAnnotationPresent(Entity.class)) {
                throw new AnnotationException("Type '" + annotatedClass.getName() + "' is annotated both '@Entity' and '@MappedSuperclass'");
            }
            if (annotatedClass.isAnnotationPresent(Table.class)) {
                throw new AnnotationException("Mapped superclass '" + annotatedClass.getName() + "' may not specify a '@Table'");
            }
            if (annotatedClass.isAnnotationPresent(Inheritance.class)) {
                throw new AnnotationException("Mapped superclass '" + annotatedClass.getName() + "' may not specify an '@Inheritance' mapping strategy");
            }
        }
    }
    
    private static void bindTypeDescriptorRegistrations(final XAnnotatedElement annotatedElement, final MetadataBuildingContext context) {
        final ManagedBeanRegistry managedBeanRegistry = context.getBootstrapContext().getServiceRegistry().getService(ManagedBeanRegistry.class);
        final JavaTypeRegistration javaTypeRegistration = annotatedElement.getAnnotation(JavaTypeRegistration.class);
        if (javaTypeRegistration != null) {
            handleJavaTypeRegistration(context, managedBeanRegistry, javaTypeRegistration);
        }
        else {
            final JavaTypeRegistrations javaTypeRegistrations = annotatedElement.getAnnotation(JavaTypeRegistrations.class);
            if (javaTypeRegistrations != null) {
                for (final JavaTypeRegistration registration : javaTypeRegistrations.value()) {
                    handleJavaTypeRegistration(context, managedBeanRegistry, registration);
                }
            }
        }
        final JdbcTypeRegistration jdbcTypeRegistration = annotatedElement.getAnnotation(JdbcTypeRegistration.class);
        if (jdbcTypeRegistration != null) {
            handleJdbcTypeRegistration(context, managedBeanRegistry, jdbcTypeRegistration);
        }
        else {
            final JdbcTypeRegistrations jdbcTypeRegistrations = annotatedElement.getAnnotation(JdbcTypeRegistrations.class);
            if (jdbcTypeRegistrations != null) {
                for (final JdbcTypeRegistration registration2 : jdbcTypeRegistrations.value()) {
                    handleJdbcTypeRegistration(context, managedBeanRegistry, registration2);
                }
            }
        }
        final CollectionTypeRegistration collectionTypeRegistration = annotatedElement.getAnnotation(CollectionTypeRegistration.class);
        if (collectionTypeRegistration != null) {
            context.getMetadataCollector().addCollectionTypeRegistration(collectionTypeRegistration);
        }
        final CollectionTypeRegistrations collectionTypeRegistrations = annotatedElement.getAnnotation(CollectionTypeRegistrations.class);
        if (collectionTypeRegistrations != null) {
            for (final CollectionTypeRegistration registration3 : collectionTypeRegistrations.value()) {
                context.getMetadataCollector().addCollectionTypeRegistration(registration3);
            }
        }
    }
    
    private static void handleJdbcTypeRegistration(final MetadataBuildingContext context, final ManagedBeanRegistry managedBeanRegistry, final JdbcTypeRegistration annotation) {
        final Class<? extends JdbcType> jdbcTypeClass = annotation.value();
        final JdbcType jdbcType = context.getBuildingOptions().isAllowExtensionsInCdi() ? managedBeanRegistry.getBean(jdbcTypeClass).getBeanInstance() : ((JdbcType)FallbackBeanInstanceProducer.INSTANCE.produceBeanInstance(jdbcTypeClass));
        final int typeCode = (annotation.registrationCode() == Integer.MIN_VALUE) ? jdbcType.getDefaultSqlTypeCode() : annotation.registrationCode();
        context.getMetadataCollector().addJdbcTypeRegistration(typeCode, jdbcType);
    }
    
    private static void handleJavaTypeRegistration(final MetadataBuildingContext context, final ManagedBeanRegistry managedBeanRegistry, final JavaTypeRegistration annotation) {
        final Class<? extends BasicJavaType<?>> javaTypeClass = annotation.descriptorClass();
        final BasicJavaType<?> javaType = context.getBuildingOptions().isAllowExtensionsInCdi() ? managedBeanRegistry.getBean(javaTypeClass).getBeanInstance() : ((BasicJavaType<?>)FallbackBeanInstanceProducer.INSTANCE.produceBeanInstance(javaTypeClass));
        context.getMetadataCollector().addJavaTypeRegistration(annotation.javaType(), javaType);
    }
    
    private static void bindEmbeddableInstantiatorRegistrations(final XAnnotatedElement annotatedElement, final MetadataBuildingContext context) {
        final EmbeddableInstantiatorRegistration embeddableInstantiatorRegistration = annotatedElement.getAnnotation(EmbeddableInstantiatorRegistration.class);
        if (embeddableInstantiatorRegistration != null) {
            handleEmbeddableInstantiatorRegistration(context, embeddableInstantiatorRegistration);
        }
        else {
            final EmbeddableInstantiatorRegistrations embeddableInstantiatorRegistrations = annotatedElement.getAnnotation(EmbeddableInstantiatorRegistrations.class);
            if (embeddableInstantiatorRegistrations != null) {
                for (final EmbeddableInstantiatorRegistration registration : embeddableInstantiatorRegistrations.value()) {
                    handleEmbeddableInstantiatorRegistration(context, registration);
                }
            }
        }
    }
    
    private static void handleEmbeddableInstantiatorRegistration(final MetadataBuildingContext context, final EmbeddableInstantiatorRegistration annotation) {
        context.getMetadataCollector().registerEmbeddableInstantiator(annotation.embeddableClass(), annotation.instantiator());
    }
    
    private static void bindCompositeUserTypeRegistrations(final XAnnotatedElement annotatedElement, final MetadataBuildingContext context) {
        final CompositeTypeRegistration compositeTypeRegistration = annotatedElement.getAnnotation(CompositeTypeRegistration.class);
        if (compositeTypeRegistration != null) {
            handleCompositeUserTypeRegistration(context, compositeTypeRegistration);
        }
        else {
            final CompositeTypeRegistrations compositeTypeRegistrations = annotatedElement.getAnnotation(CompositeTypeRegistrations.class);
            if (compositeTypeRegistrations != null) {
                for (final CompositeTypeRegistration registration : compositeTypeRegistrations.value()) {
                    handleCompositeUserTypeRegistration(context, registration);
                }
            }
        }
    }
    
    private static void bindUserTypeRegistrations(final XAnnotatedElement annotatedElement, final MetadataBuildingContext context) {
        final TypeRegistration typeRegistration = annotatedElement.getAnnotation(TypeRegistration.class);
        if (typeRegistration != null) {
            handleUserTypeRegistration(context, typeRegistration);
        }
        else {
            final TypeRegistrations typeRegistrations = annotatedElement.getAnnotation(TypeRegistrations.class);
            if (typeRegistrations != null) {
                for (final TypeRegistration registration : typeRegistrations.value()) {
                    handleUserTypeRegistration(context, registration);
                }
            }
        }
    }
    
    private static void handleUserTypeRegistration(final MetadataBuildingContext context, final TypeRegistration compositeTypeRegistration) {
        context.getMetadataCollector().registerUserType(compositeTypeRegistration.basicClass(), compositeTypeRegistration.userType());
    }
    
    private static void handleCompositeUserTypeRegistration(final MetadataBuildingContext context, final CompositeTypeRegistration compositeTypeRegistration) {
        context.getMetadataCollector().registerCompositeUserType(compositeTypeRegistration.embeddableClass(), compositeTypeRegistration.userType());
    }
    
    private static void bindConverterRegistrations(final XAnnotatedElement container, final MetadataBuildingContext context) {
        final ConverterRegistration converterRegistration = container.getAnnotation(ConverterRegistration.class);
        if (converterRegistration != null) {
            handleConverterRegistration(converterRegistration, context);
        }
        else {
            final ConverterRegistrations converterRegistrations = container.getAnnotation(ConverterRegistrations.class);
            if (converterRegistrations != null) {
                for (final ConverterRegistration registration : converterRegistrations.value()) {
                    handleConverterRegistration(registration, context);
                }
            }
        }
    }
    
    private static void handleConverterRegistration(final ConverterRegistration registration, final MetadataBuildingContext context) {
        context.getMetadataCollector().getConverterRegistry().addRegisteredConversion(new RegisteredConversion(registration.domainType(), registration.converter(), registration.autoApply(), context));
    }
    
    public static void bindFetchProfilesForClass(final XClass annotatedClass, final MetadataBuildingContext context) {
        bindFetchProfiles(annotatedClass, context);
    }
    
    public static void bindFetchProfilesForPackage(final ClassLoaderService cls, final String packageName, final MetadataBuildingContext context) {
        final Package pack = cls.packageForNameOrNull(packageName);
        if (pack != null) {
            final ReflectionManager reflectionManager = context.getBootstrapContext().getReflectionManager();
            bindFetchProfiles(reflectionManager.toXPackage(pack), context);
        }
    }
    
    private static void bindFetchProfiles(final XAnnotatedElement annotatedElement, final MetadataBuildingContext context) {
        final FetchProfile fetchProfile = annotatedElement.getAnnotation(FetchProfile.class);
        final FetchProfiles fetchProfiles = annotatedElement.getAnnotation(FetchProfiles.class);
        if (fetchProfile != null) {
            bindFetchProfile(fetchProfile, context);
        }
        if (fetchProfiles != null) {
            for (final FetchProfile profile : fetchProfiles.value()) {
                bindFetchProfile(profile, context);
            }
        }
    }
    
    private static void bindFetchProfile(final FetchProfile fetchProfile, final MetadataBuildingContext context) {
        final String name = fetchProfile.name();
        if (reuseOrCreateFetchProfile(context, name)) {
            for (final FetchProfile.FetchOverride fetch : fetchProfile.fetchOverrides()) {
                if (fetch.fetch() == FetchType.LAZY && fetch.mode() == FetchMode.JOIN) {
                    throw new AnnotationException("Fetch profile '" + name + "' has a '@FetchOverride' with 'fetch=LAZY' and 'mode=JOIN' (join fetching is eager by nature)");
                }
                context.getMetadataCollector().addSecondPass(new FetchOverrideSecondPass(name, fetch, context));
            }
        }
    }
    
    private static boolean reuseOrCreateFetchProfile(final MetadataBuildingContext context, final String name) {
        final ru.elementcraft.commons.__libraries__.org.hibernate.mapping.FetchProfile existing = context.getMetadataCollector().getFetchProfile(name);
        if (existing == null) {
            final ru.elementcraft.commons.__libraries__.org.hibernate.mapping.FetchProfile profile = new ru.elementcraft.commons.__libraries__.org.hibernate.mapping.FetchProfile(name, MetadataSource.ANNOTATIONS);
            context.getMetadataCollector().addFetchProfile(profile);
            return true;
        }
        return existing.getSource() == MetadataSource.ANNOTATIONS;
    }
    
    public static Map<XClass, InheritanceState> buildInheritanceStates(final List<XClass> orderedClasses, final MetadataBuildingContext buildingContext) {
        final Map<XClass, InheritanceState> inheritanceStatePerClass = new HashMap<XClass, InheritanceState>(orderedClasses.size());
        for (final XClass clazz : orderedClasses) {
            final InheritanceState superclassState = InheritanceState.getSuperclassInheritanceState(clazz, inheritanceStatePerClass);
            final InheritanceState state = new InheritanceState(clazz, inheritanceStatePerClass, buildingContext);
            final AnnotatedClassType classType = buildingContext.getMetadataCollector().getClassType(clazz);
            if (classType == AnnotatedClassType.EMBEDDABLE && !clazz.isAnnotationPresent(Imported.class)) {
                final String className = clazz.getName();
                buildingContext.getMetadataCollector().addImport(StringHelper.unqualify(className), className);
            }
            if (superclassState != null) {
                superclassState.setHasSiblings(true);
                final InheritanceState superEntityState = InheritanceState.getInheritanceStateOfSuperEntity(clazz, inheritanceStatePerClass);
                if (superEntityState != null) {
                    state.setHasParents(true);
                    if (classType == AnnotatedClassType.EMBEDDABLE) {
                        buildingContext.getMetadataCollector().registerEmbeddableSubclass(superEntityState.getClazz(), clazz);
                    }
                }
                logMixedInheritance(clazz, superclassState, state);
                if (superclassState.getType() != null) {
                    state.setType(superclassState.getType());
                }
            }
            switch (classType) {
                case ENTITY:
                case MAPPED_SUPERCLASS:
                case EMBEDDABLE: {
                    inheritanceStatePerClass.put(clazz, state);
                    continue;
                }
            }
        }
        return inheritanceStatePerClass;
    }
    
    private static void logMixedInheritance(final XClass clazz, final InheritanceState superclassState, final InheritanceState state) {
        if (state.getType() != null && superclassState.getType() != null) {
            final boolean nonDefault = InheritanceType.SINGLE_TABLE != state.getType();
            final boolean mixingStrategy = state.getType() != superclassState.getType();
            if (nonDefault && mixingStrategy) {
                throw new AnnotationException("Entity '" + clazz.getName() + "' may not override the inheritance mapping strategy '" + superclassState.getType() + "' of its hierarchy' (each entity hierarchy has a single inheritance mapping strategy)");
            }
        }
    }
    
    static {
        LOG = CoreLogging.messageLogger(AnnotationBinder.class);
    }
}
