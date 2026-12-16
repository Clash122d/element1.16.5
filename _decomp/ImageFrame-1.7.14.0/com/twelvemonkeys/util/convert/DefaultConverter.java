// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.util.convert;

import java.lang.reflect.Array;
import com.twelvemonkeys.lang.StringUtil;
import java.lang.reflect.InvocationTargetException;
import com.twelvemonkeys.lang.BeanUtil;

public final class DefaultConverter implements PropertyConverter
{
    @Override
    public Object toObject(final String s, final Class clazz, final String s2) throws ConversionException {
        if (s == null) {
            return null;
        }
        if (clazz == null) {
            throw new MissingTypeException();
        }
        if (clazz.isArray()) {
            return this.toArray(s, clazz, s2);
        }
        final Class<?> unBoxType = this.unBoxType(clazz);
        try {
            Object o = BeanUtil.createInstance(unBoxType, s);
            if (o == null) {
                o = BeanUtil.invokeStaticMethod(unBoxType, "valueOf", s);
                if (o == null) {
                    throw new ConversionException(String.format("Could not convert String to %1$s: No constructor %1$s(String) or static %1$s.valueOf(String) method found!", unBoxType.getName()));
                }
            }
            return o;
        }
        catch (final InvocationTargetException ex) {
            throw new ConversionException(ex.getTargetException());
        }
        catch (final ConversionException ex2) {
            throw ex2;
        }
        catch (final RuntimeException ex3) {
            throw new ConversionException(ex3);
        }
    }
    
    private Object toArray(final String s, final Class clazz, final String s2) {
        final String[] stringArray = StringUtil.toStringArray(s, (s2 != null) ? s2 : ", \t\n\r\f");
        final Class componentType = clazz.getComponentType();
        if (componentType == String.class) {
            return stringArray;
        }
        final Object instance = Array.newInstance(componentType, stringArray.length);
        try {
            for (int i = 0; i < stringArray.length; ++i) {
                Array.set(instance, i, Converter.getInstance().toObject(stringArray[i], componentType));
            }
        }
        catch (final ConversionException ex) {
            if (s2 != null) {
                throw new ConversionException(String.format("%s for string \"%s\" with format \"%s\"", ex.getMessage(), s, s2), ex);
            }
            throw new ConversionException(String.format("%s for string \"%s\"", ex.getMessage(), s), ex);
        }
        return instance;
    }
    
    @Override
    public String toString(final Object o, final String s) throws ConversionException {
        try {
            return (o == null) ? null : (o.getClass().isArray() ? this.arrayToString(this.toObjectArray(o), s) : o.toString());
        }
        catch (final RuntimeException ex) {
            throw new ConversionException(ex);
        }
    }
    
    private String arrayToString(final Object[] array, final String s) {
        return (s == null) ? StringUtil.toCSVString(array) : StringUtil.toCSVString(array, s);
    }
    
    private Object[] toObjectArray(final Object o) {
        final Class<?> componentType = o.getClass().getComponentType();
        Object[] array;
        if (componentType.isPrimitive()) {
            if (Integer.TYPE == componentType) {
                array = new Integer[Array.getLength(o)];
                for (int i = 0; i < array.length; ++i) {
                    Array.set(array, i, Array.get(o, i));
                }
            }
            else if (Short.TYPE == componentType) {
                array = new Short[Array.getLength(o)];
                for (int j = 0; j < array.length; ++j) {
                    Array.set(array, j, Array.get(o, j));
                }
            }
            else if (Long.TYPE == componentType) {
                array = new Long[Array.getLength(o)];
                for (int k = 0; k < array.length; ++k) {
                    Array.set(array, k, Array.get(o, k));
                }
            }
            else if (Float.TYPE == componentType) {
                array = new Float[Array.getLength(o)];
                for (int l = 0; l < array.length; ++l) {
                    Array.set(array, l, Array.get(o, l));
                }
            }
            else if (Double.TYPE == componentType) {
                array = new Double[Array.getLength(o)];
                for (int n = 0; n < array.length; ++n) {
                    Array.set(array, n, Array.get(o, n));
                }
            }
            else if (Boolean.TYPE == componentType) {
                array = new Boolean[Array.getLength(o)];
                for (int n2 = 0; n2 < array.length; ++n2) {
                    Array.set(array, n2, Array.get(o, n2));
                }
            }
            else if (Byte.TYPE == componentType) {
                array = new Byte[Array.getLength(o)];
                for (int n3 = 0; n3 < array.length; ++n3) {
                    Array.set(array, n3, Array.get(o, n3));
                }
            }
            else {
                if (Character.TYPE != componentType) {
                    throw new IllegalArgumentException("Unknown type " + componentType);
                }
                array = new Character[Array.getLength(o)];
                for (int n4 = 0; n4 < array.length; ++n4) {
                    Array.set(array, n4, Array.get(o, n4));
                }
            }
        }
        else {
            array = (Object[])o;
        }
        return array;
    }
    
    private Class<?> unBoxType(final Class<?> obj) {
        if (!obj.isPrimitive()) {
            return obj;
        }
        if (obj == Boolean.TYPE) {
            return Boolean.class;
        }
        if (obj == Byte.TYPE) {
            return Byte.class;
        }
        if (obj == Character.TYPE) {
            return Character.class;
        }
        if (obj == Short.TYPE) {
            return Short.class;
        }
        if (obj == Integer.TYPE) {
            return Integer.class;
        }
        if (obj == Float.TYPE) {
            return Float.class;
        }
        if (obj == Long.TYPE) {
            return Long.class;
        }
        if (obj == Double.TYPE) {
            return Double.class;
        }
        throw new IllegalArgumentException("Unknown type: " + obj);
    }
}
