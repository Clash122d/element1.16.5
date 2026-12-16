// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method;

import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.dispatcher.JavaDispatcher;
import java.lang.reflect.Method;
import java.lang.reflect.Constructor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.AccessControllerPlugin;
import java.security.AccessController;
import java.security.PrivilegedAction;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDefinition;
import java.util.List;
import java.util.ArrayList;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.ByteCodeElement;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatcher;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.FilterableList;

public interface ParameterList<T extends ParameterDescription> extends FilterableList<T, ParameterList<T>>
{
    TypeList.Generic asTypeList();
    
    ByteCodeElement.Token.TokenList<ParameterDescription.Token> asTokenList(final ElementMatcher<? super TypeDescription> p0);
    
    ParameterList<ParameterDescription.InDefinedShape> asDefined();
    
    boolean hasExplicitMetaData();
    
    public abstract static class AbstractBase<S extends ParameterDescription> extends FilterableList.AbstractBase<S, ParameterList<S>> implements ParameterList<S>
    {
        public boolean hasExplicitMetaData() {
            for (final ParameterDescription parameterDescription : this) {
                if (!parameterDescription.isNamed() || !parameterDescription.hasModifiers()) {
                    return false;
                }
            }
            return true;
        }
        
        public ByteCodeElement.Token.TokenList<ParameterDescription.Token> asTokenList(final ElementMatcher<? super TypeDescription> matcher) {
            final List<ParameterDescription.Token> tokens = new ArrayList<ParameterDescription.Token>(this.size());
            for (final ParameterDescription parameterDescription : this) {
                tokens.add(((ByteCodeElement.TypeDependant<T, ParameterDescription.Token>)parameterDescription).asToken(matcher));
            }
            return new ByteCodeElement.Token.TokenList<ParameterDescription.Token>(tokens);
        }
        
        public TypeList.Generic asTypeList() {
            final List<TypeDescription.Generic> types = new ArrayList<TypeDescription.Generic>(this.size());
            for (final ParameterDescription parameterDescription : this) {
                types.add(parameterDescription.getType());
            }
            return new TypeList.Generic.Explicit(types);
        }
        
        public ParameterList<ParameterDescription.InDefinedShape> asDefined() {
            final List<ParameterDescription.InDefinedShape> declaredForms = new ArrayList<ParameterDescription.InDefinedShape>(this.size());
            for (final ParameterDescription parameterDescription : this) {
                declaredForms.add(((ByteCodeElement.TypeDependant<ParameterDescription.InDefinedShape, S>)parameterDescription).asDefined());
            }
            return new Explicit<ParameterDescription.InDefinedShape>(declaredForms);
        }
        
        @Override
        protected ParameterList<S> wrap(final List<S> values) {
            return new Explicit<S>((List<? extends S>)values);
        }
    }
    
    public abstract static class ForLoadedExecutable<T> extends AbstractBase<ParameterDescription.InDefinedShape>
    {
        protected static final Executable EXECUTABLE;
        protected final T executable;
        protected final ParameterDescription.ForLoadedParameter.ParameterAnnotationSource parameterAnnotationSource;
        private static final boolean ACCESS_CONTROLLER;
        
        protected ForLoadedExecutable(final T executable, final ParameterDescription.ForLoadedParameter.ParameterAnnotationSource parameterAnnotationSource) {
            this.executable = executable;
            this.parameterAnnotationSource = parameterAnnotationSource;
        }
        
        @AccessControllerPlugin.Enhance
        private static <T> T doPrivileged(final PrivilegedAction<T> action) {
            if (ForLoadedExecutable.ACCESS_CONTROLLER) {
                return AccessController.doPrivileged(action);
            }
            return action.run();
        }
        
        public static ParameterList<ParameterDescription.InDefinedShape> of(final Constructor<?> constructor) {
            return of(constructor, new ParameterDescription.ForLoadedParameter.ParameterAnnotationSource.ForLoadedConstructor(constructor));
        }
        
        public static ParameterList<ParameterDescription.InDefinedShape> of(final Constructor<?> constructor, final ParameterDescription.ForLoadedParameter.ParameterAnnotationSource parameterAnnotationSource) {
            return ForLoadedExecutable.EXECUTABLE.isInstance(constructor) ? new OfConstructor(constructor, parameterAnnotationSource) : new OfLegacyVmConstructor(constructor, parameterAnnotationSource);
        }
        
        public static ParameterList<ParameterDescription.InDefinedShape> of(final Method method) {
            return of(method, new ParameterDescription.ForLoadedParameter.ParameterAnnotationSource.ForLoadedMethod(method));
        }
        
        public static ParameterList<ParameterDescription.InDefinedShape> of(final Method method, final ParameterDescription.ForLoadedParameter.ParameterAnnotationSource parameterAnnotationSource) {
            return ForLoadedExecutable.EXECUTABLE.isInstance(method) ? new OfMethod(method, parameterAnnotationSource) : new OfLegacyVmMethod(method, parameterAnnotationSource);
        }
        
        @Override
        public int size() {
            return ForLoadedExecutable.EXECUTABLE.getParameterCount(this.executable);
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
            EXECUTABLE = doPrivileged((PrivilegedAction<Executable>)JavaDispatcher.of((Class<T>)Executable.class));
        }
        
        protected static class OfConstructor extends ForLoadedExecutable<Constructor<?>>
        {
            protected OfConstructor(final Constructor<?> constructor, final ParameterDescription.ForLoadedParameter.ParameterAnnotationSource parameterAnnotationSource) {
                super(constructor, parameterAnnotationSource);
            }
            
            @Override
            public ParameterDescription.InDefinedShape get(final int index) {
                return new ParameterDescription.ForLoadedParameter.OfConstructor((Constructor<?>)this.executable, index, this.parameterAnnotationSource);
            }
        }
        
        protected static class OfMethod extends ForLoadedExecutable<Method>
        {
            protected OfMethod(final Method method, final ParameterDescription.ForLoadedParameter.ParameterAnnotationSource parameterAnnotationSource) {
                super(method, parameterAnnotationSource);
            }
            
            @Override
            public ParameterDescription.InDefinedShape get(final int index) {
                return new ParameterDescription.ForLoadedParameter.OfMethod((Method)this.executable, index, this.parameterAnnotationSource);
            }
        }
        
        protected static class OfLegacyVmConstructor extends AbstractBase<ParameterDescription.InDefinedShape>
        {
            private final Constructor<?> constructor;
            private final Class<?>[] parameterType;
            private final ParameterDescription.ForLoadedParameter.ParameterAnnotationSource parameterAnnotationSource;
            
            protected OfLegacyVmConstructor(final Constructor<?> constructor, final ParameterDescription.ForLoadedParameter.ParameterAnnotationSource parameterAnnotationSource) {
                this.constructor = constructor;
                this.parameterType = constructor.getParameterTypes();
                this.parameterAnnotationSource = parameterAnnotationSource;
            }
            
            @Override
            public ParameterDescription.InDefinedShape get(final int index) {
                return new ParameterDescription.ForLoadedParameter.OfLegacyVmConstructor(this.constructor, index, this.parameterType, this.parameterAnnotationSource);
            }
            
            @Override
            public int size() {
                return this.parameterType.length;
            }
        }
        
        protected static class OfLegacyVmMethod extends AbstractBase<ParameterDescription.InDefinedShape>
        {
            private final Method method;
            private final Class<?>[] parameterType;
            private final ParameterDescription.ForLoadedParameter.ParameterAnnotationSource parameterAnnotationSource;
            
            protected OfLegacyVmMethod(final Method method, final ParameterDescription.ForLoadedParameter.ParameterAnnotationSource parameterAnnotationSource) {
                this.method = method;
                this.parameterType = method.getParameterTypes();
                this.parameterAnnotationSource = parameterAnnotationSource;
            }
            
            @Override
            public ParameterDescription.InDefinedShape get(final int index) {
                return new ParameterDescription.ForLoadedParameter.OfLegacyVmMethod(this.method, index, this.parameterType, this.parameterAnnotationSource);
            }
            
            @Override
            public int size() {
                return this.parameterType.length;
            }
        }
        
        @JavaDispatcher.Proxied("java.lang.reflect.Executable")
        protected interface Executable
        {
            @JavaDispatcher.Instance
            @JavaDispatcher.Proxied("isInstance")
            boolean isInstance(final Object p0);
            
            @JavaDispatcher.Proxied("getParameterCount")
            int getParameterCount(final Object p0);
            
            @JavaDispatcher.Proxied("getParameters")
            Object[] getParameters(final Object p0);
        }
    }
    
    public static class Explicit<S extends ParameterDescription> extends AbstractBase<S>
    {
        private final List<? extends S> parameterDescriptions;
        
        public Explicit(final S... parameterDescription) {
            this(Arrays.asList((S[])parameterDescription));
        }
        
        public Explicit(final List<? extends S> parameterDescriptions) {
            this.parameterDescriptions = parameterDescriptions;
        }
        
        @Override
        public S get(final int index) {
            return (S)this.parameterDescriptions.get(index);
        }
        
        @Override
        public int size() {
            return this.parameterDescriptions.size();
        }
        
        public static class ForTypes extends AbstractBase<ParameterDescription.InDefinedShape>
        {
            private final MethodDescription.InDefinedShape methodDescription;
            private final List<? extends TypeDefinition> typeDefinitions;
            
            public ForTypes(final MethodDescription.InDefinedShape methodDescription, final TypeDefinition... typeDefinition) {
                this(methodDescription, Arrays.asList((TypeDefinition[])typeDefinition));
            }
            
            public ForTypes(final MethodDescription.InDefinedShape methodDescription, final List<? extends TypeDefinition> typeDefinitions) {
                this.methodDescription = methodDescription;
                this.typeDefinitions = typeDefinitions;
            }
            
            @Override
            public ParameterDescription.InDefinedShape get(final int index) {
                int offset = this.methodDescription.isStatic() ? 0 : 1;
                for (int previous = 0; previous < index; ++previous) {
                    offset += ((TypeDefinition)this.typeDefinitions.get(previous)).getStackSize().getSize();
                }
                return new ParameterDescription.Latent(this.methodDescription, ((TypeDefinition)this.typeDefinitions.get(index)).asGenericType(), index, offset);
            }
            
            @Override
            public int size() {
                return this.typeDefinitions.size();
            }
        }
    }
    
    public static class ForTokens extends AbstractBase<ParameterDescription.InDefinedShape>
    {
        private final MethodDescription.InDefinedShape declaringMethod;
        private final List<? extends ParameterDescription.Token> tokens;
        
        public ForTokens(final MethodDescription.InDefinedShape declaringMethod, final List<? extends ParameterDescription.Token> tokens) {
            this.declaringMethod = declaringMethod;
            this.tokens = tokens;
        }
        
        @Override
        public ParameterDescription.InDefinedShape get(final int index) {
            int offset = this.declaringMethod.isStatic() ? 0 : 1;
            for (final ParameterDescription.Token token : this.tokens.subList(0, index)) {
                offset += token.getType().getStackSize().getSize();
            }
            return new ParameterDescription.Latent(this.declaringMethod, (ParameterDescription.Token)this.tokens.get(index), index, offset);
        }
        
        @Override
        public int size() {
            return this.tokens.size();
        }
    }
    
    public static class TypeSubstituting extends AbstractBase<ParameterDescription.InGenericShape>
    {
        private final MethodDescription.InGenericShape declaringMethod;
        private final List<? extends ParameterDescription> parameterDescriptions;
        private final TypeDescription.Generic.Visitor<? extends TypeDescription.Generic> visitor;
        
        public TypeSubstituting(final MethodDescription.InGenericShape declaringMethod, final List<? extends ParameterDescription> parameterDescriptions, final TypeDescription.Generic.Visitor<? extends TypeDescription.Generic> visitor) {
            this.declaringMethod = declaringMethod;
            this.parameterDescriptions = parameterDescriptions;
            this.visitor = visitor;
        }
        
        @Override
        public ParameterDescription.InGenericShape get(final int index) {
            return new ParameterDescription.TypeSubstituting(this.declaringMethod, (ParameterDescription)this.parameterDescriptions.get(index), this.visitor);
        }
        
        @Override
        public int size() {
            return this.parameterDescriptions.size();
        }
    }
    
    public static class Empty<S extends ParameterDescription> extends FilterableList.Empty<S, ParameterList<S>> implements ParameterList<S>
    {
        public boolean hasExplicitMetaData() {
            return true;
        }
        
        public TypeList.Generic asTypeList() {
            return new TypeList.Generic.Empty();
        }
        
        public ByteCodeElement.Token.TokenList<ParameterDescription.Token> asTokenList(final ElementMatcher<? super TypeDescription> matcher) {
            return new ByteCodeElement.Token.TokenList<ParameterDescription.Token>(new ParameterDescription.Token[0]);
        }
        
        public ParameterList<ParameterDescription.InDefinedShape> asDefined() {
            return (ParameterList<ParameterDescription.InDefinedShape>)this;
        }
    }
}
