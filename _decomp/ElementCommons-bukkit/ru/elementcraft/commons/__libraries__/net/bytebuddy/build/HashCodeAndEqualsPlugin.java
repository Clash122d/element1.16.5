// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.build;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDefinition;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.HashCodeMethod;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.Documented;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.AnnotationVisitor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.attribute.AnnotationValueFilter;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.MethodVisitor;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.EqualsMethod;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.annotation.AnnotationDescription;
import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.Implementation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.field.FieldDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatcher;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatchers;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.ClassFileLocator;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.DynamicType;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.attribute.MethodAttributeAppender;

@Enhance
public class HashCodeAndEqualsPlugin implements Plugin, Plugin.Factory, MethodAttributeAppender.Factory, MethodAttributeAppender
{
    private static final MethodDescription.InDefinedShape ENHANCE_INVOKE_SUPER;
    private static final MethodDescription.InDefinedShape ENHANCE_SIMPLE_COMPARISON_FIRST;
    private static final MethodDescription.InDefinedShape ENHANCE_INCLUDE_SYNTHETIC_FIELDS;
    private static final MethodDescription.InDefinedShape ENHANCE_PERMIT_SUBCLASS_EQUALITY;
    private static final MethodDescription.InDefinedShape ENHANCE_USE_TYPE_HASH_CONSTANT;
    private static final MethodDescription.InDefinedShape VALUE_HANDLING_VALUE;
    private static final MethodDescription.InDefinedShape SORTED_VALUE;
    @MaybeNull
    @ValueHandling(ValueHandling.Sort.REVERSE_NULLABILITY)
    private final String annotationType;
    
    public HashCodeAndEqualsPlugin() {
        this(null);
    }
    
    public HashCodeAndEqualsPlugin(@MaybeNull final String annotationType) {
        this.annotationType = annotationType;
    }
    
    public Plugin make() {
        return this;
    }
    
    public boolean matches(@MaybeNull final TypeDescription target) {
        return target != null && target.getDeclaredAnnotations().isAnnotationPresent(Enhance.class);
    }
    
    @SuppressFBWarnings(value = { "NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE" }, justification = "Annotation presence is required by matcher.")
    public DynamicType.Builder<?> apply(DynamicType.Builder<?> builder, final TypeDescription typeDescription, final ClassFileLocator classFileLocator) {
        final AnnotationDescription.Loadable<Enhance> enhance = typeDescription.getDeclaredAnnotations().ofType(Enhance.class);
        if (typeDescription.getDeclaredMethods().filter(ElementMatchers.isHashCode()).isEmpty()) {
            builder = builder.method(ElementMatchers.isHashCode()).intercept(enhance.getValue(HashCodeAndEqualsPlugin.ENHANCE_INVOKE_SUPER).load(Enhance.class.getClassLoader()).resolve((Class<? extends Enhance.InvokeSuper>)Enhance.InvokeSuper.class).hashCodeMethod(typeDescription, enhance.getValue(HashCodeAndEqualsPlugin.ENHANCE_USE_TYPE_HASH_CONSTANT).resolve((Class<? extends Boolean>)Boolean.class), enhance.getValue(HashCodeAndEqualsPlugin.ENHANCE_PERMIT_SUBCLASS_EQUALITY).resolve((Class<? extends Boolean>)Boolean.class)).withIgnoredFields(enhance.getValue(HashCodeAndEqualsPlugin.ENHANCE_INCLUDE_SYNTHETIC_FIELDS).resolve((Class<? extends Boolean>)Boolean.class) ? ElementMatchers.none() : ElementMatchers.isSynthetic()).withIgnoredFields(new ValueMatcher(ValueHandling.Sort.IGNORE)).withNonNullableFields(this.nonNullable(new ValueMatcher(ValueHandling.Sort.REVERSE_NULLABILITY))).withIdentityFields(ElementMatchers.isAnnotatedWith(Identity.class)));
        }
        if (typeDescription.getDeclaredMethods().filter(ElementMatchers.isEquals()).isEmpty()) {
            EqualsMethod equalsMethod = enhance.getValue(HashCodeAndEqualsPlugin.ENHANCE_INVOKE_SUPER).load(Enhance.class.getClassLoader()).resolve((Class<? extends Enhance.InvokeSuper>)Enhance.InvokeSuper.class).equalsMethod(typeDescription).withIgnoredFields(enhance.getValue(HashCodeAndEqualsPlugin.ENHANCE_INCLUDE_SYNTHETIC_FIELDS).resolve((Class<? extends Boolean>)Boolean.class) ? ElementMatchers.none() : ElementMatchers.isSynthetic()).withIgnoredFields(new ValueMatcher(ValueHandling.Sort.IGNORE)).withNonNullableFields(this.nonNullable(new ValueMatcher(ValueHandling.Sort.REVERSE_NULLABILITY))).withIdentityFields(ElementMatchers.isAnnotatedWith(Identity.class)).withFieldOrder(AnnotationOrderComparator.INSTANCE);
            if (enhance.getValue(HashCodeAndEqualsPlugin.ENHANCE_SIMPLE_COMPARISON_FIRST).resolve((Class<? extends Boolean>)Boolean.class)) {
                equalsMethod = equalsMethod.withPrimitiveTypedFieldsFirst().withEnumerationTypedFieldsFirst().withPrimitiveWrapperTypedFieldsFirst().withStringTypedFieldsFirst();
            }
            builder = builder.method(ElementMatchers.isEquals()).intercept(((boolean)enhance.getValue(HashCodeAndEqualsPlugin.ENHANCE_PERMIT_SUBCLASS_EQUALITY).resolve((Class<? extends Boolean>)Boolean.class)) ? equalsMethod.withSubclassEquality() : equalsMethod).attribute(this);
        }
        return builder;
    }
    
    protected ElementMatcher<FieldDescription> nonNullable(final ElementMatcher<FieldDescription> matcher) {
        return matcher;
    }
    
    public void close() {
    }
    
    public MethodAttributeAppender make(final TypeDescription typeDescription) {
        return this;
    }
    
    public void apply(final MethodVisitor methodVisitor, final MethodDescription methodDescription, final AnnotationValueFilter annotationValueFilter) {
        if (this.annotationType != null) {
            final AnnotationVisitor annotationVisitor = methodVisitor.visitParameterAnnotation(0, "L" + this.annotationType.replace('.', '/') + ";", true);
            if (annotationVisitor != null) {
                annotationVisitor.visitEnd();
            }
        }
    }
    
    static {
        final MethodList<MethodDescription.InDefinedShape> enhanceMethods = TypeDescription.ForLoadedType.of(Enhance.class).getDeclaredMethods();
        ENHANCE_INVOKE_SUPER = (MethodDescription.InDefinedShape)enhanceMethods.filter(ElementMatchers.named("invokeSuper")).getOnly();
        ENHANCE_SIMPLE_COMPARISON_FIRST = (MethodDescription.InDefinedShape)enhanceMethods.filter(ElementMatchers.named("simpleComparisonsFirst")).getOnly();
        ENHANCE_INCLUDE_SYNTHETIC_FIELDS = (MethodDescription.InDefinedShape)enhanceMethods.filter(ElementMatchers.named("includeSyntheticFields")).getOnly();
        ENHANCE_PERMIT_SUBCLASS_EQUALITY = (MethodDescription.InDefinedShape)enhanceMethods.filter(ElementMatchers.named("permitSubclassEquality")).getOnly();
        ENHANCE_USE_TYPE_HASH_CONSTANT = (MethodDescription.InDefinedShape)enhanceMethods.filter(ElementMatchers.named("useTypeHashConstant")).getOnly();
        VALUE_HANDLING_VALUE = (MethodDescription.InDefinedShape)TypeDescription.ForLoadedType.of(ValueHandling.class).getDeclaredMethods().filter(ElementMatchers.named("value")).getOnly();
        SORTED_VALUE = (MethodDescription.InDefinedShape)TypeDescription.ForLoadedType.of(Sorted.class).getDeclaredMethods().filter(ElementMatchers.named("value")).getOnly();
    }
    
    @Override
    public boolean equals(@MaybeNull final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null) {
            return false;
        }
        if (this.getClass() != o.getClass()) {
            return false;
        }
        final String annotationType = this.annotationType;
        final String annotationType2 = ((HashCodeAndEqualsPlugin)o).annotationType;
        final String s2;
        final String s = s2 = annotationType;
        if (annotationType2 != null) {
            if (s2 != null) {
                if (!s.equals(annotationType2)) {
                    return false;
                }
                return true;
            }
        }
        else if (s2 == null) {
            return true;
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        final int n = this.getClass().hashCode() * 31;
        final String annotationType = this.annotationType;
        if (annotationType != null) {
            final int n2 = n + annotationType.hashCode();
        }
        return n;
    }
    
    @Enhance
    public static class WithNonNullableFields extends HashCodeAndEqualsPlugin
    {
        public WithNonNullableFields() {
            this(null);
        }
        
        public WithNonNullableFields(@MaybeNull final String annotationType) {
            super(annotationType);
        }
        
        @Override
        protected ElementMatcher<FieldDescription> nonNullable(final ElementMatcher<FieldDescription> matcher) {
            return (ElementMatcher<FieldDescription>)ElementMatchers.not((ElementMatcher<? super Object>)matcher);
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
    
    protected enum AnnotationOrderComparator implements Comparator<FieldDescription.InDefinedShape>
    {
        INSTANCE;
        
        public int compare(final FieldDescription.InDefinedShape left, final FieldDescription.InDefinedShape right) {
            final AnnotationDescription.Loadable<Sorted> leftAnnotation = left.getDeclaredAnnotations().ofType(Sorted.class);
            final AnnotationDescription.Loadable<Sorted> rightAnnotation = right.getDeclaredAnnotations().ofType(Sorted.class);
            final int leftValue = (leftAnnotation == null) ? 0 : leftAnnotation.getValue(HashCodeAndEqualsPlugin.SORTED_VALUE).resolve((Class<? extends Integer>)Integer.class);
            final int rightValue = (rightAnnotation == null) ? 0 : rightAnnotation.getValue(HashCodeAndEqualsPlugin.SORTED_VALUE).resolve((Class<? extends Integer>)Integer.class);
            if (leftValue > rightValue) {
                return -1;
            }
            if (leftValue < rightValue) {
                return 1;
            }
            return 0;
        }
    }
    
    @Enhance
    protected static class ValueMatcher extends ElementMatcher.Junction.ForNonNullValues<FieldDescription>
    {
        private final ValueHandling.Sort sort;
        
        protected ValueMatcher(final ValueHandling.Sort sort) {
            this.sort = sort;
        }
        
        @Override
        protected boolean doMatch(final FieldDescription target) {
            final AnnotationDescription.Loadable<ValueHandling> annotation = target.getDeclaredAnnotations().ofType(ValueHandling.class);
            return annotation != null && annotation.getValue(HashCodeAndEqualsPlugin.VALUE_HANDLING_VALUE).load(ValueHandling.class.getClassLoader()).resolve((Class<?>)ValueHandling.Sort.class) == this.sort;
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.sort.equals(((ValueMatcher)o).sort)));
        }
        
        @Override
        public int hashCode() {
            return super.hashCode() * 31 + this.sort.hashCode();
        }
    }
    
    @Documented
    @Target({ ElementType.TYPE })
    @Retention(RetentionPolicy.RUNTIME)
    public @interface Enhance {
        InvokeSuper invokeSuper() default InvokeSuper.IF_DECLARED;
        
        boolean simpleComparisonsFirst() default true;
        
        boolean includeSyntheticFields() default false;
        
        boolean permitSubclassEquality() default false;
        
        boolean useTypeHashConstant() default true;
        
        public enum InvokeSuper
        {
            IF_DECLARED {
                @Override
                protected HashCodeMethod hashCodeMethod(final TypeDescription instrumentedType, final boolean typeHash, final boolean subclassEquality) {
                    for (TypeDefinition typeDefinition = instrumentedType.getSuperClass(); typeDefinition != null && !typeDefinition.represents(Object.class); typeDefinition = typeDefinition.getSuperClass()) {
                        if (typeDefinition.asErasure().getDeclaredAnnotations().isAnnotationPresent(Enhance.class)) {
                            return HashCodeMethod.usingSuperClassOffset();
                        }
                        final MethodList<?> hashCode = typeDefinition.getDeclaredMethods().filter((ElementMatcher<? super Object>)ElementMatchers.isHashCode());
                        if (!hashCode.isEmpty()) {
                            return hashCode.getOnly().isAbstract() ? (typeHash ? HashCodeMethod.usingTypeHashOffset(!subclassEquality) : HashCodeMethod.usingDefaultOffset()) : HashCodeMethod.usingSuperClassOffset();
                        }
                    }
                    return typeHash ? HashCodeMethod.usingTypeHashOffset(!subclassEquality) : HashCodeMethod.usingDefaultOffset();
                }
                
                @Override
                protected EqualsMethod equalsMethod(final TypeDescription instrumentedType) {
                    for (TypeDefinition typeDefinition = instrumentedType.getSuperClass(); typeDefinition != null && !typeDefinition.represents(Object.class); typeDefinition = typeDefinition.getSuperClass()) {
                        if (typeDefinition.asErasure().getDeclaredAnnotations().isAnnotationPresent(Enhance.class)) {
                            return EqualsMethod.requiringSuperClassEquality();
                        }
                        final MethodList<?> hashCode = typeDefinition.getDeclaredMethods().filter((ElementMatcher<? super Object>)ElementMatchers.isHashCode());
                        if (!hashCode.isEmpty()) {
                            return hashCode.getOnly().isAbstract() ? EqualsMethod.isolated() : EqualsMethod.requiringSuperClassEquality();
                        }
                    }
                    return EqualsMethod.isolated();
                }
            }, 
            IF_ANNOTATED {
                @Override
                protected HashCodeMethod hashCodeMethod(final TypeDescription instrumentedType, final boolean typeHash, final boolean subclassEquality) {
                    final TypeDefinition superClass = instrumentedType.getSuperClass();
                    return (superClass != null && superClass.asErasure().getDeclaredAnnotations().isAnnotationPresent(Enhance.class)) ? HashCodeMethod.usingSuperClassOffset() : (typeHash ? HashCodeMethod.usingTypeHashOffset(!subclassEquality) : HashCodeMethod.usingDefaultOffset());
                }
                
                @Override
                protected EqualsMethod equalsMethod(final TypeDescription instrumentedType) {
                    final TypeDefinition superClass = instrumentedType.getSuperClass();
                    return (superClass != null && superClass.asErasure().getDeclaredAnnotations().isAnnotationPresent(Enhance.class)) ? EqualsMethod.requiringSuperClassEquality() : EqualsMethod.isolated();
                }
            }, 
            ALWAYS {
                @Override
                protected HashCodeMethod hashCodeMethod(final TypeDescription instrumentedType, final boolean typeHash, final boolean subclassEquality) {
                    return HashCodeMethod.usingSuperClassOffset();
                }
                
                @Override
                protected EqualsMethod equalsMethod(final TypeDescription instrumentedType) {
                    return EqualsMethod.requiringSuperClassEquality();
                }
            }, 
            NEVER {
                @Override
                protected HashCodeMethod hashCodeMethod(final TypeDescription instrumentedType, final boolean typeHash, final boolean subclassEquality) {
                    return typeHash ? HashCodeMethod.usingTypeHashOffset(!subclassEquality) : HashCodeMethod.usingDefaultOffset();
                }
                
                @Override
                protected EqualsMethod equalsMethod(final TypeDescription instrumentedType) {
                    return EqualsMethod.isolated();
                }
            };
            
            protected abstract HashCodeMethod hashCodeMethod(final TypeDescription p0, final boolean p1, final boolean p2);
            
            protected abstract EqualsMethod equalsMethod(final TypeDescription p0);
        }
    }
    
    @Documented
    @Target({ ElementType.FIELD })
    @Retention(RetentionPolicy.RUNTIME)
    public @interface ValueHandling {
        Sort value();
        
        public enum Sort
        {
            IGNORE, 
            REVERSE_NULLABILITY;
        }
    }
    
    @Documented
    @Target({ ElementType.FIELD })
    @Retention(RetentionPolicy.RUNTIME)
    public @interface Identity {
    }
    
    @Documented
    @Target({ ElementType.FIELD })
    @Retention(RetentionPolicy.RUNTIME)
    public @interface Sorted {
        public static final int DEFAULT = 0;
        
        int value();
    }
}
