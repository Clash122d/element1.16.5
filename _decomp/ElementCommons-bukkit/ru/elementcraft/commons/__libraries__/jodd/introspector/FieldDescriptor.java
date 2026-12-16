// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.introspector;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Member;
import ru.elementcraft.commons.__libraries__.jodd.util.ClassUtil;
import java.lang.reflect.Type;
import java.lang.reflect.Field;

public class FieldDescriptor extends Descriptor
{
    public static final FieldDescriptor[] EMPTY_ARRAY;
    protected final Field field;
    protected final Type type;
    protected final Class rawType;
    protected final Class rawComponentType;
    protected final Class rawKeyComponentType;
    protected final MapperFunction mapperFunction;
    
    public FieldDescriptor(final ClassDescriptor classDescriptor, final Field field) {
        super(classDescriptor, ClassUtil.isPublic(field));
        this.field = field;
        this.type = field.getGenericType();
        this.rawType = ClassUtil.getRawType(this.type, classDescriptor.getType());
        final Class[] componentTypes = ClassUtil.getComponentTypes(this.type, classDescriptor.getType());
        if (componentTypes != null) {
            this.rawComponentType = componentTypes[componentTypes.length - 1];
            this.rawKeyComponentType = componentTypes[0];
        }
        else {
            this.rawComponentType = null;
            this.rawKeyComponentType = null;
        }
        ClassUtil.forceAccess(field);
        final Mapper mapper = field.getAnnotation(Mapper.class);
        if (mapper != null) {
            this.mapperFunction = MapperFunctionInstances.get().lookup(mapper.value());
        }
        else {
            this.mapperFunction = null;
        }
    }
    
    @Override
    public String getName() {
        return this.field.getName();
    }
    
    public Field getField() {
        return this.field;
    }
    
    public Class getRawType() {
        return this.rawType;
    }
    
    public Class getRawComponentType() {
        return this.rawComponentType;
    }
    
    public Class getRawKeyComponentType() {
        return this.rawKeyComponentType;
    }
    
    public Class[] resolveRawComponentTypes() {
        return ClassUtil.getComponentTypes(this.type, this.classDescriptor.getType());
    }
    
    @Override
    public String toString() {
        return this.classDescriptor.getType().getSimpleName() + '#' + this.field.getName();
    }
    
    static {
        EMPTY_ARRAY = new FieldDescriptor[0];
    }
}
