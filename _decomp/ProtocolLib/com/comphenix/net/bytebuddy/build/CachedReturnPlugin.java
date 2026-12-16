// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.net.bytebuddy.build;

import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.Documented;
import com.comphenix.net.bytebuddy.description.field.FieldDescription;
import com.comphenix.net.bytebuddy.asm.Advice.OffsetMapping;
import com.comphenix.net.bytebuddy.implementation.bytecode.assign.Assigner;
import com.comphenix.net.bytebuddy.utility.nullability.MaybeNull;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.util.Iterator;
import com.comphenix.net.bytebuddy.asm.AsmVisitorWrapper;
import com.comphenix.net.bytebuddy.asm.Advice;
import com.comphenix.net.bytebuddy.description.type.TypeDefinition;
import com.comphenix.net.bytebuddy.description.modifier.SyntheticState;
import com.comphenix.net.bytebuddy.description.modifier.Visibility;
import com.comphenix.net.bytebuddy.description.modifier.FieldPersistence;
import com.comphenix.net.bytebuddy.description.modifier.Ownership;
import com.comphenix.net.bytebuddy.description.modifier.ModifierContributor;
import com.comphenix.net.bytebuddy.description.field.FieldList;
import java.lang.reflect.Type;
import com.comphenix.net.bytebuddy.description.method.MethodList;
import com.comphenix.net.bytebuddy.dynamic.DynamicType;
import java.util.HashMap;
import com.comphenix.net.bytebuddy.pool.TypePool;
import com.comphenix.net.bytebuddy.matcher.ElementMatcher;
import java.lang.annotation.Annotation;
import com.comphenix.net.bytebuddy.matcher.ElementMatchers;
import com.comphenix.net.bytebuddy.description.type.TypeDescription;
import java.util.Map;
import com.comphenix.net.bytebuddy.dynamic.ClassFileLocator;
import com.comphenix.net.bytebuddy.utility.RandomString;
import com.comphenix.net.bytebuddy.description.method.MethodDescription;

@HashCodeAndEqualsPlugin.Enhance
public class CachedReturnPlugin extends Plugin.ForElementMatcher implements Plugin.Factory
{
    private static final String NAME_INFIX = "_";
    private static final String ADVICE_INFIX = "$Advice$";
    private static final MethodDescription.InDefinedShape ENHANCE_VALUE;
    private final boolean ignoreExistingFields;
    @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.IGNORE)
    private final RandomString randomString;
    private final ClassFileLocator classFileLocator;
    @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.IGNORE)
    private final Map<TypeDescription, TypeDescription> adviceByType;
    
    public CachedReturnPlugin() {
        this(false);
    }
    
    public CachedReturnPlugin(final boolean ignoreExistingFields) {
        super(ElementMatchers.declaresMethod(ElementMatchers.isAnnotatedWith(Enhance.class)));
        this.ignoreExistingFields = ignoreExistingFields;
        this.randomString = new RandomString();
        this.classFileLocator = ClassFileLocator.ForClassLoader.of(CachedReturnPlugin.class.getClassLoader());
        final TypePool typePool = TypePool.Default.of(this.classFileLocator);
        this.adviceByType = new HashMap<TypeDescription, TypeDescription>();
        for (final Class<?> type : new Class[] { Boolean.TYPE, Byte.TYPE, Short.TYPE, Character.TYPE, Integer.TYPE, Long.TYPE, Float.TYPE, Double.TYPE, Object.class }) {
            this.adviceByType.put(TypeDescription.ForLoadedType.of(type), typePool.describe(CachedReturnPlugin.class.getName() + "$Advice$" + type.getSimpleName()).resolve());
        }
    }
    
    public Plugin make() {
        return this;
    }
    
    @SuppressFBWarnings(value = { "NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE" }, justification = "Annotation presence is required by matcher.")
    public DynamicType.Builder<?> apply(DynamicType.Builder<?> builder, final TypeDescription typeDescription, final ClassFileLocator classFileLocator) {
        for (final MethodDescription.InDefinedShape methodDescription : typeDescription.getDeclaredMethods().filter(ElementMatchers.not((ElementMatcher<? super Object>)ElementMatchers.isBridge()).and((ElementMatcher<? super Object>)ElementMatchers.isAnnotatedWith(Enhance.class)))) {
            if (methodDescription.isAbstract()) {
                throw new IllegalStateException("Cannot cache the value of an abstract method: " + methodDescription);
            }
            if (!methodDescription.getParameters().isEmpty()) {
                throw new IllegalStateException("Cannot cache the value of a method with parameters: " + methodDescription);
            }
            if (methodDescription.getReturnType().represents(Void.TYPE)) {
                throw new IllegalStateException("Cannot cache void result for " + methodDescription);
            }
            String name = methodDescription.getDeclaredAnnotations().ofType(Enhance.class).getValue(CachedReturnPlugin.ENHANCE_VALUE).resolve((Class<? extends String>)String.class);
            if (name.length() == 0) {
                name = methodDescription.getName() + "_" + this.randomString.nextString();
            }
            else if (this.ignoreExistingFields && !typeDescription.getDeclaredFields().filter(ElementMatchers.named(name)).isEmpty()) {
                return builder;
            }
            builder = builder.defineField(name, methodDescription.getReturnType().asErasure(), methodDescription.isStatic() ? Ownership.STATIC : Ownership.MEMBER, methodDescription.isStatic() ? FieldPersistence.PLAIN : FieldPersistence.TRANSIENT, Visibility.PRIVATE, SyntheticState.SYNTHETIC).visit(Advice.withCustomMapping().bind(CacheField.class, new CacheFieldOffsetMapping(name)).to(this.adviceByType.get(methodDescription.getReturnType().isPrimitive() ? methodDescription.getReturnType().asErasure() : TypeDescription.ForLoadedType.of(Object.class)), this.classFileLocator).on(ElementMatchers.is(methodDescription)));
        }
        return builder;
    }
    
    public void close() {
    }
    
    static {
        ENHANCE_VALUE = (MethodDescription.InDefinedShape)TypeDescription.ForLoadedType.of(Enhance.class).getDeclaredMethods().filter(ElementMatchers.named("value")).getOnly();
    }
    
    @Override
    public boolean equals(@MaybeNull final Object o) {
        return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.ignoreExistingFields == ((CachedReturnPlugin)o).ignoreExistingFields && this.classFileLocator.equals(((CachedReturnPlugin)o).classFileLocator)));
    }
    
    @Override
    public int hashCode() {
        return (super.hashCode() * 31 + (this.ignoreExistingFields ? 1 : 0)) * 31 + this.classFileLocator.hashCode();
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    protected static class CacheFieldOffsetMapping implements Advice.OffsetMapping
    {
        private final String name;
        
        protected CacheFieldOffsetMapping(final String name) {
            this.name = name;
        }
        
        public Target resolve(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final Assigner assigner, final Advice.ArgumentHandler argumentHandler, final Sort sort) {
            return new Target.ForField.ReadWrite((FieldDescription)instrumentedType.getDeclaredFields().filter(ElementMatchers.named(this.name)).getOnly());
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.name.equals(((CacheFieldOffsetMapping)o).name));
        }
        
        @Override
        public int hashCode() {
            return this.getClass().hashCode() * 31 + this.name.hashCode();
        }
    }
    
    @Documented
    @Target({ ElementType.METHOD })
    @Retention(RetentionPolicy.RUNTIME)
    public @interface Enhance {
        String value() default "";
    }
    
    @Target({ ElementType.PARAMETER })
    @Retention(RetentionPolicy.RUNTIME)
    protected @interface CacheField {
    }
}
