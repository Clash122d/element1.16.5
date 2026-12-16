// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.net.bytebuddy.implementation.bind.annotation;

import com.comphenix.net.bytebuddy.matcher.ElementMatcher;
import com.comphenix.net.bytebuddy.matcher.ElementMatchers;
import com.comphenix.net.bytebuddy.description.type.TypeDescription;
import com.comphenix.net.bytebuddy.description.method.MethodList;
import com.comphenix.net.bytebuddy.implementation.bind.MethodDelegationBinder.AmbiguityResolver;
import com.comphenix.net.bytebuddy.utility.nullability.MaybeNull;
import com.comphenix.net.bytebuddy.description.annotation.AnnotationDescription;
import com.comphenix.net.bytebuddy.description.method.MethodDescription;
import com.comphenix.net.bytebuddy.implementation.bind.MethodDelegationBinder;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.Documented;

@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target({ ElementType.METHOD })
public @interface BindingPriority {
    public static final int DEFAULT = 1;
    
    int value();
    
    public enum Resolver implements MethodDelegationBinder.AmbiguityResolver
    {
        INSTANCE;
        
        private static final MethodDescription.InDefinedShape VALUE;
        
        private static int resolve(@MaybeNull final AnnotationDescription.Loadable<BindingPriority> bindingPriority) {
            return (bindingPriority == null) ? 1 : bindingPriority.getValue(Resolver.VALUE).resolve((Class<? extends Integer>)Integer.class);
        }
        
        public Resolution resolve(final MethodDescription source, final MethodDelegationBinder.MethodBinding left, final MethodDelegationBinder.MethodBinding right) {
            final int leftPriority = resolve(left.getTarget().getDeclaredAnnotations().ofType(BindingPriority.class));
            final int rightPriority = resolve(right.getTarget().getDeclaredAnnotations().ofType(BindingPriority.class));
            if (leftPriority == rightPriority) {
                return Resolution.AMBIGUOUS;
            }
            if (leftPriority < rightPriority) {
                return Resolution.RIGHT;
            }
            return Resolution.LEFT;
        }
        
        static {
            VALUE = (MethodDescription.InDefinedShape)TypeDescription.ForLoadedType.of(BindingPriority.class).getDeclaredMethods().filter(ElementMatchers.named("value")).getOnly();
        }
    }
}
