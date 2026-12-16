// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.bean;

import ru.elementcraft.commons.__libraries__.jodd.introspector.ClassIntrospector;
import ru.elementcraft.commons.__libraries__.jodd.typeconverter.TypeConverterManager;
import ru.elementcraft.commons.__libraries__.jodd.util.StringUtil;
import ru.elementcraft.commons.__libraries__.jodd.bean.exception.ForcedBeanException;
import ru.elementcraft.commons.__libraries__.jodd.util.ClassUtil;
import java.util.List;
import java.lang.reflect.Array;
import ru.elementcraft.commons.__libraries__.jodd.introspector.Setter;
import ru.elementcraft.commons.__libraries__.jodd.bean.exception.NullPropertyBeanException;
import ru.elementcraft.commons.__libraries__.jodd.bean.exception.PropertyNotFoundBeanException;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.jodd.bean.exception.InvokePropertyBeanException;
import ru.elementcraft.commons.__libraries__.jodd.bean.exception.InvalidPropertyBeanException;
import ru.elementcraft.commons.__libraries__.jodd.introspector.Getter;
import java.util.Map;

public class BeanUtilBean extends BeanUtilUtil implements BeanUtil
{
    private static final char[] INDEX_CHARS;
    
    public BeanUtilBean declared(final boolean declared) {
        this.isDeclared = declared;
        return this;
    }
    
    public BeanUtilBean forced(final boolean forced) {
        this.isForced = forced;
        return this;
    }
    
    public BeanUtilBean silent(final boolean silent) {
        this.isSilent = silent;
        return this;
    }
    
    protected void resolveNestedProperties(final BeanProperty bp) {
        String name;
        int dotNdx;
        for (name = bp.name; (dotNdx = this.indexOfDot(name)) != -1; name = name.substring(dotNdx + 1)) {
            bp.last = false;
            bp.setName(name.substring(0, dotNdx));
            bp.updateBean(this.getIndexProperty(bp));
        }
        bp.last = true;
        bp.setName(name);
    }
    
    protected boolean resolveExistingNestedProperties(final BeanProperty bp) {
        String name;
        int dotNdx;
        for (name = bp.name; (dotNdx = this.indexOfDot(name)) != -1; name = name.substring(dotNdx + 1)) {
            bp.last = false;
            bp.setName(name.substring(0, dotNdx));
            final String temp = bp.name;
            if (!this.hasIndexProperty(bp)) {
                return false;
            }
            bp.setName(temp);
            final Object indexProperty = (bp.bean != null) ? this.getIndexProperty(bp) : null;
            if (indexProperty != null) {
                bp.updateBean(indexProperty);
            }
            else {
                bp.updateBeanClassFromProperty();
            }
        }
        bp.last = true;
        bp.setName(name);
        return true;
    }
    
    @Override
    public boolean hasSimpleProperty(final Object bean, final String property) {
        return this.hasSimpleProperty(new BeanProperty(this, bean, property, false));
    }
    
    protected boolean hasSimpleProperty(final BeanProperty bp) {
        final Getter getter = bp.getGetter(this.isDeclared);
        if (getter != null) {
            return true;
        }
        if (bp.isMap()) {
            final Map map = (Map)bp.bean;
            if (map.containsKey(bp.name)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public <T> T getSimpleProperty(final Object bean, final String property) {
        final BeanProperty bp = new BeanProperty(this, bean, property, false);
        return (T)this.getSimpleProperty(bp);
    }
    
    protected Object getSimpleProperty(final BeanProperty bp) {
        if (bp.name.isEmpty()) {
            if (bp.indexString != null) {
                return bp.bean;
            }
            throw new InvalidPropertyBeanException("Empty property name.", bp);
        }
        else {
            final Getter getter = bp.getGetter(this.isDeclared);
            if (getter != null) {
                Object result;
                try {
                    result = getter.invokeGetter(bp.bean);
                }
                catch (final Exception ex) {
                    if (this.isSilent) {
                        return null;
                    }
                    throw new InvokePropertyBeanException("Invoking getter method failed.", bp, ex);
                }
                if (result == null && bp.isForced) {
                    result = this.createBeanProperty(bp);
                }
                return result;
            }
            if (bp.isMap()) {
                final Map map = (Map)bp.bean;
                final Object key = this.convertIndexToMapKey(getter, bp.name);
                if (map.containsKey(key)) {
                    return map.get(key);
                }
                if (bp.isForced) {
                    final Map value = new HashMap();
                    map.put(key, value);
                    return value;
                }
                if (this.isSilent) {
                    return null;
                }
                throw new PropertyNotFoundBeanException("Map key '" + bp.name + "' not found.", bp);
            }
            else {
                if (this.isSilent) {
                    return null;
                }
                if (bp.isExistingParentNull() && bp.currentPropertyExistOnParent(this.isDeclared)) {
                    throw new NullPropertyBeanException("Simple property '" + bp.lastName + "' is null.", bp);
                }
                throw new PropertyNotFoundBeanException("Simple property '" + bp.name + "' not found.", bp);
            }
        }
    }
    
    @Override
    public void setSimpleProperty(final Object bean, final String property, final Object value) {
        this.setSimpleProperty(new BeanProperty(this, bean, property, true), value);
    }
    
    protected void setSimpleProperty(final BeanProperty bp, final Object value) {
        final Setter setter = bp.getSetter(this.isDeclared);
        if (setter != null) {
            this.invokeSetter(setter, bp, value);
            return;
        }
        if (bp.isMap()) {
            ((Map)bp.bean).put(bp.name, value);
            return;
        }
        if (this.isSilent) {
            return;
        }
        if (bp.isExistingParentNull() && bp.currentPropertyExistOnParent(this.isDeclared)) {
            throw new NullPropertyBeanException("Simple property '" + bp.lastName + "' is null.", bp);
        }
        throw new PropertyNotFoundBeanException("Simple property '" + bp.name + "' not found.", bp);
    }
    
    protected boolean hasIndexProperty(final BeanProperty bp) {
        final String indexString = this.extractIndex(bp);
        if (indexString == null) {
            return this.hasSimpleProperty(bp);
        }
        if (bp.bean == null) {
            return false;
        }
        final Object resultBean = this.getSimpleProperty(bp);
        if (resultBean == null) {
            return false;
        }
        if (resultBean.getClass().isArray()) {
            final int index = this.parseInt(indexString, bp);
            return index >= 0 && index < Array.getLength(resultBean);
        }
        if (resultBean instanceof List) {
            final int index = this.parseInt(indexString, bp);
            return index >= 0 && index < ((List)resultBean).size();
        }
        return resultBean instanceof Map && ((Map)resultBean).containsKey(indexString);
    }
    
    @Override
    public <T> T getIndexProperty(final Object bean, final String property, final int index) {
        final BeanProperty beanProperty2;
        final BeanProperty beanProperty;
        final BeanProperty bp = beanProperty = (beanProperty2 = new BeanProperty(this, bean, property, false));
        final String value2 = String.valueOf(index);
        beanProperty.index = value2;
        beanProperty2.indexString = value2;
        final Object value = this._getIndexProperty(bp);
        bp.indexString = null;
        return (T)value;
    }
    
    protected Object getIndexProperty(final BeanProperty bp) {
        bp.indexString = this.extractIndex(bp);
        final Object value = this._getIndexProperty(bp);
        bp.indexString = null;
        return value;
    }
    
    private Object _getIndexProperty(final BeanProperty bp) {
        final Object resultBean = this.getSimpleProperty(bp);
        final Getter getter = bp.getGetter(this.isDeclared);
        if (bp.indexString == null) {
            return resultBean;
        }
        if (resultBean == null) {
            if (this.isSilent) {
                return null;
            }
            throw new NullPropertyBeanException("Index property '" + bp.name + "' is null.", bp);
        }
        else if (resultBean.getClass().isArray()) {
            final int index = this.parseInt(bp.indexString, bp);
            if (bp.isForced) {
                return this.arrayForcedGet(bp, resultBean, index);
            }
            return Array.get(resultBean, index);
        }
        else if (resultBean instanceof List) {
            final int index = this.parseInt(bp.indexString, bp);
            final List list = (List)resultBean;
            if (!bp.isForced) {
                return list.get(index);
            }
            if (!bp.last) {
                this.ensureListSize(list, index);
            }
            Object value = list.get(index);
            if (value == null) {
                Class listComponentType = this.extractGenericComponentType(getter);
                if (listComponentType == Object.class) {
                    listComponentType = Map.class;
                }
                try {
                    value = ClassUtil.newInstance((Class<Object>)listComponentType);
                }
                catch (final Exception ex) {
                    if (this.isSilent) {
                        return null;
                    }
                    throw new ForcedBeanException("Invalid list element: " + bp.name + '[' + index + "].", bp, ex);
                }
                list.set(index, value);
            }
            return value;
        }
        else if (resultBean instanceof Map) {
            final Map map = (Map)resultBean;
            final Object key = this.convertIndexToMapKey(getter, bp.indexString);
            if (!bp.isForced) {
                return map.get(key);
            }
            Object value = map.get(key);
            if (!bp.last && value == null) {
                Class mapComponentType = this.extractGenericComponentType(getter);
                if (mapComponentType == Object.class) {
                    mapComponentType = Map.class;
                }
                try {
                    value = ClassUtil.newInstance((Class<Object>)mapComponentType);
                }
                catch (final Exception ex) {
                    if (this.isSilent) {
                        return null;
                    }
                    throw new ForcedBeanException("Invalid map element: " + bp.name + '[' + bp.indexString + "].", bp, ex);
                }
                map.put(key, value);
            }
            return value;
        }
        else {
            if (this.isSilent) {
                return null;
            }
            throw new InvalidPropertyBeanException("Index property '" + bp.name + "' is not an array, list or map.", bp);
        }
    }
    
    @Override
    public void setIndexProperty(final Object bean, final String property, final int index, final Object value) {
        final BeanProperty beanProperty2;
        final BeanProperty beanProperty;
        final BeanProperty bp = beanProperty = (beanProperty2 = new BeanProperty(this, bean, property, true));
        final String value2 = String.valueOf(index);
        beanProperty.index = value2;
        beanProperty2.indexString = value2;
        this._setIndexProperty(bp, value);
        bp.indexString = null;
    }
    
    protected void setIndexProperty(final BeanProperty bp, final Object value) {
        bp.indexString = this.extractIndex(bp);
        this._setIndexProperty(bp, value);
        bp.indexString = null;
    }
    
    private void _setIndexProperty(final BeanProperty bp, Object value) {
        if (bp.indexString == null) {
            this.setSimpleProperty(bp, value);
            return;
        }
        final Object nextBean = this.getSimpleProperty(bp);
        final Getter getter = bp.getGetter(this.isDeclared);
        if (nextBean == null) {
            if (this.isSilent) {
                return;
            }
            throw new NullPropertyBeanException("Index property '" + bp.name + " is null.", bp);
        }
        else {
            if (nextBean.getClass().isArray()) {
                final int index = this.parseInt(bp.indexString, bp);
                if (bp.isForced) {
                    this.arrayForcedSet(bp, nextBean, index, value);
                }
                else {
                    Array.set(nextBean, index, value);
                }
                return;
            }
            if (nextBean instanceof List) {
                final int index = this.parseInt(bp.indexString, bp);
                final Class listComponentType = this.extractGenericComponentType(getter);
                if (listComponentType != Object.class) {
                    value = this.convertType(value, listComponentType);
                }
                final List list = (List)nextBean;
                if (bp.isForced) {
                    this.ensureListSize(list, index);
                }
                list.set(index, value);
                return;
            }
            if (nextBean instanceof Map) {
                final Map map = (Map)nextBean;
                final Object key = this.convertIndexToMapKey(getter, bp.indexString);
                final Class mapComponentType = this.extractGenericComponentType(getter);
                if (mapComponentType != Object.class) {
                    value = this.convertType(value, mapComponentType);
                }
                map.put(key, value);
                return;
            }
            if (this.isSilent) {
                return;
            }
            throw new InvalidPropertyBeanException("Index property '" + bp.name + "' is not an array, list or map.", bp);
        }
    }
    
    @Override
    public void setProperty(final Object bean, final String name, final Object value) {
        final BeanProperty beanProperty = new BeanProperty(this, bean, name, true);
        if (!this.isSilent) {
            this.resolveNestedProperties(beanProperty);
            this.setIndexProperty(beanProperty, value);
        }
        else {
            try {
                this.resolveNestedProperties(beanProperty);
                this.setIndexProperty(beanProperty, value);
            }
            catch (final Exception ex) {}
        }
    }
    
    @Override
    public <T> T getProperty(final Object bean, final String name) {
        final BeanProperty beanProperty = new BeanProperty(this, bean, name, false);
        if (!this.isSilent) {
            this.resolveNestedProperties(beanProperty);
            return (T)this.getIndexProperty(beanProperty);
        }
        try {
            this.resolveNestedProperties(beanProperty);
            return (T)this.getIndexProperty(beanProperty);
        }
        catch (final Exception ignore) {
            return null;
        }
    }
    
    @Override
    public boolean hasProperty(final Object bean, final String name) {
        final BeanProperty beanProperty = new BeanProperty(this, bean, name, false);
        return this.resolveExistingNestedProperties(beanProperty) && this.hasIndexProperty(beanProperty);
    }
    
    @Override
    public boolean hasRootProperty(final Object bean, String name) {
        final int dotNdx = this.indexOfDot(name);
        if (dotNdx != -1) {
            name = name.substring(0, dotNdx);
        }
        final BeanProperty beanProperty = new BeanProperty(this, bean, name, false);
        this.extractIndex(beanProperty);
        return this.hasSimpleProperty(beanProperty);
    }
    
    @Override
    public Class<?> getPropertyType(final Object bean, final String name) {
        final BeanProperty beanProperty = new BeanProperty(this, bean, name, false);
        if (!this.resolveExistingNestedProperties(beanProperty)) {
            return null;
        }
        this.hasIndexProperty(beanProperty);
        return this.extractType(beanProperty);
    }
    
    @Override
    public String extractThisReference(final String propertyName) {
        final int ndx = StringUtil.indexOfChars(propertyName, BeanUtilBean.INDEX_CHARS);
        if (ndx == -1) {
            return propertyName;
        }
        return propertyName.substring(0, ndx);
    }
    
    static {
        INDEX_CHARS = new char[] { '.', '[' };
    }
}
