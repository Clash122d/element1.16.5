// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.constant;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.FieldAccess;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDefinition;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.assign.TypeCasting;
import java.lang.reflect.Method;
import java.lang.reflect.Constructor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatcher;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatchers;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.Duplication;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.TypeCreation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.auxiliary.PrivilegedMemberLookupAction;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.MethodInvocation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.collection.ArrayFactory;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.Implementation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.MethodVisitor;
import java.util.Iterator;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import java.util.List;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.security.PrivilegedExceptionAction;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.StackManipulation;

public abstract class MethodConstant extends StackManipulation.AbstractBase
{
    @MaybeNull
    protected static final MethodDescription.InDefinedShape DO_PRIVILEGED;
    protected final MethodDescription.InDefinedShape methodDescription;
    
    @MaybeNull
    @SuppressFBWarnings(value = { "REC_CATCH_EXCEPTION" }, justification = "Exception should not be rethrown but trigger a fallback.")
    private static MethodDescription.InDefinedShape doPrivileged() {
        MethodDescription.InDefinedShape doPrivileged;
        try {
            doPrivileged = new MethodDescription.ForLoadedMethod(Class.forName("java.security.AccessController").getMethod("doPrivileged", PrivilegedExceptionAction.class));
            try {
                if (!Boolean.parseBoolean(System.getProperty("ru.elementcraft.commons.__libraries__.net.bytebuddy.securitymanager", "true"))) {
                    doPrivileged = null;
                }
            }
            catch (final SecurityException ex) {}
        }
        catch (final Exception ignored) {
            doPrivileged = null;
        }
        return doPrivileged;
    }
    
    protected MethodConstant(final MethodDescription.InDefinedShape methodDescription) {
        this.methodDescription = methodDescription;
    }
    
    public static CanCache of(final MethodDescription.InDefinedShape methodDescription) {
        if (methodDescription.isTypeInitializer()) {
            return CanCacheIllegal.INSTANCE;
        }
        if (methodDescription.isConstructor()) {
            return new ForConstructor(methodDescription);
        }
        return new ForMethod(methodDescription);
    }
    
    public static CanCache ofPrivileged(final MethodDescription.InDefinedShape methodDescription) {
        if (MethodConstant.DO_PRIVILEGED == null) {
            return of(methodDescription);
        }
        if (methodDescription.isTypeInitializer()) {
            return CanCacheIllegal.INSTANCE;
        }
        if (methodDescription.isConstructor()) {
            return new ForConstructor(methodDescription).withPrivilegedLookup();
        }
        return new ForMethod(methodDescription).withPrivilegedLookup();
    }
    
    protected static List<StackManipulation> typeConstantsFor(final List<TypeDescription> parameterTypes) {
        final List<StackManipulation> typeConstants = new ArrayList<StackManipulation>(parameterTypes.size());
        for (final TypeDescription parameterType : parameterTypes) {
            typeConstants.add(ClassConstant.of(parameterType));
        }
        return typeConstants;
    }
    
    public StackManipulation.Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext) {
        return new StackManipulation.Compound(new StackManipulation[] { ClassConstant.of(this.methodDescription.getDeclaringType()), this.methodName(), ArrayFactory.forType(TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Class.class)).withValues(typeConstantsFor(this.methodDescription.getParameters().asTypeList().asErasures())), MethodInvocation.invoke(this.accessorMethod()) }).apply(methodVisitor, implementationContext);
    }
    
    protected CanCache withPrivilegedLookup() {
        return new PrivilegedLookup(this.methodDescription, this.methodName());
    }
    
    protected abstract StackManipulation methodName();
    
    protected abstract MethodDescription.InDefinedShape accessorMethod();
    
    @Override
    public int hashCode() {
        return this.methodDescription.hashCode();
    }
    
    @Override
    public boolean equals(@MaybeNull final Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || this.getClass() != other.getClass()) {
            return false;
        }
        final MethodConstant methodConstant = (MethodConstant)other;
        return this.methodDescription.equals(methodConstant.methodDescription);
    }
    
    static {
        DO_PRIVILEGED = doPrivileged();
    }
    
    protected enum CanCacheIllegal implements CanCache
    {
        INSTANCE;
        
        public StackManipulation cached() {
            return StackManipulation.Illegal.INSTANCE;
        }
        
        public boolean isValid() {
            return false;
        }
        
        public StackManipulation.Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext) {
            return StackManipulation.Illegal.INSTANCE.apply(methodVisitor, implementationContext);
        }
    }
    
    protected static class ForMethod extends MethodConstant implements CanCache
    {
        private static final MethodDescription.InDefinedShape GET_METHOD;
        private static final MethodDescription.InDefinedShape GET_DECLARED_METHOD;
        
        protected ForMethod(final MethodDescription.InDefinedShape methodDescription) {
            super(methodDescription);
        }
        
        @Override
        protected StackManipulation methodName() {
            return new TextConstant(this.methodDescription.getInternalName());
        }
        
        @Override
        protected MethodDescription.InDefinedShape accessorMethod() {
            return this.methodDescription.isPublic() ? ForMethod.GET_METHOD : ForMethod.GET_DECLARED_METHOD;
        }
        
        public StackManipulation cached() {
            return new CachedMethod(this);
        }
        
        static {
            try {
                GET_METHOD = new MethodDescription.ForLoadedMethod(Class.class.getMethod("getMethod", String.class, Class[].class));
                GET_DECLARED_METHOD = new MethodDescription.ForLoadedMethod(Class.class.getMethod("getDeclaredMethod", String.class, Class[].class));
            }
            catch (final NoSuchMethodException exception) {
                throw new IllegalStateException("Could not locate method lookup", exception);
            }
        }
    }
    
    protected static class ForConstructor extends MethodConstant implements CanCache
    {
        private static final MethodDescription.InDefinedShape GET_CONSTRUCTOR;
        private static final MethodDescription.InDefinedShape GET_DECLARED_CONSTRUCTOR;
        
        protected ForConstructor(final MethodDescription.InDefinedShape methodDescription) {
            super(methodDescription);
        }
        
        @Override
        protected StackManipulation methodName() {
            return StackManipulation.Trivial.INSTANCE;
        }
        
        @Override
        protected MethodDescription.InDefinedShape accessorMethod() {
            return this.methodDescription.isPublic() ? ForConstructor.GET_CONSTRUCTOR : ForConstructor.GET_DECLARED_CONSTRUCTOR;
        }
        
        public StackManipulation cached() {
            return new CachedConstructor(this);
        }
        
        static {
            try {
                GET_CONSTRUCTOR = new MethodDescription.ForLoadedMethod(Class.class.getMethod("getConstructor", Class[].class));
                GET_DECLARED_CONSTRUCTOR = new MethodDescription.ForLoadedMethod(Class.class.getMethod("getDeclaredConstructor", Class[].class));
            }
            catch (final NoSuchMethodException exception) {
                throw new IllegalStateException("Could not locate Class::getDeclaredConstructor", exception);
            }
        }
    }
    
    protected static class PrivilegedLookup implements StackManipulation, CanCache
    {
        private final MethodDescription.InDefinedShape methodDescription;
        private final StackManipulation methodName;
        
        protected PrivilegedLookup(final MethodDescription.InDefinedShape methodDescription, final StackManipulation methodName) {
            this.methodDescription = methodDescription;
            this.methodName = methodName;
        }
        
        public boolean isValid() {
            return this.methodName.isValid();
        }
        
        public Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext) {
            if (MethodConstant.DO_PRIVILEGED == null) {
                throw new IllegalStateException("Privileged method invocation is not supported on the current VM");
            }
            final TypeDescription auxiliaryType = implementationContext.register(PrivilegedMemberLookupAction.of(this.methodDescription));
            return new Compound(new StackManipulation[] { TypeCreation.of(auxiliaryType), Duplication.SINGLE, ClassConstant.of(this.methodDescription.getDeclaringType()), this.methodName, ArrayFactory.forType(TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Class.class)).withValues(MethodConstant.typeConstantsFor(this.methodDescription.getParameters().asTypeList().asErasures())), MethodInvocation.invoke((MethodDescription.InDefinedShape)auxiliaryType.getDeclaredMethods().filter(ElementMatchers.isConstructor()).getOnly()), MethodInvocation.invoke(MethodConstant.DO_PRIVILEGED), TypeCasting.to(TypeDescription.ForLoadedType.of((Class<?>)(this.methodDescription.isConstructor() ? Constructor.class : Method.class))) }).apply(methodVisitor, implementationContext);
        }
        
        public StackManipulation cached() {
            return this.methodDescription.isConstructor() ? new CachedConstructor(this) : new CachedMethod(this);
        }
        
        @Override
        public int hashCode() {
            return this.methodDescription.hashCode();
        }
        
        @Override
        public boolean equals(@MaybeNull final Object other) {
            if (this == other) {
                return true;
            }
            if (other == null || this.getClass() != other.getClass()) {
                return false;
            }
            final PrivilegedLookup privilegedLookup = (PrivilegedLookup)other;
            return this.methodDescription.equals(privilegedLookup.methodDescription);
        }
    }
    
    protected static class CachedMethod implements StackManipulation
    {
        private static final TypeDescription METHOD_TYPE;
        private final StackManipulation methodConstant;
        
        protected CachedMethod(final StackManipulation methodConstant) {
            this.methodConstant = methodConstant;
        }
        
        public boolean isValid() {
            return this.methodConstant.isValid();
        }
        
        public Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext) {
            return FieldAccess.forField(implementationContext.cache(this.methodConstant, CachedMethod.METHOD_TYPE)).read().apply(methodVisitor, implementationContext);
        }
        
        @Override
        public int hashCode() {
            return this.methodConstant.hashCode();
        }
        
        @Override
        public boolean equals(@MaybeNull final Object other) {
            if (this == other) {
                return true;
            }
            if (other == null || this.getClass() != other.getClass()) {
                return false;
            }
            final CachedMethod cachedMethod = (CachedMethod)other;
            return this.methodConstant.equals(cachedMethod.methodConstant);
        }
        
        static {
            METHOD_TYPE = TypeDescription.ForLoadedType.of(Method.class);
        }
    }
    
    protected static class CachedConstructor implements StackManipulation
    {
        private static final TypeDescription CONSTRUCTOR_TYPE;
        private final StackManipulation constructorConstant;
        
        protected CachedConstructor(final StackManipulation constructorConstant) {
            this.constructorConstant = constructorConstant;
        }
        
        public boolean isValid() {
            return this.constructorConstant.isValid();
        }
        
        public Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext) {
            return FieldAccess.forField(implementationContext.cache(this.constructorConstant, CachedConstructor.CONSTRUCTOR_TYPE)).read().apply(methodVisitor, implementationContext);
        }
        
        @Override
        public int hashCode() {
            return this.constructorConstant.hashCode();
        }
        
        @Override
        public boolean equals(@MaybeNull final Object other) {
            if (this == other) {
                return true;
            }
            if (other == null || this.getClass() != other.getClass()) {
                return false;
            }
            final CachedConstructor cachedConstructor = (CachedConstructor)other;
            return this.constructorConstant.equals(cachedConstructor.constructorConstant);
        }
        
        static {
            CONSTRUCTOR_TYPE = TypeDescription.ForLoadedType.of(Constructor.class);
        }
    }
    
    public interface CanCache extends StackManipulation
    {
        StackManipulation cached();
    }
}
