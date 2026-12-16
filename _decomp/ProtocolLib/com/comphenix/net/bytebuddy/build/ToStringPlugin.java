// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.net.bytebuddy.build;

import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.Documented;
import com.comphenix.net.bytebuddy.description.annotation.AnnotationDescription;
import com.comphenix.net.bytebuddy.implementation.Implementation;
import com.comphenix.net.bytebuddy.description.field.FieldDescription;
import com.comphenix.net.bytebuddy.implementation.ToStringMethod;
import com.comphenix.net.bytebuddy.matcher.ElementMatcher;
import com.comphenix.net.bytebuddy.matcher.ElementMatchers;
import com.comphenix.net.bytebuddy.description.method.MethodList;
import com.comphenix.net.bytebuddy.dynamic.ClassFileLocator;
import com.comphenix.net.bytebuddy.dynamic.DynamicType;
import java.lang.annotation.Annotation;
import com.comphenix.net.bytebuddy.utility.nullability.MaybeNull;
import com.comphenix.net.bytebuddy.description.type.TypeDescription;
import com.comphenix.net.bytebuddy.description.method.MethodDescription;

@HashCodeAndEqualsPlugin.Enhance
public class ToStringPlugin implements Plugin, Factory
{
    private static final MethodDescription.InDefinedShape ENHANCE_PREFIX;
    private static final MethodDescription.InDefinedShape ENHANCE_INCLUDE_SYNTHETIC_FIELDS;
    
    public Plugin make() {
        return this;
    }
    
    public boolean matches(@MaybeNull final TypeDescription target) {
        return target != null && target.getDeclaredAnnotations().isAnnotationPresent(Enhance.class);
    }
    
    public DynamicType.Builder<?> apply(DynamicType.Builder<?> builder, final TypeDescription typeDescription, final ClassFileLocator classFileLocator) {
        final AnnotationDescription.Loadable<Enhance> enhance = typeDescription.getDeclaredAnnotations().ofType(Enhance.class);
        if (typeDescription.getDeclaredMethods().filter(ElementMatchers.isToString()).isEmpty()) {
            builder = builder.method(ElementMatchers.isToString()).intercept(ToStringMethod.prefixedBy(enhance.getValue(ToStringPlugin.ENHANCE_PREFIX).load(Enhance.class.getClassLoader()).resolve((Class<? extends Enhance.Prefix>)Enhance.Prefix.class).getPrefixResolver()).withIgnoredFields(enhance.getValue(ToStringPlugin.ENHANCE_INCLUDE_SYNTHETIC_FIELDS).resolve((Class<? extends Boolean>)Boolean.class) ? ElementMatchers.none() : ElementMatchers.isSynthetic()).withIgnoredFields(ElementMatchers.isAnnotatedWith(Exclude.class)));
        }
        return builder;
    }
    
    public void close() {
    }
    
    static {
        final MethodList<MethodDescription.InDefinedShape> enhanceMethods = TypeDescription.ForLoadedType.of(Enhance.class).getDeclaredMethods();
        ENHANCE_PREFIX = (MethodDescription.InDefinedShape)enhanceMethods.filter(ElementMatchers.named("prefix")).getOnly();
        ENHANCE_INCLUDE_SYNTHETIC_FIELDS = (MethodDescription.InDefinedShape)enhanceMethods.filter(ElementMatchers.named("includeSyntheticFields")).getOnly();
    }
    
    @Override
    public boolean equals(@MaybeNull final Object o) {
        return this == o || (o != null && this.getClass() == o.getClass());
    }
    
    @Override
    public int hashCode() {
        return this.getClass().hashCode();
    }
    
    @Documented
    @Target({ ElementType.FIELD })
    @Retention(RetentionPolicy.RUNTIME)
    public @interface Exclude {
    }
    
    @Documented
    @Target({ ElementType.TYPE })
    @Retention(RetentionPolicy.RUNTIME)
    public @interface Enhance {
        Prefix prefix() default Prefix.SIMPLE;
        
        boolean includeSyntheticFields() default false;
        
        public enum Prefix
        {
            FULLY_QUALIFIED(ToStringMethod.PrefixResolver.Default.FULLY_QUALIFIED_CLASS_NAME), 
            CANONICAL(ToStringMethod.PrefixResolver.Default.CANONICAL_CLASS_NAME), 
            SIMPLE(ToStringMethod.PrefixResolver.Default.SIMPLE_CLASS_NAME);
            
            private final ToStringMethod.PrefixResolver.Default prefixResolver;
            
            private Prefix(final ToStringMethod.PrefixResolver.Default prefixResolver) {
                this.prefixResolver = prefixResolver;
            }
            
            protected ToStringMethod.PrefixResolver.Default getPrefixResolver() {
                return this.prefixResolver;
            }
        }
    }
}
