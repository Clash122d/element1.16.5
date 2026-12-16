// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.PropertyData;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.SecondPass;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.NullnessUtil;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Value;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.factory.internal.IdentifierGeneratorUtil;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.Configurable;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Version;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.AnnotationBasedGenerator;
import java.lang.reflect.InvocationTargetException;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.spi.BeanInstanceProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.factory.spi.CustomIdGeneratorCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.IdGeneratorType;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.IdentifierGeneratorCreator;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.container.spi.BeanContainer;
import java.lang.reflect.Member;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.GeneratorCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.ValueGenerationType;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.GeneratorCreator;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.ExportableProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.IdentifierGenerator;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.OnExecutionGenerator;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.BeforeExecutionGenerator;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Parameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.Generator;
import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.internal.GenerationStrategyInterpreter;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.InFlightMetadataCollector;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.GenericGenerator;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.SequenceGenerator;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TableGenerator;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.SequenceGenerators;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TableGenerators;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XAnnotatedElement;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.GenerationType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.GeneratedValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.AnnotationException;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Column;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.IdentifierGeneratorDefinition;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XProperty;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.SimpleValue;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;

public class GeneratorBinder
{
    private static final Logger LOG;
    
    public static void makeIdGenerator(final SimpleValue id, final XProperty property, final String generatorType, final String generatorName, final MetadataBuildingContext buildingContext, final Map<String, IdentifierGeneratorDefinition> localGenerators) {
        GeneratorBinder.LOG.debugf("#makeIdGenerator(%s, %s, %s, %s, ...)", id, property, generatorType, generatorName);
        id.setIdentifierGeneratorStrategy(generatorType);
        final Map<String, Object> parameters = new HashMap<String, Object>();
        parameters.put("target_table", id.getTable().getName());
        if (id.getColumnSpan() == 1) {
            parameters.put("target_column", id.getColumns().get(0).getName());
        }
        parameters.put("identifier_normalizer", buildingContext.getObjectNameNormalizer());
        parameters.put("GENERATOR_NAME", generatorName);
        if (!generatorName.isEmpty()) {
            final IdentifierGeneratorDefinition definition = makeIdentifierGeneratorDefinition(generatorName, property, localGenerators, buildingContext);
            if (definition == null) {
                throw new AnnotationException("No id generator was declared with the name '" + generatorName + "' specified by '@GeneratedValue' (define a named generator using '@SequenceGenerator', '@TableGenerator', or '@GenericGenerator')");
            }
            final String identifierGeneratorStrategy = definition.getStrategy();
            final boolean avoidOverriding = identifierGeneratorStrategy.equals("identity") || identifierGeneratorStrategy.equals("seqhilo");
            if (generatorType == null || !avoidOverriding) {
                id.setIdentifierGeneratorStrategy(identifierGeneratorStrategy);
            }
            parameters.putAll(definition.getParameters());
        }
        id.setIdentifierGeneratorParameters(parameters);
    }
    
    public static void makeIdGenerator(final SimpleValue id, final XProperty idXProperty, final String generatorType, final String generatorName, final MetadataBuildingContext buildingContext, final IdentifierGeneratorDefinition foreignKGeneratorDefinition) {
        Map<String, IdentifierGeneratorDefinition> localIdentifiers = null;
        if (foreignKGeneratorDefinition != null) {
            localIdentifiers = new HashMap<String, IdentifierGeneratorDefinition>();
            localIdentifiers.put(foreignKGeneratorDefinition.getName(), foreignKGeneratorDefinition);
        }
        makeIdGenerator(id, idXProperty, generatorType, generatorName, buildingContext, localIdentifiers);
    }
    
    private static IdentifierGeneratorDefinition makeIdentifierGeneratorDefinition(final String name, final XProperty idProperty, final Map<String, IdentifierGeneratorDefinition> localGenerators, final MetadataBuildingContext buildingContext) {
        if (localGenerators != null) {
            final IdentifierGeneratorDefinition result = localGenerators.get(name);
            if (result != null) {
                return result;
            }
        }
        final IdentifierGeneratorDefinition globalDefinition = buildingContext.getMetadataCollector().getIdentifierGenerator(name);
        if (globalDefinition != null) {
            return globalDefinition;
        }
        GeneratorBinder.LOG.debugf("Could not resolve explicit IdentifierGeneratorDefinition - using implicit interpretation (%s)", name);
        final GeneratedValue generatedValue = idProperty.getAnnotation(GeneratedValue.class);
        if (generatedValue == null) {
            return new IdentifierGeneratorDefinition("assigned", "assigned");
        }
        return IdentifierGeneratorDefinition.createImplicit(name, buildingContext.getBootstrapContext().getReflectionManager().toClass(idProperty.getType()), generatedValue.generator(), interpretGenerationType(generatedValue));
    }
    
    private static GenerationType interpretGenerationType(final GeneratedValue generatedValueAnn) {
        return (generatedValueAnn.strategy() == null) ? GenerationType.AUTO : generatedValueAnn.strategy();
    }
    
    public static Map<String, IdentifierGeneratorDefinition> buildGenerators(final XAnnotatedElement annotatedElement, final MetadataBuildingContext context) {
        final InFlightMetadataCollector metadataCollector = context.getMetadataCollector();
        final Map<String, IdentifierGeneratorDefinition> generators = new HashMap<String, IdentifierGeneratorDefinition>();
        final TableGenerators tableGenerators = annotatedElement.getAnnotation(TableGenerators.class);
        if (tableGenerators != null) {
            for (final TableGenerator tableGenerator : tableGenerators.value()) {
                final IdentifierGeneratorDefinition idGenerator = buildIdGenerator(tableGenerator, context);
                generators.put(idGenerator.getName(), idGenerator);
                metadataCollector.addIdentifierGenerator(idGenerator);
            }
        }
        final SequenceGenerators sequenceGenerators = annotatedElement.getAnnotation(SequenceGenerators.class);
        if (sequenceGenerators != null) {
            for (final SequenceGenerator sequenceGenerator : sequenceGenerators.value()) {
                final IdentifierGeneratorDefinition idGenerator2 = buildIdGenerator(sequenceGenerator, context);
                generators.put(idGenerator2.getName(), idGenerator2);
                metadataCollector.addIdentifierGenerator(idGenerator2);
            }
        }
        final TableGenerator tableGenerator2 = annotatedElement.getAnnotation(TableGenerator.class);
        if (tableGenerator2 != null) {
            final IdentifierGeneratorDefinition idGenerator3 = buildIdGenerator(tableGenerator2, context);
            generators.put(idGenerator3.getName(), idGenerator3);
            metadataCollector.addIdentifierGenerator(idGenerator3);
        }
        final SequenceGenerator sequenceGenerator2 = annotatedElement.getAnnotation(SequenceGenerator.class);
        if (sequenceGenerator2 != null) {
            final IdentifierGeneratorDefinition idGenerator4 = buildIdGenerator(sequenceGenerator2, context);
            generators.put(idGenerator4.getName(), idGenerator4);
            metadataCollector.addIdentifierGenerator(idGenerator4);
        }
        final GenericGenerator genericGenerator = annotatedElement.getAnnotation(GenericGenerator.class);
        if (genericGenerator != null) {
            final IdentifierGeneratorDefinition idGenerator = buildIdGenerator(genericGenerator, context);
            generators.put(idGenerator.getName(), idGenerator);
            metadataCollector.addIdentifierGenerator(idGenerator);
        }
        return generators;
    }
    
    static String generatorType(final MetadataBuildingContext context, final XClass entityXClass, final boolean isComponent, final GeneratedValue generatedValue) {
        if (isComponent) {
            return "assigned";
        }
        return (generatedValue == null) ? "assigned" : generatorType(generatedValue, entityXClass, context);
    }
    
    static String generatorType(final GeneratedValue generatedValue, final XClass javaClass, final MetadataBuildingContext context) {
        return GenerationStrategyInterpreter.STRATEGY_INTERPRETER.determineGeneratorName(generatedValue.strategy(), new GenerationStrategyInterpreter.GeneratorNameDeterminationContext() {
            Class<?> javaType = null;
            
            @Override
            public Class<?> getIdType() {
                if (this.javaType == null) {
                    this.javaType = context.getBootstrapContext().getReflectionManager().toClass(javaClass);
                }
                return this.javaType;
            }
            
            @Override
            public String getGeneratedValueGeneratorName() {
                return generatedValue.generator();
            }
        });
    }
    
    static IdentifierGeneratorDefinition buildIdGenerator(final Annotation generatorAnnotation, final MetadataBuildingContext context) {
        if (generatorAnnotation == null) {
            return null;
        }
        final IdentifierGeneratorDefinition.Builder definitionBuilder = new IdentifierGeneratorDefinition.Builder();
        if (generatorAnnotation instanceof TableGenerator) {
            GenerationStrategyInterpreter.STRATEGY_INTERPRETER.interpretTableGenerator((TableGenerator)generatorAnnotation, definitionBuilder);
            if (GeneratorBinder.LOG.isTraceEnabled()) {
                GeneratorBinder.LOG.tracev("Add table generator with name: {0}", definitionBuilder.getName());
            }
        }
        else if (generatorAnnotation instanceof SequenceGenerator) {
            GenerationStrategyInterpreter.STRATEGY_INTERPRETER.interpretSequenceGenerator((SequenceGenerator)generatorAnnotation, definitionBuilder);
            if (GeneratorBinder.LOG.isTraceEnabled()) {
                GeneratorBinder.LOG.tracev("Add sequence generator with name: {0}", definitionBuilder.getName());
            }
        }
        else {
            if (!(generatorAnnotation instanceof GenericGenerator)) {
                throw new AssertionFailure("Unknown Generator annotation: " + generatorAnnotation);
            }
            final GenericGenerator genericGenerator = (GenericGenerator)generatorAnnotation;
            definitionBuilder.setName(genericGenerator.name());
            final String strategy = genericGenerator.type().equals(Generator.class) ? genericGenerator.strategy() : genericGenerator.type().getName();
            definitionBuilder.setStrategy(strategy);
            for (final Parameter parameter : genericGenerator.parameters()) {
                definitionBuilder.addParam(parameter.name(), parameter.value());
            }
            if (GeneratorBinder.LOG.isTraceEnabled()) {
                GeneratorBinder.LOG.tracev("Add generic generator with name: {0}", definitionBuilder.getName());
            }
        }
        return definitionBuilder.build();
    }
    
    private static void checkGeneratorClass(final Class<? extends Generator> generatorClass) {
        if (!BeforeExecutionGenerator.class.isAssignableFrom(generatorClass) && !OnExecutionGenerator.class.isAssignableFrom(generatorClass)) {
            throw new MappingException("Generator class '" + generatorClass.getName() + "' must implement either 'BeforeExecutionGenerator' or 'OnExecutionGenerator'");
        }
    }
    
    private static void checkGeneratorInterfaces(final Class<? extends Generator> generatorClass) {
        if (IdentifierGenerator.class.isAssignableFrom(generatorClass)) {
            throw new AnnotationException("Generator class '" + generatorClass.getName() + "' implements 'IdentifierGenerator' and may not be used with '@ValueGenerationType'");
        }
        if (ExportableProducer.class.isAssignableFrom(generatorClass)) {
            throw new AnnotationException("Generator class '" + generatorClass.getName() + "' implements 'ExportableProducer' and may not be used with '@ValueGenerationType'");
        }
    }
    
    static GeneratorCreator generatorCreator(final XProperty property, final Annotation annotation) {
        final Member member = HCANNHelper.getUnderlyingMember(property);
        final Class<? extends Annotation> annotationType = annotation.annotationType();
        final ValueGenerationType generatorAnnotation = annotationType.getAnnotation(ValueGenerationType.class);
        if (generatorAnnotation == null) {
            return null;
        }
        final Class<? extends Generator> generatorClass = generatorAnnotation.generatedBy();
        checkGeneratorClass(generatorClass);
        checkGeneratorInterfaces(generatorClass);
        return creationContext -> {
            final Generator generator = instantiateGenerator(annotation, member, (Class<? extends Annotation>)annotationType, creationContext, GeneratorCreationContext.class, (Class<? extends Generator>)generatorClass);
            callInitialize(annotation, member, creationContext, generator);
            checkVersionGenerationAlways(property, generator);
            return generator;
        };
    }
    
    static IdentifierGeneratorCreator identifierGeneratorCreator(final XProperty idProperty, final Annotation annotation, final BeanContainer beanContainer) {
        final Member member = HCANNHelper.getUnderlyingMember(idProperty);
        final Class<? extends Annotation> annotationType = annotation.annotationType();
        final IdGeneratorType idGeneratorType = annotationType.getAnnotation(IdGeneratorType.class);
        assert idGeneratorType != null;
        return creationContext -> {
            final Class<? extends Generator> generatorClass = idGeneratorType.value();
            checkGeneratorClass(generatorClass);
            final Generator generator = instantiateGenerator(annotation, beanContainer, creationContext, generatorClass, member, annotationType);
            callInitialize(annotation, member, creationContext, generator);
            callConfigure(creationContext, generator);
            checkIdGeneratorTiming(annotationType, generator);
            return generator;
        };
    }
    
    private static Generator instantiateGenerator(final Annotation annotation, final BeanContainer beanContainer, final CustomIdGeneratorCreationContext creationContext, final Class<? extends Generator> generatorClass, final Member member, final Class<? extends Annotation> annotationType) {
        if (beanContainer != null) {
            return instantiateGeneratorAsBean(annotation, beanContainer, creationContext, generatorClass, member, annotationType);
        }
        return instantiateGenerator(annotation, member, annotationType, creationContext, CustomIdGeneratorCreationContext.class, generatorClass);
    }
    
    private static Generator instantiateGeneratorAsBean(final Annotation annotation, final BeanContainer beanContainer, final CustomIdGeneratorCreationContext creationContext, final Class<? extends Generator> generatorClass, final Member member, final Class<? extends Annotation> annotationType) {
        return (Generator)beanContainer.getBean(generatorClass, new BeanContainer.LifecycleOptions() {
            @Override
            public boolean canUseCachedReferences() {
                return false;
            }
            
            @Override
            public boolean useJpaCompliantCreation() {
                return true;
            }
        }, new BeanInstanceProducer() {
            @Override
            public <B> B produceBeanInstance(final Class<B> beanType) {
                return GeneratorBinder.instantiateGenerator(annotation, member, (Class<? extends Annotation>)annotationType, creationContext, CustomIdGeneratorCreationContext.class, (Class<? extends B>)generatorClass);
            }
            
            @Override
            public <B> B produceBeanInstance(final String name, final Class<B> beanType) {
                return this.produceBeanInstance(beanType);
            }
        }).getBeanInstance();
    }
    
    private static <C, G extends Generator> G instantiateGenerator(final Annotation annotation, final Member member, final Class<? extends Annotation> annotationType, final C creationContext, final Class<C> contextClass, final Class<? extends G> generatorClass) {
        try {
            try {
                return (G)generatorClass.getConstructor(annotationType, Member.class, contextClass).newInstance(annotation, member, creationContext);
            }
            catch (final NoSuchMethodException ignore) {
                try {
                    return (G)generatorClass.getConstructor(annotationType).newInstance(annotation);
                }
                catch (final NoSuchMethodException i) {
                    return (G)generatorClass.newInstance();
                }
            }
        }
        catch (final InvocationTargetException | InstantiationException | IllegalAccessException e) {
            throw new HibernateException("Could not instantiate generator of type '" + generatorClass.getName(), (Throwable)e);
        }
    }
    
    private static <A extends Annotation> void callInitialize(final A annotation, final Member member, final GeneratorCreationContext creationContext, final Generator generator) {
        if (generator instanceof AnnotationBasedGenerator) {
            final AnnotationBasedGenerator<A> generation = (AnnotationBasedGenerator<A>)generator;
            generation.initialize(annotation, member, creationContext);
        }
    }
    
    private static void checkVersionGenerationAlways(final XProperty property, final Generator generator) {
        if (property.isAnnotationPresent(Version.class)) {
            if (!generator.generatesOnInsert()) {
                throw new AnnotationException("Property '" + property.getName() + "' is annotated '@Version' but has a 'Generator' which does not generate on inserts");
            }
            if (!generator.generatesOnUpdate()) {
                throw new AnnotationException("Property '" + property.getName() + "' is annotated '@Version' but has a 'Generator' which does not generate on updates");
            }
        }
    }
    
    private static void callConfigure(final GeneratorCreationContext creationContext, final Generator generator) {
        if (generator instanceof Configurable) {
            final Configurable configurable = (Configurable)generator;
            final Value value = creationContext.getProperty().getValue();
            configurable.create(creationContext);
            configurable.configure(value.getType(), IdentifierGeneratorUtil.collectParameters((SimpleValue)value, creationContext.getDatabase().getDialect(), creationContext.getDefaultCatalog(), creationContext.getDefaultSchema(), creationContext.getPersistentClass().getRootClass()), creationContext.getServiceRegistry());
        }
    }
    
    private static void checkIdGeneratorTiming(final Class<? extends Annotation> annotationType, final Generator generator) {
        if (!generator.generatesOnInsert()) {
            throw new MappingException("Annotation '" + annotationType + "' is annotated 'IdGeneratorType' but the given 'Generator' does not generate on inserts");
        }
        if (generator.generatesOnUpdate()) {
            throw new MappingException("Annotation '" + annotationType + "' is annotated 'IdGeneratorType' but the given 'Generator' generates on updates (it must generate only on inserts)");
        }
    }
    
    static void createIdGenerator(final SimpleValue idValue, final Map<String, IdentifierGeneratorDefinition> classGenerators, final MetadataBuildingContext context, final XClass entityClass, final XProperty idProperty) {
        final GeneratedValue generatedValue = NullnessUtil.castNonNull((GeneratedValue)idProperty.getAnnotation((Class<T>)GeneratedValue.class));
        final String generatorType = generatorType(context, entityClass, BinderHelper.isCompositeId(entityClass, idProperty), generatedValue);
        final String generatorName = generatedValue.generator();
        if (BinderHelper.isGlobalGeneratorNameGlobal(context)) {
            buildGenerators(idProperty, context);
            context.getMetadataCollector().addSecondPass(new IdGeneratorResolverSecondPass(idValue, idProperty, generatorType, generatorName, context));
        }
        else {
            final Map<String, IdentifierGeneratorDefinition> generators = new HashMap<String, IdentifierGeneratorDefinition>(classGenerators);
            generators.putAll(buildGenerators(idProperty, context));
            makeIdGenerator(idValue, idProperty, generatorType, generatorName, context, generators);
        }
    }
    
    static IdentifierGeneratorDefinition createForeignGenerator(final PropertyData mapsIdProperty) {
        final IdentifierGeneratorDefinition.Builder foreignGeneratorBuilder = new IdentifierGeneratorDefinition.Builder();
        foreignGeneratorBuilder.setName("Hibernate-local--foreign generator");
        foreignGeneratorBuilder.setStrategy("foreign");
        foreignGeneratorBuilder.addParam("property", mapsIdProperty.getPropertyName());
        return foreignGeneratorBuilder.build();
    }
    
    static {
        LOG = CoreLogging.logger(BinderHelper.class);
    }
}
