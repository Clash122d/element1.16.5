// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.description.field;

import java.util.Arrays;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.List;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.ByteCodeElement;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatcher;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.FilterableList;

public interface FieldList<T extends FieldDescription> extends FilterableList<T, FieldList<T>>
{
    ByteCodeElement.Token.TokenList<FieldDescription.Token> asTokenList(final ElementMatcher<? super TypeDescription> p0);
    
    FieldList<FieldDescription.InDefinedShape> asDefined();
    
    public abstract static class AbstractBase<S extends FieldDescription> extends FilterableList.AbstractBase<S, FieldList<S>> implements FieldList<S>
    {
        public ByteCodeElement.Token.TokenList<FieldDescription.Token> asTokenList(final ElementMatcher<? super TypeDescription> matcher) {
            final List<FieldDescription.Token> tokens = new ArrayList<FieldDescription.Token>(this.size());
            for (final FieldDescription fieldDescription : this) {
                tokens.add(((ByteCodeElement.TypeDependant<T, FieldDescription.Token>)fieldDescription).asToken(matcher));
            }
            return new ByteCodeElement.Token.TokenList<FieldDescription.Token>(tokens);
        }
        
        public FieldList<FieldDescription.InDefinedShape> asDefined() {
            final List<FieldDescription.InDefinedShape> declaredForms = new ArrayList<FieldDescription.InDefinedShape>(this.size());
            for (final FieldDescription fieldDescription : this) {
                declaredForms.add(((ByteCodeElement.TypeDependant<FieldDescription.InDefinedShape, S>)fieldDescription).asDefined());
            }
            return new Explicit<FieldDescription.InDefinedShape>(declaredForms);
        }
        
        @Override
        protected FieldList<S> wrap(final List<S> values) {
            return new Explicit<S>((List<? extends S>)values);
        }
    }
    
    public static class ForLoadedFields extends AbstractBase<FieldDescription.InDefinedShape>
    {
        private final List<? extends Field> fields;
        
        public ForLoadedFields(final Field... field) {
            this(Arrays.asList((Field[])field));
        }
        
        public ForLoadedFields(final List<? extends Field> fields) {
            this.fields = fields;
        }
        
        @Override
        public FieldDescription.InDefinedShape get(final int index) {
            return new FieldDescription.ForLoadedField((Field)this.fields.get(index));
        }
        
        @Override
        public int size() {
            return this.fields.size();
        }
    }
    
    public static class Explicit<S extends FieldDescription> extends AbstractBase<S>
    {
        private final List<? extends S> fieldDescriptions;
        
        public Explicit(final S... fieldDescription) {
            this(Arrays.asList((S[])fieldDescription));
        }
        
        public Explicit(final List<? extends S> fieldDescriptions) {
            this.fieldDescriptions = fieldDescriptions;
        }
        
        @Override
        public S get(final int index) {
            return (S)this.fieldDescriptions.get(index);
        }
        
        @Override
        public int size() {
            return this.fieldDescriptions.size();
        }
    }
    
    public static class ForTokens extends AbstractBase<FieldDescription.InDefinedShape>
    {
        private final TypeDescription declaringType;
        private final List<? extends FieldDescription.Token> tokens;
        
        public ForTokens(final TypeDescription declaringType, final FieldDescription.Token... token) {
            this(declaringType, Arrays.asList((FieldDescription.Token[])token));
        }
        
        public ForTokens(final TypeDescription declaringType, final List<? extends FieldDescription.Token> tokens) {
            this.declaringType = declaringType;
            this.tokens = tokens;
        }
        
        @Override
        public FieldDescription.InDefinedShape get(final int index) {
            return new FieldDescription.Latent(this.declaringType, (FieldDescription.Token)this.tokens.get(index));
        }
        
        @Override
        public int size() {
            return this.tokens.size();
        }
    }
    
    public static class TypeSubstituting extends AbstractBase<FieldDescription.InGenericShape>
    {
        private final TypeDescription.Generic declaringType;
        private final List<? extends FieldDescription> fieldDescriptions;
        private final TypeDescription.Generic.Visitor<? extends TypeDescription.Generic> visitor;
        
        public TypeSubstituting(final TypeDescription.Generic declaringType, final List<? extends FieldDescription> fieldDescriptions, final TypeDescription.Generic.Visitor<? extends TypeDescription.Generic> visitor) {
            this.declaringType = declaringType;
            this.fieldDescriptions = fieldDescriptions;
            this.visitor = visitor;
        }
        
        @Override
        public FieldDescription.InGenericShape get(final int index) {
            return new FieldDescription.TypeSubstituting(this.declaringType, (FieldDescription)this.fieldDescriptions.get(index), this.visitor);
        }
        
        @Override
        public int size() {
            return this.fieldDescriptions.size();
        }
    }
    
    public static class Empty<S extends FieldDescription> extends FilterableList.Empty<S, FieldList<S>> implements FieldList<S>
    {
        public ByteCodeElement.Token.TokenList<FieldDescription.Token> asTokenList(final ElementMatcher<? super TypeDescription> matcher) {
            return new ByteCodeElement.Token.TokenList<FieldDescription.Token>(new FieldDescription.Token[0]);
        }
        
        public FieldList<FieldDescription.InDefinedShape> asDefined() {
            return (FieldList<FieldDescription.InDefinedShape>)this;
        }
    }
}
