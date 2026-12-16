// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java;

import ru.elementcraft.commons.__libraries__.org.hibernate.SharedSessionContract;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.SerializationHelper;
import java.util.Iterator;
import java.util.Collection;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.internal.BinaryStreamImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.BinaryStream;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.spi.BasicValueConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicPluralType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcTypeIndicators;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.ColumnTypeInformation;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import java.lang.reflect.Array;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;

public class ArrayJavaType<T> extends AbstractArrayJavaType<T[], T>
{
    public ArrayJavaType(final BasicType<T> baseDescriptor) {
        this(baseDescriptor.getJavaTypeDescriptor());
    }
    
    public ArrayJavaType(final JavaType<T> baseDescriptor) {
        super((Class<Object>)Array.newInstance(baseDescriptor.getJavaTypeClass(), 0).getClass(), baseDescriptor, (MutabilityPlan<Object>)new ArrayMutabilityPlan((JavaType<Object>)baseDescriptor));
    }
    
    @Override
    public BasicType<?> resolveType(final TypeConfiguration typeConfiguration, final Dialect dialect, final BasicType<T> elementType, final ColumnTypeInformation columnTypeInformation, final JdbcTypeIndicators stdIndicators) {
        if (stdIndicators.isLob()) {
            final Class<?> javaTypeClass = this.getJavaTypeClass();
            if (javaTypeClass == Byte[].class) {
                return typeConfiguration.getBasicTypeRegistry().resolve((JavaType<?>)ByteArrayJavaType.INSTANCE, ByteArrayJavaType.INSTANCE.getRecommendedJdbcType(stdIndicators));
            }
            if (javaTypeClass == Character[].class) {
                return typeConfiguration.getBasicTypeRegistry().resolve((JavaType<?>)CharacterArrayJavaType.INSTANCE, CharacterArrayJavaType.INSTANCE.getRecommendedJdbcType(stdIndicators));
            }
        }
        final Class<?> elementJavaTypeClass = elementType.getJavaTypeDescriptor().getJavaTypeClass();
        if (elementType instanceof BasicPluralType || (elementJavaTypeClass != null && elementJavaTypeClass.isArray() && elementJavaTypeClass != byte[].class)) {
            return null;
        }
        ArrayJavaType<T> arrayJavaType;
        if (this.getElementJavaType() == elementType.getJavaTypeDescriptor()) {
            arrayJavaType = this;
        }
        else {
            arrayJavaType = new ArrayJavaType<T>(elementType.getJavaTypeDescriptor());
            typeConfiguration.getJavaTypeRegistry().addDescriptor(arrayJavaType);
        }
        final BasicValueConverter<T, ?> valueConverter = elementType.getValueConverter();
        return (valueConverter == null) ? this.resolveType(typeConfiguration, dialect, arrayJavaType, elementType, columnTypeInformation, stdIndicators) : this.createTypeUsingConverter(typeConfiguration, dialect, elementType, columnTypeInformation, stdIndicators, valueConverter);
    }
    
    public String extractLoggableRepresentation(final T[] value) {
        if (value == null) {
            return "null";
        }
        final int iMax = value.length - 1;
        if (iMax == -1) {
            return "[]";
        }
        final StringBuilder sb = new StringBuilder();
        sb.append('[');
        int i = 0;
        while (true) {
            sb.append(this.getElementJavaType().extractLoggableRepresentation(value[i]));
            if (i == iMax) {
                break;
            }
            sb.append(", ");
            ++i;
        }
        return sb.append(']').toString();
    }
    
    public boolean areEqual(final T[] one, final T[] another) {
        if (one == null && another == null) {
            return true;
        }
        if (one == null || another == null) {
            return false;
        }
        if (one.length != another.length) {
            return false;
        }
        for (int l = one.length, i = 0; i < l; ++i) {
            if (!this.getElementJavaType().areEqual(one[i], another[i])) {
                return false;
            }
        }
        return true;
    }
    
    public int extractHashCode(final T[] value) {
        if (value == null) {
            return 0;
        }
        int result = 1;
        for (final T element : value) {
            result = 31 * result + ((element == null) ? 0 : this.getElementJavaType().extractHashCode(element));
        }
        return result;
    }
    
    public String toString(final T[] value) {
        if (value == null) {
            return null;
        }
        final StringBuilder sb = new StringBuilder();
        sb.append('{');
        String glue = "";
        for (final T v : value) {
            sb.append(glue);
            if (v == null) {
                sb.append("null");
                glue = ",";
            }
            else {
                sb.append('\"');
                final String valstr = this.getElementJavaType().toString(v);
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
        final String result = sb.toString();
        return result;
    }
    
    @Override
    public T[] fromString(final CharSequence charSequence) {
        if (charSequence == null) {
            return null;
        }
        final ArrayList<String> lst = new ArrayList<String>();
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
                    lst.add(sb.toString());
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
                            lst.add(null);
                        }
                        else {
                            sb = null;
                        }
                    }
                    else if (i + 4 < len && charSequence.charAt(i) == 'n' && charSequence.charAt(i + 1) == 'u' && charSequence.charAt(i + 2) == 'l' && charSequence.charAt(i + 3) == 'l') {
                        lst.add(null);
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
        final T[] result = (T[])Array.newInstance(this.getElementJavaType().getJavaTypeClass(), lst.size());
        for (int j = 0; j < result.length; ++j) {
            if (lst.get(j) != null) {
                result[j] = this.getElementJavaType().fromString(lst.get(j));
            }
        }
        return result;
    }
    
    public <X> X unwrap(final T[] value, final Class<X> type, final WrapperOptions options) {
        if (value == null) {
            return null;
        }
        if (type.isInstance(value)) {
            return (X)(Object)value;
        }
        if (type == byte[].class) {
            return (X)(Object)toBytes(value);
        }
        if (type == BinaryStream.class) {
            return (X)new BinaryStreamImpl(toBytes(value));
        }
        if (type.isArray()) {
            final Class<?> preferredJavaTypeClass = type.getComponentType();
            final Object[] unwrapped = (Object[])Array.newInstance(preferredJavaTypeClass, value.length);
            for (int i = 0; i < value.length; ++i) {
                unwrapped[i] = this.getElementJavaType().unwrap(value[i], preferredJavaTypeClass, options);
            }
            return (X)unwrapped;
        }
        throw this.unknownUnwrap(type);
    }
    
    @Override
    public <X> T[] wrap(X value, final WrapperOptions options) {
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
            final Class<T> componentClass = this.getElementJavaType().getJavaTypeClass();
            final T[] wrapped = (T[])Array.newInstance(componentClass, raw.length);
            if (componentClass.isAssignableFrom(value.getClass().getComponentType())) {
                for (int i = 0; i < raw.length; ++i) {
                    wrapped[i] = (T)raw[i];
                }
            }
            else {
                for (int i = 0; i < raw.length; ++i) {
                    wrapped[i] = this.getElementJavaType().wrap(raw[i], options);
                }
            }
            return wrapped;
        }
        if (value instanceof byte[]) {
            return this.fromBytes((byte[])(Object)value);
        }
        if (value instanceof BinaryStream) {
            return this.fromBytes(((BinaryStream)value).getBytes());
        }
        if (this.getElementJavaType().isInstance(value)) {
            final T[] wrapped2 = (T[])Array.newInstance(this.getElementJavaType().getJavaTypeClass(), 1);
            wrapped2[0] = (T)value;
            return wrapped2;
        }
        if (value instanceof Collection) {
            final Collection<?> collection = (Collection<?>)value;
            final T[] wrapped3 = (T[])Array.newInstance(this.getElementJavaType().getJavaTypeClass(), collection.size());
            int j = 0;
            for (final Object e : collection) {
                wrapped3[j++] = this.getElementJavaType().wrap(e, options);
            }
            return wrapped3;
        }
        throw this.unknownWrap(value.getClass());
    }
    
    private static <T> byte[] toBytes(final T[] value) {
        if (value.getClass().getComponentType().isEnum()) {
            final byte[] array = new byte[value.length];
            for (int i = 0; i < value.length; ++i) {
                array[i] = (byte)((value[i] == null) ? -1 : ((byte)((Enum)value[i]).ordinal()));
            }
            return array;
        }
        return SerializationHelper.serialize(value);
    }
    
    private T[] fromBytes(final byte[] value) {
        final Class<T> elementClass = this.getElementJavaType().getJavaTypeClass();
        final byte[] bytes = value;
        if (elementClass.isEnum()) {
            final Object[] array = (Object[])Array.newInstance(elementClass, bytes.length);
            for (int i = 0; i < bytes.length; ++i) {
                array[i] = ((bytes[i] == -1) ? null : elementClass.getEnumConstants()[bytes[i]]);
            }
            return (T[])array;
        }
        return (T[])SerializationHelper.deserialize(value);
    }
    
    private static class ArrayMutabilityPlan<T> implements MutabilityPlan<T[]>
    {
        private final Class<T> componentClass;
        private final MutabilityPlan<T> componentPlan;
        
        public ArrayMutabilityPlan(final JavaType<T> baseDescriptor) {
            this.componentClass = baseDescriptor.getJavaTypeClass();
            this.componentPlan = baseDescriptor.getMutabilityPlan();
        }
        
        @Override
        public boolean isMutable() {
            return true;
        }
        
        @Override
        public T[] deepCopy(final T[] value) {
            if (value == null) {
                return null;
            }
            final T[] copy = (T[])Array.newInstance(this.componentClass, value.length);
            for (int i = 0; i < value.length; ++i) {
                copy[i] = this.componentPlan.deepCopy(value[i]);
            }
            return copy;
        }
        
        @Override
        public Serializable disassemble(final T[] value, final SharedSessionContract session) {
            return this.deepCopy(value);
        }
        
        @Override
        public T[] assemble(final Serializable cached, final SharedSessionContract session) {
            return (T[])this.deepCopy((Object[])(Object)cached);
        }
    }
}
