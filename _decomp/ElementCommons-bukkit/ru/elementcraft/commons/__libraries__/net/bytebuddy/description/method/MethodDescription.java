// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.FilterableList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.dispatcher.JavaDispatcher;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.AccessControllerPlugin;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.lang.reflect.AnnotatedElement;
import java.util.Arrays;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.ByteCodeElement.Token;
import java.lang.reflect.GenericDeclaration;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.annotation.AnnotationList;
import java.lang.reflect.Modifier;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.CachedReturnPlugin;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeVariableToken;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.annotation.AnnotationDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.enumeration.EnumerationDescription;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.JavaType;
import java.lang.reflect.Type;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.modifier.ModifierContributor;
import java.util.Collections;
import java.lang.annotation.Annotation;
import java.lang.reflect.GenericSignatureFormatError;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatcher;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatchers;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.signature.SignatureWriter;
import java.util.Iterator;
import java.util.List;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.annotation.AnnotationValue;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.modifier.Visibility;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import ru.elementcraft.commons.__libraries__.javax.annotation.Nonnull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDefinition;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.AlwaysNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.ByteCodeElement;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.DeclaredByType;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.ModifierReviewable;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.TypeVariableSource;

public interface MethodDescription extends TypeVariableSource, ModifierReviewable.ForMethodDescription, DeclaredByType.WithMandatoryDeclaration, ByteCodeElement.Member, ByteCodeElement.TypeDependant<InDefinedShape, Token>
{
    public static final String CONSTRUCTOR_INTERNAL_NAME = "<init>";
    public static final String TYPE_INITIALIZER_INTERNAL_NAME = "<clinit>";
    public static final int TYPE_INITIALIZER_MODIFIER = 8;
    @AlwaysNull
    public static final InDefinedShape UNDEFINED = null;
    
    @Nonnull
    TypeDefinition getDeclaringType();
    
    TypeDescription.Generic getReturnType();
    
    ParameterList<?> getParameters();
    
    TypeList.Generic getExceptionTypes();
    
    int getActualModifiers();
    
    int getActualModifiers(final boolean p0);
    
    int getActualModifiers(final boolean p0, final Visibility p1);
    
    boolean isConstructor();
    
    boolean isMethod();
    
    boolean isTypeInitializer();
    
    boolean represents(final Method p0);
    
    boolean represents(final Constructor<?> p0);
    
    boolean isVirtual();
    
    int getStackSize();
    
    boolean isDefaultMethod();
    
    boolean isSpecializableFor(final TypeDescription p0);
    
    @MaybeNull
    AnnotationValue<?, ?> getDefaultValue();
    
    @MaybeNull
     <T> T getDefaultValue(final Class<T> p0);
    
    boolean isInvokableOn(final TypeDescription p0);
    
    boolean isInvokeBootstrap();
    
    boolean isInvokeBootstrap(final List<? extends TypeDefinition> p0);
    
    boolean isConstantBootstrap();
    
    boolean isConstantBootstrap(final List<? extends TypeDefinition> p0);
    
    boolean isDefaultValue();
    
    boolean isDefaultValue(final AnnotationValue<?, ?> p0);
    
    @MaybeNull
    TypeDescription.Generic getReceiverType();
    
    SignatureToken asSignatureToken();
    
    TypeToken asTypeToken();
    
    boolean isBridgeCompatible(final TypeToken p0);
    
    public abstract static class AbstractBase extends TypeVariableSource.AbstractBase implements MethodDescription
    {
        private static final int SOURCE_MODIFIERS = 1343;
        private transient /* synthetic */ int hashCode;
        
        public int getStackSize() {
            return this.getParameters().asTypeList().getStackSize() + (this.isStatic() ? 0 : 1);
        }
        
        public boolean isMethod() {
            return !this.isConstructor() && !this.isTypeInitializer();
        }
        
        public boolean isConstructor() {
            return "<init>".equals(this.getInternalName());
        }
        
        public boolean isTypeInitializer() {
            return "<clinit>".equals(this.getInternalName());
        }
        
        public boolean represents(final Method method) {
            return this.equals(new ForLoadedMethod(method));
        }
        
        public boolean represents(final Constructor<?> constructor) {
            return this.equals(new ForLoadedConstructor(constructor));
        }
        
        public String getName() {
            return this.isMethod() ? this.getInternalName() : this.getDeclaringType().asErasure().getName();
        }
        
        public String getActualName() {
            return this.isMethod() ? this.getName() : "";
        }
        
        public String getDescriptor() {
            final StringBuilder descriptor = new StringBuilder().append('(');
            for (final TypeDescription parameterType : this.getParameters().asTypeList().asErasures()) {
                descriptor.append(parameterType.getDescriptor());
            }
            return descriptor.append(')').append(this.getReturnType().asErasure().getDescriptor()).toString();
        }
        
        @MaybeNull
        public String getGenericSignature() {
            try {
                final SignatureWriter signatureWriter = new SignatureWriter();
                boolean generic = false;
                for (final TypeDescription.Generic typeVariable : this.getTypeVariables()) {
                    signatureWriter.visitFormalTypeParameter(typeVariable.getSymbol());
                    boolean classBound = true;
                    for (final TypeDescription.Generic upperBound : typeVariable.getUpperBounds()) {
                        upperBound.accept((TypeDescription.Generic.Visitor<Object>)new TypeDescription.Generic.Visitor.ForSignatureVisitor(classBound ? signatureWriter.visitClassBound() : signatureWriter.visitInterfaceBound()));
                        classBound = false;
                    }
                    generic = true;
                }
                for (final TypeDescription.Generic parameterType : this.getParameters().asTypeList()) {
                    parameterType.accept((TypeDescription.Generic.Visitor<Object>)new TypeDescription.Generic.Visitor.ForSignatureVisitor(signatureWriter.visitParameterType()));
                    generic = (generic || !parameterType.getSort().isNonGeneric());
                }
                final TypeDescription.Generic returnType = this.getReturnType();
                returnType.accept((TypeDescription.Generic.Visitor<Object>)new TypeDescription.Generic.Visitor.ForSignatureVisitor(signatureWriter.visitReturnType()));
                generic = (generic || !returnType.getSort().isNonGeneric());
                final TypeList.Generic exceptionTypes = this.getExceptionTypes();
                if (!((FilterableList<Object, TypeList.Generic>)exceptionTypes).filter(ElementMatchers.not((ElementMatcher<? super Object>)ElementMatchers.ofSort(TypeDefinition.Sort.NON_GENERIC))).isEmpty()) {
                    for (final TypeDescription.Generic exceptionType : exceptionTypes) {
                        exceptionType.accept((TypeDescription.Generic.Visitor<Object>)new TypeDescription.Generic.Visitor.ForSignatureVisitor(signatureWriter.visitExceptionType()));
                        generic = (generic || !exceptionType.getSort().isNonGeneric());
                    }
                }
                return generic ? signatureWriter.toString() : AbstractBase.NON_GENERIC_SIGNATURE;
            }
            catch (final GenericSignatureFormatError ignored) {
                return AbstractBase.NON_GENERIC_SIGNATURE;
            }
        }
        
        public int getActualModifiers() {
            return this.getModifiers() | (this.getDeclaredAnnotations().isAnnotationPresent(Deprecated.class) ? 131072 : 0);
        }
        
        public int getActualModifiers(final boolean manifest) {
            final int modifiers = this.getActualModifiers();
            if (manifest) {
                return modifiers & 0xFFFFFAFF;
            }
            if ((modifiers & 0x500) == 0x0) {
                return modifiers | 0x400;
            }
            return modifiers;
        }
        
        public int getActualModifiers(final boolean manifest, final Visibility visibility) {
            return ModifierContributor.Resolver.of((Collection<? extends ModifierContributor>)Collections.singleton(this.getVisibility().expandTo(visibility))).resolve(this.getActualModifiers(manifest));
        }
        
        public boolean isVisibleTo(final TypeDescription typeDescription) {
            return this.getDeclaringType().asErasure().equals(typeDescription) || (this.isPublic() && this.getDeclaringType().isPublic()) || ((this.isPublic() || this.isProtected()) && this.getDeclaringType().asErasure().isAssignableFrom(typeDescription)) || (!this.isPrivate() && this.getDeclaringType().asErasure().isSamePackage(typeDescription)) || (this.isPrivate() && this.getDeclaringType().asErasure().isNestMateOf(typeDescription));
        }
        
        public boolean isAccessibleTo(final TypeDescription typeDescription) {
            return this.getDeclaringType().asErasure().equals(typeDescription) || (this.isPublic() && this.getDeclaringType().isPublic()) || (!this.isPrivate() && this.getDeclaringType().asErasure().isSamePackage(typeDescription)) || (this.isPrivate() && this.getDeclaringType().asErasure().isNestMateOf(typeDescription));
        }
        
        public boolean isVirtual() {
            return !this.isConstructor() && !this.isPrivate() && !this.isStatic() && !this.isTypeInitializer();
        }
        
        public boolean isDefaultMethod() {
            return !this.isAbstract() && !this.isBridge() && this.getDeclaringType().isInterface();
        }
        
        public boolean isSpecializableFor(final TypeDescription targetType) {
            if (this.isStatic()) {
                return false;
            }
            if (this.isPrivate() || this.isConstructor()) {
                return this.getDeclaringType().equals(targetType);
            }
            return !this.isAbstract() && this.getDeclaringType().asErasure().isAssignableFrom(targetType);
        }
        
        @MaybeNull
        public <T> T getDefaultValue(final Class<T> type) {
            return type.cast(this.getDefaultValue());
        }
        
        public boolean isInvokableOn(final TypeDescription typeDescription) {
            return !this.isStatic() && !this.isTypeInitializer() && this.isVisibleTo(typeDescription) && (this.isVirtual() ? this.getDeclaringType().asErasure().isAssignableFrom(typeDescription) : this.getDeclaringType().asErasure().equals(typeDescription));
        }
        
        @SuppressFBWarnings(value = { "NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE" }, justification = "Assuming component type for array type.")
        private boolean isBootstrap(final TypeDescription bootstrapped) {
            final TypeList parameterTypes = this.getParameters().asTypeList().asErasures();
            switch (parameterTypes.size()) {
                case 0: {
                    return false;
                }
                case 1: {
                    return ((FilterableList<TypeDescription, S>)parameterTypes).getOnly().represents(Object[].class);
                }
                case 2: {
                    return JavaType.METHOD_HANDLES_LOOKUP.getTypeStub().isAssignableTo(parameterTypes.get(0)) && parameterTypes.get(1).represents(Object[].class);
                }
                case 3: {
                    return JavaType.METHOD_HANDLES_LOOKUP.getTypeStub().isAssignableTo(parameterTypes.get(0)) && (parameterTypes.get(1).represents(Object.class) || parameterTypes.get(1).represents(String.class)) && ((parameterTypes.get(2).isArray() && parameterTypes.get(2).getComponentType().isAssignableFrom(bootstrapped)) || parameterTypes.get(2).isAssignableFrom(bootstrapped));
                }
                default: {
                    return JavaType.METHOD_HANDLES_LOOKUP.getTypeStub().isAssignableTo(parameterTypes.get(0)) && (parameterTypes.get(1).represents(Object.class) || parameterTypes.get(1).represents(String.class)) && parameterTypes.get(2).isAssignableFrom(bootstrapped);
                }
            }
        }
        
        @SuppressFBWarnings(value = { "NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE" }, justification = "Assuming component type for array type.")
        private boolean isBootstrapping(final List<? extends TypeDefinition> arguments) {
            final TypeList targets = this.getParameters().asTypeList().asErasures();
            if (targets.size() >= 4) {
                final Iterator<TypeDescription> iterator = ((FilterableList<T, TypeList>)targets).subList(3, targets.size()).iterator();
                for (final TypeDefinition type : arguments) {
                    if (!iterator.hasNext()) {
                        return false;
                    }
                    final TypeDescription target = iterator.next();
                    if (!iterator.hasNext() && target.isArray()) {
                        return true;
                    }
                    if (!type.asErasure().isAssignableTo(target)) {
                        return false;
                    }
                }
                return !iterator.hasNext() || (iterator.next().isArray() && !iterator.hasNext());
            }
            if (arguments.isEmpty()) {
                return true;
            }
            if (targets.get(targets.size() - 1).isArray()) {
                for (final TypeDefinition argument : arguments) {
                    if (!argument.asErasure().isAssignableTo(targets.get(targets.size() - 1).getComponentType())) {
                        return false;
                    }
                }
                return true;
            }
            return false;
        }
        
        public boolean isInvokeBootstrap() {
            final TypeDescription returnType = this.getReturnType().asErasure();
            return (!this.isMethod() || (this.isStatic() && (JavaType.CALL_SITE.getTypeStub().isAssignableFrom(returnType) || JavaType.CALL_SITE.getTypeStub().isAssignableTo(returnType)))) && (!this.isConstructor() || JavaType.CALL_SITE.getTypeStub().isAssignableFrom(this.getDeclaringType().asErasure())) && this.isBootstrap(JavaType.METHOD_TYPE.getTypeStub());
        }
        
        public boolean isInvokeBootstrap(final List<? extends TypeDefinition> arguments) {
            return this.isInvokeBootstrap() && this.isBootstrapping(arguments);
        }
        
        public boolean isConstantBootstrap() {
            return this.isBootstrap(TypeDescription.ForLoadedType.of(Class.class));
        }
        
        public boolean isConstantBootstrap(final List<? extends TypeDefinition> arguments) {
            return this.isConstantBootstrap() && this.isBootstrapping(arguments);
        }
        
        public boolean isDefaultValue() {
            return !this.isConstructor() && !this.isStatic() && this.getReturnType().asErasure().isAnnotationReturnType() && this.getParameters().isEmpty();
        }
        
        @SuppressFBWarnings(value = { "NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE" }, justification = "Assuming component type for array type.")
        public boolean isDefaultValue(final AnnotationValue<?, ?> annotationValue) {
            if (!this.isDefaultValue()) {
                return false;
            }
            final TypeDescription returnType = this.getReturnType().asErasure();
            final Object value = annotationValue.resolve();
            return (returnType.represents(Boolean.TYPE) && value instanceof Boolean) || (returnType.represents(Byte.TYPE) && value instanceof Byte) || (returnType.represents(Character.TYPE) && value instanceof Character) || (returnType.represents(Short.TYPE) && value instanceof Short) || (returnType.represents(Integer.TYPE) && value instanceof Integer) || (returnType.represents(Long.TYPE) && value instanceof Long) || (returnType.represents(Float.TYPE) && value instanceof Float) || (returnType.represents(Double.TYPE) && value instanceof Double) || (returnType.represents(String.class) && value instanceof String) || (returnType.isAssignableTo(Enum.class) && value instanceof EnumerationDescription && isEnumerationType(returnType, (EnumerationDescription)value)) || (returnType.isAssignableTo(Annotation.class) && value instanceof AnnotationDescription && isAnnotationType(returnType, (AnnotationDescription)value)) || (returnType.represents(Class.class) && value instanceof TypeDescription) || (returnType.represents(boolean[].class) && value instanceof boolean[]) || (returnType.represents(byte[].class) && value instanceof byte[]) || (returnType.represents(char[].class) && value instanceof char[]) || (returnType.represents(short[].class) && value instanceof short[]) || (returnType.represents(int[].class) && value instanceof int[]) || (returnType.represents(long[].class) && value instanceof long[]) || (returnType.represents(float[].class) && value instanceof float[]) || (returnType.represents(double[].class) && value instanceof double[]) || (returnType.represents(String[].class) && value instanceof String[]) || (returnType.isAssignableTo(Enum[].class) && value instanceof EnumerationDescription[] && isEnumerationType(returnType.getComponentType(), (EnumerationDescription[])value)) || (returnType.isAssignableTo(Annotation[].class) && value instanceof AnnotationDescription[] && isAnnotationType(returnType.getComponentType(), (AnnotationDescription[])value)) || (returnType.represents(Class[].class) && value instanceof TypeDescription[]);
        }
        
        private static boolean isEnumerationType(final TypeDescription enumerationType, final EnumerationDescription... enumerationDescription) {
            for (final EnumerationDescription anEnumerationDescription : enumerationDescription) {
                if (!anEnumerationDescription.getEnumerationType().equals(enumerationType)) {
                    return false;
                }
            }
            return true;
        }
        
        private static boolean isAnnotationType(final TypeDescription annotationType, final AnnotationDescription... annotationDescription) {
            for (final AnnotationDescription anAnnotationDescription : annotationDescription) {
                if (!anAnnotationDescription.getAnnotationType().equals(annotationType)) {
                    return false;
                }
            }
            return true;
        }
        
        @MaybeNull
        public TypeVariableSource getEnclosingSource() {
            return this.isStatic() ? TypeVariableSource.UNDEFINED : this.getDeclaringType().asErasure();
        }
        
        public boolean isInferrable() {
            return true;
        }
        
        public <T> T accept(final Visitor<T> visitor) {
            return visitor.onMethod(((ByteCodeElement.TypeDependant<InDefinedShape, S>)this).asDefined());
        }
        
        public boolean isGenerified() {
            return !this.getTypeVariables().isEmpty();
        }
        
        public Token asToken(final ElementMatcher<? super TypeDescription> matcher) {
            final TypeDescription.Generic receiverType = this.getReceiverType();
            return new Token(this.getInternalName(), this.getModifiers(), (List<? extends TypeVariableToken>)this.getTypeVariables().asTokenList(matcher), this.getReturnType().accept((TypeDescription.Generic.Visitor<TypeDescription.Generic>)new TypeDescription.Generic.Visitor.Substitutor.ForDetachment(matcher)), (List<? extends ParameterDescription.Token>)this.getParameters().asTokenList(matcher), this.getExceptionTypes().accept(new TypeDescription.Generic.Visitor.Substitutor.ForDetachment(matcher)), this.getDeclaredAnnotations(), this.getDefaultValue(), (receiverType == null) ? TypeDescription.Generic.UNDEFINED : receiverType.accept((TypeDescription.Generic.Visitor<TypeDescription.Generic>)new TypeDescription.Generic.Visitor.Substitutor.ForDetachment(matcher)));
        }
        
        public SignatureToken asSignatureToken() {
            return new SignatureToken(this.getInternalName(), this.getReturnType().asErasure(), this.getParameters().asTypeList().asErasures());
        }
        
        public TypeToken asTypeToken() {
            return new TypeToken(this.getReturnType().asErasure(), this.getParameters().asTypeList().asErasures());
        }
        
        public boolean isBridgeCompatible(final TypeToken typeToken) {
            final List<TypeDescription> types = this.getParameters().asTypeList().asErasures();
            final List<TypeDescription> bridgeTypes = typeToken.getParameterTypes();
            if (types.size() != bridgeTypes.size()) {
                return false;
            }
            for (int index = 0; index < types.size(); ++index) {
                if (!types.get(index).equals(bridgeTypes.get(index)) && (types.get(index).isPrimitive() || bridgeTypes.get(index).isPrimitive())) {
                    return false;
                }
            }
            final TypeDescription returnType = this.getReturnType().asErasure();
            final TypeDescription bridgeReturnType = typeToken.getReturnType();
            return returnType.equals(bridgeReturnType) || (!returnType.isPrimitive() && !bridgeReturnType.isPrimitive());
        }
        
        @CachedReturnPlugin.Enhance("hashCode")
        @Override
        public int hashCode() {
            int n;
            if (this.hashCode != 0) {
                n = 0;
            }
            else {
                int hashCode = 17 + this.getDeclaringType().hashCode();
                hashCode = 31 * hashCode + this.getInternalName().hashCode();
                hashCode = 31 * hashCode + this.getReturnType().asErasure().hashCode();
                n = 31 * hashCode + this.getParameters().asTypeList().asErasures().hashCode();
            }
            int hashCode2 = n;
            if (hashCode2 == 0) {
                hashCode2 = this.hashCode;
            }
            else {
                this.hashCode = hashCode2;
            }
            return hashCode2;
        }
        
        @Override
        public boolean equals(@MaybeNull final Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MethodDescription)) {
                return false;
            }
            final MethodDescription methodDescription = (MethodDescription)other;
            return this.getInternalName().equals(methodDescription.getInternalName()) && this.getDeclaringType().equals(methodDescription.getDeclaringType()) && this.getReturnType().asErasure().equals(methodDescription.getReturnType().asErasure()) && this.getParameters().asTypeList().asErasures().equals(methodDescription.getParameters().asTypeList().asErasures());
        }
        
        public String toGenericString() {
            final StringBuilder stringBuilder = new StringBuilder();
            final int modifiers = this.getModifiers() & 0x53F;
            if (modifiers != 0) {
                stringBuilder.append(Modifier.toString(modifiers)).append(' ');
            }
            if (this.isMethod()) {
                stringBuilder.append(this.getReturnType().getActualName()).append(' ');
                stringBuilder.append(this.getDeclaringType().asErasure().getActualName()).append('.');
            }
            stringBuilder.append(this.getName()).append('(');
            boolean first = true;
            for (final TypeDescription.Generic typeDescription : this.getParameters().asTypeList()) {
                if (!first) {
                    stringBuilder.append(',');
                }
                else {
                    first = false;
                }
                stringBuilder.append(typeDescription.getActualName());
            }
            stringBuilder.append(')');
            final TypeList.Generic exceptionTypes = this.getExceptionTypes();
            if (!exceptionTypes.isEmpty()) {
                stringBuilder.append(" throws ");
                first = true;
                for (final TypeDescription.Generic typeDescription2 : exceptionTypes) {
                    if (!first) {
                        stringBuilder.append(',');
                    }
                    else {
                        first = false;
                    }
                    stringBuilder.append(typeDescription2.getActualName());
                }
            }
            return stringBuilder.toString();
        }
        
        @Override
        public String toString() {
            final StringBuilder stringBuilder = new StringBuilder();
            final int modifiers = this.getModifiers() & 0x53F;
            if (modifiers != 0) {
                stringBuilder.append(Modifier.toString(modifiers)).append(' ');
            }
            if (this.isMethod()) {
                stringBuilder.append(this.getReturnType().asErasure().getActualName()).append(' ');
                stringBuilder.append(this.getDeclaringType().asErasure().getActualName()).append('.');
            }
            stringBuilder.append(this.getName()).append('(');
            boolean first = true;
            for (final TypeDescription typeDescription : this.getParameters().asTypeList().asErasures()) {
                if (!first) {
                    stringBuilder.append(',');
                }
                else {
                    first = false;
                }
                stringBuilder.append(typeDescription.getActualName());
            }
            stringBuilder.append(')');
            final TypeList exceptionTypes = this.getExceptionTypes().asErasures();
            if (!exceptionTypes.isEmpty()) {
                stringBuilder.append(" throws ");
                first = true;
                for (final TypeDescription typeDescription2 : exceptionTypes) {
                    if (!first) {
                        stringBuilder.append(',');
                    }
                    else {
                        first = false;
                    }
                    stringBuilder.append(typeDescription2.getActualName());
                }
            }
            return stringBuilder.toString();
        }
        
        @Override
        protected String toSafeString() {
            final StringBuilder stringBuilder = new StringBuilder();
            final int modifiers = this.getModifiers() & 0x53F;
            if (modifiers != 0) {
                stringBuilder.append(Modifier.toString(modifiers)).append(' ');
            }
            if (this.isMethod()) {
                stringBuilder.append('?').append(' ');
                stringBuilder.append(this.getDeclaringType().asErasure().getActualName()).append('.');
            }
            return stringBuilder.append(this.getName()).append("(?)").toString();
        }
    }
    
    public static class ForLoadedConstructor extends ForLoadedExecutable<Constructor<?>> implements ParameterDescription.ForLoadedParameter.ParameterAnnotationSource
    {
        private transient /* synthetic */ ParameterList parameters;
        private transient /* synthetic */ AnnotationList declaredAnnotations;
        private transient /* synthetic */ Annotation[][] parameterAnnotations;
        
        public ForLoadedConstructor(final Constructor<?> constructor) {
            super(constructor);
        }
        
        @Nonnull
        public TypeDescription getDeclaringType() {
            return TypeDescription.ForLoadedType.of(((Constructor)this.executable).getDeclaringClass());
        }
        
        public TypeDescription.Generic getReturnType() {
            return TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Void.TYPE);
        }
        
        @CachedReturnPlugin.Enhance("parameters")
        public ParameterList<ParameterDescription.InDefinedShape> getParameters() {
            ParameterList<ParameterDescription.InDefinedShape> parameters = (this.parameters != null) ? null : ParameterList.ForLoadedExecutable.of((Constructor<?>)this.executable, this);
            if (parameters == null) {
                parameters = this.parameters;
            }
            else {
                this.parameters = parameters;
            }
            return parameters;
        }
        
        public TypeList.Generic getExceptionTypes() {
            return new TypeList.Generic.OfConstructorExceptionTypes((Constructor<?>)this.executable);
        }
        
        @Override
        public boolean isConstructor() {
            return true;
        }
        
        @Override
        public boolean isTypeInitializer() {
            return false;
        }
        
        @Override
        public boolean represents(final Method method) {
            return false;
        }
        
        @Override
        public boolean represents(final Constructor<?> constructor) {
            return ((Constructor)this.executable).equals(constructor) || this.equals(new ForLoadedConstructor(constructor));
        }
        
        @Override
        public String getName() {
            return ((Constructor)this.executable).getName();
        }
        
        public int getModifiers() {
            return ((Constructor)this.executable).getModifiers();
        }
        
        @Override
        public boolean isSynthetic() {
            return ((Constructor)this.executable).isSynthetic();
        }
        
        public String getInternalName() {
            return "<init>";
        }
        
        @Override
        public String getDescriptor() {
            return ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getConstructorDescriptor((Constructor<?>)this.executable);
        }
        
        @AlwaysNull
        public AnnotationValue<?, ?> getDefaultValue() {
            return AnnotationValue.UNDEFINED;
        }
        
        @CachedReturnPlugin.Enhance("declaredAnnotations")
        public AnnotationList getDeclaredAnnotations() {
            AnnotationList declaredAnnotations = (this.declaredAnnotations != null) ? null : new AnnotationList.ForLoadedAnnotations(((Constructor)this.executable).getDeclaredAnnotations());
            if (declaredAnnotations == null) {
                declaredAnnotations = this.declaredAnnotations;
            }
            else {
                this.declaredAnnotations = declaredAnnotations;
            }
            return declaredAnnotations;
        }
        
        public TypeList.Generic getTypeVariables() {
            return TypeList.Generic.ForLoadedTypes.OfTypeVariables.of((GenericDeclaration)this.executable);
        }
        
        @CachedReturnPlugin.Enhance("parameterAnnotations")
        public Annotation[][] getParameterAnnotations() {
            Annotation[][] parameterAnnotations = (Annotation[][])((this.parameterAnnotations != null) ? null : ((Constructor)this.executable).getParameterAnnotations());
            if (parameterAnnotations == null) {
                parameterAnnotations = this.parameterAnnotations;
            }
            else {
                this.parameterAnnotations = parameterAnnotations;
            }
            return parameterAnnotations;
        }
    }
    
    public static class ForLoadedMethod extends ForLoadedExecutable<Method> implements ParameterDescription.ForLoadedParameter.ParameterAnnotationSource
    {
        private transient /* synthetic */ ParameterList parameters;
        private transient /* synthetic */ AnnotationList declaredAnnotations;
        private transient /* synthetic */ Annotation[][] parameterAnnotations;
        
        public ForLoadedMethod(final Method method) {
            super(method);
        }
        
        @Nonnull
        public TypeDescription getDeclaringType() {
            return TypeDescription.ForLoadedType.of(((Method)this.executable).getDeclaringClass());
        }
        
        public TypeDescription.Generic getReturnType() {
            if (TypeDescription.AbstractBase.RAW_TYPES) {
                return TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(((Method)this.executable).getReturnType());
            }
            return new TypeDescription.Generic.LazyProjection.ForLoadedReturnType((Method)this.executable);
        }
        
        @CachedReturnPlugin.Enhance("parameters")
        public ParameterList<ParameterDescription.InDefinedShape> getParameters() {
            ParameterList<ParameterDescription.InDefinedShape> parameters = (this.parameters != null) ? null : ParameterList.ForLoadedExecutable.of((Method)this.executable, this);
            if (parameters == null) {
                parameters = this.parameters;
            }
            else {
                this.parameters = parameters;
            }
            return parameters;
        }
        
        public TypeList.Generic getExceptionTypes() {
            if (TypeDescription.AbstractBase.RAW_TYPES) {
                return new TypeList.Generic.ForLoadedTypes((Type[])((Method)this.executable).getExceptionTypes());
            }
            return new TypeList.Generic.OfMethodExceptionTypes((Method)this.executable);
        }
        
        @Override
        public boolean isConstructor() {
            return false;
        }
        
        @Override
        public boolean isTypeInitializer() {
            return false;
        }
        
        @Override
        public boolean isBridge() {
            return ((Method)this.executable).isBridge();
        }
        
        @Override
        public boolean represents(final Method method) {
            return ((Method)this.executable).equals(method) || this.equals(new ForLoadedMethod(method));
        }
        
        @Override
        public boolean represents(final Constructor<?> constructor) {
            return false;
        }
        
        @Override
        public String getName() {
            return ((Method)this.executable).getName();
        }
        
        public int getModifiers() {
            return ((Method)this.executable).getModifiers();
        }
        
        @Override
        public boolean isSynthetic() {
            return ((Method)this.executable).isSynthetic();
        }
        
        public String getInternalName() {
            return ((Method)this.executable).getName();
        }
        
        @Override
        public String getDescriptor() {
            return ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getMethodDescriptor((Method)this.executable);
        }
        
        public Method getLoadedMethod() {
            return (Method)this.executable;
        }
        
        @CachedReturnPlugin.Enhance("declaredAnnotations")
        public AnnotationList getDeclaredAnnotations() {
            AnnotationList declaredAnnotations = (this.declaredAnnotations != null) ? null : new AnnotationList.ForLoadedAnnotations(((Method)this.executable).getDeclaredAnnotations());
            if (declaredAnnotations == null) {
                declaredAnnotations = this.declaredAnnotations;
            }
            else {
                this.declaredAnnotations = declaredAnnotations;
            }
            return declaredAnnotations;
        }
        
        @MaybeNull
        public AnnotationValue<?, ?> getDefaultValue() {
            final Object value = ((Method)this.executable).getDefaultValue();
            return (value == null) ? AnnotationValue.UNDEFINED : AnnotationDescription.ForLoadedAnnotation.asValue(value, ((Method)this.executable).getReturnType());
        }
        
        public TypeList.Generic getTypeVariables() {
            if (TypeDescription.AbstractBase.RAW_TYPES) {
                return new TypeList.Generic.Empty();
            }
            return TypeList.Generic.ForLoadedTypes.OfTypeVariables.of((GenericDeclaration)this.executable);
        }
        
        @CachedReturnPlugin.Enhance("parameterAnnotations")
        public Annotation[][] getParameterAnnotations() {
            Annotation[][] parameterAnnotations = (Annotation[][])((this.parameterAnnotations != null) ? null : ((Method)this.executable).getParameterAnnotations());
            if (parameterAnnotations == null) {
                parameterAnnotations = this.parameterAnnotations;
            }
            else {
                this.parameterAnnotations = parameterAnnotations;
            }
            return parameterAnnotations;
        }
    }
    
    public static class Latent extends InDefinedShape.AbstractBase
    {
        private final TypeDescription declaringType;
        private final String internalName;
        private final int modifiers;
        private final List<? extends TypeVariableToken> typeVariables;
        private final TypeDescription.Generic returnType;
        private final List<? extends ParameterDescription.Token> parameterTokens;
        private final List<? extends TypeDescription.Generic> exceptionTypes;
        private final List<? extends AnnotationDescription> declaredAnnotations;
        @MaybeNull
        private final AnnotationValue<?, ?> defaultValue;
        @MaybeNull
        private final TypeDescription.Generic receiverType;
        
        public Latent(final TypeDescription declaringType, final Token token) {
            this(declaringType, token.getName(), token.getModifiers(), (List<? extends TypeVariableToken>)token.getTypeVariableTokens(), token.getReturnType(), (List<? extends ParameterDescription.Token>)token.getParameterTokens(), token.getExceptionTypes(), token.getAnnotations(), token.getDefaultValue(), token.getReceiverType());
        }
        
        public Latent(final TypeDescription declaringType, final String internalName, final int modifiers, final List<? extends TypeVariableToken> typeVariables, final TypeDescription.Generic returnType, final List<? extends ParameterDescription.Token> parameterTokens, final List<? extends TypeDescription.Generic> exceptionTypes, final List<? extends AnnotationDescription> declaredAnnotations, @MaybeNull final AnnotationValue<?, ?> defaultValue, @MaybeNull final TypeDescription.Generic receiverType) {
            this.declaringType = declaringType;
            this.internalName = internalName;
            this.modifiers = modifiers;
            this.typeVariables = typeVariables;
            this.returnType = returnType;
            this.parameterTokens = parameterTokens;
            this.exceptionTypes = exceptionTypes;
            this.declaredAnnotations = declaredAnnotations;
            this.defaultValue = defaultValue;
            this.receiverType = receiverType;
        }
        
        public TypeList.Generic getTypeVariables() {
            return TypeList.Generic.ForDetachedTypes.attachVariables(this, this.typeVariables);
        }
        
        public TypeDescription.Generic getReturnType() {
            return this.returnType.accept((TypeDescription.Generic.Visitor<TypeDescription.Generic>)TypeDescription.Generic.Visitor.Substitutor.ForAttachment.of(this));
        }
        
        public ParameterList<ParameterDescription.InDefinedShape> getParameters() {
            return new ParameterList.ForTokens(this, this.parameterTokens);
        }
        
        public TypeList.Generic getExceptionTypes() {
            return TypeList.Generic.ForDetachedTypes.attach(this, this.exceptionTypes);
        }
        
        public AnnotationList getDeclaredAnnotations() {
            return new AnnotationList.Explicit(this.declaredAnnotations);
        }
        
        public String getInternalName() {
            return this.internalName;
        }
        
        @Nonnull
        public TypeDescription getDeclaringType() {
            return this.declaringType;
        }
        
        public int getModifiers() {
            return this.modifiers;
        }
        
        @MaybeNull
        public AnnotationValue<?, ?> getDefaultValue() {
            return this.defaultValue;
        }
        
        @MaybeNull
        @Override
        public TypeDescription.Generic getReceiverType() {
            return (this.receiverType == null) ? super.getReceiverType() : this.receiverType.accept((TypeDescription.Generic.Visitor<TypeDescription.Generic>)TypeDescription.Generic.Visitor.Substitutor.ForAttachment.of(this));
        }
        
        public static class TypeInitializer extends InDefinedShape.AbstractBase
        {
            private final TypeDescription typeDescription;
            
            public TypeInitializer(final TypeDescription typeDescription) {
                this.typeDescription = typeDescription;
            }
            
            public TypeDescription.Generic getReturnType() {
                return TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Void.TYPE);
            }
            
            public ParameterList<ParameterDescription.InDefinedShape> getParameters() {
                return new ParameterList.Empty<ParameterDescription.InDefinedShape>();
            }
            
            public TypeList.Generic getExceptionTypes() {
                return new TypeList.Generic.Empty();
            }
            
            @AlwaysNull
            public AnnotationValue<?, ?> getDefaultValue() {
                return AnnotationValue.UNDEFINED;
            }
            
            public TypeList.Generic getTypeVariables() {
                return new TypeList.Generic.Empty();
            }
            
            public AnnotationList getDeclaredAnnotations() {
                return new AnnotationList.Empty();
            }
            
            @Nonnull
            public TypeDescription getDeclaringType() {
                return this.typeDescription;
            }
            
            public int getModifiers() {
                return 8;
            }
            
            public String getInternalName() {
                return "<clinit>";
            }
        }
    }
    
    public static class TypeSubstituting extends AbstractBase implements InGenericShape
    {
        private final TypeDescription.Generic declaringType;
        private final MethodDescription methodDescription;
        private final TypeDescription.Generic.Visitor<? extends TypeDescription.Generic> visitor;
        
        public TypeSubstituting(final TypeDescription.Generic declaringType, final MethodDescription methodDescription, final TypeDescription.Generic.Visitor<? extends TypeDescription.Generic> visitor) {
            this.declaringType = declaringType;
            this.methodDescription = methodDescription;
            this.visitor = visitor;
        }
        
        public TypeDescription.Generic getReturnType() {
            return this.methodDescription.getReturnType().accept(this.visitor);
        }
        
        public TypeList.Generic getTypeVariables() {
            return ((FilterableList<Object, TypeList.Generic>)this.methodDescription.getTypeVariables().accept(this.visitor)).filter(ElementMatchers.ofSort(TypeDefinition.Sort.VARIABLE));
        }
        
        public ParameterList<ParameterDescription.InGenericShape> getParameters() {
            return new ParameterList.TypeSubstituting(this, (List<? extends ParameterDescription>)this.methodDescription.getParameters(), this.visitor);
        }
        
        public TypeList.Generic getExceptionTypes() {
            return new TypeList.Generic.ForDetachedTypes(this.methodDescription.getExceptionTypes(), this.visitor);
        }
        
        @MaybeNull
        public AnnotationValue<?, ?> getDefaultValue() {
            return this.methodDescription.getDefaultValue();
        }
        
        public TypeDescription.Generic getReceiverType() {
            final TypeDescription.Generic receiverType = this.methodDescription.getReceiverType();
            return (receiverType == null) ? TypeDescription.Generic.UNDEFINED : receiverType.accept(this.visitor);
        }
        
        public AnnotationList getDeclaredAnnotations() {
            return this.methodDescription.getDeclaredAnnotations();
        }
        
        @Nonnull
        public TypeDescription.Generic getDeclaringType() {
            return this.declaringType;
        }
        
        public int getModifiers() {
            return this.methodDescription.getModifiers();
        }
        
        public String getInternalName() {
            return this.methodDescription.getInternalName();
        }
        
        public InDefinedShape asDefined() {
            return ((ByteCodeElement.TypeDependant<InDefinedShape, S>)this.methodDescription).asDefined();
        }
        
        @Override
        public boolean isConstructor() {
            return this.methodDescription.isConstructor();
        }
        
        @Override
        public boolean isMethod() {
            return this.methodDescription.isMethod();
        }
        
        @Override
        public boolean isTypeInitializer() {
            return this.methodDescription.isTypeInitializer();
        }
    }
    
    public static class Token implements ByteCodeElement.Token<Token>
    {
        private final String name;
        private final int modifiers;
        private final List<? extends TypeVariableToken> typeVariableTokens;
        private final TypeDescription.Generic returnType;
        private final List<? extends ParameterDescription.Token> parameterTokens;
        private final List<? extends TypeDescription.Generic> exceptionTypes;
        private final List<? extends AnnotationDescription> annotations;
        @MaybeNull
        private final AnnotationValue<?, ?> defaultValue;
        @MaybeNull
        private final TypeDescription.Generic receiverType;
        private transient /* synthetic */ int hashCode;
        
        public Token(final int modifiers) {
            this("<init>", modifiers, TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Void.TYPE));
        }
        
        public Token(final String name, final int modifiers, final TypeDescription.Generic returnType) {
            this(name, modifiers, returnType, Collections.emptyList());
        }
        
        public Token(final String name, final int modifiers, final TypeDescription.Generic returnType, final List<? extends TypeDescription.Generic> parameterTypes) {
            this(name, modifiers, Collections.emptyList(), returnType, new ParameterDescription.Token.TypeList(parameterTypes), Collections.emptyList(), Collections.emptyList(), AnnotationValue.UNDEFINED, TypeDescription.Generic.UNDEFINED);
        }
        
        public Token(final String name, final int modifiers, final List<? extends TypeVariableToken> typeVariableTokens, final TypeDescription.Generic returnType, final List<? extends ParameterDescription.Token> parameterTokens, final List<? extends TypeDescription.Generic> exceptionTypes, final List<? extends AnnotationDescription> annotations, @MaybeNull final AnnotationValue<?, ?> defaultValue, @MaybeNull final TypeDescription.Generic receiverType) {
            this.name = name;
            this.modifiers = modifiers;
            this.typeVariableTokens = typeVariableTokens;
            this.returnType = returnType;
            this.parameterTokens = parameterTokens;
            this.exceptionTypes = exceptionTypes;
            this.annotations = annotations;
            this.defaultValue = defaultValue;
            this.receiverType = receiverType;
        }
        
        public String getName() {
            return this.name;
        }
        
        public int getModifiers() {
            return this.modifiers;
        }
        
        public TokenList<TypeVariableToken> getTypeVariableTokens() {
            return new TokenList<TypeVariableToken>(this.typeVariableTokens);
        }
        
        public TypeDescription.Generic getReturnType() {
            return this.returnType;
        }
        
        public TokenList<ParameterDescription.Token> getParameterTokens() {
            return new TokenList<ParameterDescription.Token>(this.parameterTokens);
        }
        
        public TypeList.Generic getExceptionTypes() {
            return new TypeList.Generic.Explicit(this.exceptionTypes);
        }
        
        public AnnotationList getAnnotations() {
            return new AnnotationList.Explicit(this.annotations);
        }
        
        @MaybeNull
        public AnnotationValue<?, ?> getDefaultValue() {
            return this.defaultValue;
        }
        
        @MaybeNull
        public TypeDescription.Generic getReceiverType() {
            return this.receiverType;
        }
        
        public Token accept(final TypeDescription.Generic.Visitor<? extends TypeDescription.Generic> visitor) {
            return new Token(this.name, this.modifiers, (List<? extends TypeVariableToken>)this.getTypeVariableTokens().accept(visitor), this.returnType.accept(visitor), (List<? extends ParameterDescription.Token>)this.getParameterTokens().accept(visitor), this.getExceptionTypes().accept(visitor), this.annotations, this.defaultValue, (this.receiverType == null) ? TypeDescription.Generic.UNDEFINED : this.receiverType.accept(visitor));
        }
        
        public SignatureToken asSignatureToken(final TypeDescription declaringType) {
            final TypeDescription.Generic.Visitor<TypeDescription> visitor = new TypeDescription.Generic.Visitor.Reducing(declaringType, this.typeVariableTokens);
            final List<TypeDescription> parameters = new ArrayList<TypeDescription>(this.parameterTokens.size());
            for (final ParameterDescription.Token parameter : this.parameterTokens) {
                parameters.add(parameter.getType().accept(visitor));
            }
            return new SignatureToken(this.name, this.returnType.accept(visitor), parameters);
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
                result = 31 * result + this.typeVariableTokens.hashCode();
                result = 31 * result + this.returnType.hashCode();
                result = 31 * result + this.parameterTokens.hashCode();
                result = 31 * result + this.exceptionTypes.hashCode();
                result = 31 * result + this.annotations.hashCode();
                result = 31 * result + ((this.defaultValue != null) ? this.defaultValue.hashCode() : 0);
                result = (n = 31 * result + ((this.receiverType != null) ? this.receiverType.hashCode() : 0));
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
            if (this.modifiers == token.modifiers && this.name.equals(token.name) && this.typeVariableTokens.equals(token.typeVariableTokens) && this.returnType.equals(token.returnType) && this.parameterTokens.equals(token.parameterTokens) && this.exceptionTypes.equals(token.exceptionTypes) && this.annotations.equals(token.annotations)) {
                if (this.defaultValue != null) {
                    if (!this.defaultValue.equals(token.defaultValue)) {
                        return false;
                    }
                }
                else if (token.defaultValue != null) {
                    return false;
                }
                if ((this.receiverType == null) ? (token.receiverType == null) : this.receiverType.equals(token.receiverType)) {
                    return true;
                }
            }
            return false;
        }
        
        @Override
        public String toString() {
            return "MethodDescription.Token{name='" + this.name + '\'' + ", modifiers=" + this.modifiers + ", typeVariableTokens=" + this.typeVariableTokens + ", returnType=" + this.returnType + ", parameterTokens=" + this.parameterTokens + ", exceptionTypes=" + this.exceptionTypes + ", annotations=" + this.annotations + ", defaultValue=" + this.defaultValue + ", receiverType=" + this.receiverType + '}';
        }
    }
    
    public static class SignatureToken
    {
        private final String name;
        private final TypeDescription returnType;
        private final List<? extends TypeDescription> parameterTypes;
        private transient /* synthetic */ int hashCode;
        
        public SignatureToken(final String name, final TypeDescription returnType, final TypeDescription... parameterType) {
            this(name, returnType, Arrays.asList(parameterType));
        }
        
        public SignatureToken(final String name, final TypeDescription returnType, final List<? extends TypeDescription> parameterTypes) {
            this.name = name;
            this.returnType = returnType;
            this.parameterTypes = parameterTypes;
        }
        
        public String getName() {
            return this.name;
        }
        
        public TypeDescription getReturnType() {
            return this.returnType;
        }
        
        public List<TypeDescription> getParameterTypes() {
            return (List<TypeDescription>)this.parameterTypes;
        }
        
        public TypeToken asTypeToken() {
            return new TypeToken(this.returnType, this.parameterTypes);
        }
        
        public String getDescriptor() {
            final StringBuilder stringBuilder = new StringBuilder().append('(');
            for (final TypeDescription typeDescription : this.parameterTypes) {
                stringBuilder.append(typeDescription.getDescriptor());
            }
            return stringBuilder.append(')').append(this.returnType.getDescriptor()).toString();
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
                result = 31 * result + this.returnType.hashCode();
                result = (n = 31 * result + this.parameterTypes.hashCode());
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
            return this.name.equals(signatureToken.name) && this.returnType.equals(signatureToken.returnType) && this.parameterTypes.equals(signatureToken.parameterTypes);
        }
        
        @Override
        public String toString() {
            final StringBuilder stringBuilder = new StringBuilder().append(this.returnType).append(' ').append(this.name).append('(');
            boolean first = true;
            for (final TypeDescription parameterType : this.parameterTypes) {
                if (first) {
                    first = false;
                }
                else {
                    stringBuilder.append(',');
                }
                stringBuilder.append(parameterType);
            }
            return stringBuilder.append(')').toString();
        }
    }
    
    public static class TypeToken
    {
        private final TypeDescription returnType;
        private final List<? extends TypeDescription> parameterTypes;
        private transient /* synthetic */ int hashCode;
        
        public TypeToken(final TypeDescription returnType, final List<? extends TypeDescription> parameterTypes) {
            this.returnType = returnType;
            this.parameterTypes = parameterTypes;
        }
        
        public TypeDescription getReturnType() {
            return this.returnType;
        }
        
        public List<TypeDescription> getParameterTypes() {
            return (List<TypeDescription>)this.parameterTypes;
        }
        
        @CachedReturnPlugin.Enhance("hashCode")
        @Override
        public int hashCode() {
            int n;
            if (this.hashCode != 0) {
                n = 0;
            }
            else {
                int result = this.returnType.hashCode();
                result = (n = 31 * result + this.parameterTypes.hashCode());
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
            if (!(other instanceof TypeToken)) {
                return false;
            }
            final TypeToken typeToken = (TypeToken)other;
            return this.returnType.equals(typeToken.returnType) && this.parameterTypes.equals(typeToken.parameterTypes);
        }
        
        @Override
        public String toString() {
            final StringBuilder stringBuilder = new StringBuilder().append('(');
            for (final TypeDescription parameterType : this.parameterTypes) {
                stringBuilder.append(parameterType.getDescriptor());
            }
            return stringBuilder.append(')').append(this.returnType.getDescriptor()).toString();
        }
    }
    
    public interface InDefinedShape extends MethodDescription
    {
        @Nonnull
        TypeDescription getDeclaringType();
        
        ParameterList<ParameterDescription.InDefinedShape> getParameters();
        
        public abstract static class AbstractBase extends MethodDescription.AbstractBase implements InDefinedShape
        {
            public InDefinedShape asDefined() {
                return this;
            }
            
            @MaybeNull
            public TypeDescription.Generic getReceiverType() {
                if (this.isStatic()) {
                    return TypeDescription.Generic.UNDEFINED;
                }
                if (!this.isConstructor()) {
                    return TypeDescription.Generic.OfParameterizedType.ForGenerifiedErasure.of(this.getDeclaringType());
                }
                final TypeDescription declaringType = this.getDeclaringType();
                final TypeDescription enclosingDeclaringType = this.getDeclaringType().getEnclosingType();
                if (enclosingDeclaringType == null) {
                    return TypeDescription.Generic.OfParameterizedType.ForGenerifiedErasure.of(declaringType);
                }
                return declaringType.isStatic() ? enclosingDeclaringType.asGenericType() : TypeDescription.Generic.OfParameterizedType.ForGenerifiedErasure.of(enclosingDeclaringType);
            }
            
            protected abstract static class ForLoadedExecutable<T extends AnnotatedElement> extends AbstractBase
            {
                protected static final Executable EXECUTABLE;
                protected final T executable;
                private static final boolean ACCESS_CONTROLLER;
                
                protected ForLoadedExecutable(final T executable) {
                    this.executable = executable;
                }
                
                @AccessControllerPlugin.Enhance
                private static <T> T doPrivileged(final PrivilegedAction<T> action) {
                    if (ForLoadedExecutable.ACCESS_CONTROLLER) {
                        return AccessController.doPrivileged(action);
                    }
                    return action.run();
                }
                
                @Override
                public TypeDescription.Generic getReceiverType() {
                    final AnnotatedElement element = ForLoadedExecutable.EXECUTABLE.getAnnotatedReceiverType(this.executable);
                    return (element == null) ? super.getReceiverType() : TypeDefinition.Sort.describeAnnotated(element);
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
            }
            
            @JavaDispatcher.Proxied("java.lang.reflect.Executable")
            protected interface Executable
            {
                @MaybeNull
                @JavaDispatcher.Defaults
                @JavaDispatcher.Proxied("getAnnotatedReceiverType")
                AnnotatedElement getAnnotatedReceiverType(final Object p0);
            }
        }
    }
    
    public interface InGenericShape extends MethodDescription
    {
        @Nonnull
        TypeDescription.Generic getDeclaringType();
        
        ParameterList<ParameterDescription.InGenericShape> getParameters();
    }
}
