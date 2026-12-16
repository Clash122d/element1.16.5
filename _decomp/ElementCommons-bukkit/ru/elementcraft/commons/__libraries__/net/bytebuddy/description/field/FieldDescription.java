// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.description.field;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeVariableToken;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.annotation.AnnotationList;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.CachedReturnPlugin;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.annotation.AnnotationDescription;
import java.util.List;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatcher;
import java.lang.annotation.Annotation;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import java.lang.reflect.GenericSignatureFormatError;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.signature.SignatureWriter;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.signature.SignatureVisitor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import ru.elementcraft.commons.__libraries__.javax.annotation.Nonnull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDefinition;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.AlwaysNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.ByteCodeElement;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.DeclaredByType;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.ModifierReviewable;

public interface FieldDescription extends ModifierReviewable.ForFieldDescription, DeclaredByType.WithMandatoryDeclaration, ByteCodeElement.Member, ByteCodeElement.TypeDependant<InDefinedShape, Token>
{
    @AlwaysNull
    public static final Object NO_DEFAULT_VALUE = null;
    
    @Nonnull
    TypeDefinition getDeclaringType();
    
    TypeDescription.Generic getType();
    
    int getActualModifiers();
    
    SignatureToken asSignatureToken();
    
    public abstract static class AbstractBase extends ModifierReviewable.AbstractBase implements FieldDescription
    {
        private transient /* synthetic */ int hashCode;
        
        public String getInternalName() {
            return this.getName();
        }
        
        public String getActualName() {
            return this.getName();
        }
        
        public String getDescriptor() {
            return this.getType().asErasure().getDescriptor();
        }
        
        @MaybeNull
        public String getGenericSignature() {
            final TypeDescription.Generic fieldType = this.getType();
            try {
                return fieldType.getSort().isNonGeneric() ? AbstractBase.NON_GENERIC_SIGNATURE : fieldType.accept((TypeDescription.Generic.Visitor<SignatureVisitor>)new TypeDescription.Generic.Visitor.ForSignatureVisitor(new SignatureWriter())).toString();
            }
            catch (final GenericSignatureFormatError ignored) {
                return AbstractBase.NON_GENERIC_SIGNATURE;
            }
        }
        
        @SuppressFBWarnings(value = { "NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE" }, justification = "Assuming declaring type for type member.")
        public boolean isVisibleTo(final TypeDescription typeDescription) {
            return this.getDeclaringType().asErasure().isVisibleTo(typeDescription) && (this.isPublic() || typeDescription.equals(this.getDeclaringType().asErasure()) || (this.isProtected() && this.getDeclaringType().asErasure().isAssignableFrom(typeDescription)) || (!this.isPrivate() && typeDescription.isSamePackage(this.getDeclaringType().asErasure())) || (this.isPrivate() && typeDescription.isNestMateOf(this.getDeclaringType().asErasure())));
        }
        
        @SuppressFBWarnings(value = { "NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE" }, justification = "Assuming declaring type for type member.")
        public boolean isAccessibleTo(final TypeDescription typeDescription) {
            return this.isPublic() || typeDescription.equals(this.getDeclaringType().asErasure()) || (!this.isPrivate() && typeDescription.isSamePackage(this.getDeclaringType().asErasure())) || (this.isPrivate() && typeDescription.isNestMateOf(this.getDeclaringType().asErasure()));
        }
        
        public int getActualModifiers() {
            return this.getModifiers() | (this.getDeclaredAnnotations().isAnnotationPresent(Deprecated.class) ? 131072 : 0);
        }
        
        public Token asToken(final ElementMatcher<? super TypeDescription> matcher) {
            return new Token(this.getName(), this.getModifiers(), this.getType().accept((TypeDescription.Generic.Visitor<TypeDescription.Generic>)new TypeDescription.Generic.Visitor.Substitutor.ForDetachment(matcher)), this.getDeclaredAnnotations());
        }
        
        public SignatureToken asSignatureToken() {
            return new SignatureToken(this.getInternalName(), this.getType().asErasure());
        }
        
        @CachedReturnPlugin.Enhance("hashCode")
        @SuppressFBWarnings(value = { "NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE" }, justification = "Assuming declaring type for type member.")
        @Override
        public int hashCode() {
            int hashCode = (this.hashCode != 0) ? 0 : (this.getDeclaringType().hashCode() + 31 * (17 + this.getName().hashCode()));
            if (hashCode == 0) {
                hashCode = this.hashCode;
            }
            else {
                this.hashCode = hashCode;
            }
            return hashCode;
        }
        
        @SuppressFBWarnings(value = { "NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE" }, justification = "Assuming declaring type for type member.")
        @Override
        public boolean equals(@MaybeNull final Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FieldDescription)) {
                return false;
            }
            final FieldDescription fieldDescription = (FieldDescription)other;
            return this.getName().equals(fieldDescription.getName()) && this.getDeclaringType().equals(fieldDescription.getDeclaringType());
        }
        
        @SuppressFBWarnings(value = { "NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE" }, justification = "Assuming declaring type for type member.")
        public String toGenericString() {
            final StringBuilder stringBuilder = new StringBuilder();
            if (this.getModifiers() != 0) {
                stringBuilder.append(Modifier.toString(this.getModifiers())).append(' ');
            }
            stringBuilder.append(this.getType().getActualName()).append(' ');
            stringBuilder.append(this.getDeclaringType().asErasure().getActualName()).append('.');
            return stringBuilder.append(this.getName()).toString();
        }
        
        @SuppressFBWarnings(value = { "NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE" }, justification = "Assuming declaring type for type member.")
        @Override
        public String toString() {
            final StringBuilder stringBuilder = new StringBuilder();
            if (this.getModifiers() != 0) {
                stringBuilder.append(Modifier.toString(this.getModifiers())).append(' ');
            }
            stringBuilder.append(this.getType().asErasure().getActualName()).append(' ');
            stringBuilder.append(this.getDeclaringType().asErasure().getActualName()).append('.');
            return stringBuilder.append(this.getName()).toString();
        }
    }
    
    public static class ForLoadedField extends InDefinedShape.AbstractBase
    {
        private final Field field;
        private transient /* synthetic */ AnnotationList declaredAnnotations;
        
        public ForLoadedField(final Field field) {
            this.field = field;
        }
        
        public TypeDescription.Generic getType() {
            if (TypeDescription.AbstractBase.RAW_TYPES) {
                return TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(this.field.getType());
            }
            return new TypeDescription.Generic.LazyProjection.ForLoadedFieldType(this.field);
        }
        
        @CachedReturnPlugin.Enhance("declaredAnnotations")
        public AnnotationList getDeclaredAnnotations() {
            AnnotationList declaredAnnotations = (this.declaredAnnotations != null) ? null : new AnnotationList.ForLoadedAnnotations(this.field.getDeclaredAnnotations());
            if (declaredAnnotations == null) {
                declaredAnnotations = this.declaredAnnotations;
            }
            else {
                this.declaredAnnotations = declaredAnnotations;
            }
            return declaredAnnotations;
        }
        
        public String getName() {
            return this.field.getName();
        }
        
        @Nonnull
        public TypeDescription getDeclaringType() {
            return TypeDescription.ForLoadedType.of(this.field.getDeclaringClass());
        }
        
        public int getModifiers() {
            return this.field.getModifiers();
        }
        
        @Override
        public boolean isSynthetic() {
            return this.field.isSynthetic();
        }
    }
    
    public static class Latent extends InDefinedShape.AbstractBase
    {
        private final TypeDescription declaringType;
        private final String name;
        private final int modifiers;
        private final TypeDescription.Generic fieldType;
        private final List<? extends AnnotationDescription> declaredAnnotations;
        
        public Latent(final TypeDescription declaringType, final Token token) {
            this(declaringType, token.getName(), token.getModifiers(), token.getType(), token.getAnnotations());
        }
        
        public Latent(final TypeDescription declaringType, final String name, final int modifiers, final TypeDescription.Generic fieldType, final List<? extends AnnotationDescription> declaredAnnotations) {
            this.declaringType = declaringType;
            this.name = name;
            this.modifiers = modifiers;
            this.fieldType = fieldType;
            this.declaredAnnotations = declaredAnnotations;
        }
        
        public TypeDescription.Generic getType() {
            return this.fieldType.accept((TypeDescription.Generic.Visitor<TypeDescription.Generic>)TypeDescription.Generic.Visitor.Substitutor.ForAttachment.of(this));
        }
        
        public AnnotationList getDeclaredAnnotations() {
            return new AnnotationList.Explicit(this.declaredAnnotations);
        }
        
        public String getName() {
            return this.name;
        }
        
        @Nonnull
        public TypeDescription getDeclaringType() {
            return this.declaringType;
        }
        
        public int getModifiers() {
            return this.modifiers;
        }
    }
    
    public static class TypeSubstituting extends AbstractBase implements InGenericShape
    {
        private final TypeDescription.Generic declaringType;
        private final FieldDescription fieldDescription;
        private final TypeDescription.Generic.Visitor<? extends TypeDescription.Generic> visitor;
        
        public TypeSubstituting(final TypeDescription.Generic declaringType, final FieldDescription fieldDescription, final TypeDescription.Generic.Visitor<? extends TypeDescription.Generic> visitor) {
            this.declaringType = declaringType;
            this.fieldDescription = fieldDescription;
            this.visitor = visitor;
        }
        
        public TypeDescription.Generic getType() {
            return this.fieldDescription.getType().accept(this.visitor);
        }
        
        public AnnotationList getDeclaredAnnotations() {
            return this.fieldDescription.getDeclaredAnnotations();
        }
        
        @Nonnull
        public TypeDescription.Generic getDeclaringType() {
            return this.declaringType;
        }
        
        public int getModifiers() {
            return this.fieldDescription.getModifiers();
        }
        
        public String getName() {
            return this.fieldDescription.getName();
        }
        
        public InDefinedShape asDefined() {
            return ((ByteCodeElement.TypeDependant<InDefinedShape, S>)this.fieldDescription).asDefined();
        }
    }
    
    public static class Token implements ByteCodeElement.Token<Token>
    {
        private final String name;
        private final int modifiers;
        private final TypeDescription.Generic type;
        private final List<? extends AnnotationDescription> annotations;
        private transient /* synthetic */ int hashCode;
        
        public Token(final String name, final int modifiers, final TypeDescription.Generic type) {
            this(name, modifiers, type, Collections.emptyList());
        }
        
        public Token(final String name, final int modifiers, final TypeDescription.Generic type, final List<? extends AnnotationDescription> annotations) {
            this.name = name;
            this.modifiers = modifiers;
            this.type = type;
            this.annotations = annotations;
        }
        
        public String getName() {
            return this.name;
        }
        
        public TypeDescription.Generic getType() {
            return this.type;
        }
        
        public int getModifiers() {
            return this.modifiers;
        }
        
        public AnnotationList getAnnotations() {
            return new AnnotationList.Explicit(this.annotations);
        }
        
        public Token accept(final TypeDescription.Generic.Visitor<? extends TypeDescription.Generic> visitor) {
            return new Token(this.name, this.modifiers, this.type.accept(visitor), this.annotations);
        }
        
        public SignatureToken asSignatureToken(final TypeDescription declaringType) {
            return new SignatureToken(this.name, this.type.accept((TypeDescription.Generic.Visitor<TypeDescription>)new TypeDescription.Generic.Visitor.Reducing(declaringType, new TypeVariableToken[0])));
        }
        
        @CachedReturnPlugin.Enhance("hashCode")
        @Override
        public int hashCode() {
            int n;
            if (this.hashCode != 0) {
                n = 0;
            }
            else {
                int result = this.name.hashCode();
                result = 31 * result + this.modifiers;
                result = 31 * result + this.type.hashCode();
                result = (n = 31 * result + this.annotations.hashCode());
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
            if (other == null || this.getClass() != other.getClass()) {
                return false;
            }
            final Token token = (Token)other;
            return this.modifiers == token.modifiers && this.name.equals(token.name) && this.type.equals(token.type) && this.annotations.equals(token.annotations);
        }
    }
    
    public static class SignatureToken
    {
        private final String name;
        private final TypeDescription type;
        private transient /* synthetic */ int hashCode;
        
        public SignatureToken(final String name, final TypeDescription type) {
            this.name = name;
            this.type = type;
        }
        
        public String getName() {
            return this.name;
        }
        
        public TypeDescription getType() {
            return this.type;
        }
        
        @CachedReturnPlugin.Enhance("hashCode")
        @Override
        public int hashCode() {
            int n;
            if (this.hashCode != 0) {
                n = 0;
            }
            else {
                int result = this.name.hashCode();
                result = (n = 31 * result + this.type.hashCode());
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
            if (!(other instanceof SignatureToken)) {
                return false;
            }
            final SignatureToken signatureToken = (SignatureToken)other;
            return this.name.equals(signatureToken.name) && this.type.equals(signatureToken.type);
        }
        
        @Override
        public String toString() {
            return this.type + " " + this.name;
        }
    }
    
    public interface InGenericShape extends FieldDescription
    {
        @Nonnull
        TypeDescription.Generic getDeclaringType();
    }
    
    public interface InDefinedShape extends FieldDescription
    {
        @Nonnull
        TypeDescription getDeclaringType();
        
        public abstract static class AbstractBase extends FieldDescription.AbstractBase implements InDefinedShape
        {
            public InDefinedShape asDefined() {
                return this;
            }
        }
    }
}
