// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.SharedSessionContract;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.CollectionClassification;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.internal.BinaryStreamImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.BinaryStream;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.SerializationHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import java.util.ArrayList;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.ConvertedBasicCollectionType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.spi.BasicValueConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.internal.CollectionConverter;
import java.lang.reflect.Array;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicCollectionType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicPluralType;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.ColumnTypeInformation;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcTypeIndicators;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.MutabilityPlan;
import java.lang.reflect.Type;
import java.lang.reflect.ParameterizedType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.CollectionSemantics;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.BasicPluralJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.AbstractJavaType;
import java.util.Collection;

@Incubating
public class BasicCollectionJavaType<C extends Collection<E>, E> extends AbstractJavaType<C> implements BasicPluralJavaType<E>
{
    private final CollectionSemantics<C, E> semantics;
    private final JavaType<E> componentJavaType;
    
    public BasicCollectionJavaType(final ParameterizedType type, final JavaType<E> componentJavaType, final CollectionSemantics<C, E> semantics) {
        super(type, new CollectionMutabilityPlan(componentJavaType, semantics));
        this.semantics = semantics;
        this.componentJavaType = componentJavaType;
    }
    
    @Override
    public JavaType<E> getElementJavaType() {
        return this.componentJavaType;
    }
    
    @Override
    public JdbcType getRecommendedJdbcType(final JdbcTypeIndicators indicators) {
        if (this.componentJavaType instanceof UnknownBasicJavaType) {
            throw new MappingException("Basic collection has element type '" + this.componentJavaType.getTypeName() + "' which is not a known basic type (attribute is not annotated '@ElementCollection', '@OneToMany', or '@ManyToMany')");
        }
        return indicators.getTypeConfiguration().getJdbcTypeRegistry().resolveTypeConstructorDescriptor(indicators.getPreferredSqlTypeCodeForArray(), indicators.getTypeConfiguration().getBasicTypeRegistry().resolve(this.componentJavaType, this.componentJavaType.getRecommendedJdbcType(indicators)), ColumnTypeInformation.EMPTY);
    }
    
    public CollectionSemantics<C, E> getSemantics() {
        return this.semantics;
    }
    
    @Override
    public boolean isWider(final JavaType<?> javaType) {
        return this == javaType || this.componentJavaType == javaType;
    }
    
    @Override
    public BasicType<?> resolveType(final TypeConfiguration typeConfiguration, final Dialect dialect, final BasicType<E> elementType, final ColumnTypeInformation columnTypeInformation, final JdbcTypeIndicators stdIndicators) {
        final JavaType<E> elementJavaType = elementType.getJavaTypeDescriptor();
        final Class<?> elementJavaTypeClass = elementJavaType.getJavaTypeClass();
        if (elementType instanceof BasicPluralType || (elementJavaTypeClass != null && elementJavaTypeClass.isArray())) {
            return null;
        }
        BasicCollectionJavaType<C, E> collectionJavaType;
        if (this.componentJavaType == elementJavaType) {
            collectionJavaType = this;
        }
        else {
            collectionJavaType = new BasicCollectionJavaType<C, E>((ParameterizedType)this.getJavaType(), elementJavaType, this.semantics);
            typeConfiguration.getJavaTypeRegistry().addDescriptor(collectionJavaType);
        }
        final BasicValueConverter<E, ?> valueConverter = elementType.getValueConverter();
        final int arrayTypeCode = stdIndicators.getPreferredSqlTypeCodeForArray();
        final JdbcType arrayJdbcType = typeConfiguration.getJdbcTypeRegistry().resolveTypeConstructorDescriptor(arrayTypeCode, elementType, columnTypeInformation);
        if (valueConverter == null) {
            return typeConfiguration.getBasicTypeRegistry().resolve((JavaType<?>)collectionJavaType, arrayJdbcType, () -> new BasicCollectionType(elementType, arrayJdbcType, collectionJavaType));
        }
        final Class<?> arrayClass = Array.newInstance(valueConverter.getRelationalJavaType().getJavaTypeClass(), 0).getClass();
        final JavaType<Object> relationalJavaType = typeConfiguration.getJavaTypeRegistry().resolveDescriptor(arrayClass);
        return new ConvertedBasicCollectionType<Object, Object>(elementType, arrayJdbcType, collectionJavaType, new CollectionConverter<Object, Object>((BasicValueConverter<Object, Object>)valueConverter, collectionJavaType, relationalJavaType));
    }
    
    @Override
    public String extractLoggableRepresentation(final C value) {
        if (value == null) {
            return "null";
        }
        final Iterator<E> iterator = value.iterator();
        if (!iterator.hasNext()) {
            return "[]";
        }
        final StringBuilder sb = new StringBuilder();
        sb.append('[');
        while (true) {
            final E element = iterator.next();
            sb.append(this.componentJavaType.extractLoggableRepresentation(element));
            if (!iterator.hasNext()) {
                break;
            }
            sb.append(", ");
        }
        return sb.append(']').toString();
    }
    
    @Override
    public boolean areEqual(final C one, final C another) {
        if (one == null && another == null) {
            return true;
        }
        if (one == null || another == null) {
            return false;
        }
        if (one.size() != another.size()) {
            return false;
        }
        switch (this.semantics.getCollectionClassification()) {
            case ARRAY:
            case LIST:
            case ORDERED_SET:
            case SORTED_SET: {
                final Iterator<E> iterator1 = one.iterator();
                final Iterator<E> iterator2 = another.iterator();
                while (iterator1.hasNext()) {
                    if (!this.componentJavaType.areEqual(iterator1.next(), iterator2.next())) {
                        return false;
                    }
                }
                break;
            }
        }
    Label_0143:
        for (final E e1 : one) {
            for (final E e2 : another) {
                if (this.componentJavaType.areEqual(e1, e2)) {
                    continue Label_0143;
                }
            }
            return false;
        }
        return true;
    }
    
    @Override
    public int extractHashCode(final C value) {
        int result = 0;
        if (value != null && !value.isEmpty()) {
            for (final E element : value) {
                if (element != null) {
                    result += this.componentJavaType.extractHashCode(element);
                }
            }
        }
        return result;
    }
    
    @Override
    public String toString(final C value) {
        if (value == null) {
            return null;
        }
        final StringBuilder sb = new StringBuilder();
        sb.append('{');
        String glue = "";
        for (final E v : value) {
            sb.append(glue);
            if (v == null) {
                sb.append("null");
                glue = ",";
            }
            else {
                sb.append('\"');
                final String valstr = this.componentJavaType.toString(v);
                for (int i = 0, len = valstr.length(); i < len; ++i) {
                    final char c = valstr.charAt(i);
                    if (c == '\\' || c == '\"') {
                        sb.append('\\');
                    }
                    sb.append(c);
                }
                sb.append('\"');
                glue = ",";
            }
        }
        sb.append('}');
        return sb.toString();
    }
    
    @Override
    public C fromString(final CharSequence charSequence) {
        if (charSequence == null) {
            return null;
        }
        final ArrayList<String> list = new ArrayList<String>();
        StringBuilder sb = null;
        final char lastChar = charSequence.charAt(charSequence.length() - 1);
        final char firstChar = charSequence.charAt(0);
        if (firstChar != '{' || lastChar != '}') {
            throw new IllegalArgumentException("Cannot parse given string into array of strings. First and last character must be { and }");
        }
        final int len = charSequence.length();
        boolean inquote = false;
        for (int i = 1; i < len; ++i) {
            char c = charSequence.charAt(i);
            if (c == '\"') {
                if (inquote) {
                    list.add(sb.toString());
                }
                else {
                    sb = new StringBuilder();
                }
                inquote = !inquote;
            }
            else if (!inquote) {
                if (!Character.isWhitespace(c)) {
                    if (c == ',') {
                        if (sb == null) {
                            list.add(null);
                        }
                        else {
                            sb = null;
                        }
                    }
                    else if (i + 4 < len && charSequence.charAt(i) == 'n' && charSequence.charAt(i + 1) == 'u' && charSequence.charAt(i + 2) == 'l' && charSequence.charAt(i + 3) == 'l') {
                        list.add(null);
                        i += 4;
                    }
                    else {
                        if (i + 1 == len) {
                            break;
                        }
                        throw new IllegalArgumentException("Cannot parse given string into array of strings. Outside of quote, but neither whitespace, comma, array end, nor null found.");
                    }
                }
            }
            else {
                if (c == '\\' && i + 2 < len && (charSequence.charAt(i + 1) == '\\' || charSequence.charAt(i + 1) == '\"')) {
                    c = charSequence.charAt(++i);
                }
                sb.append(c);
            }
        }
        final C result = this.semantics.instantiateRaw(list.size(), null);
        for (int j = 0; j < list.size(); ++j) {
            if (list.get(j) != null) {
                result.add(this.componentJavaType.fromString(list.get(j)));
            }
        }
        return result;
    }
    
    @Override
    public <X> X unwrap(final C value, final Class<X> type, final WrapperOptions options) {
        if (value == null) {
            return null;
        }
        if (type.isInstance(value)) {
            return (X)value;
        }
        if (type == byte[].class) {
            return (X)(Object)SerializationHelper.serialize(this.asArrayList(value));
        }
        if (type == BinaryStream.class) {
            return (X)new BinaryStreamImpl(SerializationHelper.serialize(this.asArrayList(value)));
        }
        if (Object[].class.isAssignableFrom(type)) {
            final Class<?> preferredJavaTypeClass = type.getComponentType();
            final Object[] unwrapped = (Object[])Array.newInstance(preferredJavaTypeClass, value.size());
            int i = 0;
            for (final E element : value) {
                unwrapped[i] = this.componentJavaType.unwrap(element, preferredJavaTypeClass, options);
                ++i;
            }
            return (X)unwrapped;
        }
        if (type.isArray()) {
            final Class<?> preferredJavaTypeClass = type.getComponentType();
            final X unwrapped2 = (X)Array.newInstance(preferredJavaTypeClass, value.size());
            int i = 0;
            for (final E element : value) {
                Array.set(unwrapped2, i, this.componentJavaType.unwrap(element, preferredJavaTypeClass, options));
                ++i;
            }
            return unwrapped2;
        }
        throw this.unknownUnwrap(type);
    }
    
    @Override
    public <X> C wrap(X value, final WrapperOptions options) {
        if (value == null) {
            return null;
        }
        if (value instanceof java.sql.Array) {
            try {
                value = (X)((java.sql.Array)value).getArray();
            }
            catch (final SQLException ex) {
                throw new HibernateException(ex);
            }
        }
        if (value instanceof Object[]) {
            final Object[] raw = (Object)value;
            final C wrapped = this.semantics.instantiateRaw(raw.length, null);
            if (this.componentJavaType.getJavaTypeClass().isAssignableFrom(value.getClass().getComponentType())) {
                for (final Object o : raw) {
                    wrapped.add((E)o);
                }
            }
            else {
                for (final Object o : raw) {
                    wrapped.add(this.componentJavaType.wrap(o, options));
                }
            }
            return wrapped;
        }
        if (value instanceof byte[]) {
            return this.fromCollection((Collection<E>)SerializationHelper.deserialize((byte[])(Object)value));
        }
        if (value instanceof BinaryStream) {
            return this.fromCollection((Collection<E>)SerializationHelper.deserialize(((BinaryStream)value).getBytes()));
        }
        if (value instanceof Collection) {
            return this.fromCollection((Collection<E>)value);
        }
        if (value.getClass().isArray()) {
            final int length = Array.getLength(value);
            final C wrapped = this.semantics.instantiateRaw(length, null);
            for (int i = 0; i < length; ++i) {
                wrapped.add(this.componentJavaType.wrap(Array.get(value, i), options));
            }
            return wrapped;
        }
        if (this.getElementJavaType().isInstance(value)) {
            final C wrapped2 = this.semantics.instantiateRaw(1, null);
            wrapped2.add((E)value);
            return wrapped2;
        }
        throw this.unknownWrap(value.getClass());
    }
    
    private ArrayList<E> asArrayList(final C value) {
        if (value instanceof ArrayList) {
            return (ArrayList)value;
        }
        return new ArrayList<E>((Collection<? extends E>)value);
    }
    
    private C fromCollection(final Collection<E> value) {
        switch (this.semantics.getCollectionClassification()) {
            case SET: {
                return (C)new Collection((Collection<? extends E>)value);
            }
            case LIST:
            case BAG: {
                if (value instanceof ArrayList) {
                    return (C)value;
                }
                break;
            }
        }
        final C collection = this.semantics.instantiateRaw(value.size(), null);
        collection.addAll((Collection<? extends E>)value);
        return collection;
    }
    
    private static class CollectionMutabilityPlan<C extends Collection<E>, E> implements MutabilityPlan<C>
    {
        private final CollectionSemantics<C, E> semantics;
        private final MutabilityPlan<E> componentPlan;
        
        public CollectionMutabilityPlan(final JavaType<E> baseDescriptor, final CollectionSemantics<C, E> semantics) {
            this.semantics = semantics;
            this.componentPlan = baseDescriptor.getMutabilityPlan();
        }
        
        @Override
        public boolean isMutable() {
            return true;
        }
        
        @Override
        public C deepCopy(final C value) {
            if (value == null) {
                return null;
            }
            C copy;
            if (this.semantics.getCollectionClassification() == CollectionClassification.SET) {
                copy = (C)CollectionHelper.linkedSetOfSize(value.size());
            }
            else {
                copy = this.semantics.instantiateRaw(value.size(), null);
            }
            for (final E element : value) {
                copy.add(this.componentPlan.deepCopy(element));
            }
            return copy;
        }
        
        @Override
        public Serializable disassemble(final C value, final SharedSessionContract session) {
            return this.deepCopy((Serializable)value);
        }
        
        @Override
        public C assemble(final Serializable cached, final SharedSessionContract session) {
            return this.deepCopy((C)cached);
        }
    }
}
