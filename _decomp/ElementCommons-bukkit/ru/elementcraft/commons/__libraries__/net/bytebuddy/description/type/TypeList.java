// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type;

import java.lang.reflect.Method;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.CachedReturnPlugin;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.annotation.AnnotationList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.ParameterDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.field.FieldDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.TypeVariableSource;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.TypeVariable;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.ByteCodeElement;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatcher;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.JavaConstant;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.StackSize;
import java.util.List;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.AlwaysNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.FilterableList;

public interface TypeList extends FilterableList<TypeDescription, TypeList>
{
    @AlwaysNull
    public static final TypeList UNDEFINED = null;
    @AlwaysNull
    @SuppressFBWarnings(value = { "MS_MUTABLE_ARRAY", "MS_OOI_PKGPROTECT" }, justification = "Null reference cannot be mutated.")
    public static final String[] NO_INTERFACES = null;
    
    @MaybeNull
    String[] toInternalNames();
    
    int getStackSize();
    
    public abstract static class AbstractBase extends FilterableList.AbstractBase<TypeDescription, TypeList> implements TypeList
    {
        @Override
        protected TypeList wrap(final List<TypeDescription> values) {
            return new Explicit(values);
        }
        
        public int getStackSize() {
            return StackSize.of((Collection<? extends TypeDefinition>)this);
        }
        
        @MaybeNull
        public String[] toInternalNames() {
            final String[] internalNames = new String[this.size()];
            int i = 0;
            for (final TypeDescription typeDescription : this) {
                internalNames[i++] = typeDescription.getInternalName();
            }
            return (internalNames.length == 0) ? AbstractBase.NO_INTERFACES : internalNames;
        }
    }
    
    public static class ForLoadedTypes extends AbstractBase
    {
        private final List<? extends Class<?>> types;
        
        public ForLoadedTypes(final Class<?>... type) {
            this(Arrays.asList(type));
        }
        
        public ForLoadedTypes(final List<? extends Class<?>> types) {
            this.types = types;
        }
        
        @Override
        public TypeDescription get(final int index) {
            return TypeDescription.ForLoadedType.of((Class<?>)this.types.get(index));
        }
        
        @Override
        public int size() {
            return this.types.size();
        }
        
        @MaybeNull
        @Override
        public String[] toInternalNames() {
            final String[] internalNames = new String[this.types.size()];
            int i = 0;
            for (final Class<?> type : this.types) {
                internalNames[i++] = Type.getInternalName(type);
            }
            return (internalNames.length == 0) ? ForLoadedTypes.NO_INTERFACES : internalNames;
        }
    }
    
    public static class Explicit extends AbstractBase
    {
        private final List<? extends TypeDescription> typeDescriptions;
        
        public Explicit(final TypeDescription... typeDescription) {
            this(Arrays.asList(typeDescription));
        }
        
        public Explicit(final List<? extends TypeDescription> typeDescriptions) {
            this.typeDescriptions = typeDescriptions;
        }
        
        public static TypeList of(final List<? extends JavaConstant> constants) {
            final List<TypeDescription> typeDescriptions = new ArrayList<TypeDescription>(constants.size());
            for (final JavaConstant constant : constants) {
                typeDescriptions.add(constant.getTypeDescription());
            }
            return new Explicit(typeDescriptions);
        }
        
        @Override
        public TypeDescription get(final int index) {
            return (TypeDescription)this.typeDescriptions.get(index);
        }
        
        @Override
        public int size() {
            return this.typeDescriptions.size();
        }
    }
    
    public static class Empty extends FilterableList.Empty<TypeDescription, TypeList> implements TypeList
    {
        @SuppressFBWarnings(value = { "EI_EXPOSE_REP" }, justification = "Value is null")
        public String[] toInternalNames() {
            return Empty.NO_INTERFACES;
        }
        
        public int getStackSize() {
            return 0;
        }
    }
    
    public interface Generic extends FilterableList<TypeDescription.Generic, Generic>
    {
        TypeList asErasures();
        
        Generic asRawTypes();
        
        ByteCodeElement.Token.TokenList<TypeVariableToken> asTokenList(final ElementMatcher<? super TypeDescription> p0);
        
        Generic accept(final TypeDescription.Generic.Visitor<? extends TypeDescription.Generic> p0);
        
        int getStackSize();
        
        public abstract static class AbstractBase extends FilterableList.AbstractBase<TypeDescription.Generic, Generic> implements Generic
        {
            @Override
            protected Generic wrap(final List<TypeDescription.Generic> values) {
                return new Explicit(values);
            }
            
            public Generic accept(final TypeDescription.Generic.Visitor<? extends TypeDescription.Generic> visitor) {
                final List<TypeDescription.Generic> visited = new ArrayList<TypeDescription.Generic>(this.size());
                for (final TypeDescription.Generic typeDescription : this) {
                    visited.add(typeDescription.accept(visitor));
                }
                return new Explicit(visited);
            }
            
            public ByteCodeElement.Token.TokenList<TypeVariableToken> asTokenList(final ElementMatcher<? super TypeDescription> matcher) {
                final List<TypeVariableToken> tokens = new ArrayList<TypeVariableToken>(this.size());
                for (final TypeDescription.Generic typeVariable : this) {
                    tokens.add(TypeVariableToken.of(typeVariable, matcher));
                }
                return new ByteCodeElement.Token.TokenList<TypeVariableToken>(tokens);
            }
            
            public int getStackSize() {
                int stackSize = 0;
                for (final TypeDescription.Generic typeDescription : this) {
                    stackSize += typeDescription.getStackSize().getSize();
                }
                return stackSize;
            }
            
            public TypeList asErasures() {
                final List<TypeDescription> typeDescriptions = new ArrayList<TypeDescription>(this.size());
                for (final TypeDescription.Generic typeDescription : this) {
                    typeDescriptions.add(typeDescription.asErasure());
                }
                return new TypeList.Explicit(typeDescriptions);
            }
            
            public Generic asRawTypes() {
                final List<TypeDescription.Generic> typeDescriptions = new ArrayList<TypeDescription.Generic>(this.size());
                for (final TypeDescription.Generic typeDescription : this) {
                    typeDescriptions.add(typeDescription.asRawType());
                }
                return new Explicit(typeDescriptions);
            }
        }
        
        public static class Explicit extends AbstractBase
        {
            private final List<? extends TypeDefinition> typeDefinitions;
            
            public Explicit(final TypeDefinition... typeDefinition) {
                this(Arrays.asList(typeDefinition));
            }
            
            public Explicit(final List<? extends TypeDefinition> typeDefinitions) {
                this.typeDefinitions = typeDefinitions;
            }
            
            @Override
            public TypeDescription.Generic get(final int index) {
                return ((TypeDefinition)this.typeDefinitions.get(index)).asGenericType();
            }
            
            @Override
            public int size() {
                return this.typeDefinitions.size();
            }
        }
        
        public static class ForLoadedTypes extends AbstractBase
        {
            private final List<? extends java.lang.reflect.Type> types;
            
            public ForLoadedTypes(final java.lang.reflect.Type... type) {
                this(Arrays.asList(type));
            }
            
            public ForLoadedTypes(final List<? extends java.lang.reflect.Type> types) {
                this.types = types;
            }
            
            @Override
            public TypeDescription.Generic get(final int index) {
                return TypeDefinition.Sort.describe((java.lang.reflect.Type)this.types.get(index));
            }
            
            @Override
            public int size() {
                return this.types.size();
            }
            
            public static class OfTypeVariables extends AbstractBase
            {
                private final List<TypeVariable<?>> typeVariables;
                
                protected OfTypeVariables(final TypeVariable<?>... typeVariable) {
                    this(Arrays.asList(typeVariable));
                }
                
                protected OfTypeVariables(final List<TypeVariable<?>> typeVariables) {
                    this.typeVariables = typeVariables;
                }
                
                public static Generic of(final GenericDeclaration genericDeclaration) {
                    return new OfTypeVariables(genericDeclaration.getTypeParameters());
                }
                
                @Override
                public TypeDescription.Generic get(final int index) {
                    final TypeVariable<?> typeVariable = this.typeVariables.get(index);
                    return TypeDefinition.Sort.describe(typeVariable, new TypeDescription.Generic.AnnotationReader.Delegator.ForLoadedTypeVariable(typeVariable));
                }
                
                @Override
                public int size() {
                    return this.typeVariables.size();
                }
            }
        }
        
        public static class ForDetachedTypes extends AbstractBase
        {
            private final List<? extends TypeDescription.Generic> detachedTypes;
            private final TypeDescription.Generic.Visitor<? extends TypeDescription.Generic> visitor;
            
            public ForDetachedTypes(final List<? extends TypeDescription.Generic> detachedTypes, final TypeDescription.Generic.Visitor<? extends TypeDescription.Generic> visitor) {
                this.detachedTypes = detachedTypes;
                this.visitor = visitor;
            }
            
            public static Generic attachVariables(final TypeDescription typeDescription, final List<? extends TypeVariableToken> detachedTypeVariables) {
                return new OfTypeVariables(typeDescription, detachedTypeVariables, TypeDescription.Generic.Visitor.Substitutor.ForAttachment.of(typeDescription));
            }
            
            public static Generic attach(final FieldDescription fieldDescription, final List<? extends TypeDescription.Generic> detachedTypes) {
                return new ForDetachedTypes(detachedTypes, TypeDescription.Generic.Visitor.Substitutor.ForAttachment.of(fieldDescription));
            }
            
            public static Generic attach(final MethodDescription methodDescription, final List<? extends TypeDescription.Generic> detachedTypes) {
                return new ForDetachedTypes(detachedTypes, TypeDescription.Generic.Visitor.Substitutor.ForAttachment.of(methodDescription));
            }
            
            public static Generic attachVariables(final MethodDescription methodDescription, final List<? extends TypeVariableToken> detachedTypeVariables) {
                return new OfTypeVariables(methodDescription, detachedTypeVariables, TypeDescription.Generic.Visitor.Substitutor.ForAttachment.of(methodDescription));
            }
            
            public static Generic attach(final ParameterDescription parameterDescription, final List<? extends TypeDescription.Generic> detachedTypes) {
                return new ForDetachedTypes(detachedTypes, TypeDescription.Generic.Visitor.Substitutor.ForAttachment.of(parameterDescription));
            }
            
            @Override
            public TypeDescription.Generic get(final int index) {
                return ((TypeDescription.Generic)this.detachedTypes.get(index)).accept(this.visitor);
            }
            
            @Override
            public int size() {
                return this.detachedTypes.size();
            }
            
            public static class WithResolvedErasure extends AbstractBase
            {
                private final List<? extends TypeDescription.Generic> detachedTypes;
                private final TypeDescription.Generic.Visitor<? extends TypeDescription.Generic> visitor;
                
                public WithResolvedErasure(final List<? extends TypeDescription.Generic> detachedTypes, final TypeDescription.Generic.Visitor<? extends TypeDescription.Generic> visitor) {
                    this.detachedTypes = detachedTypes;
                    this.visitor = visitor;
                }
                
                @Override
                public TypeDescription.Generic get(final int index) {
                    return new TypeDescription.Generic.LazyProjection.WithResolvedErasure((TypeDescription.Generic)this.detachedTypes.get(index), this.visitor);
                }
                
                @Override
                public int size() {
                    return this.detachedTypes.size();
                }
            }
            
            public static class OfTypeVariables extends AbstractBase
            {
                private final TypeVariableSource typeVariableSource;
                private final List<? extends TypeVariableToken> detachedTypeVariables;
                private final TypeDescription.Generic.Visitor<? extends TypeDescription.Generic> visitor;
                
                public OfTypeVariables(final TypeVariableSource typeVariableSource, final List<? extends TypeVariableToken> detachedTypeVariables, final TypeDescription.Generic.Visitor<? extends TypeDescription.Generic> visitor) {
                    this.typeVariableSource = typeVariableSource;
                    this.detachedTypeVariables = detachedTypeVariables;
                    this.visitor = visitor;
                }
                
                @Override
                public TypeDescription.Generic get(final int index) {
                    return new AttachedTypeVariable(this.typeVariableSource, (TypeVariableToken)this.detachedTypeVariables.get(index), this.visitor);
                }
                
                @Override
                public int size() {
                    return this.detachedTypeVariables.size();
                }
                
                protected static class AttachedTypeVariable extends TypeDescription.Generic.OfTypeVariable
                {
                    private final TypeVariableSource typeVariableSource;
                    private final TypeVariableToken typeVariableToken;
                    private final TypeDescription.Generic.Visitor<? extends TypeDescription.Generic> visitor;
                    
                    protected AttachedTypeVariable(final TypeVariableSource typeVariableSource, final TypeVariableToken typeVariableToken, final TypeDescription.Generic.Visitor<? extends TypeDescription.Generic> visitor) {
                        this.typeVariableSource = typeVariableSource;
                        this.typeVariableToken = typeVariableToken;
                        this.visitor = visitor;
                    }
                    
                    public TypeList.Generic getUpperBounds() {
                        return this.typeVariableToken.getBounds().accept(this.visitor);
                    }
                    
                    public TypeVariableSource getTypeVariableSource() {
                        return this.typeVariableSource;
                    }
                    
                    public String getSymbol() {
                        return this.typeVariableToken.getSymbol();
                    }
                    
                    public AnnotationList getDeclaredAnnotations() {
                        return this.typeVariableToken.getAnnotations();
                    }
                }
            }
        }
        
        public static class OfLoadedInterfaceTypes extends AbstractBase
        {
            private final Class<?> type;
            
            public OfLoadedInterfaceTypes(final Class<?> type) {
                this.type = type;
            }
            
            @Override
            public TypeDescription.Generic get(final int index) {
                return new TypeProjection((Class)this.type, index, (Class[])this.type.getInterfaces());
            }
            
            @Override
            public int size() {
                return this.type.getInterfaces().length;
            }
            
            @Override
            public TypeList asErasures() {
                return new TypeList.ForLoadedTypes(this.type.getInterfaces());
            }
            
            private static class TypeProjection extends OfAnnotatedElement
            {
                private final Class<?> type;
                private final int index;
                private final Class<?>[] erasure;
                private transient /* synthetic */ TypeDescription.Generic resolved;
                
                private TypeProjection(final Class<?> type, final int index, final Class<?>[] erasure) {
                    this.type = type;
                    this.index = index;
                    this.erasure = erasure;
                }
                
                @CachedReturnPlugin.Enhance("resolved")
                @Override
                protected TypeDescription.Generic resolve() {
                    TypeDescription.Generic generic;
                    if (this.resolved != null) {
                        generic = null;
                    }
                    else {
                        final java.lang.reflect.Type[] type = this.type.getGenericInterfaces();
                        generic = ((this.erasure.length == type.length) ? TypeDefinition.Sort.describeOrNull(type[this.index], this.getAnnotationReader()) : this.asRawType());
                    }
                    TypeDescription.Generic resolved = generic;
                    if (resolved == null) {
                        resolved = this.resolved;
                    }
                    else {
                        this.resolved = resolved;
                    }
                    return resolved;
                }
                
                public TypeDescription asErasure() {
                    return TypeDescription.ForLoadedType.of(this.erasure[this.index]);
                }
                
                @Override
                protected TypeDescription.Generic.AnnotationReader getAnnotationReader() {
                    return new TypeDescription.Generic.AnnotationReader.Delegator.ForLoadedInterface(this.type, this.index);
                }
            }
        }
        
        public static class OfConstructorExceptionTypes extends AbstractBase
        {
            private final Constructor<?> constructor;
            
            public OfConstructorExceptionTypes(final Constructor<?> constructor) {
                this.constructor = constructor;
            }
            
            @Override
            public TypeDescription.Generic get(final int index) {
                return new TypeProjection((Constructor)this.constructor, index, (Class[])this.constructor.getExceptionTypes());
            }
            
            @Override
            public int size() {
                return this.constructor.getExceptionTypes().length;
            }
            
            @Override
            public TypeList asErasures() {
                return new TypeList.ForLoadedTypes(this.constructor.getExceptionTypes());
            }
            
            private static class TypeProjection extends OfAnnotatedElement
            {
                private final Constructor<?> constructor;
                private final int index;
                private final Class<?>[] erasure;
                private transient /* synthetic */ TypeDescription.Generic resolved;
                
                private TypeProjection(final Constructor<?> constructor, final int index, final Class<?>[] erasure) {
                    this.constructor = constructor;
                    this.index = index;
                    this.erasure = erasure;
                }
                
                @CachedReturnPlugin.Enhance("resolved")
                @Override
                protected TypeDescription.Generic resolve() {
                    TypeDescription.Generic generic;
                    if (this.resolved != null) {
                        generic = null;
                    }
                    else {
                        final java.lang.reflect.Type[] type = this.constructor.getGenericExceptionTypes();
                        generic = ((this.erasure.length == type.length) ? TypeDefinition.Sort.describeOrNull(type[this.index], this.getAnnotationReader()) : this.asRawType());
                    }
                    TypeDescription.Generic resolved = generic;
                    if (resolved == null) {
                        resolved = this.resolved;
                    }
                    else {
                        this.resolved = resolved;
                    }
                    return resolved;
                }
                
                public TypeDescription asErasure() {
                    return TypeDescription.ForLoadedType.of(this.erasure[this.index]);
                }
                
                @Override
                protected TypeDescription.Generic.AnnotationReader getAnnotationReader() {
                    return new TypeDescription.Generic.AnnotationReader.Delegator.ForLoadedExecutableExceptionType(this.constructor, this.index);
                }
            }
        }
        
        public static class OfMethodExceptionTypes extends AbstractBase
        {
            private final Method method;
            
            public OfMethodExceptionTypes(final Method method) {
                this.method = method;
            }
            
            @Override
            public TypeDescription.Generic get(final int index) {
                return new TypeProjection(this.method, index, this.method.getExceptionTypes());
            }
            
            @Override
            public int size() {
                return this.method.getExceptionTypes().length;
            }
            
            @Override
            public TypeList asErasures() {
                return new TypeList.ForLoadedTypes(this.method.getExceptionTypes());
            }
            
            private static class TypeProjection extends OfAnnotatedElement
            {
                private final Method method;
                private final int index;
                private final Class<?>[] erasure;
                private transient /* synthetic */ TypeDescription.Generic resolved;
                
                public TypeProjection(final Method method, final int index, final Class<?>[] erasure) {
                    this.method = method;
                    this.index = index;
                    this.erasure = erasure;
                }
                
                @CachedReturnPlugin.Enhance("resolved")
                @Override
                protected TypeDescription.Generic resolve() {
                    TypeDescription.Generic generic;
                    if (this.resolved != null) {
                        generic = null;
                    }
                    else {
                        final java.lang.reflect.Type[] type = this.method.getGenericExceptionTypes();
                        generic = ((this.erasure.length == type.length) ? TypeDefinition.Sort.describeOrNull(type[this.index], this.getAnnotationReader()) : this.asRawType());
                    }
                    TypeDescription.Generic resolved = generic;
                    if (resolved == null) {
                        resolved = this.resolved;
                    }
                    else {
                        this.resolved = resolved;
                    }
                    return resolved;
                }
                
                public TypeDescription asErasure() {
                    return TypeDescription.ForLoadedType.of(this.erasure[this.index]);
                }
                
                @Override
                protected TypeDescription.Generic.AnnotationReader getAnnotationReader() {
                    return new TypeDescription.Generic.AnnotationReader.Delegator.ForLoadedExecutableExceptionType(this.method, this.index);
                }
            }
        }
        
        public static class Empty extends FilterableList.Empty<TypeDescription.Generic, Generic> implements Generic
        {
            public TypeList asErasures() {
                return new TypeList.Empty();
            }
            
            public Generic asRawTypes() {
                return this;
            }
            
            public Generic accept(final TypeDescription.Generic.Visitor<? extends TypeDescription.Generic> visitor) {
                return new Empty();
            }
            
            public ByteCodeElement.Token.TokenList<TypeVariableToken> asTokenList(final ElementMatcher<? super TypeDescription> matcher) {
                return new ByteCodeElement.Token.TokenList<TypeVariableToken>(new TypeVariableToken[0]);
            }
            
            public int getStackSize() {
                return 0;
            }
        }
    }
}
