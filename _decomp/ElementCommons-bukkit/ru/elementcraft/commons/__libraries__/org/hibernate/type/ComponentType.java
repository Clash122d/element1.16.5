// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.MappingModelCreationProcess;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueExtractor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import java.sql.CallableStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.PropertyNotFoundException;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.EmbeddableInstantiator;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.EmbeddableRepresentationStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableDiscriminatorMapping;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.PropertyAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.LazyPropertyInitializer;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.Remove;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.Generator;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.ArrayHelper;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import java.lang.reflect.Method;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.Mapping;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Value;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CascadeStyles;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Property;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.ReflectHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Component;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.FetchMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CascadeStyle;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.CompositeTypeImplementor;

public class ComponentType extends AbstractType implements CompositeTypeImplementor, ProcedureParameterExtractionAware
{
    private final Class<?> componentClass;
    private final boolean mutable;
    private final String[] propertyNames;
    private final Type[] propertyTypes;
    private final boolean[] propertyNullability;
    private final int[] originalPropertyOrder;
    protected final int propertySpan;
    private final CascadeStyle[] cascade;
    private final FetchMode[] joinedFetch;
    private final int discriminatorColumnSpan;
    private final boolean isAggregate;
    private final boolean isKey;
    private boolean hasNotNullProperty;
    private boolean hasNullProperty;
    private EmbeddableValuedModelPart mappingModelPart;
    private Boolean canDoExtraction;
    
    @Deprecated(forRemoval = true)
    public ComponentType(final Component component, final int[] originalPropertyOrder, final MetadataBuildingContext context) {
        this(component, originalPropertyOrder);
    }
    
    public ComponentType(final Component component, final int[] originalPropertyOrder) {
        this(component, originalPropertyOrder, component.getComponentClassName() != null && !ReflectHelper.isRecord(component.getComponentClass()));
    }
    
    public ComponentType(final Component component, final int[] originalPropertyOrder, final boolean mutable) {
        this.componentClass = (component.isDynamic() ? Map.class : component.getComponentClass());
        this.mutable = mutable;
        this.isAggregate = (component.getAggregateColumn() != null);
        this.isKey = component.isKey();
        this.propertySpan = component.getPropertySpan();
        this.originalPropertyOrder = originalPropertyOrder;
        final Value discriminator = component.getDiscriminator();
        this.propertyNames = new String[this.propertySpan + (component.isPolymorphic() ? 1 : 0)];
        this.propertyTypes = new Type[this.propertySpan + (component.isPolymorphic() ? 1 : 0)];
        this.propertyNullability = new boolean[this.propertySpan + (component.isPolymorphic() ? 1 : 0)];
        this.cascade = new CascadeStyle[this.propertySpan + (component.isPolymorphic() ? 1 : 0)];
        this.joinedFetch = new FetchMode[this.propertySpan + (component.isPolymorphic() ? 1 : 0)];
        int i = 0;
        for (final Property property : component.getProperties()) {
            this.propertyNames[i] = property.getName();
            this.propertyTypes[i] = property.getValue().getType();
            this.propertyNullability[i] = property.isOptional();
            this.cascade[i] = property.getCascadeStyle();
            this.joinedFetch[i] = property.getValue().getFetchMode();
            if (!property.isOptional()) {
                this.hasNotNullProperty = true;
            }
            else {
                this.hasNullProperty = true;
            }
            ++i;
        }
        if (discriminator != null) {
            this.discriminatorColumnSpan = discriminator.getColumnSpan();
            this.propertyNames[i] = "{discriminator}";
            this.propertyTypes[i] = discriminator.getType();
            this.propertyNullability[i] = false;
            this.cascade[i] = CascadeStyles.NONE;
            this.joinedFetch[i] = FetchMode.SELECT;
        }
        else {
            this.discriminatorColumnSpan = 0;
        }
    }
    
    private boolean isAggregate() {
        return this.isAggregate;
    }
    
    public boolean isKey() {
        return this.isKey;
    }
    
    @Override
    public int getColumnSpan(final Mapping mapping) throws MappingException {
        int span = 0;
        for (int i = 0; i < this.propertySpan; ++i) {
            span += this.propertyTypes[i].getColumnSpan(mapping);
        }
        span += this.discriminatorColumnSpan;
        return span;
    }
    
    @Override
    public int[] getSqlTypeCodes(final Mapping mapping) throws MappingException {
        final int[] sqlTypes = new int[this.getColumnSpan(mapping)];
        int n = 0;
        for (int i = 0; i < this.propertySpan; ++i) {
            final int[] sqlTypeCodes;
            final int[] subtypes = sqlTypeCodes = this.propertyTypes[i].getSqlTypeCodes(mapping);
            for (final int subtype : sqlTypeCodes) {
                sqlTypes[n++] = subtype;
            }
        }
        return sqlTypes;
    }
    
    @Override
    public final boolean isComponentType() {
        return true;
    }
    
    @Override
    public Class<?> getReturnedClass() {
        return this.componentClass;
    }
    
    @Override
    public boolean isSame(final Object x, final Object y) throws HibernateException {
        if (x == y) {
            return true;
        }
        final Object[] xvalues = this.getPropertyValues(x);
        final Object[] yvalues = this.getPropertyValues(y);
        for (int i = 0; i < this.propertySpan; ++i) {
            if (!this.propertyTypes[i].isSame(xvalues[i], yvalues[i])) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public boolean isEqual(final Object x, final Object y) throws HibernateException {
        if (x == y) {
            return true;
        }
        for (int i = 0; i < this.propertySpan; ++i) {
            if (!this.propertyTypes[i].isEqual(this.getPropertyValue(x, i), this.getPropertyValue(y, i))) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public boolean isEqual(final Object x, final Object y, final SessionFactoryImplementor factory) throws HibernateException {
        if (x == y) {
            return true;
        }
        for (int i = 0; i < this.propertySpan; ++i) {
            if (!this.propertyTypes[i].isEqual(this.getPropertyValue(x, i), this.getPropertyValue(y, i), factory)) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public int compare(final Object x, final Object y) {
        if (x == y) {
            return 0;
        }
        for (int i = 0; i < this.propertySpan; ++i) {
            final int propertyCompare = this.propertyTypes[i].compare(this.getPropertyValue(x, i), this.getPropertyValue(y, i));
            if (propertyCompare != 0) {
                return propertyCompare;
            }
        }
        return 0;
    }
    
    @Override
    public int compare(final Object x, final Object y, final SessionFactoryImplementor sessionFactory) {
        if (x == y) {
            return 0;
        }
        for (int i = 0; i < this.propertySpan; ++i) {
            final int propertyCompare = this.propertyTypes[i].compare(this.getPropertyValue(x, i), this.getPropertyValue(y, i), sessionFactory);
            if (propertyCompare != 0) {
                return propertyCompare;
            }
        }
        return 0;
    }
    
    @Override
    public boolean isMethodOf(final Method method) {
        return false;
    }
    
    @Override
    public int getHashCode(final Object x) {
        int result = 17;
        for (int i = 0; i < this.propertySpan; ++i) {
            final Object y = this.getPropertyValue(x, i);
            result *= 37;
            if (y != null) {
                result += this.propertyTypes[i].getHashCode(y);
            }
        }
        return result;
    }
    
    @Override
    public int getHashCode(final Object x, final SessionFactoryImplementor factory) {
        int result = 17;
        for (int i = 0; i < this.propertySpan; ++i) {
            final Object y = this.getPropertyValue(x, i);
            result *= 37;
            if (y != null) {
                result += this.propertyTypes[i].getHashCode(y, factory);
            }
        }
        return result;
    }
    
    @Override
    public boolean isDirty(final Object x, final Object y, final SharedSessionContractImplementor session) throws HibernateException {
        if (x == y) {
            return false;
        }
        for (int i = 0; i < this.propertySpan; ++i) {
            if (this.propertyTypes[i].isDirty(this.getPropertyValue(x, i), this.getPropertyValue(y, i), session)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public boolean isDirty(final Object x, final Object y, final boolean[] checkable, final SharedSessionContractImplementor session) throws HibernateException {
        if (x == y) {
            return false;
        }
        int loc = 0;
        for (int i = 0; i < this.propertySpan; ++i) {
            final int len = this.propertyTypes[i].getColumnSpan(session.getFactory());
            if (len <= 1) {
                final boolean dirty = (len == 0 || checkable[loc]) && this.propertyTypes[i].isDirty(this.getPropertyValue(x, i), this.getPropertyValue(y, i), session);
                if (dirty) {
                    return true;
                }
            }
            else {
                final boolean[] subcheckable = new boolean[len];
                System.arraycopy(checkable, loc, subcheckable, 0, len);
                final boolean dirty2 = this.propertyTypes[i].isDirty(this.getPropertyValue(x, i), this.getPropertyValue(y, i), subcheckable, session);
                if (dirty2) {
                    return true;
                }
            }
            loc += len;
        }
        return false;
    }
    
    @Override
    public boolean isModified(final Object old, final Object current, final boolean[] checkable, final SharedSessionContractImplementor session) throws HibernateException {
        if (old == current) {
            return false;
        }
        int loc = 0;
        for (int i = 0; i < this.propertySpan; ++i) {
            final int len = this.propertyTypes[i].getColumnSpan(session.getFactory());
            final boolean[] subcheckable = new boolean[len];
            System.arraycopy(checkable, loc, subcheckable, 0, len);
            if (this.propertyTypes[i].isModified(this.getPropertyValue(old, i), this.getPropertyValue(current, i), subcheckable, session)) {
                return true;
            }
            loc += len;
        }
        return false;
    }
    
    @Override
    public void nullSafeSet(final PreparedStatement st, final Object value, int begin, final SharedSessionContractImplementor session) throws HibernateException, SQLException {
        final Object[] subvalues = this.nullSafeGetValues(value);
        for (int i = 0; i < this.propertySpan; ++i) {
            this.propertyTypes[i].nullSafeSet(st, subvalues[i], begin, session);
            begin += this.propertyTypes[i].getColumnSpan(session.getFactory());
        }
    }
    
    @Override
    public void nullSafeSet(final PreparedStatement st, final Object value, int begin, final boolean[] settable, final SharedSessionContractImplementor session) throws HibernateException, SQLException {
        final Object[] subvalues = this.nullSafeGetValues(value);
        int loc = 0;
        for (int i = 0; i < this.propertySpan; ++i) {
            final int len = this.propertyTypes[i].getColumnSpan(session.getFactory());
            if (len != 0) {
                if (len == 1) {
                    if (settable[loc]) {
                        this.propertyTypes[i].nullSafeSet(st, subvalues[i], begin, session);
                        ++begin;
                    }
                }
                else {
                    final boolean[] subsettable = new boolean[len];
                    System.arraycopy(settable, loc, subsettable, 0, len);
                    this.propertyTypes[i].nullSafeSet(st, subvalues[i], begin, subsettable, session);
                    begin += ArrayHelper.countTrue(subsettable);
                }
            }
            loc += len;
        }
    }
    
    private Object[] nullSafeGetValues(final Object value) {
        if (value == null) {
            return new Object[this.propertySpan];
        }
        return this.getPropertyValues(value);
    }
    
    @Override
    public Object getPropertyValue(final Object component, final int i, final SharedSessionContractImplementor session) throws HibernateException {
        return this.getPropertyValue(component, i);
    }
    
    public Object getPropertyValue(final Object component, final int i) {
        if (component == null) {
            return null;
        }
        if (component instanceof Object[]) {
            return ((Object[])component)[i];
        }
        final EmbeddableMappingType embeddableMappingType = this.embeddableTypeDescriptor();
        if (embeddableMappingType.isPolymorphic()) {
            final EmbeddableMappingType.ConcreteEmbeddableType concreteEmbeddableType = embeddableMappingType.findSubtypeBySubclass(component.getClass().getName());
            return concreteEmbeddableType.declaresAttribute(i) ? embeddableMappingType.getValue(component, i) : null;
        }
        return embeddableMappingType.getValue(component, i);
    }
    
    @Override
    public Object[] getPropertyValues(final Object component, final SharedSessionContractImplementor session) {
        return this.getPropertyValues(component);
    }
    
    @Override
    public Object[] getPropertyValues(final Object component) {
        if (component == null) {
            return new Object[this.propertySpan + this.discriminatorColumnSpan];
        }
        if (component instanceof Object[]) {
            return (Object[])component;
        }
        return this.embeddableTypeDescriptor().getValues(component);
    }
    
    @Override
    public void setPropertyValues(final Object component, final Object[] values) {
        this.embeddableTypeDescriptor().setValues(component, values);
    }
    
    @Override
    public Type[] getSubtypes() {
        return this.propertyTypes;
    }
    
    @Deprecated(since = "6.2")
    @Remove
    public Generator[] getPropertyValueGenerationStrategies() {
        return null;
    }
    
    @Override
    public String getName() {
        return "component" + ArrayHelper.toString(this.propertyNames);
    }
    
    @Override
    public String toLoggableString(final Object value, final SessionFactoryImplementor factory) throws HibernateException {
        if (value == null) {
            return "null";
        }
        final Map<String, String> result = new HashMap<String, String>();
        final Object[] values = this.getPropertyValues(value);
        for (int i = 0; i < this.propertyTypes.length; ++i) {
            if (values[i] == LazyPropertyInitializer.UNFETCHED_PROPERTY) {
                result.put(this.propertyNames[i], "<uninitialized>");
            }
            else {
                result.put(this.propertyNames[i], this.propertyTypes[i].toLoggableString(values[i], factory));
            }
        }
        return StringHelper.unqualify(this.getName()) + result;
    }
    
    @Override
    public String[] getPropertyNames() {
        return this.propertyNames;
    }
    
    @Override
    public Object deepCopy(final Object component, final SessionFactoryImplementor factory) {
        if (component == null) {
            return null;
        }
        final Object[] values = this.getPropertyValues(component);
        for (int i = 0; i < this.propertySpan; ++i) {
            values[i] = this.propertyTypes[i].deepCopy(values[i], factory);
        }
        final Object result = this.instantiator(component).instantiate(() -> values, factory);
        final PropertyAccess parentAccess = this.mappingModelPart().getParentInjectionAttributePropertyAccess();
        if (parentAccess != null) {
            parentAccess.getSetter().set(result, parentAccess.getGetter().get(component));
        }
        return result;
    }
    
    @Override
    public Object replace(final Object original, final Object target, final SharedSessionContractImplementor session, final Object owner, final Map<Object, Object> copyCache) {
        if (original == null) {
            return null;
        }
        final Object[] originalValues = this.getPropertyValues(original);
        final Object[] resultValues = this.getPropertyValues(target);
        final Object[] replacedValues = TypeHelper.replace(originalValues, resultValues, this.propertyTypes, session, owner, copyCache);
        if (target == null || !this.isMutable()) {
            return this.instantiator(original).instantiate(() -> replacedValues, session.getSessionFactory());
        }
        this.setPropertyValues(target, replacedValues);
        return target;
    }
    
    @Override
    public Object replace(final Object original, final Object target, final SharedSessionContractImplementor session, final Object owner, final Map<Object, Object> copyCache, final ForeignKeyDirection foreignKeyDirection) {
        if (original == null) {
            return null;
        }
        final Object[] originalValues = this.getPropertyValues(original);
        final Object[] resultValues = this.getPropertyValues(target);
        final Object[] replacedValues = TypeHelper.replace(originalValues, resultValues, this.propertyTypes, session, owner, copyCache, foreignKeyDirection);
        if (target == null || !this.isMutable()) {
            return this.instantiator(original).instantiate(() -> replacedValues, session.getSessionFactory());
        }
        this.setPropertyValues(target, replacedValues);
        return target;
    }
    
    @Override
    public CascadeStyle getCascadeStyle(final int i) {
        return this.cascade[i];
    }
    
    @Override
    public boolean isMutable() {
        return this.mutable;
    }
    
    @Override
    public Serializable disassemble(final Object value, final SharedSessionContractImplementor session, final Object owner) throws HibernateException {
        if (value == null) {
            return null;
        }
        final boolean polymorphic = this.embeddableTypeDescriptor().isPolymorphic();
        final Object[] values = new Object[this.propertySpan + (polymorphic ? 1 : 0)];
        final Object[] propertyValues = this.getPropertyValues(value);
        int i;
        for (i = 0; i < this.propertySpan; ++i) {
            values[i] = this.propertyTypes[i].disassemble(propertyValues[i], session, owner);
        }
        if (polymorphic) {
            final EmbeddableDiscriminatorMapping discriminatorMapping = this.embeddableTypeDescriptor().getDiscriminatorMapping();
            final Object discriminatorValue = discriminatorMapping.getDiscriminatorValue(value.getClass().getName());
            values[i] = discriminatorMapping.disassemble(discriminatorValue, session);
        }
        return values;
    }
    
    @Override
    public Serializable disassemble(final Object value, final SessionFactoryImplementor sessionFactory) throws HibernateException {
        if (value == null) {
            return null;
        }
        final boolean polymorphic = this.embeddableTypeDescriptor().isPolymorphic();
        final Object[] values = new Object[this.propertySpan + (polymorphic ? 1 : 0)];
        final Object[] propertyValues = this.getPropertyValues(value);
        int i;
        for (i = 0; i < this.propertyTypes.length; ++i) {
            values[i] = this.propertyTypes[i].disassemble(propertyValues[i], sessionFactory);
        }
        if (polymorphic) {
            final EmbeddableDiscriminatorMapping discriminatorMapping = this.embeddableTypeDescriptor().getDiscriminatorMapping();
            final Object discriminatorValue = discriminatorMapping.getDiscriminatorValue(value.getClass().getName());
            values[i] = discriminatorMapping.disassemble(discriminatorValue, null);
        }
        return values;
    }
    
    @Override
    public Object assemble(final Serializable object, final SharedSessionContractImplementor session, final Object owner) throws HibernateException {
        if (object == null) {
            return null;
        }
        final Object[] values = (Object)object;
        final boolean polymorphic = this.embeddableTypeDescriptor().isPolymorphic();
        Object[] assembled;
        int i;
        for (assembled = new Object[values.length - (polymorphic ? 1 : 0)], i = 0; i < assembled.length; ++i) {
            assembled[i] = this.propertyTypes[i].assemble((Serializable)values[i], session, owner);
        }
        final EmbeddableRepresentationStrategy representationStrategy = this.embeddableTypeDescriptor().getRepresentationStrategy();
        final EmbeddableInstantiator instantiator = polymorphic ? representationStrategy.getInstantiatorForDiscriminator(values[i]) : representationStrategy.getInstantiator();
        final Object instance = instantiator.instantiate(() -> assembled, session.getFactory());
        final PropertyAccess parentInjectionAccess = this.mappingModelPart.getParentInjectionAttributePropertyAccess();
        if (parentInjectionAccess != null) {
            parentInjectionAccess.getSetter().set(instance, owner);
        }
        return instance;
    }
    
    @Override
    public FetchMode getFetchMode(final int i) {
        return this.joinedFetch[i];
    }
    
    @Override
    public boolean[] getPropertyNullability() {
        return this.propertyNullability;
    }
    
    @Override
    public boolean[] toColumnNullness(final Object value, final Mapping mapping) {
        final boolean[] result = new boolean[this.getColumnSpan(mapping)];
        if (value != null) {
            final Object[] values = this.getPropertyValues(value);
            int loc = 0;
            for (int i = 0; i < this.propertyTypes.length; ++i) {
                final boolean[] propertyNullness = this.propertyTypes[i].toColumnNullness(values[i], mapping);
                System.arraycopy(propertyNullness, 0, result, loc, propertyNullness.length);
                loc += propertyNullness.length;
            }
        }
        return result;
    }
    
    @Override
    public boolean isEmbedded() {
        return false;
    }
    
    @Override
    public int getPropertyIndex(final String name) {
        final String[] names = this.getPropertyNames();
        for (int i = 0, max = names.length; i < max; ++i) {
            if (names[i].equals(name)) {
                return i;
            }
        }
        throw new PropertyNotFoundException("Could not resolve attribute '" + name + "' of '" + this.getReturnedClassName() + "' (must be one of '" + StringHelper.join("', '", names) + "')");
    }
    
    public int[] getOriginalPropertyOrder() {
        return this.originalPropertyOrder;
    }
    
    @Override
    public boolean canDoExtraction() {
        if (this.canDoExtraction == null) {
            this.canDoExtraction = this.determineIfProcedureParamExtractionCanBePerformed();
        }
        return this.canDoExtraction;
    }
    
    @Override
    public JdbcType getJdbcType() {
        final SelectableMapping aggregateMapping = this.embeddableTypeDescriptor().getAggregateMapping();
        return (aggregateMapping == null) ? null : aggregateMapping.getJdbcMapping().getJdbcType();
    }
    
    private boolean determineIfProcedureParamExtractionCanBePerformed() {
        for (final Type propertyType : this.propertyTypes) {
            if (!(propertyType instanceof ProcedureParameterExtractionAware)) {
                return false;
            }
            if (!((ProcedureParameterExtractionAware)propertyType).canDoExtraction()) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public Object extract(final CallableStatement statement, final int startIndex, final SharedSessionContractImplementor session) throws SQLException {
        Object[] values;
        if (this.isAggregate()) {
            values = (Object[])(Object)this.jdbcValueExtractor().extract(statement, startIndex, session);
        }
        else {
            final boolean polymorphic = this.embeddableTypeDescriptor().isPolymorphic();
            values = new Object[this.propertySpan + (polymorphic ? 1 : 0)];
            int currentIndex = startIndex;
            boolean notNull = false;
            for (int i = 0; i < this.propertySpan; ++i) {
                final Type propertyType = this.propertyTypes[i];
                final ProcedureParameterExtractionAware<?> extractionAware = (ProcedureParameterExtractionAware<?>)propertyType;
                final Object value = extractionAware.extract(statement, currentIndex, session);
                if (value == null) {
                    if (this.isKey) {
                        return null;
                    }
                }
                else {
                    notNull = true;
                }
                values[i] = value;
                currentIndex += propertyType.getColumnSpan(session.getFactory());
            }
            if (polymorphic) {
                values[currentIndex] = this.embeddableTypeDescriptor().getDiscriminatorMapping().getJdbcMapping().getJdbcValueExtractor().extract(statement, currentIndex, session);
            }
            if (!notNull) {
                values = null;
            }
        }
        return this.resolve(values, session);
    }
    
    @Override
    public Object extract(final CallableStatement statement, final String paramName, final SharedSessionContractImplementor session) throws SQLException {
        assert this.isAggregate();
        return this.resolve((Object[])(Object)this.jdbcValueExtractor().extract(statement, paramName, session), session);
    }
    
    private Object resolve(final Object[] value, final SharedSessionContractImplementor session) throws HibernateException {
        final EmbeddableRepresentationStrategy representationStrategy = this.embeddableTypeDescriptor().getRepresentationStrategy();
        EmbeddableInstantiator instantiator;
        if (this.embeddableTypeDescriptor().isPolymorphic()) {
            instantiator = representationStrategy.getInstantiatorForClass(((Class)value[value.length - 1]).getName());
        }
        else {
            instantiator = representationStrategy.getInstantiator();
        }
        return instantiator.instantiate(() -> value, session.getFactory());
    }
    
    private EmbeddableMappingType embeddableTypeDescriptor() {
        return this.mappingModelPart.getEmbeddableTypeDescriptor();
    }
    
    private ValueExtractor<?> jdbcValueExtractor() {
        return this.embeddableTypeDescriptor().getAggregateMapping().getJdbcMapping().getJdbcValueExtractor();
    }
    
    protected final EmbeddableInstantiator instantiator(final Object compositeInstance) {
        final EmbeddableRepresentationStrategy representationStrategy = this.embeddableTypeDescriptor().getRepresentationStrategy();
        if (this.embeddableTypeDescriptor().isPolymorphic()) {
            final String compositeClassName = (compositeInstance != null) ? compositeInstance.getClass().getName() : this.componentClass.getName();
            return representationStrategy.getInstantiatorForClass(compositeClassName);
        }
        return representationStrategy.getInstantiator();
    }
    
    @Override
    public boolean hasNotNullProperty() {
        return this.hasNotNullProperty;
    }
    
    @Override
    public boolean hasNullProperty() {
        return this.hasNullProperty;
    }
    
    @Override
    public Class<?> getBindableJavaType() {
        return this.getReturnedClass();
    }
    
    @Override
    public SqmExpressible<?> resolveExpressible(final SessionFactoryImplementor sessionFactory) {
        return sessionFactory.getJpaMetamodel().embeddable(this.getReturnedClass());
    }
    
    @Override
    public void injectMappingModelPart(final EmbeddableValuedModelPart part, final MappingModelCreationProcess process) {
        this.mappingModelPart = part;
    }
    
    @Override
    public EmbeddableValuedModelPart getMappingModelPart() {
        return this.mappingModelPart;
    }
    
    public EmbeddableValuedModelPart mappingModelPart() {
        if (this.mappingModelPart == null) {
            throw new IllegalStateException("Attempt to access EmbeddableValuedModelPart prior to its injection");
        }
        return this.mappingModelPart;
    }
    
    @Override
    public Object replacePropertyValues(final Object component, final Object[] values, final SharedSessionContractImplementor session) throws HibernateException {
        if (!this.isMutable()) {
            return this.instantiator(component).instantiate(() -> values, session.getSessionFactory());
        }
        return super.replacePropertyValues(component, values, session);
    }
}
