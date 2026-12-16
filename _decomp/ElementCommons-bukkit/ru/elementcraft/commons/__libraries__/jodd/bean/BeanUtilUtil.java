// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.bean;

import ru.elementcraft.commons.__libraries__.jodd.introspector.Getter;
import ru.elementcraft.commons.__libraries__.jodd.bean.exception.InvalidPropertyBeanException;
import java.util.List;
import ru.elementcraft.commons.__libraries__.jodd.bean.exception.PropertyNotFoundBeanException;
import ru.elementcraft.commons.__libraries__.jodd.bean.exception.ForcedBeanException;
import java.lang.reflect.Array;
import ru.elementcraft.commons.__libraries__.jodd.introspector.MapperFunction;
import ru.elementcraft.commons.__libraries__.jodd.bean.exception.InvokePropertyBeanException;
import ru.elementcraft.commons.__libraries__.jodd.util.ClassUtil;
import ru.elementcraft.commons.__libraries__.jodd.introspector.Setter;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.jodd.typeconverter.TypeConverterManager;
import ru.elementcraft.commons.__libraries__.jodd.introspector.ClassIntrospector;

abstract class BeanUtilUtil implements BeanUtil
{
    protected boolean isDeclared;
    protected boolean isForced;
    protected boolean isSilent;
    protected ClassIntrospector introspector;
    protected TypeConverterManager typeConverterManager;
    
    BeanUtilUtil() {
        this.isDeclared = false;
        this.isForced = false;
        this.isSilent = false;
        this.introspector = ClassIntrospector.get();
        this.typeConverterManager = TypeConverterManager.get();
    }
    
    public void setIntrospector(final ClassIntrospector introspector) {
        this.introspector = introspector;
    }
    
    public void setTypeConverterManager(final TypeConverterManager typeConverterManager) {
        this.typeConverterManager = typeConverterManager;
    }
    
    protected Object convertType(final Object value, final Class type) {
        return this.typeConverterManager.convertType(value, (Class<Object>)type);
    }
    
    protected Object convertToCollection(final Object value, final Class destinationType, final Class componentType) {
        return this.typeConverterManager.convertToCollection(value, destinationType, (Class<Object>)componentType);
    }
    
    protected Object invokeSetter(final Setter setter, final BeanProperty bp, Object value) {
        try {
            final MapperFunction setterMapperFunction = setter.getMapperFunction();
            if (setterMapperFunction != null) {
                value = setterMapperFunction.apply(value);
            }
            final Class type = setter.getSetterRawType();
            if (ClassUtil.isTypeOf(type, Collection.class)) {
                final Class componentType = setter.getSetterRawComponentType();
                value = this.convertToCollection(value, type, componentType);
            }
            else {
                value = this.convertType(value, type);
            }
            setter.invokeSetter(bp.bean, value);
        }
        catch (final Exception ex) {
            if (this.isSilent) {
                return null;
            }
            throw new InvokePropertyBeanException("Invoking setter method failed.", bp, ex);
        }
        return value;
    }
    
    protected Object arrayForcedGet(final BeanProperty bp, Object array, final int index) {
        final Class componentType = array.getClass().getComponentType();
        if (!bp.last) {
            array = this.ensureArraySize(bp, array, componentType, index);
        }
        Object value = Array.get(array, index);
        if (value == null) {
            try {
                value = ClassUtil.newInstance((Class<Object>)componentType);
            }
            catch (final Exception ex) {
                if (this.isSilent) {
                    return null;
                }
                throw new ForcedBeanException("Invalid array element: " + bp.name + '[' + index + "].", bp, ex);
            }
            Array.set(array, index, value);
        }
        return value;
    }
    
    protected void arrayForcedSet(final BeanProperty bp, Object array, final int index, Object value) {
        final Class componentType = array.getClass().getComponentType();
        array = this.ensureArraySize(bp, array, componentType, index);
        value = this.convertType(value, componentType);
        Array.set(array, index, value);
    }
    
    protected Object ensureArraySize(final BeanProperty bp, Object array, final Class componentType, final int index) {
        final int len = Array.getLength(array);
        if (index >= len) {
            Object newArray = Array.newInstance(componentType, index + 1);
            System.arraycopy(array, 0, newArray, 0, len);
            final Setter setter = bp.getSetter(true);
            if (setter == null) {
                throw new PropertyNotFoundBeanException("Setter or field '" + bp.name + "' not found.", bp);
            }
            newArray = (array = this.invokeSetter(setter, bp, newArray));
        }
        return array;
    }
    
    protected void ensureListSize(final List list, final int size) {
        for (int len = list.size(); size >= len; ++len) {
            list.add(null);
        }
    }
    
    protected int indexOfDot(final String name) {
        int ndx = 0;
        final int len = name.length();
        boolean insideBracket = false;
        while (ndx < len) {
            final char c = name.charAt(ndx);
            if (insideBracket) {
                if (c == ']') {
                    insideBracket = false;
                }
            }
            else {
                if (c == '.') {
                    return ndx;
                }
                if (c == '[') {
                    insideBracket = true;
                }
            }
            ++ndx;
        }
        return -1;
    }
    
    protected String extractIndex(final BeanProperty bp) {
        bp.index = null;
        final String name = bp.name;
        final int lastNdx = name.length() - 1;
        if (lastNdx < 0) {
            return null;
        }
        if (name.charAt(lastNdx) == ']') {
            final int leftBracketNdx = name.lastIndexOf(91);
            if (leftBracketNdx != -1) {
                bp.setName(name.substring(0, leftBracketNdx));
                return bp.index = name.substring(leftBracketNdx + 1, lastNdx);
            }
        }
        return null;
    }
    
    protected int parseInt(final String indexString, final BeanProperty bp) {
        try {
            return Integer.parseInt(indexString);
        }
        catch (final NumberFormatException nfex) {
            throw new InvalidPropertyBeanException("Property index: '" + indexString + "' not a number.", bp);
        }
    }
    
    protected Object createBeanProperty(final BeanProperty bp) {
        final Setter setter = bp.getSetter(true);
        if (setter == null) {
            return null;
        }
        final Class type = setter.getSetterRawType();
        Object newInstance;
        try {
            newInstance = ClassUtil.newInstance((Class<Object>)type);
        }
        catch (final Exception ex) {
            if (this.isSilent) {
                return null;
            }
            throw new ForcedBeanException("Property '" + bp.name + "' creation failed.", bp, ex);
        }
        newInstance = this.invokeSetter(setter, bp, newInstance);
        return newInstance;
    }
    
    protected Class extractGenericComponentType(final Getter getter) {
        Class componentType = null;
        if (getter != null) {
            componentType = getter.getGetterRawComponentType();
        }
        if (componentType == null) {
            componentType = Object.class;
        }
        return componentType;
    }
    
    protected Object convertIndexToMapKey(final Getter getter, final Object index) {
        Class indexType = null;
        if (getter != null) {
            indexType = getter.getGetterRawKeyComponentType();
        }
        if (indexType == null) {
            indexType = Object.class;
        }
        if (indexType == Object.class) {
            return index;
        }
        try {
            return this.convertType(index, indexType);
        }
        catch (final Exception ignore) {
            return index;
        }
    }
    
    protected Class extractType(final BeanProperty bp) {
        final Getter getter = bp.getGetter(this.isDeclared);
        if (getter == null) {
            return null;
        }
        if (bp.index != null) {
            final Class type = getter.getGetterRawComponentType();
            return (type == null) ? Object.class : type;
        }
        return getter.getGetterRawType();
    }
}
