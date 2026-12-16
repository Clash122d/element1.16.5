// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.CachedReturnPlugin;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatchers;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodList;
import java.lang.reflect.Type;
import java.lang.reflect.Method;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.dispatcher.JavaDispatcher;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.annotation.AnnotationList;
import ru.elementcraft.commons.__libraries__.javax.annotation.Nonnull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.AccessControllerPlugin;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.lang.reflect.AnnotatedElement;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import java.lang.reflect.GenericSignatureFormatError;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.signature.SignatureWriter;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.signature.SignatureVisitor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.annotation.AnnotationDescription;
import java.util.List;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatcher;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.ByteCodeElement;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.annotation.AnnotationSource;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.NamedElement;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.DeclaredByType;

public interface RecordComponentDescription extends DeclaredByType.WithMandatoryDeclaration, NamedElement.WithDescriptor, AnnotationSource, ByteCodeElement.TypeDependant<InDefinedShape, Token>
{
    TypeDescription.Generic getType();
    
    MethodDescription getAccessor();
    
    Token asToken(final ElementMatcher<? super TypeDescription> p0);
    
    public abstract static class AbstractBase implements RecordComponentDescription
    {
        public Token asToken(final ElementMatcher<? super TypeDescription> matcher) {
            return new Token(this.getActualName(), this.getType().accept((TypeDescription.Generic.Visitor<TypeDescription.Generic>)new TypeDescription.Generic.Visitor.Substitutor.ForDetachment(matcher)), this.getDeclaredAnnotations());
        }
        
        public String getDescriptor() {
            return this.getType().asErasure().getDescriptor();
        }
        
        @MaybeNull
        public String getGenericSignature() {
            final TypeDescription.Generic recordComponentType = this.getType();
            try {
                return recordComponentType.getSort().isNonGeneric() ? AbstractBase.NON_GENERIC_SIGNATURE : recordComponentType.accept((TypeDescription.Generic.Visitor<SignatureVisitor>)new TypeDescription.Generic.Visitor.ForSignatureVisitor(new SignatureWriter())).toString();
            }
            catch (final GenericSignatureFormatError ignored) {
                return AbstractBase.NON_GENERIC_SIGNATURE;
            }
        }
        
        @Override
        public int hashCode() {
            return this.getActualName().hashCode();
        }
        
        @Override
        public boolean equals(@MaybeNull final Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RecordComponentDescription)) {
                return false;
            }
            final RecordComponentDescription recordComponentDescription = (RecordComponentDescription)other;
            return this.getActualName().equals(recordComponentDescription.getActualName());
        }
        
        @Override
        public String toString() {
            return this.getType().getTypeName() + " " + this.getActualName();
        }
    }
    
    public static class ForLoadedRecordComponent extends InDefinedShape.AbstractBase
    {
        protected static final RecordComponent RECORD_COMPONENT;
        private final AnnotatedElement recordComponent;
        private static final boolean ACCESS_CONTROLLER;
        
        protected ForLoadedRecordComponent(final AnnotatedElement recordComponent) {
            this.recordComponent = recordComponent;
        }
        
        @AccessControllerPlugin.Enhance
        private static <T> T doPrivileged(final PrivilegedAction<T> action) {
            if (ForLoadedRecordComponent.ACCESS_CONTROLLER) {
                return AccessController.doPrivileged(action);
            }
            return action.run();
        }
        
        public static RecordComponentDescription of(final Object recordComponent) {
            if (!ForLoadedRecordComponent.RECORD_COMPONENT.isInstance(recordComponent)) {
                throw new IllegalArgumentException("Not a record component: " + recordComponent);
            }
            return new ForLoadedRecordComponent((AnnotatedElement)recordComponent);
        }
        
        public TypeDescription.Generic getType() {
            return new TypeDescription.Generic.LazyProjection.OfRecordComponent(this.recordComponent);
        }
        
        @Override
        public MethodDescription.InDefinedShape getAccessor() {
            return new MethodDescription.ForLoadedMethod(ForLoadedRecordComponent.RECORD_COMPONENT.getAccessor(this.recordComponent));
        }
        
        @Nonnull
        public TypeDescription getDeclaringType() {
            return TypeDescription.ForLoadedType.of(ForLoadedRecordComponent.RECORD_COMPONENT.getDeclaringRecord(this.recordComponent));
        }
        
        public String getActualName() {
            return ForLoadedRecordComponent.RECORD_COMPONENT.getName(this.recordComponent);
        }
        
        @MaybeNull
        @Override
        public String getGenericSignature() {
            return ForLoadedRecordComponent.RECORD_COMPONENT.getGenericSignature(this.recordComponent);
        }
        
        public AnnotationList getDeclaredAnnotations() {
            return new AnnotationList.ForLoadedAnnotations(this.recordComponent.getDeclaredAnnotations());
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
            RECORD_COMPONENT = doPrivileged((PrivilegedAction<RecordComponent>)JavaDispatcher.of((Class<T>)RecordComponent.class));
        }
        
        @JavaDispatcher.Proxied("java.lang.reflect.RecordComponent")
        protected interface RecordComponent
        {
            @JavaDispatcher.Instance
            @JavaDispatcher.Proxied("isInstance")
            boolean isInstance(final Object p0);
            
            @JavaDispatcher.Proxied("getName")
            String getName(final Object p0);
            
            @JavaDispatcher.Proxied("getDeclaringRecord")
            Class<?> getDeclaringRecord(final Object p0);
            
            @JavaDispatcher.Proxied("getAccessor")
            Method getAccessor(final Object p0);
            
            @JavaDispatcher.Proxied("getType")
            Class<?> getType(final Object p0);
            
            @JavaDispatcher.Proxied("getGenericType")
            Type getGenericType(final Object p0);
            
            @MaybeNull
            @JavaDispatcher.Proxied("getGenericSignature")
            String getGenericSignature(final Object p0);
            
            @JavaDispatcher.Proxied("getAnnotatedType")
            AnnotatedElement getAnnotatedType(final Object p0);
        }
    }
    
    public static class Latent extends InDefinedShape.AbstractBase
    {
        private final TypeDescription declaringType;
        private final String name;
        private final TypeDescription.Generic type;
        private final List<? extends AnnotationDescription> annotations;
        
        public Latent(final TypeDescription declaringType, final Token token) {
            this(declaringType, token.getName(), token.getType(), token.getAnnotations());
        }
        
        public Latent(final TypeDescription declaringType, final String name, final TypeDescription.Generic type, final List<? extends AnnotationDescription> annotations) {
            this.declaringType = declaringType;
            this.name = name;
            this.type = type;
            this.annotations = annotations;
        }
        
        public TypeDescription.Generic getType() {
            return this.type.accept((TypeDescription.Generic.Visitor<TypeDescription.Generic>)TypeDescription.Generic.Visitor.Substitutor.ForAttachment.of(this));
        }
        
        @Nonnull
        public TypeDescription getDeclaringType() {
            return this.declaringType;
        }
        
        public String getActualName() {
            return this.name;
        }
        
        public AnnotationList getDeclaredAnnotations() {
            return new AnnotationList.Explicit(this.annotations);
        }
    }
    
    public static class TypeSubstituting extends AbstractBase implements InGenericShape
    {
        private final TypeDescription.Generic declaringType;
        private final RecordComponentDescription recordComponentDescription;
        private final TypeDescription.Generic.Visitor<? extends TypeDescription.Generic> visitor;
        
        public TypeSubstituting(final TypeDescription.Generic declaringType, final RecordComponentDescription recordComponentDescription, final TypeDescription.Generic.Visitor<? extends TypeDescription.Generic> visitor) {
            this.declaringType = declaringType;
            this.recordComponentDescription = recordComponentDescription;
            this.visitor = visitor;
        }
        
        public MethodDescription.InGenericShape getAccessor() {
            return (MethodDescription.InGenericShape)this.declaringType.getDeclaredMethods().filter(ElementMatchers.named(this.getActualName())).getOnly();
        }
        
        public TypeDescription.Generic getType() {
            return this.recordComponentDescription.getType().accept(this.visitor);
        }
        
        public InDefinedShape asDefined() {
            return ((ByteCodeElement.TypeDependant<InDefinedShape, S>)this.recordComponentDescription).asDefined();
        }
        
        @Nonnull
        public TypeDefinition getDeclaringType() {
            return this.declaringType;
        }
        
        public String getActualName() {
            return this.recordComponentDescription.getActualName();
        }
        
        public AnnotationList getDeclaredAnnotations() {
            return this.recordComponentDescription.getDeclaredAnnotations();
        }
    }
    
    public static class Token implements ByteCodeElement.Token<Token>
    {
        private final String name;
        private final TypeDescription.Generic type;
        private final List<? extends AnnotationDescription> annotations;
        private transient /* synthetic */ int hashCode;
        
        public Token(final String name, final TypeDescription.Generic type) {
            this(name, type, Collections.emptyList());
        }
        
        public Token(final String name, final TypeDescription.Generic type, final List<? extends AnnotationDescription> annotations) {
            this.name = name;
            this.type = type;
            this.annotations = annotations;
        }
        
        public String getName() {
            return this.name;
        }
        
        public TypeDescription.Generic getType() {
            return this.type;
        }
        
        public AnnotationList getAnnotations() {
            return new AnnotationList.Explicit(this.annotations);
        }
        
        public Token accept(final TypeDescription.Generic.Visitor<? extends TypeDescription.Generic> visitor) {
            return new Token(this.name, this.type.accept(visitor), this.annotations);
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
            return this.name.equals(token.name) && this.type.equals(token.type) && this.annotations.equals(token.annotations);
        }
    }
    
    public interface InGenericShape extends RecordComponentDescription
    {
        MethodDescription.InGenericShape getAccessor();
    }
    
    public interface InDefinedShape extends RecordComponentDescription
    {
        MethodDescription.InDefinedShape getAccessor();
        
        @Nonnull
        TypeDescription getDeclaringType();
        
        public abstract static class AbstractBase extends RecordComponentDescription.AbstractBase implements InDefinedShape
        {
            public MethodDescription.InDefinedShape getAccessor() {
                return (MethodDescription.InDefinedShape)this.getDeclaringType().getDeclaredMethods().filter(ElementMatchers.named(this.getActualName())).getOnly();
            }
            
            public InDefinedShape asDefined() {
                return this;
            }
        }
    }
}
