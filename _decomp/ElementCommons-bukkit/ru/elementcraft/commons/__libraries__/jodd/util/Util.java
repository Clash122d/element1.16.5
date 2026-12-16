// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.util;

import java.util.Objects;
import java.lang.reflect.Array;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.Map;
import java.util.Collection;

public class Util
{
    public static String toString(final Object value) {
        if (value == null) {
            return null;
        }
        return value.toString();
    }
    
    public static int length(final Object obj) {
        if (obj == null) {
            return 0;
        }
        if (obj instanceof CharSequence) {
            return ((CharSequence)obj).length();
        }
        if (obj instanceof Collection) {
            return ((Collection)obj).size();
        }
        if (obj instanceof Map) {
            return ((Map)obj).size();
        }
        if (obj instanceof Iterator) {
            final Iterator iter = (Iterator)obj;
            int count = 0;
            while (iter.hasNext()) {
                ++count;
                iter.next();
            }
            return count;
        }
        if (obj instanceof Enumeration) {
            final Enumeration enumeration = (Enumeration)obj;
            int count = 0;
            while (enumeration.hasMoreElements()) {
                ++count;
                enumeration.nextElement();
            }
            return count;
        }
        if (obj.getClass().isArray()) {
            return Array.getLength(obj);
        }
        return -1;
    }
    
    public static boolean containsElement(final Object obj, final Object element) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof String) {
            return element != null && ((String)obj).contains(element.toString());
        }
        if (obj instanceof Collection) {
            return ((Collection)obj).contains(element);
        }
        if (obj instanceof Map) {
            return ((Map)obj).values().contains(element);
        }
        if (obj instanceof Iterator) {
            final Iterator iter = (Iterator)obj;
            while (iter.hasNext()) {
                final Object o = iter.next();
                if (Objects.equals(o, element)) {
                    return true;
                }
            }
            return false;
        }
        if (obj instanceof Enumeration) {
            final Enumeration enumeration = (Enumeration)obj;
            while (enumeration.hasMoreElements()) {
                final Object o = enumeration.nextElement();
                if (Objects.equals(o, element)) {
                    return true;
                }
            }
            return false;
        }
        if (obj.getClass().isArray()) {
            for (int len = Array.getLength(obj), i = 0; i < len; ++i) {
                final Object o2 = Array.get(obj, i);
                if (Objects.equals(o2, element)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    public static String toPrettyString(final Object value) {
        if (value == null) {
            return "null";
        }
        final Class<?> type = value.getClass();
        if (type.isArray()) {
            final Class componentType = type.getComponentType();
            if (componentType.isPrimitive()) {
                final StringBuilder sb = new StringBuilder();
                sb.append('[');
                if (componentType == Integer.TYPE) {
                    sb.append(ArraysUtil.toString((int[])value));
                }
                else if (componentType == Long.TYPE) {
                    sb.append(ArraysUtil.toString((long[])value));
                }
                else if (componentType == Double.TYPE) {
                    sb.append(ArraysUtil.toString((double[])value));
                }
                else if (componentType == Float.TYPE) {
                    sb.append(ArraysUtil.toString((float[])value));
                }
                else if (componentType == Boolean.TYPE) {
                    sb.append(ArraysUtil.toString((boolean[])value));
                }
                else if (componentType == Short.TYPE) {
                    sb.append(ArraysUtil.toString((short[])value));
                }
                else {
                    if (componentType != Byte.TYPE) {
                        throw new IllegalArgumentException();
                    }
                    sb.append(ArraysUtil.toString((byte[])value));
                }
                sb.append(']');
                return sb.toString();
            }
            final StringBuilder sb = new StringBuilder();
            sb.append('[');
            final Object[] array = (Object[])value;
            for (int i = 0; i < array.length; ++i) {
                if (i > 0) {
                    sb.append(',');
                }
                sb.append(toPrettyString(array[i]));
            }
            sb.append(']');
            return sb.toString();
        }
        else {
            if (value instanceof Iterable) {
                final Iterable iterable = (Iterable)value;
                final StringBuilder sb = new StringBuilder();
                sb.append('{');
                int j = 0;
                for (final Object o : iterable) {
                    if (j > 0) {
                        sb.append(',');
                    }
                    sb.append(toPrettyString(o));
                    ++j;
                }
                sb.append('}');
                return sb.toString();
            }
            return value.toString();
        }
    }
}
