// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.introspector;

import java.util.Iterator;
import java.util.List;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Collection;
import java.util.Collections;
import java.util.ArrayList;
import java.lang.reflect.Method;
import ru.elementcraft.commons.__libraries__.jodd.util.ArraysUtil;
import ru.elementcraft.commons.__libraries__.jodd.util.ClassUtil;
import java.util.HashMap;

public class Methods
{
    protected final ClassDescriptor classDescriptor;
    protected final HashMap<String, MethodDescriptor[]> methodsMap;
    private MethodDescriptor[] allMethods;
    
    public Methods(final ClassDescriptor classDescriptor) {
        this.classDescriptor = classDescriptor;
        this.methodsMap = this.inspectMethods();
    }
    
    protected HashMap<String, MethodDescriptor[]> inspectMethods() {
        boolean scanAccessible = this.classDescriptor.isScanAccessible();
        if (this.classDescriptor.isSystemClass()) {
            scanAccessible = false;
        }
        final Class type = this.classDescriptor.getType();
        final Method[] methods = scanAccessible ? ClassUtil.getAccessibleMethods(type) : ClassUtil.getSupportedMethods(type);
        final HashMap<String, MethodDescriptor[]> map = new HashMap<String, MethodDescriptor[]>(methods.length);
        for (final Method method : methods) {
            final String methodName = method.getName();
            MethodDescriptor[] mds = map.get(methodName);
            if (mds == null) {
                mds = new MethodDescriptor[] { null };
            }
            else {
                mds = ArraysUtil.resize(mds, mds.length + 1);
            }
            map.put(methodName, mds);
            mds[mds.length - 1] = this.createMethodDescriptor(method);
        }
        return map;
    }
    
    protected MethodDescriptor createMethodDescriptor(final Method method) {
        return new MethodDescriptor(this.classDescriptor, method);
    }
    
    public MethodDescriptor getMethodDescriptor(final String name, final Class[] paramTypes) {
        final MethodDescriptor[] methodDescriptors = this.methodsMap.get(name);
        if (methodDescriptors == null) {
            return null;
        }
        for (final MethodDescriptor methodDescriptor : methodDescriptors) {
            final Method m = methodDescriptor.getMethod();
            if (ClassUtil.compareParameters(m.getParameterTypes(), paramTypes)) {
                return methodDescriptor;
            }
        }
        return null;
    }
    
    public MethodDescriptor getMethodDescriptor(final String name) {
        final MethodDescriptor[] methodDescriptors = this.methodsMap.get(name);
        if (methodDescriptors == null) {
            return null;
        }
        if (methodDescriptors.length != 1) {
            throw new IllegalArgumentException("Method name not unique: " + name);
        }
        return methodDescriptors[0];
    }
    
    public MethodDescriptor[] getAllMethodDescriptors(final String name) {
        return this.methodsMap.get(name);
    }
    
    public MethodDescriptor[] getAllMethodDescriptors() {
        if (this.allMethods == null) {
            final List<MethodDescriptor> allMethodsList = new ArrayList<MethodDescriptor>();
            for (final MethodDescriptor[] methodDescriptors : this.methodsMap.values()) {
                Collections.addAll(allMethodsList, methodDescriptors);
            }
            final MethodDescriptor[] allMethods = allMethodsList.toArray(new MethodDescriptor[0]);
            Arrays.sort(allMethods, Comparator.comparing(md -> md.getMethod().getName()));
            this.allMethods = allMethods;
        }
        return this.allMethods;
    }
}
