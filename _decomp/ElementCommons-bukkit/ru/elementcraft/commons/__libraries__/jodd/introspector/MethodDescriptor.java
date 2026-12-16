// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.introspector;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Member;
import ru.elementcraft.commons.__libraries__.jodd.util.ClassUtil;
import java.lang.reflect.Type;
import java.lang.reflect.Method;

public class MethodDescriptor extends Descriptor
{
    private static final MethodParamDescriptor[] NO_PARAMS;
    protected final Method method;
    protected final Type returnType;
    protected final Class rawReturnType;
    protected final Class rawReturnComponentType;
    protected final Class rawReturnKeyComponentType;
    protected final MethodParamDescriptor[] parameters;
    protected final MapperFunction mapperFunction;
    
    public MethodDescriptor(final ClassDescriptor classDescriptor, final Method method) {
        super(classDescriptor, ClassUtil.isPublic(method));
        this.method = method;
        this.returnType = method.getGenericReturnType();
        this.rawReturnType = ClassUtil.getRawType(this.returnType, classDescriptor.getType());
        final Class[] componentTypes = ClassUtil.getComponentTypes(this.returnType, classDescriptor.getType());
        if (componentTypes != null) {
            this.rawReturnComponentType = componentTypes[componentTypes.length - 1];
            this.rawReturnKeyComponentType = componentTypes[0];
        }
        else {
            this.rawReturnComponentType = null;
            this.rawReturnKeyComponentType = null;
        }
        ClassUtil.forceAccess(method);
        final Mapper mapper = method.getAnnotation(Mapper.class);
        if (mapper != null) {
            this.mapperFunction = MapperFunctionInstances.get().lookup(mapper.value());
        }
        else {
            this.mapperFunction = null;
        }
        if (method.getParameterCount() == 0) {
            this.parameters = MethodDescriptor.NO_PARAMS;
        }
        else {
            this.parameters = new MethodParamDescriptor[method.getParameterCount()];
            final Class[] params = method.getParameterTypes();
            final Type[] genericParams = method.getGenericParameterTypes();
            for (int i = 0; i < params.length; ++i) {
                final Class parameterType = params[i];
                final Class rawParameterType = (genericParams.length == 0) ? parameterType : ClassUtil.getRawType(genericParams[i], classDescriptor.getType());
                final Class rawParameterComponentType = (genericParams.length == 0) ? null : ClassUtil.getComponentType(genericParams[i], classDescriptor.getType(), -1);
                this.parameters[i] = new MethodParamDescriptor(parameterType, rawParameterType, rawParameterComponentType);
            }
        }
    }
    
    @Override
    public String getName() {
        return this.method.getName();
    }
    
    public Method getMethod() {
        return this.method;
    }
    
    public Class getRawReturnType() {
        return this.rawReturnType;
    }
    
    public Class getRawReturnComponentType() {
        return this.rawReturnComponentType;
    }
    
    public Class getRawReturnKeyComponentType() {
        return this.rawReturnKeyComponentType;
    }
    
    public Class[] resolveRawReturnComponentTypes() {
        return ClassUtil.getComponentTypes(this.returnType, this.classDescriptor.getType());
    }
    
    public MethodParamDescriptor[] getParameters() {
        return this.parameters;
    }
    
    public int getParameterCount() {
        return this.parameters.length;
    }
    
    @Override
    public String toString() {
        return this.classDescriptor.getType().getSimpleName() + '#' + this.method.getName() + "()";
    }
    
    static {
        NO_PARAMS = new MethodParamDescriptor[0];
    }
}
