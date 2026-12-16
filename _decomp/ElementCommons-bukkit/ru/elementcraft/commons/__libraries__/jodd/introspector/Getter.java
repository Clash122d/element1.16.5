// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.introspector;

import java.lang.reflect.InvocationTargetException;

public interface Getter
{
    default Getter of(final MethodDescriptor methodDescriptor) {
        return new Getter() {
            @Override
            public Object invokeGetter(final Object target) throws InvocationTargetException, IllegalAccessException {
                return methodDescriptor.method.invoke(target, new Object[0]);
            }
            
            @Override
            public Class getGetterRawType() {
                return methodDescriptor.getRawReturnType();
            }
            
            @Override
            public Class getGetterRawComponentType() {
                return methodDescriptor.getRawReturnComponentType();
            }
            
            @Override
            public Class getGetterRawKeyComponentType() {
                return methodDescriptor.getRawReturnKeyComponentType();
            }
        };
    }
    
    default Getter of(final FieldDescriptor fieldDescriptor) {
        return new Getter() {
            @Override
            public Object invokeGetter(final Object target) throws IllegalAccessException {
                return fieldDescriptor.field.get(target);
            }
            
            @Override
            public Class getGetterRawType() {
                return fieldDescriptor.getRawType();
            }
            
            @Override
            public Class getGetterRawComponentType() {
                return fieldDescriptor.getRawComponentType();
            }
            
            @Override
            public Class getGetterRawKeyComponentType() {
                return fieldDescriptor.getRawKeyComponentType();
            }
        };
    }
    
    Object invokeGetter(final Object p0) throws InvocationTargetException, IllegalAccessException;
    
    Class getGetterRawType();
    
    Class getGetterRawComponentType();
    
    Class getGetterRawKeyComponentType();
}
