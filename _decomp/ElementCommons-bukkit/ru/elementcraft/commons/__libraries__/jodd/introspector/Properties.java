// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.introspector;

import java.util.Iterator;
import java.util.Arrays;
import java.util.Comparator;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import ru.elementcraft.commons.__libraries__.jodd.util.ClassUtil;
import java.util.HashMap;

public class Properties
{
    protected final ClassDescriptor classDescriptor;
    protected final HashMap<String, PropertyDescriptor> propertyDescriptors;
    private PropertyDescriptor[] allProperties;
    
    public Properties(final ClassDescriptor classDescriptor) {
        this.classDescriptor = classDescriptor;
        this.propertyDescriptors = this.inspectProperties();
    }
    
    protected HashMap<String, PropertyDescriptor> inspectProperties() {
        final boolean scanAccessible = this.classDescriptor.isScanAccessible();
        final Class type = this.classDescriptor.getType();
        final HashMap<String, PropertyDescriptor> map = new HashMap<String, PropertyDescriptor>();
        final Method[] methods = scanAccessible ? ClassUtil.getAccessibleMethods(type) : ClassUtil.getSupportedMethods(type);
        for (int iteration = 0; iteration < 2; ++iteration) {
            for (final Method method : methods) {
                if (!Modifier.isStatic(method.getModifiers())) {
                    boolean add = false;
                    boolean issetter = false;
                    String propertyName;
                    if (iteration == 0) {
                        propertyName = ClassUtil.getBeanPropertyGetterName(method);
                        if (propertyName != null) {
                            add = true;
                            issetter = false;
                        }
                    }
                    else {
                        propertyName = ClassUtil.getBeanPropertySetterName(method);
                        if (propertyName != null) {
                            add = true;
                            issetter = true;
                        }
                    }
                    if (add) {
                        final MethodDescriptor methodDescriptor = this.classDescriptor.getMethodDescriptor(method.getName(), method.getParameterTypes(), true);
                        this.addProperty(map, propertyName, methodDescriptor, issetter);
                    }
                }
            }
        }
        if (this.classDescriptor.isIncludeFieldsAsProperties()) {
            final FieldDescriptor[] fieldDescriptors = this.classDescriptor.getAllFieldDescriptors();
            final String[] prefix = this.classDescriptor.getPropertyFieldPrefix();
            for (final FieldDescriptor fieldDescriptor : fieldDescriptors) {
                final Field field = fieldDescriptor.getField();
                if (!Modifier.isStatic(field.getModifiers())) {
                    String name = field.getName();
                    if (prefix != null) {
                        for (final String p : prefix) {
                            if (name.startsWith(p)) {
                                name = name.substring(p.length());
                                break;
                            }
                        }
                    }
                    if (!map.containsKey(name)) {
                        map.put(name, this.createPropertyDescriptor(name, fieldDescriptor));
                    }
                }
            }
        }
        return map;
    }
    
    protected void addProperty(final HashMap<String, PropertyDescriptor> map, final String name, final MethodDescriptor methodDescriptor, final boolean isSetter) {
        MethodDescriptor setterMethod = isSetter ? methodDescriptor : null;
        MethodDescriptor getterMethod = isSetter ? null : methodDescriptor;
        final PropertyDescriptor existing = map.get(name);
        if (existing == null) {
            final PropertyDescriptor propertyDescriptor = this.createPropertyDescriptor(name, getterMethod, setterMethod);
            map.put(name, propertyDescriptor);
            return;
        }
        if (!isSetter) {
            setterMethod = existing.getWriteMethodDescriptor();
            final MethodDescriptor existingMethodDescriptor = existing.getReadMethodDescriptor();
            if (existingMethodDescriptor != null) {
                final String methodName = methodDescriptor.getMethod().getName();
                final String existingMethodName = existingMethodDescriptor.getMethod().getName();
                if (existingMethodName.startsWith("is") && methodName.startsWith("get")) {
                    return;
                }
            }
        }
        else {
            getterMethod = existing.getReadMethodDescriptor();
            if (getterMethod != null) {
                final Class returnType = getterMethod.getMethod().getReturnType();
                if (setterMethod != null) {
                    final Class parameterType = setterMethod.getMethod().getParameterTypes()[0];
                    if (returnType != parameterType) {
                        return;
                    }
                }
            }
        }
        final PropertyDescriptor propertyDescriptor = this.createPropertyDescriptor(name, getterMethod, setterMethod);
        map.put(name, propertyDescriptor);
    }
    
    protected PropertyDescriptor createPropertyDescriptor(final String name, final MethodDescriptor getterMethod, final MethodDescriptor setterMethod) {
        return new PropertyDescriptor(this.classDescriptor, name, getterMethod, setterMethod);
    }
    
    protected PropertyDescriptor createPropertyDescriptor(final String name, final FieldDescriptor fieldDescriptor) {
        return new PropertyDescriptor(this.classDescriptor, name, fieldDescriptor);
    }
    
    public PropertyDescriptor getPropertyDescriptor(final String name) {
        return this.propertyDescriptors.get(name);
    }
    
    public PropertyDescriptor[] getAllPropertyDescriptors() {
        if (this.allProperties == null) {
            final PropertyDescriptor[] allProperties = new PropertyDescriptor[this.propertyDescriptors.size()];
            int index = 0;
            for (final PropertyDescriptor propertyDescriptor : this.propertyDescriptors.values()) {
                allProperties[index] = propertyDescriptor;
                ++index;
            }
            Arrays.sort(allProperties, new Comparator<PropertyDescriptor>() {
                @Override
                public int compare(final PropertyDescriptor pd1, final PropertyDescriptor pd2) {
                    return pd1.getName().compareTo(pd2.getName());
                }
            });
            this.allProperties = allProperties;
        }
        return this.allProperties;
    }
}
