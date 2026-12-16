// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.description;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatcher;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.FilterableList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.annotation.AnnotationSource;

public interface ByteCodeElement extends NamedElement.WithRuntimeName, NamedElement.WithDescriptor, ModifierReviewable.OfByteCodeElement, DeclaredByType, AnnotationSource
{
    boolean isVisibleTo(final TypeDescription p0);
    
    boolean isAccessibleTo(final TypeDescription p0);
    
    public interface Token<T extends Token<T>>
    {
        T accept(final TypeDescription.Generic.Visitor<? extends TypeDescription.Generic> p0);
        
        public static class TokenList<S extends Token<S>> extends FilterableList.AbstractBase<S, TokenList<S>>
        {
            private final List<? extends S> tokens;
            
            public TokenList(final S... token) {
                this(Arrays.asList((S[])token));
            }
            
            public TokenList(final List<? extends S> tokens) {
                this.tokens = tokens;
            }
            
            public TokenList<S> accept(final TypeDescription.Generic.Visitor<? extends TypeDescription.Generic> visitor) {
                final List<S> tokens = new ArrayList<S>(this.tokens.size());
                for (final S token : this.tokens) {
                    tokens.add(token.accept(visitor));
                }
                return new TokenList<S>((List<? extends S>)tokens);
            }
            
            @Override
            protected TokenList<S> wrap(final List<S> values) {
                return new TokenList<S>((List<? extends S>)values);
            }
            
            @Override
            public S get(final int index) {
                return (S)this.tokens.get(index);
            }
            
            @Override
            public int size() {
                return this.tokens.size();
            }
        }
    }
    
    public interface Member extends WithMandatoryDeclaration, ByteCodeElement, NamedElement.WithGenericName
    {
    }
    
    public interface TypeDependant<T extends TypeDependant<?, S>, S extends Token<S>>
    {
        T asDefined();
        
        S asToken(final ElementMatcher<? super TypeDescription> p0);
    }
}
