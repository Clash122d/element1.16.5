// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method;

import java.util.Collections;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.MethodComparator;
import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.ConstructorComparator;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.GraalImageCode;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.ByteCodeElement;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatcher;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.FilterableList;

public interface MethodList<T extends MethodDescription> extends FilterableList<T, MethodList<T>>
{
    ByteCodeElement.Token.TokenList<MethodDescription.Token> asTokenList(final ElementMatcher<? super TypeDescription> p0);
    
    List<MethodDescription.SignatureToken> asSignatureTokenList();
    
    List<MethodDescription.SignatureToken> asSignatureTokenList(final ElementMatcher<? super TypeDescription> p0, final TypeDescription p1);
    
    MethodList<MethodDescription.InDefinedShape> asDefined();
    
    public abstract static class AbstractBase<S extends MethodDescription> extends FilterableList.AbstractBase<S, MethodList<S>> implements MethodList<S>
    {
        @Override
        protected MethodList<S> wrap(final List<S> values) {
            return new Explicit<S>((List<? extends S>)values);
        }
        
        public ByteCodeElement.Token.TokenList<MethodDescription.Token> asTokenList(final ElementMatcher<? super TypeDescription> matcher) {
            final List<MethodDescription.Token> tokens = new ArrayList<MethodDescription.Token>(this.size());
            for (final MethodDescription methodDescription : this) {
                tokens.add(((ByteCodeElement.TypeDependant<T, MethodDescription.Token>)methodDescription).asToken(matcher));
            }
            return new ByteCodeElement.Token.TokenList<MethodDescription.Token>(tokens);
        }
        
        public List<MethodDescription.SignatureToken> asSignatureTokenList() {
            final List<MethodDescription.SignatureToken> tokens = new ArrayList<MethodDescription.SignatureToken>(this.size());
            for (final MethodDescription methodDescription : this) {
                tokens.add(methodDescription.asSignatureToken());
            }
            return tokens;
        }
        
        public List<MethodDescription.SignatureToken> asSignatureTokenList(final ElementMatcher<? super TypeDescription> matcher, final TypeDescription typeDescription) {
            final List<MethodDescription.SignatureToken> tokens = new ArrayList<MethodDescription.SignatureToken>(this.size());
            for (final MethodDescription methodDescription : this) {
                tokens.add(((ByteCodeElement.TypeDependant<T, MethodDescription.Token>)methodDescription).asToken(matcher).asSignatureToken(typeDescription));
            }
            return tokens;
        }
        
        public MethodList<MethodDescription.InDefinedShape> asDefined() {
            final List<MethodDescription.InDefinedShape> declaredForms = new ArrayList<MethodDescription.InDefinedShape>(this.size());
            for (final MethodDescription methodDescription : this) {
                declaredForms.add(((ByteCodeElement.TypeDependant<MethodDescription.InDefinedShape, S>)methodDescription).asDefined());
            }
            return new Explicit<MethodDescription.InDefinedShape>(declaredForms);
        }
    }
    
    public static class ForLoadedMethods extends AbstractBase<MethodDescription.InDefinedShape>
    {
        private final List<? extends Method> methods;
        private final List<? extends Constructor<?>> constructors;
        
        public ForLoadedMethods(final Class<?> type) {
            this(GraalImageCode.getCurrent().sorted(type.getDeclaredConstructors(), ConstructorComparator.INSTANCE), GraalImageCode.getCurrent().sorted(type.getDeclaredMethods(), MethodComparator.INSTANCE));
        }
        
        public ForLoadedMethods(final Constructor<?>[] constructor, final Method[] method) {
            this(Arrays.asList((Constructor<?>[])constructor), Arrays.asList((Method[])method));
        }
        
        public ForLoadedMethods(final List<? extends Constructor<?>> constructors, final List<? extends Method> methods) {
            this.constructors = constructors;
            this.methods = methods;
        }
        
        @Override
        public MethodDescription.InDefinedShape get(final int index) {
            return (MethodDescription.InDefinedShape)((index < this.constructors.size()) ? new MethodDescription.ForLoadedConstructor((Constructor<?>)this.constructors.get(index)) : new MethodDescription.ForLoadedMethod((Method)this.methods.get(index - this.constructors.size())));
        }
        
        @Override
        public int size() {
            return this.constructors.size() + this.methods.size();
        }
    }
    
    public static class Explicit<S extends MethodDescription> extends AbstractBase<S>
    {
        private final List<? extends S> methodDescriptions;
        
        public Explicit(final S... methodDescription) {
            this(Arrays.asList((S[])methodDescription));
        }
        
        public Explicit(final List<? extends S> methodDescriptions) {
            this.methodDescriptions = methodDescriptions;
        }
        
        @Override
        public S get(final int index) {
            return (S)this.methodDescriptions.get(index);
        }
        
        @Override
        public int size() {
            return this.methodDescriptions.size();
        }
    }
    
    public static class ForTokens extends AbstractBase<MethodDescription.InDefinedShape>
    {
        private final TypeDescription declaringType;
        private final List<? extends MethodDescription.Token> tokens;
        
        public ForTokens(final TypeDescription declaringType, final MethodDescription.Token... token) {
            this(declaringType, Arrays.asList((MethodDescription.Token[])token));
        }
        
        public ForTokens(final TypeDescription declaringType, final List<? extends MethodDescription.Token> tokens) {
            this.declaringType = declaringType;
            this.tokens = tokens;
        }
        
        @Override
        public MethodDescription.InDefinedShape get(final int index) {
            return new MethodDescription.Latent(this.declaringType, (MethodDescription.Token)this.tokens.get(index));
        }
        
        @Override
        public int size() {
            return this.tokens.size();
        }
    }
    
    public static class TypeSubstituting extends AbstractBase<MethodDescription.InGenericShape>
    {
        protected final TypeDescription.Generic declaringType;
        protected final List<? extends MethodDescription> methodDescriptions;
        protected final TypeDescription.Generic.Visitor<? extends TypeDescription.Generic> visitor;
        
        public TypeSubstituting(final TypeDescription.Generic declaringType, final List<? extends MethodDescription> methodDescriptions, final TypeDescription.Generic.Visitor<? extends TypeDescription.Generic> visitor) {
            this.declaringType = declaringType;
            this.methodDescriptions = methodDescriptions;
            this.visitor = visitor;
        }
        
        @Override
        public MethodDescription.InGenericShape get(final int index) {
            return new MethodDescription.TypeSubstituting(this.declaringType, (MethodDescription)this.methodDescriptions.get(index), this.visitor);
        }
        
        @Override
        public int size() {
            return this.methodDescriptions.size();
        }
    }
    
    public static class Empty<S extends MethodDescription> extends FilterableList.Empty<S, MethodList<S>> implements MethodList<S>
    {
        public ByteCodeElement.Token.TokenList<MethodDescription.Token> asTokenList(final ElementMatcher<? super TypeDescription> matcher) {
            return new ByteCodeElement.Token.TokenList<MethodDescription.Token>(new MethodDescription.Token[0]);
        }
        
        public List<MethodDescription.SignatureToken> asSignatureTokenList() {
            return Collections.emptyList();
        }
        
        public List<MethodDescription.SignatureToken> asSignatureTokenList(final ElementMatcher<? super TypeDescription> matcher, final TypeDescription typeDescription) {
            return Collections.emptyList();
        }
        
        public MethodList<MethodDescription.InDefinedShape> asDefined() {
            return (MethodList<MethodDescription.InDefinedShape>)this;
        }
    }
}
