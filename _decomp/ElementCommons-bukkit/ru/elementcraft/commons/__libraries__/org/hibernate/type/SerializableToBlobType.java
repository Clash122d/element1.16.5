// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type;

import java.sql.CallableStatement;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.SharedSessionContract;
import ru.elementcraft.commons.__libraries__.org.hibernate.Hibernate;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.LazyPropertyInitializer;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.ArrayHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.Mapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.MutabilityPlan;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.ReflectHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import java.util.Properties;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.SerializableJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.BlobJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcLiteralFormatter;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueExtractor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.Size;
import ru.elementcraft.commons.__libraries__.org.hibernate.usertype.DynamicParameterizedType;
import java.io.Serializable;

public class SerializableToBlobType<T extends Serializable> implements BasicType<T>, ProcedureParameterExtractionAware<T>, ProcedureParameterNamedBinder<T>, DynamicParameterizedType
{
    public static final String CLASS_NAME = "classname";
    private static final long serialVersionUID = 1L;
    private final Size dictatedSize;
    private final JdbcType jdbcType;
    private JavaType<T> javaType;
    private final int[] sqlTypes;
    private ValueBinder<T> jdbcValueBinder;
    private ValueExtractor<T> jdbcValueExtractor;
    private JdbcLiteralFormatter<T> jdbcLiteralFormatter;
    
    public SerializableToBlobType() {
        this.dictatedSize = new Size();
        this.jdbcType = BlobJdbcType.DEFAULT;
        this.sqlTypes = new int[] { this.jdbcType.getDdlTypeCode() };
        this.javaType = new SerializableJavaType<T>((Class<T>)Serializable.class);
        this.jdbcValueBinder = this.jdbcType.getBinder(this.javaType);
        this.jdbcValueExtractor = this.jdbcType.getExtractor(this.javaType);
        this.jdbcLiteralFormatter = this.jdbcType.getJdbcLiteralFormatter(this.javaType);
    }
    
    @Override
    public void setParameterValues(final Properties parameters) {
        final ParameterType reader = (ParameterType)parameters.get("ru.elementcraft.commons.__libraries__.org.hibernate.type.ParameterType");
        if (reader != null) {
            final Class<T> returnedClass = (Class<T>)reader.getReturnedClass();
            this.setJavaTypeDescriptor(new SerializableJavaType<T>(returnedClass));
        }
        else {
            final String className = parameters.getProperty("classname");
            if (className == null) {
                throw new MappingException("No class name defined for type: " + SerializableToBlobType.class.getName());
            }
            try {
                final Class<T> classForName = (Class<T>)ReflectHelper.classForName(className);
                this.setJavaTypeDescriptor(new SerializableJavaType<T>(classForName));
            }
            catch (final ClassNotFoundException e) {
                throw new MappingException("Unable to load class from classname parameter", e);
            }
        }
    }
    
    @Override
    public String getName() {
        return this.getClass().getName();
    }
    
    @Override
    public ValueExtractor<T> getJdbcValueExtractor() {
        return this.jdbcValueExtractor;
    }
    
    @Override
    public ValueBinder<T> getJdbcValueBinder() {
        return this.jdbcValueBinder;
    }
    
    @Override
    public JdbcLiteralFormatter<T> getJdbcLiteralFormatter() {
        return this.jdbcLiteralFormatter;
    }
    
    @Override
    public Class<T> getJavaType() {
        return this.getExpressibleJavaType().getJavaTypeClass();
    }
    
    public T fromString(final CharSequence string) {
        return this.javaType.fromString(string);
    }
    
    protected MutabilityPlan<T> getMutabilityPlan() {
        return this.javaType.getMutabilityPlan();
    }
    
    @Override
    public boolean[] toColumnNullness(final Object value, final Mapping mapping) {
        return (value == null) ? ArrayHelper.FALSE : ArrayHelper.TRUE;
    }
    
    @Override
    public String[] getRegistrationKeys() {
        return this.registerUnderJavaType() ? new String[] { this.getName(), this.javaType.getTypeName() } : new String[] { this.getName() };
    }
    
    protected boolean registerUnderJavaType() {
        return false;
    }
    
    protected Size getDictatedSize() {
        return this.dictatedSize;
    }
    
    @Override
    public final JavaType<T> getJavaTypeDescriptor() {
        return this.javaType;
    }
    
    @Deprecated
    public final void setJavaTypeDescriptor(final JavaType<T> javaType) {
        this.javaType = javaType;
        this.jdbcValueBinder = this.getJdbcType().getBinder(javaType);
        this.jdbcValueExtractor = this.getJdbcType().getExtractor(javaType);
        this.jdbcLiteralFormatter = this.getJdbcType().getJdbcLiteralFormatter(javaType);
    }
    
    @Override
    public final JdbcType getJdbcType() {
        return this.jdbcType;
    }
    
    @Override
    public final Class<?> getReturnedClass() {
        return this.javaType.getJavaTypeClass();
    }
    
    @Override
    public final int getColumnSpan(final Mapping mapping) throws MappingException {
        return 1;
    }
    
    @Override
    public final int[] getSqlTypeCodes(final Mapping mapping) throws MappingException {
        return this.sqlTypes;
    }
    
    @Override
    public final boolean isAssociationType() {
        return false;
    }
    
    @Override
    public final boolean isCollectionType() {
        return false;
    }
    
    @Override
    public final boolean isComponentType() {
        return false;
    }
    
    @Override
    public final boolean isEntityType() {
        return false;
    }
    
    @Override
    public final boolean isAnyType() {
        return false;
    }
    
    @Override
    public final boolean isSame(final Object x, final Object y) {
        return this.isEqual(x, y);
    }
    
    @Override
    public final boolean isEqual(final Object x, final Object y, final SessionFactoryImplementor factory) {
        return this.isEqual(x, y);
    }
    
    @Override
    public boolean isEqual(final Object one, final Object another) {
        return this.javaType.areEqual((T)one, (T)another);
    }
    
    @Override
    public final int getHashCode(final Object x) {
        return this.javaType.extractHashCode((T)x);
    }
    
    @Override
    public final int getHashCode(final Object x, final SessionFactoryImplementor factory) {
        return this.getHashCode(x);
    }
    
    @Override
    public final int compare(final Object x, final Object y) {
        return this.javaType.getComparator().compare((T)x, (T)y);
    }
    
    @Override
    public final boolean isDirty(final Object old, final Object current, final SharedSessionContractImplementor session) {
        return this.isDirty(old, current);
    }
    
    @Override
    public final boolean isDirty(final Object old, final Object current, final boolean[] checkable, final SharedSessionContractImplementor session) {
        return checkable[0] && this.isDirty(old, current);
    }
    
    protected final boolean isDirty(final Object old, final Object current) {
        return !this.isSame(old, current);
    }
    
    @Override
    public final boolean isModified(final Object oldHydratedState, final Object currentState, final boolean[] checkable, final SharedSessionContractImplementor session) {
        return this.isDirty(oldHydratedState, currentState);
    }
    
    @Override
    public final void nullSafeSet(final PreparedStatement st, final Object value, final int index, final SharedSessionContractImplementor session) throws SQLException {
        this.nullSafeSet(st, (Serializable)value, index, (WrapperOptions)session);
    }
    
    protected void nullSafeSet(final PreparedStatement st, final T value, final int index, final WrapperOptions options) throws SQLException {
        this.jdbcType.getBinder(this.javaType).bind(st, value, index, options);
    }
    
    @Override
    public final String toLoggableString(final Object value, final SessionFactoryImplementor factory) {
        if (value == LazyPropertyInitializer.UNFETCHED_PROPERTY || !Hibernate.isInitialized(value)) {
            return "<uninitialized>";
        }
        return this.javaType.extractLoggableRepresentation((T)value);
    }
    
    @Override
    public final boolean isMutable() {
        return this.getMutabilityPlan().isMutable();
    }
    
    @Override
    public final Object deepCopy(final Object value, final SessionFactoryImplementor factory) {
        return this.deepCopy((Serializable)value);
    }
    
    protected final T deepCopy(final T value) {
        return this.getMutabilityPlan().deepCopy(value);
    }
    
    @Override
    public final Serializable disassemble(final Object value, final SharedSessionContractImplementor session, final Object owner) throws HibernateException {
        return this.getMutabilityPlan().disassemble((T)value, session);
    }
    
    @Override
    public final Object assemble(final Serializable cached, final SharedSessionContractImplementor session, final Object owner) throws HibernateException {
        return this.getMutabilityPlan().assemble(cached, session);
    }
    
    @Override
    public final void beforeAssemble(final Serializable cached, final SharedSessionContractImplementor session) {
    }
    
    @Override
    public final Object replace(final Object original, final Object target, final SharedSessionContractImplementor session, final Object owner, final Map<Object, Object> copyCache) {
        if (original == null && target == null) {
            return null;
        }
        return this.javaType.getReplacement((T)original, (T)target, session);
    }
    
    @Override
    public Object replace(final Object original, final Object target, final SharedSessionContractImplementor session, final Object owner, final Map<Object, Object> copyCache, final ForeignKeyDirection foreignKeyDirection) {
        return (ForeignKeyDirection.FROM_PARENT == foreignKeyDirection) ? this.javaType.getReplacement((T)original, (T)target, session) : target;
    }
    
    @Override
    public boolean canDoExtraction() {
        return true;
    }
    
    @Override
    public T extract(final CallableStatement statement, final int startIndex, final SharedSessionContractImplementor session) throws SQLException {
        return this.jdbcType.getExtractor(this.javaType).extract(statement, startIndex, session);
    }
    
    @Override
    public T extract(final CallableStatement statement, final String paramName, final SharedSessionContractImplementor session) throws SQLException {
        return this.jdbcType.getExtractor(this.javaType).extract(statement, paramName, session);
    }
    
    @Override
    public final void nullSafeSet(final PreparedStatement st, final Object value, final int index, final boolean[] settable, final SharedSessionContractImplementor session) throws HibernateException, SQLException {
        if (settable[0]) {
            this.nullSafeSet(st, value, index, session);
        }
    }
    
    @Override
    public void nullSafeSet(final CallableStatement st, final T value, final String name, final SharedSessionContractImplementor session) throws SQLException {
        this.nullSafeSet(st, value, name, (WrapperOptions)session);
    }
    
    protected final void nullSafeSet(final CallableStatement st, final Object value, final String name, final WrapperOptions options) throws SQLException {
        this.jdbcType.getBinder(this.javaType).bind(st, (T)value, name, options);
    }
    
    @Override
    public boolean canDoSetting() {
        return true;
    }
}
