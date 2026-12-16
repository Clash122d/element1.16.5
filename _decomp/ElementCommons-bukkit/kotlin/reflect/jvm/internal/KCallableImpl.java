// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal;

import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import java.util.Comparator;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaCallableMemberDescriptor;
import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotated;
import java.lang.reflect.WildcardType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.Array;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.reflect.jvm.KTypesJvm;
import java.lang.reflect.Method;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.calls.ValueClassAwareCallerKt;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutionKt;
import java.util.Iterator;
import java.util.Arrays;
import kotlin.coroutines.Continuation;
import java.util.Map;
import kotlin.reflect.full.IllegalCallableAccessException;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.KVisibility;
import kotlin.reflect.KTypeParameter;
import kotlin.reflect.KType;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.calls.Caller;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.functions.Function0;
import kotlin.Lazy;
import kotlin.reflect.KParameter;
import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;
import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import kotlin.reflect.KCallable;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { "\u0000¦\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b \u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J%\u00108\u001a\u00028\u00002\u0016\u00109\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010;0:\"\u0004\u0018\u00010;H\u0016¢\u0006\u0002\u0010<J#\u0010=\u001a\u00028\u00002\u0014\u00109\u001a\u0010\u0012\u0004\u0012\u00020!\u0012\u0006\u0012\u0004\u0018\u00010;0>H\u0016¢\u0006\u0002\u0010?J\u0015\u0010A\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010;0:H\u0002¢\u0006\u0002\u0010BJ3\u0010C\u001a\u00028\u00002\u0014\u00109\u001a\u0010\u0012\u0004\u0012\u00020!\u0012\u0006\u0012\u0004\u0018\u00010;0>2\f\u0010D\u001a\b\u0012\u0002\b\u0003\u0018\u00010EH\u0000¢\u0006\u0004\bF\u0010GJ\u0010\u0010J\u001a\u00020K2\u0006\u0010L\u001a\u00020!H\u0002J#\u0010M\u001a\u00028\u00002\u0014\u00109\u001a\u0010\u0012\u0004\u0012\u00020!\u0012\u0006\u0012\u0004\u0018\u00010;0>H\u0002¢\u0006\u0002\u0010?J\u0010\u0010N\u001a\u00020;2\u0006\u0010O\u001a\u00020(H\u0002J\n\u0010P\u001a\u0004\u0018\u00010QH\u0002R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0016\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0018\u0010\u000e\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\rR\u0012\u0010\u0010\u001a\u00020\u0011X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0012\u0010\u0014\u001a\u00020\u0015X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0016R(\u0010\u0017\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u001a \u001b*\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00190\u00190\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR>\u0010\u001f\u001a2\u0012.\u0012,\u0012\u0004\u0012\u00020! \u001b*\u0016\u0012\u0004\u0012\u00020!\u0018\u00010 j\n\u0012\u0004\u0012\u00020!\u0018\u0001`\"0 j\b\u0012\u0004\u0012\u00020!`\"0\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020!0\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010\u001eR\u001c\u0010%\u001a\u0010\u0012\f\u0012\n \u001b*\u0004\u0018\u00010&0&0\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010'\u001a\u00020(8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*R(\u0010+\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020, \u001b*\n\u0012\u0004\u0012\u00020,\u0018\u00010\u00190\u00190\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00020.0\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b/\u0010\u001eR\u0016\u00100\u001a\u0004\u0018\u0001018VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b2\u00103R\u0014\u00104\u001a\u00020\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b4\u0010\u0016R\u0014\u00105\u001a\u00020\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b5\u0010\u0016R\u0014\u00106\u001a\u00020\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b6\u0010\u0016R\u0014\u00107\u001a\u00020\u00158DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b7\u0010\u0016R,\u0010@\u001a \u0012\u001c\u0012\u001a\u0012\u0006\u0012\u0004\u0018\u00010; \u001b*\f\u0012\u0006\u0012\u0004\u0018\u00010;\u0018\u00010:0:0\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00150IX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006R" }, d2 = { "Lkotlin/reflect/jvm/internal/KCallableImpl;", "R", "Lkotlin/reflect/KCallable;", "Lkotlin/reflect/jvm/internal/KTypeParameterOwnerImpl;", "<init>", "()V", "descriptor", "Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/CallableMemberDescriptor;", "caller", "Lkotlin/reflect/jvm/internal/calls/Caller;", "getCaller", "()Lkotlin/reflect/jvm/internal/calls/Caller;", "defaultCaller", "getDefaultCaller", "container", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "getContainer", "()Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "isBound", "", "()Z", "_annotations", "Lkotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;", "", "", "kotlin.jvm.PlatformType", "annotations", "getAnnotations", "()Ljava/util/List;", "_parameters", "Ljava/util/ArrayList;", "Lkotlin/reflect/KParameter;", "Lkotlin/collections/ArrayList;", "parameters", "getParameters", "_returnType", "Lkotlin/reflect/jvm/internal/KTypeImpl;", "returnType", "Lkotlin/reflect/KType;", "getReturnType", "()Lkotlin/reflect/KType;", "_typeParameters", "Lkotlin/reflect/jvm/internal/KTypeParameterImpl;", "typeParameters", "Lkotlin/reflect/KTypeParameter;", "getTypeParameters", "visibility", "Lkotlin/reflect/KVisibility;", "getVisibility", "()Lkotlin/reflect/KVisibility;", "isFinal", "isOpen", "isAbstract", "isAnnotationConstructor", "call", "args", "", "", "([Ljava/lang/Object;)Ljava/lang/Object;", "callBy", "", "(Ljava/util/Map;)Ljava/lang/Object;", "_absentArguments", "getAbsentArguments", "()[Ljava/lang/Object;", "callDefaultMethod", "continuationArgument", "Lkotlin/coroutines/Continuation;", "callDefaultMethod$kotlin_reflection", "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "parametersNeedMFVCFlattening", "Lkotlin/Lazy;", "getParameterTypeSize", "", "parameter", "callAnnotationConstructor", "defaultEmptyArray", "type", "extractContinuationArgument", "Ljava/lang/reflect/Type;", "kotlin-reflection" })
@SourceDebugExtension({ "SMAP\nKCallableImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KCallableImpl.kt\nkotlin/reflect/jvm/internal/KCallableImpl\n+ 2 util.kt\nkotlin/reflect/jvm/internal/UtilKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,276:1\n227#2,5:277\n227#2,5:282\n227#2,5:287\n227#2,5:292\n227#2,2:302\n229#2,3:308\n1#3:297\n1557#4:298\n1628#4,3:299\n1010#4,2:311\n1557#4:313\n1628#4,3:314\n1782#4,4:317\n1863#4,2:321\n1755#4,3:323\n37#5:304\n36#5,3:305\n*S KotlinDebug\n*F\n+ 1 KCallableImpl.kt\nkotlin/reflect/jvm/internal/KCallableImpl\n*L\n107#1:277,5\n158#1:282,5\n206#1:287,5\n214#1:292,5\n248#1:302,2\n248#1:308,3\n234#1:298\n234#1:299,3\n65#1:311,2\n85#1:313\n85#1:314,3\n124#1:317,4\n132#1:321,2\n220#1:323,3\n249#1:304\n249#1:305,3\n*E\n" })
public abstract class KCallableImpl<R> implements KCallable<R>, KTypeParameterOwnerImpl
{
    @NotNull
    private final ReflectProperties.LazySoftVal<List<Annotation>> _annotations;
    @NotNull
    private final ReflectProperties.LazySoftVal<ArrayList<KParameter>> _parameters;
    @NotNull
    private final ReflectProperties.LazySoftVal<KTypeImpl> _returnType;
    @NotNull
    private final ReflectProperties.LazySoftVal<List<KTypeParameterImpl>> _typeParameters;
    @NotNull
    private final ReflectProperties.LazySoftVal<Object[]> _absentArguments;
    @NotNull
    private final Lazy<Boolean> parametersNeedMFVCFlattening;
    
    public KCallableImpl() {
        final ReflectProperties.LazySoftVal<List<Annotation>> lazySoft = ReflectProperties.lazySoft((Function0<List<Annotation>>)new KCallableImpl$$Lambda$0(this));
        Intrinsics.checkNotNullExpressionValue(lazySoft, "lazySoft(...)");
        this._annotations = lazySoft;
        final ReflectProperties.LazySoftVal<ArrayList<KParameter>> lazySoft2 = ReflectProperties.lazySoft((Function0<ArrayList<KParameter>>)new KCallableImpl$$Lambda$1(this));
        Intrinsics.checkNotNullExpressionValue(lazySoft2, "lazySoft(...)");
        this._parameters = lazySoft2;
        final ReflectProperties.LazySoftVal<KTypeImpl> lazySoft3 = ReflectProperties.lazySoft((Function0<KTypeImpl>)new KCallableImpl$$Lambda$2(this));
        Intrinsics.checkNotNullExpressionValue(lazySoft3, "lazySoft(...)");
        this._returnType = lazySoft3;
        final ReflectProperties.LazySoftVal<List<KTypeParameterImpl>> lazySoft4 = ReflectProperties.lazySoft((Function0<List<KTypeParameterImpl>>)new KCallableImpl$$Lambda$3(this));
        Intrinsics.checkNotNullExpressionValue(lazySoft4, "lazySoft(...)");
        this._typeParameters = lazySoft4;
        final ReflectProperties.LazySoftVal<Object[]> lazySoft5 = ReflectProperties.lazySoft((Function0<Object[]>)new KCallableImpl$$Lambda$4(this));
        Intrinsics.checkNotNullExpressionValue(lazySoft5, "lazySoft(...)");
        this._absentArguments = lazySoft5;
        this.parametersNeedMFVCFlattening = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0<? extends Boolean>)new KCallableImpl$$Lambda$5(this));
    }
    
    @NotNull
    public abstract CallableMemberDescriptor getDescriptor();
    
    @NotNull
    public abstract Caller<?> getCaller();
    
    @Nullable
    public abstract Caller<?> getDefaultCaller();
    
    @NotNull
    public abstract KDeclarationContainerImpl getContainer();
    
    public abstract boolean isBound();
    
    @NotNull
    @Override
    public List<Annotation> getAnnotations() {
        final List<Annotation> invoke = this._annotations.invoke();
        Intrinsics.checkNotNullExpressionValue(invoke, "invoke(...)");
        return invoke;
    }
    
    @NotNull
    @Override
    public List<KParameter> getParameters() {
        final ArrayList<KParameter> invoke = this._parameters.invoke();
        Intrinsics.checkNotNullExpressionValue(invoke, "invoke(...)");
        return invoke;
    }
    
    @NotNull
    @Override
    public KType getReturnType() {
        final KTypeImpl invoke = this._returnType.invoke();
        Intrinsics.checkNotNullExpressionValue(invoke, "invoke(...)");
        return invoke;
    }
    
    @NotNull
    @Override
    public List<KTypeParameter> getTypeParameters() {
        final List<KTypeParameterImpl> invoke = this._typeParameters.invoke();
        Intrinsics.checkNotNullExpressionValue(invoke, "invoke(...)");
        return (List<KTypeParameter>)invoke;
    }
    
    @Nullable
    @Override
    public KVisibility getVisibility() {
        final DescriptorVisibility visibility = this.getDescriptor().getVisibility();
        Intrinsics.checkNotNullExpressionValue(visibility, "getVisibility(...)");
        return UtilKt.toKVisibility(visibility);
    }
    
    @Override
    public boolean isFinal() {
        return this.getDescriptor().getModality() == Modality.FINAL;
    }
    
    @Override
    public boolean isOpen() {
        return this.getDescriptor().getModality() == Modality.OPEN;
    }
    
    @Override
    public boolean isAbstract() {
        return this.getDescriptor().getModality() == Modality.ABSTRACT;
    }
    
    protected final boolean isAnnotationConstructor() {
        return Intrinsics.areEqual(this.getName(), "<init>") && this.getContainer().getJClass().isAnnotation();
    }
    
    @Override
    public R call(@NotNull final Object... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        final int $i$f$reflectionCall = 0;
        try {
            final int n = 0;
            return (R)this.getCaller().call(args);
        }
        catch (final IllegalAccessException e$iv) {
            throw new IllegalCallableAccessException(e$iv);
        }
    }
    
    @Override
    public R callBy(@NotNull final Map<KParameter, ?> args) {
        Intrinsics.checkNotNullParameter(args, "args");
        return this.isAnnotationConstructor() ? this.callAnnotationConstructor(args) : this.callDefaultMethod$kotlin_reflection(args, null);
    }
    
    private final Object[] getAbsentArguments() {
        return this._absentArguments.invoke().clone();
    }
    
    public final R callDefaultMethod$kotlin_reflection(@NotNull final Map<KParameter, ?> args, @Nullable final Continuation<?> continuationArgument) {
        Intrinsics.checkNotNullParameter(args, "args");
        final List parameters = this.getParameters();
        if (parameters.isEmpty()) {
            final int $i$f$reflectionCall = 0;
            Object call;
            try {
                final int n = 0;
                call = this.getCaller().call(this.isSuspend() ? new Continuation[] { continuationArgument } : new Continuation[0]);
            }
            catch (final IllegalAccessException e$iv) {
                throw new IllegalCallableAccessException(e$iv);
            }
            return (R)call;
        }
        final int parameterSize = parameters.size() + (this.isSuspend() ? 1 : 0);
        final Object[] $this$callDefaultMethod_u24lambda_u2416 = this.getAbsentArguments();
        final int n2 = 0;
        if (this.isSuspend()) {
            $this$callDefaultMethod_u24lambda_u2416[parameters.size()] = continuationArgument;
        }
        final Object[] arguments = $this$callDefaultMethod_u24lambda_u2416;
        int valueParameterIndex = 0;
        boolean anyOptional = false;
        final boolean hasMfvcParameters = this.parametersNeedMFVCFlattening.getValue();
        for (final KParameter parameter : parameters) {
            final int parameterTypeSize = hasMfvcParameters ? this.getParameterTypeSize(parameter) : 1;
            if (args.containsKey(parameter)) {
                arguments[parameter.getIndex()] = args.get(parameter);
            }
            else if (parameter.isOptional()) {
                if (hasMfvcParameters) {
                    for (int valueSubParameterIndex = valueParameterIndex; valueSubParameterIndex < valueParameterIndex + parameterTypeSize; ++valueSubParameterIndex) {
                        final int maskIndex = parameterSize + valueSubParameterIndex / 32;
                        final Object[] array = arguments;
                        final int n3 = maskIndex;
                        final Object object = arguments[maskIndex];
                        Intrinsics.checkNotNull(object, "null cannot be cast to non-null type kotlin.Int");
                        array[n3] = ((int)object | 1 << valueSubParameterIndex % 32);
                    }
                }
                else {
                    final int maskIndex2 = parameterSize + valueParameterIndex / 32;
                    final Object[] array2 = arguments;
                    final int n4 = maskIndex2;
                    final Object object2 = arguments[maskIndex2];
                    Intrinsics.checkNotNull(object2, "null cannot be cast to non-null type kotlin.Int");
                    array2[n4] = ((int)object2 | 1 << valueParameterIndex % 32);
                }
                anyOptional = true;
            }
            else if (!parameter.isVararg()) {
                throw new IllegalArgumentException("No argument provided for a required parameter: " + parameter);
            }
            if (parameter.getKind() == KParameter.Kind.VALUE) {
                valueParameterIndex += parameterTypeSize;
            }
        }
        if (!anyOptional) {
            final int $i$f$reflectionCall2 = 0;
            Object call2;
            try {
                final int n5 = 0;
                final Caller<?> caller2 = this.getCaller();
                final Object[] copy = Arrays.copyOf(arguments, parameterSize);
                Intrinsics.checkNotNullExpressionValue(copy, "copyOf(...)");
                call2 = caller2.call(copy);
            }
            catch (final IllegalAccessException e$iv2) {
                throw new IllegalCallableAccessException(e$iv2);
            }
            return (R)call2;
        }
        final Caller<?> defaultCaller = this.getDefaultCaller();
        if (defaultCaller == null) {
            throw new KotlinReflectionInternalError("This callable does not support a default call: " + this.getDescriptor());
        }
        final Caller caller = defaultCaller;
        final int $i$f$reflectionCall3 = 0;
        Object call3;
        try {
            final int n6 = 0;
            call3 = caller.call(arguments);
        }
        catch (final IllegalAccessException e$iv3) {
            throw new IllegalCallableAccessException(e$iv3);
        }
        return (R)call3;
    }
    
    private final int getParameterTypeSize(final KParameter parameter) {
        if (!this.parametersNeedMFVCFlattening.getValue()) {
            final int n = 0;
            throw new IllegalArgumentException("Check if parametersNeedMFVCFlattening is true before".toString());
        }
        int size;
        if (UtilKt.getNeedsMultiFieldValueClassFlattening(parameter.getType())) {
            final KType type2 = parameter.getType();
            Intrinsics.checkNotNull(type2, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KTypeImpl");
            final SimpleType type = TypeSubstitutionKt.asSimpleType(((KTypeImpl)type2).getType());
            final List<Method> mfvcUnboxMethods = ValueClassAwareCallerKt.getMfvcUnboxMethods(type);
            Intrinsics.checkNotNull(mfvcUnboxMethods);
            size = mfvcUnboxMethods.size();
        }
        else {
            size = 1;
        }
        return size;
    }
    
    private final R callAnnotationConstructor(final Map<KParameter, ?> args) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   kotlin/reflect/jvm/internal/KCallableImpl.getParameters:()Ljava/util/List;
        //     4: checkcast       Ljava/lang/Iterable;
        //     7: astore_3        /* $this$map$iv */
        //     8: iconst_0       
        //     9: istore          $i$f$map
        //    11: aload_3         /* $this$map$iv */
        //    12: astore          5
        //    14: new             Ljava/util/ArrayList;
        //    17: dup            
        //    18: aload_3         /* $this$map$iv */
        //    19: bipush          10
        //    21: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    24: invokespecial   java/util/ArrayList.<init>:(I)V
        //    27: checkcast       Ljava/util/Collection;
        //    30: astore          destination$iv$iv
        //    32: iconst_0       
        //    33: istore          $i$f$mapTo
        //    35: aload           $this$mapTo$iv$iv
        //    37: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    42: astore          8
        //    44: aload           8
        //    46: invokeinterface java/util/Iterator.hasNext:()Z
        //    51: ifeq            216
        //    54: aload           8
        //    56: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    61: astore          item$iv$iv
        //    63: aload           destination$iv$iv
        //    65: aload           item$iv$iv
        //    67: checkcast       Lkotlin/reflect/KParameter;
        //    70: astore          10
        //    72: astore          12
        //    74: iconst_0       
        //    75: istore          $i$a$-map-KCallableImpl$callAnnotationConstructor$arguments$1
        //    77: nop            
        //    78: aload_1         /* args */
        //    79: aload           parameter
        //    81: invokeinterface java/util/Map.containsKey:(Ljava/lang/Object;)Z
        //    86: ifeq            136
        //    89: aload_1         /* args */
        //    90: aload           parameter
        //    92: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //    97: dup            
        //    98: ifnonnull       203
        //   101: pop            
        //   102: new             Ljava/lang/IllegalArgumentException;
        //   105: dup            
        //   106: new             Ljava/lang/StringBuilder;
        //   109: dup            
        //   110: invokespecial   java/lang/StringBuilder.<init>:()V
        //   113: ldc_w           "Annotation argument value cannot be null ("
        //   116: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   119: aload           parameter
        //   121: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   124: bipush          41
        //   126: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   129: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   132: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //   135: athrow         
        //   136: aload           parameter
        //   138: invokeinterface kotlin/reflect/KParameter.isOptional:()Z
        //   143: ifeq            150
        //   146: aconst_null    
        //   147: goto            203
        //   150: aload           parameter
        //   152: invokeinterface kotlin/reflect/KParameter.isVararg:()Z
        //   157: ifeq            174
        //   160: aload_0         /* this */
        //   161: aload           parameter
        //   163: invokeinterface kotlin/reflect/KParameter.getType:()Lkotlin/reflect/KType;
        //   168: invokespecial   kotlin/reflect/jvm/internal/KCallableImpl.defaultEmptyArray:(Lkotlin/reflect/KType;)Ljava/lang/Object;
        //   171: goto            203
        //   174: new             Ljava/lang/IllegalArgumentException;
        //   177: dup            
        //   178: new             Ljava/lang/StringBuilder;
        //   181: dup            
        //   182: invokespecial   java/lang/StringBuilder.<init>:()V
        //   185: ldc_w           "No argument provided for a required parameter: "
        //   188: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   191: aload           parameter
        //   193: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   196: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   199: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //   202: athrow         
        //   203: nop            
        //   204: aload           12
        //   206: swap           
        //   207: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   212: pop            
        //   213: goto            44
        //   216: aload           destination$iv$iv
        //   218: checkcast       Ljava/util/List;
        //   221: nop            
        //   222: astore_2        /* arguments */
        //   223: aload_0         /* this */
        //   224: invokevirtual   kotlin/reflect/jvm/internal/KCallableImpl.getDefaultCaller:()Lkotlin/reflect/jvm/internal/calls/Caller;
        //   227: dup            
        //   228: ifnonnull       263
        //   231: pop            
        //   232: new             Lkotlin/reflect/jvm/internal/KotlinReflectionInternalError;
        //   235: dup            
        //   236: new             Ljava/lang/StringBuilder;
        //   239: dup            
        //   240: invokespecial   java/lang/StringBuilder.<init>:()V
        //   243: ldc_w           "This callable does not support a default call: "
        //   246: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   249: aload_0         /* this */
        //   250: invokevirtual   kotlin/reflect/jvm/internal/KCallableImpl.getDescriptor:()Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;
        //   253: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   256: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   259: invokespecial   kotlin/reflect/jvm/internal/KotlinReflectionInternalError.<init>:(Ljava/lang/String;)V
        //   262: athrow         
        //   263: astore_3        /* caller */
        //   264: iconst_0       
        //   265: istore          $i$f$reflectionCall
        //   267: nop            
        //   268: iconst_0       
        //   269: istore          $i$a$-reflectionCall-KCallableImpl$callAnnotationConstructor$1
        //   271: aload_3         /* caller */
        //   272: aload_2         /* arguments */
        //   273: checkcast       Ljava/util/Collection;
        //   276: astore          $this$toTypedArray$iv
        //   278: iconst_0       
        //   279: istore          $i$f$toTypedArray
        //   281: aload           $this$toTypedArray$iv
        //   283: astore          thisCollection$iv
        //   285: aload           thisCollection$iv
        //   287: iconst_0       
        //   288: anewarray       Ljava/lang/Object;
        //   291: invokeinterface java/util/Collection.toArray:([Ljava/lang/Object;)[Ljava/lang/Object;
        //   296: invokeinterface kotlin/reflect/jvm/internal/calls/Caller.call:([Ljava/lang/Object;)Ljava/lang/Object;
        //   301: astore          9
        //   303: goto            318
        //   306: astore          e$iv
        //   308: new             Lkotlin/reflect/full/IllegalCallableAccessException;
        //   311: dup            
        //   312: aload           e$iv
        //   314: invokespecial   kotlin/reflect/full/IllegalCallableAccessException.<init>:(Ljava/lang/IllegalAccessException;)V
        //   317: athrow         
        //   318: aload           9
        //   320: nop            
        //   321: areturn        
        //    Signature:
        //  (Ljava/util/Map<Lkotlin/reflect/KParameter;*>;)TR; [from metadata: (Ljava/util/Map<Lkotlin/reflect/KParameter;+Ljava/lang/Object;>;)TR;]
        //  
        //    StackMapTable: 00 09 FF 00 2C 00 09 07 00 02 07 01 29 00 00 00 00 07 01 D2 00 07 01 3F 00 00 FF 00 5B 00 0D 07 00 02 07 01 29 00 00 00 00 07 01 D2 00 07 01 3F 00 07 00 69 00 07 01 D2 00 00 0D FF 00 17 00 0B 00 00 00 00 00 00 00 00 00 00 07 00 69 00 00 FF 00 1C 00 0D 07 00 02 07 01 29 00 00 00 00 07 01 D2 00 07 01 3F 00 00 00 07 01 D2 00 01 07 00 05 FF 00 0C 00 07 07 00 02 00 00 00 00 00 07 01 D2 00 00 FF 00 2E 00 03 00 00 07 00 BD 00 01 07 01 01 FF 00 2A 00 00 00 01 07 00 F9 FF 00 0B 00 0A 00 00 00 00 00 00 00 00 00 07 00 05 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                              
        //  -----  -----  -----  -----  ----------------------------------
        //  267    303    306    318    Ljava/lang/IllegalAccessException;
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException: Cannot read field "references" because "newVariable" is null
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final Object defaultEmptyArray(final KType type) {
        final Class $this$defaultEmptyArray_u24lambda_u2424 = JvmClassMappingKt.getJavaClass(KTypesJvm.getJvmErasure(type));
        final int n = 0;
        if ($this$defaultEmptyArray_u24lambda_u2424.isArray()) {
            final Object instance = Array.newInstance($this$defaultEmptyArray_u24lambda_u2424.getComponentType(), 0);
            Intrinsics.checkNotNullExpressionValue(instance, "run(...)");
            return instance;
        }
        throw new KotlinReflectionInternalError("Cannot instantiate the default empty array of type " + $this$defaultEmptyArray_u24lambda_u2424.getSimpleName() + ", because it is not an array type");
    }
    
    private final Type extractContinuationArgument() {
        if (this.isSuspend()) {
            final ParameterizedType lastOrNull = CollectionsKt___CollectionsKt.lastOrNull((List<? extends ParameterizedType>)this.getCaller().getParameterTypes());
            final ParameterizedType parameterizedType;
            final ParameterizedType continuationType = parameterizedType = ((lastOrNull instanceof ParameterizedType) ? lastOrNull : null);
            if (Intrinsics.areEqual((parameterizedType != null) ? parameterizedType.getRawType() : null, Continuation.class)) {
                final Type[] actualTypeArguments = continuationType.getActualTypeArguments();
                Intrinsics.checkNotNullExpressionValue(actualTypeArguments, "getActualTypeArguments(...)");
                final WildcardType single = ArraysKt___ArraysKt.single(actualTypeArguments);
                final WildcardType wildcardType;
                final WildcardType wildcard = wildcardType = ((single instanceof WildcardType) ? single : null);
                if (wildcardType != null) {
                    final Type[] lowerBounds = wildcardType.getLowerBounds();
                    if (lowerBounds != null) {
                        return ArraysKt___ArraysKt.first(lowerBounds);
                    }
                }
                return null;
            }
        }
        return null;
    }
    
    private static final List _annotations$lambda$0(final KCallableImpl this$0) {
        return UtilKt.computeAnnotations(this$0.getDescriptor());
    }
    
    private static final ParameterDescriptor _parameters$lambda$5$lambda$1(final ReceiverParameterDescriptor $instanceReceiver) {
        return $instanceReceiver;
    }
    
    private static final ParameterDescriptor _parameters$lambda$5$lambda$2(final ReceiverParameterDescriptor $extensionReceiver) {
        return $extensionReceiver;
    }
    
    private static final ParameterDescriptor _parameters$lambda$5$lambda$3(final CallableMemberDescriptor $descriptor, final int $i) {
        final ValueParameterDescriptor value = $descriptor.getValueParameters().get($i);
        Intrinsics.checkNotNullExpressionValue(value, "get(...)");
        return value;
    }
    
    private static final ArrayList _parameters$lambda$5(final KCallableImpl this$0) {
        final CallableMemberDescriptor descriptor = this$0.getDescriptor();
        final ArrayList result = new ArrayList();
        int index = 0;
        if (!this$0.isBound()) {
            final ReceiverParameterDescriptor instanceReceiver = UtilKt.getInstanceReceiverParameter(descriptor);
            if (instanceReceiver != null) {
                result.add(new KParameterImpl(this$0, index++, KParameter.Kind.INSTANCE, new KCallableImpl$$Lambda$6(instanceReceiver)));
            }
            final ReceiverParameterDescriptor extensionReceiver = descriptor.getExtensionReceiverParameter();
            if (extensionReceiver != null) {
                result.add(new KParameterImpl(this$0, index++, KParameter.Kind.EXTENSION_RECEIVER, new KCallableImpl$$Lambda$7(extensionReceiver)));
            }
        }
        for (int i = 0; i < descriptor.getValueParameters().size(); ++i) {
            result.add(new KParameterImpl(this$0, index++, KParameter.Kind.VALUE, new KCallableImpl$$Lambda$8(descriptor, i)));
        }
        if (this$0.isAnnotationConstructor() && descriptor instanceof JavaCallableMemberDescriptor) {
            final List $this$sortBy$iv = result;
            final int $i$f$sortBy = 0;
            if ($this$sortBy$iv.size() > 1) {
                CollectionsKt__MutableCollectionsJVMKt.sortWith((List<Object>)$this$sortBy$iv, new Comparator<Object>() {
                    @Override
                    public final int compare(final T a, final T b) {
                        // 
                        // This method could not be decompiled.
                        // 
                        // Original Bytecode:
                        // 
                        //     1: checkcast       Lkotlin/reflect/KParameter;
                        //     4: astore_3        /* it */
                        //     5: iconst_0       
                        //     6: istore          $i$a$-sortBy-KCallableImpl$_parameters$1$4
                        //     8: aload_3         /* it */
                        //     9: invokeinterface kotlin/reflect/KParameter.getName:()Ljava/lang/String;
                        //    14: checkcast       Ljava/lang/Comparable;
                        //    17: aload_2         /* b */
                        //    18: checkcast       Lkotlin/reflect/KParameter;
                        //    21: astore_3       
                        //    22: astore          5
                        //    24: iconst_0       
                        //    25: istore          $i$a$-sortBy-KCallableImpl$_parameters$1$4
                        //    27: aload_3         /* it */
                        //    28: invokeinterface kotlin/reflect/KParameter.getName:()Ljava/lang/String;
                        //    33: aload           5
                        //    35: swap           
                        //    36: checkcast       Ljava/lang/Comparable;
                        //    39: invokestatic    kotlin/comparisons/ComparisonsKt.compareValues:(Ljava/lang/Comparable;Ljava/lang/Comparable;)I
                        //    42: ireturn        
                        //    Signature:
                        //  (TT;TT;)I
                        // 
                        // The error that occurred was:
                        // 
                        // java.lang.NullPointerException: Cannot read field "references" because "newVariable" is null
                        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
                        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
                        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
                        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
                        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
                        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
                        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
                        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
                        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
                        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
                        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
                        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformCall(AstMethodBodyBuilder.java:1151)
                        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformByteCode(AstMethodBodyBuilder.java:993)
                        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformExpression(AstMethodBodyBuilder.java:534)
                        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformByteCode(AstMethodBodyBuilder.java:548)
                        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformExpression(AstMethodBodyBuilder.java:534)
                        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformByteCode(AstMethodBodyBuilder.java:548)
                        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformExpression(AstMethodBodyBuilder.java:534)
                        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformNode(AstMethodBodyBuilder.java:377)
                        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformBlock(AstMethodBodyBuilder.java:318)
                        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformNode(AstMethodBodyBuilder.java:425)
                        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformBlock(AstMethodBodyBuilder.java:318)
                        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformNode(AstMethodBodyBuilder.java:425)
                        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformBlock(AstMethodBodyBuilder.java:318)
                        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:213)
                        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
                        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
                        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
                        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
                        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
                        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
                        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
                        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
                        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
                        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
                        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
                        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
                        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
                        // 
                        throw new IllegalStateException("An error occurred while decompiling this method.");
                    }
                });
            }
        }
        result.trimToSize();
        return result;
    }
    
    private static final Type _returnType$lambda$7$lambda$6(final KCallableImpl this$0) {
        Type type;
        if ((type = this$0.extractContinuationArgument()) == null) {
            type = this$0.getCaller().getReturnType();
        }
        return type;
    }
    
    private static final KTypeImpl _returnType$lambda$7(final KCallableImpl this$0) {
        final KotlinType returnType = this$0.getDescriptor().getReturnType();
        Intrinsics.checkNotNull(returnType);
        return new KTypeImpl(returnType, new KCallableImpl$$Lambda$9(this$0));
    }
    
    private static final List _typeParameters$lambda$9(final KCallableImpl this$0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   kotlin/reflect/jvm/internal/KCallableImpl.getDescriptor:()Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;
        //     4: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor.getTypeParameters:()Ljava/util/List;
        //     9: dup            
        //    10: ldc_w           "getTypeParameters(...)"
        //    13: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    16: checkcast       Ljava/lang/Iterable;
        //    19: astore_1        /* $this$map$iv */
        //    20: iconst_0       
        //    21: istore_2        /* $i$f$map */
        //    22: aload_1         /* $this$map$iv */
        //    23: astore_3       
        //    24: new             Ljava/util/ArrayList;
        //    27: dup            
        //    28: aload_1         /* $this$map$iv */
        //    29: bipush          10
        //    31: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    34: invokespecial   java/util/ArrayList.<init>:(I)V
        //    37: checkcast       Ljava/util/Collection;
        //    40: astore          destination$iv$iv
        //    42: iconst_0       
        //    43: istore          $i$f$mapTo
        //    45: aload_3         /* $this$mapTo$iv$iv */
        //    46: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    51: astore          6
        //    53: aload           6
        //    55: invokeinterface java/util/Iterator.hasNext:()Z
        //    60: ifeq            116
        //    63: aload           6
        //    65: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    70: astore          item$iv$iv
        //    72: aload           destination$iv$iv
        //    74: aload           item$iv$iv
        //    76: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
        //    79: astore          8
        //    81: astore          10
        //    83: iconst_0       
        //    84: istore          $i$a$-map-KCallableImpl$_typeParameters$1$1
        //    86: new             Lkotlin/reflect/jvm/internal/KTypeParameterImpl;
        //    89: dup            
        //    90: aload_0         /* this$0 */
        //    91: checkcast       Lkotlin/reflect/jvm/internal/KTypeParameterOwnerImpl;
        //    94: aload           descriptor
        //    96: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //    99: aload           descriptor
        //   101: invokespecial   kotlin/reflect/jvm/internal/KTypeParameterImpl.<init>:(Lkotlin/reflect/jvm/internal/KTypeParameterOwnerImpl;Lkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;)V
        //   104: aload           10
        //   106: swap           
        //   107: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   112: pop            
        //   113: goto            53
        //   116: aload           destination$iv$iv
        //   118: checkcast       Ljava/util/List;
        //   121: nop            
        //   122: areturn        
        //    StackMapTable: 00 02 FF 00 35 00 07 07 00 02 00 00 00 07 01 D2 00 07 01 3F 00 00 FF 00 3E 00 05 00 00 00 00 07 01 D2 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException: Cannot read field "references" because "newVariable" is null
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private static final Object[] _absentArguments$lambda$14(final KCallableImpl this$0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   kotlin/reflect/jvm/internal/KCallableImpl.getParameters:()Ljava/util/List;
        //     4: astore_1        /* parameters */
        //     5: aload_1         /* parameters */
        //     6: invokeinterface java/util/List.size:()I
        //    11: aload_0         /* this$0 */
        //    12: invokevirtual   kotlin/reflect/jvm/internal/KCallableImpl.isSuspend:()Z
        //    15: ifeq            22
        //    18: iconst_1       
        //    19: goto            23
        //    22: iconst_0       
        //    23: iadd           
        //    24: istore_2        /* parameterSize */
        //    25: aload_0         /* this$0 */
        //    26: getfield        kotlin/reflect/jvm/internal/KCallableImpl.parametersNeedMFVCFlattening:Lkotlin/Lazy;
        //    29: invokeinterface kotlin/Lazy.getValue:()Ljava/lang/Object;
        //    34: checkcast       Ljava/lang/Boolean;
        //    37: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //    40: ifeq            134
        //    43: aload_1         /* parameters */
        //    44: checkcast       Ljava/lang/Iterable;
        //    47: astore          4
        //    49: iconst_0       
        //    50: istore          5
        //    52: aload           4
        //    54: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    59: astore          6
        //    61: aload           6
        //    63: invokeinterface java/util/Iterator.hasNext:()Z
        //    68: ifeq            129
        //    71: aload           6
        //    73: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    78: astore          7
        //    80: iload           5
        //    82: aload           7
        //    84: checkcast       Lkotlin/reflect/KParameter;
        //    87: astore          8
        //    89: istore          12
        //    91: iconst_0       
        //    92: istore          $i$a$-sumOfInt-KCallableImpl$_absentArguments$1$flattenedParametersSize$1
        //    94: aload           it
        //    96: invokeinterface kotlin/reflect/KParameter.getKind:()Lkotlin/reflect/KParameter$Kind;
        //   101: getstatic       kotlin/reflect/KParameter$Kind.VALUE:Lkotlin/reflect/KParameter$Kind;
        //   104: if_acmpne       116
        //   107: aload_0         /* this$0 */
        //   108: aload           it
        //   110: invokespecial   kotlin/reflect/jvm/internal/KCallableImpl.getParameterTypeSize:(Lkotlin/reflect/KParameter;)I
        //   113: goto            117
        //   116: iconst_0       
        //   117: istore          13
        //   119: iload           12
        //   121: iload           13
        //   123: iadd           
        //   124: istore          5
        //   126: goto            61
        //   129: iload           5
        //   131: goto            246
        //   134: aload_1         /* parameters */
        //   135: checkcast       Ljava/lang/Iterable;
        //   138: astore          $this$count$iv
        //   140: iconst_0       
        //   141: istore          $i$f$count
        //   143: aload           $this$count$iv
        //   145: instanceof      Ljava/util/Collection;
        //   148: ifeq            168
        //   151: aload           $this$count$iv
        //   153: checkcast       Ljava/util/Collection;
        //   156: invokeinterface java/util/Collection.isEmpty:()Z
        //   161: ifeq            168
        //   164: iconst_0       
        //   165: goto            246
        //   168: iconst_0       
        //   169: istore          count$iv
        //   171: aload           $this$count$iv
        //   173: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   178: astore          7
        //   180: aload           7
        //   182: invokeinterface java/util/Iterator.hasNext:()Z
        //   187: ifeq            244
        //   190: aload           7
        //   192: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   197: astore          element$iv
        //   199: aload           element$iv
        //   201: checkcast       Lkotlin/reflect/KParameter;
        //   204: astore          it
        //   206: iconst_0       
        //   207: istore          $i$a$-count-KCallableImpl$_absentArguments$1$flattenedParametersSize$2
        //   209: aload           it
        //   211: invokeinterface kotlin/reflect/KParameter.getKind:()Lkotlin/reflect/KParameter$Kind;
        //   216: getstatic       kotlin/reflect/KParameter$Kind.VALUE:Lkotlin/reflect/KParameter$Kind;
        //   219: if_acmpne       226
        //   222: iconst_1       
        //   223: goto            227
        //   226: iconst_0       
        //   227: ifeq            180
        //   230: iinc            count$iv, 1
        //   233: iload           count$iv
        //   235: ifge            180
        //   238: invokestatic    kotlin/collections/CollectionsKt.throwCountOverflow:()V
        //   241: goto            180
        //   244: iload           count$iv
        //   246: istore_3        /* flattenedParametersSize */
        //   247: iload_3         /* flattenedParametersSize */
        //   248: bipush          32
        //   250: iadd           
        //   251: iconst_1       
        //   252: isub           
        //   253: bipush          32
        //   255: idiv           
        //   256: istore          maskSize
        //   258: iload_2         /* parameterSize */
        //   259: iload           maskSize
        //   261: iadd           
        //   262: iconst_1       
        //   263: iadd           
        //   264: anewarray       Ljava/lang/Object;
        //   267: astore          arguments
        //   269: aload_1         /* parameters */
        //   270: checkcast       Ljava/lang/Iterable;
        //   273: astore          $this$forEach$iv
        //   275: iconst_0       
        //   276: istore          $i$f$forEach
        //   278: aload           $this$forEach$iv
        //   280: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   285: astore          8
        //   287: aload           8
        //   289: invokeinterface java/util/Iterator.hasNext:()Z
        //   294: ifeq            401
        //   297: aload           8
        //   299: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   304: astore          element$iv
        //   306: aload           element$iv
        //   308: checkcast       Lkotlin/reflect/KParameter;
        //   311: astore          parameter
        //   313: iconst_0       
        //   314: istore          $i$a$-forEach-KCallableImpl$_absentArguments$1$1
        //   316: aload           parameter
        //   318: invokeinterface kotlin/reflect/KParameter.isOptional:()Z
        //   323: ifeq            365
        //   326: aload           parameter
        //   328: invokeinterface kotlin/reflect/KParameter.getType:()Lkotlin/reflect/KType;
        //   333: invokestatic    kotlin/reflect/jvm/internal/UtilKt.isInlineClassType:(Lkotlin/reflect/KType;)Z
        //   336: ifne            365
        //   339: aload           arguments
        //   341: aload           parameter
        //   343: invokeinterface kotlin/reflect/KParameter.getIndex:()I
        //   348: aload           parameter
        //   350: invokeinterface kotlin/reflect/KParameter.getType:()Lkotlin/reflect/KType;
        //   355: invokestatic    kotlin/reflect/jvm/ReflectJvmMapping.getJavaType:(Lkotlin/reflect/KType;)Ljava/lang/reflect/Type;
        //   358: invokestatic    kotlin/reflect/jvm/internal/UtilKt.defaultPrimitiveValue:(Ljava/lang/reflect/Type;)Ljava/lang/Object;
        //   361: aastore        
        //   362: goto            396
        //   365: aload           parameter
        //   367: invokeinterface kotlin/reflect/KParameter.isVararg:()Z
        //   372: ifeq            396
        //   375: aload           arguments
        //   377: aload           parameter
        //   379: invokeinterface kotlin/reflect/KParameter.getIndex:()I
        //   384: aload_0         /* this$0 */
        //   385: aload           parameter
        //   387: invokeinterface kotlin/reflect/KParameter.getType:()Lkotlin/reflect/KType;
        //   392: invokespecial   kotlin/reflect/jvm/internal/KCallableImpl.defaultEmptyArray:(Lkotlin/reflect/KType;)Ljava/lang/Object;
        //   395: aastore        
        //   396: nop            
        //   397: nop            
        //   398: goto            287
        //   401: nop            
        //   402: iconst_0       
        //   403: istore          i
        //   405: iload           i
        //   407: iload           maskSize
        //   409: if_icmpge       429
        //   412: aload           arguments
        //   414: iload_2         /* parameterSize */
        //   415: iload           i
        //   417: iadd           
        //   418: iconst_0       
        //   419: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   422: aastore        
        //   423: iinc            i, 1
        //   426: goto            405
        //   429: aload           arguments
        //   431: areturn        
        //    StackMapTable: 00 13 FF 00 16 00 02 07 00 02 07 00 BD 00 01 01 FF 00 00 00 02 07 00 02 07 00 BD 00 02 01 01 FF 00 25 00 07 07 00 02 07 00 BD 01 00 00 01 07 01 3F 00 00 FF 00 36 00 0D 07 00 02 07 00 BD 01 00 00 00 07 01 3F 00 00 00 00 00 01 00 00 40 01 FF 00 0B 00 06 07 00 02 07 00 BD 01 00 00 01 00 00 F8 00 04 FD 00 21 00 07 01 C5 FF 00 0B 00 08 07 00 02 07 00 BD 01 00 00 00 01 07 01 3F 00 00 2D 40 01 FA 00 10 FF 00 01 00 03 07 00 02 07 00 BD 01 00 01 01 FF 00 28 00 09 07 00 02 00 01 00 01 07 01 17 00 00 07 01 3F 00 00 FD 00 4D 00 07 00 69 F9 00 1E FF 00 04 00 06 00 00 01 00 01 07 01 17 00 00 FC 00 03 01 FF 00 17 00 06 00 00 00 00 00 07 01 17 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException: Cannot read field "references" because "newVariable" is null
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private static final boolean parametersNeedMFVCFlattening$lambda$20(final KCallableImpl this$0) {
        final Iterable $this$any$iv = this$0.getParameters();
        final int $i$f$any = 0;
        boolean b;
        if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
            b = false;
        }
        else {
            for (final Object element$iv : $this$any$iv) {
                final KParameter it = (KParameter)element$iv;
                final int n = 0;
                if (UtilKt.getNeedsMultiFieldValueClassFlattening(it.getType())) {
                    b = true;
                    return b;
                }
            }
            b = false;
        }
        return b;
    }
}
