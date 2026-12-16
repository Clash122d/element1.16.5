// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal;

import java.util.Comparator;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMemberSignature;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0005\u0006\u0007\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H&\u0082\u0001\u0005\u000b\f\r\u000e\u000f¨\u0006\u0010" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/JvmFunctionSignature;", "", "<init>", "()V", "asString", "", "KotlinFunction", "KotlinConstructor", "JavaMethod", "JavaConstructor", "FakeJavaAnnotationConstructor", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/JvmFunctionSignature$FakeJavaAnnotationConstructor;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/JvmFunctionSignature$JavaConstructor;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/JvmFunctionSignature$JavaMethod;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/JvmFunctionSignature$KotlinConstructor;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/JvmFunctionSignature$KotlinFunction;", "xyz.jpenilla.announcerplus.lib.kotlin-reflection" })
public abstract class JvmFunctionSignature
{
    private JvmFunctionSignature() {
    }
    
    @NotNull
    public abstract String asString();
    
    @Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u000f\u001a\u00020\tH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\f¨\u0006\u0010" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/JvmFunctionSignature$KotlinFunction;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/JvmFunctionSignature;", "signature", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmMemberSignature$Method;", "<init>", "(Lorg/jetbrains/kotlin/metadata/jvm/deserialization/JvmMemberSignature$Method;)V", "getSignature", "()Lorg/jetbrains/kotlin/metadata/jvm/deserialization/JvmMemberSignature$Method;", "_signature", "", "methodName", "getMethodName", "()Ljava/lang/String;", "methodDesc", "getMethodDesc", "asString", "xyz.jpenilla.announcerplus.lib.kotlin-reflection" })
    public static final class KotlinFunction extends JvmFunctionSignature
    {
        @NotNull
        private final JvmMemberSignature.Method signature;
        @NotNull
        private final String _signature;
        
        public KotlinFunction(@NotNull final JvmMemberSignature.Method signature) {
            Intrinsics.checkNotNullParameter(signature, "signature");
            super(null);
            this.signature = signature;
            this._signature = this.signature.asString();
        }
        
        @NotNull
        public final String getMethodName() {
            return this.signature.getName();
        }
        
        @NotNull
        public final String getMethodDesc() {
            return this.signature.getDesc();
        }
        
        @NotNull
        @Override
        public String asString() {
            return this._signature;
        }
    }
    
    @Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\r\u001a\u00020\tH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/JvmFunctionSignature$KotlinConstructor;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/JvmFunctionSignature;", "signature", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmMemberSignature$Method;", "<init>", "(Lorg/jetbrains/kotlin/metadata/jvm/deserialization/JvmMemberSignature$Method;)V", "getSignature", "()Lorg/jetbrains/kotlin/metadata/jvm/deserialization/JvmMemberSignature$Method;", "_signature", "", "constructorDesc", "getConstructorDesc", "()Ljava/lang/String;", "asString", "xyz.jpenilla.announcerplus.lib.kotlin-reflection" })
    public static final class KotlinConstructor extends JvmFunctionSignature
    {
        @NotNull
        private final JvmMemberSignature.Method signature;
        @NotNull
        private final String _signature;
        
        public KotlinConstructor(@NotNull final JvmMemberSignature.Method signature) {
            Intrinsics.checkNotNullParameter(signature, "signature");
            super(null);
            this.signature = signature;
            this._signature = this.signature.asString();
        }
        
        @NotNull
        public final String getConstructorDesc() {
            return this.signature.getDesc();
        }
        
        @NotNull
        @Override
        public String asString() {
            return this._signature;
        }
    }
    
    @Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/JvmFunctionSignature$JavaMethod;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/JvmFunctionSignature;", "method", "Ljava/lang/reflect/Method;", "<init>", "(Ljava/lang/reflect/Method;)V", "getMethod", "()Ljava/lang/reflect/Method;", "asString", "", "xyz.jpenilla.announcerplus.lib.kotlin-reflection" })
    public static final class JavaMethod extends JvmFunctionSignature
    {
        @NotNull
        private final Method method;
        
        public JavaMethod(@NotNull final Method method) {
            Intrinsics.checkNotNullParameter(method, "method");
            super(null);
            this.method = method;
        }
        
        @NotNull
        public final Method getMethod() {
            return this.method;
        }
        
        @NotNull
        @Override
        public String asString() {
            return RuntimeTypeMapperKt.access$getSignature(this.method);
        }
    }
    
    @Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016R\u0015\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/JvmFunctionSignature$JavaConstructor;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/JvmFunctionSignature;", "constructor", "Ljava/lang/reflect/Constructor;", "<init>", "(Ljava/lang/reflect/Constructor;)V", "getConstructor", "()Ljava/lang/reflect/Constructor;", "asString", "", "xyz.jpenilla.announcerplus.lib.kotlin-reflection" })
    public static final class JavaConstructor extends JvmFunctionSignature
    {
        @NotNull
        private final Constructor<?> constructor;
        
        public JavaConstructor(@NotNull final Constructor<?> constructor) {
            Intrinsics.checkNotNullParameter(constructor, "constructor");
            super(null);
            this.constructor = constructor;
        }
        
        @NotNull
        public final Constructor<?> getConstructor() {
            return this.constructor;
        }
        
        @NotNull
        @Override
        public String asString() {
            final Class<?>[] parameterTypes = this.constructor.getParameterTypes();
            Intrinsics.checkNotNullExpressionValue(parameterTypes, "getParameterTypes(...)");
            return ArraysKt___ArraysKt.joinToString$default(parameterTypes, "", "<init>(", ")V", 0, null, JvmFunctionSignature$JavaConstructor$$Lambda$0.INSTANCE, 24, null);
        }
        
        private static final CharSequence asString$lambda$0(final Class it) {
            Intrinsics.checkNotNull(it);
            return ReflectClassUtilKt.getDesc(it);
        }
    }
    
    @Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u000e\u001a\u00020\u000fH\u0016R\u0015\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001f\u0010\b\u001a\u0010\u0012\f\u0012\n \u000b*\u0004\u0018\u00010\n0\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0010" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/JvmFunctionSignature$FakeJavaAnnotationConstructor;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/JvmFunctionSignature;", "jClass", "Ljava/lang/Class;", "<init>", "(Ljava/lang/Class;)V", "getJClass", "()Ljava/lang/Class;", "methods", "", "Ljava/lang/reflect/Method;", "xyz.jpenilla.announcerplus.lib.kotlin.jvm.PlatformType", "getMethods", "()Ljava/util/List;", "asString", "", "xyz.jpenilla.announcerplus.lib.kotlin-reflection" })
    @SourceDebugExtension({ "SMAP\nRuntimeTypeMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RuntimeTypeMapper.kt\nkotlin/reflect/jvm/internal/JvmFunctionSignature$FakeJavaAnnotationConstructor\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,302:1\n6479#2:303\n*S KotlinDebug\n*F\n+ 1 RuntimeTypeMapper.kt\nkotlin/reflect/jvm/internal/JvmFunctionSignature$FakeJavaAnnotationConstructor\n*L\n88#1:303\n*E\n" })
    public static final class FakeJavaAnnotationConstructor extends JvmFunctionSignature
    {
        @NotNull
        private final Class<?> jClass;
        @NotNull
        private final List<Method> methods;
        
        public FakeJavaAnnotationConstructor(@NotNull final Class<?> jClass) {
            Intrinsics.checkNotNullParameter(jClass, "jClass");
            super(null);
            this.jClass = jClass;
            final Method[] declaredMethods = this.jClass.getDeclaredMethods();
            Intrinsics.checkNotNullExpressionValue(declaredMethods, "getDeclaredMethods(...)");
            final Object[] $this$sortedBy$iv = declaredMethods;
            final int $i$f$sortedBy = 0;
            this.methods = ArraysKt___ArraysKt.sortedWith($this$sortedBy$iv, new Comparator<Object>() {
                @Override
                public final int compare(final T a, final T b) {
                    // 
                    // This method could not be decompiled.
                    // 
                    // Original Bytecode:
                    // 
                    //     1: checkcast       Ljava/lang/reflect/Method;
                    //     4: astore_3        /* it */
                    //     5: iconst_0       
                    //     6: istore          $i$a$-sortedBy-JvmFunctionSignature$FakeJavaAnnotationConstructor$methods$1
                    //     8: aload_3         /* it */
                    //     9: invokevirtual   java/lang/reflect/Method.getName:()Ljava/lang/String;
                    //    12: checkcast       Ljava/lang/Comparable;
                    //    15: aload_2         /* b */
                    //    16: checkcast       Ljava/lang/reflect/Method;
                    //    19: astore_3       
                    //    20: astore          5
                    //    22: iconst_0       
                    //    23: istore          $i$a$-sortedBy-JvmFunctionSignature$FakeJavaAnnotationConstructor$methods$1
                    //    25: aload_3         /* it */
                    //    26: invokevirtual   java/lang/reflect/Method.getName:()Ljava/lang/String;
                    //    29: aload           5
                    //    31: swap           
                    //    32: checkcast       Ljava/lang/Comparable;
                    //    35: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/comparisons/ComparisonsKt.compareValues:(Ljava/lang/Comparable;Ljava/lang/Comparable;)I
                    //    38: ireturn        
                    //    Signature:
                    //  (TT;TT;)I
                    // 
                    // The error that occurred was:
                    // 
                    // java.lang.NullPointerException
                    // 
                    throw new IllegalStateException("An error occurred while decompiling this method.");
                }
            });
        }
        
        @NotNull
        public final List<Method> getMethods() {
            return this.methods;
        }
        
        @NotNull
        @Override
        public String asString() {
            return CollectionsKt___CollectionsKt.joinToString$default(this.methods, "", "<init>(", ")V", 0, null, JvmFunctionSignature$FakeJavaAnnotationConstructor$$Lambda$0.INSTANCE, 24, null);
        }
        
        private static final CharSequence asString$lambda$1(final Method it) {
            final Class<?> returnType = it.getReturnType();
            Intrinsics.checkNotNullExpressionValue(returnType, "getReturnType(...)");
            return ReflectClassUtilKt.getDesc(returnType);
        }
    }
}
