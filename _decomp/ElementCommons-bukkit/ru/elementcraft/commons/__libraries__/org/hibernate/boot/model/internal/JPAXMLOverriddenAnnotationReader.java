// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.ForeignKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.UniqueConstraint;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbUniqueConstraint;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Index;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbIndex;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbSecondaryTable;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.SecondaryTable;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.SecondaryTables;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbTable;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Table;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Subselect;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbEmbeddable;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Embeddable;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbMappedSuperclass;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.MappedSuperclass;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Entity;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbPrimaryKeyJoinColumn;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbIdClass;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.IdClass;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.InheritanceType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbInheritance;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Inheritance;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.DiscriminatorValue;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.DiscriminatorType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbDiscriminatorColumn;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.DiscriminatorColumn;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbSynchronizedTable;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbNamedNativeQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbNamedQuery;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.QueryHint;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbQueryHint;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.NamedNativeQuery;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.NamedNativeQueries;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.NamedStoredProcedureQueries;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.NamedEntityGraphs;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.NamedQuery;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.NamedQueries;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbFieldResult;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.FieldResult;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.ConstructorResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbConstructorResult;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.ColumnResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbColumnResult;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.EntityResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbEntityResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbSqlResultSetMapping;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.ParameterMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbStoredProcedureParameter;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.StoredProcedureParameter;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.NamedStoredProcedureQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbNamedStoredProcedureQuery;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.NamedAttributeNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbNamedAttributeNode;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.NamedSubgraph;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbNamedSubgraph;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.NamedEntityGraph;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbNamedEntityGraph;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.SqlResultSetMapping;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.SqlResultSetMappings;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbEmptyType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.ExcludeDefaultListeners;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.ExcludeSuperclassListeners;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbAssociationOverride;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.GenerationType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbGeneratedValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbColumn;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.AccessType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.LifecycleCallbackContainer;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.GeneratedValue;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.EmbeddedId;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.FetchType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbLob;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.UuidGenerator;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbUuidGenerator;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbConfigurationParameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Parameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbColumnType;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.TenantId;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbTenantId;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.JdbcTypeCode;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Basic;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Version;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Embedded;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbCascadeType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbJoinColumn;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbCollectionTable;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbMapKeyClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbMapKeyColumn;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbMapKey;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Id;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.MapsId;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbOrderColumn;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TemporalType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.EnumType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Cacheable;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbCaching;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.CacheConcurrencyStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Cache;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbAttributeOverride;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbMapKeyJoinColumn;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.CollectionTable;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Cascade;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.OrderColumn;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.MapKeyJoinColumns;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.MapKeyJoinColumn;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.MapKeyColumn;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.MapKeyEnumerated;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.MapKeyTemporal;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.MapKeyClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Columns;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Column;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Temporal;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Enumerated;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Lob;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.AssociationOverrides;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.AssociationOverride;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.AttributeOverrides;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.AttributeOverride;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.OrderBy;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.MapKey;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.PrimaryKeyJoinColumns;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.PrimaryKeyJoinColumn;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.ManyToAny;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Any;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbJoinTable;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.AssociationAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.OneToOne;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.CascadeType;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.ManyToOne;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.ElementCollection;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.OneToMany;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.ManyToMany;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.JoinColumns;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.JoinColumn;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.JoinTable;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbEntityListeners;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.EntityOrMappedSuperclass;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.EntityListeners;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.PostLoad;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.PostUpdate;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.PostRemove;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.PostPersist;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.PreUpdate;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.PreRemove;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.PrePersist;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbSequenceGenerator;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.SequenceGenerator;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbTableGenerator;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TableGenerator;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.AttributesContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbTransient;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbManyToMany;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbOneToOne;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbOneToMany;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbManyToOne;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbVersion;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbEmbeddedId;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbId;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbAttributes;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoadingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.AnnotationException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbEntity;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbConvert;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.annotationfactory.AnnotationFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.annotationfactory.AnnotationDescriptor;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Converts;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbElementCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbEmbedded;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbBasic;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Convert;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Transient;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbEntityListener;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.ManagedType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Access;
import java.util.HashMap;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.BootstrapContext;
import java.beans.Introspector;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.Filter;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.ReflectionUtil;
import java.lang.reflect.Method;
import java.lang.reflect.Field;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.AnnotatedElement;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.ClassLoaderAccess;
import java.lang.annotation.Annotation;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.AnnotationReader;

public class JPAXMLOverriddenAnnotationReader implements AnnotationReader
{
    private static final CoreMessageLogger LOG;
    private static final String SCHEMA_VALIDATION = "Activate schema validation for more information";
    private static final String WORD_SEPARATOR = "-";
    private static final Map<Class<? extends Annotation>, String> annotationToXml;
    private final XMLContext xmlContext;
    private final ClassLoaderAccess classLoaderAccess;
    private final AnnotatedElement element;
    private final String className;
    private final String propertyName;
    private final PropertyType propertyType;
    private transient Annotation[] annotations;
    private transient Map<Class, Annotation> annotationsMap;
    private transient PropertyMappingElementCollector elementsForProperty;
    private AccessibleObject mirroredAttribute;
    
    JPAXMLOverriddenAnnotationReader(final AnnotatedElement el, final XMLContext xmlContext, final ClassLoaderAccess classLoaderAccess) {
        this.element = el;
        this.xmlContext = xmlContext;
        this.classLoaderAccess = classLoaderAccess;
        if (el instanceof Class) {
            final Class clazz = (Class)el;
            this.className = clazz.getName();
            this.propertyName = null;
            this.propertyType = null;
        }
        else if (el instanceof Field) {
            final Field field = (Field)el;
            this.className = field.getDeclaringClass().getName();
            this.propertyName = field.getName();
            this.propertyType = PropertyType.FIELD;
            final String expectedGetter = "get" + Character.toUpperCase(this.propertyName.charAt(0)) + this.propertyName.substring(1);
            try {
                this.mirroredAttribute = field.getDeclaringClass().getDeclaredMethod(expectedGetter, (Class<?>[])new Class[0]);
            }
            catch (final NoSuchMethodException ex) {}
        }
        else if (el instanceof Method) {
            final Method method = (Method)el;
            this.className = method.getDeclaringClass().getName();
            final String methodName = method.getName();
            if (ReflectionUtil.isProperty(method, null, PersistentAttributeFilter.INSTANCE)) {
                if (methodName.startsWith("get")) {
                    this.propertyName = Introspector.decapitalize(methodName.substring("get".length()));
                }
                else {
                    if (!methodName.startsWith("is")) {
                        throw new RuntimeException("Method " + methodName + " is not a property getter");
                    }
                    this.propertyName = Introspector.decapitalize(methodName.substring("is".length()));
                }
                this.propertyType = PropertyType.PROPERTY;
                try {
                    this.mirroredAttribute = method.getDeclaringClass().getDeclaredField(this.propertyName);
                }
                catch (final NoSuchFieldException ex2) {}
            }
            else {
                this.propertyName = methodName;
                this.propertyType = PropertyType.METHOD;
            }
        }
        else {
            this.className = null;
            this.propertyName = null;
            this.propertyType = null;
        }
    }
    
    public JPAXMLOverriddenAnnotationReader(final AnnotatedElement el, final XMLContext xmlContext, final BootstrapContext bootstrapContext) {
        this(el, xmlContext, bootstrapContext.getClassLoaderAccess());
    }
    
    @Override
    public <T extends Annotation> T getAnnotation(final Class<T> annotationType) {
        this.initAnnotations();
        return (T)this.annotationsMap.get(annotationType);
    }
    
    @Override
    public <T extends Annotation> boolean isAnnotationPresent(final Class<T> annotationType) {
        this.initAnnotations();
        return this.annotationsMap.containsKey(annotationType);
    }
    
    @Override
    public Annotation[] getAnnotations() {
        this.initAnnotations();
        return this.annotations;
    }
    
    private void initAnnotations() {
        if (this.annotations == null) {
            final XMLContext.Default defaults = this.xmlContext.getDefaultWithoutGlobalCatalogAndSchema(this.className);
            if (this.className != null && this.propertyName == null) {
                final ManagedType managedTypeOverride = this.xmlContext.getManagedTypeOverride(this.className);
                final Annotation[] annotations = this.getPhysicalAnnotations();
                final List<Annotation> annotationList = new ArrayList<Annotation>(annotations.length + 5);
                this.annotationsMap = new HashMap<Class, Annotation>(annotations.length + 5);
                for (final Annotation annotation : annotations) {
                    if (!JPAXMLOverriddenAnnotationReader.annotationToXml.containsKey(annotation.annotationType())) {
                        annotationList.add(annotation);
                    }
                }
                this.addIfNotNull(annotationList, this.getEntity(managedTypeOverride, defaults));
                this.addIfNotNull(annotationList, this.getMappedSuperclass(managedTypeOverride, defaults));
                this.addIfNotNull(annotationList, this.getEmbeddable(managedTypeOverride, defaults));
                this.addIfNotNull(annotationList, this.getTable(managedTypeOverride, defaults));
                this.addIfNotNull(annotationList, this.getSecondaryTables(managedTypeOverride, defaults));
                this.addIfNotNull(annotationList, this.getPrimaryKeyJoinColumns(managedTypeOverride, defaults));
                this.addIfNotNull(annotationList, this.getIdClass(managedTypeOverride, defaults));
                this.addIfNotNull(annotationList, this.getCacheable(managedTypeOverride, defaults));
                this.addIfNotNull(annotationList, this.getCaching(managedTypeOverride, defaults));
                this.addIfNotNull(annotationList, this.getInheritance(managedTypeOverride, defaults));
                this.addIfNotNull(annotationList, this.getDiscriminatorValue(managedTypeOverride, defaults));
                this.addIfNotNull(annotationList, this.getDiscriminatorColumn(managedTypeOverride, defaults));
                this.addIfNotNull(annotationList, this.getSequenceGenerator(managedTypeOverride, defaults));
                this.addIfNotNull(annotationList, this.getTableGenerator(managedTypeOverride, defaults));
                this.addIfNotNull(annotationList, this.getNamedQueries(managedTypeOverride, defaults));
                this.addIfNotNull(annotationList, this.getNamedNativeQueries(managedTypeOverride, defaults));
                this.addIfNotNull(annotationList, this.getNamedStoredProcedureQueries(managedTypeOverride, defaults));
                this.addIfNotNull(annotationList, this.getNamedEntityGraphs(managedTypeOverride, defaults));
                this.addIfNotNull(annotationList, this.getSqlResultSetMappings(managedTypeOverride, defaults));
                this.addIfNotNull(annotationList, this.getExcludeDefaultListeners(managedTypeOverride, defaults));
                this.addIfNotNull(annotationList, this.getExcludeSuperclassListeners(managedTypeOverride, defaults));
                this.addIfNotNull(annotationList, this.getAccessType(managedTypeOverride, defaults));
                this.addIfNotNull(annotationList, this.getAttributeOverrides(managedTypeOverride, defaults));
                this.addIfNotNull(annotationList, this.getAssociationOverrides(managedTypeOverride, defaults));
                this.addIfNotNull(annotationList, this.getEntityListeners(managedTypeOverride, defaults));
                this.addIfNotNull(annotationList, this.getConverts(managedTypeOverride, defaults));
                this.annotations = annotationList.toArray(new Annotation[0]);
                for (final Annotation ann : this.annotations) {
                    this.annotationsMap.put(ann.annotationType(), ann);
                }
                this.checkForOrphanProperties(managedTypeOverride);
            }
            else if (this.className != null) {
                final ManagedType managedTypeOverride = this.xmlContext.getManagedTypeOverride(this.className);
                final JaxbEntityListener entityListenerOverride = this.xmlContext.getEntityListenerOverride(this.className);
                final Annotation[] annotations2 = this.getPhysicalAnnotations();
                final List<Annotation> annotationList2 = new ArrayList<Annotation>(annotations2.length + 5);
                this.annotationsMap = new HashMap<Class, Annotation>(annotations2.length + 5);
                for (final Annotation annotation2 : annotations2) {
                    if (!JPAXMLOverriddenAnnotationReader.annotationToXml.containsKey(annotation2.annotationType())) {
                        annotationList2.add(annotation2);
                    }
                }
                this.preCalculateElementsForProperty(managedTypeOverride, entityListenerOverride);
                final Transient transientAnn = this.getTransient(defaults);
                if (transientAnn != null) {
                    annotationList2.add(transientAnn);
                }
                else {
                    if (defaults.canUseJavaAnnotations()) {
                        final Annotation annotation3 = this.getPhysicalAnnotation(Access.class);
                        this.addIfNotNull(annotationList2, annotation3);
                    }
                    this.getId(annotationList2, defaults);
                    this.getEmbeddedId(annotationList2, defaults);
                    this.getEmbedded(annotationList2, defaults);
                    this.getBasic(annotationList2, defaults);
                    this.getVersion(annotationList2, defaults);
                    this.getManyToOne(annotationList2, defaults);
                    this.getOneToOne(annotationList2, defaults);
                    this.getOneToMany(annotationList2, defaults);
                    this.getManyToMany(annotationList2, defaults);
                    this.getAny(annotationList2, defaults);
                    this.getManyToAny(annotationList2, defaults);
                    this.getElementCollection(annotationList2, defaults);
                    this.addIfNotNull(annotationList2, this.getSequenceGenerator(this.elementsForProperty, defaults));
                    this.addIfNotNull(annotationList2, this.getTableGenerator(this.elementsForProperty, defaults));
                    this.addIfNotNull(annotationList2, this.getConvertsForAttribute(this.elementsForProperty, defaults));
                }
                this.processEventAnnotations(annotationList2, defaults);
                this.annotations = annotationList2.toArray(new Annotation[0]);
                for (final Annotation ann2 : this.annotations) {
                    this.annotationsMap.put(ann2.annotationType(), ann2);
                }
            }
            else {
                this.annotations = this.getPhysicalAnnotations();
                this.annotationsMap = new HashMap<Class, Annotation>(this.annotations.length + 5);
                for (final Annotation ann3 : this.annotations) {
                    this.annotationsMap.put(ann3.annotationType(), ann3);
                }
            }
        }
    }
    
    private Annotation getConvertsForAttribute(final PropertyMappingElementCollector elementsForProperty, final XMLContext.Default defaults) {
        final Map<String, Convert> convertAnnotationsMap = new HashMap<String, Convert>();
        for (final JaxbBasic element : elementsForProperty.getBasic()) {
            final JaxbConvert convert = element.getConvert();
            if (convert != null) {
                this.applyXmlDefinedConverts(Collections.singletonList(convert), defaults, null, convertAnnotationsMap);
            }
        }
        for (final JaxbEmbedded element2 : elementsForProperty.getEmbedded()) {
            this.applyXmlDefinedConverts(element2.getConvert(), defaults, this.propertyName, convertAnnotationsMap);
        }
        for (final JaxbElementCollection element3 : elementsForProperty.getElementCollection()) {
            this.applyXmlDefinedConverts(element3.getConvert(), defaults, this.propertyName, convertAnnotationsMap);
        }
        if (defaults.canUseJavaAnnotations()) {
            this.applyPhysicalConvertAnnotations(this.propertyName, convertAnnotationsMap);
        }
        if (!convertAnnotationsMap.isEmpty()) {
            final AnnotationDescriptor groupingDescriptor = new AnnotationDescriptor(Converts.class);
            groupingDescriptor.setValue("value", convertAnnotationsMap.values().toArray(new Convert[0]));
            return AnnotationFactory.create(groupingDescriptor);
        }
        return null;
    }
    
    private Converts getConverts(final ManagedType root, final XMLContext.Default defaults) {
        final Map<String, Convert> convertAnnotationsMap = new HashMap<String, Convert>();
        if (root instanceof JaxbEntity) {
            this.applyXmlDefinedConverts(((JaxbEntity)root).getConvert(), defaults, null, convertAnnotationsMap);
        }
        if (defaults.canUseJavaAnnotations()) {
            this.applyPhysicalConvertAnnotations(null, convertAnnotationsMap);
        }
        if (!convertAnnotationsMap.isEmpty()) {
            final AnnotationDescriptor groupingDescriptor = new AnnotationDescriptor(Converts.class);
            groupingDescriptor.setValue("value", convertAnnotationsMap.values().toArray(new Convert[0]));
            return AnnotationFactory.create(groupingDescriptor);
        }
        return null;
    }
    
    private void applyXmlDefinedConverts(final List<JaxbConvert> elements, final XMLContext.Default defaults, final String attributeNamePrefix, final Map<String, Convert> convertAnnotationsMap) {
        for (final JaxbConvert convertElement : elements) {
            final AnnotationDescriptor convertAnnotationDescriptor = new AnnotationDescriptor(Convert.class);
            copyAttribute(convertAnnotationDescriptor, "attribute-name", convertElement.getAttributeName(), false);
            copyAttribute(convertAnnotationDescriptor, "disable-conversion", convertElement.isDisableConversion(), false);
            final String converter = convertElement.getConverter();
            if (converter != null) {
                final String converterClassName = XMLContext.buildSafeClassName(converter, defaults);
                try {
                    final Class<?> converterClass = this.classLoaderAccess.classForName(converterClassName);
                    convertAnnotationDescriptor.setValue("converter", converterClass);
                }
                catch (final ClassLoadingException e) {
                    throw new AnnotationException("Unable to find specified converter class id-class: " + converterClassName, (Throwable)e);
                }
            }
            final Convert convertAnnotation = AnnotationFactory.create(convertAnnotationDescriptor);
            final String qualifiedAttributeName = this.qualifyConverterAttributeName(attributeNamePrefix, convertAnnotation.attributeName());
            convertAnnotationsMap.put(qualifiedAttributeName, convertAnnotation);
        }
    }
    
    private String qualifyConverterAttributeName(final String attributeNamePrefix, final String specifiedAttributeName) {
        String qualifiedAttributeName;
        if (StringHelper.isNotEmpty(specifiedAttributeName)) {
            if (StringHelper.isNotEmpty(attributeNamePrefix)) {
                qualifiedAttributeName = attributeNamePrefix + "." + specifiedAttributeName;
            }
            else {
                qualifiedAttributeName = specifiedAttributeName;
            }
        }
        else {
            qualifiedAttributeName = "";
        }
        return qualifiedAttributeName;
    }
    
    private void applyPhysicalConvertAnnotations(final String attributeNamePrefix, final Map<String, Convert> convertAnnotationsMap) {
        final Convert physicalAnnotation = this.getPhysicalAnnotation(Convert.class);
        if (physicalAnnotation != null) {
            final String qualifiedAttributeName = this.qualifyConverterAttributeName(attributeNamePrefix, physicalAnnotation.attributeName());
            if (!convertAnnotationsMap.containsKey(qualifiedAttributeName)) {
                convertAnnotationsMap.put(qualifiedAttributeName, physicalAnnotation);
            }
        }
        final Converts physicalGroupingAnnotation = this.getPhysicalAnnotation(Converts.class);
        if (physicalGroupingAnnotation != null) {
            for (final Convert convertAnnotation : physicalGroupingAnnotation.value()) {
                final String qualifiedAttributeName2 = this.qualifyConverterAttributeName(attributeNamePrefix, convertAnnotation.attributeName());
                if (!convertAnnotationsMap.containsKey(qualifiedAttributeName2)) {
                    convertAnnotationsMap.put(qualifiedAttributeName2, convertAnnotation);
                }
            }
        }
    }
    
    private void checkForOrphanProperties(final ManagedType root) {
        Class<?> clazz;
        try {
            clazz = this.classLoaderAccess.classForName(this.className);
        }
        catch (final ClassLoadingException e) {
            return;
        }
        final AttributesContainer container = (root != null) ? root.getAttributes() : null;
        if (container != null) {
            final Set<String> properties = new HashSet<String>();
            for (final Field field : clazz.getFields()) {
                properties.add(field.getName());
            }
            for (final Method method : clazz.getMethods()) {
                final String name = method.getName();
                if (name.startsWith("get")) {
                    properties.add(Introspector.decapitalize(name.substring("get".length())));
                }
                else if (name.startsWith("is")) {
                    properties.add(Introspector.decapitalize(name.substring("is".length())));
                }
            }
            if (container instanceof JaxbAttributes) {
                final JaxbAttributes jaxbAttributes = (JaxbAttributes)container;
                this.checkForOrphanProperties(jaxbAttributes.getId(), properties, PropertyMappingElementCollector.PERSISTENT_ATTRIBUTE_NAME);
                this.checkForOrphanProperties(jaxbAttributes.getEmbeddedId(), properties, PropertyMappingElementCollector.PERSISTENT_ATTRIBUTE_NAME);
                this.checkForOrphanProperties(jaxbAttributes.getVersion(), properties, PropertyMappingElementCollector.PERSISTENT_ATTRIBUTE_NAME);
            }
            this.checkForOrphanProperties(container.getBasicAttributes(), properties, PropertyMappingElementCollector.PERSISTENT_ATTRIBUTE_NAME);
            this.checkForOrphanProperties(container.getManyToOneAttributes(), properties, PropertyMappingElementCollector.PERSISTENT_ATTRIBUTE_NAME);
            this.checkForOrphanProperties(container.getOneToManyAttributes(), properties, PropertyMappingElementCollector.PERSISTENT_ATTRIBUTE_NAME);
            this.checkForOrphanProperties(container.getOneToOneAttributes(), properties, PropertyMappingElementCollector.PERSISTENT_ATTRIBUTE_NAME);
            this.checkForOrphanProperties(container.getManyToManyAttributes(), properties, PropertyMappingElementCollector.PERSISTENT_ATTRIBUTE_NAME);
            this.checkForOrphanProperties(container.getElementCollectionAttributes(), properties, PropertyMappingElementCollector.PERSISTENT_ATTRIBUTE_NAME);
            this.checkForOrphanProperties(container.getEmbeddedAttributes(), properties, PropertyMappingElementCollector.PERSISTENT_ATTRIBUTE_NAME);
            this.checkForOrphanProperties(container.getTransients(), properties, PropertyMappingElementCollector.JAXB_TRANSIENT_NAME);
        }
    }
    
    private <T> void checkForOrphanProperties(final List<T> elements, final Set<String> properties, final Function<? super T, String> nameGetter) {
        for (final T element : elements) {
            this.checkForOrphanProperties(element, properties, nameGetter);
        }
    }
    
    private <T> void checkForOrphanProperties(final T element, final Set<String> properties, final Function<? super T, String> nameGetter) {
        if (element == null) {
            return;
        }
        final String propertyName = nameGetter.apply(element);
        if (!properties.contains(propertyName)) {
            JPAXMLOverriddenAnnotationReader.LOG.propertyNotFound(StringHelper.qualify(this.className, propertyName));
        }
    }
    
    private void addIfNotNull(final List<Annotation> annotationList, final Annotation annotation) {
        if (annotation != null) {
            annotationList.add(annotation);
        }
    }
    
    private Annotation getTableGenerator(final PropertyMappingElementCollector elementsForProperty, final XMLContext.Default defaults) {
        for (final JaxbId element : elementsForProperty.getId()) {
            final JaxbTableGenerator subelement = element.getTableGenerator();
            if (subelement != null) {
                return buildTableGeneratorAnnotation(subelement, defaults);
            }
        }
        if (elementsForProperty.isEmpty() && defaults.canUseJavaAnnotations()) {
            return this.getPhysicalAnnotation(TableGenerator.class);
        }
        return null;
    }
    
    private Annotation getSequenceGenerator(final PropertyMappingElementCollector elementsForProperty, final XMLContext.Default defaults) {
        for (final JaxbId element : elementsForProperty.getId()) {
            final JaxbSequenceGenerator subelement = element.getSequenceGenerator();
            if (subelement != null) {
                return buildSequenceGeneratorAnnotation(subelement);
            }
        }
        if (elementsForProperty.isEmpty() && defaults.canUseJavaAnnotations()) {
            return this.getPhysicalAnnotation(SequenceGenerator.class);
        }
        return null;
    }
    
    private void processEventAnnotations(final List<Annotation> annotationList, final XMLContext.Default defaults) {
        boolean eventElement = false;
        if (!this.elementsForProperty.getPrePersist().isEmpty()) {
            final AnnotationDescriptor ad = new AnnotationDescriptor(PrePersist.class);
            annotationList.add(AnnotationFactory.create(ad));
            eventElement = true;
        }
        else if (!this.elementsForProperty.getPreRemove().isEmpty()) {
            final AnnotationDescriptor ad = new AnnotationDescriptor(PreRemove.class);
            annotationList.add(AnnotationFactory.create(ad));
            eventElement = true;
        }
        else if (!this.elementsForProperty.getPreUpdate().isEmpty()) {
            final AnnotationDescriptor ad = new AnnotationDescriptor(PreUpdate.class);
            annotationList.add(AnnotationFactory.create(ad));
            eventElement = true;
        }
        else if (!this.elementsForProperty.getPostPersist().isEmpty()) {
            final AnnotationDescriptor ad = new AnnotationDescriptor(PostPersist.class);
            annotationList.add(AnnotationFactory.create(ad));
            eventElement = true;
        }
        else if (!this.elementsForProperty.getPostRemove().isEmpty()) {
            final AnnotationDescriptor ad = new AnnotationDescriptor(PostRemove.class);
            annotationList.add(AnnotationFactory.create(ad));
            eventElement = true;
        }
        else if (!this.elementsForProperty.getPostUpdate().isEmpty()) {
            final AnnotationDescriptor ad = new AnnotationDescriptor(PostUpdate.class);
            annotationList.add(AnnotationFactory.create(ad));
            eventElement = true;
        }
        else if (!this.elementsForProperty.getPostLoad().isEmpty()) {
            final AnnotationDescriptor ad = new AnnotationDescriptor(PostLoad.class);
            annotationList.add(AnnotationFactory.create(ad));
            eventElement = true;
        }
        if (!eventElement && defaults.canUseJavaAnnotations()) {
            Annotation ann = this.getPhysicalAnnotation(PrePersist.class);
            this.addIfNotNull(annotationList, ann);
            ann = this.getPhysicalAnnotation(PreRemove.class);
            this.addIfNotNull(annotationList, ann);
            ann = this.getPhysicalAnnotation(PreUpdate.class);
            this.addIfNotNull(annotationList, ann);
            ann = this.getPhysicalAnnotation(PostPersist.class);
            this.addIfNotNull(annotationList, ann);
            ann = this.getPhysicalAnnotation(PostRemove.class);
            this.addIfNotNull(annotationList, ann);
            ann = this.getPhysicalAnnotation(PostUpdate.class);
            this.addIfNotNull(annotationList, ann);
            ann = this.getPhysicalAnnotation(PostLoad.class);
            this.addIfNotNull(annotationList, ann);
        }
    }
    
    private EntityListeners getEntityListeners(final ManagedType root, final XMLContext.Default defaults) {
        final JaxbEntityListeners element = (root instanceof EntityOrMappedSuperclass) ? ((EntityOrMappedSuperclass)root).getEntityListeners() : null;
        if (element != null) {
            final List<Class<?>> entityListenerClasses = new ArrayList<Class<?>>();
            for (final JaxbEntityListener subelement : element.getEntityListener()) {
                final String className = subelement.getClazz();
                try {
                    entityListenerClasses.add(this.classLoaderAccess.classForName(XMLContext.buildSafeClassName(className, defaults)));
                }
                catch (final ClassLoadingException e) {
                    throw new AnnotationException("Unable to find class: " + className, (Throwable)e);
                }
            }
            final AnnotationDescriptor ad = new AnnotationDescriptor(EntityListeners.class);
            ad.setValue("value", entityListenerClasses.toArray(new Class[0]));
            return AnnotationFactory.create(ad);
        }
        if (defaults.canUseJavaAnnotations()) {
            return this.getPhysicalAnnotation(EntityListeners.class);
        }
        return null;
    }
    
    private JoinTable overridesDefaultsInJoinTable(final Annotation annotation, final XMLContext.Default defaults) {
        boolean defaultToJoinTable = !this.isPhysicalAnnotationPresent(JoinColumn.class) && !this.isPhysicalAnnotationPresent(JoinColumns.class);
        final Class<? extends Annotation> annotationClass = annotation.annotationType();
        defaultToJoinTable = (defaultToJoinTable && ((annotationClass == ManyToMany.class && StringHelper.isEmpty(((ManyToMany)annotation).mappedBy())) || (annotationClass == OneToMany.class && StringHelper.isEmpty(((OneToMany)annotation).mappedBy())) || annotationClass == ElementCollection.class));
        final Class<JoinTable> annotationType = JoinTable.class;
        if (defaultToJoinTable && (StringHelper.isNotEmpty(defaults.getCatalog()) || StringHelper.isNotEmpty(defaults.getSchema()))) {
            final AnnotationDescriptor ad = new AnnotationDescriptor(annotationType);
            if (defaults.canUseJavaAnnotations()) {
                final JoinTable table = this.getPhysicalAnnotation(annotationType);
                if (table != null) {
                    ad.setValue("name", table.name());
                    ad.setValue("schema", table.schema());
                    ad.setValue("catalog", table.catalog());
                    ad.setValue("uniqueConstraints", table.uniqueConstraints());
                    ad.setValue("joinColumns", table.joinColumns());
                    ad.setValue("inverseJoinColumns", table.inverseJoinColumns());
                }
            }
            if (StringHelper.isEmpty((String)ad.valueOf("schema")) && StringHelper.isNotEmpty(defaults.getSchema())) {
                ad.setValue("schema", defaults.getSchema());
            }
            if (StringHelper.isEmpty((String)ad.valueOf("catalog")) && StringHelper.isNotEmpty(defaults.getCatalog())) {
                ad.setValue("catalog", defaults.getCatalog());
            }
            return AnnotationFactory.create(ad);
        }
        if (defaults.canUseJavaAnnotations()) {
            return this.getPhysicalAnnotation(annotationType);
        }
        return null;
    }
    
    private Annotation overridesDefaultCascadePersist(final Annotation annotation, final XMLContext.Default defaults) {
        if (Boolean.TRUE.equals(defaults.getCascadePersist())) {
            final Class<? extends Annotation> annotationType = annotation.annotationType();
            if (annotationType == ManyToOne.class) {
                final ManyToOne manyToOne = (ManyToOne)annotation;
                final List<CascadeType> cascades = new ArrayList<CascadeType>(Arrays.asList(manyToOne.cascade()));
                if (!cascades.contains(CascadeType.ALL) && !cascades.contains(CascadeType.PERSIST)) {
                    cascades.add(CascadeType.PERSIST);
                    final AnnotationDescriptor ad = new AnnotationDescriptor(annotationType);
                    ad.setValue("cascade", cascades.toArray(new CascadeType[0]));
                    ad.setValue("targetEntity", manyToOne.targetEntity());
                    ad.setValue("fetch", manyToOne.fetch());
                    ad.setValue("optional", manyToOne.optional());
                    return AnnotationFactory.create(ad);
                }
                return annotation;
            }
            else if (annotationType == OneToOne.class) {
                final OneToOne oneToOne = (OneToOne)annotation;
                final List<CascadeType> cascades = new ArrayList<CascadeType>(Arrays.asList(oneToOne.cascade()));
                if (!cascades.contains(CascadeType.ALL) && !cascades.contains(CascadeType.PERSIST)) {
                    cascades.add(CascadeType.PERSIST);
                    final AnnotationDescriptor ad = new AnnotationDescriptor(annotationType);
                    ad.setValue("cascade", cascades.toArray(new CascadeType[0]));
                    ad.setValue("targetEntity", oneToOne.targetEntity());
                    ad.setValue("fetch", oneToOne.fetch());
                    ad.setValue("optional", oneToOne.optional());
                    ad.setValue("mappedBy", oneToOne.mappedBy());
                    ad.setValue("orphanRemoval", oneToOne.orphanRemoval());
                    return AnnotationFactory.create(ad);
                }
                return annotation;
            }
        }
        return annotation;
    }
    
    private void getJoinTable(final List<Annotation> annotationList, final AssociationAttribute associationAttribute, final XMLContext.Default defaults) {
        this.addIfNotNull(annotationList, this.buildJoinTable(associationAttribute.getJoinTable(), defaults));
    }
    
    private JoinTable buildJoinTable(final JaxbJoinTable subelement, final XMLContext.Default defaults) {
        final Class<JoinTable> annotationType = JoinTable.class;
        if (subelement == null) {
            return null;
        }
        final AnnotationDescriptor annotation = new AnnotationDescriptor(annotationType);
        copyAttribute(annotation, "name", subelement.getName(), false);
        copyAttribute(annotation, "catalog", subelement.getCatalog(), false);
        if (StringHelper.isNotEmpty(defaults.getCatalog()) && StringHelper.isEmpty((String)annotation.valueOf("catalog"))) {
            annotation.setValue("catalog", defaults.getCatalog());
        }
        copyAttribute(annotation, "schema", subelement.getSchema(), false);
        if (StringHelper.isNotEmpty(defaults.getSchema()) && StringHelper.isEmpty((String)annotation.valueOf("schema"))) {
            annotation.setValue("schema", defaults.getSchema());
        }
        buildUniqueConstraints(annotation, subelement.getUniqueConstraint());
        buildIndex(annotation, subelement.getIndex());
        annotation.setValue("joinColumns", this.getJoinColumns(subelement.getJoinColumn(), false));
        annotation.setValue("inverseJoinColumns", this.getJoinColumns(subelement.getInverseJoinColumn(), true));
        return AnnotationFactory.create(annotation);
    }
    
    private void getOneToMany(final List<Annotation> annotationList, final XMLContext.Default defaults) {
        final Class<OneToMany> annotationType = OneToMany.class;
        final List<JaxbOneToMany> elements = this.elementsForProperty.getOneToMany();
        for (final JaxbOneToMany element : elements) {
            final AnnotationDescriptor ad = new AnnotationDescriptor(annotationType);
            this.addTargetClass(element.getTargetEntity(), ad, "target-entity", defaults);
            this.getFetchType(ad, element.getFetch());
            this.getCascades(ad, element.getCascade(), defaults);
            this.getJoinTable(annotationList, element, defaults);
            this.buildJoinColumns(annotationList, element.getJoinColumn());
            copyAttribute(ad, "orphan-removal", element.isOrphanRemoval(), false);
            copyAttribute(ad, "mapped-by", element.getMappedBy(), false);
            annotationList.add(AnnotationFactory.create(ad));
            this.getOrderBy(annotationList, element.getOrderBy());
            this.getMapKey(annotationList, element.getMapKey());
            this.getMapKeyClass(annotationList, element.getMapKeyClass(), defaults);
            this.getMapKeyColumn(annotationList, element.getMapKeyColumn());
            this.getOrderColumn(annotationList, element.getOrderColumn());
            this.getMapKeyTemporal(annotationList, element.getMapKeyTemporal());
            this.getMapKeyEnumerated(annotationList, element.getMapKeyEnumerated());
            final Annotation annotation = this.getMapKeyAttributeOverrides(element.getMapKeyAttributeOverride(), defaults);
            this.addIfNotNull(annotationList, annotation);
            this.getMapKeyJoinColumns(annotationList, element.getMapKeyJoinColumn());
            this.getAccessType(annotationList, element.getAccess());
        }
        this.afterGetAssociation(annotationType, annotationList, defaults);
    }
    
    private void getOneToOne(final List<Annotation> annotationList, final XMLContext.Default defaults) {
        final Class<OneToOne> annotationType = OneToOne.class;
        final List<JaxbOneToOne> elements = this.elementsForProperty.getOneToOne();
        for (final JaxbOneToOne element : elements) {
            final AnnotationDescriptor ad = new AnnotationDescriptor(annotationType);
            this.addTargetClass(element.getTargetEntity(), ad, "target-entity", defaults);
            this.getFetchType(ad, element.getFetch());
            this.getCascades(ad, element.getCascade(), defaults);
            this.getJoinTable(annotationList, element, defaults);
            this.buildJoinColumns(annotationList, element.getJoinColumn());
            final Annotation annotation = this.getPrimaryKeyJoinColumns(element.getPrimaryKeyJoinColumn(), defaults, false);
            this.addIfNotNull(annotationList, annotation);
            copyAttribute(ad, "optional", element.isOptional(), false);
            copyAttribute(ad, "orphan-removal", element.isOrphanRemoval(), false);
            copyAttribute(ad, "mapped-by", element.getMappedBy(), false);
            annotationList.add(AnnotationFactory.create(ad));
            this.getAssociationId(annotationList, element.isId());
            this.getMapsId(annotationList, element.getMapsId());
            this.getAccessType(annotationList, element.getAccess());
        }
        this.afterGetAssociation(annotationType, annotationList, defaults);
    }
    
    private void getManyToOne(final List<Annotation> annotationList, final XMLContext.Default defaults) {
        final Class<ManyToOne> annotationType = ManyToOne.class;
        final List<JaxbManyToOne> elements = this.elementsForProperty.getManyToOne();
        for (final JaxbManyToOne element : elements) {
            final AnnotationDescriptor ad = new AnnotationDescriptor(annotationType);
            this.addTargetClass(element.getTargetEntity(), ad, "target-entity", defaults);
            this.getFetchType(ad, element.getFetch());
            this.getCascades(ad, element.getCascade(), defaults);
            this.getJoinTable(annotationList, element, defaults);
            this.buildJoinColumns(annotationList, element.getJoinColumn());
            copyAttribute(ad, "optional", element.isOptional(), false);
            annotationList.add(AnnotationFactory.create(ad));
            this.getAssociationId(annotationList, element.isId());
            this.getMapsId(annotationList, element.getMapsId());
            this.getAccessType(annotationList, element.getAccess());
        }
        this.afterGetAssociation(annotationType, annotationList, defaults);
    }
    
    private void getManyToMany(final List<Annotation> annotationList, final XMLContext.Default defaults) {
        final Class<ManyToMany> annotationType = ManyToMany.class;
        final List<JaxbManyToMany> elements = this.elementsForProperty.getManyToMany();
        for (final JaxbManyToMany element : elements) {
            final AnnotationDescriptor ad = new AnnotationDescriptor(annotationType);
            this.addTargetClass(element.getTargetEntity(), ad, "target-entity", defaults);
            this.getFetchType(ad, element.getFetch());
            this.getCascades(ad, element.getCascade(), defaults);
            this.getJoinTable(annotationList, element, defaults);
            copyAttribute(ad, "mapped-by", element.getMappedBy(), false);
            annotationList.add(AnnotationFactory.create(ad));
            this.getOrderBy(annotationList, element.getOrderBy());
            this.getMapKey(annotationList, element.getMapKey());
            this.getMapKeyClass(annotationList, element.getMapKeyClass(), defaults);
            this.getMapKeyColumn(annotationList, element.getMapKeyColumn());
            this.getOrderColumn(annotationList, element.getOrderColumn());
            this.getMapKeyTemporal(annotationList, element.getMapKeyTemporal());
            this.getMapKeyEnumerated(annotationList, element.getMapKeyEnumerated());
            final Annotation annotation = this.getMapKeyAttributeOverrides(element.getMapKeyAttributeOverride(), defaults);
            this.addIfNotNull(annotationList, annotation);
            this.getMapKeyJoinColumns(annotationList, element.getMapKeyJoinColumn());
            this.getAccessType(annotationList, element.getAccess());
        }
        this.afterGetAssociation(annotationType, annotationList, defaults);
    }
    
    private void getAny(final List<Annotation> annotationList, final XMLContext.Default defaults) {
        this.afterGetAssociation(Any.class, annotationList, defaults);
    }
    
    private void getManyToAny(final List<Annotation> annotationList, final XMLContext.Default defaults) {
        this.afterGetAssociation(ManyToAny.class, annotationList, defaults);
    }
    
    private void afterGetAssociation(final Class<? extends Annotation> annotationType, final List<Annotation> annotationList, final XMLContext.Default defaults) {
        if (this.elementsForProperty.isEmpty() && defaults.canUseJavaAnnotations()) {
            Annotation annotation = this.getPhysicalAnnotation(annotationType);
            if (annotation != null) {
                annotation = this.overridesDefaultCascadePersist(annotation, defaults);
                annotationList.add(annotation);
                annotation = this.overridesDefaultsInJoinTable(annotation, defaults);
                this.addIfNotNull(annotationList, annotation);
                annotation = this.getPhysicalAnnotation(JoinColumn.class);
                this.addIfNotNull(annotationList, annotation);
                annotation = this.getPhysicalAnnotation(JoinColumns.class);
                this.addIfNotNull(annotationList, annotation);
                annotation = this.getPhysicalAnnotation(PrimaryKeyJoinColumn.class);
                this.addIfNotNull(annotationList, annotation);
                annotation = this.getPhysicalAnnotation(PrimaryKeyJoinColumns.class);
                this.addIfNotNull(annotationList, annotation);
                annotation = this.getPhysicalAnnotation(MapKey.class);
                this.addIfNotNull(annotationList, annotation);
                annotation = this.getPhysicalAnnotation(OrderBy.class);
                this.addIfNotNull(annotationList, annotation);
                annotation = this.getPhysicalAnnotation(AttributeOverride.class);
                this.addIfNotNull(annotationList, annotation);
                annotation = this.getPhysicalAnnotation(AttributeOverrides.class);
                this.addIfNotNull(annotationList, annotation);
                annotation = this.getPhysicalAnnotation(AssociationOverride.class);
                this.addIfNotNull(annotationList, annotation);
                annotation = this.getPhysicalAnnotation(AssociationOverrides.class);
                this.addIfNotNull(annotationList, annotation);
                annotation = this.getPhysicalAnnotation(Lob.class);
                this.addIfNotNull(annotationList, annotation);
                annotation = this.getPhysicalAnnotation(Enumerated.class);
                this.addIfNotNull(annotationList, annotation);
                annotation = this.getPhysicalAnnotation(Temporal.class);
                this.addIfNotNull(annotationList, annotation);
                annotation = this.getPhysicalAnnotation(Column.class);
                this.addIfNotNull(annotationList, annotation);
                annotation = this.getPhysicalAnnotation(Columns.class);
                this.addIfNotNull(annotationList, annotation);
                annotation = this.getPhysicalAnnotation(MapKeyClass.class);
                this.addIfNotNull(annotationList, annotation);
                annotation = this.getPhysicalAnnotation(MapKeyTemporal.class);
                this.addIfNotNull(annotationList, annotation);
                annotation = this.getPhysicalAnnotation(MapKeyEnumerated.class);
                this.addIfNotNull(annotationList, annotation);
                annotation = this.getPhysicalAnnotation(MapKeyColumn.class);
                this.addIfNotNull(annotationList, annotation);
                annotation = this.getPhysicalAnnotation(MapKeyJoinColumn.class);
                this.addIfNotNull(annotationList, annotation);
                annotation = this.getPhysicalAnnotation(MapKeyJoinColumns.class);
                this.addIfNotNull(annotationList, annotation);
                annotation = this.getPhysicalAnnotation(OrderColumn.class);
                this.addIfNotNull(annotationList, annotation);
                annotation = this.getPhysicalAnnotation(Cascade.class);
                this.addIfNotNull(annotationList, annotation);
            }
            else if (this.isPhysicalAnnotationPresent(ElementCollection.class)) {
                annotation = this.overridesDefaultsInJoinTable(this.getPhysicalAnnotation(ElementCollection.class), defaults);
                this.addIfNotNull(annotationList, annotation);
                annotation = this.getPhysicalAnnotation(MapKey.class);
                this.addIfNotNull(annotationList, annotation);
                annotation = this.getPhysicalAnnotation(OrderBy.class);
                this.addIfNotNull(annotationList, annotation);
                annotation = this.getPhysicalAnnotation(AttributeOverride.class);
                this.addIfNotNull(annotationList, annotation);
                annotation = this.getPhysicalAnnotation(AttributeOverrides.class);
                this.addIfNotNull(annotationList, annotation);
                annotation = this.getPhysicalAnnotation(AssociationOverride.class);
                this.addIfNotNull(annotationList, annotation);
                annotation = this.getPhysicalAnnotation(AssociationOverrides.class);
                this.addIfNotNull(annotationList, annotation);
                annotation = this.getPhysicalAnnotation(Lob.class);
                this.addIfNotNull(annotationList, annotation);
                annotation = this.getPhysicalAnnotation(Enumerated.class);
                this.addIfNotNull(annotationList, annotation);
                annotation = this.getPhysicalAnnotation(Temporal.class);
                this.addIfNotNull(annotationList, annotation);
                annotation = this.getPhysicalAnnotation(Column.class);
                this.addIfNotNull(annotationList, annotation);
                annotation = this.getPhysicalAnnotation(OrderColumn.class);
                this.addIfNotNull(annotationList, annotation);
                annotation = this.getPhysicalAnnotation(MapKeyClass.class);
                this.addIfNotNull(annotationList, annotation);
                annotation = this.getPhysicalAnnotation(MapKeyTemporal.class);
                this.addIfNotNull(annotationList, annotation);
                annotation = this.getPhysicalAnnotation(MapKeyEnumerated.class);
                this.addIfNotNull(annotationList, annotation);
                annotation = this.getPhysicalAnnotation(MapKeyColumn.class);
                this.addIfNotNull(annotationList, annotation);
                annotation = this.getPhysicalAnnotation(MapKeyJoinColumn.class);
                this.addIfNotNull(annotationList, annotation);
                annotation = this.getPhysicalAnnotation(MapKeyJoinColumns.class);
                this.addIfNotNull(annotationList, annotation);
                annotation = this.getPhysicalAnnotation(CollectionTable.class);
                this.addIfNotNull(annotationList, annotation);
            }
        }
    }
    
    private void getMapKeyJoinColumns(final List<Annotation> annotationList, final List<JaxbMapKeyJoinColumn> elements) {
        final MapKeyJoinColumn[] joinColumns = this.buildMapKeyJoinColumns(elements);
        if (joinColumns.length > 0) {
            final AnnotationDescriptor ad = new AnnotationDescriptor(MapKeyJoinColumns.class);
            ad.setValue("value", joinColumns);
            annotationList.add(AnnotationFactory.create(ad));
        }
    }
    
    private MapKeyJoinColumn[] buildMapKeyJoinColumns(final List<JaxbMapKeyJoinColumn> elements) {
        final List<MapKeyJoinColumn> joinColumns = new ArrayList<MapKeyJoinColumn>();
        if (elements != null) {
            for (final JaxbMapKeyJoinColumn element : elements) {
                final AnnotationDescriptor column = new AnnotationDescriptor(MapKeyJoinColumn.class);
                copyAttribute(column, "name", element.getName(), false);
                copyAttribute(column, "referenced-column-name", element.getReferencedColumnName(), false);
                copyAttribute(column, "unique", element.isUnique(), false);
                copyAttribute(column, "nullable", element.isNullable(), false);
                copyAttribute(column, "insertable", element.isInsertable(), false);
                copyAttribute(column, "updatable", element.isUpdatable(), false);
                copyAttribute(column, "column-definition", element.getColumnDefinition(), false);
                copyAttribute(column, "table", element.getTable(), false);
                joinColumns.add(AnnotationFactory.create(column));
            }
        }
        return joinColumns.toArray(new MapKeyJoinColumn[0]);
    }
    
    private AttributeOverrides getMapKeyAttributeOverrides(final List<JaxbAttributeOverride> elements, final XMLContext.Default defaults) {
        final List<AttributeOverride> attributes = this.buildAttributeOverrides(elements, "map-key-attribute-override");
        return this.mergeAttributeOverrides(defaults, attributes, false);
    }
    
    private Cache getCaching(final ManagedType root, final XMLContext.Default defaults) {
        if (root instanceof JaxbEntity) {
            final JaxbCaching caching = ((JaxbEntity)root).getCaching();
            if (caching != null) {
                final AnnotationDescriptor ad = new AnnotationDescriptor(Cache.class);
                ad.setValue("usage", CacheConcurrencyStrategy.fromAccessType(caching.getAccess()));
                ad.setValue("region", caching.getRegion());
                ad.setValue("include", caching.getInclude().value());
                return AnnotationFactory.create(ad);
            }
        }
        if (defaults.canUseJavaAnnotations()) {
            return this.getPhysicalAnnotation(Cache.class);
        }
        return null;
    }
    
    private Cacheable getCacheable(final ManagedType root, final XMLContext.Default defaults) {
        if (root instanceof JaxbEntity) {
            final Boolean attValue = ((JaxbEntity)root).isCacheable();
            if (attValue != null) {
                final AnnotationDescriptor ad = new AnnotationDescriptor(Cacheable.class);
                ad.setValue("value", attValue);
                return AnnotationFactory.create(ad);
            }
        }
        if (defaults.canUseJavaAnnotations()) {
            return this.getPhysicalAnnotation(Cacheable.class);
        }
        return null;
    }
    
    private void getMapKeyEnumerated(final List<Annotation> annotationList, final EnumType enumType) {
        if (enumType != null) {
            final AnnotationDescriptor ad = new AnnotationDescriptor(MapKeyEnumerated.class);
            ad.setValue("value", enumType);
            annotationList.add(AnnotationFactory.create(ad));
        }
    }
    
    private void getMapKeyTemporal(final List<Annotation> annotationList, final TemporalType temporalType) {
        if (temporalType != null) {
            final AnnotationDescriptor ad = new AnnotationDescriptor(MapKeyTemporal.class);
            ad.setValue("value", temporalType);
            annotationList.add(AnnotationFactory.create(ad));
        }
    }
    
    private void getOrderColumn(final List<Annotation> annotationList, final JaxbOrderColumn element) {
        if (element != null) {
            final AnnotationDescriptor ad = new AnnotationDescriptor(OrderColumn.class);
            copyAttribute(ad, "name", element.getName(), false);
            copyAttribute(ad, "nullable", element.isNullable(), false);
            copyAttribute(ad, "insertable", element.isInsertable(), false);
            copyAttribute(ad, "updatable", element.isUpdatable(), false);
            copyAttribute(ad, "column-definition", element.getColumnDefinition(), false);
            annotationList.add(AnnotationFactory.create(ad));
        }
    }
    
    private void getMapsId(final List<Annotation> annotationList, final String mapsId) {
        if (mapsId != null) {
            final AnnotationDescriptor ad = new AnnotationDescriptor(MapsId.class);
            ad.setValue("value", mapsId);
            annotationList.add(AnnotationFactory.create(ad));
        }
    }
    
    private void getAssociationId(final List<Annotation> annotationList, final Boolean isId) {
        if (Boolean.TRUE.equals(isId)) {
            final AnnotationDescriptor ad = new AnnotationDescriptor(Id.class);
            annotationList.add(AnnotationFactory.create(ad));
        }
    }
    
    private void addTargetClass(final String className, final AnnotationDescriptor ad, final String nodeName, final XMLContext.Default defaults) {
        if (className != null) {
            Class<?> clazz;
            try {
                clazz = this.classLoaderAccess.classForName(XMLContext.buildSafeClassName(className, defaults));
            }
            catch (final ClassLoadingException e) {
                throw new AnnotationException("Unable to find " + nodeName + ": " + className, (Throwable)e);
            }
            ad.setValue(getJavaAttributeNameFromXMLOne(nodeName), clazz);
        }
    }
    
    private void getElementCollection(final List<Annotation> annotationList, final XMLContext.Default defaults) {
        for (final JaxbElementCollection element : this.elementsForProperty.getElementCollection()) {
            final AnnotationDescriptor ad = new AnnotationDescriptor(ElementCollection.class);
            this.addTargetClass(element.getTargetClass(), ad, "target-class", defaults);
            this.getFetchType(ad, element.getFetch());
            this.getOrderBy(annotationList, element.getOrderBy());
            this.getOrderColumn(annotationList, element.getOrderColumn());
            this.getMapKey(annotationList, element.getMapKey());
            this.getMapKeyClass(annotationList, element.getMapKeyClass(), defaults);
            this.getMapKeyTemporal(annotationList, element.getMapKeyTemporal());
            this.getMapKeyEnumerated(annotationList, element.getMapKeyEnumerated());
            this.getMapKeyColumn(annotationList, element.getMapKeyColumn());
            this.getMapKeyJoinColumns(annotationList, element.getMapKeyJoinColumn());
            Annotation annotation = this.getColumn(element.getColumn(), false, "element-collection");
            this.addIfNotNull(annotationList, annotation);
            this.getTemporal(annotationList, element.getTemporal());
            this.getEnumerated(annotationList, element.getEnumerated());
            this.getLob(annotationList, element.getLob());
            final List<AttributeOverride> attributes = new ArrayList<AttributeOverride>();
            attributes.addAll(this.buildAttributeOverrides(element.getMapKeyAttributeOverride(), "map-key-attribute-override"));
            attributes.addAll(this.buildAttributeOverrides(element.getAttributeOverride(), "attribute-override"));
            annotation = this.mergeAttributeOverrides(defaults, attributes, false);
            this.addIfNotNull(annotationList, annotation);
            annotation = this.getAssociationOverrides(element.getAssociationOverride(), defaults, false);
            this.addIfNotNull(annotationList, annotation);
            this.getCollectionTable(annotationList, element.getCollectionTable(), defaults);
            annotationList.add(AnnotationFactory.create(ad));
            this.getAccessType(annotationList, element.getAccess());
        }
    }
    
    private void getOrderBy(final List<Annotation> annotationList, final String orderBy) {
        if (orderBy != null) {
            final AnnotationDescriptor ad = new AnnotationDescriptor(OrderBy.class);
            ad.setValue("value", orderBy);
            annotationList.add(AnnotationFactory.create(ad));
        }
    }
    
    private void getMapKey(final List<Annotation> annotationList, final JaxbMapKey element) {
        if (element != null) {
            final AnnotationDescriptor ad = new AnnotationDescriptor(MapKey.class);
            copyAttribute(ad, "name", element.getName(), false);
            annotationList.add(AnnotationFactory.create(ad));
        }
    }
    
    private void getMapKeyColumn(final List<Annotation> annotationList, final JaxbMapKeyColumn element) {
        if (element != null) {
            final AnnotationDescriptor ad = new AnnotationDescriptor(MapKeyColumn.class);
            copyAttribute(ad, "name", element.getName(), false);
            copyAttribute(ad, "unique", element.isUnique(), false);
            copyAttribute(ad, "nullable", element.isNullable(), false);
            copyAttribute(ad, "insertable", element.isInsertable(), false);
            copyAttribute(ad, "updatable", element.isUpdatable(), false);
            copyAttribute(ad, "column-definition", element.getColumnDefinition(), false);
            copyAttribute(ad, "table", element.getTable(), false);
            copyAttribute(ad, "length", element.getLength(), false);
            copyAttribute(ad, "precision", element.getPrecision(), false);
            copyAttribute(ad, "scale", element.getScale(), false);
            annotationList.add(AnnotationFactory.create(ad));
        }
    }
    
    private void getMapKeyClass(final List<Annotation> annotationList, final JaxbMapKeyClass element, final XMLContext.Default defaults) {
        final String nodeName = "map-key-class";
        if (element != null) {
            final String mapKeyClassName = element.getClazz();
            final AnnotationDescriptor ad = new AnnotationDescriptor(MapKeyClass.class);
            if (StringHelper.isNotEmpty(mapKeyClassName)) {
                Class<?> clazz;
                try {
                    clazz = this.classLoaderAccess.classForName(XMLContext.buildSafeClassName(mapKeyClassName, defaults));
                }
                catch (final ClassLoadingException e) {
                    throw new AnnotationException("Unable to find " + nodeName + ": " + mapKeyClassName, (Throwable)e);
                }
                ad.setValue("value", clazz);
            }
            annotationList.add(AnnotationFactory.create(ad));
        }
    }
    
    private void getCollectionTable(final List<Annotation> annotationList, final JaxbCollectionTable element, final XMLContext.Default defaults) {
        if (element != null) {
            final AnnotationDescriptor annotation = new AnnotationDescriptor(CollectionTable.class);
            copyAttribute(annotation, "name", element.getName(), false);
            copyAttribute(annotation, "catalog", element.getCatalog(), false);
            if (StringHelper.isNotEmpty(defaults.getCatalog()) && StringHelper.isEmpty((String)annotation.valueOf("catalog"))) {
                annotation.setValue("catalog", defaults.getCatalog());
            }
            copyAttribute(annotation, "schema", element.getSchema(), false);
            if (StringHelper.isNotEmpty(defaults.getSchema()) && StringHelper.isEmpty((String)annotation.valueOf("schema"))) {
                annotation.setValue("schema", defaults.getSchema());
            }
            final JoinColumn[] joinColumns = this.getJoinColumns(element.getJoinColumn(), false);
            if (joinColumns.length > 0) {
                annotation.setValue("joinColumns", joinColumns);
            }
            buildUniqueConstraints(annotation, element.getUniqueConstraint());
            buildIndex(annotation, element.getIndex());
            annotationList.add(AnnotationFactory.create(annotation));
        }
    }
    
    private void buildJoinColumns(final List<Annotation> annotationList, final List<JaxbJoinColumn> elements) {
        final JoinColumn[] joinColumns = this.getJoinColumns(elements, false);
        if (joinColumns.length > 0) {
            final AnnotationDescriptor ad = new AnnotationDescriptor(JoinColumns.class);
            ad.setValue("value", joinColumns);
            annotationList.add(AnnotationFactory.create(ad));
        }
    }
    
    private void getCascades(final AnnotationDescriptor ad, final JaxbCascadeType element, final XMLContext.Default defaults) {
        final List<CascadeType> cascades = new ArrayList<CascadeType>();
        if (element != null) {
            if (element.getCascadeAll() != null) {
                cascades.add(CascadeType.ALL);
            }
            if (element.getCascadePersist() != null) {
                cascades.add(CascadeType.PERSIST);
            }
            if (element.getCascadeMerge() != null) {
                cascades.add(CascadeType.MERGE);
            }
            if (element.getCascadeRemove() != null) {
                cascades.add(CascadeType.REMOVE);
            }
            if (element.getCascadeRefresh() != null) {
                cascades.add(CascadeType.REFRESH);
            }
            if (element.getCascadeDetach() != null) {
                cascades.add(CascadeType.DETACH);
            }
        }
        if (Boolean.TRUE.equals(defaults.getCascadePersist()) && !cascades.contains(CascadeType.ALL) && !cascades.contains(CascadeType.PERSIST)) {
            cascades.add(CascadeType.PERSIST);
        }
        if (cascades.size() > 0) {
            ad.setValue("cascade", cascades.toArray(new CascadeType[0]));
        }
    }
    
    private void getEmbedded(final List<Annotation> annotationList, final XMLContext.Default defaults) {
        for (final JaxbEmbedded element : this.elementsForProperty.getEmbedded()) {
            final AnnotationDescriptor ad = new AnnotationDescriptor(Embedded.class);
            annotationList.add(AnnotationFactory.create(ad));
            Annotation annotation = this.getAttributeOverrides(element.getAttributeOverride(), defaults, false);
            this.addIfNotNull(annotationList, annotation);
            annotation = this.getAssociationOverrides(element.getAssociationOverride(), defaults, false);
            this.addIfNotNull(annotationList, annotation);
            this.getAccessType(annotationList, element.getAccess());
        }
        if (this.elementsForProperty.isEmpty() && defaults.canUseJavaAnnotations()) {
            Annotation annotation2 = this.getPhysicalAnnotation(Embedded.class);
            if (annotation2 != null) {
                annotationList.add(annotation2);
                annotation2 = this.getPhysicalAnnotation(AttributeOverride.class);
                this.addIfNotNull(annotationList, annotation2);
                annotation2 = this.getPhysicalAnnotation(AttributeOverrides.class);
                this.addIfNotNull(annotationList, annotation2);
                annotation2 = this.getPhysicalAnnotation(AssociationOverride.class);
                this.addIfNotNull(annotationList, annotation2);
                annotation2 = this.getPhysicalAnnotation(AssociationOverrides.class);
                this.addIfNotNull(annotationList, annotation2);
            }
        }
    }
    
    private Transient getTransient(final XMLContext.Default defaults) {
        if (!this.elementsForProperty.getTransient().isEmpty()) {
            final AnnotationDescriptor ad = new AnnotationDescriptor(Transient.class);
            return AnnotationFactory.create(ad);
        }
        if (this.elementsForProperty.isEmpty() && defaults.canUseJavaAnnotations()) {
            return this.getPhysicalAnnotation(Transient.class);
        }
        return null;
    }
    
    private void getVersion(final List<Annotation> annotationList, final XMLContext.Default defaults) {
        for (final JaxbVersion element : this.elementsForProperty.getVersion()) {
            final Annotation annotation = this.buildColumns(element.getColumn(), "version");
            this.addIfNotNull(annotationList, annotation);
            this.getTemporal(annotationList, element.getTemporal());
            final AnnotationDescriptor basic = new AnnotationDescriptor(Version.class);
            annotationList.add(AnnotationFactory.create(basic));
            this.getAccessType(annotationList, element.getAccess());
        }
        if (this.elementsForProperty.isEmpty() && defaults.canUseJavaAnnotations()) {
            Annotation annotation2 = this.getPhysicalAnnotation(Version.class);
            if (annotation2 != null) {
                annotationList.add(annotation2);
                annotation2 = this.getPhysicalAnnotation(Column.class);
                this.addIfNotNull(annotationList, annotation2);
                annotation2 = this.getPhysicalAnnotation(Columns.class);
                this.addIfNotNull(annotationList, annotation2);
                annotation2 = this.getPhysicalAnnotation(Temporal.class);
                this.addIfNotNull(annotationList, annotation2);
            }
        }
    }
    
    private void getBasic(final List<Annotation> annotationList, final XMLContext.Default defaults) {
        for (final JaxbBasic element : this.elementsForProperty.getBasic()) {
            final Annotation annotation = this.buildColumns(element.getColumn(), "basic");
            this.addIfNotNull(annotationList, annotation);
            this.getAccessType(annotationList, element.getAccess());
            this.getTemporal(annotationList, element.getTemporal());
            this.getLob(annotationList, element.getLob());
            this.getEnumerated(annotationList, element.getEnumerated());
            final AnnotationDescriptor basic = new AnnotationDescriptor(Basic.class);
            this.getFetchType(basic, element.getFetch());
            copyAttribute(basic, "optional", element.isOptional(), false);
            annotationList.add(AnnotationFactory.create(basic));
            this.getType(annotationList, element.getType());
            this.getJdbcTypeCode(annotationList, element.getJdbcTypeCode());
            this.getTenantId(annotationList, element);
        }
        if (this.elementsForProperty.isEmpty() && defaults.canUseJavaAnnotations()) {
            Annotation annotation2 = this.getPhysicalAnnotation(Basic.class);
            this.addIfNotNull(annotationList, annotation2);
            annotation2 = this.getPhysicalAnnotation(Lob.class);
            this.addIfNotNull(annotationList, annotation2);
            annotation2 = this.getPhysicalAnnotation(Enumerated.class);
            this.addIfNotNull(annotationList, annotation2);
            annotation2 = this.getPhysicalAnnotation(Temporal.class);
            this.addIfNotNull(annotationList, annotation2);
            annotation2 = this.getPhysicalAnnotation(Column.class);
            this.addIfNotNull(annotationList, annotation2);
            annotation2 = this.getPhysicalAnnotation(Columns.class);
            this.addIfNotNull(annotationList, annotation2);
            annotation2 = this.getPhysicalAnnotation(AttributeOverride.class);
            this.addIfNotNull(annotationList, annotation2);
            annotation2 = this.getPhysicalAnnotation(AttributeOverrides.class);
            this.addIfNotNull(annotationList, annotation2);
            annotation2 = this.getPhysicalAnnotation(AssociationOverride.class);
            this.addIfNotNull(annotationList, annotation2);
            annotation2 = this.getPhysicalAnnotation(AssociationOverrides.class);
            this.addIfNotNull(annotationList, annotation2);
            annotation2 = this.getPhysicalAnnotation(ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Type.class);
            this.addIfNotNull(annotationList, annotation2);
            annotation2 = this.getPhysicalAnnotation(JdbcTypeCode.class);
            this.addIfNotNull(annotationList, annotation2);
        }
    }
    
    private void getTenantId(final List<Annotation> annotationList, final JaxbBasic element) {
        if (element instanceof JaxbTenantId) {
            final AnnotationDescriptor ad = new AnnotationDescriptor(TenantId.class);
            annotationList.add(AnnotationFactory.create(ad));
        }
    }
    
    private void getType(final List<Annotation> annotationList, final JaxbColumnType type) {
        if (type != null) {
            final AnnotationDescriptor ad = new AnnotationDescriptor(ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Type.class);
            ad.setValue("value", this.classLoaderAccess.classForName(type.getValue()));
            final Parameter[] parameters = new Parameter[type.getParameters().size()];
            for (int i = 0; i < parameters.length; ++i) {
                final JaxbConfigurationParameter parameter = type.getParameters().get(i);
                final AnnotationDescriptor param = new AnnotationDescriptor(Parameter.class);
                param.setValue("name", parameter.getName());
                param.setValue("value", parameter.getValue());
                parameters[i] = AnnotationFactory.create(param);
            }
            ad.setValue("parameters", parameters);
            annotationList.add(AnnotationFactory.create(ad));
        }
    }
    
    private void getUuidGenerator(final List<Annotation> annotationList, final JaxbUuidGenerator uuidGenerator) {
        if (uuidGenerator != null) {
            final AnnotationDescriptor ad = new AnnotationDescriptor(UuidGenerator.class);
            ad.setValue("style", uuidGenerator.getStyle());
            annotationList.add(AnnotationFactory.create(ad));
        }
    }
    
    private void getJdbcTypeCode(final List<Annotation> annotationList, final Integer jdbcTypeCode) {
        if (jdbcTypeCode != null) {
            final AnnotationDescriptor ad = new AnnotationDescriptor(JdbcTypeCode.class);
            ad.setValue("value", jdbcTypeCode);
            annotationList.add(AnnotationFactory.create(ad));
        }
    }
    
    private void getEnumerated(final List<Annotation> annotationList, final EnumType enumType) {
        if (enumType != null) {
            final AnnotationDescriptor ad = new AnnotationDescriptor(Enumerated.class);
            ad.setValue("value", enumType);
            annotationList.add(AnnotationFactory.create(ad));
        }
    }
    
    private void getLob(final List<Annotation> annotationList, final JaxbLob element) {
        if (element != null) {
            annotationList.add(AnnotationFactory.create(new AnnotationDescriptor(Lob.class)));
        }
    }
    
    private void getFetchType(final AnnotationDescriptor descriptor, final FetchType type) {
        if (type != null) {
            descriptor.setValue("fetch", type);
        }
    }
    
    private void getEmbeddedId(final List<Annotation> annotationList, final XMLContext.Default defaults) {
        for (final JaxbEmbeddedId element : this.elementsForProperty.getEmbeddedId()) {
            if (this.isProcessingId(defaults)) {
                final Annotation annotation = this.getAttributeOverrides(element.getAttributeOverride(), defaults, false);
                this.addIfNotNull(annotationList, annotation);
                final AnnotationDescriptor ad = new AnnotationDescriptor(EmbeddedId.class);
                annotationList.add(AnnotationFactory.create(ad));
                this.getAccessType(annotationList, element.getAccess());
            }
        }
        if (this.elementsForProperty.isEmpty() && defaults.canUseJavaAnnotations()) {
            Annotation annotation2 = this.getPhysicalAnnotation(EmbeddedId.class);
            if (annotation2 != null) {
                annotationList.add(annotation2);
                annotation2 = this.getPhysicalAnnotation(Column.class);
                this.addIfNotNull(annotationList, annotation2);
                annotation2 = this.getPhysicalAnnotation(Columns.class);
                this.addIfNotNull(annotationList, annotation2);
                annotation2 = this.getPhysicalAnnotation(GeneratedValue.class);
                this.addIfNotNull(annotationList, annotation2);
                annotation2 = this.getPhysicalAnnotation(Temporal.class);
                this.addIfNotNull(annotationList, annotation2);
                annotation2 = this.getPhysicalAnnotation(TableGenerator.class);
                this.addIfNotNull(annotationList, annotation2);
                annotation2 = this.getPhysicalAnnotation(SequenceGenerator.class);
                this.addIfNotNull(annotationList, annotation2);
                annotation2 = this.getPhysicalAnnotation(AttributeOverride.class);
                this.addIfNotNull(annotationList, annotation2);
                annotation2 = this.getPhysicalAnnotation(AttributeOverrides.class);
                this.addIfNotNull(annotationList, annotation2);
                annotation2 = this.getPhysicalAnnotation(AssociationOverride.class);
                this.addIfNotNull(annotationList, annotation2);
                annotation2 = this.getPhysicalAnnotation(AssociationOverrides.class);
                this.addIfNotNull(annotationList, annotation2);
            }
        }
    }
    
    private void preCalculateElementsForProperty(final ManagedType managedType, final JaxbEntityListener entityListener) {
        this.elementsForProperty = new PropertyMappingElementCollector(this.propertyName);
        final AttributesContainer attributes = (managedType == null) ? null : managedType.getAttributes();
        if (attributes != null) {
            this.elementsForProperty.collectPersistentAttributesIfMatching(attributes);
        }
        if (managedType instanceof LifecycleCallbackContainer) {
            this.elementsForProperty.collectLifecycleCallbacksIfMatching((LifecycleCallbackContainer)managedType);
        }
        if (entityListener != null) {
            this.elementsForProperty.collectLifecycleCallbacksIfMatching(entityListener);
        }
        this.elementsForProperty.collectTenantIdIfMatching(managedType);
    }
    
    private void getId(final List<Annotation> annotationList, final XMLContext.Default defaults) {
        for (final JaxbId element : this.elementsForProperty.getId()) {
            final boolean processId = this.isProcessingId(defaults);
            if (processId) {
                Annotation annotation = this.buildColumns(element.getColumn(), "id");
                this.addIfNotNull(annotationList, annotation);
                annotation = this.buildGeneratedValue(element.getGeneratedValue());
                this.addIfNotNull(annotationList, annotation);
                this.getTemporal(annotationList, element.getTemporal());
                annotation = this.getTableGenerator(element.getTableGenerator(), defaults);
                this.addIfNotNull(annotationList, annotation);
                annotation = this.getSequenceGenerator(element.getSequenceGenerator(), defaults);
                this.addIfNotNull(annotationList, annotation);
                final AnnotationDescriptor id = new AnnotationDescriptor(Id.class);
                annotationList.add(AnnotationFactory.create(id));
                this.getAccessType(annotationList, element.getAccess());
                this.getType(annotationList, element.getType());
                this.getJdbcTypeCode(annotationList, element.getJdbcTypeCode());
                this.getUuidGenerator(annotationList, element.getUuidGenerator());
            }
        }
        if (this.elementsForProperty.isEmpty() && defaults.canUseJavaAnnotations()) {
            Annotation annotation2 = this.getPhysicalAnnotation(Id.class);
            if (annotation2 != null) {
                annotationList.add(annotation2);
                annotation2 = this.getPhysicalAnnotation(Column.class);
                this.addIfNotNull(annotationList, annotation2);
                annotation2 = this.getPhysicalAnnotation(Columns.class);
                this.addIfNotNull(annotationList, annotation2);
                annotation2 = this.getPhysicalAnnotation(GeneratedValue.class);
                this.addIfNotNull(annotationList, annotation2);
                annotation2 = this.getPhysicalAnnotation(Temporal.class);
                this.addIfNotNull(annotationList, annotation2);
                annotation2 = this.getPhysicalAnnotation(TableGenerator.class);
                this.addIfNotNull(annotationList, annotation2);
                annotation2 = this.getPhysicalAnnotation(SequenceGenerator.class);
                this.addIfNotNull(annotationList, annotation2);
                annotation2 = this.getPhysicalAnnotation(AttributeOverride.class);
                this.addIfNotNull(annotationList, annotation2);
                annotation2 = this.getPhysicalAnnotation(AttributeOverrides.class);
                this.addIfNotNull(annotationList, annotation2);
                annotation2 = this.getPhysicalAnnotation(AssociationOverride.class);
                this.addIfNotNull(annotationList, annotation2);
                annotation2 = this.getPhysicalAnnotation(AssociationOverrides.class);
                this.addIfNotNull(annotationList, annotation2);
            }
        }
    }
    
    private boolean isProcessingId(final XMLContext.Default defaults) {
        final boolean isExplicit = defaults.getAccess() != null;
        final boolean correctAccess = (PropertyType.PROPERTY.equals(this.propertyType) && AccessType.PROPERTY.equals(defaults.getAccess())) || (PropertyType.FIELD.equals(this.propertyType) && AccessType.FIELD.equals(defaults.getAccess()));
        final boolean hasId = defaults.canUseJavaAnnotations() && (this.isPhysicalAnnotationPresent(Id.class) || this.isPhysicalAnnotationPresent(EmbeddedId.class));
        final boolean mirrorAttributeIsId = defaults.canUseJavaAnnotations() && HCANNHelper.hasAnnotation(this.mirroredAttribute, Id.class, EmbeddedId.class);
        final boolean propertyIsDefault = PropertyType.PROPERTY.equals(this.propertyType) && !mirrorAttributeIsId;
        return correctAccess || (!isExplicit && hasId) || (!isExplicit && propertyIsDefault);
    }
    
    private Columns buildColumns(final JaxbColumn element, final String nodeName) {
        if (element == null) {
            return null;
        }
        final List<Column> columns = new ArrayList<Column>(1);
        columns.add(this.getColumn(element, false, nodeName));
        final AnnotationDescriptor columnsDescr = new AnnotationDescriptor(Columns.class);
        columnsDescr.setValue("columns", columns.toArray(new Column[0]));
        return AnnotationFactory.create(columnsDescr);
    }
    
    private Columns buildColumns(final List<JaxbColumn> elements, final String nodeName) {
        final List<Column> columns = new ArrayList<Column>(elements.size());
        for (final JaxbColumn element : elements) {
            columns.add(this.getColumn(element, false, nodeName));
        }
        if (columns.size() > 0) {
            final AnnotationDescriptor columnsDescr = new AnnotationDescriptor(Columns.class);
            columnsDescr.setValue("columns", columns.toArray(new Column[columns.size()]));
            return AnnotationFactory.create(columnsDescr);
        }
        return null;
    }
    
    private GeneratedValue buildGeneratedValue(final JaxbGeneratedValue element) {
        if (element != null) {
            final AnnotationDescriptor ad = new AnnotationDescriptor(GeneratedValue.class);
            final GenerationType strategy = element.getStrategy();
            if (strategy != null) {
                ad.setValue("strategy", strategy);
            }
            copyAttribute(ad, "generator", element.getGenerator(), false);
            return AnnotationFactory.create(ad);
        }
        return null;
    }
    
    private void getTemporal(final List<Annotation> annotationList, final TemporalType type) {
        if (type != null) {
            final AnnotationDescriptor ad = new AnnotationDescriptor(Temporal.class);
            ad.setValue("value", type);
            annotationList.add(AnnotationFactory.create(ad));
        }
    }
    
    private void getAccessType(final List<Annotation> annotationList, final AccessType type) {
        if (this.element == null) {
            return;
        }
        if (type != null) {
            final AnnotationDescriptor ad = new AnnotationDescriptor(Access.class);
            if ((AccessType.PROPERTY.equals(type) && this.element instanceof Method) || (AccessType.FIELD.equals(type) && this.element instanceof Field)) {
                return;
            }
            ad.setValue("value", type);
            annotationList.add(AnnotationFactory.create(ad));
        }
    }
    
    private AssociationOverrides getAssociationOverrides(final ManagedType root, final XMLContext.Default defaults) {
        return this.getAssociationOverrides((root instanceof JaxbEntity) ? ((JaxbEntity)root).getAssociationOverride() : Collections.emptyList(), defaults, true);
    }
    
    private AssociationOverrides getAssociationOverrides(final List<JaxbAssociationOverride> elements, final XMLContext.Default defaults, final boolean mergeWithAnnotations) {
        final List<AssociationOverride> attributes = this.buildAssociationOverrides(elements, defaults);
        if (mergeWithAnnotations && defaults.canUseJavaAnnotations()) {
            final AssociationOverride annotation = this.getPhysicalAnnotation(AssociationOverride.class);
            this.addAssociationOverrideIfNeeded(annotation, attributes);
            final AssociationOverrides annotations = this.getPhysicalAnnotation(AssociationOverrides.class);
            if (annotations != null) {
                for (final AssociationOverride current : annotations.value()) {
                    this.addAssociationOverrideIfNeeded(current, attributes);
                }
            }
        }
        if (attributes.size() > 0) {
            final AnnotationDescriptor ad = new AnnotationDescriptor(AssociationOverrides.class);
            ad.setValue("value", attributes.toArray(new AssociationOverride[0]));
            return AnnotationFactory.create(ad);
        }
        return null;
    }
    
    private List<AssociationOverride> buildAssociationOverrides(final List<JaxbAssociationOverride> elements, final XMLContext.Default defaults) {
        final List<AssociationOverride> overrides = new ArrayList<AssociationOverride>();
        if (elements != null && elements.size() > 0) {
            for (final JaxbAssociationOverride current : elements) {
                final AnnotationDescriptor override = new AnnotationDescriptor(AssociationOverride.class);
                copyAttribute(override, "name", current.getName(), true);
                override.setValue("joinColumns", this.getJoinColumns(current.getJoinColumn(), false));
                final JoinTable joinTable = this.buildJoinTable(current.getJoinTable(), defaults);
                if (joinTable != null) {
                    override.setValue("joinTable", joinTable);
                }
                overrides.add(AnnotationFactory.create(override));
            }
        }
        return overrides;
    }
    
    private JoinColumn[] getJoinColumns(final List<JaxbJoinColumn> subelements, final boolean isInverse) {
        final List<JoinColumn> joinColumns = new ArrayList<JoinColumn>();
        if (subelements != null) {
            for (final JaxbJoinColumn subelement : subelements) {
                final AnnotationDescriptor column = new AnnotationDescriptor(JoinColumn.class);
                copyAttribute(column, "name", subelement.getName(), false);
                copyAttribute(column, "referenced-column-name", subelement.getReferencedColumnName(), false);
                copyAttribute(column, "unique", subelement.isUnique(), false);
                copyAttribute(column, "nullable", subelement.isNullable(), false);
                copyAttribute(column, "insertable", subelement.isInsertable(), false);
                copyAttribute(column, "updatable", subelement.isUpdatable(), false);
                copyAttribute(column, "column-definition", subelement.getColumnDefinition(), false);
                copyAttribute(column, "table", subelement.getTable(), false);
                joinColumns.add(AnnotationFactory.create(column));
            }
        }
        return joinColumns.toArray(new JoinColumn[0]);
    }
    
    private void addAssociationOverrideIfNeeded(final AssociationOverride annotation, final List<AssociationOverride> overrides) {
        if (annotation != null) {
            final String overrideName = annotation.name();
            boolean present = false;
            for (final AssociationOverride current : overrides) {
                if (current.name().equals(overrideName)) {
                    present = true;
                    break;
                }
            }
            if (!present) {
                overrides.add(annotation);
            }
        }
    }
    
    private AttributeOverrides getAttributeOverrides(final ManagedType root, final XMLContext.Default defaults) {
        return this.getAttributeOverrides((root instanceof JaxbEntity) ? ((JaxbEntity)root).getAttributeOverride() : Collections.emptyList(), defaults, true);
    }
    
    private AttributeOverrides getAttributeOverrides(final List<JaxbAttributeOverride> elements, final XMLContext.Default defaults, final boolean mergeWithAnnotations) {
        final List<AttributeOverride> attributes = this.buildAttributeOverrides(elements, "attribute-override");
        return this.mergeAttributeOverrides(defaults, attributes, mergeWithAnnotations);
    }
    
    private AttributeOverrides mergeAttributeOverrides(final XMLContext.Default defaults, final List<AttributeOverride> attributes, final boolean mergeWithAnnotations) {
        if (mergeWithAnnotations && defaults.canUseJavaAnnotations()) {
            final AttributeOverride annotation = this.getPhysicalAnnotation(AttributeOverride.class);
            this.addAttributeOverrideIfNeeded(annotation, attributes);
            final AttributeOverrides annotations = this.getPhysicalAnnotation(AttributeOverrides.class);
            if (annotations != null) {
                for (final AttributeOverride current : annotations.value()) {
                    this.addAttributeOverrideIfNeeded(current, attributes);
                }
            }
        }
        if (attributes.size() > 0) {
            final AnnotationDescriptor ad = new AnnotationDescriptor(AttributeOverrides.class);
            ad.setValue("value", attributes.toArray(new AttributeOverride[attributes.size()]));
            return AnnotationFactory.create(ad);
        }
        return null;
    }
    
    private List<AttributeOverride> buildAttributeOverrides(final List<JaxbAttributeOverride> subelements, final String nodeName) {
        final List<AttributeOverride> overrides = new ArrayList<AttributeOverride>();
        if (subelements != null && subelements.size() > 0) {
            for (final JaxbAttributeOverride current : subelements) {
                final AnnotationDescriptor override = new AnnotationDescriptor(AttributeOverride.class);
                copyAttribute(override, "name", current.getName(), true);
                final JaxbColumn column = current.getColumn();
                override.setValue("column", this.getColumn(column, true, nodeName));
                overrides.add(AnnotationFactory.create(override));
            }
        }
        return overrides;
    }
    
    private Column getColumn(final JaxbColumn element, final boolean isMandatory, final String nodeName) {
        if (element != null) {
            final AnnotationDescriptor column = new AnnotationDescriptor(Column.class);
            copyAttribute(column, "name", element.getName(), false);
            copyAttribute(column, "unique", element.isUnique(), false);
            copyAttribute(column, "nullable", element.isNullable(), false);
            copyAttribute(column, "insertable", element.isInsertable(), false);
            copyAttribute(column, "updatable", element.isUpdatable(), false);
            copyAttribute(column, "column-definition", element.getColumnDefinition(), false);
            copyAttribute(column, "table", element.getTable(), false);
            copyAttribute(column, "length", element.getLength(), false);
            copyAttribute(column, "precision", element.getPrecision(), false);
            copyAttribute(column, "scale", element.getScale(), false);
            return AnnotationFactory.create(column);
        }
        if (isMandatory) {
            throw new AnnotationException(nodeName + ".column is mandatory. Activate schema validation for more information");
        }
        return null;
    }
    
    private void addAttributeOverrideIfNeeded(final AttributeOverride annotation, final List<AttributeOverride> overrides) {
        if (annotation != null) {
            final String overrideName = annotation.name();
            boolean present = false;
            for (final AttributeOverride current : overrides) {
                if (current.name().equals(overrideName)) {
                    present = true;
                    break;
                }
            }
            if (!present) {
                overrides.add(annotation);
            }
        }
    }
    
    private Access getAccessType(final ManagedType root, final XMLContext.Default defaults) {
        final AccessType access = (root == null) ? null : root.getAccess();
        if (access != null) {
            final AnnotationDescriptor ad = new AnnotationDescriptor(Access.class);
            ad.setValue("value", access);
            return AnnotationFactory.create(ad);
        }
        if (defaults.canUseJavaAnnotations() && this.isPhysicalAnnotationPresent(Access.class)) {
            return this.getPhysicalAnnotation(Access.class);
        }
        if (defaults.getAccess() != null) {
            final AnnotationDescriptor ad = new AnnotationDescriptor(Access.class);
            ad.setValue("value", defaults.getAccess());
            return AnnotationFactory.create(ad);
        }
        return null;
    }
    
    private ExcludeSuperclassListeners getExcludeSuperclassListeners(final ManagedType root, final XMLContext.Default defaults) {
        return (ExcludeSuperclassListeners)this.getMarkerAnnotation(ExcludeSuperclassListeners.class, (root instanceof EntityOrMappedSuperclass) ? ((EntityOrMappedSuperclass)root).getExcludeSuperclassListeners() : null, defaults);
    }
    
    private ExcludeDefaultListeners getExcludeDefaultListeners(final ManagedType root, final XMLContext.Default defaults) {
        return (ExcludeDefaultListeners)this.getMarkerAnnotation(ExcludeDefaultListeners.class, (root instanceof EntityOrMappedSuperclass) ? ((EntityOrMappedSuperclass)root).getExcludeDefaultListeners() : null, defaults);
    }
    
    private Annotation getMarkerAnnotation(final Class<? extends Annotation> clazz, final JaxbEmptyType element, final XMLContext.Default defaults) {
        if (element != null) {
            return AnnotationFactory.create(new AnnotationDescriptor(clazz));
        }
        if (defaults.canUseJavaAnnotations()) {
            return this.getPhysicalAnnotation(clazz);
        }
        return null;
    }
    
    private SqlResultSetMappings getSqlResultSetMappings(final ManagedType root, final XMLContext.Default defaults) {
        final List<SqlResultSetMapping> results = (root instanceof JaxbEntity) ? buildSqlResultSetMappings(((JaxbEntity)root).getSqlResultSetMapping(), defaults, this.classLoaderAccess) : new ArrayList<SqlResultSetMapping>();
        if (defaults.canUseJavaAnnotations()) {
            final SqlResultSetMapping annotation = this.getPhysicalAnnotation(SqlResultSetMapping.class);
            this.addSqlResultsetMappingIfNeeded(annotation, results);
            final SqlResultSetMappings annotations = this.getPhysicalAnnotation(SqlResultSetMappings.class);
            if (annotations != null) {
                for (final SqlResultSetMapping current : annotations.value()) {
                    this.addSqlResultsetMappingIfNeeded(current, results);
                }
            }
        }
        if (results.size() > 0) {
            final AnnotationDescriptor ad = new AnnotationDescriptor(SqlResultSetMappings.class);
            ad.setValue("value", results.toArray(new SqlResultSetMapping[results.size()]));
            return AnnotationFactory.create(ad);
        }
        return null;
    }
    
    public static List<NamedEntityGraph> buildNamedEntityGraph(final List<JaxbNamedEntityGraph> elements, final XMLContext.Default defaults, final ClassLoaderAccess classLoaderAccess) {
        final List<NamedEntityGraph> namedEntityGraphList = new ArrayList<NamedEntityGraph>();
        for (final JaxbNamedEntityGraph element : elements) {
            final AnnotationDescriptor ann = new AnnotationDescriptor(NamedEntityGraph.class);
            copyAttribute(ann, "name", element.getName(), false);
            copyAttribute(ann, "include-all-attributes", element.isIncludeAllAttributes(), false);
            bindNamedAttributeNodes(element.getNamedAttributeNode(), ann);
            bindNamedSubgraph(defaults, ann, "subgraphs", element.getSubgraph(), classLoaderAccess);
            bindNamedSubgraph(defaults, ann, "subclassSubgraphs", element.getSubclassSubgraph(), classLoaderAccess);
            namedEntityGraphList.add(AnnotationFactory.create(ann));
        }
        return namedEntityGraphList;
    }
    
    private static void bindNamedSubgraph(final XMLContext.Default defaults, final AnnotationDescriptor ann, final String annotationAttributeName, final List<JaxbNamedSubgraph> subgraphNodes, final ClassLoaderAccess classLoaderAccess) {
        final List<NamedSubgraph> annSubgraphNodes = new ArrayList<NamedSubgraph>();
        for (final JaxbNamedSubgraph subgraphNode : subgraphNodes) {
            final AnnotationDescriptor annSubgraphNode = new AnnotationDescriptor(NamedSubgraph.class);
            copyAttribute(annSubgraphNode, "name", subgraphNode.getName(), true);
            final String clazzName = subgraphNode.getClazz();
            Class<?> clazz;
            try {
                clazz = classLoaderAccess.classForName(XMLContext.buildSafeClassName(clazzName, defaults));
            }
            catch (final ClassLoadingException e) {
                throw new AnnotationException("Unable to find entity-class: " + clazzName, (Throwable)e);
            }
            annSubgraphNode.setValue("type", clazz);
            bindNamedAttributeNodes(subgraphNode.getNamedAttributeNode(), annSubgraphNode);
            annSubgraphNodes.add(AnnotationFactory.create(annSubgraphNode));
        }
        ann.setValue(annotationAttributeName, annSubgraphNodes.toArray(new NamedSubgraph[annSubgraphNodes.size()]));
    }
    
    private static void bindNamedAttributeNodes(final List<JaxbNamedAttributeNode> elements, final AnnotationDescriptor ann) {
        final List<NamedAttributeNode> annNamedAttributeNodes = new ArrayList<NamedAttributeNode>();
        for (final JaxbNamedAttributeNode element : elements) {
            final AnnotationDescriptor annNamedAttributeNode = new AnnotationDescriptor(NamedAttributeNode.class);
            copyAttribute(annNamedAttributeNode, "value", "name", element.getName(), true);
            copyAttribute(annNamedAttributeNode, "subgraph", element.getSubgraph(), false);
            copyAttribute(annNamedAttributeNode, "key-subgraph", element.getKeySubgraph(), false);
            annNamedAttributeNodes.add(AnnotationFactory.create(annNamedAttributeNode));
        }
        ann.setValue("attributeNodes", annNamedAttributeNodes.toArray(new NamedAttributeNode[0]));
    }
    
    public static List<NamedStoredProcedureQuery> buildNamedStoreProcedureQueries(final List<JaxbNamedStoredProcedureQuery> elements, final XMLContext.Default defaults, final ClassLoaderAccess classLoaderAccess) {
        final List<NamedStoredProcedureQuery> namedStoredProcedureQueries = new ArrayList<NamedStoredProcedureQuery>();
        for (final JaxbNamedStoredProcedureQuery element : elements) {
            final AnnotationDescriptor ann = new AnnotationDescriptor(NamedStoredProcedureQuery.class);
            copyAttribute(ann, "name", element.getName(), true);
            copyAttribute(ann, "procedure-name", element.getProcedureName(), true);
            final List<StoredProcedureParameter> storedProcedureParameters = new ArrayList<StoredProcedureParameter>();
            for (final JaxbStoredProcedureParameter parameterElement : element.getParameter()) {
                final AnnotationDescriptor parameterDescriptor = new AnnotationDescriptor(StoredProcedureParameter.class);
                copyAttribute(parameterDescriptor, "name", parameterElement.getName(), false);
                final ParameterMode modeValue = parameterElement.getMode();
                if (modeValue == null) {
                    parameterDescriptor.setValue("mode", ParameterMode.IN);
                }
                else {
                    parameterDescriptor.setValue("mode", modeValue);
                }
                final String clazzName = parameterElement.getClazz();
                Class<?> clazz;
                try {
                    clazz = classLoaderAccess.classForName(XMLContext.buildSafeClassName(clazzName, defaults));
                }
                catch (final ClassLoadingException e) {
                    throw new AnnotationException("Unable to find entity-class: " + clazzName, (Throwable)e);
                }
                parameterDescriptor.setValue("type", clazz);
                storedProcedureParameters.add(AnnotationFactory.create(parameterDescriptor));
            }
            ann.setValue("parameters", storedProcedureParameters.toArray(new StoredProcedureParameter[0]));
            final List<Class<?>> returnClasses = new ArrayList<Class<?>>();
            for (final String clazzName2 : element.getResultClass()) {
                Class<?> clazz2;
                try {
                    clazz2 = classLoaderAccess.classForName(XMLContext.buildSafeClassName(clazzName2, defaults));
                }
                catch (final ClassLoadingException e2) {
                    throw new AnnotationException("Unable to find entity-class: " + clazzName2, (Throwable)e2);
                }
                returnClasses.add(clazz2);
            }
            ann.setValue("resultClasses", returnClasses.toArray(new Class[0]));
            ann.setValue("resultSetMappings", element.getResultSetMapping().toArray(new String[0]));
            buildQueryHints(element.getHint(), ann, Collections.emptyMap());
            namedStoredProcedureQueries.add(AnnotationFactory.create(ann));
        }
        return namedStoredProcedureQueries;
    }
    
    public static List<SqlResultSetMapping> buildSqlResultSetMappings(final List<JaxbSqlResultSetMapping> elements, final XMLContext.Default defaults, final ClassLoaderAccess classLoaderAccess) {
        final List<SqlResultSetMapping> builtResultSetMappings = new ArrayList<SqlResultSetMapping>();
        for (final JaxbSqlResultSetMapping resultSetMappingElement : elements) {
            final AnnotationDescriptor resultSetMappingAnnotation = new AnnotationDescriptor(SqlResultSetMapping.class);
            copyAttribute(resultSetMappingAnnotation, "name", resultSetMappingElement.getName(), true);
            List<EntityResult> entityResultAnnotations = null;
            List<ColumnResult> columnResultAnnotations = null;
            List<ConstructorResult> constructorResultAnnotations = null;
            for (final JaxbEntityResult resultElement : resultSetMappingElement.getEntityResult()) {
                if (entityResultAnnotations == null) {
                    entityResultAnnotations = new ArrayList<EntityResult>();
                }
                entityResultAnnotations.add(buildEntityResult(resultElement, defaults, classLoaderAccess));
            }
            for (final JaxbColumnResult resultElement2 : resultSetMappingElement.getColumnResult()) {
                if (columnResultAnnotations == null) {
                    columnResultAnnotations = new ArrayList<ColumnResult>();
                }
                columnResultAnnotations.add(buildColumnResult(resultElement2, defaults, classLoaderAccess));
            }
            for (final JaxbConstructorResult resultElement3 : resultSetMappingElement.getConstructorResult()) {
                if (constructorResultAnnotations == null) {
                    constructorResultAnnotations = new ArrayList<ConstructorResult>();
                }
                constructorResultAnnotations.add(buildConstructorResult(resultElement3, defaults, classLoaderAccess));
            }
            if (entityResultAnnotations != null && !entityResultAnnotations.isEmpty()) {
                resultSetMappingAnnotation.setValue("entities", entityResultAnnotations.toArray(new EntityResult[entityResultAnnotations.size()]));
            }
            if (columnResultAnnotations != null && !columnResultAnnotations.isEmpty()) {
                resultSetMappingAnnotation.setValue("columns", columnResultAnnotations.toArray(new ColumnResult[columnResultAnnotations.size()]));
            }
            if (constructorResultAnnotations != null && !constructorResultAnnotations.isEmpty()) {
                resultSetMappingAnnotation.setValue("classes", constructorResultAnnotations.toArray(new ConstructorResult[constructorResultAnnotations.size()]));
            }
            builtResultSetMappings.add(AnnotationFactory.create(resultSetMappingAnnotation));
        }
        return builtResultSetMappings;
    }
    
    private static EntityResult buildEntityResult(final JaxbEntityResult entityResultElement, final XMLContext.Default defaults, final ClassLoaderAccess classLoaderAccess) {
        final AnnotationDescriptor entityResultDescriptor = new AnnotationDescriptor(EntityResult.class);
        final Class<?> entityClass = resolveClassReference(entityResultElement.getEntityClass(), defaults, classLoaderAccess);
        entityResultDescriptor.setValue("entityClass", entityClass);
        copyAttribute(entityResultDescriptor, "discriminator-column", entityResultElement.getDiscriminatorColumn(), false);
        final List<FieldResult> fieldResultAnnotations = new ArrayList<FieldResult>();
        for (final JaxbFieldResult fieldResult : entityResultElement.getFieldResult()) {
            final AnnotationDescriptor fieldResultDescriptor = new AnnotationDescriptor(FieldResult.class);
            copyAttribute(fieldResultDescriptor, "name", fieldResult.getName(), true);
            copyAttribute(fieldResultDescriptor, "column", fieldResult.getColumn(), true);
            fieldResultAnnotations.add(AnnotationFactory.create(fieldResultDescriptor));
        }
        entityResultDescriptor.setValue("fields", fieldResultAnnotations.toArray(new FieldResult[fieldResultAnnotations.size()]));
        return AnnotationFactory.create(entityResultDescriptor);
    }
    
    private static Class<?> resolveClassReference(final String className, final XMLContext.Default defaults, final ClassLoaderAccess classLoaderAccess) {
        if (className == null) {
            throw new AnnotationException("<entity-result> without entity-class. Activate schema validation for more information");
        }
        try {
            return classLoaderAccess.classForName(XMLContext.buildSafeClassName(className, defaults));
        }
        catch (final ClassLoadingException e) {
            throw new AnnotationException("Unable to find specified class: " + className, (Throwable)e);
        }
    }
    
    private static ColumnResult buildColumnResult(final JaxbColumnResult columnResultElement, final XMLContext.Default defaults, final ClassLoaderAccess classLoaderAccess) {
        final AnnotationDescriptor columnResultDescriptor = new AnnotationDescriptor(ColumnResult.class);
        copyAttribute(columnResultDescriptor, "name", columnResultElement.getName(), true);
        final String columnTypeName = columnResultElement.getClazz();
        if (StringHelper.isNotEmpty(columnTypeName)) {
            columnResultDescriptor.setValue("type", resolveClassReference(columnTypeName, defaults, classLoaderAccess));
        }
        return AnnotationFactory.create(columnResultDescriptor);
    }
    
    private static ConstructorResult buildConstructorResult(final JaxbConstructorResult constructorResultElement, final XMLContext.Default defaults, final ClassLoaderAccess classLoaderAccess) {
        final AnnotationDescriptor constructorResultDescriptor = new AnnotationDescriptor(ConstructorResult.class);
        final Class<?> entityClass = resolveClassReference(constructorResultElement.getTargetClass(), defaults, classLoaderAccess);
        constructorResultDescriptor.setValue("targetClass", entityClass);
        final List<ColumnResult> columnResultAnnotations = new ArrayList<ColumnResult>();
        for (final JaxbColumnResult columnResultElement : constructorResultElement.getColumn()) {
            columnResultAnnotations.add(buildColumnResult(columnResultElement, defaults, classLoaderAccess));
        }
        constructorResultDescriptor.setValue("columns", columnResultAnnotations.toArray(new ColumnResult[columnResultAnnotations.size()]));
        return AnnotationFactory.create(constructorResultDescriptor);
    }
    
    private void addSqlResultsetMappingIfNeeded(final SqlResultSetMapping annotation, final List<SqlResultSetMapping> resultsets) {
        if (annotation != null) {
            final String resultsetName = annotation.name();
            boolean present = false;
            for (final SqlResultSetMapping current : resultsets) {
                if (current.name().equals(resultsetName)) {
                    present = true;
                    break;
                }
            }
            if (!present) {
                resultsets.add(annotation);
            }
        }
    }
    
    private NamedQueries getNamedQueries(final ManagedType root, final XMLContext.Default defaults) {
        final List<NamedQuery> queries = (root instanceof JaxbEntity) ? buildNamedQueries(((JaxbEntity)root).getNamedQuery(), defaults, this.classLoaderAccess) : new ArrayList<NamedQuery>();
        if (defaults.canUseJavaAnnotations()) {
            final NamedQuery annotation = this.getPhysicalAnnotation(NamedQuery.class);
            this.addNamedQueryIfNeeded(annotation, queries);
            final NamedQueries annotations = this.getPhysicalAnnotation(NamedQueries.class);
            if (annotations != null) {
                for (final NamedQuery current : annotations.value()) {
                    this.addNamedQueryIfNeeded(current, queries);
                }
            }
        }
        if (queries.size() > 0) {
            final AnnotationDescriptor ad = new AnnotationDescriptor(NamedQueries.class);
            ad.setValue("value", queries.toArray(new NamedQuery[queries.size()]));
            return AnnotationFactory.create(ad);
        }
        return null;
    }
    
    private void addNamedQueryIfNeeded(final NamedQuery annotation, final List<NamedQuery> queries) {
        if (annotation != null) {
            final String queryName = annotation.name();
            boolean present = false;
            for (final NamedQuery current : queries) {
                if (current.name().equals(queryName)) {
                    present = true;
                    break;
                }
            }
            if (!present) {
                queries.add(annotation);
            }
        }
    }
    
    private NamedEntityGraphs getNamedEntityGraphs(final ManagedType root, final XMLContext.Default defaults) {
        final List<NamedEntityGraph> queries = (root instanceof JaxbEntity) ? buildNamedEntityGraph(((JaxbEntity)root).getNamedEntityGraph(), defaults, this.classLoaderAccess) : new ArrayList<NamedEntityGraph>();
        if (defaults.canUseJavaAnnotations()) {
            final NamedEntityGraph annotation = this.getPhysicalAnnotation(NamedEntityGraph.class);
            this.addNamedEntityGraphIfNeeded(annotation, queries);
            final NamedEntityGraphs annotations = this.getPhysicalAnnotation(NamedEntityGraphs.class);
            if (annotations != null) {
                for (final NamedEntityGraph current : annotations.value()) {
                    this.addNamedEntityGraphIfNeeded(current, queries);
                }
            }
        }
        if (queries.size() > 0) {
            final AnnotationDescriptor ad = new AnnotationDescriptor(NamedEntityGraphs.class);
            ad.setValue("value", queries.toArray(new NamedEntityGraph[queries.size()]));
            return AnnotationFactory.create(ad);
        }
        return null;
    }
    
    private void addNamedEntityGraphIfNeeded(final NamedEntityGraph annotation, final List<NamedEntityGraph> queries) {
        if (annotation != null) {
            final String queryName = annotation.name();
            boolean present = false;
            for (final NamedEntityGraph current : queries) {
                if (current.name().equals(queryName)) {
                    present = true;
                    break;
                }
            }
            if (!present) {
                queries.add(annotation);
            }
        }
    }
    
    private NamedStoredProcedureQueries getNamedStoredProcedureQueries(final ManagedType root, final XMLContext.Default defaults) {
        final List<NamedStoredProcedureQuery> queries = (root instanceof JaxbEntity) ? buildNamedStoreProcedureQueries(((JaxbEntity)root).getNamedStoredProcedureQuery(), defaults, this.classLoaderAccess) : new ArrayList<NamedStoredProcedureQuery>();
        if (defaults.canUseJavaAnnotations()) {
            final NamedStoredProcedureQuery annotation = this.getPhysicalAnnotation(NamedStoredProcedureQuery.class);
            this.addNamedStoredProcedureQueryIfNeeded(annotation, queries);
            final NamedStoredProcedureQueries annotations = this.getPhysicalAnnotation(NamedStoredProcedureQueries.class);
            if (annotations != null) {
                for (final NamedStoredProcedureQuery current : annotations.value()) {
                    this.addNamedStoredProcedureQueryIfNeeded(current, queries);
                }
            }
        }
        if (queries.size() > 0) {
            final AnnotationDescriptor ad = new AnnotationDescriptor(NamedStoredProcedureQueries.class);
            ad.setValue("value", queries.toArray(new NamedStoredProcedureQuery[queries.size()]));
            return AnnotationFactory.create(ad);
        }
        return null;
    }
    
    private void addNamedStoredProcedureQueryIfNeeded(final NamedStoredProcedureQuery annotation, final List<NamedStoredProcedureQuery> queries) {
        if (annotation != null) {
            final String queryName = annotation.name();
            boolean present = false;
            for (final NamedStoredProcedureQuery current : queries) {
                if (current.name().equals(queryName)) {
                    present = true;
                    break;
                }
            }
            if (!present) {
                queries.add(annotation);
            }
        }
    }
    
    private NamedNativeQueries getNamedNativeQueries(final ManagedType root, final XMLContext.Default defaults) {
        final List<NamedNativeQuery> queries = (root instanceof JaxbEntity) ? buildNamedNativeQueries(((JaxbEntity)root).getNamedNativeQuery(), defaults, this.classLoaderAccess) : new ArrayList<NamedNativeQuery>();
        if (defaults.canUseJavaAnnotations()) {
            final NamedNativeQuery annotation = this.getPhysicalAnnotation(NamedNativeQuery.class);
            this.addNamedNativeQueryIfNeeded(annotation, queries);
            final NamedNativeQueries annotations = this.getPhysicalAnnotation(NamedNativeQueries.class);
            if (annotations != null) {
                for (final NamedNativeQuery current : annotations.value()) {
                    this.addNamedNativeQueryIfNeeded(current, queries);
                }
            }
        }
        if (queries.size() > 0) {
            final AnnotationDescriptor ad = new AnnotationDescriptor(NamedNativeQueries.class);
            ad.setValue("value", queries.toArray(new NamedNativeQuery[queries.size()]));
            return AnnotationFactory.create(ad);
        }
        return null;
    }
    
    private void addNamedNativeQueryIfNeeded(final NamedNativeQuery annotation, final List<NamedNativeQuery> queries) {
        if (annotation != null) {
            final String queryName = annotation.name();
            boolean present = false;
            for (final NamedNativeQuery current : queries) {
                if (current.name().equals(queryName)) {
                    present = true;
                    break;
                }
            }
            if (!present) {
                queries.add(annotation);
            }
        }
    }
    
    private static void buildQueryHints(final List<JaxbQueryHint> elements, final AnnotationDescriptor ann, final Map<String, String> additionalHints) {
        final List<QueryHint> queryHints = new ArrayList<QueryHint>(elements.size() + additionalHints.size());
        for (final Map.Entry<String, String> entry : additionalHints.entrySet()) {
            final AnnotationDescriptor hintDescriptor = new AnnotationDescriptor(QueryHint.class);
            hintDescriptor.setValue("name", entry.getKey());
            hintDescriptor.setValue("value", entry.getValue());
            queryHints.add(AnnotationFactory.create(hintDescriptor));
        }
        for (final JaxbQueryHint hint : elements) {
            String value = hint.getName();
            if (value == null) {
                throw new AnnotationException("<hint> without name. Activate schema validation for more information");
            }
            if (additionalHints.containsKey(value)) {
                continue;
            }
            final AnnotationDescriptor hintDescriptor2 = new AnnotationDescriptor(QueryHint.class);
            hintDescriptor2.setValue("name", value);
            value = hint.getValue();
            if (value == null) {
                throw new AnnotationException("<hint> without value. Activate schema validation for more information");
            }
            hintDescriptor2.setValue("value", value);
            queryHints.add(AnnotationFactory.create(hintDescriptor2));
        }
        ann.setValue("hints", queryHints.toArray(new QueryHint[queryHints.size()]));
    }
    
    public static List<NamedQuery> buildNamedQueries(final List<JaxbNamedQuery> elements, final XMLContext.Default defaults, final ClassLoaderAccess classLoaderAccess) {
        final List<NamedQuery> namedQueries = new ArrayList<NamedQuery>();
        for (final JaxbNamedQuery element : elements) {
            final AnnotationDescriptor ann = new AnnotationDescriptor(NamedQuery.class);
            copyAttribute(ann, "name", element.getName(), false);
            copyAttribute(ann, "query", element.getQuery(), true);
            final Map<String, String> additionalHints = new HashMap<String, String>();
            addHint(additionalHints, "ru.elementcraft.commons.__libraries__.org.hibernate.cacheable", element.isCacheable());
            addHint(additionalHints, "ru.elementcraft.commons.__libraries__.org.hibernate.cacheMode", element.getCacheMode());
            addHint(additionalHints, "ru.elementcraft.commons.__libraries__.org.hibernate.cacheRegion", element.getCacheRegion());
            addHint(additionalHints, "ru.elementcraft.commons.__libraries__.org.hibernate.comment", element.getComment());
            addHint(additionalHints, "ru.elementcraft.commons.__libraries__.org.hibernate.fetchSize", element.getFetchSize());
            addHint(additionalHints, "ru.elementcraft.commons.__libraries__.org.hibernate.flushMode", element.getFlushMode());
            addHint(additionalHints, "ru.elementcraft.commons.__libraries__.org.hibernate.timeout", element.getTimeout());
            buildQueryHints(element.getHint(), ann, additionalHints);
            copyAttribute(ann, "lock-mode", element.getLockMode(), false);
            namedQueries.add(AnnotationFactory.create(ann));
        }
        return namedQueries;
    }
    
    public static List<NamedNativeQuery> buildNamedNativeQueries(final List<JaxbNamedNativeQuery> elements, final XMLContext.Default defaults, final ClassLoaderAccess classLoaderAccess) {
        final List<NamedNativeQuery> namedQueries = new ArrayList<NamedNativeQuery>();
        for (final JaxbNamedNativeQuery element : elements) {
            final AnnotationDescriptor ann = new AnnotationDescriptor(NamedNativeQuery.class);
            copyAttribute(ann, "name", element.getName(), false);
            copyAttribute(ann, "query", element.getQuery(), true);
            final Map<String, String> additionalHints = new HashMap<String, String>();
            addHint(additionalHints, "ru.elementcraft.commons.__libraries__.org.hibernate.cacheable", element.isCacheable());
            addHint(additionalHints, "ru.elementcraft.commons.__libraries__.org.hibernate.cacheMode", element.getCacheMode());
            addHint(additionalHints, "ru.elementcraft.commons.__libraries__.org.hibernate.cacheRegion", element.getCacheRegion());
            addHint(additionalHints, "ru.elementcraft.commons.__libraries__.org.hibernate.comment", element.getComment());
            addHint(additionalHints, "ru.elementcraft.commons.__libraries__.org.hibernate.fetchSize", element.getFetchSize());
            addHint(additionalHints, "ru.elementcraft.commons.__libraries__.org.hibernate.flushMode", element.getFlushMode());
            addHint(additionalHints, "ru.elementcraft.commons.__libraries__.org.hibernate.timeout", element.getTimeout());
            addSynchronizationsHint(additionalHints, element.getSynchronizations());
            buildQueryHints(element.getHint(), ann, additionalHints);
            final String clazzName = element.getResultClass();
            if (StringHelper.isNotEmpty(clazzName)) {
                Class clazz;
                try {
                    clazz = classLoaderAccess.classForName(XMLContext.buildSafeClassName(clazzName, defaults));
                }
                catch (final ClassLoadingException e) {
                    throw new AnnotationException("Unable to find entity-class: " + clazzName, (Throwable)e);
                }
                ann.setValue("resultClass", clazz);
            }
            copyAttribute(ann, "result-set-mapping", element.getResultSetMapping(), false);
            namedQueries.add(AnnotationFactory.create(ann));
        }
        return namedQueries;
    }
    
    private static void addHint(final Map<String, String> hints, final String hint, final Object value) {
        if (value != null) {
            hints.put(hint, value.toString());
        }
    }
    
    private static void addSynchronizationsHint(final Map<String, String> hints, final List<JaxbSynchronizedTable> synchronizations) {
        if (synchronizations.isEmpty()) {
            return;
        }
        final StringBuilder sb = new StringBuilder();
        sb.append(synchronizations.get(0).getTable());
        for (int i = 1; i < synchronizations.size(); ++i) {
            sb.append(' ');
            sb.append(synchronizations.get(i).getTable());
        }
        hints.put("ru.elementcraft.commons.__libraries__.org.hibernate.query.native.spaces", sb.toString());
    }
    
    private TableGenerator getTableGenerator(final ManagedType root, final XMLContext.Default defaults) {
        return this.getTableGenerator((root instanceof JaxbEntity) ? ((JaxbEntity)root).getTableGenerator() : null, defaults);
    }
    
    private TableGenerator getTableGenerator(final JaxbTableGenerator element, final XMLContext.Default defaults) {
        if (element != null) {
            return buildTableGeneratorAnnotation(element, defaults);
        }
        if (!defaults.canUseJavaAnnotations() || !this.isPhysicalAnnotationPresent(TableGenerator.class)) {
            return null;
        }
        final TableGenerator tableAnn = this.getPhysicalAnnotation(TableGenerator.class);
        if (StringHelper.isNotEmpty(defaults.getSchema()) || StringHelper.isNotEmpty(defaults.getCatalog())) {
            final AnnotationDescriptor annotation = new AnnotationDescriptor(TableGenerator.class);
            annotation.setValue("name", tableAnn.name());
            annotation.setValue("table", tableAnn.table());
            annotation.setValue("catalog", tableAnn.table());
            if (StringHelper.isEmpty((String)annotation.valueOf("catalog")) && StringHelper.isNotEmpty(defaults.getCatalog())) {
                annotation.setValue("catalog", defaults.getCatalog());
            }
            annotation.setValue("schema", tableAnn.table());
            if (StringHelper.isEmpty((String)annotation.valueOf("schema")) && StringHelper.isNotEmpty(defaults.getSchema())) {
                annotation.setValue("catalog", defaults.getSchema());
            }
            annotation.setValue("pkColumnName", tableAnn.pkColumnName());
            annotation.setValue("valueColumnName", tableAnn.valueColumnName());
            annotation.setValue("pkColumnValue", tableAnn.pkColumnValue());
            annotation.setValue("initialValue", tableAnn.initialValue());
            annotation.setValue("allocationSize", tableAnn.allocationSize());
            annotation.setValue("uniqueConstraints", tableAnn.uniqueConstraints());
            return AnnotationFactory.create(annotation);
        }
        return tableAnn;
    }
    
    public static TableGenerator buildTableGeneratorAnnotation(final JaxbTableGenerator element, final XMLContext.Default defaults) {
        final AnnotationDescriptor ad = new AnnotationDescriptor(TableGenerator.class);
        copyAttribute(ad, "name", element.getName(), false);
        copyAttribute(ad, "table", element.getTable(), false);
        copyAttribute(ad, "catalog", element.getCatalog(), false);
        copyAttribute(ad, "schema", element.getSchema(), false);
        copyAttribute(ad, "pk-column-name", element.getPkColumnName(), false);
        copyAttribute(ad, "value-column-name", element.getValueColumnName(), false);
        copyAttribute(ad, "pk-column-value", element.getPkColumnValue(), false);
        copyAttribute(ad, "initial-value", element.getInitialValue(), false);
        copyAttribute(ad, "allocation-size", element.getAllocationSize(), false);
        buildUniqueConstraints(ad, element.getUniqueConstraint());
        if (StringHelper.isEmpty((String)ad.valueOf("schema")) && StringHelper.isNotEmpty(defaults.getSchema())) {
            ad.setValue("schema", defaults.getSchema());
        }
        if (StringHelper.isEmpty((String)ad.valueOf("catalog")) && StringHelper.isNotEmpty(defaults.getCatalog())) {
            ad.setValue("catalog", defaults.getCatalog());
        }
        return AnnotationFactory.create(ad);
    }
    
    private SequenceGenerator getSequenceGenerator(final ManagedType root, final XMLContext.Default defaults) {
        return this.getSequenceGenerator((root instanceof JaxbEntity) ? ((JaxbEntity)root).getSequenceGenerator() : null, defaults);
    }
    
    private SequenceGenerator getSequenceGenerator(final JaxbSequenceGenerator element, final XMLContext.Default defaults) {
        if (element != null) {
            return buildSequenceGeneratorAnnotation(element);
        }
        if (defaults.canUseJavaAnnotations()) {
            return this.getPhysicalAnnotation(SequenceGenerator.class);
        }
        return null;
    }
    
    public static SequenceGenerator buildSequenceGeneratorAnnotation(final JaxbSequenceGenerator element) {
        if (element != null) {
            final AnnotationDescriptor ad = new AnnotationDescriptor(SequenceGenerator.class);
            copyAttribute(ad, "name", element.getName(), false);
            copyAttribute(ad, "sequence-name", element.getSequenceName(), false);
            copyAttribute(ad, "initial-value", element.getInitialValue(), false);
            copyAttribute(ad, "allocation-size", element.getAllocationSize(), false);
            return AnnotationFactory.create(ad);
        }
        return null;
    }
    
    private DiscriminatorColumn getDiscriminatorColumn(final ManagedType root, final XMLContext.Default defaults) {
        final JaxbDiscriminatorColumn element = (root instanceof JaxbEntity) ? ((JaxbEntity)root).getDiscriminatorColumn() : null;
        if (element != null) {
            final AnnotationDescriptor ad = new AnnotationDescriptor(DiscriminatorColumn.class);
            copyAttribute(ad, "name", element.getName(), false);
            copyAttribute(ad, "column-definition", element.getColumnDefinition(), false);
            final DiscriminatorType type = element.getDiscriminatorType();
            if (type != null) {
                ad.setValue("discriminatorType", type);
            }
            copyAttribute(ad, "length", element.getLength(), false);
            return AnnotationFactory.create(ad);
        }
        if (defaults.canUseJavaAnnotations()) {
            return this.getPhysicalAnnotation(DiscriminatorColumn.class);
        }
        return null;
    }
    
    private DiscriminatorValue getDiscriminatorValue(final ManagedType root, final XMLContext.Default defaults) {
        final String element = (root instanceof JaxbEntity) ? ((JaxbEntity)root).getDiscriminatorValue() : null;
        if (element != null) {
            final AnnotationDescriptor ad = new AnnotationDescriptor(DiscriminatorValue.class);
            ad.setValue("value", element);
            return AnnotationFactory.create(ad);
        }
        if (defaults.canUseJavaAnnotations()) {
            return this.getPhysicalAnnotation(DiscriminatorValue.class);
        }
        return null;
    }
    
    private Inheritance getInheritance(final ManagedType root, final XMLContext.Default defaults) {
        final JaxbInheritance element = (root instanceof JaxbEntity) ? ((JaxbEntity)root).getInheritance() : null;
        if (element != null) {
            final AnnotationDescriptor ad = new AnnotationDescriptor(Inheritance.class);
            final InheritanceType strategy = element.getStrategy();
            if (strategy != null) {
                ad.setValue("strategy", strategy);
            }
            return AnnotationFactory.create(ad);
        }
        if (defaults.canUseJavaAnnotations()) {
            return this.getPhysicalAnnotation(Inheritance.class);
        }
        return null;
    }
    
    private IdClass getIdClass(final ManagedType root, final XMLContext.Default defaults) {
        final JaxbIdClass element = (root instanceof EntityOrMappedSuperclass) ? ((EntityOrMappedSuperclass)root).getIdClass() : null;
        if (element != null) {
            final String className = element.getClazz();
            if (className != null) {
                final AnnotationDescriptor ad = new AnnotationDescriptor(IdClass.class);
                Class<?> clazz;
                try {
                    clazz = this.classLoaderAccess.classForName(XMLContext.buildSafeClassName(className, defaults));
                }
                catch (final ClassLoadingException e) {
                    throw new AnnotationException("Unable to find id-class: " + className, (Throwable)e);
                }
                ad.setValue("value", clazz);
                return AnnotationFactory.create(ad);
            }
            throw new AnnotationException("id-class without class. Activate schema validation for more information");
        }
        else {
            if (defaults.canUseJavaAnnotations()) {
                return this.getPhysicalAnnotation(IdClass.class);
            }
            return null;
        }
    }
    
    private PrimaryKeyJoinColumns getPrimaryKeyJoinColumns(final ManagedType root, final XMLContext.Default defaults) {
        return this.getPrimaryKeyJoinColumns((root instanceof JaxbEntity) ? ((JaxbEntity)root).getPrimaryKeyJoinColumn() : Collections.emptyList(), defaults, true);
    }
    
    private PrimaryKeyJoinColumns getPrimaryKeyJoinColumns(final List<JaxbPrimaryKeyJoinColumn> elements, final XMLContext.Default defaults, final boolean mergeWithAnnotations) {
        PrimaryKeyJoinColumn[] columns = this.buildPrimaryKeyJoinColumns(elements);
        if (mergeWithAnnotations && columns.length == 0 && defaults.canUseJavaAnnotations()) {
            final PrimaryKeyJoinColumn annotation = this.getPhysicalAnnotation(PrimaryKeyJoinColumn.class);
            if (annotation != null) {
                columns = new PrimaryKeyJoinColumn[] { annotation };
            }
            else {
                final PrimaryKeyJoinColumns annotations = this.getPhysicalAnnotation(PrimaryKeyJoinColumns.class);
                columns = ((annotations != null) ? annotations.value() : columns);
            }
        }
        if (columns.length > 0) {
            final AnnotationDescriptor ad = new AnnotationDescriptor(PrimaryKeyJoinColumns.class);
            ad.setValue("value", columns);
            return AnnotationFactory.create(ad);
        }
        return null;
    }
    
    private Entity getEntity(final ManagedType element, final XMLContext.Default defaults) {
        if (element == null) {
            return defaults.canUseJavaAnnotations() ? this.getPhysicalAnnotation(Entity.class) : null;
        }
        if (element instanceof JaxbEntity) {
            final JaxbEntity entityElement = (JaxbEntity)element;
            final AnnotationDescriptor entity = new AnnotationDescriptor(Entity.class);
            copyAttribute(entity, "name", entityElement.getName(), false);
            if (defaults.canUseJavaAnnotations() && StringHelper.isEmpty((String)entity.valueOf("name"))) {
                final Entity javaAnn = this.getPhysicalAnnotation(Entity.class);
                if (javaAnn != null) {
                    entity.setValue("name", javaAnn.name());
                }
            }
            return AnnotationFactory.create(entity);
        }
        return null;
    }
    
    private MappedSuperclass getMappedSuperclass(final ManagedType element, final XMLContext.Default defaults) {
        if (element == null) {
            return defaults.canUseJavaAnnotations() ? this.getPhysicalAnnotation(MappedSuperclass.class) : null;
        }
        if (element instanceof JaxbMappedSuperclass) {
            final AnnotationDescriptor entity = new AnnotationDescriptor(MappedSuperclass.class);
            return AnnotationFactory.create(entity);
        }
        return null;
    }
    
    private Embeddable getEmbeddable(final ManagedType element, final XMLContext.Default defaults) {
        if (element == null) {
            return defaults.canUseJavaAnnotations() ? this.getPhysicalAnnotation(Embeddable.class) : null;
        }
        if (element instanceof JaxbEmbeddable) {
            final AnnotationDescriptor entity = new AnnotationDescriptor(Embeddable.class);
            return AnnotationFactory.create(entity);
        }
        return null;
    }
    
    private Subselect getTableExpression(final JaxbEntity entity, final XMLContext.Default defaults) {
        final String tableExpression = entity.getTableExpression();
        if (StringHelper.isEmpty(tableExpression)) {
            return null;
        }
        final AnnotationDescriptor annotation = new AnnotationDescriptor(Subselect.class);
        annotation.setValue("value", tableExpression);
        return AnnotationFactory.create(annotation);
    }
    
    private Table getTable(final ManagedType root, final XMLContext.Default defaults) {
        final JaxbTable element = (root instanceof JaxbEntity) ? ((JaxbEntity)root).getTable() : null;
        if (element != null) {
            final AnnotationDescriptor annotation = new AnnotationDescriptor(Table.class);
            copyAttribute(annotation, "name", element.getName(), false);
            copyAttribute(annotation, "catalog", element.getCatalog(), false);
            if (StringHelper.isNotEmpty(defaults.getCatalog()) && StringHelper.isEmpty((String)annotation.valueOf("catalog"))) {
                annotation.setValue("catalog", defaults.getCatalog());
            }
            copyAttribute(annotation, "schema", element.getSchema(), false);
            if (StringHelper.isNotEmpty(defaults.getSchema()) && StringHelper.isEmpty((String)annotation.valueOf("schema"))) {
                annotation.setValue("schema", defaults.getSchema());
            }
            buildUniqueConstraints(annotation, element.getUniqueConstraint());
            buildIndex(annotation, element.getIndex());
            return AnnotationFactory.create(annotation);
        }
        if (StringHelper.isNotEmpty(defaults.getCatalog()) || StringHelper.isNotEmpty(defaults.getSchema())) {
            final AnnotationDescriptor annotation = new AnnotationDescriptor(Table.class);
            if (defaults.canUseJavaAnnotations()) {
                final Table table = this.getPhysicalAnnotation(Table.class);
                if (table != null) {
                    annotation.setValue("name", table.name());
                    annotation.setValue("schema", table.schema());
                    annotation.setValue("catalog", table.catalog());
                    annotation.setValue("uniqueConstraints", table.uniqueConstraints());
                    annotation.setValue("indexes", table.indexes());
                }
            }
            if (StringHelper.isEmpty((String)annotation.valueOf("schema")) && StringHelper.isNotEmpty(defaults.getSchema())) {
                annotation.setValue("schema", defaults.getSchema());
            }
            if (StringHelper.isEmpty((String)annotation.valueOf("catalog")) && StringHelper.isNotEmpty(defaults.getCatalog())) {
                annotation.setValue("catalog", defaults.getCatalog());
            }
            return AnnotationFactory.create(annotation);
        }
        if (defaults.canUseJavaAnnotations()) {
            return this.getPhysicalAnnotation(Table.class);
        }
        return null;
    }
    
    private SecondaryTables getSecondaryTables(final ManagedType root, final XMLContext.Default defaults) {
        final List<JaxbSecondaryTable> elements = (root instanceof JaxbEntity) ? ((JaxbEntity)root).getSecondaryTable() : Collections.emptyList();
        final List<SecondaryTable> secondaryTables = new ArrayList<SecondaryTable>(3);
        for (final JaxbSecondaryTable element : elements) {
            final AnnotationDescriptor annotation = new AnnotationDescriptor(SecondaryTable.class);
            copyAttribute(annotation, "name", element.getName(), false);
            copyAttribute(annotation, "catalog", element.getCatalog(), false);
            if (StringHelper.isNotEmpty(defaults.getCatalog()) && StringHelper.isEmpty((String)annotation.valueOf("catalog"))) {
                annotation.setValue("catalog", defaults.getCatalog());
            }
            copyAttribute(annotation, "schema", element.getSchema(), false);
            if (StringHelper.isNotEmpty(defaults.getSchema()) && StringHelper.isEmpty((String)annotation.valueOf("schema"))) {
                annotation.setValue("schema", defaults.getSchema());
            }
            buildUniqueConstraints(annotation, element.getUniqueConstraint());
            buildIndex(annotation, element.getIndex());
            annotation.setValue("pkJoinColumns", this.buildPrimaryKeyJoinColumns(element.getPrimaryKeyJoinColumn()));
            secondaryTables.add(AnnotationFactory.create(annotation));
        }
        if (secondaryTables.size() == 0 && defaults.canUseJavaAnnotations()) {
            final SecondaryTable secTableAnn = this.getPhysicalAnnotation(SecondaryTable.class);
            this.overridesDefaultInSecondaryTable(secTableAnn, defaults, secondaryTables);
            final SecondaryTables secTablesAnn = this.getPhysicalAnnotation(SecondaryTables.class);
            if (secTablesAnn != null) {
                for (final SecondaryTable table : secTablesAnn.value()) {
                    this.overridesDefaultInSecondaryTable(table, defaults, secondaryTables);
                }
            }
        }
        if (secondaryTables.size() > 0) {
            final AnnotationDescriptor descriptor = new AnnotationDescriptor(SecondaryTables.class);
            descriptor.setValue("value", secondaryTables.toArray(new SecondaryTable[secondaryTables.size()]));
            return AnnotationFactory.create(descriptor);
        }
        return null;
    }
    
    private void overridesDefaultInSecondaryTable(final SecondaryTable secTableAnn, final XMLContext.Default defaults, final List<SecondaryTable> secondaryTables) {
        if (secTableAnn != null) {
            if (StringHelper.isNotEmpty(defaults.getCatalog()) || StringHelper.isNotEmpty(defaults.getSchema())) {
                final AnnotationDescriptor annotation = new AnnotationDescriptor(SecondaryTable.class);
                annotation.setValue("name", secTableAnn.name());
                annotation.setValue("schema", secTableAnn.schema());
                annotation.setValue("catalog", secTableAnn.catalog());
                annotation.setValue("uniqueConstraints", secTableAnn.uniqueConstraints());
                annotation.setValue("pkJoinColumns", secTableAnn.pkJoinColumns());
                if (StringHelper.isEmpty((String)annotation.valueOf("schema")) && StringHelper.isNotEmpty(defaults.getSchema())) {
                    annotation.setValue("schema", defaults.getSchema());
                }
                if (StringHelper.isEmpty((String)annotation.valueOf("catalog")) && StringHelper.isNotEmpty(defaults.getCatalog())) {
                    annotation.setValue("catalog", defaults.getCatalog());
                }
                secondaryTables.add(AnnotationFactory.create(annotation));
            }
            else {
                secondaryTables.add(secTableAnn);
            }
        }
    }
    
    private static void buildIndex(final AnnotationDescriptor annotation, final List<JaxbIndex> elements) {
        final Index[] indexes = new Index[elements.size()];
        int i = 0;
        for (final JaxbIndex element : elements) {
            final AnnotationDescriptor indexAnn = new AnnotationDescriptor(Index.class);
            copyAttribute(indexAnn, "name", element.getName(), false);
            copyAttribute(indexAnn, "column-list", element.getColumnList(), true);
            copyAttribute(indexAnn, "unique", element.isUnique(), false);
            indexes[i++] = AnnotationFactory.create(indexAnn);
        }
        annotation.setValue("indexes", indexes);
    }
    
    private static void buildUniqueConstraints(final AnnotationDescriptor annotation, final List<JaxbUniqueConstraint> elements) {
        final UniqueConstraint[] uniqueConstraints = new UniqueConstraint[elements.size()];
        int i = 0;
        for (final JaxbUniqueConstraint element : elements) {
            final String[] columnNames = element.getColumnName().toArray(new String[0]);
            final AnnotationDescriptor ucAnn = new AnnotationDescriptor(UniqueConstraint.class);
            copyAttribute(ucAnn, "name", element.getName(), false);
            ucAnn.setValue("columnNames", columnNames);
            uniqueConstraints[i++] = AnnotationFactory.create(ucAnn);
        }
        annotation.setValue("uniqueConstraints", uniqueConstraints);
    }
    
    private PrimaryKeyJoinColumn[] buildPrimaryKeyJoinColumns(final List<JaxbPrimaryKeyJoinColumn> elements) {
        final PrimaryKeyJoinColumn[] pkJoinColumns = new PrimaryKeyJoinColumn[elements.size()];
        int i = 0;
        for (final JaxbPrimaryKeyJoinColumn element : elements) {
            final AnnotationDescriptor pkAnn = new AnnotationDescriptor(PrimaryKeyJoinColumn.class);
            copyAttribute(pkAnn, "name", element.getName(), false);
            copyAttribute(pkAnn, "referenced-column-name", element.getReferencedColumnName(), false);
            copyAttribute(pkAnn, "column-definition", element.getColumnDefinition(), false);
            pkJoinColumns[i++] = AnnotationFactory.create(pkAnn);
        }
        return pkJoinColumns;
    }
    
    private static void copyAttribute(final AnnotationDescriptor annotation, final String attributeName, final Object attributeValue, final boolean mandatory) {
        copyAttribute(annotation, getJavaAttributeNameFromXMLOne(attributeName), attributeName, attributeValue, mandatory);
    }
    
    private static void copyAttribute(final AnnotationDescriptor annotation, final String annotationAttributeName, final Object attributeName, final Object attributeValue, final boolean mandatory) {
        if (attributeValue != null) {
            annotation.setValue(annotationAttributeName, attributeValue);
        }
        else if (mandatory) {
            throw new AnnotationException((String)JPAXMLOverriddenAnnotationReader.annotationToXml.getOrDefault(annotation.type(), annotation.type().getName()) + "." + attributeName + " is mandatory in XML overriding. Activate schema validation for more information");
        }
    }
    
    private static String getJavaAttributeNameFromXMLOne(final String attributeName) {
        final StringBuilder annotationAttributeName = new StringBuilder(attributeName);
        for (int index = annotationAttributeName.indexOf("-"); index != -1; index = annotationAttributeName.indexOf("-")) {
            annotationAttributeName.deleteCharAt(index);
            annotationAttributeName.setCharAt();
        }
        return annotationAttributeName.toString();
    }
    
    private <T extends Annotation> T getPhysicalAnnotation(final Class<T> annotationType) {
        return this.element.getAnnotation(annotationType);
    }
    
    private <T extends Annotation> boolean isPhysicalAnnotationPresent(final Class<T> annotationType) {
        return this.element.isAnnotationPresent(annotationType);
    }
    
    private Annotation[] getPhysicalAnnotations() {
        return this.element.getAnnotations();
    }
    
    static {
        LOG = CoreLogging.messageLogger(JPAXMLOverriddenAnnotationReader.class);
        (annotationToXml = new HashMap<Class<? extends Annotation>, String>()).put(Entity.class, "entity");
        JPAXMLOverriddenAnnotationReader.annotationToXml.put(MappedSuperclass.class, "mapped-superclass");
        JPAXMLOverriddenAnnotationReader.annotationToXml.put(Embeddable.class, "embeddable");
        JPAXMLOverriddenAnnotationReader.annotationToXml.put(Table.class, "table");
        JPAXMLOverriddenAnnotationReader.annotationToXml.put(SecondaryTable.class, "secondary-table");
        JPAXMLOverriddenAnnotationReader.annotationToXml.put(SecondaryTables.class, "secondary-table");
        JPAXMLOverriddenAnnotationReader.annotationToXml.put(PrimaryKeyJoinColumn.class, "primary-key-join-column");
        JPAXMLOverriddenAnnotationReader.annotationToXml.put(PrimaryKeyJoinColumns.class, "primary-key-join-column");
        JPAXMLOverriddenAnnotationReader.annotationToXml.put(IdClass.class, "id-class");
        JPAXMLOverriddenAnnotationReader.annotationToXml.put(Inheritance.class, "inheritance");
        JPAXMLOverriddenAnnotationReader.annotationToXml.put(DiscriminatorValue.class, "discriminator-value");
        JPAXMLOverriddenAnnotationReader.annotationToXml.put(DiscriminatorColumn.class, "discriminator-column");
        JPAXMLOverriddenAnnotationReader.annotationToXml.put(SequenceGenerator.class, "sequence-generator");
        JPAXMLOverriddenAnnotationReader.annotationToXml.put(TableGenerator.class, "table-generator");
        JPAXMLOverriddenAnnotationReader.annotationToXml.put(NamedEntityGraph.class, "named-entity-graph");
        JPAXMLOverriddenAnnotationReader.annotationToXml.put(NamedEntityGraphs.class, "named-entity-graph");
        JPAXMLOverriddenAnnotationReader.annotationToXml.put(NamedQuery.class, "named-query");
        JPAXMLOverriddenAnnotationReader.annotationToXml.put(NamedQueries.class, "named-query");
        JPAXMLOverriddenAnnotationReader.annotationToXml.put(NamedNativeQuery.class, "named-native-query");
        JPAXMLOverriddenAnnotationReader.annotationToXml.put(NamedNativeQueries.class, "named-native-query");
        JPAXMLOverriddenAnnotationReader.annotationToXml.put(NamedStoredProcedureQuery.class, "named-stored-procedure-query");
        JPAXMLOverriddenAnnotationReader.annotationToXml.put(NamedStoredProcedureQueries.class, "named-stored-procedure-query");
        JPAXMLOverriddenAnnotationReader.annotationToXml.put(SqlResultSetMapping.class, "sql-result-set-mapping");
        JPAXMLOverriddenAnnotationReader.annotationToXml.put(SqlResultSetMappings.class, "sql-result-set-mapping");
        JPAXMLOverriddenAnnotationReader.annotationToXml.put(ExcludeDefaultListeners.class, "exclude-default-listeners");
        JPAXMLOverriddenAnnotationReader.annotationToXml.put(ExcludeSuperclassListeners.class, "exclude-superclass-listeners");
        JPAXMLOverriddenAnnotationReader.annotationToXml.put(AttributeOverride.class, "attribute-override");
        JPAXMLOverriddenAnnotationReader.annotationToXml.put(AttributeOverrides.class, "attribute-override");
        JPAXMLOverriddenAnnotationReader.annotationToXml.put(AttributeOverride.class, "association-override");
        JPAXMLOverriddenAnnotationReader.annotationToXml.put(AttributeOverrides.class, "association-override");
        JPAXMLOverriddenAnnotationReader.annotationToXml.put(AttributeOverride.class, "map-key-attribute-override");
        JPAXMLOverriddenAnnotationReader.annotationToXml.put(AttributeOverrides.class, "map-key-attribute-override");
        JPAXMLOverriddenAnnotationReader.annotationToXml.put(Id.class, "id");
        JPAXMLOverriddenAnnotationReader.annotationToXml.put(EmbeddedId.class, "embedded-id");
        JPAXMLOverriddenAnnotationReader.annotationToXml.put(GeneratedValue.class, "generated-value");
        JPAXMLOverriddenAnnotationReader.annotationToXml.put(Column.class, "column");
        JPAXMLOverriddenAnnotationReader.annotationToXml.put(Columns.class, "column");
        JPAXMLOverriddenAnnotationReader.annotationToXml.put(Temporal.class, "temporal");
        JPAXMLOverriddenAnnotationReader.annotationToXml.put(Lob.class, "lob");
        JPAXMLOverriddenAnnotationReader.annotationToXml.put(Enumerated.class, "enumerated");
        JPAXMLOverriddenAnnotationReader.annotationToXml.put(Version.class, "version");
        JPAXMLOverriddenAnnotationReader.annotationToXml.put(Transient.class, "transient");
        JPAXMLOverriddenAnnotationReader.annotationToXml.put(Basic.class, "basic");
        JPAXMLOverriddenAnnotationReader.annotationToXml.put(Embedded.class, "embedded");
        JPAXMLOverriddenAnnotationReader.annotationToXml.put(ManyToOne.class, "many-to-one");
        JPAXMLOverriddenAnnotationReader.annotationToXml.put(OneToOne.class, "one-to-one");
        JPAXMLOverriddenAnnotationReader.annotationToXml.put(OneToMany.class, "one-to-many");
        JPAXMLOverriddenAnnotationReader.annotationToXml.put(ManyToMany.class, "many-to-many");
        JPAXMLOverriddenAnnotationReader.annotationToXml.put(Any.class, "any");
        JPAXMLOverriddenAnnotationReader.annotationToXml.put(ManyToAny.class, "many-to-any");
        JPAXMLOverriddenAnnotationReader.annotationToXml.put(JoinTable.class, "join-table");
        JPAXMLOverriddenAnnotationReader.annotationToXml.put(JoinColumn.class, "join-column");
        JPAXMLOverriddenAnnotationReader.annotationToXml.put(JoinColumns.class, "join-column");
        JPAXMLOverriddenAnnotationReader.annotationToXml.put(MapKey.class, "map-key");
        JPAXMLOverriddenAnnotationReader.annotationToXml.put(OrderBy.class, "order-by");
        JPAXMLOverriddenAnnotationReader.annotationToXml.put(EntityListeners.class, "entity-listeners");
        JPAXMLOverriddenAnnotationReader.annotationToXml.put(PrePersist.class, "pre-persist");
        JPAXMLOverriddenAnnotationReader.annotationToXml.put(PreRemove.class, "pre-remove");
        JPAXMLOverriddenAnnotationReader.annotationToXml.put(PreUpdate.class, "pre-update");
        JPAXMLOverriddenAnnotationReader.annotationToXml.put(PostPersist.class, "post-persist");
        JPAXMLOverriddenAnnotationReader.annotationToXml.put(PostRemove.class, "post-remove");
        JPAXMLOverriddenAnnotationReader.annotationToXml.put(PostUpdate.class, "post-update");
        JPAXMLOverriddenAnnotationReader.annotationToXml.put(PostLoad.class, "post-load");
        JPAXMLOverriddenAnnotationReader.annotationToXml.put(CollectionTable.class, "collection-table");
        JPAXMLOverriddenAnnotationReader.annotationToXml.put(MapKeyClass.class, "map-key-class");
        JPAXMLOverriddenAnnotationReader.annotationToXml.put(MapKeyTemporal.class, "map-key-temporal");
        JPAXMLOverriddenAnnotationReader.annotationToXml.put(MapKeyEnumerated.class, "map-key-enumerated");
        JPAXMLOverriddenAnnotationReader.annotationToXml.put(MapKeyColumn.class, "map-key-column");
        JPAXMLOverriddenAnnotationReader.annotationToXml.put(MapKeyJoinColumn.class, "map-key-join-column");
        JPAXMLOverriddenAnnotationReader.annotationToXml.put(MapKeyJoinColumns.class, "map-key-join-column");
        JPAXMLOverriddenAnnotationReader.annotationToXml.put(OrderColumn.class, "order-column");
        JPAXMLOverriddenAnnotationReader.annotationToXml.put(Cacheable.class, "cacheable");
        JPAXMLOverriddenAnnotationReader.annotationToXml.put(Index.class, "index");
        JPAXMLOverriddenAnnotationReader.annotationToXml.put(ForeignKey.class, "foreign-key");
        JPAXMLOverriddenAnnotationReader.annotationToXml.put(Convert.class, "convert");
        JPAXMLOverriddenAnnotationReader.annotationToXml.put(Converts.class, "convert");
        JPAXMLOverriddenAnnotationReader.annotationToXml.put(ConstructorResult.class, "constructor-result");
        JPAXMLOverriddenAnnotationReader.annotationToXml.put(ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Type.class, "type");
        JPAXMLOverriddenAnnotationReader.annotationToXml.put(JdbcTypeCode.class, "jdbc-type-code");
        JPAXMLOverriddenAnnotationReader.annotationToXml.put(UuidGenerator.class, "uuid-generator");
    }
    
    private enum PropertyType
    {
        PROPERTY, 
        FIELD, 
        METHOD;
    }
}
