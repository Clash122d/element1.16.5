// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.subclass;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.MethodCall;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.Transformer;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.Implementation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.SuperMethodCall;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.LatentMatcher;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatcher;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatchers;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodList;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.attribute.MethodAttributeAppender;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.annotation.AnnotationDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.ParameterDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeVariableToken;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.MethodRegistry;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodDescription;
import java.util.List;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;

public interface ConstructorStrategy
{
    List<MethodDescription.Token> extractConstructors(final TypeDescription p0);
    
    MethodRegistry inject(final TypeDescription p0, final MethodRegistry p1);
    
    public enum Default implements ConstructorStrategy
    {
        NO_CONSTRUCTORS {
            @Override
            protected List<MethodDescription.Token> doExtractConstructors(final TypeDescription superClass) {
                return Collections.emptyList();
            }
            
            @Override
            protected MethodRegistry doInject(final MethodRegistry methodRegistry, final MethodAttributeAppender.Factory methodAttributeAppenderFactory) {
                return methodRegistry;
            }
        }, 
        DEFAULT_CONSTRUCTOR {
            @Override
            protected List<MethodDescription.Token> doExtractConstructors(final TypeDescription instrumentedType) {
                final TypeDescription.Generic superClass = instrumentedType.getSuperClass();
                final MethodList<?> defaultConstructors = (superClass == null) ? new MethodList.Empty<Object>() : superClass.getDeclaredMethods().filter(ElementMatchers.isConstructor().and((ElementMatcher<? super Object>)ElementMatchers.takesArguments(0)).and((ElementMatcher<? super Object>)ElementMatchers.isVisibleTo(instrumentedType)));
                if (defaultConstructors.size() == 1) {
                    return Collections.singletonList(new MethodDescription.Token(1));
                }
                throw new IllegalArgumentException(instrumentedType.getSuperClass() + " declares no constructor that is visible to " + instrumentedType);
            }
            
            @Override
            protected MethodRegistry doInject(final MethodRegistry methodRegistry, final MethodAttributeAppender.Factory methodAttributeAppenderFactory) {
                return methodRegistry.append(new LatentMatcher.Resolved<Object>(ElementMatchers.isConstructor()), new MethodRegistry.Handler.ForImplementation(SuperMethodCall.INSTANCE), methodAttributeAppenderFactory, Transformer.NoOp.make());
            }
        }, 
        IMITATE_SUPER_CLASS {
            @Override
            protected List<MethodDescription.Token> doExtractConstructors(final TypeDescription instrumentedType) {
                final TypeDescription.Generic superClass = instrumentedType.getSuperClass();
                return ((superClass == null) ? new MethodList.Empty() : ((MethodList)superClass.getDeclaredMethods().filter(ElementMatchers.isConstructor().and((ElementMatcher<? super Object>)ElementMatchers.isVisibleTo(instrumentedType))))).asTokenList(ElementMatchers.is(instrumentedType));
            }
            
            public MethodRegistry doInject(final MethodRegistry methodRegistry, final MethodAttributeAppender.Factory methodAttributeAppenderFactory) {
                return methodRegistry.append(new LatentMatcher.Resolved<Object>(ElementMatchers.isConstructor()), new MethodRegistry.Handler.ForImplementation(SuperMethodCall.INSTANCE), methodAttributeAppenderFactory, Transformer.NoOp.make());
            }
        }, 
        IMITATE_SUPER_CLASS_PUBLIC {
            @Override
            protected List<MethodDescription.Token> doExtractConstructors(final TypeDescription instrumentedType) {
                final TypeDescription.Generic superClass = instrumentedType.getSuperClass();
                return ((superClass == null) ? new MethodList.Empty() : ((MethodList)superClass.getDeclaredMethods().filter(ElementMatchers.isPublic().and((ElementMatcher<? super Object>)ElementMatchers.isConstructor())))).asTokenList(ElementMatchers.is(instrumentedType));
            }
            
            public MethodRegistry doInject(final MethodRegistry methodRegistry, final MethodAttributeAppender.Factory methodAttributeAppenderFactory) {
                return methodRegistry.append(new LatentMatcher.Resolved<Object>(ElementMatchers.isConstructor()), new MethodRegistry.Handler.ForImplementation(SuperMethodCall.INSTANCE), methodAttributeAppenderFactory, Transformer.NoOp.make());
            }
        }, 
        IMITATE_SUPER_CLASS_OPENING {
            @Override
            protected List<MethodDescription.Token> doExtractConstructors(final TypeDescription instrumentedType) {
                final TypeDescription.Generic superClass = instrumentedType.getSuperClass();
                return ((superClass == null) ? new MethodList.Empty() : ((MethodList)superClass.getDeclaredMethods().filter(ElementMatchers.isConstructor().and((ElementMatcher<? super Object>)ElementMatchers.isVisibleTo(instrumentedType))))).asTokenList(ElementMatchers.is(instrumentedType));
            }
            
            public MethodRegistry doInject(final MethodRegistry methodRegistry, final MethodAttributeAppender.Factory methodAttributeAppenderFactory) {
                return methodRegistry.append(new LatentMatcher.Resolved<Object>(ElementMatchers.isConstructor()), new MethodRegistry.Handler.ForImplementation(SuperMethodCall.INSTANCE), methodAttributeAppenderFactory, Transformer.NoOp.make());
            }
            
            @Override
            protected int resolveModifier(final int modifiers) {
                return 1;
            }
        };
        
        public List<MethodDescription.Token> extractConstructors(final TypeDescription instrumentedType) {
            final List<MethodDescription.Token> tokens = this.doExtractConstructors(instrumentedType);
            final List<MethodDescription.Token> stripped = new ArrayList<MethodDescription.Token>(tokens.size());
            for (final MethodDescription.Token token : tokens) {
                stripped.add(new MethodDescription.Token(token.getName(), this.resolveModifier(token.getModifiers()), (List<? extends TypeVariableToken>)token.getTypeVariableTokens(), token.getReturnType(), (List<? extends ParameterDescription.Token>)token.getParameterTokens(), token.getExceptionTypes(), token.getAnnotations(), token.getDefaultValue(), TypeDescription.Generic.UNDEFINED));
            }
            return stripped;
        }
        
        protected int resolveModifier(final int modifiers) {
            return modifiers;
        }
        
        protected abstract List<MethodDescription.Token> doExtractConstructors(final TypeDescription p0);
        
        public MethodRegistry inject(final TypeDescription instrumentedType, final MethodRegistry methodRegistry) {
            return this.doInject(methodRegistry, MethodAttributeAppender.NoOp.INSTANCE);
        }
        
        protected abstract MethodRegistry doInject(final MethodRegistry p0, final MethodAttributeAppender.Factory p1);
        
        public ConstructorStrategy with(final MethodAttributeAppender.Factory methodAttributeAppenderFactory) {
            return new WithMethodAttributeAppenderFactory(this, methodAttributeAppenderFactory);
        }
        
        public ConstructorStrategy withInheritedAnnotations() {
            return new WithMethodAttributeAppenderFactory(this, MethodAttributeAppender.ForInstrumentedMethod.EXCLUDING_RECEIVER);
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        protected static class WithMethodAttributeAppenderFactory implements ConstructorStrategy
        {
            private final Default delegate;
            private final MethodAttributeAppender.Factory methodAttributeAppenderFactory;
            
            protected WithMethodAttributeAppenderFactory(final Default delegate, final MethodAttributeAppender.Factory methodAttributeAppenderFactory) {
                this.delegate = delegate;
                this.methodAttributeAppenderFactory = methodAttributeAppenderFactory;
            }
            
            public List<MethodDescription.Token> extractConstructors(final TypeDescription instrumentedType) {
                return this.delegate.extractConstructors(instrumentedType);
            }
            
            public MethodRegistry inject(final TypeDescription instrumentedType, final MethodRegistry methodRegistry) {
                return this.delegate.doInject(methodRegistry, this.methodAttributeAppenderFactory);
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.delegate.equals(((WithMethodAttributeAppenderFactory)o).delegate) && this.methodAttributeAppenderFactory.equals(((WithMethodAttributeAppenderFactory)o).methodAttributeAppenderFactory));
            }
            
            @Override
            public int hashCode() {
                return (this.getClass().hashCode() * 31 + this.delegate.hashCode()) * 31 + this.methodAttributeAppenderFactory.hashCode();
            }
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class ForDefaultConstructor implements ConstructorStrategy
    {
        private final ElementMatcher<? super MethodDescription> elementMatcher;
        private final MethodAttributeAppender.Factory methodAttributeAppenderFactory;
        
        public ForDefaultConstructor() {
            this(ElementMatchers.any());
        }
        
        public ForDefaultConstructor(final ElementMatcher<? super MethodDescription> elementMatcher) {
            this(elementMatcher, MethodAttributeAppender.NoOp.INSTANCE);
        }
        
        public ForDefaultConstructor(final MethodAttributeAppender.Factory methodAttributeAppenderFactory) {
            this(ElementMatchers.any(), methodAttributeAppenderFactory);
        }
        
        public ForDefaultConstructor(final ElementMatcher<? super MethodDescription> elementMatcher, final MethodAttributeAppender.Factory methodAttributeAppenderFactory) {
            this.elementMatcher = elementMatcher;
            this.methodAttributeAppenderFactory = methodAttributeAppenderFactory;
        }
        
        public List<MethodDescription.Token> extractConstructors(final TypeDescription instrumentedType) {
            final TypeDescription.Generic superClass = instrumentedType.getSuperClass();
            if (superClass == null) {
                throw new IllegalArgumentException("Cannot extract constructors for " + instrumentedType);
            }
            if (superClass.getDeclaredMethods().filter(ElementMatchers.isConstructor()).isEmpty()) {
                throw new IllegalStateException("Cannot define default constructor for class without super class constructor");
            }
            return Collections.singletonList(new MethodDescription.Token(1));
        }
        
        public MethodRegistry inject(final TypeDescription instrumentedType, final MethodRegistry methodRegistry) {
            final TypeDescription.Generic superClass = instrumentedType.getSuperClass();
            if (superClass == null) {
                throw new IllegalArgumentException("Cannot inject constructors for " + instrumentedType);
            }
            MethodList<?> candidates = superClass.getDeclaredMethods().filter(ElementMatchers.isConstructor().and((ElementMatcher<? super Object>)this.elementMatcher));
            if (candidates.isEmpty()) {
                throw new IllegalStateException("No possible candidate for super constructor invocation in " + superClass);
            }
            if (!candidates.filter(ElementMatchers.takesArguments(0)).isEmpty()) {
                candidates = candidates.filter((ElementMatcher<? super Object>)ElementMatchers.takesArguments(0));
            }
            else if (candidates.size() > 1) {
                throw new IllegalStateException("More than one possible super constructor for constructor delegation: " + candidates);
            }
            MethodCall methodCall = MethodCall.invoke(candidates.getOnly());
            for (final TypeDescription typeDescription : candidates.getOnly().getParameters().asTypeList().asErasures()) {
                methodCall = methodCall.with(new Object[] { typeDescription.getDefaultValue() });
            }
            return methodRegistry.append(new LatentMatcher.Resolved<Object>(ElementMatchers.isConstructor().and((ElementMatcher<? super Object>)ElementMatchers.takesArguments(0))), new MethodRegistry.Handler.ForImplementation(methodCall), this.methodAttributeAppenderFactory, Transformer.NoOp.make());
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.elementMatcher.equals(((ForDefaultConstructor)o).elementMatcher) && this.methodAttributeAppenderFactory.equals(((ForDefaultConstructor)o).methodAttributeAppenderFactory));
        }
        
        @Override
        public int hashCode() {
            return (this.getClass().hashCode() * 31 + this.elementMatcher.hashCode()) * 31 + this.methodAttributeAppenderFactory.hashCode();
        }
    }
}
