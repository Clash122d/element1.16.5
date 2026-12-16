// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.FilterableList;
import java.util.Iterator;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.annotation.AnnotationSource;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription.Generic.Visitor.Substitutor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.annotation.AnnotationValue;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.ParameterList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.TypeVariableSource;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.ParameterDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeVariableToken;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.ByteCodeElement;
import ru.elementcraft.commons.__libraries__.javax.annotation.Nonnull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.annotation.AnnotationList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDefinition;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.annotation.AnnotationDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatcher;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatchers;
import java.util.Collection;
import java.util.List;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.modifier.ModifierContributor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.field.FieldDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;

public interface Transformer<T>
{
    T transform(final TypeDescription p0, final T p1);
    
    public enum NoOp implements Transformer<Object>
    {
        INSTANCE;
        
        public static <T> Transformer<T> make() {
            return (Transformer<T>)NoOp.INSTANCE;
        }
        
        public Object transform(final TypeDescription instrumentedType, final Object target) {
            return target;
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class ForField implements Transformer<FieldDescription>
    {
        private final Transformer<FieldDescription.Token> transformer;
        
        public ForField(final Transformer<FieldDescription.Token> transformer) {
            this.transformer = transformer;
        }
        
        public static Transformer<FieldDescription> withModifiers(final ModifierContributor.ForField... modifierContributor) {
            return withModifiers(Arrays.asList((ModifierContributor.ForField[])modifierContributor));
        }
        
        public static Transformer<FieldDescription> withModifiers(final List<? extends ModifierContributor.ForField> modifierContributors) {
            return new ForField(new FieldModifierTransformer(ModifierContributor.Resolver.of((Collection<? extends ModifierContributor.ForField>)modifierContributors)));
        }
        
        @SuppressFBWarnings(value = { "NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE" }, justification = "Assuming declaring type for type member.")
        public FieldDescription transform(final TypeDescription instrumentedType, final FieldDescription fieldDescription) {
            return new TransformedField(instrumentedType, fieldDescription.getDeclaringType(), this.transformer.transform(instrumentedType, ((ByteCodeElement.TypeDependant<T, FieldDescription.Token>)fieldDescription).asToken(ElementMatchers.none())), ((ByteCodeElement.TypeDependant<FieldDescription.InDefinedShape, S>)fieldDescription).asDefined());
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.transformer.equals(((ForField)o).transformer));
        }
        
        @Override
        public int hashCode() {
            return this.getClass().hashCode() * 31 + this.transformer.hashCode();
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        protected static class FieldModifierTransformer implements Transformer<FieldDescription.Token>
        {
            private final ModifierContributor.Resolver<ModifierContributor.ForField> resolver;
            
            protected FieldModifierTransformer(final ModifierContributor.Resolver<ModifierContributor.ForField> resolver) {
                this.resolver = resolver;
            }
            
            public FieldDescription.Token transform(final TypeDescription instrumentedType, final FieldDescription.Token target) {
                return new FieldDescription.Token(target.getName(), this.resolver.resolve(target.getModifiers()), target.getType(), target.getAnnotations());
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.resolver.equals(((FieldModifierTransformer)o).resolver));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.resolver.hashCode();
            }
        }
        
        protected static class TransformedField extends FieldDescription.AbstractBase
        {
            private final TypeDescription instrumentedType;
            private final TypeDefinition declaringType;
            private final FieldDescription.Token token;
            private final FieldDescription.InDefinedShape fieldDescription;
            
            protected TransformedField(final TypeDescription instrumentedType, final TypeDefinition declaringType, final FieldDescription.Token token, final FieldDescription.InDefinedShape fieldDescription) {
                this.instrumentedType = instrumentedType;
                this.declaringType = declaringType;
                this.token = token;
                this.fieldDescription = fieldDescription;
            }
            
            public TypeDescription.Generic getType() {
                return this.token.getType().accept((TypeDescription.Generic.Visitor<TypeDescription.Generic>)TypeDescription.Generic.Visitor.Substitutor.ForAttachment.of(this.instrumentedType));
            }
            
            public AnnotationList getDeclaredAnnotations() {
                return this.token.getAnnotations();
            }
            
            @Nonnull
            public TypeDefinition getDeclaringType() {
                return this.declaringType;
            }
            
            public int getModifiers() {
                return this.token.getModifiers();
            }
            
            public FieldDescription.InDefinedShape asDefined() {
                return this.fieldDescription;
            }
            
            public String getName() {
                return this.token.getName();
            }
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class ForMethod implements Transformer<MethodDescription>
    {
        private final Transformer<MethodDescription.Token> transformer;
        
        public ForMethod(final Transformer<MethodDescription.Token> transformer) {
            this.transformer = transformer;
        }
        
        public static Transformer<MethodDescription> withModifiers(final ModifierContributor.ForMethod... modifierContributor) {
            return withModifiers(Arrays.asList((ModifierContributor.ForMethod[])modifierContributor));
        }
        
        public static Transformer<MethodDescription> withModifiers(final List<? extends ModifierContributor.ForMethod> modifierContributors) {
            return new ForMethod(new MethodModifierTransformer(ModifierContributor.Resolver.of((Collection<? extends ModifierContributor.ForMethod>)modifierContributors)));
        }
        
        public MethodDescription transform(final TypeDescription instrumentedType, final MethodDescription methodDescription) {
            return new TransformedMethod(instrumentedType, methodDescription.getDeclaringType(), this.transformer.transform(instrumentedType, ((ByteCodeElement.TypeDependant<T, MethodDescription.Token>)methodDescription).asToken(ElementMatchers.none())), ((ByteCodeElement.TypeDependant<MethodDescription.InDefinedShape, S>)methodDescription).asDefined());
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.transformer.equals(((ForMethod)o).transformer));
        }
        
        @Override
        public int hashCode() {
            return this.getClass().hashCode() * 31 + this.transformer.hashCode();
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        protected static class MethodModifierTransformer implements Transformer<MethodDescription.Token>
        {
            private final ModifierContributor.Resolver<ModifierContributor.ForMethod> resolver;
            
            protected MethodModifierTransformer(final ModifierContributor.Resolver<ModifierContributor.ForMethod> resolver) {
                this.resolver = resolver;
            }
            
            public MethodDescription.Token transform(final TypeDescription instrumentedType, final MethodDescription.Token target) {
                return new MethodDescription.Token(target.getName(), this.resolver.resolve(target.getModifiers()), (List<? extends TypeVariableToken>)target.getTypeVariableTokens(), target.getReturnType(), (List<? extends ParameterDescription.Token>)target.getParameterTokens(), target.getExceptionTypes(), target.getAnnotations(), target.getDefaultValue(), target.getReceiverType());
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.resolver.equals(((MethodModifierTransformer)o).resolver));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.resolver.hashCode();
            }
        }
        
        protected static class TransformedMethod extends MethodDescription.AbstractBase
        {
            private final TypeDescription instrumentedType;
            private final TypeDefinition declaringType;
            private final MethodDescription.Token token;
            private final MethodDescription.InDefinedShape methodDescription;
            
            protected TransformedMethod(final TypeDescription instrumentedType, final TypeDefinition declaringType, final MethodDescription.Token token, final MethodDescription.InDefinedShape methodDescription) {
                this.instrumentedType = instrumentedType;
                this.declaringType = declaringType;
                this.token = token;
                this.methodDescription = methodDescription;
            }
            
            public TypeList.Generic getTypeVariables() {
                return new TypeList.Generic.ForDetachedTypes.OfTypeVariables(this, (List<? extends TypeVariableToken>)this.token.getTypeVariableTokens(), new AttachmentVisitor());
            }
            
            public TypeDescription.Generic getReturnType() {
                return this.token.getReturnType().accept((TypeDescription.Generic.Visitor<TypeDescription.Generic>)new AttachmentVisitor());
            }
            
            public ParameterList<?> getParameters() {
                return new TransformedParameterList();
            }
            
            public TypeList.Generic getExceptionTypes() {
                return new TypeList.Generic.ForDetachedTypes(this.token.getExceptionTypes(), new AttachmentVisitor());
            }
            
            public AnnotationList getDeclaredAnnotations() {
                return this.token.getAnnotations();
            }
            
            public String getInternalName() {
                return this.token.getName();
            }
            
            @Nonnull
            public TypeDefinition getDeclaringType() {
                return this.declaringType;
            }
            
            public int getModifiers() {
                return this.token.getModifiers();
            }
            
            @MaybeNull
            public AnnotationValue<?, ?> getDefaultValue() {
                return this.token.getDefaultValue();
            }
            
            public MethodDescription.InDefinedShape asDefined() {
                return this.methodDescription;
            }
            
            public TypeDescription.Generic getReceiverType() {
                final TypeDescription.Generic receiverType = this.token.getReceiverType();
                return (receiverType == null) ? TypeDescription.Generic.UNDEFINED : receiverType.accept((TypeDescription.Generic.Visitor<TypeDescription.Generic>)new AttachmentVisitor());
            }
            
            protected class TransformedParameterList extends ParameterList.AbstractBase<ParameterDescription>
            {
                @Override
                public ParameterDescription get(final int index) {
                    return new TransformedParameter(index, TransformedMethod.this.token.getParameterTokens().get(index));
                }
                
                @Override
                public int size() {
                    return TransformedMethod.this.token.getParameterTokens().size();
                }
            }
            
            protected class TransformedParameter extends ParameterDescription.AbstractBase
            {
                private final int index;
                private final ParameterDescription.Token parameterToken;
                
                protected TransformedParameter(final int index, final ParameterDescription.Token parameterToken) {
                    this.index = index;
                    this.parameterToken = parameterToken;
                }
                
                public TypeDescription.Generic getType() {
                    return this.parameterToken.getType().accept((TypeDescription.Generic.Visitor<TypeDescription.Generic>)new AttachmentVisitor());
                }
                
                public MethodDescription getDeclaringMethod() {
                    return TransformedMethod.this;
                }
                
                public int getIndex() {
                    return this.index;
                }
                
                public boolean isNamed() {
                    return this.parameterToken.getName() != null;
                }
                
                public boolean hasModifiers() {
                    return this.parameterToken.getModifiers() != null;
                }
                
                @Override
                public String getName() {
                    final String name = this.parameterToken.getName();
                    return (name == null) ? super.getName() : name;
                }
                
                @Override
                public int getModifiers() {
                    final Integer modifiers = this.parameterToken.getModifiers();
                    return (modifiers == null) ? super.getModifiers() : modifiers;
                }
                
                public AnnotationList getDeclaredAnnotations() {
                    return this.parameterToken.getAnnotations();
                }
                
                public ParameterDescription.InDefinedShape asDefined() {
                    return TransformedMethod.this.methodDescription.getParameters().get(this.index);
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance(includeSyntheticFields = true)
            protected class AttachmentVisitor extends WithoutTypeSubstitution
            {
                final /* synthetic */ TransformedMethod this$0;
                
                public TypeDescription.Generic onTypeVariable(final TypeDescription.Generic typeVariable) {
                    final TypeList.Generic candidates = ((FilterableList<Object, TypeList.Generic>)TransformedMethod.this.getTypeVariables()).filter(ElementMatchers.named(typeVariable.getSymbol()));
                    return new TypeDescription.Generic.OfTypeVariable.WithAnnotationOverlay(candidates.isEmpty() ? TransformedMethod.this.instrumentedType.findExpectedVariable(typeVariable.getSymbol()) : ((FilterableList<TypeDescription.Generic, S>)candidates).getOnly(), typeVariable);
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && TransformedMethod.this.equals(((AttachmentVisitor)o).this$0));
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + TransformedMethod.this.hashCode();
                }
            }
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class Compound<S> implements Transformer<S>
    {
        private final List<Transformer<S>> transformers;
        
        public Compound(final Transformer<S>... transformer) {
            this(Arrays.asList((Transformer<S>[])transformer));
        }
        
        public Compound(final List<? extends Transformer<S>> transformers) {
            this.transformers = new ArrayList<Transformer<S>>();
            for (final Transformer<S> transformer : transformers) {
                if (transformer instanceof Compound) {
                    this.transformers.addAll(((Compound)transformer).transformers);
                }
                else {
                    if (transformer instanceof NoOp) {
                        continue;
                    }
                    this.transformers.add(transformer);
                }
            }
        }
        
        public S transform(final TypeDescription instrumentedType, S target) {
            for (final Transformer<S> transformer : this.transformers) {
                target = transformer.transform(instrumentedType, target);
            }
            return target;
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.transformers.equals(((Compound)o).transformers));
        }
        
        @Override
        public int hashCode() {
            return this.getClass().hashCode() * 31 + this.transformers.hashCode();
        }
    }
}
