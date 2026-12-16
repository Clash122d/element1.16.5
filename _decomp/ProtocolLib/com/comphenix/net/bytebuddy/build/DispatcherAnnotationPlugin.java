// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.net.bytebuddy.build;

import com.comphenix.net.bytebuddy.utility.nullability.MaybeNull;
import com.comphenix.net.bytebuddy.jar.asm.AnnotationVisitor;
import com.comphenix.net.bytebuddy.jar.asm.Type;
import com.comphenix.net.bytebuddy.implementation.attribute.AnnotationValueFilter;
import com.comphenix.net.bytebuddy.jar.asm.MethodVisitor;
import com.comphenix.net.bytebuddy.description.method.MethodDescription;
import com.comphenix.net.bytebuddy.asm.MemberAttributeExtension;
import com.comphenix.net.bytebuddy.dynamic.ClassFileLocator;
import com.comphenix.net.bytebuddy.dynamic.DynamicType;
import com.comphenix.net.bytebuddy.description.type.TypeDescription;
import com.comphenix.net.bytebuddy.matcher.ElementMatcher;
import java.lang.annotation.Annotation;
import com.comphenix.net.bytebuddy.matcher.ElementMatchers;
import com.comphenix.net.bytebuddy.utility.dispatcher.JavaDispatcher;
import com.comphenix.net.bytebuddy.implementation.attribute.MethodAttributeAppender;

@HashCodeAndEqualsPlugin.Enhance
public class DispatcherAnnotationPlugin extends Plugin.ForElementMatcher implements MethodAttributeAppender.Factory, MethodAttributeAppender
{
    public DispatcherAnnotationPlugin() {
        super(ElementMatchers.isAnnotatedWith(JavaDispatcher.Proxied.class));
    }
    
    public DynamicType.Builder<?> apply(final DynamicType.Builder<?> builder, final TypeDescription typeDescription, final ClassFileLocator classFileLocator) {
        return builder.visit(new MemberAttributeExtension.ForMethod().attribute(this).on(ElementMatchers.not((ElementMatcher<? super Object>)ElementMatchers.isAnnotatedWith(JavaDispatcher.Proxied.class)).and((ElementMatcher<? super Object>)ElementMatchers.isAbstract())));
    }
    
    public void close() {
    }
    
    public MethodAttributeAppender make(final TypeDescription typeDescription) {
        return this;
    }
    
    public void apply(final MethodVisitor methodVisitor, final MethodDescription methodDescription, final AnnotationValueFilter annotationValueFilter) {
        final AnnotationVisitor visitor = methodVisitor.visitAnnotation(Type.getDescriptor(JavaDispatcher.Proxied.class), true);
        if (visitor != null) {
            visitor.visit("value", methodDescription.getName());
            visitor.visitEnd();
        }
    }
    
    @Override
    public boolean equals(@MaybeNull final Object o) {
        return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass()));
    }
    
    @Override
    public int hashCode() {
        return super.hashCode();
    }
}
