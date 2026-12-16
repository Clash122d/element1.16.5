// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type;

import java.lang.reflect.AnnotatedElement;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.ByteCodeElement;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatcher;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.FilterableList;

public interface RecordComponentList<T extends RecordComponentDescription> extends FilterableList<T, RecordComponentList<T>>
{
    ByteCodeElement.Token.TokenList<RecordComponentDescription.Token> asTokenList(final ElementMatcher<? super TypeDescription> p0);
    
    TypeList.Generic asTypeList();
    
    RecordComponentList<RecordComponentDescription.InDefinedShape> asDefined();
    
    public abstract static class AbstractBase<S extends RecordComponentDescription> extends FilterableList.AbstractBase<S, RecordComponentList<S>> implements RecordComponentList<S>
    {
        public ByteCodeElement.Token.TokenList<RecordComponentDescription.Token> asTokenList(final ElementMatcher<? super TypeDescription> matcher) {
            final List<RecordComponentDescription.Token> tokens = new ArrayList<RecordComponentDescription.Token>(this.size());
            for (final RecordComponentDescription recordComponentDescription : this) {
                tokens.add(recordComponentDescription.asToken(matcher));
            }
            return new ByteCodeElement.Token.TokenList<RecordComponentDescription.Token>(tokens);
        }
        
        public TypeList.Generic asTypeList() {
            final List<TypeDescription.Generic> typeDescriptions = new ArrayList<TypeDescription.Generic>(this.size());
            for (final RecordComponentDescription recordComponentDescription : this) {
                typeDescriptions.add(recordComponentDescription.getType());
            }
            return new TypeList.Generic.Explicit(typeDescriptions);
        }
        
        public RecordComponentList<RecordComponentDescription.InDefinedShape> asDefined() {
            final List<RecordComponentDescription.InDefinedShape> recordComponents = new ArrayList<RecordComponentDescription.InDefinedShape>(this.size());
            for (final RecordComponentDescription recordComponentDescription : this) {
                recordComponents.add(((ByteCodeElement.TypeDependant<RecordComponentDescription.InDefinedShape, S>)recordComponentDescription).asDefined());
            }
            return new Explicit<RecordComponentDescription.InDefinedShape>(recordComponents);
        }
        
        @Override
        protected RecordComponentList<S> wrap(final List<S> values) {
            return new Explicit<S>((List<? extends S>)values);
        }
    }
    
    public static class ForLoadedRecordComponents extends AbstractBase<RecordComponentDescription.InDefinedShape>
    {
        private final List<?> recordComponents;
        
        protected ForLoadedRecordComponents(final Object... recordComponent) {
            this(Arrays.asList((Object[])recordComponent));
        }
        
        protected ForLoadedRecordComponents(final List<?> recordComponents) {
            this.recordComponents = recordComponents;
        }
        
        @Override
        public RecordComponentDescription.InDefinedShape get(final int index) {
            return new RecordComponentDescription.ForLoadedRecordComponent((AnnotatedElement)this.recordComponents.get(index));
        }
        
        @Override
        public int size() {
            return this.recordComponents.size();
        }
    }
    
    public static class Explicit<S extends RecordComponentDescription> extends AbstractBase<S>
    {
        private final List<? extends S> recordComponents;
        
        public Explicit(final S... recordComponent) {
            this(Arrays.asList((S[])recordComponent));
        }
        
        public Explicit(final List<? extends S> recordComponents) {
            this.recordComponents = recordComponents;
        }
        
        @Override
        public S get(final int index) {
            return (S)this.recordComponents.get(index);
        }
        
        @Override
        public int size() {
            return this.recordComponents.size();
        }
    }
    
    public static class ForTokens extends AbstractBase<RecordComponentDescription.InDefinedShape>
    {
        private final TypeDescription typeDescription;
        private final List<? extends RecordComponentDescription.Token> tokens;
        
        public ForTokens(final TypeDescription typeDescription, final RecordComponentDescription.Token... token) {
            this(typeDescription, Arrays.asList((RecordComponentDescription.Token[])token));
        }
        
        public ForTokens(final TypeDescription typeDescription, final List<? extends RecordComponentDescription.Token> tokens) {
            this.typeDescription = typeDescription;
            this.tokens = tokens;
        }
        
        @Override
        public RecordComponentDescription.InDefinedShape get(final int index) {
            return new RecordComponentDescription.Latent(this.typeDescription, (RecordComponentDescription.Token)this.tokens.get(index));
        }
        
        @Override
        public int size() {
            return this.tokens.size();
        }
    }
    
    public static class TypeSubstituting extends AbstractBase<RecordComponentDescription.InGenericShape>
    {
        private final TypeDescription.Generic declaringType;
        private final List<? extends RecordComponentDescription> recordComponentDescriptions;
        private final TypeDescription.Generic.Visitor<? extends TypeDescription.Generic> visitor;
        
        public TypeSubstituting(final TypeDescription.Generic declaringType, final List<? extends RecordComponentDescription> recordComponentDescriptions, final TypeDescription.Generic.Visitor<? extends TypeDescription.Generic> visitor) {
            this.declaringType = declaringType;
            this.recordComponentDescriptions = recordComponentDescriptions;
            this.visitor = visitor;
        }
        
        @Override
        public RecordComponentDescription.InGenericShape get(final int index) {
            return new RecordComponentDescription.TypeSubstituting(this.declaringType, (RecordComponentDescription)this.recordComponentDescriptions.get(index), this.visitor);
        }
        
        @Override
        public int size() {
            return this.recordComponentDescriptions.size();
        }
    }
    
    public static class Empty<S extends RecordComponentDescription> extends FilterableList.Empty<S, RecordComponentList<S>> implements RecordComponentList<S>
    {
        public RecordComponentList<RecordComponentDescription.InDefinedShape> asDefined() {
            return new Empty<RecordComponentDescription.InDefinedShape>();
        }
        
        public ByteCodeElement.Token.TokenList<RecordComponentDescription.Token> asTokenList(final ElementMatcher<? super TypeDescription> matcher) {
            return new ByteCodeElement.Token.TokenList<RecordComponentDescription.Token>(new RecordComponentDescription.Token[0]);
        }
        
        public TypeList.Generic asTypeList() {
            return new TypeList.Generic.Empty();
        }
    }
}
