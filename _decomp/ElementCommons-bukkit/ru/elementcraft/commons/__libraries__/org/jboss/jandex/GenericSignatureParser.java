// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.jandex;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.ArrayList;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Deque;
import java.util.Map;

class GenericSignatureParser
{
    private static final WildcardType UNBOUNDED_WILDCARD;
    private String signature;
    private int pos;
    private NameTable names;
    private Map<String, TypeVariable> typeParameters;
    private Map<String, TypeVariable> elementTypeParameters;
    private Map<String, TypeVariable> classTypeParameters;
    private DotName currentClassName;
    private Deque<TypeVariable> typeVariableStack;
    
    GenericSignatureParser(final NameTable names) {
        this.elementTypeParameters = new HashMap<String, TypeVariable>();
        this.classTypeParameters = new HashMap<String, TypeVariable>();
        this.typeVariableStack = new ArrayDeque<TypeVariable>();
        names.intern(DotName.OBJECT_NAME, '/');
        this.names = names;
    }
    
    void beforeNewClass(final DotName className) {
        this.currentClassName = className;
        this.classTypeParameters.clear();
        this.elementTypeParameters.clear();
    }
    
    void beforeNewElement() {
        this.elementTypeParameters.clear();
    }
    
    ClassSignature parseClassSignature(final String signature, final DotName className) {
        this.beforeNewClass(className);
        this.signature = signature;
        this.typeParameters = this.classTypeParameters;
        this.pos = 0;
        final Type[] parameters = this.parseTypeParameters();
        final Type superClass = this.names.intern(this.parseClassTypeSignature());
        final int end = signature.length();
        final List<Type> interfaces = new ArrayList<Type>();
        while (this.pos < end) {
            interfaces.add(this.names.intern(this.parseClassTypeSignature()));
        }
        final Type[] intfArray = this.names.intern(interfaces.toArray(new Type[interfaces.size()]));
        return new ClassSignature(parameters, superClass, intfArray);
    }
    
    private void expect(final char c) {
        if (this.signature.charAt(this.pos++) != c) {
            throw new IllegalArgumentException("Expected character '" + c + "' at position " + (this.pos - 1));
        }
    }
    
    Type parseFieldSignature(final String signature) {
        this.beforeNewElement();
        this.signature = signature;
        this.typeParameters = this.elementTypeParameters;
        this.pos = 0;
        return this.parseJavaType();
    }
    
    MethodSignature parseMethodSignature(final String signature) {
        this.beforeNewElement();
        this.signature = signature;
        this.typeParameters = this.elementTypeParameters;
        this.pos = 0;
        final Type[] typeParameters = this.parseTypeParameters();
        this.expect('(');
        final List<Type> parameters = new ArrayList<Type>();
        while (signature.charAt(this.pos) != ')') {
            final Type type = this.parseJavaType();
            if (type == null) {
                throw new IllegalArgumentException("Corrupted argument, or unclosed brace at: " + this.pos);
            }
            parameters.add(type);
        }
        ++this.pos;
        final Type returnType = this.parseReturnType();
        final List<Type> exceptions = new ArrayList<Type>();
        while (this.pos < signature.length()) {
            this.expect('^');
            exceptions.add(this.parseReferenceType());
        }
        final Type[] exceptionsArray = this.names.intern(exceptions.toArray(new Type[exceptions.size()]));
        final Type[] types = this.names.intern(parameters.toArray(new Type[parameters.size()]));
        return new MethodSignature(typeParameters, types, returnType, exceptionsArray);
    }
    
    private Type parseClassTypeSignature() {
        final String signature = this.signature;
        DotName name = this.parseName();
        Type[] types = this.parseTypeArguments();
        Type type = null;
        if (types.length > 0) {
            type = new ParameterizedType(name, types, null);
        }
        while (signature.charAt(this.pos) == '.') {
            final int mark = ++this.pos;
            final int suffixEnd = this.advanceNameEnd();
            name = this.names.wrap(name, signature.substring(mark, suffixEnd), true);
            types = this.parseTypeArguments();
            if (type == null && types.length > 0) {
                type = this.names.intern(new ClassType(name.prefix()));
            }
            if (type != null) {
                type = this.names.intern(new ParameterizedType(name, types, type));
            }
        }
        ++this.pos;
        return (type != null) ? type : this.names.intern(new ClassType(name));
    }
    
    private Type[] parseTypeArguments() {
        return this.parseTypeList(true);
    }
    
    private Type[] parseTypeParameters() {
        return this.parseTypeList(false);
    }
    
    private Type[] parseTypeList(final boolean argument) {
        final String signature = this.signature;
        if (signature.charAt(this.pos) != '<') {
            return Type.EMPTY_ARRAY;
        }
        ++this.pos;
        final ArrayList<Type> types = new ArrayList<Type>();
        while (true) {
            final Type t = argument ? this.parseTypeArgument() : this.parseTypeParameter();
            if (t == null) {
                break;
            }
            types.add(t);
        }
        if (!argument) {
            this.resolveTypeList(types);
        }
        return this.names.intern(types.toArray(new Type[types.size()]));
    }
    
    private Type parseTypeArgument() {
        final char c = this.signature.charAt(this.pos++);
        switch (c) {
            case '>': {
                return null;
            }
            case '*': {
                return GenericSignatureParser.UNBOUNDED_WILDCARD;
            }
            case '-': {
                return this.parseWildCard(false);
            }
            case '+': {
                return this.parseWildCard(true);
            }
            default: {
                --this.pos;
                return this.parseReferenceType();
            }
        }
    }
    
    private Type parseWildCard(final boolean isExtends) {
        final Type bound = this.parseReferenceType();
        return new WildcardType(bound, isExtends);
    }
    
    private Type parseTypeParameter() {
        final int start = this.pos;
        final String signature = this.signature;
        if (signature.charAt(start) == '>') {
            ++this.pos;
            return null;
        }
        final int bound = this.advancePast(':');
        final String name = this.names.intern(signature.substring(start, bound));
        this.typeParameters.put(name, null);
        final ArrayList<Type> bounds = new ArrayList<Type>();
        if (signature.charAt(this.pos) != ':') {
            bounds.add(this.parseReferenceType());
        }
        boolean implicitObjectBound = false;
        while (signature.charAt(this.pos) == ':') {
            ++this.pos;
            if (bounds.size() == 0) {
                implicitObjectBound = true;
            }
            bounds.add(this.parseReferenceType());
        }
        final TypeVariable type = new TypeVariable(name, bounds.toArray(new Type[bounds.size()]), null, implicitObjectBound);
        this.typeParameters.put(name, type);
        return type;
    }
    
    private Type parseReturnType() {
        if (this.signature.charAt(this.pos) == 'V') {
            ++this.pos;
            return VoidType.VOID;
        }
        return this.parseJavaType();
    }
    
    private Type parseReferenceType() {
        final int mark = this.pos;
        final char c = this.signature.charAt(mark);
        Type type = null;
        switch (c) {
            case 'T': {
                type = this.parseTypeVariable();
                break;
            }
            case 'L': {
                type = this.parseClassTypeSignature();
                break;
            }
            case '[': {
                type = this.parseArrayType();
                break;
            }
            default: {
                return null;
            }
        }
        return this.names.intern(type);
    }
    
    private Type parseArrayType() {
        final int mark = this.pos;
        final int last = this.advanceNot('[');
        return new ArrayType(this.parseJavaType(), last - mark);
    }
    
    private Type parseTypeVariable() {
        final String name = this.names.intern(this.signature.substring(this.pos + 1, this.advancePast(';')));
        final Type type = this.resolveType(name);
        return (type == null) ? new UnresolvedTypeVariable(name) : type;
    }
    
    private void resolveTypeList(final ArrayList<Type> list) {
        for (int size = list.size(), i = 0; i < size; ++i) {
            this.typeVariableStack.clear();
            final boolean isRecursive = this.isRecursive(list.get(i));
            final Type type = this.resolveType(list.get(i), isRecursive);
            if (type != null) {
                list.set(i, type);
                this.typeParameters.put(type.asTypeVariable().identifier(), type.asTypeVariable());
            }
        }
        for (int i = 0; i < list.size(); ++i) {
            this.typeVariableStack.clear();
            this.patchTypeVariableReferences(list.get(i));
        }
    }
    
    private TypeVariable findOnTypeVariableStack(final String typeVariableIdentifier) {
        for (final TypeVariable typeVariable : this.typeVariableStack) {
            if (typeVariable.identifier().equals(typeVariableIdentifier)) {
                return typeVariable;
            }
        }
        return null;
    }
    
    private boolean isRecursive(final Type type) {
        if (type.kind() == Type.Kind.TYPE_VARIABLE_REFERENCE) {
            return this.findOnTypeVariableStack(type.asTypeVariableReference().identifier()) != null;
        }
        if (type.kind() == Type.Kind.UNRESOLVED_TYPE_VARIABLE) {
            final String unresolvedIdentifier = type.asUnresolvedTypeVariable().identifier();
            if (this.findOnTypeVariableStack(unresolvedIdentifier) != null) {
                return true;
            }
            if (this.typeParameters.containsKey(unresolvedIdentifier)) {
                return this.isRecursive(this.typeParameters.get(unresolvedIdentifier));
            }
        }
        else if (type.kind() == Type.Kind.TYPE_VARIABLE) {
            if (this.findOnTypeVariableStack(type.asTypeVariable().identifier()) != null) {
                return true;
            }
            this.typeVariableStack.push(type.asTypeVariable());
            final Type[] bounds = type.asTypeVariable().boundArray();
            for (int i = 0; i < bounds.length; ++i) {
                if (this.isRecursive(bounds[i])) {
                    return true;
                }
            }
            this.typeVariableStack.pop();
        }
        else if (type.kind() == Type.Kind.PARAMETERIZED_TYPE) {
            if (type.asParameterizedType().owner() != null && this.isRecursive(type.asParameterizedType().owner())) {
                return true;
            }
            final Type[] typeArguments = type.asParameterizedType().argumentsArray();
            for (int i = 0; i < typeArguments.length; ++i) {
                if (this.isRecursive(typeArguments[i])) {
                    return true;
                }
            }
        }
        else {
            if (type.kind() == Type.Kind.WILDCARD_TYPE) {
                return this.isRecursive(type.asWildcardType().bound());
            }
            if (type.kind() == Type.Kind.ARRAY) {
                return this.isRecursive(type.asArrayType().component());
            }
        }
        return false;
    }
    
    private Type resolveType(final Type type, final boolean isRecursive) {
        if (type.kind() == Type.Kind.UNRESOLVED_TYPE_VARIABLE) {
            final String identifier = type.asUnresolvedTypeVariable().identifier();
            if (isRecursive && this.typeParameters.containsKey(identifier)) {
                return new TypeVariableReference(identifier, this.currentClassName);
            }
            if (this.elementTypeParameters.containsKey(identifier)) {
                return this.elementTypeParameters.get(identifier);
            }
            if (this.classTypeParameters.containsKey(identifier)) {
                return this.classTypeParameters.get(identifier);
            }
        }
        else if (type.kind() == Type.Kind.TYPE_VARIABLE) {
            TypeVariable variable = type.asTypeVariable();
            final Type[] bounds = variable.boundArray();
            for (int i = 0; i < bounds.length; ++i) {
                final Type newBound = this.resolveType(bounds[i], isRecursive);
                if (newBound != null && newBound != bounds[i]) {
                    variable = variable.copyType(i, newBound);
                }
            }
            if (variable != type) {
                return variable;
            }
        }
        else if (type.kind() == Type.Kind.PARAMETERIZED_TYPE) {
            ParameterizedType parameterized = type.asParameterizedType();
            if (parameterized.owner() != null) {
                final Type newOwner = this.resolveType(parameterized.owner(), isRecursive);
                if (newOwner != null && newOwner != parameterized.owner()) {
                    parameterized = parameterized.copyType(newOwner);
                }
            }
            final Type[] typeArguments = parameterized.argumentsArray();
            for (int i = 0; i < typeArguments.length; ++i) {
                final Type newTypeArgument = this.resolveType(typeArguments[i], isRecursive);
                if (newTypeArgument != null && newTypeArgument != typeArguments[i]) {
                    parameterized = parameterized.copyType(i, newTypeArgument);
                }
            }
            if (parameterized != type) {
                return parameterized;
            }
        }
        else if (type.kind() == Type.Kind.WILDCARD_TYPE) {
            final WildcardType wildcard = type.asWildcardType();
            final Type newBound2 = this.resolveType(wildcard.bound(), isRecursive);
            if (newBound2 != null && newBound2 != wildcard.bound()) {
                return wildcard.copyType(newBound2);
            }
        }
        else if (type.kind() == Type.Kind.ARRAY) {
            final ArrayType array = type.asArrayType();
            final Type newComponent = this.resolveType(array.component(), isRecursive);
            if (newComponent != null && newComponent != array.component()) {
                return array.copyType(newComponent, array.dimensions());
            }
        }
        return null;
    }
    
    private void patchTypeVariableReferences(final Type type) {
        if (type.kind() == Type.Kind.TYPE_VARIABLE_REFERENCE) {
            final String identifier = type.asTypeVariableReference().identifier();
            final TypeVariable typeVariable = this.findOnTypeVariableStack(identifier);
            if (typeVariable != null) {
                type.asTypeVariableReference().setTarget(typeVariable);
                return;
            }
            final TypeVariable typeParameter = this.typeParameters.get(identifier);
            if (typeParameter != null) {
                type.asTypeVariableReference().setTarget(typeParameter);
            }
        }
        else if (type.kind() == Type.Kind.TYPE_VARIABLE) {
            this.typeVariableStack.push(type.asTypeVariable());
            final Type[] bounds = type.asTypeVariable().boundArray();
            for (int i = 0; i < bounds.length; ++i) {
                this.patchTypeVariableReferences(bounds[i]);
            }
            this.typeVariableStack.pop();
        }
        else if (type.kind() == Type.Kind.PARAMETERIZED_TYPE) {
            if (type.asParameterizedType().owner() != null) {
                this.patchTypeVariableReferences(type.asParameterizedType().owner());
            }
            final Type[] typeArguments = type.asParameterizedType().argumentsArray();
            for (int i = 0; i < typeArguments.length; ++i) {
                this.patchTypeVariableReferences(typeArguments[i]);
            }
        }
        else if (type.kind() == Type.Kind.WILDCARD_TYPE) {
            this.patchTypeVariableReferences(type.asWildcardType().bound());
        }
        else if (type.kind() == Type.Kind.ARRAY) {
            this.patchTypeVariableReferences(type.asArrayType().component());
        }
    }
    
    private TypeVariable resolveType(final String identifier) {
        if (this.elementTypeParameters.containsKey(identifier)) {
            return this.elementTypeParameters.get(identifier);
        }
        return this.classTypeParameters.get(identifier);
    }
    
    private Type parseJavaType() {
        final Type type = PrimitiveType.decode(this.signature.charAt(this.pos));
        if (type != null) {
            ++this.pos;
            return type;
        }
        return this.parseReferenceType();
    }
    
    private int advancePast(final char c) {
        final int pos = this.signature.indexOf(c, this.pos);
        if (pos == -1) {
            throw new IllegalStateException("Corruption");
        }
        this.pos = pos + 1;
        return pos;
    }
    
    private int advanceNot(final char c) {
        while (this.signature.charAt(this.pos) == c) {
            ++this.pos;
        }
        return this.pos;
    }
    
    private DotName parseName() {
        int start = this.pos;
        final int end = this.advanceNameEnd();
        if (this.signature.charAt(start++) != 'L') {
            throw new IllegalArgumentException("Invalid signature, invalid class designator");
        }
        return this.names.convertToName(this.signature.substring(start, end), '/');
    }
    
    private int advanceNameEnd() {
        int end = this.pos;
        for (String signature = this.signature; end < signature.length(); ++end) {
            final char c = signature.charAt(end);
            if (c == '.' || c == '<' || c == ';') {
                return this.pos = end;
            }
        }
        throw new IllegalStateException("Corrupted name");
    }
    
    public static void main(final String[] args) throws IOException {
        final GenericSignatureParser parser = new GenericSignatureParser(new NameTable());
        final MethodSignature sig1 = parser.parseMethodSignature("<U:Ljava/lang/Foo;>(Ljava/lang/Class<TU;>;TU;)Ljava/lang/Class<+TU;>;");
    }
    
    static {
        UNBOUNDED_WILDCARD = new WildcardType(null, true);
    }
    
    static class ClassSignature
    {
        private final Type[] parameters;
        private final Type superClass;
        private final Type[] interfaces;
        
        private ClassSignature(final Type[] parameters, final Type superClass, final Type[] interfaces) {
            this.parameters = parameters;
            this.superClass = superClass;
            this.interfaces = interfaces;
        }
        
        Type[] parameters() {
            return this.parameters;
        }
        
        Type superClass() {
            return this.superClass;
        }
        
        Type[] interfaces() {
            return this.interfaces;
        }
        
        @Override
        public String toString() {
            final StringBuilder builder = new StringBuilder();
            if (this.parameters.length > 0) {
                builder.append('<');
                builder.append(this.parameters[0]);
                for (int i = 1; i < this.parameters.length; ++i) {
                    builder.append(", ").append(this.parameters[i]);
                }
                builder.append('>');
            }
            if (this.superClass.name() != DotName.OBJECT_NAME) {
                builder.append(" extends ").append(this.superClass);
            }
            if (this.interfaces.length > 0) {
                builder.append(" implements ").append(this.interfaces[0]);
                for (int i = 1; i < this.interfaces.length; ++i) {
                    builder.append(", ").append(this.interfaces[i]);
                }
            }
            return builder.toString();
        }
    }
    
    static class MethodSignature
    {
        private final Type[] typeParameters;
        private final Type[] methodParameters;
        private final Type returnType;
        private final Type[] throwables;
        
        private MethodSignature(final Type[] typeParameters, final Type[] methodParameters, final Type returnType, final Type[] throwables) {
            this.typeParameters = typeParameters;
            this.methodParameters = methodParameters;
            this.returnType = returnType;
            this.throwables = throwables;
        }
        
        public Type[] typeParameters() {
            return this.typeParameters;
        }
        
        public Type returnType() {
            return this.returnType;
        }
        
        public Type[] methodParameters() {
            return this.methodParameters;
        }
        
        public Type[] throwables() {
            return this.throwables;
        }
        
        @Override
        public String toString() {
            final StringBuilder builder = new StringBuilder();
            if (this.typeParameters.length > 0) {
                builder.append("<");
                builder.append(this.typeParameters[0]);
                for (int i = 1; i < this.typeParameters.length; ++i) {
                    builder.append(", ").append(this.typeParameters[i]);
                }
                builder.append("> ");
            }
            builder.append(this.returnType).append(" (");
            if (this.methodParameters.length > 0) {
                builder.append(this.methodParameters[0]);
                for (int i = 1; i < this.methodParameters.length; ++i) {
                    builder.append(", ").append(this.methodParameters[i]);
                }
            }
            builder.append(')');
            if (this.throwables.length > 0) {
                builder.append(" throws ").append(this.throwables[0]);
                for (int i = 1; i < this.throwables.length; ++i) {
                    builder.append(", ").append(this.throwables[i]);
                }
            }
            return builder.toString();
        }
    }
}
