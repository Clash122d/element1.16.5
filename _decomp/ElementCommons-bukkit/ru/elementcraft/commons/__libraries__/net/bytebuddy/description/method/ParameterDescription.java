// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDefinition;
import java.util.AbstractList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.AlwaysNull;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.annotation.AnnotationList;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.lang.reflect.Method;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.dispatcher.JavaDispatcher;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.AccessControllerPlugin;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Modifier;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.annotation.AnnotationDescription;
import java.util.List;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatcher;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.CachedReturnPlugin;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.StackSize;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.ByteCodeElement;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.ModifierReviewable;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.NamedElement;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.annotation.AnnotationSource;

public interface ParameterDescription extends AnnotationSource, NamedElement.WithRuntimeName, NamedElement.WithOptionalName, ModifierReviewable.ForParameterDescription, ByteCodeElement.TypeDependant<InDefinedShape, Token>
{
    public static final String NAME_PREFIX = "arg";
    
    TypeDescription.Generic getType();
    
    MethodDescription getDeclaringMethod();
    
    int getIndex();
    
    boolean hasModifiers();
    
    int getOffset();
    
    public abstract static class AbstractBase extends ModifierReviewable.AbstractBase implements ParameterDescription
    {
        private transient /* synthetic */ int offset;
        private transient /* synthetic */ int hashCode;
        
        public String getName() {
            return "arg".concat(String.valueOf(this.getIndex()));
        }
        
        public String getInternalName() {
            return this.getName();
        }
        
        public String getActualName() {
            return this.isNamed() ? this.getName() : "";
        }
        
        public int getModifiers() {
            return 0;
        }
        
        @CachedReturnPlugin.Enhance("offset")
        public int getOffset() {
            int n;
            if (this.offset != 0) {
                n = 0;
            }
            else {
                final TypeList parameterType = this.getDeclaringMethod().getParameters().asTypeList().asErasures();
                int offset = this.getDeclaringMethod().isStatic() ? StackSize.ZERO.getSize() : StackSize.SINGLE.getSize();
                for (int i = 0; i < this.getIndex(); ++i) {
                    offset += parameterType.get(i).getStackSize().getSize();
                }
                n = offset;
            }
            int offset2 = n;
            if (offset2 == 0) {
                offset2 = this.offset;
            }
            else {
                this.offset = offset2;
            }
            return offset2;
        }
        
        public Token asToken(final ElementMatcher<? super TypeDescription> matcher) {
            return new Token(this.getType().accept((TypeDescription.Generic.Visitor<TypeDescription.Generic>)new TypeDescription.Generic.Visitor.Substitutor.ForDetachment(matcher)), this.getDeclaredAnnotations(), this.isNamed() ? this.getName() : Token.NO_NAME, this.hasModifiers() ? this.getModifiers() : Token.NO_MODIFIERS);
        }
        
        @CachedReturnPlugin.Enhance("hashCode")
        @Override
        public int hashCode() {
            int hashCode = (this.hashCode != 0) ? 0 : (this.getDeclaringMethod().hashCode() ^ this.getIndex());
            if (hashCode == 0) {
                hashCode = this.hashCode;
            }
            else {
                this.hashCode = hashCode;
            }
            return hashCode;
        }
        
        @Override
        public boolean equals(@MaybeNull final Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ParameterDescription)) {
                return false;
            }
            final ParameterDescription parameterDescription = (ParameterDescription)other;
            return this.getDeclaringMethod().equals(parameterDescription.getDeclaringMethod()) && this.getIndex() == parameterDescription.getIndex();
        }
        
        @Override
        public String toString() {
            final StringBuilder stringBuilder = new StringBuilder(Modifier.toString(this.getModifiers()));
            if (this.getModifiers() != 0) {
                stringBuilder.append(' ');
            }
            stringBuilder.append(this.isVarArgs() ? this.getType().asErasure().getName().replaceFirst("\\[]$", "...") : this.getType().asErasure().getName());
            return stringBuilder.append(' ').append(this.getName()).toString();
        }
    }
    
    public abstract static class ForLoadedParameter<T extends AccessibleObject> extends InDefinedShape.AbstractBase
    {
        private static final Parameter PARAMETER;
        protected final T executable;
        protected final int index;
        protected final ParameterAnnotationSource parameterAnnotationSource;
        private static final boolean ACCESS_CONTROLLER;
        
        protected ForLoadedParameter(final T executable, final int index, final ParameterAnnotationSource parameterAnnotationSource) {
            this.executable = executable;
            this.index = index;
            this.parameterAnnotationSource = parameterAnnotationSource;
        }
        
        @AccessControllerPlugin.Enhance
        private static <T> T doPrivileged(final PrivilegedAction<T> action) {
            if (ForLoadedParameter.ACCESS_CONTROLLER) {
                return AccessController.doPrivileged(action);
            }
            return action.run();
        }
        
        @Override
        public String getName() {
            return ForLoadedParameter.PARAMETER.getName(ParameterList.ForLoadedExecutable.EXECUTABLE.getParameters(this.executable)[this.index]);
        }
        
        public int getIndex() {
            return this.index;
        }
        
        public boolean isNamed() {
            return ForLoadedParameter.PARAMETER.isNamePresent(ParameterList.ForLoadedExecutable.EXECUTABLE.getParameters(this.executable)[this.index]);
        }
        
        @Override
        public int getModifiers() {
            return ForLoadedParameter.PARAMETER.getModifiers(ParameterList.ForLoadedExecutable.EXECUTABLE.getParameters(this.executable)[this.index]);
        }
        
        public boolean hasModifiers() {
            return this.isNamed() || this.getModifiers() != 0;
        }
        
        static {
            try {
                Class.forName("java.security.AccessController", false, null);
                ACCESS_CONTROLLER = Boolean.parseBoolean(System.getProperty("ru.elementcraft.commons.__libraries__.net.bytebuddy.securitymanager", "true"));
            }
            catch (final ClassNotFoundException ex) {
                ACCESS_CONTROLLER = false;
            }
            catch (final SecurityException ex2) {
                ACCESS_CONTROLLER = true;
            }
            PARAMETER = doPrivileged((PrivilegedAction<Parameter>)JavaDispatcher.of((Class<T>)Parameter.class));
        }
        
        protected static class OfMethod extends ForLoadedParameter<Method>
        {
            protected OfMethod(final Method method, final int index, final ParameterAnnotationSource parameterAnnotationSource) {
                super(method, index, parameterAnnotationSource);
            }
            
            @SuppressFBWarnings(value = { "BC_UNCONFIRMED_CAST" }, justification = "The implicit field type casting is not understood by Findbugs.")
            public MethodDescription.InDefinedShape getDeclaringMethod() {
                return new MethodDescription.ForLoadedMethod((Method)this.executable);
            }
            
            @SuppressFBWarnings(value = { "BC_UNCONFIRMED_CAST" }, justification = "The implicit field type casting is not understood by Findbugs.")
            public TypeDescription.Generic getType() {
                if (TypeDescription.AbstractBase.RAW_TYPES) {
                    return TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(((Method)this.executable).getParameterTypes()[this.index]);
                }
                return new TypeDescription.Generic.LazyProjection.OfMethodParameter((Method)this.executable, this.index, ((Method)this.executable).getParameterTypes());
            }
            
            @SuppressFBWarnings(value = { "BC_UNCONFIRMED_CAST" }, justification = "The implicit field type casting is not understood by Findbugs.")
            public AnnotationList getDeclaredAnnotations() {
                return new AnnotationList.ForLoadedAnnotations(this.parameterAnnotationSource.getParameterAnnotations()[this.index]);
            }
        }
        
        protected static class OfConstructor extends ForLoadedParameter<Constructor<?>>
        {
            protected OfConstructor(final Constructor<?> constructor, final int index, final ParameterAnnotationSource parameterAnnotationSource) {
                super(constructor, index, parameterAnnotationSource);
            }
            
            @SuppressFBWarnings(value = { "BC_UNCONFIRMED_CAST" }, justification = "The implicit field type casting is not understood by Findbugs.")
            public MethodDescription.InDefinedShape getDeclaringMethod() {
                return new MethodDescription.ForLoadedConstructor((Constructor<?>)this.executable);
            }
            
            @SuppressFBWarnings(value = { "BC_UNCONFIRMED_CAST" }, justification = "The implicit field type casting is not understood by Findbugs.")
            public TypeDescription.Generic getType() {
                if (TypeDescription.AbstractBase.RAW_TYPES) {
                    return TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(((Constructor)this.executable).getParameterTypes()[this.index]);
                }
                return new TypeDescription.Generic.LazyProjection.OfConstructorParameter((Constructor<?>)this.executable, this.index, ((Constructor)this.executable).getParameterTypes());
            }
            
            @SuppressFBWarnings(value = { "BC_UNCONFIRMED_CAST" }, justification = "The implicit field type casting is not understood by Findbugs")
            public AnnotationList getDeclaredAnnotations() {
                final Annotation[][] annotation = this.parameterAnnotationSource.getParameterAnnotations();
                final MethodDescription.InDefinedShape declaringMethod = this.getDeclaringMethod();
                if (annotation.length != declaringMethod.getParameters().size() && declaringMethod.getDeclaringType().isInnerClass()) {
                    return (this.index == 0) ? new AnnotationList.Empty() : new AnnotationList.ForLoadedAnnotations(annotation[this.index - 1]);
                }
                return new AnnotationList.ForLoadedAnnotations(annotation[this.index]);
            }
        }
        
        protected static class OfLegacyVmMethod extends InDefinedShape.AbstractBase
        {
            private final Method method;
            private final int index;
            private final Class<?>[] parameterType;
            private final ParameterAnnotationSource parameterAnnotationSource;
            
            protected OfLegacyVmMethod(final Method method, final int index, final Class<?>[] parameterType, final ParameterAnnotationSource parameterAnnotationSource) {
                this.method = method;
                this.index = index;
                this.parameterType = parameterType;
                this.parameterAnnotationSource = parameterAnnotationSource;
            }
            
            public TypeDescription.Generic getType() {
                if (TypeDescription.AbstractBase.RAW_TYPES) {
                    return TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(this.parameterType[this.index]);
                }
                return new TypeDescription.Generic.LazyProjection.OfMethodParameter(this.method, this.index, this.parameterType);
            }
            
            public MethodDescription.InDefinedShape getDeclaringMethod() {
                return new MethodDescription.ForLoadedMethod(this.method);
            }
            
            public int getIndex() {
                return this.index;
            }
            
            public boolean isNamed() {
                return false;
            }
            
            public boolean hasModifiers() {
                return false;
            }
            
            public AnnotationList getDeclaredAnnotations() {
                return new AnnotationList.ForLoadedAnnotations(this.parameterAnnotationSource.getParameterAnnotations()[this.index]);
            }
        }
        
        protected static class OfLegacyVmConstructor extends InDefinedShape.AbstractBase
        {
            private final Constructor<?> constructor;
            private final int index;
            private final Class<?>[] parameterType;
            private final ParameterAnnotationSource parameterAnnotationSource;
            
            protected OfLegacyVmConstructor(final Constructor<?> constructor, final int index, final Class<?>[] parameterType, final ParameterAnnotationSource parameterAnnotationSource) {
                this.constructor = constructor;
                this.index = index;
                this.parameterType = parameterType;
                this.parameterAnnotationSource = parameterAnnotationSource;
            }
            
            public TypeDescription.Generic getType() {
                if (TypeDescription.AbstractBase.RAW_TYPES) {
                    return TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(this.parameterType[this.index]);
                }
                return new TypeDescription.Generic.LazyProjection.OfConstructorParameter(this.constructor, this.index, this.parameterType);
            }
            
            public MethodDescription.InDefinedShape getDeclaringMethod() {
                return new MethodDescription.ForLoadedConstructor(this.constructor);
            }
            
            public int getIndex() {
                return this.index;
            }
            
            public boolean isNamed() {
                return false;
            }
            
            public boolean hasModifiers() {
                return false;
            }
            
            public AnnotationList getDeclaredAnnotations() {
                final MethodDescription.InDefinedShape declaringMethod = this.getDeclaringMethod();
                final Annotation[][] parameterAnnotation = this.parameterAnnotationSource.getParameterAnnotations();
                if (parameterAnnotation.length != declaringMethod.getParameters().size() && declaringMethod.getDeclaringType().isInnerClass()) {
                    return (this.index == 0) ? new AnnotationList.Empty() : new AnnotationList.ForLoadedAnnotations(parameterAnnotation[this.index - 1]);
                }
                return new AnnotationList.ForLoadedAnnotations(parameterAnnotation[this.index]);
            }
        }
        
        public interface ParameterAnnotationSource
        {
            Annotation[][] getParameterAnnotations();
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class ForLoadedConstructor implements ParameterAnnotationSource
            {
                private final Constructor<?> constructor;
                
                public ForLoadedConstructor(final Constructor<?> constructor) {
                    this.constructor = constructor;
                }
                
                public Annotation[][] getParameterAnnotations() {
                    return this.constructor.getParameterAnnotations();
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.constructor.equals(((ForLoadedConstructor)o).constructor));
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.constructor.hashCode();
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class ForLoadedMethod implements ParameterAnnotationSource
            {
                private final Method method;
                
                public ForLoadedMethod(final Method method) {
                    this.method = method;
                }
                
                public Annotation[][] getParameterAnnotations() {
                    return this.method.getParameterAnnotations();
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.method.equals(((ForLoadedMethod)o).method));
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.method.hashCode();
                }
            }
        }
        
        @JavaDispatcher.Proxied("java.lang.reflect.Parameter")
        protected interface Parameter
        {
            @JavaDispatcher.Proxied("getModifiers")
            int getModifiers(final Object p0);
            
            @JavaDispatcher.Proxied("isNamePresent")
            boolean isNamePresent(final Object p0);
            
            @JavaDispatcher.Proxied("getName")
            String getName(final Object p0);
        }
    }
    
    public static class Latent extends InDefinedShape.AbstractBase
    {
        private final MethodDescription.InDefinedShape declaringMethod;
        private final TypeDescription.Generic parameterType;
        private final List<? extends AnnotationDescription> declaredAnnotations;
        @MaybeNull
        private final String name;
        @MaybeNull
        private final Integer modifiers;
        private final int index;
        private final int offset;
        
        public Latent(final MethodDescription.InDefinedShape declaringMethod, final Token token, final int index, final int offset) {
            this(declaringMethod, token.getType(), token.getAnnotations(), token.getName(), token.getModifiers(), index, offset);
        }
        
        public Latent(final MethodDescription.InDefinedShape declaringMethod, final TypeDescription.Generic parameterType, final int index, final int offset) {
            this(declaringMethod, parameterType, Collections.emptyList(), Token.NO_NAME, Token.NO_MODIFIERS, index, offset);
        }
        
        public Latent(final MethodDescription.InDefinedShape declaringMethod, final TypeDescription.Generic parameterType, final List<? extends AnnotationDescription> declaredAnnotations, @MaybeNull final String name, @MaybeNull final Integer modifiers, final int index, final int offset) {
            this.declaringMethod = declaringMethod;
            this.parameterType = parameterType;
            this.declaredAnnotations = declaredAnnotations;
            this.name = name;
            this.modifiers = modifiers;
            this.index = index;
            this.offset = offset;
        }
        
        public TypeDescription.Generic getType() {
            return this.parameterType.accept((TypeDescription.Generic.Visitor<TypeDescription.Generic>)TypeDescription.Generic.Visitor.Substitutor.ForAttachment.of(this));
        }
        
        public MethodDescription.InDefinedShape getDeclaringMethod() {
            return this.declaringMethod;
        }
        
        public int getIndex() {
            return this.index;
        }
        
        @Override
        public int getOffset() {
            return this.offset;
        }
        
        public boolean isNamed() {
            return this.name != null;
        }
        
        public boolean hasModifiers() {
            return this.modifiers != null;
        }
        
        @Override
        public String getName() {
            return (this.name == null) ? super.getName() : this.name;
        }
        
        @Override
        public int getModifiers() {
            return (this.modifiers == null) ? super.getModifiers() : this.modifiers;
        }
        
        public AnnotationList getDeclaredAnnotations() {
            return new AnnotationList.Explicit(this.declaredAnnotations);
        }
    }
    
    public static class TypeSubstituting extends AbstractBase implements InGenericShape
    {
        private final MethodDescription.InGenericShape declaringMethod;
        private final ParameterDescription parameterDescription;
        private final TypeDescription.Generic.Visitor<? extends TypeDescription.Generic> visitor;
        
        public TypeSubstituting(final MethodDescription.InGenericShape declaringMethod, final ParameterDescription parameterDescription, final TypeDescription.Generic.Visitor<? extends TypeDescription.Generic> visitor) {
            this.declaringMethod = declaringMethod;
            this.parameterDescription = parameterDescription;
            this.visitor = visitor;
        }
        
        public TypeDescription.Generic getType() {
            return this.parameterDescription.getType().accept(this.visitor);
        }
        
        public MethodDescription.InGenericShape getDeclaringMethod() {
            return this.declaringMethod;
        }
        
        public int getIndex() {
            return this.parameterDescription.getIndex();
        }
        
        public boolean isNamed() {
            return this.parameterDescription.isNamed();
        }
        
        public boolean hasModifiers() {
            return this.parameterDescription.hasModifiers();
        }
        
        @Override
        public int getOffset() {
            return this.parameterDescription.getOffset();
        }
        
        @Override
        public String getName() {
            return this.parameterDescription.getName();
        }
        
        @Override
        public int getModifiers() {
            return this.parameterDescription.getModifiers();
        }
        
        public AnnotationList getDeclaredAnnotations() {
            return this.parameterDescription.getDeclaredAnnotations();
        }
        
        public InDefinedShape asDefined() {
            return ((ByteCodeElement.TypeDependant<InDefinedShape, S>)this.parameterDescription).asDefined();
        }
    }
    
    public static class Token implements ByteCodeElement.Token<Token>
    {
        @AlwaysNull
        public static final String NO_NAME;
        @AlwaysNull
        public static final Integer NO_MODIFIERS;
        private final TypeDescription.Generic type;
        private final List<? extends AnnotationDescription> annotations;
        @MaybeNull
        private final String name;
        @MaybeNull
        private final Integer modifiers;
        private transient /* synthetic */ int hashCode;
        
        public Token(final TypeDescription.Generic type) {
            this(type, Collections.emptyList());
        }
        
        public Token(final TypeDescription.Generic type, final List<? extends AnnotationDescription> annotations) {
            this(type, annotations, Token.NO_NAME, Token.NO_MODIFIERS);
        }
        
        public Token(final TypeDescription.Generic type, @MaybeNull final String name, @MaybeNull final Integer modifiers) {
            this(type, Collections.emptyList(), name, modifiers);
        }
        
        public Token(final TypeDescription.Generic type, final List<? extends AnnotationDescription> annotations, @MaybeNull final String name, @MaybeNull final Integer modifiers) {
            this.type = type;
            this.annotations = annotations;
            this.name = name;
            this.modifiers = modifiers;
        }
        
        public TypeDescription.Generic getType() {
            return this.type;
        }
        
        public AnnotationList getAnnotations() {
            return new AnnotationList.Explicit(this.annotations);
        }
        
        @MaybeNull
        public String getName() {
            return this.name;
        }
        
        @MaybeNull
        public Integer getModifiers() {
            return this.modifiers;
        }
        
        public Token accept(final TypeDescription.Generic.Visitor<? extends TypeDescription.Generic> visitor) {
            return new Token(this.type.accept(visitor), this.annotations, this.name, this.modifiers);
        }
        
        @CachedReturnPlugin.Enhance("hashCode")
        @Override
        public int hashCode() {
            int n;
            if (this.hashCode != 0) {
                n = 0;
            }
            else {
                int result = this.type.hashCode();
                result = 31 * result + this.annotations.hashCode();
                result = 31 * result + ((this.name != null) ? this.name.hashCode() : 0);
                result = (n = 31 * result + ((this.modifiers != null) ? this.modifiers.hashCode() : 0));
            }
            int hashCode = n;
            if (hashCode == 0) {
                hashCode = this.hashCode;
            }
            else {
                this.hashCode = hashCode;
            }
            return hashCode;
        }
        
        @Override
        public boolean equals(@MaybeNull final Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Token)) {
                return false;
            }
            final Token token = (Token)other;
            if (this.type.equals(token.type) && this.annotations.equals(token.annotations)) {
                if (this.name != null) {
                    if (!this.name.equals(token.name)) {
                        return false;
                    }
                }
                else if (token.name != null) {
                    return false;
                }
                if ((this.modifiers == null) ? (token.modifiers == null) : this.modifiers.equals(token.modifiers)) {
                    return true;
                }
            }
            return false;
        }
        
        @Override
        public String toString() {
            return "ParameterDescription.Token{type=" + this.type + ", annotations=" + this.annotations + ", name='" + this.name + '\'' + ", modifiers=" + this.modifiers + '}';
        }
        
        static {
            NO_NAME = null;
            NO_MODIFIERS = null;
        }
        
        public static class TypeList extends AbstractList<Token>
        {
            private final List<? extends TypeDefinition> typeDescriptions;
            
            public TypeList(final List<? extends TypeDefinition> typeDescriptions) {
                this.typeDescriptions = typeDescriptions;
            }
            
            @Override
            public Token get(final int index) {
                return new Token(((TypeDefinition)this.typeDescriptions.get(index)).asGenericType());
            }
            
            @Override
            public int size() {
                return this.typeDescriptions.size();
            }
        }
    }
    
    public interface InDefinedShape extends ParameterDescription
    {
        MethodDescription.InDefinedShape getDeclaringMethod();
        
        public abstract static class AbstractBase extends ParameterDescription.AbstractBase implements InDefinedShape
        {
            public InDefinedShape asDefined() {
                return this;
            }
        }
    }
    
    public interface InGenericShape extends ParameterDescription
    {
        MethodDescription.InGenericShape getDeclaringMethod();
    }
}
