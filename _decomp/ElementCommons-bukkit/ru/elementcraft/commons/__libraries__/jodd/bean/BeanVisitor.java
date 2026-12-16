// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.bean;

import ru.elementcraft.commons.__libraries__.jodd.util.StringUtil;
import java.util.function.BiConsumer;
import java.util.Iterator;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.jodd.introspector.FieldDescriptor;
import ru.elementcraft.commons.__libraries__.jodd.introspector.MethodDescriptor;
import ru.elementcraft.commons.__libraries__.jodd.introspector.PropertyDescriptor;
import ru.elementcraft.commons.__libraries__.jodd.introspector.ClassDescriptor;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.jodd.introspector.ClassIntrospector;
import java.util.Map;

public class BeanVisitor
{
    protected final Object source;
    protected boolean declared;
    protected boolean ignoreNullValues;
    protected boolean ignoreEmptyString;
    protected boolean includeFields;
    protected final boolean isSourceMap;
    
    public BeanVisitor(final Object source) {
        this.source = source;
        this.isSourceMap = (source instanceof Map);
    }
    
    public BeanVisitor ignoreNulls(final boolean ignoreNulls) {
        this.ignoreNullValues = ignoreNulls;
        return this;
    }
    
    public BeanVisitor ignoreEmptyString(final boolean ignoreEmptyString) {
        this.ignoreEmptyString = ignoreEmptyString;
        return this;
    }
    
    public BeanVisitor declared(final boolean declared) {
        this.declared = declared;
        return this;
    }
    
    public BeanVisitor includeFields(final boolean includeFields) {
        this.includeFields = includeFields;
        return this;
    }
    
    protected String[] getAllBeanPropertyNames(final Class type, final boolean declared) {
        final ClassDescriptor classDescriptor = ClassIntrospector.get().lookup(type);
        final PropertyDescriptor[] propertyDescriptors = classDescriptor.getAllPropertyDescriptors();
        final ArrayList<String> names = new ArrayList<String>(propertyDescriptors.length);
        for (final PropertyDescriptor propertyDescriptor : propertyDescriptors) {
            final MethodDescriptor getter = propertyDescriptor.getReadMethodDescriptor();
            if (getter != null) {
                if (getter.matchDeclared(declared)) {
                    names.add(propertyDescriptor.getName());
                }
            }
            else if (this.includeFields) {
                final FieldDescriptor field = propertyDescriptor.getFieldDescriptor();
                if (field != null && field.matchDeclared(declared)) {
                    names.add(field.getName());
                }
            }
        }
        return names.toArray(new String[0]);
    }
    
    protected String[] resolveProperties(final Object bean, final boolean declared) {
        String[] properties;
        if (bean instanceof Map) {
            final Set keys = ((Map)bean).keySet();
            properties = new String[keys.size()];
            int ndx = 0;
            for (final Object key : keys) {
                properties[ndx] = key.toString();
                ++ndx;
            }
        }
        else {
            properties = this.getAllBeanPropertyNames(bean.getClass(), declared);
        }
        return properties;
    }
    
    public void visit(final BiConsumer<String, Object> propertyConsumer) {
        final String[] resolveProperties;
        final String[] properties = resolveProperties = this.resolveProperties(this.source, this.declared);
        for (final String name : resolveProperties) {
            if (name != null) {
                String propertyName = name;
                if (this.isSourceMap) {
                    propertyName = "[" + name + "]";
                }
                Object value;
                if (this.declared) {
                    value = BeanUtil.declared.getProperty(this.source, propertyName);
                }
                else {
                    value = BeanUtil.pojo.getProperty(this.source, propertyName);
                }
                if (value != null || !this.ignoreNullValues) {
                    if (!this.ignoreEmptyString || !(value instanceof String) || !StringUtil.isEmpty((CharSequence)value)) {
                        propertyConsumer.accept(name, value);
                    }
                }
            }
        }
    }
}
