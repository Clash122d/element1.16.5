// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java;

import ru.elementcraft.commons.__libraries__.org.hibernate.SharedSessionContract;
import java.util.Iterator;
import java.util.Collection;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.internal.BinaryStreamImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.BinaryStream;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.SerializationHelper;
import java.lang.reflect.Array;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;

public class DoublePrimitiveArrayJavaType extends AbstractArrayJavaType<double[], Double>
{
    public static final DoublePrimitiveArrayJavaType INSTANCE;
    
    private DoublePrimitiveArrayJavaType() {
        this(DoubleJavaType.INSTANCE);
    }
    
    protected DoublePrimitiveArrayJavaType(final JavaType<Double> baseDescriptor) {
        super(double[].class, baseDescriptor, new ArrayMutabilityPlan());
    }
    
    public String extractLoggableRepresentation(final double[] value) {
        return (value == null) ? super.extractLoggableRepresentation(null) : Arrays.toString(value);
    }
    
    public boolean areEqual(final double[] one, final double[] another) {
        return Arrays.equals(one, another);
    }
    
    public int extractHashCode(final double[] value) {
        return Arrays.hashCode(value);
    }
    
    public String toString(final double[] value) {
        if (value == null) {
            return null;
        }
        final StringBuilder sb = new StringBuilder();
        sb.append('{');
        sb.append(value[0]);
        for (int i = 1; i < value.length; ++i) {
            sb.append(value[i]);
            sb.append(',');
        }
        sb.append('}');
        return sb.toString();
    }
    
    @Override
    public double[] fromString(final CharSequence charSequence) {
        if (charSequence == null) {
            return null;
        }
        final List<Double> list = new ArrayList<Double>();
        final char lastChar = charSequence.charAt(charSequence.length() - 1);
        final char firstChar = charSequence.charAt(0);
        if (firstChar != '{' || lastChar != '}') {
            throw new IllegalArgumentException("Cannot parse given string into array of strings. First and last character must be { and }");
        }
        int i;
        for (int len = charSequence.length(), elementStart = i = 1; i < len; ++i) {
            final char c = charSequence.charAt(i);
            if (c == ',') {
                list.add(Double.parseDouble(charSequence.subSequence(elementStart, i).toString()));
                elementStart = i + 1;
            }
        }
        final double[] result = new double[list.size()];
        for (int j = 0; j < result.length; ++j) {
            result[j] = list.get(j);
        }
        return result;
    }
    
    public <X> X unwrap(final double[] value, final Class<X> type, final WrapperOptions options) {
        if (value == null) {
            return null;
        }
        if (type.isInstance(value)) {
            return (X)(Object)value;
        }
        if (Object[].class.isAssignableFrom(type)) {
            final Class<?> preferredJavaTypeClass = type.getComponentType();
            final Object[] unwrapped = (Object[])Array.newInstance(preferredJavaTypeClass, value.length);
            for (int i = 0; i < value.length; ++i) {
                unwrapped[i] = ((AbstractArrayJavaType<T, Double>)this).getElementJavaType().unwrap(value[i], preferredJavaTypeClass, options);
            }
            return (X)unwrapped;
        }
        if (type == byte[].class) {
            return (X)(Object)SerializationHelper.serialize(value);
        }
        if (type == BinaryStream.class) {
            return (X)new BinaryStreamImpl(SerializationHelper.serialize(value));
        }
        if (type.isArray()) {
            final Class<?> preferredJavaTypeClass = type.getComponentType();
            final Object unwrapped2 = Array.newInstance(preferredJavaTypeClass, value.length);
            for (int i = 0; i < value.length; ++i) {
                Array.set(unwrapped2, i, ((AbstractArrayJavaType<T, Double>)this).getElementJavaType().unwrap(value[i], preferredJavaTypeClass, options));
            }
            return (X)unwrapped2;
        }
        throw this.unknownUnwrap(type);
    }
    
    @Override
    public <X> double[] wrap(X value, final WrapperOptions options) {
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
        if (value instanceof double[]) {
            return (double[])(Object)value;
        }
        if (value instanceof byte[]) {
            return (double[])SerializationHelper.deserialize((byte[])(Object)value);
        }
        if (value instanceof BinaryStream) {
            return (double[])SerializationHelper.deserialize(((BinaryStream)value).getBytes());
        }
        if (value.getClass().isArray()) {
            final double[] wrapped = new double[Array.getLength(value)];
            for (int i = 0; i < wrapped.length; ++i) {
                wrapped[i] = ((AbstractArrayJavaType<T, Double>)this).getElementJavaType().wrap(Array.get(value, i), options);
            }
            return wrapped;
        }
        if (value instanceof Double) {
            return new double[] { (double)value };
        }
        if (value instanceof Collection) {
            final Collection<?> collection = (Collection<?>)value;
            final double[] wrapped2 = new double[collection.size()];
            int j = 0;
            for (final Object e : collection) {
                wrapped2[j++] = ((AbstractArrayJavaType<T, Double>)this).getElementJavaType().wrap(e, options);
            }
            return wrapped2;
        }
        throw this.unknownWrap(value.getClass());
    }
    
    static {
        INSTANCE = new DoublePrimitiveArrayJavaType();
    }
    
    private static class ArrayMutabilityPlan implements MutabilityPlan<double[]>
    {
        @Override
        public boolean isMutable() {
            return true;
        }
        
        @Override
        public double[] deepCopy(final double[] value) {
            return (double[])((value == null) ? null : ((double[])value.clone()));
        }
        
        @Override
        public Serializable disassemble(final double[] value, final SharedSessionContract session) {
            return this.deepCopy(value);
        }
        
        @Override
        public double[] assemble(final Serializable cached, final SharedSessionContract session) {
            return this.deepCopy((double[])(Object)cached);
        }
    }
}
