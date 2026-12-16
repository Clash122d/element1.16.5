// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Database;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.GeneratorCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.Generator;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.RuntimeModelCreationContext;
import java.util.Collections;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.PropertyAccessStrategyResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.Setter;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.Getter;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.RepresentationMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.WrapperArrayHandling;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.Mapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;
import java.util.StringTokenizer;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CascadeStyles;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CompositeType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CollectionType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.ComponentType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.AnyType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CascadeStyle;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.event.spi.CallbackDefinition;
import java.util.List;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.PropertyAccessStrategy;
import java.io.Serializable;

public class Property implements Serializable, MetaAttributable
{
    private String name;
    private Value value;
    private String cascade;
    private boolean updateable;
    private boolean insertable;
    private boolean selectable;
    private boolean optimisticLocked;
    private GeneratorCreator generatorCreator;
    private String propertyAccessorName;
    private PropertyAccessStrategy propertyAccessStrategy;
    private boolean lazy;
    private String lazyGroup;
    private boolean optional;
    private Map<String, MetaAttribute> metaAttributes;
    private PersistentClass persistentClass;
    private boolean naturalIdentifier;
    private boolean isGeneric;
    private boolean lob;
    private List<CallbackDefinition> callbackDefinitions;
    private String returnedClassName;
    
    public Property() {
        this.updateable = true;
        this.insertable = true;
        this.selectable = true;
        this.optimisticLocked = true;
    }
    
    public boolean isBackRef() {
        return false;
    }
    
    public boolean isSynthetic() {
        return false;
    }
    
    public Type getType() throws MappingException {
        return this.value.getType();
    }
    
    public int getColumnSpan() {
        return this.value.getColumnSpan();
    }
    
    public List<Selectable> getSelectables() {
        return this.value.getSelectables();
    }
    
    public List<Column> getColumns() {
        return this.value.getColumns();
    }
    
    public String getName() {
        return this.name;
    }
    
    public boolean isComposite() {
        return this.value instanceof Component;
    }
    
    public Value getValue() {
        return this.value;
    }
    
    public void resetUpdateable(final boolean updateable) {
        this.setUpdateable(updateable);
        final boolean[] columnUpdateability = this.getValue().getColumnUpdateability();
        for (int i = 0; i < this.getColumnSpan(); ++i) {
            columnUpdateability[i] = updateable;
        }
    }
    
    public void resetOptional(final boolean optional) {
        this.setOptional(optional);
        for (final Selectable selectable : this.getValue().getSelectables()) {
            if (selectable instanceof Column) {
                final Column column = (Column)selectable;
                column.setNullable(optional);
            }
        }
    }
    
    @Deprecated(since = "6", forRemoval = true)
    public boolean isPrimitive(final Class<?> clazz) {
        return this.getGetter(clazz).getReturnTypeClass().isPrimitive();
    }
    
    public CascadeStyle getCascadeStyle() throws MappingException {
        final Type type = this.value.getType();
        if (type instanceof AnyType) {
            return getCascadeStyle(this.cascade);
        }
        if (type instanceof ComponentType) {
            return getCompositeCascadeStyle((ComponentType)type, this.cascade);
        }
        if (type instanceof CollectionType) {
            final Collection collection = (Collection)this.value;
            return getCollectionCascadeStyle(collection.getElement().getType(), this.cascade);
        }
        return getCascadeStyle(this.cascade);
    }
    
    private static CascadeStyle getCompositeCascadeStyle(final CompositeType compositeType, final String cascade) {
        if (compositeType instanceof AnyType) {
            return getCascadeStyle(cascade);
        }
        return getCompositeCascadeStyle((ComponentType)compositeType, cascade);
    }
    
    private static CascadeStyle getCompositeCascadeStyle(final ComponentType compositeType, final String cascade) {
        for (int length = compositeType.getSubtypes().length, i = 0; i < length; ++i) {
            if (compositeType.getCascadeStyle(i) != CascadeStyles.NONE) {
                return CascadeStyles.ALL;
            }
        }
        return getCascadeStyle(cascade);
    }
    
    private static CascadeStyle getCollectionCascadeStyle(final Type elementType, final String cascade) {
        if (elementType instanceof AnyType) {
            return getCascadeStyle(cascade);
        }
        if (elementType instanceof ComponentType) {
            return getCompositeCascadeStyle((ComponentType)elementType, cascade);
        }
        return getCascadeStyle(cascade);
    }
    
    private static CascadeStyle getCascadeStyle(final String cascade) {
        if (cascade == null || cascade.equals("none")) {
            return CascadeStyles.NONE;
        }
        final StringTokenizer tokens = new StringTokenizer(cascade, ", ");
        final CascadeStyle[] styles = new CascadeStyle[tokens.countTokens()];
        int i = 0;
        while (tokens.hasMoreTokens()) {
            styles[i++] = CascadeStyles.getCascadeStyle(tokens.nextToken());
        }
        return new CascadeStyles.MultipleCascadeStyle(styles);
    }
    
    public String getCascade() {
        return this.cascade;
    }
    
    public void setCascade(final String cascade) {
        this.cascade = cascade;
    }
    
    public void setName(final String name) {
        this.name = ((name == null) ? null : name.intern());
    }
    
    public void setValue(final Value value) {
        this.value = value;
    }
    
    public boolean isUpdateable() {
        return this.updateable && this.value.hasAnyUpdatableColumns();
    }
    
    public boolean isInsertable() {
        return this.insertable && this.value.hasAnyInsertableColumns();
    }
    
    @Internal
    public GeneratorCreator getValueGeneratorCreator() {
        return this.generatorCreator;
    }
    
    @Internal
    public void setValueGeneratorCreator(final GeneratorCreator generator) {
        this.generatorCreator = generator;
    }
    
    public void setUpdateable(final boolean mutable) {
        this.updateable = mutable;
    }
    
    public void setInsertable(final boolean insertable) {
        this.insertable = insertable;
    }
    
    public String getPropertyAccessorName() {
        return this.propertyAccessorName;
    }
    
    public void setPropertyAccessorName(final String string) {
        this.propertyAccessorName = string;
    }
    
    public PropertyAccessStrategy getPropertyAccessStrategy() {
        return this.propertyAccessStrategy;
    }
    
    public void setPropertyAccessStrategy(final PropertyAccessStrategy propertyAccessStrategy) {
        this.propertyAccessStrategy = propertyAccessStrategy;
    }
    
    @Deprecated(since = "6", forRemoval = true)
    boolean isNullable() {
        return this.value == null || this.value.isNullable();
    }
    
    public boolean isBasicPropertyAccessor() {
        return this.propertyAccessorName == null || "property".equals(this.propertyAccessorName);
    }
    
    @Override
    public Map<String, MetaAttribute> getMetaAttributes() {
        return this.metaAttributes;
    }
    
    @Override
    public MetaAttribute getMetaAttribute(final String attributeName) {
        return (this.metaAttributes == null) ? null : this.metaAttributes.get(attributeName);
    }
    
    @Override
    public void setMetaAttributes(final Map<String, MetaAttribute> metas) {
        this.metaAttributes = metas;
    }
    
    public boolean isValid(final Mapping mapping) throws MappingException {
        final Value value = this.getValue();
        if (value instanceof BasicValue && ((BasicValue)value).isDisallowedWrapperArray()) {
            throw new MappingException("The property " + this.persistentClass.getEntityName() + "#" + this.name + " uses a wrapper type Byte[]/Character[] which indicates an issue in your domain model. These types have been treated like byte[]/char[] until Hibernate 6.2 which meant that null elements were not allowed, but on JDBC were processed like VARBINARY or VARCHAR. If you don't use nulls in your arrays, change the type of the property to byte[]/char[]. To allow explicit uses of the wrapper types Byte[]/Character[] which allows null element but has a different serialization format than before Hibernate 6.2, configure the setting hibernate.type.wrapper_array_handling to the value " + WrapperArrayHandling.ALLOW + ". To revert to the legacy treatment of these types, configure the value to " + WrapperArrayHandling.LEGACY + ". For more information on this matter, consult the migration guide of Hibernate 6.2 and the Javadoc of the org.hibernate.cfg.AvailableSettings.WRAPPER_ARRAY_HANDLING field.");
        }
        return value.isValid(mapping);
    }
    
    @Override
    public String toString() {
        return this.getClass().getSimpleName() + "(" + this.name;
    }
    
    public void setLazy(final boolean lazy) {
        this.lazy = lazy;
    }
    
    public boolean isLazy() {
        return !(this.value instanceof ToOne) && this.lazy;
    }
    
    public String getLazyGroup() {
        return this.lazyGroup;
    }
    
    public void setLazyGroup(final String lazyGroup) {
        this.lazyGroup = lazyGroup;
    }
    
    public boolean isOptimisticLocked() {
        return this.optimisticLocked;
    }
    
    public void setOptimisticLocked(final boolean optimisticLocked) {
        this.optimisticLocked = optimisticLocked;
    }
    
    public boolean isOptional() {
        return this.optional;
    }
    
    public void setOptional(final boolean optional) {
        this.optional = optional;
    }
    
    public PersistentClass getPersistentClass() {
        return this.persistentClass;
    }
    
    public void setPersistentClass(final PersistentClass persistentClass) {
        this.persistentClass = persistentClass;
    }
    
    public boolean isSelectable() {
        return this.selectable;
    }
    
    public void setSelectable(final boolean selectable) {
        this.selectable = selectable;
    }
    
    @Deprecated(since = "6", forRemoval = true)
    public String getAccessorPropertyName(final RepresentationMode mode) {
        return this.getName();
    }
    
    @Internal
    public Getter getGetter(final Class clazz) throws MappingException {
        return this.getPropertyAccessStrategy(clazz).buildPropertyAccess(clazz, this.name, true).getGetter();
    }
    
    @Internal
    public Setter getSetter(final Class clazz) throws MappingException {
        return this.getPropertyAccessStrategy(clazz).buildPropertyAccess(clazz, this.name, true).getSetter();
    }
    
    @Internal
    public PropertyAccessStrategy getPropertyAccessStrategy(final Class clazz) throws MappingException {
        final PropertyAccessStrategy propertyAccessStrategy = this.getPropertyAccessStrategy();
        if (propertyAccessStrategy != null) {
            return propertyAccessStrategy;
        }
        String accessName = this.getPropertyAccessorName();
        if (accessName == null) {
            if (clazz == null || Map.class.equals(clazz)) {
                accessName = "map";
            }
            else {
                accessName = "property";
            }
        }
        final RepresentationMode representationMode = (clazz == null || Map.class.equals(clazz)) ? RepresentationMode.MAP : RepresentationMode.POJO;
        return this.resolveServiceRegistry().requireService(PropertyAccessStrategyResolver.class).resolvePropertyAccessStrategy(clazz, accessName, representationMode);
    }
    
    ServiceRegistry resolveServiceRegistry() {
        if (this.getPersistentClass() != null) {
            return this.getPersistentClass().getServiceRegistry();
        }
        if (this.getValue() != null) {
            return this.getValue().getServiceRegistry();
        }
        throw new HibernateException("Could not resolve ServiceRegistry");
    }
    
    public boolean isNaturalIdentifier() {
        return this.naturalIdentifier;
    }
    
    public void setNaturalIdentifier(final boolean naturalIdentifier) {
        this.naturalIdentifier = naturalIdentifier;
    }
    
    public boolean isGeneric() {
        return this.isGeneric;
    }
    
    public void setGeneric(final boolean generic) {
        this.isGeneric = generic;
    }
    
    public boolean isLob() {
        return this.lob;
    }
    
    public void setLob(final boolean lob) {
        this.lob = lob;
    }
    
    public void addCallbackDefinitions(final List<CallbackDefinition> callbackDefinitions) {
        if (callbackDefinitions != null && !callbackDefinitions.isEmpty()) {
            if (this.callbackDefinitions == null) {
                this.callbackDefinitions = new ArrayList<CallbackDefinition>();
            }
            this.callbackDefinitions.addAll(callbackDefinitions);
        }
    }
    
    public List<CallbackDefinition> getCallbackDefinitions() {
        return (this.callbackDefinitions == null) ? Collections.emptyList() : Collections.unmodifiableList((List<? extends CallbackDefinition>)this.callbackDefinitions);
    }
    
    public String getReturnedClassName() {
        return this.returnedClassName;
    }
    
    public void setReturnedClassName(final String returnedClassName) {
        this.returnedClassName = returnedClassName;
    }
    
    public Generator createGenerator(final RuntimeModelCreationContext context) {
        return (this.generatorCreator == null) ? null : this.generatorCreator.createGenerator(new PropertyGeneratorCreationContext(context));
    }
    
    public Property copy() {
        final Property property = (this instanceof SyntheticProperty) ? new SyntheticProperty() : new Property();
        property.setName(this.getName());
        property.setValue(this.getValue());
        property.setCascade(this.getCascade());
        property.setUpdateable(this.isUpdateable());
        property.setInsertable(this.isInsertable());
        property.setSelectable(this.isSelectable());
        property.setOptimisticLocked(this.isOptimisticLocked());
        property.setValueGeneratorCreator(this.getValueGeneratorCreator());
        property.setPropertyAccessorName(this.getPropertyAccessorName());
        property.setPropertyAccessStrategy(this.getPropertyAccessStrategy());
        property.setLazy(this.isLazy());
        property.setLazyGroup(this.getLazyGroup());
        property.setOptional(this.isOptional());
        property.setMetaAttributes(this.getMetaAttributes());
        property.setPersistentClass(this.getPersistentClass());
        property.setNaturalIdentifier(this.isNaturalIdentifier());
        property.setGeneric(this.isGeneric());
        property.setLob(this.isLob());
        property.addCallbackDefinitions(this.getCallbackDefinitions());
        property.setReturnedClassName(this.getReturnedClassName());
        return property;
    }
    
    private class PropertyGeneratorCreationContext implements GeneratorCreationContext
    {
        private final RuntimeModelCreationContext context;
        
        public PropertyGeneratorCreationContext(final RuntimeModelCreationContext context) {
            this.context = context;
        }
        
        @Override
        public Database getDatabase() {
            return this.context.getMetadata().getDatabase();
        }
        
        @Override
        public ServiceRegistry getServiceRegistry() {
            return this.context.getBootstrapContext().getServiceRegistry();
        }
        
        @Override
        public String getDefaultCatalog() {
            return this.context.getSessionFactoryOptions().getDefaultCatalog();
        }
        
        @Override
        public String getDefaultSchema() {
            return this.context.getSessionFactoryOptions().getDefaultSchema();
        }
        
        @Override
        public PersistentClass getPersistentClass() {
            return Property.this.persistentClass;
        }
        
        @Override
        public Property getProperty() {
            return Property.this;
        }
    }
}
