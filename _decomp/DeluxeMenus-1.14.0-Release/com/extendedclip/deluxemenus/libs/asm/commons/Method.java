// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.asm.commons;

import java.util.HashMap;
import java.lang.reflect.Constructor;
import com.extendedclip.deluxemenus.libs.asm.Type;
import java.util.Map;

public class Method
{
    private final String name;
    private final String descriptor;
    private static final Map<String, String> PRIMITIVE_TYPE_DESCRIPTORS;
    
    public Method(final String name, final String descriptor) {
        this.name = name;
        this.descriptor = descriptor;
    }
    
    public Method(final String name, final Type returnType, final Type[] argumentTypes) {
        this(name, Type.getMethodDescriptor(returnType, argumentTypes));
    }
    
    public static Method getMethod(final java.lang.reflect.Method method) {
        return new Method(method.getName(), Type.getMethodDescriptor(method));
    }
    
    public static Method getMethod(final Constructor<?> constructor) {
        return new Method("<init>", Type.getConstructorDescriptor(constructor));
    }
    
    public static Method getMethod(final String method) {
        return getMethod(method, false);
    }
    
    public static Method getMethod(final String method, final boolean defaultPackage) {
        final int spaceIndex = method.indexOf(32);
        int currentArgumentStartIndex = method.indexOf(40, spaceIndex) + 1;
        final int endIndex = method.indexOf(41, currentArgumentStartIndex);
        if (spaceIndex == -1 || currentArgumentStartIndex == 0 || endIndex == -1) {
            throw new IllegalArgumentException();
        }
        final String returnType = method.substring(0, spaceIndex);
        final String methodName = method.substring(spaceIndex + 1, currentArgumentStartIndex - 1).trim();
        final StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append('(');
        int currentArgumentEndIndex;
        do {
            currentArgumentEndIndex = method.indexOf(44, currentArgumentStartIndex);
            String argumentDescriptor;
            if (currentArgumentEndIndex == -1) {
                argumentDescriptor = getDescriptorInternal(method.substring(currentArgumentStartIndex, endIndex).trim(), defaultPackage);
            }
            else {
                argumentDescriptor = getDescriptorInternal(method.substring(currentArgumentStartIndex, currentArgumentEndIndex).trim(), defaultPackage);
                currentArgumentStartIndex = currentArgumentEndIndex + 1;
            }
            stringBuilder.append(argumentDescriptor);
        } while (currentArgumentEndIndex != -1);
        stringBuilder.append(')').append(getDescriptorInternal(returnType, defaultPackage));
        return new Method(methodName, stringBuilder.toString());
    }
    
    private static String getDescriptorInternal(final String type, final boolean defaultPackage) {
        if ("".equals(type)) {
            return type;
        }
        final StringBuilder stringBuilder = new StringBuilder();
        int arrayBracketsIndex = 0;
        while ((arrayBracketsIndex = type.indexOf("[]", arrayBracketsIndex) + 1) > 0) {
            stringBuilder.append('[');
        }
        final String elementType = type.substring(0, type.length() - stringBuilder.length() * 2);
        final String descriptor = Method.PRIMITIVE_TYPE_DESCRIPTORS.get(elementType);
        if (descriptor != null) {
            stringBuilder.append(descriptor);
        }
        else {
            stringBuilder.append('L');
            if (elementType.indexOf(46) < 0) {
                if (!defaultPackage) {
                    stringBuilder.append("java/lang/");
                }
                stringBuilder.append(elementType);
            }
            else {
                stringBuilder.append(elementType.replace('.', '/'));
            }
            stringBuilder.append(';');
        }
        return stringBuilder.toString();
    }
    
    public String getName() {
        return this.name;
    }
    
    public String getDescriptor() {
        return this.descriptor;
    }
    
    public Type getReturnType() {
        return Type.getReturnType(this.descriptor);
    }
    
    public Type[] getArgumentTypes() {
        return Type.getArgumentTypes(this.descriptor);
    }
    
    @Override
    public String toString() {
        return this.name + this.descriptor;
    }
    
    @Override
    public boolean equals(final Object other) {
        if (!(other instanceof Method)) {
            return false;
        }
        final Method otherMethod = (Method)other;
        return this.name.equals(otherMethod.name) && this.descriptor.equals(otherMethod.descriptor);
    }
    
    @Override
    public int hashCode() {
        return this.name.hashCode() ^ this.descriptor.hashCode();
    }
    
    static {
        final HashMap<String, String> descriptors = new HashMap<String, String>();
        descriptors.put("void", "V");
        descriptors.put("byte", "B");
        descriptors.put("char", "C");
        descriptors.put("double", "D");
        descriptors.put("float", "F");
        descriptors.put("int", "I");
        descriptors.put("long", "J");
        descriptors.put("short", "S");
        descriptors.put("boolean", "Z");
        PRIMITIVE_TYPE_DESCRIPTORS = descriptors;
    }
}
