// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.jandex;

import java.util.Objects;
import java.util.function.Function;
import java.util.Collections;
import java.util.ArrayList;
import java.util.List;
import java.util.Comparator;
import java.util.Arrays;

public abstract class Type implements Descriptor
{
    public static final Type[] EMPTY_ARRAY;
    private static final AnnotationInstance[] EMPTY_ANNOTATIONS;
    private final DotName name;
    private final AnnotationInstance[] annotations;
    
    Type(final DotName name, AnnotationInstance[] annotations) {
        this.name = name;
        annotations = ((annotations == null) ? Type.EMPTY_ANNOTATIONS : annotations);
        if (annotations.length > 1) {
            Arrays.sort(annotations, AnnotationInstance.NAME_COMPARATOR);
        }
        this.annotations = annotations;
    }
    
    public static Type create(final DotName name, final Kind kind) {
        if (name == null) {
            throw new IllegalArgumentException("name can not be null!");
        }
        if (kind == null) {
            throw new IllegalArgumentException("kind can not be null!");
        }
        switch (kind) {
            case ARRAY: {
                final String string = name.toString();
                int start = string.lastIndexOf(91);
                if (start < 0) {
                    throw new IllegalArgumentException("Not a valid array name");
                }
                final int depth = ++start;
                Type type = PrimitiveType.decode(string.charAt(start));
                if (type != null) {
                    return new ArrayType(type, depth);
                }
                final char c = string.charAt(start);
                switch (c) {
                    case 'V': {
                        type = VoidType.VOID;
                        break;
                    }
                    case 'L': {
                        int end = start;
                        while (string.charAt(++end) != ';') {}
                        type = new ClassType(DotName.createSimple(string.substring(start + 1, end)));
                        break;
                    }
                    default: {
                        type = PrimitiveType.decode(string.charAt(start));
                        if (type == null) {
                            throw new IllegalArgumentException("Component type not supported: " + c);
                        }
                        break;
                    }
                }
                return new ArrayType(type, depth);
            }
            case CLASS: {
                return new ClassType(name);
            }
            case PRIMITIVE: {
                return PrimitiveType.decode(name.toString());
            }
            case VOID: {
                return VoidType.VOID;
            }
            default: {
                throw new IllegalArgumentException("Kind not supported: " + kind);
            }
        }
    }
    
    public static Type create(final Class<?> clazz) {
        if (clazz.isArray()) {
            int dimensions = 1;
            Class<?> componentType;
            for (componentType = clazz.getComponentType(); componentType.isArray(); componentType = componentType.getComponentType()) {
                ++dimensions;
            }
            return ArrayType.create(create(componentType), dimensions);
        }
        if (!clazz.isPrimitive()) {
            return ClassType.create(DotName.createSimple(clazz.getName()));
        }
        if (clazz == Void.TYPE) {
            return VoidType.VOID;
        }
        if (clazz == Boolean.TYPE) {
            return PrimitiveType.BOOLEAN;
        }
        if (clazz == Byte.TYPE) {
            return PrimitiveType.BYTE;
        }
        if (clazz == Short.TYPE) {
            return PrimitiveType.SHORT;
        }
        if (clazz == Integer.TYPE) {
            return PrimitiveType.INT;
        }
        if (clazz == Long.TYPE) {
            return PrimitiveType.LONG;
        }
        if (clazz == Float.TYPE) {
            return PrimitiveType.FLOAT;
        }
        if (clazz == Double.TYPE) {
            return PrimitiveType.DOUBLE;
        }
        if (clazz == Character.TYPE) {
            return PrimitiveType.CHAR;
        }
        throw new IllegalArgumentException("Unknown primitive type " + clazz);
    }
    
    public static Type createWithAnnotations(final DotName name, final Kind kind, final AnnotationInstance[] annotations) {
        final Type type = create(name, kind);
        return (annotations == null) ? type : type.copyType(annotations);
    }
    
    public DotName name() {
        return this.name;
    }
    
    public abstract Kind kind();
    
    public ClassType asClassType() {
        throw new IllegalArgumentException("Not a class type!");
    }
    
    public ParameterizedType asParameterizedType() {
        throw new IllegalArgumentException("Not a parameterized type!");
    }
    
    public TypeVariable asTypeVariable() {
        throw new IllegalArgumentException("Not a type variable!");
    }
    
    public TypeVariableReference asTypeVariableReference() {
        throw new IllegalArgumentException("Not a type variable reference!");
    }
    
    public ArrayType asArrayType() {
        throw new IllegalArgumentException("Not an array type!");
    }
    
    public WildcardType asWildcardType() {
        throw new IllegalArgumentException("Not a wildcard type!");
    }
    
    public UnresolvedTypeVariable asUnresolvedTypeVariable() {
        throw new IllegalArgumentException("Not an unresolved type variable!");
    }
    
    public PrimitiveType asPrimitiveType() {
        throw new IllegalArgumentException("Not a primitive type!");
    }
    
    public VoidType asVoidType() {
        throw new IllegalArgumentException("Not a void type!");
    }
    
    AnnotationInstance[] annotationArray() {
        return this.annotations;
    }
    
    public final boolean hasAnnotation(final DotName name) {
        return this.annotation(name) != null;
    }
    
    public final AnnotationInstance annotation(final DotName name) {
        return AnnotationInstance.binarySearch(this.annotations, name);
    }
    
    public final List<AnnotationInstance> annotationsWithRepeatable(final DotName name, final IndexView index) {
        if (index == null) {
            throw new IllegalArgumentException("Index must not be null");
        }
        final List<AnnotationInstance> instances = new ArrayList<AnnotationInstance>();
        final AnnotationInstance declaredInstance = this.annotation(name);
        if (declaredInstance != null) {
            instances.add(declaredInstance);
        }
        final ClassInfo annotationClass = index.getClassByName(name);
        if (annotationClass == null) {
            throw new IllegalArgumentException("Index does not contain the annotation definition: " + name);
        }
        if (!annotationClass.isAnnotation()) {
            throw new IllegalArgumentException("Not an annotation type: " + annotationClass);
        }
        final AnnotationInstance repeatable = annotationClass.declaredAnnotation(DotName.REPEATABLE_NAME);
        if (repeatable != null) {
            final Type containingType = repeatable.value().asClass();
            final AnnotationInstance container = this.annotation(containingType.name());
            if (container != null) {
                for (final AnnotationInstance nestedInstance : container.value().asNestedArray()) {
                    instances.add(AnnotationInstance.create(nestedInstance, container.target()));
                }
            }
        }
        return Collections.unmodifiableList((List<? extends AnnotationInstance>)instances);
    }
    
    public List<AnnotationInstance> annotations() {
        return new ImmutableArrayList<AnnotationInstance>(this.annotations);
    }
    
    Type addAnnotation(final AnnotationInstance annotation) {
        final AnnotationTarget target = annotation.target();
        if (target != null) {
            throw new IllegalArgumentException("Invalid target type");
        }
        final AnnotationInstance[] newAnnotations = Arrays.copyOf(this.annotations, this.annotations.length + 1);
        newAnnotations[newAnnotations.length - 1] = annotation;
        return this.copyType(newAnnotations);
    }
    
    abstract Type copyType(final AnnotationInstance[] p0);
    
    @Override
    public String toString() {
        return this.toString(false);
    }
    
    String toString(final boolean simple) {
        final StringBuilder builder = new StringBuilder();
        final String packagePrefix = this.name.packagePrefix();
        if (packagePrefix != null) {
            builder.append(packagePrefix).append('.');
        }
        this.appendAnnotations(builder);
        builder.append(this.name.withoutPackagePrefix());
        return builder.toString();
    }
    
    void appendAnnotations(final StringBuilder builder) {
        final AnnotationInstance[] annotations = this.annotations;
        if (annotations.length > 0) {
            for (final AnnotationInstance instance : annotations) {
                builder.append(instance.toString(true)).append(' ');
            }
        }
    }
    
    @Override
    public String descriptor(final Function<String, Type> typeVariableSubstitution) {
        final StringBuilder result = new StringBuilder();
        DescriptorReconstruction.typeDescriptor(this, typeVariableSubstitution, result);
        return result.toString();
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Type type = (Type)o;
        return this.name.equals(type.name) && Arrays.equals(this.annotations, type.annotations);
    }
    
    @Override
    public int hashCode() {
        int result = this.name.hashCode();
        result = 31 * result + Arrays.hashCode(this.annotations);
        return result;
    }
    
    boolean internEquals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Type type = (Type)o;
        return this.name.equals(type.name) && Arrays.equals(this.annotations, type.annotations);
    }
    
    int internHashCode() {
        int result = this.name.hashCode();
        result = 31 * result + Arrays.hashCode(this.annotations);
        return result;
    }
    
    static {
        EMPTY_ARRAY = new Type[0];
        EMPTY_ANNOTATIONS = new AnnotationInstance[0];
    }
    
    public enum Kind
    {
        CLASS, 
        ARRAY, 
        PRIMITIVE, 
        VOID, 
        TYPE_VARIABLE, 
        UNRESOLVED_TYPE_VARIABLE, 
        WILDCARD_TYPE, 
        PARAMETERIZED_TYPE, 
        TYPE_VARIABLE_REFERENCE;
        
        public static Kind fromOrdinal(final int ordinal) {
            switch (ordinal) {
                case 0: {
                    return Kind.CLASS;
                }
                case 1: {
                    return Kind.ARRAY;
                }
                case 2: {
                    return Kind.PRIMITIVE;
                }
                default: {
                    return Kind.VOID;
                }
                case 4: {
                    return Kind.TYPE_VARIABLE;
                }
                case 5: {
                    return Kind.UNRESOLVED_TYPE_VARIABLE;
                }
                case 6: {
                    return Kind.WILDCARD_TYPE;
                }
                case 7: {
                    return Kind.PARAMETERIZED_TYPE;
                }
                case 8: {
                    return Kind.TYPE_VARIABLE_REFERENCE;
                }
            }
        }
    }
    
    abstract static class Builder<THIS extends Builder<THIS>>
    {
        protected final DotName name;
        protected final List<AnnotationInstance> annotations;
        
        protected Builder(final DotName name) {
            this.name = Objects.requireNonNull(name);
            this.annotations = new ArrayList<AnnotationInstance>();
        }
        
        protected THIS self() {
            return (THIS)this;
        }
        
        protected AnnotationInstance[] annotationsArray() {
            return (AnnotationInstance[])(this.annotations.isEmpty() ? null : ((AnnotationInstance[])this.annotations.toArray(AnnotationInstance.EMPTY_ARRAY)));
        }
        
        public THIS addAnnotation(final AnnotationInstance annotation) {
            this.annotations.add(Objects.requireNonNull(annotation));
            return this.self();
        }
    }
}
