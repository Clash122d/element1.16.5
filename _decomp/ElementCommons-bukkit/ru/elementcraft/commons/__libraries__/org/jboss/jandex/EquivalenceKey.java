// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.jandex;

import java.util.Locale;
import java.util.HashSet;
import java.util.Arrays;
import java.util.Objects;
import java.util.Iterator;
import java.util.StringJoiner;
import java.util.Set;

public abstract class EquivalenceKey
{
    public static EquivalenceKey of(final AnnotationTarget annotationTarget) {
        if (annotationTarget == null) {
            return null;
        }
        if (annotationTarget.isDeclaration()) {
            return of(annotationTarget.asDeclaration());
        }
        if (annotationTarget.kind() == AnnotationTarget.Kind.TYPE) {
            return of(annotationTarget.asType());
        }
        throw new IllegalArgumentException("Unknown annotation target: " + annotationTarget);
    }
    
    public static DeclarationEquivalenceKey of(final Declaration declaration) {
        if (declaration == null) {
            return null;
        }
        switch (declaration.kind()) {
            case CLASS: {
                return of(declaration.asClass());
            }
            case METHOD: {
                return of(declaration.asMethod());
            }
            case METHOD_PARAMETER: {
                return of(declaration.asMethodParameter());
            }
            case FIELD: {
                return of(declaration.asField());
            }
            case RECORD_COMPONENT: {
                return of(declaration.asRecordComponent());
            }
            default: {
                throw new IllegalArgumentException("Unknown declaration: " + declaration);
            }
        }
    }
    
    public static ClassEquivalenceKey of(final ClassInfo clazz) {
        if (clazz == null) {
            return null;
        }
        return new ClassEquivalenceKey(clazz.name());
    }
    
    public static MethodEquivalenceKey of(final MethodInfo method) {
        if (method == null) {
            return null;
        }
        return new MethodEquivalenceKey(method.declaringClass().name(), method.methodInternal().nameBytes(), of(method.methodInternal().parameterTypesArray()), of(method.returnType()));
    }
    
    public static MethodParameterEquivalenceKey of(final MethodParameterInfo parameter) {
        if (parameter == null) {
            return null;
        }
        return new MethodParameterEquivalenceKey(of(parameter.method()), parameter.position());
    }
    
    public static FieldEquivalenceKey of(final FieldInfo field) {
        if (field == null) {
            return null;
        }
        return new FieldEquivalenceKey(field.declaringClass().name(), field.fieldInternal().nameBytes(), of(field.type()));
    }
    
    public static RecordComponentEquivalenceKey of(final RecordComponentInfo recordComponent) {
        if (recordComponent == null) {
            return null;
        }
        return new RecordComponentEquivalenceKey(recordComponent.declaringClass().name(), recordComponent.recordComponentInternal().nameBytes(), of(recordComponent.type()));
    }
    
    public static TypeEquivalenceKey of(final TypeTarget typeTarget) {
        if (typeTarget == null) {
            return null;
        }
        return of(typeTarget.target());
    }
    
    public static TypeEquivalenceKey of(final Type type) {
        if (type == null) {
            return null;
        }
        switch (type.kind()) {
            case ARRAY: {
                return new ArrayTypeEquivalenceKey(of(type.asArrayType().constituent()), type.asArrayType().dimensions());
            }
            case CLASS: {
                return new ClassTypeEquivalenceKey(type.asClassType().name());
            }
            case PARAMETERIZED_TYPE: {
                return new ParameterizedTypeEquivalenceKey(type.asParameterizedType().name(), of(type.asParameterizedType().argumentsArray()));
            }
            case PRIMITIVE: {
                return new PrimitiveTypeEquivalenceKey(type.asPrimitiveType().primitive());
            }
            case TYPE_VARIABLE: {
                return new TypeVariableEquivalenceKey(type.asTypeVariable().identifier(), of(type.asTypeVariable().boundArray()));
            }
            case TYPE_VARIABLE_REFERENCE: {
                return new TypeVariableReferenceEquivalenceKey(type.asTypeVariableReference().identifier());
            }
            case UNRESOLVED_TYPE_VARIABLE: {
                return new UnresolvedTypeVariableEquivalenceKey(type.asUnresolvedTypeVariable().identifier());
            }
            case VOID: {
                return VoidTypeEquivalenceKey.SINGLETON;
            }
            case WILDCARD_TYPE: {
                return new WildcardTypeEquivalenceKey(of(type.asWildcardType().bound()), type.asWildcardType().isExtends(), type.asWildcardType().hasImplicitObjectBound());
            }
            default: {
                throw new IllegalArgumentException("Unknown type: " + type);
            }
        }
    }
    
    private static TypeEquivalenceKey[] of(final Type[] types) {
        final TypeEquivalenceKey[] result = new TypeEquivalenceKey[types.length];
        for (int i = 0; i < types.length; ++i) {
            result[i] = of(types[i]);
        }
        return result;
    }
    
    private EquivalenceKey() {
    }
    
    String toStringWithWhere(final Set<TypeVariableEquivalenceKey> typeVariables) {
        return this.toString();
    }
    
    private static String toStringWhereClause(final Set<TypeVariableEquivalenceKey> typeVariables) {
        if (typeVariables == null || typeVariables.isEmpty()) {
            return "";
        }
        final StringJoiner typeVariablesJoiner = new StringJoiner(", ");
        for (final TypeVariableEquivalenceKey typeVariable : typeVariables) {
            typeVariablesJoiner.add(typeVariable.toString());
        }
        return " where " + typeVariablesJoiner;
    }
    
    public abstract static class DeclarationEquivalenceKey extends EquivalenceKey
    {
        private DeclarationEquivalenceKey() {
            super(null);
        }
    }
    
    public static final class ClassEquivalenceKey extends DeclarationEquivalenceKey
    {
        private final DotName className;
        
        private ClassEquivalenceKey(final DotName className) {
            this.className = className;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (!(o instanceof ClassEquivalenceKey)) {
                return false;
            }
            final ClassEquivalenceKey that = (ClassEquivalenceKey)o;
            return Objects.equals(this.className, that.className);
        }
        
        @Override
        public int hashCode() {
            return Objects.hash(this.className);
        }
        
        @Override
        public String toString() {
            return "class " + this.className.toString();
        }
    }
    
    public static final class MethodEquivalenceKey extends DeclarationEquivalenceKey
    {
        private final DotName className;
        private final byte[] methodName;
        private final TypeEquivalenceKey[] parameterTypes;
        private final TypeEquivalenceKey returnType;
        
        private MethodEquivalenceKey(final DotName className, final byte[] methodName, final TypeEquivalenceKey[] parameterTypes, final TypeEquivalenceKey returnType) {
            this.className = className;
            this.methodName = methodName;
            this.parameterTypes = parameterTypes;
            this.returnType = returnType;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (!(o instanceof MethodEquivalenceKey)) {
                return false;
            }
            final MethodEquivalenceKey that = (MethodEquivalenceKey)o;
            return Objects.equals(this.className, that.className) && Arrays.equals(this.methodName, that.methodName) && Arrays.equals(this.parameterTypes, that.parameterTypes) && Objects.equals(this.returnType, that.returnType);
        }
        
        @Override
        public int hashCode() {
            int result = Objects.hash(this.className, this.returnType);
            result = 31 * result + Arrays.hashCode(this.methodName);
            result = 31 * result + Arrays.hashCode(this.parameterTypes);
            return result;
        }
        
        @Override
        public String toString() {
            final Set<TypeVariableEquivalenceKey> typeVariables = new HashSet<TypeVariableEquivalenceKey>();
            final StringJoiner parameterTypesJoiner = new StringJoiner(", ", "(", ")");
            for (final TypeEquivalenceKey parameterType : this.parameterTypes) {
                parameterTypesJoiner.add(parameterType.toStringWithWhere(typeVariables));
            }
            return "method " + this.className + "#" + Utils.fromUTF8(this.methodName) + parameterTypesJoiner + " -> " + this.returnType.toStringWithWhere(typeVariables) + toStringWhereClause(typeVariables);
        }
    }
    
    public static final class MethodParameterEquivalenceKey extends DeclarationEquivalenceKey
    {
        private final MethodEquivalenceKey method;
        private final short position;
        
        private MethodParameterEquivalenceKey(final MethodEquivalenceKey method, final short position) {
            this.method = method;
            this.position = position;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (!(o instanceof MethodParameterEquivalenceKey)) {
                return false;
            }
            final MethodParameterEquivalenceKey that = (MethodParameterEquivalenceKey)o;
            return this.position == that.position && Objects.equals(this.method, that.method);
        }
        
        @Override
        public int hashCode() {
            return Objects.hash(this.method, this.position);
        }
        
        @Override
        public String toString() {
            return "parameter " + this.position + " of " + this.method;
        }
    }
    
    public static final class FieldEquivalenceKey extends DeclarationEquivalenceKey
    {
        private final DotName className;
        private final byte[] fieldName;
        private final TypeEquivalenceKey type;
        
        private FieldEquivalenceKey(final DotName className, final byte[] fieldName, final TypeEquivalenceKey type) {
            this.className = className;
            this.fieldName = fieldName;
            this.type = type;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (!(o instanceof FieldEquivalenceKey)) {
                return false;
            }
            final FieldEquivalenceKey that = (FieldEquivalenceKey)o;
            return Objects.equals(this.className, that.className) && Arrays.equals(this.fieldName, that.fieldName) && Objects.equals(this.type, that.type);
        }
        
        @Override
        public int hashCode() {
            int result = Objects.hash(this.className, this.type);
            result = 31 * result + Arrays.hashCode(this.fieldName);
            return result;
        }
        
        @Override
        public String toString() {
            final Set<TypeVariableEquivalenceKey> typeVariables = new HashSet<TypeVariableEquivalenceKey>();
            return "field " + this.className + "#" + Utils.fromUTF8(this.fieldName) + " of type " + this.type.toStringWithWhere(typeVariables) + toStringWhereClause(typeVariables);
        }
    }
    
    public static final class RecordComponentEquivalenceKey extends DeclarationEquivalenceKey
    {
        private final DotName className;
        private final byte[] recordComponentName;
        private final TypeEquivalenceKey type;
        
        private RecordComponentEquivalenceKey(final DotName className, final byte[] recordComponentName, final TypeEquivalenceKey type) {
            this.className = className;
            this.recordComponentName = recordComponentName;
            this.type = type;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (!(o instanceof RecordComponentEquivalenceKey)) {
                return false;
            }
            final RecordComponentEquivalenceKey that = (RecordComponentEquivalenceKey)o;
            return Objects.equals(this.className, that.className) && Arrays.equals(this.recordComponentName, that.recordComponentName) && Objects.equals(this.type, that.type);
        }
        
        @Override
        public int hashCode() {
            int result = Objects.hash(this.className, this.type);
            result = 31 * result + Arrays.hashCode(this.recordComponentName);
            return result;
        }
        
        @Override
        public String toString() {
            final Set<TypeVariableEquivalenceKey> typeVariables = new HashSet<TypeVariableEquivalenceKey>();
            return "record component " + this.className + "#" + Utils.fromUTF8(this.recordComponentName) + " of type " + this.type.toStringWithWhere(typeVariables) + toStringWhereClause(typeVariables);
        }
    }
    
    public abstract static class TypeEquivalenceKey extends EquivalenceKey
    {
        private TypeEquivalenceKey() {
            super(null);
        }
    }
    
    public static final class ArrayTypeEquivalenceKey extends TypeEquivalenceKey
    {
        private final TypeEquivalenceKey constituent;
        private final int dimensions;
        
        private ArrayTypeEquivalenceKey(final TypeEquivalenceKey constituent, final int dimensions) {
            this.constituent = constituent;
            this.dimensions = dimensions;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (!(o instanceof ArrayTypeEquivalenceKey)) {
                return false;
            }
            final ArrayTypeEquivalenceKey that = (ArrayTypeEquivalenceKey)o;
            return this.dimensions == that.dimensions && Objects.equals(this.constituent, that.constituent);
        }
        
        @Override
        public int hashCode() {
            return Objects.hash(this.constituent, this.dimensions);
        }
        
        @Override
        public String toString() {
            final Set<TypeVariableEquivalenceKey> typeVariables = new HashSet<TypeVariableEquivalenceKey>();
            final StringBuilder result = new StringBuilder();
            result.append(this.constituent.toStringWithWhere(typeVariables));
            for (int i = 0; i < this.dimensions; ++i) {
                result.append("[]");
            }
            return (Object)result + toStringWhereClause(typeVariables);
        }
        
        @Override
        String toStringWithWhere(final Set<TypeVariableEquivalenceKey> typeVariables) {
            final StringBuilder result = new StringBuilder();
            result.append(this.constituent.toStringWithWhere(typeVariables));
            for (int i = 0; i < this.dimensions; ++i) {
                result.append("[]");
            }
            return result.toString();
        }
    }
    
    public static final class ClassTypeEquivalenceKey extends TypeEquivalenceKey
    {
        private final DotName name;
        
        private ClassTypeEquivalenceKey(final DotName name) {
            this.name = name;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (!(o instanceof ClassTypeEquivalenceKey)) {
                return false;
            }
            final ClassTypeEquivalenceKey that = (ClassTypeEquivalenceKey)o;
            return Objects.equals(this.name, that.name);
        }
        
        @Override
        public int hashCode() {
            return Objects.hash(this.name);
        }
        
        @Override
        public String toString() {
            return this.name.toString();
        }
    }
    
    public static final class ParameterizedTypeEquivalenceKey extends TypeEquivalenceKey
    {
        private final DotName genericClass;
        private final TypeEquivalenceKey[] typeArguments;
        
        private ParameterizedTypeEquivalenceKey(final DotName genericClass, final TypeEquivalenceKey[] typeArguments) {
            this.genericClass = genericClass;
            this.typeArguments = typeArguments;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (!(o instanceof ParameterizedTypeEquivalenceKey)) {
                return false;
            }
            final ParameterizedTypeEquivalenceKey that = (ParameterizedTypeEquivalenceKey)o;
            return Objects.equals(this.genericClass, that.genericClass) && Arrays.equals(this.typeArguments, that.typeArguments);
        }
        
        @Override
        public int hashCode() {
            int result = Objects.hash(this.genericClass);
            result = 31 * result + Arrays.hashCode(this.typeArguments);
            return result;
        }
        
        @Override
        public String toString() {
            final Set<TypeVariableEquivalenceKey> typeVariables = new HashSet<TypeVariableEquivalenceKey>();
            final StringJoiner typeArgumentsJoiner = new StringJoiner(", ", "<", ">");
            for (final TypeEquivalenceKey typeArgument : this.typeArguments) {
                typeArgumentsJoiner.add(typeArgument.toStringWithWhere(typeVariables));
            }
            return this.genericClass + typeArgumentsJoiner.toString() + toStringWhereClause(typeVariables);
        }
        
        @Override
        String toStringWithWhere(final Set<TypeVariableEquivalenceKey> typeVariables) {
            final StringJoiner typeArgumentsJoiner = new StringJoiner(", ", "<", ">");
            for (final TypeEquivalenceKey typeArgument : this.typeArguments) {
                typeArgumentsJoiner.add(typeArgument.toStringWithWhere(typeVariables));
            }
            return this.genericClass + typeArgumentsJoiner.toString();
        }
    }
    
    public static final class PrimitiveTypeEquivalenceKey extends TypeEquivalenceKey
    {
        private final PrimitiveType.Primitive kind;
        
        private PrimitiveTypeEquivalenceKey(final PrimitiveType.Primitive kind) {
            this.kind = kind;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (!(o instanceof PrimitiveTypeEquivalenceKey)) {
                return false;
            }
            final PrimitiveTypeEquivalenceKey that = (PrimitiveTypeEquivalenceKey)o;
            return this.kind == that.kind;
        }
        
        @Override
        public int hashCode() {
            return Objects.hash(this.kind);
        }
        
        @Override
        public String toString() {
            return this.kind.name().toLowerCase(Locale.ROOT);
        }
    }
    
    public static final class TypeVariableEquivalenceKey extends TypeEquivalenceKey
    {
        private final String name;
        private final TypeEquivalenceKey[] bounds;
        
        private TypeVariableEquivalenceKey(final String name, final TypeEquivalenceKey[] bounds) {
            this.name = name;
            this.bounds = bounds;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (!(o instanceof TypeVariableEquivalenceKey)) {
                return false;
            }
            final TypeVariableEquivalenceKey that = (TypeVariableEquivalenceKey)o;
            return Objects.equals(this.name, that.name) && Arrays.equals(this.bounds, that.bounds);
        }
        
        @Override
        public int hashCode() {
            int result = Objects.hash(this.name);
            result = 31 * result + Arrays.hashCode(this.bounds);
            return result;
        }
        
        @Override
        public String toString() {
            if (this.bounds.length == 0) {
                return this.name;
            }
            final StringJoiner boundsJoiner = new StringJoiner(" & ");
            for (final TypeEquivalenceKey bound : this.bounds) {
                boundsJoiner.add(bound.toString());
            }
            return this.name + " extends " + boundsJoiner;
        }
        
        @Override
        String toStringWithWhere(final Set<TypeVariableEquivalenceKey> typeVariables) {
            typeVariables.add(this);
            return this.name;
        }
    }
    
    public static final class TypeVariableReferenceEquivalenceKey extends TypeEquivalenceKey
    {
        private final String name;
        
        private TypeVariableReferenceEquivalenceKey(final String name) {
            this.name = name;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (!(o instanceof TypeVariableReferenceEquivalenceKey)) {
                return false;
            }
            final TypeVariableReferenceEquivalenceKey that = (TypeVariableReferenceEquivalenceKey)o;
            return Objects.equals(this.name, that.name);
        }
        
        @Override
        public int hashCode() {
            return Objects.hash(this.name);
        }
        
        @Override
        public String toString() {
            return this.name;
        }
    }
    
    public static final class UnresolvedTypeVariableEquivalenceKey extends TypeEquivalenceKey
    {
        private final String name;
        
        private UnresolvedTypeVariableEquivalenceKey(final String name) {
            this.name = name;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (!(o instanceof UnresolvedTypeVariableEquivalenceKey)) {
                return false;
            }
            final UnresolvedTypeVariableEquivalenceKey that = (UnresolvedTypeVariableEquivalenceKey)o;
            return Objects.equals(this.name, that.name);
        }
        
        @Override
        public int hashCode() {
            return Objects.hash(this.name);
        }
        
        @Override
        public String toString() {
            return this.name;
        }
    }
    
    public static final class VoidTypeEquivalenceKey extends TypeEquivalenceKey
    {
        private static final VoidTypeEquivalenceKey SINGLETON;
        
        private VoidTypeEquivalenceKey() {
        }
        
        @Override
        public String toString() {
            return "void";
        }
        
        static {
            SINGLETON = new VoidTypeEquivalenceKey();
        }
    }
    
    public static final class WildcardTypeEquivalenceKey extends TypeEquivalenceKey
    {
        private final TypeEquivalenceKey bound;
        private final boolean isExtends;
        private final boolean hasImplicitObjectBound;
        
        private WildcardTypeEquivalenceKey(final TypeEquivalenceKey bound, final boolean isExtends, final boolean hasImplicitObjectBound) {
            this.bound = bound;
            this.isExtends = isExtends;
            this.hasImplicitObjectBound = hasImplicitObjectBound;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (!(o instanceof WildcardTypeEquivalenceKey)) {
                return false;
            }
            final WildcardTypeEquivalenceKey that = (WildcardTypeEquivalenceKey)o;
            return this.isExtends == that.isExtends && this.hasImplicitObjectBound == that.hasImplicitObjectBound && Objects.equals(this.bound, that.bound);
        }
        
        @Override
        public int hashCode() {
            return Objects.hash(this.bound, this.isExtends, this.hasImplicitObjectBound);
        }
        
        @Override
        public String toString() {
            if (this.bound == null || this.hasImplicitObjectBound) {
                return "?";
            }
            if (this.isExtends) {
                return "? extends " + this.bound;
            }
            return "? super " + this.bound;
        }
    }
}
