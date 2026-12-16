// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.asm.tree.analysis;

import java.util.Iterator;
import java.util.List;
import com.extendedclip.deluxemenus.libs.asm.Type;

public class SimpleVerifier extends BasicVerifier
{
    private final Type currentClass;
    private final Type currentSuperClass;
    private final List<Type> currentClassInterfaces;
    private final boolean isInterface;
    private ClassLoader loader;
    
    public SimpleVerifier() {
        this(null, null, false);
    }
    
    public SimpleVerifier(final Type currentClass, final Type currentSuperClass, final boolean isInterface) {
        this(currentClass, currentSuperClass, null, isInterface);
    }
    
    public SimpleVerifier(final Type currentClass, final Type currentSuperClass, final List<Type> currentClassInterfaces, final boolean isInterface) {
        this(458752, currentClass, currentSuperClass, currentClassInterfaces, isInterface);
        if (this.getClass() != SimpleVerifier.class) {
            throw new IllegalStateException();
        }
    }
    
    protected SimpleVerifier(final int api, final Type currentClass, final Type currentSuperClass, final List<Type> currentClassInterfaces, final boolean isInterface) {
        super(api);
        this.loader = this.getClass().getClassLoader();
        this.currentClass = currentClass;
        this.currentSuperClass = currentSuperClass;
        this.currentClassInterfaces = currentClassInterfaces;
        this.isInterface = isInterface;
    }
    
    public void setClassLoader(final ClassLoader loader) {
        this.loader = loader;
    }
    
    @Override
    public BasicValue newValue(final Type type) {
        if (type == null) {
            return BasicValue.UNINITIALIZED_VALUE;
        }
        final boolean isArray = type.getSort() == 9;
        if (isArray) {
            switch (type.getElementType().getSort()) {
                case 1:
                case 2:
                case 3:
                case 4: {
                    return new BasicValue(type);
                }
            }
        }
        BasicValue value = super.newValue(type);
        if (BasicValue.REFERENCE_VALUE.equals(value)) {
            if (isArray) {
                value = this.newValue(type.getElementType());
                final StringBuilder descriptor = new StringBuilder();
                for (int i = 0; i < type.getDimensions(); ++i) {
                    descriptor.append('[');
                }
                descriptor.append(value.getType().getDescriptor());
                value = new BasicValue(Type.getType(descriptor.toString()));
            }
            else {
                value = new BasicValue(type);
            }
        }
        return value;
    }
    
    @Override
    protected boolean isArrayValue(final BasicValue value) {
        final Type type = value.getType();
        return type != null && (type.getSort() == 9 || type.equals(SimpleVerifier.NULL_TYPE));
    }
    
    @Override
    protected BasicValue getElementValue(final BasicValue objectArrayValue) throws AnalyzerException {
        final Type arrayType = objectArrayValue.getType();
        if (arrayType != null) {
            if (arrayType.getSort() == 9) {
                return this.newValue(Type.getType(arrayType.getDescriptor().substring(1)));
            }
            if (arrayType.equals(SimpleVerifier.NULL_TYPE)) {
                return objectArrayValue;
            }
        }
        throw new AssertionError();
    }
    
    @Override
    protected boolean isSubTypeOf(final BasicValue value, final BasicValue expected) {
        final Type expectedType = expected.getType();
        final Type type = value.getType();
        switch (expectedType.getSort()) {
            case 5:
            case 6:
            case 7:
            case 8: {
                return type.equals(expectedType);
            }
            case 9:
            case 10: {
                return type.equals(SimpleVerifier.NULL_TYPE) || ((type.getSort() == 10 || type.getSort() == 9) && (this.isAssignableFrom(expectedType, type) || (this.getClass(expectedType).isInterface() && Object.class.isAssignableFrom(this.getClass(type)))));
            }
            default: {
                throw new AssertionError();
            }
        }
    }
    
    @Override
    public BasicValue merge(final BasicValue value1, final BasicValue value2) {
        if (value1.equals(value2)) {
            return value1;
        }
        Type type1 = value1.getType();
        Type type2 = value2.getType();
        if (type1 == null || (type1.getSort() != 10 && type1.getSort() != 9) || type2 == null || (type2.getSort() != 10 && type2.getSort() != 9)) {
            return BasicValue.UNINITIALIZED_VALUE;
        }
        if (type1.equals(SimpleVerifier.NULL_TYPE)) {
            return value2;
        }
        if (type2.equals(SimpleVerifier.NULL_TYPE)) {
            return value1;
        }
        if (this.isAssignableFrom(type1, type2)) {
            return value1;
        }
        if (this.isAssignableFrom(type2, type1)) {
            return value2;
        }
        int numDimensions = 0;
        if (type1.getSort() == 9 && type2.getSort() == 9 && type1.getDimensions() == type2.getDimensions() && type1.getElementType().getSort() == 10 && type2.getElementType().getSort() == 10) {
            numDimensions = type1.getDimensions();
            type1 = type1.getElementType();
            type2 = type2.getElementType();
        }
        while (type1 != null && !this.isInterface(type1)) {
            type1 = this.getSuperClass(type1);
            if (this.isAssignableFrom(type1, type2)) {
                return this.newArrayValue(type1, numDimensions);
            }
        }
        return this.newArrayValue(Type.getObjectType("java/lang/Object"), numDimensions);
    }
    
    private BasicValue newArrayValue(final Type type, final int dimensions) {
        if (dimensions == 0) {
            return this.newValue(type);
        }
        final StringBuilder descriptor = new StringBuilder();
        for (int i = 0; i < dimensions; ++i) {
            descriptor.append('[');
        }
        descriptor.append(type.getDescriptor());
        return this.newValue(Type.getType(descriptor.toString()));
    }
    
    protected boolean isInterface(final Type type) {
        if (this.currentClass != null && this.currentClass.equals(type)) {
            return this.isInterface;
        }
        return this.getClass(type).isInterface();
    }
    
    protected Type getSuperClass(final Type type) {
        if (this.currentClass != null && this.currentClass.equals(type)) {
            return this.currentSuperClass;
        }
        final Class<?> superClass = this.getClass(type).getSuperclass();
        return (superClass == null) ? null : Type.getType(superClass);
    }
    
    protected boolean isAssignableFrom(final Type type1, final Type type2) {
        if (type1.equals(type2)) {
            return true;
        }
        if (this.currentClass != null && this.currentClass.equals(type1)) {
            if (this.getSuperClass(type2) == null) {
                return false;
            }
            if (this.isInterface) {
                return type2.getSort() == 10 || type2.getSort() == 9;
            }
            return this.isAssignableFrom(type1, this.getSuperClass(type2));
        }
        else {
            if (this.currentClass == null || !this.currentClass.equals(type2)) {
                return this.getClass(type1).isAssignableFrom(this.getClass(type2));
            }
            if (this.isAssignableFrom(type1, this.currentSuperClass)) {
                return true;
            }
            if (this.currentClassInterfaces != null) {
                for (final Type currentClassInterface : this.currentClassInterfaces) {
                    if (this.isAssignableFrom(type1, currentClassInterface)) {
                        return true;
                    }
                }
            }
            return false;
        }
    }
    
    protected Class<?> getClass(final Type type) {
        try {
            if (type.getSort() == 9) {
                return Class.forName(type.getDescriptor().replace('/', '.'), false, this.loader);
            }
            return Class.forName(type.getClassName(), false, this.loader);
        }
        catch (final ClassNotFoundException e) {
            throw new TypeNotPresentException(e.toString(), e);
        }
    }
}
