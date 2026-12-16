// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal;

import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Transient;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Target;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.JdbcTypeCode;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Type;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Basic;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.ManyToAny;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Any;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.ManyToMany;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.ManyToOne;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.OneToMany;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.OneToOne;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.AnnotationException;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.Origin;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.SourceType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Access;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import java.util.LinkedHashMap;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XProperty;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.AccessType;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;

public class PropertyContainer
{
    private static final CoreMessageLogger LOG;
    private final XClass xClass;
    private final XClass entityAtStake;
    private final AccessType classLevelAccessType;
    private final List<XProperty> persistentAttributes;
    
    public PropertyContainer(final XClass clazz, final XClass entityAtStake, AccessType defaultClassLevelAccessType) {
        this.xClass = clazz;
        this.entityAtStake = entityAtStake;
        if (defaultClassLevelAccessType == AccessType.DEFAULT) {
            defaultClassLevelAccessType = AccessType.PROPERTY;
        }
        final AccessType localClassLevelAccessType = this.determineLocalClassDefinedAccessStrategy();
        assert localClassLevelAccessType != null;
        this.classLevelAccessType = ((localClassLevelAccessType != AccessType.DEFAULT) ? localClassLevelAccessType : defaultClassLevelAccessType);
        assert this.classLevelAccessType == AccessType.RECORD;
        final List<XProperty> fields = this.xClass.getDeclaredProperties(AccessType.FIELD.getType());
        final List<XProperty> getters = this.xClass.getDeclaredProperties(AccessType.PROPERTY.getType());
        final List<XProperty> recordComponents = this.xClass.getDeclaredProperties(AccessType.RECORD.getType());
        this.preFilter(fields, getters, recordComponents);
        final Map<String, XProperty> persistentAttributesFromGetters = new HashMap<String, XProperty>();
        final Map<String, XProperty> persistentAttributesFromComponents = new HashMap<String, XProperty>();
        Map<String, XProperty> localAttributeMap;
        if (!recordComponents.isEmpty() && recordComponents.size() == fields.size()) {
            localAttributeMap = new LinkedHashMap<String, XProperty>();
        }
        else {
            localAttributeMap = new TreeMap<String, XProperty>();
        }
        collectPersistentAttributesUsingLocalAccessType(this.xClass, localAttributeMap, persistentAttributesFromGetters, persistentAttributesFromComponents, fields, getters, recordComponents);
        collectPersistentAttributesUsingClassLevelAccessType(this.xClass, this.classLevelAccessType, localAttributeMap, persistentAttributesFromGetters, persistentAttributesFromComponents, fields, getters, recordComponents);
        this.persistentAttributes = verifyAndInitializePersistentAttributes(this.xClass, localAttributeMap);
    }
    
    private void preFilter(final List<XProperty> fields, final List<XProperty> getters, final List<XProperty> recordComponents) {
        Iterator<XProperty> propertyIterator = fields.iterator();
        while (propertyIterator.hasNext()) {
            final XProperty property = propertyIterator.next();
            if (mustBeSkipped(property)) {
                propertyIterator.remove();
            }
        }
        propertyIterator = getters.iterator();
        while (propertyIterator.hasNext()) {
            final XProperty property = propertyIterator.next();
            if (mustBeSkipped(property)) {
                propertyIterator.remove();
            }
        }
        propertyIterator = recordComponents.iterator();
        while (propertyIterator.hasNext()) {
            final XProperty property = propertyIterator.next();
            if (mustBeSkipped(property)) {
                propertyIterator.remove();
            }
        }
    }
    
    private static void collectPersistentAttributesUsingLocalAccessType(final XClass xClass, final Map<String, XProperty> persistentAttributeMap, final Map<String, XProperty> persistentAttributesFromGetters, final Map<String, XProperty> persistentAttributesFromComponents, final List<XProperty> fields, final List<XProperty> getters, final List<XProperty> recordComponents) {
        Iterator<XProperty> propertyIterator = fields.iterator();
        while (propertyIterator.hasNext()) {
            final XProperty xProperty = propertyIterator.next();
            final Access localAccessAnnotation = xProperty.getAnnotation(Access.class);
            if (localAccessAnnotation != null) {
                if (localAccessAnnotation.value() != ru.elementcraft.commons.__libraries__.jakarta.persistence.AccessType.FIELD) {
                    continue;
                }
                propertyIterator.remove();
                persistentAttributeMap.put(xProperty.getName(), xProperty);
            }
        }
        propertyIterator = getters.iterator();
        while (propertyIterator.hasNext()) {
            final XProperty xProperty = propertyIterator.next();
            final Access localAccessAnnotation = xProperty.getAnnotation(Access.class);
            if (localAccessAnnotation != null) {
                if (localAccessAnnotation.value() != ru.elementcraft.commons.__libraries__.jakarta.persistence.AccessType.PROPERTY) {
                    continue;
                }
                propertyIterator.remove();
                final String name = xProperty.getName();
                final XProperty previous = persistentAttributesFromGetters.get(name);
                if (previous != null) {
                    throw new MappingException(PropertyContainer.LOG.ambiguousPropertyMethods(xClass.getName(), HCANNHelper.annotatedElementSignature(previous), HCANNHelper.annotatedElementSignature(xProperty)), new Origin(SourceType.ANNOTATION, xClass.getName()));
                }
                persistentAttributeMap.put(name, xProperty);
                persistentAttributesFromGetters.put(name, xProperty);
            }
        }
        propertyIterator = recordComponents.iterator();
        while (propertyIterator.hasNext()) {
            final XProperty xProperty = propertyIterator.next();
            final Access localAccessAnnotation = xProperty.getAnnotation(Access.class);
            if (localAccessAnnotation == null) {
                continue;
            }
            propertyIterator.remove();
            final String name = xProperty.getName();
            persistentAttributeMap.put(name, xProperty);
            persistentAttributesFromComponents.put(name, xProperty);
        }
    }
    
    private static void collectPersistentAttributesUsingClassLevelAccessType(final XClass xClass, final AccessType classLevelAccessType, final Map<String, XProperty> persistentAttributeMap, final Map<String, XProperty> persistentAttributesFromGetters, final Map<String, XProperty> persistentAttributesFromComponents, final List<XProperty> fields, final List<XProperty> getters, final List<XProperty> recordComponents) {
        if (classLevelAccessType == AccessType.FIELD) {
            for (final XProperty field : fields) {
                final String name = field.getName();
                if (persistentAttributeMap.containsKey(name)) {
                    continue;
                }
                persistentAttributeMap.put(name, field);
            }
        }
        else {
            for (final XProperty getter : getters) {
                final String name = getter.getName();
                final XProperty previous = persistentAttributesFromGetters.get(name);
                if (previous != null) {
                    throw new MappingException(PropertyContainer.LOG.ambiguousPropertyMethods(xClass.getName(), HCANNHelper.annotatedElementSignature(previous), HCANNHelper.annotatedElementSignature(getter)), new Origin(SourceType.ANNOTATION, xClass.getName()));
                }
                if (persistentAttributeMap.containsKey(name)) {
                    continue;
                }
                persistentAttributeMap.put(getter.getName(), getter);
                persistentAttributesFromGetters.put(name, getter);
            }
            for (final XProperty recordComponent : recordComponents) {
                final String name = recordComponent.getName();
                if (persistentAttributeMap.containsKey(name)) {
                    continue;
                }
                persistentAttributeMap.put(name, recordComponent);
                persistentAttributesFromComponents.put(name, recordComponent);
            }
        }
    }
    
    public XClass getEntityAtStake() {
        return this.entityAtStake;
    }
    
    public XClass getDeclaringClass() {
        return this.xClass;
    }
    
    public AccessType getClassLevelAccessType() {
        return this.classLevelAccessType;
    }
    
    public Iterable<XProperty> propertyIterator() {
        return this.persistentAttributes;
    }
    
    private static List<XProperty> verifyAndInitializePersistentAttributes(final XClass xClass, final Map<String, XProperty> localAttributeMap) {
        final ArrayList<XProperty> output = new ArrayList<XProperty>(localAttributeMap.size());
        for (XProperty xProperty : localAttributeMap.values()) {
            if (!xProperty.isTypeResolved() && !discoverTypeWithoutReflection(xClass, xProperty)) {
                final String msg = "Property '" + StringHelper.qualify(xClass.getName(), xProperty.getName()) + "' has an unbound type and no explicit target entity (resolve this generics usage issue or set an explicit target attribute with '@OneToMany(target=)' or use an explicit '@Type')";
                throw new AnnotationException(msg);
            }
            output.add(xProperty);
        }
        return CollectionHelper.toSmallList(output);
    }
    
    private AccessType determineLocalClassDefinedAccessStrategy() {
        AccessType classDefinedAccessType = AccessType.DEFAULT;
        final Access access = this.xClass.getAnnotation(Access.class);
        if (access != null) {
            classDefinedAccessType = AccessType.getAccessStrategy(access.value());
        }
        return classDefinedAccessType;
    }
    
    private static boolean discoverTypeWithoutReflection(final XClass clazz, final XProperty property) {
        if (property.isAnnotationPresent(OneToOne.class) && !property.getAnnotation(OneToOne.class).targetEntity().equals(Void.TYPE)) {
            return true;
        }
        if (property.isAnnotationPresent(OneToMany.class) && !property.getAnnotation(OneToMany.class).targetEntity().equals(Void.TYPE)) {
            return true;
        }
        if (property.isAnnotationPresent(ManyToOne.class) && !property.getAnnotation(ManyToOne.class).targetEntity().equals(Void.TYPE)) {
            return true;
        }
        if (property.isAnnotationPresent(ManyToMany.class) && !property.getAnnotation(ManyToMany.class).targetEntity().equals(Void.TYPE)) {
            return true;
        }
        if (property.isAnnotationPresent(Any.class)) {
            return true;
        }
        if (!property.isAnnotationPresent(ManyToAny.class)) {
            return property.isAnnotationPresent(Basic.class) || property.isAnnotationPresent(Type.class) || property.isAnnotationPresent(JavaType.class) || property.isAnnotationPresent(JdbcTypeCode.class) || property.isAnnotationPresent(Target.class);
        }
        if (!property.isCollection() && !property.isArray()) {
            throw new AnnotationException("Property '" + StringHelper.qualify(clazz.getName(), property.getName()) + "' annotated '@ManyToAny' is neither a collection nor an array");
        }
        return true;
    }
    
    private static boolean mustBeSkipped(final XProperty property) {
        return property.isAnnotationPresent(Transient.class) || "net.sf.cglib.transform.impl.InterceptFieldCallback".equals(property.getType().getName());
    }
    
    static {
        LOG = Logger.getMessageLogger(CoreMessageLogger.class, PropertyContainer.class.getName());
    }
}
