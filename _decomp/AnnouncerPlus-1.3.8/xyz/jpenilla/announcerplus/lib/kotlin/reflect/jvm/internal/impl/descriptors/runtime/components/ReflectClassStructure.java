// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.runtime.components;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.jvm.JavaToKotlinClassMap;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.constants.ClassLiteralValue;
import java.lang.reflect.Field;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.SpecialNames;
import java.lang.reflect.Constructor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.ClassId;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmClassMappingKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.lang.annotation.Annotation;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.ArrayIteratorKt;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass;
import org.jetbrains.annotations.NotNull;

final class ReflectClassStructure
{
    @NotNull
    public static final ReflectClassStructure INSTANCE;
    
    private ReflectClassStructure() {
    }
    
    public final void loadClassAnnotations(@NotNull final Class<?> klass, @NotNull final KotlinJvmBinaryClass.AnnotationVisitor visitor) {
        Intrinsics.checkNotNullParameter(klass, "klass");
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        final Iterator<Annotation> iterator = ArrayIteratorKt.iterator(klass.getDeclaredAnnotations());
        while (iterator.hasNext()) {
            final Annotation annotation = iterator.next();
            Intrinsics.checkNotNull(annotation);
            this.processAnnotation(visitor, annotation);
        }
        visitor.visitEnd();
    }
    
    public final void visitMembers(@NotNull final Class<?> klass, @NotNull final KotlinJvmBinaryClass.MemberVisitor memberVisitor) {
        Intrinsics.checkNotNullParameter(klass, "klass");
        Intrinsics.checkNotNullParameter(memberVisitor, "memberVisitor");
        this.loadMethodAnnotations(klass, memberVisitor);
        this.loadConstructorAnnotations(klass, memberVisitor);
        this.loadFieldAnnotations(klass, memberVisitor);
    }
    
    private final void loadMethodAnnotations(final Class<?> klass, final KotlinJvmBinaryClass.MemberVisitor memberVisitor) {
        final Iterator<Method> iterator = ArrayIteratorKt.iterator(klass.getDeclaredMethods());
        while (iterator.hasNext()) {
            final Method method = iterator.next();
            final Name identifier = Name.identifier(method.getName());
            Intrinsics.checkNotNullExpressionValue(identifier, "identifier(...)");
            final SignatureSerializer instance = SignatureSerializer.INSTANCE;
            Intrinsics.checkNotNull(method);
            final KotlinJvmBinaryClass.MethodAnnotationVisitor visitMethod = memberVisitor.visitMethod(identifier, instance.methodDesc(method));
            if (visitMethod == null) {
                continue;
            }
            final KotlinJvmBinaryClass.MethodAnnotationVisitor visitor = visitMethod;
            final Iterator<Annotation> iterator2 = ArrayIteratorKt.iterator(method.getDeclaredAnnotations());
            while (iterator2.hasNext()) {
                final Annotation annotation = iterator2.next();
                final KotlinJvmBinaryClass.AnnotationVisitor visitor2 = visitor;
                Intrinsics.checkNotNull(annotation);
                this.processAnnotation(visitor2, annotation);
            }
            final Annotation[][] parameterAnnotations = method.getParameterAnnotations();
            Intrinsics.checkNotNullExpressionValue(parameterAnnotations, "getParameterAnnotations(...)");
            final Annotation[][] array = parameterAnnotations;
            for (int i = 0; i < array.length; ++i) {
                final int parameterIndex = i;
                final Annotation[] annotations = array[i];
                final Iterator<Annotation> iterator3 = ArrayIteratorKt.iterator(annotations);
                while (iterator3.hasNext()) {
                    final Annotation annotation2 = iterator3.next();
                    final Class annotationType = JvmClassMappingKt.getJavaClass(JvmClassMappingKt.getAnnotationClass(annotation2));
                    final KotlinJvmBinaryClass.MethodAnnotationVisitor methodAnnotationVisitor = visitor;
                    final int n = parameterIndex;
                    final ClassId classId = ReflectClassUtilKt.getClassId(annotationType);
                    Intrinsics.checkNotNull(annotation2);
                    final KotlinJvmBinaryClass.AnnotationArgumentVisitor visitParameterAnnotation = methodAnnotationVisitor.visitParameterAnnotation(n, classId, new ReflectAnnotationSource(annotation2));
                    if (visitParameterAnnotation != null) {
                        final KotlinJvmBinaryClass.AnnotationArgumentVisitor it = visitParameterAnnotation;
                        final int n2 = 0;
                        ReflectClassStructure.INSTANCE.processAnnotationArguments(it, annotation2, annotationType);
                    }
                }
            }
            visitor.visitEnd();
        }
    }
    
    private final void loadConstructorAnnotations(final Class<?> klass, final KotlinJvmBinaryClass.MemberVisitor memberVisitor) {
        final Iterator<Constructor> iterator = ArrayIteratorKt.iterator(klass.getDeclaredConstructors());
        while (iterator.hasNext()) {
            final Constructor constructor = iterator.next();
            final Name init = SpecialNames.INIT;
            final SignatureSerializer instance = SignatureSerializer.INSTANCE;
            Intrinsics.checkNotNull(constructor);
            final KotlinJvmBinaryClass.MethodAnnotationVisitor visitMethod = memberVisitor.visitMethod(init, instance.constructorDesc(constructor));
            if (visitMethod == null) {
                continue;
            }
            final KotlinJvmBinaryClass.MethodAnnotationVisitor visitor = visitMethod;
            final Iterator<Annotation> iterator2 = ArrayIteratorKt.iterator(constructor.getDeclaredAnnotations());
            while (iterator2.hasNext()) {
                final Annotation annotation = iterator2.next();
                final KotlinJvmBinaryClass.AnnotationVisitor visitor2 = visitor;
                Intrinsics.checkNotNull(annotation);
                this.processAnnotation(visitor2, annotation);
            }
            final Annotation[][] parameterAnnotations = constructor.getParameterAnnotations();
            Intrinsics.checkNotNull(parameterAnnotations);
            if (parameterAnnotations.length != 0) {
                final int shift = constructor.getParameterTypes().length - parameterAnnotations.length;
                final Annotation[][] array = parameterAnnotations;
                for (int i = 0; i < array.length; ++i) {
                    final int parameterIndex = i;
                    final Annotation[] annotations = array[i];
                    final Iterator<Annotation> iterator3 = ArrayIteratorKt.iterator(annotations);
                    while (iterator3.hasNext()) {
                        final Annotation annotation2 = iterator3.next();
                        final Class annotationType = JvmClassMappingKt.getJavaClass(JvmClassMappingKt.getAnnotationClass(annotation2));
                        final KotlinJvmBinaryClass.MethodAnnotationVisitor methodAnnotationVisitor = visitor;
                        final int n = parameterIndex + shift;
                        final ClassId classId = ReflectClassUtilKt.getClassId(annotationType);
                        Intrinsics.checkNotNull(annotation2);
                        final KotlinJvmBinaryClass.AnnotationArgumentVisitor visitParameterAnnotation = methodAnnotationVisitor.visitParameterAnnotation(n, classId, new ReflectAnnotationSource(annotation2));
                        if (visitParameterAnnotation != null) {
                            final KotlinJvmBinaryClass.AnnotationArgumentVisitor it = visitParameterAnnotation;
                            final int n2 = 0;
                            ReflectClassStructure.INSTANCE.processAnnotationArguments(it, annotation2, annotationType);
                        }
                    }
                }
            }
            visitor.visitEnd();
        }
    }
    
    private final void loadFieldAnnotations(final Class<?> klass, final KotlinJvmBinaryClass.MemberVisitor memberVisitor) {
        final Iterator<Field> iterator = ArrayIteratorKt.iterator(klass.getDeclaredFields());
        while (iterator.hasNext()) {
            final Field field = iterator.next();
            final Name identifier = Name.identifier(field.getName());
            Intrinsics.checkNotNullExpressionValue(identifier, "identifier(...)");
            final SignatureSerializer instance = SignatureSerializer.INSTANCE;
            Intrinsics.checkNotNull(field);
            final KotlinJvmBinaryClass.AnnotationVisitor visitField = memberVisitor.visitField(identifier, instance.fieldDesc(field), null);
            if (visitField == null) {
                continue;
            }
            final KotlinJvmBinaryClass.AnnotationVisitor visitor = visitField;
            final Iterator<Annotation> iterator2 = ArrayIteratorKt.iterator(field.getDeclaredAnnotations());
            while (iterator2.hasNext()) {
                final Annotation annotation = iterator2.next();
                final KotlinJvmBinaryClass.AnnotationVisitor visitor2 = visitor;
                Intrinsics.checkNotNull(annotation);
                this.processAnnotation(visitor2, annotation);
            }
            visitor.visitEnd();
        }
    }
    
    private final void processAnnotation(final KotlinJvmBinaryClass.AnnotationVisitor visitor, final Annotation annotation) {
        final Class annotationType = JvmClassMappingKt.getJavaClass(JvmClassMappingKt.getAnnotationClass(annotation));
        final KotlinJvmBinaryClass.AnnotationArgumentVisitor visitAnnotation = visitor.visitAnnotation(ReflectClassUtilKt.getClassId(annotationType), new ReflectAnnotationSource(annotation));
        if (visitAnnotation != null) {
            final KotlinJvmBinaryClass.AnnotationArgumentVisitor it = visitAnnotation;
            final int n = 0;
            ReflectClassStructure.INSTANCE.processAnnotationArguments(it, annotation, annotationType);
        }
    }
    
    private final void processAnnotationArguments(final KotlinJvmBinaryClass.AnnotationArgumentVisitor visitor, final Annotation annotation, final Class<?> annotationType) {
        final Iterator<Method> iterator = ArrayIteratorKt.iterator(annotationType.getDeclaredMethods());
        while (iterator.hasNext()) {
            final Method method = iterator.next();
            Object o;
            try {
                final Object invoke = method.invoke(annotation, new Object[0]);
                Intrinsics.checkNotNull(invoke);
                o = invoke;
            }
            catch (final IllegalAccessException e) {
                continue;
            }
            final Object value = o;
            final Name identifier = Name.identifier(method.getName());
            Intrinsics.checkNotNullExpressionValue(identifier, "identifier(...)");
            this.processAnnotationArgumentValue(visitor, identifier, value);
        }
        visitor.visitEnd();
    }
    
    private final ClassLiteralValue classLiteralValue(final Class<?> $this$classLiteralValue) {
        Class currentClass = $this$classLiteralValue;
        int dimensions = 0;
        while (currentClass.isArray()) {
            ++dimensions;
            currentClass = currentClass.getComponentType();
        }
        if (!currentClass.isPrimitive()) {
            final ClassId javaClassId = ReflectClassUtilKt.getClassId(currentClass);
            ClassId mapJavaToKotlin;
            if ((mapJavaToKotlin = JavaToKotlinClassMap.INSTANCE.mapJavaToKotlin(javaClassId.asSingleFqName())) == null) {
                mapJavaToKotlin = javaClassId;
            }
            final ClassId kotlinClassId = mapJavaToKotlin;
            return new ClassLiteralValue(kotlinClassId, dimensions);
        }
        if (Intrinsics.areEqual(currentClass, Void.TYPE)) {
            final ClassId.Companion companion = ClassId.Companion;
            final FqName safe = StandardNames.FqNames.unit.toSafe();
            Intrinsics.checkNotNullExpressionValue(safe, "toSafe(...)");
            return new ClassLiteralValue(companion.topLevel(safe), dimensions);
        }
        final PrimitiveType primitiveType2 = JvmPrimitiveType.get(currentClass.getName()).getPrimitiveType();
        Intrinsics.checkNotNullExpressionValue(primitiveType2, "getPrimitiveType(...)");
        final PrimitiveType primitiveType = primitiveType2;
        if (dimensions > 0) {
            return new ClassLiteralValue(ClassId.Companion.topLevel(primitiveType.getArrayTypeFqName()), dimensions - 1);
        }
        return new ClassLiteralValue(ClassId.Companion.topLevel(primitiveType.getTypeFqName()), dimensions);
    }
    
    private final void processAnnotationArgumentValue(final KotlinJvmBinaryClass.AnnotationArgumentVisitor visitor, final Name name, final Object value) {
        final Class clazz = value.getClass();
        if (Intrinsics.areEqual(clazz, Class.class)) {
            Intrinsics.checkNotNull(value, "null cannot be cast to non-null type java.lang.Class<*>");
            visitor.visitClassLiteral(name, this.classLiteralValue((Class<?>)value));
        }
        else if (ReflectKotlinClassKt.access$getTYPES_ELIGIBLE_FOR_SIMPLE_VISIT$p().contains(clazz)) {
            visitor.visit(name, value);
        }
        else if (ReflectClassUtilKt.isEnumClassOrSpecializedEnumEntryClass(clazz)) {
            final Class clazz2 = clazz.isEnum() ? clazz : clazz.getEnclosingClass();
            Intrinsics.checkNotNull(clazz2);
            final ClassId classId2;
            final ClassId classId = classId2 = ReflectClassUtilKt.getClassId(clazz2);
            Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.Enum<*>");
            final Name identifier = Name.identifier(((Enum)value).name());
            Intrinsics.checkNotNullExpressionValue(identifier, "identifier(...)");
            visitor.visitEnum(name, classId2, identifier);
        }
        else if (Annotation.class.isAssignableFrom(clazz)) {
            final Class[] interfaces = clazz.getInterfaces();
            Intrinsics.checkNotNullExpressionValue(interfaces, "getInterfaces(...)");
            final Class annotationClass = ArraysKt___ArraysKt.single(interfaces);
            Intrinsics.checkNotNull(annotationClass);
            final KotlinJvmBinaryClass.AnnotationArgumentVisitor visitAnnotation = visitor.visitAnnotation(name, ReflectClassUtilKt.getClassId(annotationClass));
            if (visitAnnotation == null) {
                return;
            }
            final KotlinJvmBinaryClass.AnnotationArgumentVisitor visitor2;
            final KotlinJvmBinaryClass.AnnotationArgumentVisitor v = visitor2 = visitAnnotation;
            Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.Annotation");
            this.processAnnotationArguments(visitor2, (Annotation)value, annotationClass);
        }
        else {
            if (!clazz.isArray()) {
                throw new UnsupportedOperationException("Unsupported annotation argument value (" + clazz + "): " + value);
            }
            final KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor visitArray = visitor.visitArray(name);
            if (visitArray == null) {
                return;
            }
            final KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor v2 = visitArray;
            final Class componentType = clazz.getComponentType();
            if (componentType.isEnum()) {
                Intrinsics.checkNotNull(componentType);
                final ClassId enumClassId = ReflectClassUtilKt.getClassId(componentType);
                Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.Array<*>");
                final Object[] array = (Object[])value;
                for (int i = 0; i < array.length; ++i) {
                    final Object element = array[i];
                    final KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor annotationArrayArgumentVisitor = v2;
                    final ClassId classId3 = enumClassId;
                    Intrinsics.checkNotNull(element, "null cannot be cast to non-null type kotlin.Enum<*>");
                    final Name identifier2 = Name.identifier(((Enum)element).name());
                    Intrinsics.checkNotNullExpressionValue(identifier2, "identifier(...)");
                    annotationArrayArgumentVisitor.visitEnum(classId3, identifier2);
                }
            }
            else if (Intrinsics.areEqual(componentType, Class.class)) {
                Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.Array<*>");
                final Object[] array2 = (Object[])value;
                for (int j = 0; j < array2.length; ++j) {
                    final Object element2 = array2[j];
                    final KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor annotationArrayArgumentVisitor2 = v2;
                    Intrinsics.checkNotNull(element2, "null cannot be cast to non-null type java.lang.Class<*>");
                    annotationArrayArgumentVisitor2.visitClassLiteral(this.classLiteralValue((Class<?>)element2));
                }
            }
            else if (Annotation.class.isAssignableFrom(componentType)) {
                Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.Array<*>");
                final Object[] array3 = (Object[])value;
                for (int k = 0; k < array3.length; ++k) {
                    final Object element2 = array3[k];
                    final KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor annotationArrayArgumentVisitor3 = v2;
                    Intrinsics.checkNotNull(componentType);
                    final KotlinJvmBinaryClass.AnnotationArgumentVisitor visitAnnotation2 = annotationArrayArgumentVisitor3.visitAnnotation(ReflectClassUtilKt.getClassId(componentType));
                    if (visitAnnotation2 != null) {
                        final KotlinJvmBinaryClass.AnnotationArgumentVisitor visitor3;
                        final KotlinJvmBinaryClass.AnnotationArgumentVisitor vv = visitor3 = visitAnnotation2;
                        Intrinsics.checkNotNull(element2, "null cannot be cast to non-null type kotlin.Annotation");
                        this.processAnnotationArguments(visitor3, (Annotation)element2, componentType);
                    }
                }
            }
            else {
                Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.Array<*>");
                final Object[] array4 = (Object[])value;
                for (int l = 0; l < array4.length; ++l) {
                    final Object element2 = array4[l];
                    v2.visit(element2);
                }
            }
            v2.visitEnd();
        }
    }
    
    static {
        INSTANCE = new ReflectClassStructure();
    }
}
