// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal;

import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.reflect.jvm.internal.calls.CallerKt;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.InlineClassManglingRulesKt;
import java.lang.reflect.Constructor;
import kotlin.reflect.jvm.internal.calls.CallerImpl;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.InlineClassesUtilsKt;
import java.lang.reflect.Method;
import kotlin.reflect.jvm.internal.calls.ValueClassAwareCallerKt;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.calls.Caller;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.Lazy;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.KProperty;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import kotlin.reflect.KFunction;
import kotlin.jvm.internal.FunctionBase;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { "\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0000\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00032\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00042\u00020\u0005B7\b\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000e\u0010\u000fB+\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000e\u0010\u0011B\u0019\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\u0012\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u0013J\u0012\u0010(\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0012\u001a\u00020\fH\u0002J\u0010\u0010+\u001a\u00020\u00172\u0006\u0010,\u001a\u00020-H\u0002J\u001c\u0010.\u001a\u0006\u0012\u0002\b\u00030 2\u0006\u0010,\u001a\u00020-2\u0006\u0010/\u001a\u00020\u0017H\u0002J\u0010\u00100\u001a\u0002012\u0006\u0010,\u001a\u00020-H\u0002J\u0010\u00102\u001a\u0002012\u0006\u0010,\u001a\u00020-H\u0002J.\u00103\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u000305042\n\u0010,\u001a\u0006\u0012\u0002\b\u0003052\u0006\u0010\u0012\u001a\u00020\f2\u0006\u00106\u001a\u00020\u0017H\u0002J\u0013\u0010@\u001a\u00020\u00172\b\u0010A\u001a\u0004\u0018\u00010\u0002H\u0096\u0002J\b\u0010B\u001a\u000208H\u0016J\b\u0010C\u001a\u00020\tH\u0016R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u0002X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0018R\u001b\u0010\u0012\u001a\u00020\f8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\b\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u001f\u0010\u001f\u001a\u0006\u0012\u0002\b\u00030 8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b!\u0010\"R!\u0010%\u001a\b\u0012\u0002\b\u0003\u0018\u00010 8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b'\u0010$\u001a\u0004\b&\u0010\"R\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*R\u0014\u00107\u001a\u0002088VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b9\u0010:R\u0014\u0010;\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b;\u0010\u0018R\u0014\u0010<\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b<\u0010\u0018R\u0014\u0010=\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b=\u0010\u0018R\u0014\u0010>\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b>\u0010\u0018R\u0014\u0010?\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b?\u0010\u0018¨\u0006D" }, d2 = { "Lkotlin/reflect/jvm/internal/KFunctionImpl;", "Lkotlin/reflect/jvm/internal/KCallableImpl;", "", "Lkotlin/reflect/KFunction;", "Lkotlin/jvm/internal/FunctionBase;", "Lkotlin/reflect/jvm/internal/FunctionWithAllInvokes;", "container", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "name", "", "signature", "descriptorInitialValue", "Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;", "rawBoundReceiver", "<init>", "(Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;Ljava/lang/String;Ljava/lang/String;Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;Ljava/lang/Object;)V", "boundReceiver", "(Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "descriptor", "(Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;)V", "getContainer", "()Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "isBound", "", "()Z", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;", "descriptor$delegate", "Lkotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;", "getName", "()Ljava/lang/String;", "caller", "Lkotlin/reflect/jvm/internal/calls/Caller;", "getCaller", "()Lkotlin/reflect/jvm/internal/calls/Caller;", "caller$delegate", "Lkotlin/Lazy;", "defaultCaller", "getDefaultCaller", "defaultCaller$delegate", "getFunctionWithDefaultParametersForValueClassOverride", "getBoundReceiver", "()Ljava/lang/Object;", "useBoxedBoundReceiver", "member", "Ljava/lang/reflect/Method;", "createStaticMethodCaller", "isCallByToValueClassMangledMethod", "createJvmStaticInObjectCaller", "Lkotlin/reflect/jvm/internal/calls/CallerImpl$Method;", "createInstanceMethodCaller", "createConstructorCaller", "Lkotlin/reflect/jvm/internal/calls/CallerImpl;", "Ljava/lang/reflect/Constructor;", "isDefault", "arity", "", "getArity", "()I", "isInline", "isExternal", "isOperator", "isInfix", "isSuspend", "equals", "other", "hashCode", "toString", "kotlin-reflection" })
@SourceDebugExtension({ "SMAP\nKFunctionImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KFunctionImpl.kt\nkotlin/reflect/jvm/internal/KFunctionImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,235:1\n2632#2,3:236\n1755#2,3:240\n1557#2:244\n1628#2,3:245\n1557#2:249\n1628#2,3:250\n1557#2:253\n1628#2,3:254\n1557#2:257\n1628#2,3:258\n183#3:239\n184#3:243\n1#4:248\n*S KotlinDebug\n*F\n+ 1 KFunctionImpl.kt\nkotlin/reflect/jvm/internal/KFunctionImpl\n*L\n157#1:236,3\n164#1:240,3\n72#1:244\n72#1:245,3\n87#1:249\n87#1:250,3\n123#1:253\n123#1:254,3\n128#1:257\n128#1:258,3\n164#1:239\n164#1:243\n*E\n" })
public final class KFunctionImpl extends KCallableImpl<Object> implements FunctionBase<Object>, KFunction<Object>, FunctionWithAllInvokes
{
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private final KDeclarationContainerImpl container;
    @NotNull
    private final String signature;
    @Nullable
    private final Object rawBoundReceiver;
    @NotNull
    private final ReflectProperties.LazySoftVal descriptor$delegate;
    @NotNull
    private final Lazy caller$delegate;
    @NotNull
    private final Lazy defaultCaller$delegate;
    
    private KFunctionImpl(final KDeclarationContainerImpl container, final String name, final String signature, final FunctionDescriptor descriptorInitialValue, final Object rawBoundReceiver) {
        this.container = container;
        this.signature = signature;
        this.rawBoundReceiver = rawBoundReceiver;
        this.descriptor$delegate = ReflectProperties.lazySoft(descriptorInitialValue, new KFunctionImpl$$Lambda$0(this, name));
        this.caller$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0<?>)new KFunctionImpl$$Lambda$1(this));
        this.defaultCaller$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0<?>)new KFunctionImpl$$Lambda$2(this));
    }
    
    @NotNull
    @Override
    public KDeclarationContainerImpl getContainer() {
        return this.container;
    }
    
    public KFunctionImpl(@NotNull final KDeclarationContainerImpl container, @NotNull final String name, @NotNull final String signature, @Nullable final Object boundReceiver) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(signature, "signature");
        this(container, name, signature, null, boundReceiver);
    }
    
    public KFunctionImpl(@NotNull final KDeclarationContainerImpl container, @NotNull final FunctionDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        final String string = descriptor.getName().asString();
        Intrinsics.checkNotNullExpressionValue(string, "asString(...)");
        this(container, string, RuntimeTypeMapper.INSTANCE.mapSignature(descriptor).asString(), descriptor, null, 16, null);
    }
    
    @Override
    public boolean isBound() {
        return this.rawBoundReceiver != CallableReference.NO_RECEIVER;
    }
    
    @NotNull
    @Override
    public FunctionDescriptor getDescriptor() {
        final Object value = this.descriptor$delegate.getValue(this, KFunctionImpl.$$delegatedProperties[0]);
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (FunctionDescriptor)value;
    }
    
    @NotNull
    @Override
    public String getName() {
        final String string = this.getDescriptor().getName().asString();
        Intrinsics.checkNotNullExpressionValue(string, "asString(...)");
        return string;
    }
    
    @NotNull
    @Override
    public Caller<?> getCaller() {
        return this.caller$delegate.getValue();
    }
    
    @Nullable
    @Override
    public Caller<?> getDefaultCaller() {
        return this.defaultCaller$delegate.getValue();
    }
    
    private final FunctionDescriptor getFunctionWithDefaultParametersForValueClassOverride(final FunctionDescriptor descriptor) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor.getValueParameters:()Ljava/util/List;
        //     6: dup            
        //     7: ldc_w           "getValueParameters(...)"
        //    10: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    13: checkcast       Ljava/lang/Iterable;
        //    16: astore_2        /* $this$none$iv */
        //    17: iconst_0       
        //    18: istore_3        /* $i$f$none */
        //    19: aload_2         /* $this$none$iv */
        //    20: instanceof      Ljava/util/Collection;
        //    23: ifeq            42
        //    26: aload_2         /* $this$none$iv */
        //    27: checkcast       Ljava/util/Collection;
        //    30: invokeinterface java/util/Collection.isEmpty:()Z
        //    35: ifeq            42
        //    38: iconst_1       
        //    39: goto            94
        //    42: aload_2         /* $this$none$iv */
        //    43: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    48: astore          4
        //    50: aload           4
        //    52: invokeinterface java/util/Iterator.hasNext:()Z
        //    57: ifeq            93
        //    60: aload           4
        //    62: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    67: astore          element$iv
        //    69: aload           element$iv
        //    71: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor;
        //    74: astore          it
        //    76: iconst_0       
        //    77: istore          $i$a$-none-KFunctionImpl$getFunctionWithDefaultParametersForValueClassOverride$1
        //    79: aload           it
        //    81: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor.declaresDefaultValue:()Z
        //    86: ifeq            50
        //    89: iconst_0       
        //    90: goto            94
        //    93: iconst_1       
        //    94: ifeq            317
        //    97: aload_1         /* descriptor */
        //    98: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor.getContainingDeclaration:()Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //   103: dup            
        //   104: ldc_w           "getContainingDeclaration(...)"
        //   107: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   110: invokestatic    kotlin/reflect/jvm/internal/impl/resolve/InlineClassesUtilsKt.isValueClass:(Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;)Z
        //   113: ifeq            317
        //   116: aload_0         /* this */
        //   117: invokevirtual   kotlin/reflect/jvm/internal/KFunctionImpl.getCaller:()Lkotlin/reflect/jvm/internal/calls/Caller;
        //   120: invokeinterface kotlin/reflect/jvm/internal/calls/Caller.getMember:()Ljava/lang/reflect/Member;
        //   125: dup            
        //   126: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   129: invokeinterface java/lang/reflect/Member.getModifiers:()I
        //   134: invokestatic    java/lang/reflect/Modifier.isStatic:(I)Z
        //   137: ifeq            317
        //   140: aload_1         /* descriptor */
        //   141: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;
        //   144: iconst_0       
        //   145: invokestatic    kotlin/reflect/jvm/internal/impl/resolve/descriptorUtil/DescriptorUtilsKt.overriddenTreeAsSequence:(Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;Z)Lkotlin/sequences/Sequence;
        //   148: astore_3       
        //   149: nop            
        //   150: iconst_0       
        //   151: istore          $i$f$firstOrNull
        //   153: aload_3         /* $this$firstOrNull$iv */
        //   154: invokeinterface kotlin/sequences/Sequence.iterator:()Ljava/util/Iterator;
        //   159: astore          5
        //   161: aload           5
        //   163: invokeinterface java/util/Iterator.hasNext:()Z
        //   168: ifeq            299
        //   171: aload           5
        //   173: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   178: astore          element$iv
        //   180: aload           element$iv
        //   182: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;
        //   185: astore          function
        //   187: iconst_0       
        //   188: istore          $i$a$-firstOrNull-KFunctionImpl$getFunctionWithDefaultParametersForValueClassOverride$2
        //   190: aload           function
        //   192: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor.getValueParameters:()Ljava/util/List;
        //   197: dup            
        //   198: ldc_w           "getValueParameters(...)"
        //   201: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   204: checkcast       Ljava/lang/Iterable;
        //   207: astore          $this$any$iv
        //   209: iconst_0       
        //   210: istore          $i$f$any
        //   212: aload           $this$any$iv
        //   214: instanceof      Ljava/util/Collection;
        //   217: ifeq            237
        //   220: aload           $this$any$iv
        //   222: checkcast       Ljava/util/Collection;
        //   225: invokeinterface java/util/Collection.isEmpty:()Z
        //   230: ifeq            237
        //   233: iconst_0       
        //   234: goto            290
        //   237: aload           $this$any$iv
        //   239: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   244: astore          11
        //   246: aload           11
        //   248: invokeinterface java/util/Iterator.hasNext:()Z
        //   253: ifeq            289
        //   256: aload           11
        //   258: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   263: astore          element$iv
        //   265: aload           element$iv
        //   267: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor;
        //   270: astore          it
        //   272: iconst_0       
        //   273: istore          $i$a$-any-KFunctionImpl$getFunctionWithDefaultParametersForValueClassOverride$2$1
        //   275: aload           it
        //   277: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor.declaresDefaultValue:()Z
        //   282: ifeq            246
        //   285: iconst_1       
        //   286: goto            290
        //   289: iconst_0       
        //   290: nop            
        //   291: ifeq            161
        //   294: aload           element$iv
        //   296: goto            300
        //   299: aconst_null    
        //   300: astore_2       
        //   301: aload_2        
        //   302: instanceof      Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   305: ifeq            315
        //   308: aload_2        
        //   309: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   312: goto            316
        //   315: aconst_null    
        //   316: areturn        
        //   317: aconst_null    
        //   318: areturn        
        //    StackMapTable: 00 0E FC 00 2A 07 01 24 FF 00 07 00 05 07 00 02 07 00 EF 00 00 07 01 2F 00 00 F8 00 2A 40 01 FF 00 42 00 06 00 00 00 00 00 07 01 2F 00 00 FF 00 4B 00 0A 00 00 00 00 00 07 01 2F 07 01 69 00 00 07 01 24 00 00 FF 00 08 00 0C 00 00 00 00 00 07 01 2F 07 01 69 00 00 00 00 07 01 2F 00 00 FF 00 2A 00 07 00 00 00 00 00 07 01 2F 07 01 69 00 00 40 01 FF 00 08 00 00 00 00 40 07 01 69 0E 40 07 00 EF 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final Object getBoundReceiver() {
        return ValueClassAwareCallerKt.coerceToExpectedReceiverType(this.rawBoundReceiver, this.getDescriptor());
    }
    
    private final boolean useBoxedBoundReceiver(final Method member) {
        final ReceiverParameterDescriptor dispatchReceiverParameter = this.getDescriptor().getDispatchReceiverParameter();
        boolean b = false;
        Label_0039: {
            if (dispatchReceiverParameter != null) {
                final KotlinType type = dispatchReceiverParameter.getType();
                if (type != null) {
                    b = InlineClassesUtilsKt.isInlineClassType(type);
                    break Label_0039;
                }
            }
            b = false;
        }
        if (b) {
            final Class<?>[] parameterTypes = member.getParameterTypes();
            Intrinsics.checkNotNullExpressionValue(parameterTypes, "getParameterTypes(...)");
            final Class clazz = ArraysKt___ArraysKt.firstOrNull(parameterTypes);
            if (clazz != null && clazz.isInterface()) {
                return true;
            }
        }
        return false;
    }
    
    private final Caller<?> createStaticMethodCaller(final Method member, final boolean isCallByToValueClassMangledMethod) {
        return this.isBound() ? new CallerImpl.Method.BoundStatic(member, isCallByToValueClassMangledMethod, this.useBoxedBoundReceiver(member) ? this.rawBoundReceiver : this.getBoundReceiver()) : ((Caller)new CallerImpl.Method.Static(member));
    }
    
    private final CallerImpl.Method createJvmStaticInObjectCaller(final Method member) {
        return this.isBound() ? new CallerImpl.Method.BoundJvmStaticInObject(member) : ((CallerImpl.Method)new CallerImpl.Method.JvmStaticInObject(member));
    }
    
    private final CallerImpl.Method createInstanceMethodCaller(final Method member) {
        return this.isBound() ? new CallerImpl.Method.BoundInstance(member, this.getBoundReceiver()) : ((CallerImpl.Method)new CallerImpl.Method.Instance(member));
    }
    
    private final CallerImpl<Constructor<?>> createConstructorCaller(final Constructor<?> member, final FunctionDescriptor descriptor, final boolean isDefault) {
        return (!isDefault && InlineClassManglingRulesKt.shouldHideConstructorDueToValueClassTypeValueParameters(descriptor)) ? (this.isBound() ? new CallerImpl.AccessorForHiddenBoundConstructor(member, this.getBoundReceiver()) : ((CallerImpl)new CallerImpl.AccessorForHiddenConstructor(member))) : (this.isBound() ? new CallerImpl.BoundConstructor(member, this.getBoundReceiver()) : ((CallerImpl)new CallerImpl.Constructor(member)));
    }
    
    @Override
    public int getArity() {
        return CallerKt.getArity(this.getCaller());
    }
    
    @Override
    public boolean isInline() {
        return this.getDescriptor().isInline();
    }
    
    @Override
    public boolean isExternal() {
        return this.getDescriptor().isExternal();
    }
    
    @Override
    public boolean isOperator() {
        return this.getDescriptor().isOperator();
    }
    
    @Override
    public boolean isInfix() {
        return this.getDescriptor().isInfix();
    }
    
    @Override
    public boolean isSuspend() {
        return this.getDescriptor().isSuspend();
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        final KFunctionImpl kFunctionImpl = UtilKt.asKFunctionImpl(other);
        if (kFunctionImpl == null) {
            return false;
        }
        final KFunctionImpl that = kFunctionImpl;
        return Intrinsics.areEqual(this.getContainer(), that.getContainer()) && Intrinsics.areEqual(this.getName(), that.getName()) && Intrinsics.areEqual(this.signature, that.signature) && Intrinsics.areEqual(this.rawBoundReceiver, that.rawBoundReceiver);
    }
    
    @Override
    public int hashCode() {
        return (this.getContainer().hashCode() * 31 + this.getName().hashCode()) * 31 + this.signature.hashCode();
    }
    
    @NotNull
    @Override
    public String toString() {
        return ReflectionObjectRenderer.INSTANCE.renderFunction(this.getDescriptor());
    }
    
    @Nullable
    @Override
    public Object invoke() {
        return FunctionWithAllInvokes.DefaultImpls.invoke(this);
    }
    
    @Nullable
    @Override
    public Object invoke(@Nullable final Object p1) {
        return FunctionWithAllInvokes.DefaultImpls.invoke(this, p1);
    }
    
    @Nullable
    @Override
    public Object invoke(@Nullable final Object p1, @Nullable final Object p2) {
        return FunctionWithAllInvokes.DefaultImpls.invoke(this, p1, p2);
    }
    
    @Nullable
    @Override
    public Object invoke(@Nullable final Object p1, @Nullable final Object p2, @Nullable final Object p3) {
        return FunctionWithAllInvokes.DefaultImpls.invoke(this, p1, p2, p3);
    }
    
    @Nullable
    @Override
    public Object invoke(@Nullable final Object p1, @Nullable final Object p2, @Nullable final Object p3, @Nullable final Object p4) {
        return FunctionWithAllInvokes.DefaultImpls.invoke(this, p1, p2, p3, p4);
    }
    
    @Nullable
    @Override
    public Object invoke(@Nullable final Object p1, @Nullable final Object p2, @Nullable final Object p3, @Nullable final Object p4, @Nullable final Object p5) {
        return FunctionWithAllInvokes.DefaultImpls.invoke(this, p1, p2, p3, p4, p5);
    }
    
    @Nullable
    @Override
    public Object invoke(@Nullable final Object p1, @Nullable final Object p2, @Nullable final Object p3, @Nullable final Object p4, @Nullable final Object p5, @Nullable final Object p6) {
        return FunctionWithAllInvokes.DefaultImpls.invoke(this, p1, p2, p3, p4, p5, p6);
    }
    
    @Nullable
    @Override
    public Object invoke(@Nullable final Object p1, @Nullable final Object p2, @Nullable final Object p3, @Nullable final Object p4, @Nullable final Object p5, @Nullable final Object p6, @Nullable final Object p7) {
        return FunctionWithAllInvokes.DefaultImpls.invoke(this, p1, p2, p3, p4, p5, p6, p7);
    }
    
    @Nullable
    @Override
    public Object invoke(@Nullable final Object p1, @Nullable final Object p2, @Nullable final Object p3, @Nullable final Object p4, @Nullable final Object p5, @Nullable final Object p6, @Nullable final Object p7, @Nullable final Object p8) {
        return FunctionWithAllInvokes.DefaultImpls.invoke(this, p1, p2, p3, p4, p5, p6, p7, p8);
    }
    
    @Nullable
    @Override
    public Object invoke(@Nullable final Object p1, @Nullable final Object p2, @Nullable final Object p3, @Nullable final Object p4, @Nullable final Object p5, @Nullable final Object p6, @Nullable final Object p7, @Nullable final Object p8, @Nullable final Object p9) {
        return FunctionWithAllInvokes.DefaultImpls.invoke(this, p1, p2, p3, p4, p5, p6, p7, p8, p9);
    }
    
    @Nullable
    @Override
    public Object invoke(@Nullable final Object p1, @Nullable final Object p2, @Nullable final Object p3, @Nullable final Object p4, @Nullable final Object p5, @Nullable final Object p6, @Nullable final Object p7, @Nullable final Object p8, @Nullable final Object p9, @Nullable final Object p10) {
        return FunctionWithAllInvokes.DefaultImpls.invoke(this, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10);
    }
    
    @Nullable
    @Override
    public Object invoke(@Nullable final Object p1, @Nullable final Object p2, @Nullable final Object p3, @Nullable final Object p4, @Nullable final Object p5, @Nullable final Object p6, @Nullable final Object p7, @Nullable final Object p8, @Nullable final Object p9, @Nullable final Object p10, @Nullable final Object p11) {
        return FunctionWithAllInvokes.DefaultImpls.invoke(this, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11);
    }
    
    @Nullable
    @Override
    public Object invoke(@Nullable final Object p1, @Nullable final Object p2, @Nullable final Object p3, @Nullable final Object p4, @Nullable final Object p5, @Nullable final Object p6, @Nullable final Object p7, @Nullable final Object p8, @Nullable final Object p9, @Nullable final Object p10, @Nullable final Object p11, @Nullable final Object p12) {
        return FunctionWithAllInvokes.DefaultImpls.invoke(this, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12);
    }
    
    @Nullable
    @Override
    public Object invoke(@Nullable final Object p1, @Nullable final Object p2, @Nullable final Object p3, @Nullable final Object p4, @Nullable final Object p5, @Nullable final Object p6, @Nullable final Object p7, @Nullable final Object p8, @Nullable final Object p9, @Nullable final Object p10, @Nullable final Object p11, @Nullable final Object p12, @Nullable final Object p13) {
        return FunctionWithAllInvokes.DefaultImpls.invoke(this, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13);
    }
    
    @Nullable
    @Override
    public Object invoke(@Nullable final Object p1, @Nullable final Object p2, @Nullable final Object p3, @Nullable final Object p4, @Nullable final Object p5, @Nullable final Object p6, @Nullable final Object p7, @Nullable final Object p8, @Nullable final Object p9, @Nullable final Object p10, @Nullable final Object p11, @Nullable final Object p12, @Nullable final Object p13, @Nullable final Object p14) {
        return FunctionWithAllInvokes.DefaultImpls.invoke(this, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14);
    }
    
    @Nullable
    @Override
    public Object invoke(@Nullable final Object p1, @Nullable final Object p2, @Nullable final Object p3, @Nullable final Object p4, @Nullable final Object p5, @Nullable final Object p6, @Nullable final Object p7, @Nullable final Object p8, @Nullable final Object p9, @Nullable final Object p10, @Nullable final Object p11, @Nullable final Object p12, @Nullable final Object p13, @Nullable final Object p14, @Nullable final Object p15) {
        return FunctionWithAllInvokes.DefaultImpls.invoke(this, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14, p15);
    }
    
    @Nullable
    @Override
    public Object invoke(@Nullable final Object p1, @Nullable final Object p2, @Nullable final Object p3, @Nullable final Object p4, @Nullable final Object p5, @Nullable final Object p6, @Nullable final Object p7, @Nullable final Object p8, @Nullable final Object p9, @Nullable final Object p10, @Nullable final Object p11, @Nullable final Object p12, @Nullable final Object p13, @Nullable final Object p14, @Nullable final Object p15, @Nullable final Object p16) {
        return FunctionWithAllInvokes.DefaultImpls.invoke(this, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14, p15, p16);
    }
    
    @Nullable
    @Override
    public Object invoke(@Nullable final Object p1, @Nullable final Object p2, @Nullable final Object p3, @Nullable final Object p4, @Nullable final Object p5, @Nullable final Object p6, @Nullable final Object p7, @Nullable final Object p8, @Nullable final Object p9, @Nullable final Object p10, @Nullable final Object p11, @Nullable final Object p12, @Nullable final Object p13, @Nullable final Object p14, @Nullable final Object p15, @Nullable final Object p16, @Nullable final Object p17) {
        return FunctionWithAllInvokes.DefaultImpls.invoke(this, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14, p15, p16, p17);
    }
    
    @Nullable
    @Override
    public Object invoke(@Nullable final Object p1, @Nullable final Object p2, @Nullable final Object p3, @Nullable final Object p4, @Nullable final Object p5, @Nullable final Object p6, @Nullable final Object p7, @Nullable final Object p8, @Nullable final Object p9, @Nullable final Object p10, @Nullable final Object p11, @Nullable final Object p12, @Nullable final Object p13, @Nullable final Object p14, @Nullable final Object p15, @Nullable final Object p16, @Nullable final Object p17, @Nullable final Object p18) {
        return FunctionWithAllInvokes.DefaultImpls.invoke(this, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14, p15, p16, p17, p18);
    }
    
    @Nullable
    @Override
    public Object invoke(@Nullable final Object p1, @Nullable final Object p2, @Nullable final Object p3, @Nullable final Object p4, @Nullable final Object p5, @Nullable final Object p6, @Nullable final Object p7, @Nullable final Object p8, @Nullable final Object p9, @Nullable final Object p10, @Nullable final Object p11, @Nullable final Object p12, @Nullable final Object p13, @Nullable final Object p14, @Nullable final Object p15, @Nullable final Object p16, @Nullable final Object p17, @Nullable final Object p18, @Nullable final Object p19) {
        return FunctionWithAllInvokes.DefaultImpls.invoke(this, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14, p15, p16, p17, p18, p19);
    }
    
    @Nullable
    @Override
    public Object invoke(@Nullable final Object p1, @Nullable final Object p2, @Nullable final Object p3, @Nullable final Object p4, @Nullable final Object p5, @Nullable final Object p6, @Nullable final Object p7, @Nullable final Object p8, @Nullable final Object p9, @Nullable final Object p10, @Nullable final Object p11, @Nullable final Object p12, @Nullable final Object p13, @Nullable final Object p14, @Nullable final Object p15, @Nullable final Object p16, @Nullable final Object p17, @Nullable final Object p18, @Nullable final Object p19, @Nullable final Object p20) {
        return FunctionWithAllInvokes.DefaultImpls.invoke(this, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14, p15, p16, p17, p18, p19, p20);
    }
    
    @Nullable
    @Override
    public Object invoke(@Nullable final Object p1, @Nullable final Object p2, @Nullable final Object p3, @Nullable final Object p4, @Nullable final Object p5, @Nullable final Object p6, @Nullable final Object p7, @Nullable final Object p8, @Nullable final Object p9, @Nullable final Object p10, @Nullable final Object p11, @Nullable final Object p12, @Nullable final Object p13, @Nullable final Object p14, @Nullable final Object p15, @Nullable final Object p16, @Nullable final Object p17, @Nullable final Object p18, @Nullable final Object p19, @Nullable final Object p20, @Nullable final Object p21) {
        return FunctionWithAllInvokes.DefaultImpls.invoke(this, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14, p15, p16, p17, p18, p19, p20, p21);
    }
    
    @Nullable
    @Override
    public Object invoke(@Nullable final Object p1, @Nullable final Object p2, @Nullable final Object p3, @Nullable final Object p4, @Nullable final Object p5, @Nullable final Object p6, @Nullable final Object p7, @Nullable final Object p8, @Nullable final Object p9, @Nullable final Object p10, @Nullable final Object p11, @Nullable final Object p12, @Nullable final Object p13, @Nullable final Object p14, @Nullable final Object p15, @Nullable final Object p16, @Nullable final Object p17, @Nullable final Object p18, @Nullable final Object p19, @Nullable final Object p20, @Nullable final Object p21, @Nullable final Object p22) {
        return FunctionWithAllInvokes.DefaultImpls.invoke(this, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14, p15, p16, p17, p18, p19, p20, p21, p22);
    }
    
    private static final FunctionDescriptor descriptor_delegate$lambda$0(final KFunctionImpl this$0, final String $name) {
        return this$0.getContainer().findFunctionDescriptor($name, this$0.signature);
    }
    
    private static final Caller caller_delegate$lambda$4(final KFunctionImpl this$0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: aload_0         /* this$0 */
        //     4: invokevirtual   kotlin/reflect/jvm/internal/KFunctionImpl.getDescriptor:()Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //     7: invokevirtual   kotlin/reflect/jvm/internal/RuntimeTypeMapper.mapSignature:(Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;)Lkotlin/reflect/jvm/internal/JvmFunctionSignature;
        //    10: astore_2        /* jvmSignature */
        //    11: aload_2         /* jvmSignature */
        //    12: instanceof      Lkotlin/reflect/jvm/internal/JvmFunctionSignature$KotlinConstructor;
        //    15: ifeq            212
        //    18: aload_0         /* this$0 */
        //    19: invokevirtual   kotlin/reflect/jvm/internal/KFunctionImpl.isAnnotationConstructor:()Z
        //    22: ifeq            192
        //    25: aload_0         /* this$0 */
        //    26: invokevirtual   kotlin/reflect/jvm/internal/KFunctionImpl.getContainer:()Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;
        //    29: invokevirtual   kotlin/reflect/jvm/internal/KDeclarationContainerImpl.getJClass:()Ljava/lang/Class;
        //    32: aload_0         /* this$0 */
        //    33: invokevirtual   kotlin/reflect/jvm/internal/KFunctionImpl.getParameters:()Ljava/util/List;
        //    36: checkcast       Ljava/lang/Iterable;
        //    39: astore_3       
        //    40: astore          13
        //    42: iconst_0       
        //    43: istore          $i$f$map
        //    45: aload_3         /* $this$map$iv */
        //    46: astore          5
        //    48: new             Ljava/util/ArrayList;
        //    51: dup            
        //    52: aload_3         /* $this$map$iv */
        //    53: bipush          10
        //    55: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    58: invokespecial   java/util/ArrayList.<init>:(I)V
        //    61: checkcast       Ljava/util/Collection;
        //    64: astore          destination$iv$iv
        //    66: iconst_0       
        //    67: istore          $i$f$mapTo
        //    69: aload           $this$mapTo$iv$iv
        //    71: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    76: astore          8
        //    78: aload           8
        //    80: invokeinterface java/util/Iterator.hasNext:()Z
        //    85: ifeq            134
        //    88: aload           8
        //    90: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    95: astore          item$iv$iv
        //    97: aload           destination$iv$iv
        //    99: aload           item$iv$iv
        //   101: checkcast       Lkotlin/reflect/KParameter;
        //   104: astore          10
        //   106: astore          14
        //   108: iconst_0       
        //   109: istore          $i$a$-map-KFunctionImpl$caller$2$member$1
        //   111: aload           it
        //   113: invokeinterface kotlin/reflect/KParameter.getName:()Ljava/lang/String;
        //   118: dup            
        //   119: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   122: aload           14
        //   124: swap           
        //   125: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   130: pop            
        //   131: goto            78
        //   134: aload           destination$iv$iv
        //   136: checkcast       Ljava/util/List;
        //   139: nop            
        //   140: aload           13
        //   142: swap           
        //   143: getstatic       kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$CallMode.POSITIONAL_CALL:Lkotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$CallMode;
        //   146: getstatic       kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$Origin.KOTLIN:Lkotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$Origin;
        //   149: aconst_null    
        //   150: bipush          16
        //   152: aconst_null    
        //   153: astore          15
        //   155: istore          16
        //   157: astore          17
        //   159: astore          18
        //   161: astore          19
        //   163: astore          20
        //   165: astore          21
        //   167: new             Lkotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller;
        //   170: dup            
        //   171: aload           21
        //   173: aload           20
        //   175: aload           19
        //   177: aload           18
        //   179: aload           17
        //   181: iload           16
        //   183: aload           15
        //   185: invokespecial   kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller.<init>:(Ljava/lang/Class;Ljava/util/List;Lkotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$CallMode;Lkotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$Origin;Ljava/util/List;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
        //   188: checkcast       Lkotlin/reflect/jvm/internal/calls/Caller;
        //   191: areturn        
        //   192: aload_0         /* this$0 */
        //   193: invokevirtual   kotlin/reflect/jvm/internal/KFunctionImpl.getContainer:()Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;
        //   196: aload_2         /* jvmSignature */
        //   197: checkcast       Lkotlin/reflect/jvm/internal/JvmFunctionSignature$KotlinConstructor;
        //   200: invokevirtual   kotlin/reflect/jvm/internal/JvmFunctionSignature$KotlinConstructor.getConstructorDesc:()Ljava/lang/String;
        //   203: invokevirtual   kotlin/reflect/jvm/internal/KDeclarationContainerImpl.findConstructorBySignature:(Ljava/lang/String;)Ljava/lang/reflect/Constructor;
        //   206: checkcast       Ljava/lang/reflect/Member;
        //   209: goto            574
        //   212: aload_2         /* jvmSignature */
        //   213: instanceof      Lkotlin/reflect/jvm/internal/JvmFunctionSignature$KotlinFunction;
        //   216: ifeq            347
        //   219: aload_0         /* this$0 */
        //   220: invokevirtual   kotlin/reflect/jvm/internal/KFunctionImpl.getDescriptor:()Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   223: astore          it
        //   225: iconst_0       
        //   226: istore          $i$a$-let-KFunctionImpl$caller$2$member$2
        //   228: aload           it
        //   230: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor.getContainingDeclaration:()Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //   235: dup            
        //   236: ldc_w           "getContainingDeclaration(...)"
        //   239: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   242: invokestatic    kotlin/reflect/jvm/internal/impl/resolve/InlineClassesUtilsKt.isMultiFieldValueClass:(Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;)Z
        //   245: ifeq            273
        //   248: aload           it
        //   250: instanceof      Lkotlin/reflect/jvm/internal/impl/descriptors/ConstructorDescriptor;
        //   253: ifeq            273
        //   256: aload           it
        //   258: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ConstructorDescriptor;
        //   261: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ConstructorDescriptor.isPrimary:()Z
        //   266: ifeq            273
        //   269: iconst_1       
        //   270: goto            274
        //   273: iconst_0       
        //   274: nop            
        //   275: ifeq            320
        //   278: new             Lkotlin/reflect/jvm/internal/calls/ValueClassAwareCaller$MultiFieldValueClassPrimaryConstructorCaller;
        //   281: dup            
        //   282: aload_0         /* this$0 */
        //   283: invokevirtual   kotlin/reflect/jvm/internal/KFunctionImpl.getDescriptor:()Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   286: aload_0         /* this$0 */
        //   287: invokevirtual   kotlin/reflect/jvm/internal/KFunctionImpl.getContainer:()Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;
        //   290: aload_2         /* jvmSignature */
        //   291: checkcast       Lkotlin/reflect/jvm/internal/JvmFunctionSignature$KotlinFunction;
        //   294: invokevirtual   kotlin/reflect/jvm/internal/JvmFunctionSignature$KotlinFunction.getMethodDesc:()Ljava/lang/String;
        //   297: aload_0         /* this$0 */
        //   298: invokevirtual   kotlin/reflect/jvm/internal/KFunctionImpl.getDescriptor:()Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   301: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor.getValueParameters:()Ljava/util/List;
        //   306: dup            
        //   307: ldc_w           "getValueParameters(...)"
        //   310: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   313: invokespecial   kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller$MultiFieldValueClassPrimaryConstructorCaller.<init>:(Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;Ljava/lang/String;Ljava/util/List;)V
        //   316: checkcast       Lkotlin/reflect/jvm/internal/calls/Caller;
        //   319: areturn        
        //   320: aload_0         /* this$0 */
        //   321: invokevirtual   kotlin/reflect/jvm/internal/KFunctionImpl.getContainer:()Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;
        //   324: aload_2         /* jvmSignature */
        //   325: checkcast       Lkotlin/reflect/jvm/internal/JvmFunctionSignature$KotlinFunction;
        //   328: invokevirtual   kotlin/reflect/jvm/internal/JvmFunctionSignature$KotlinFunction.getMethodName:()Ljava/lang/String;
        //   331: aload_2         /* jvmSignature */
        //   332: checkcast       Lkotlin/reflect/jvm/internal/JvmFunctionSignature$KotlinFunction;
        //   335: invokevirtual   kotlin/reflect/jvm/internal/JvmFunctionSignature$KotlinFunction.getMethodDesc:()Ljava/lang/String;
        //   338: invokevirtual   kotlin/reflect/jvm/internal/KDeclarationContainerImpl.findMethodBySignature:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/reflect/Method;
        //   341: checkcast       Ljava/lang/reflect/Member;
        //   344: goto            574
        //   347: aload_2         /* jvmSignature */
        //   348: instanceof      Lkotlin/reflect/jvm/internal/JvmFunctionSignature$JavaMethod;
        //   351: ifeq            374
        //   354: aload_2         /* jvmSignature */
        //   355: checkcast       Lkotlin/reflect/jvm/internal/JvmFunctionSignature$JavaMethod;
        //   358: invokevirtual   kotlin/reflect/jvm/internal/JvmFunctionSignature$JavaMethod.getMethod:()Ljava/lang/reflect/Method;
        //   361: dup            
        //   362: ldc_w           "null cannot be cast to non-null type java.lang.reflect.Member"
        //   365: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   368: checkcast       Ljava/lang/reflect/Member;
        //   371: goto            574
        //   374: aload_2         /* jvmSignature */
        //   375: instanceof      Lkotlin/reflect/jvm/internal/JvmFunctionSignature$JavaConstructor;
        //   378: ifeq            401
        //   381: aload_2         /* jvmSignature */
        //   382: checkcast       Lkotlin/reflect/jvm/internal/JvmFunctionSignature$JavaConstructor;
        //   385: invokevirtual   kotlin/reflect/jvm/internal/JvmFunctionSignature$JavaConstructor.getConstructor:()Ljava/lang/reflect/Constructor;
        //   388: dup            
        //   389: ldc_w           "null cannot be cast to non-null type java.lang.reflect.Member"
        //   392: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   395: checkcast       Ljava/lang/reflect/Member;
        //   398: goto            574
        //   401: aload_2         /* jvmSignature */
        //   402: instanceof      Lkotlin/reflect/jvm/internal/JvmFunctionSignature$FakeJavaAnnotationConstructor;
        //   405: ifeq            566
        //   408: aload_2         /* jvmSignature */
        //   409: checkcast       Lkotlin/reflect/jvm/internal/JvmFunctionSignature$FakeJavaAnnotationConstructor;
        //   412: invokevirtual   kotlin/reflect/jvm/internal/JvmFunctionSignature$FakeJavaAnnotationConstructor.getMethods:()Ljava/util/List;
        //   415: astore_3        /* methods */
        //   416: aload_0         /* this$0 */
        //   417: invokevirtual   kotlin/reflect/jvm/internal/KFunctionImpl.getContainer:()Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;
        //   420: invokevirtual   kotlin/reflect/jvm/internal/KDeclarationContainerImpl.getJClass:()Ljava/lang/Class;
        //   423: aload_3         /* methods */
        //   424: checkcast       Ljava/lang/Iterable;
        //   427: astore          4
        //   429: astore          13
        //   431: iconst_0       
        //   432: istore          $i$f$map
        //   434: aload           $this$map$iv
        //   436: astore          6
        //   438: new             Ljava/util/ArrayList;
        //   441: dup            
        //   442: aload           $this$map$iv
        //   444: bipush          10
        //   446: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   449: invokespecial   java/util/ArrayList.<init>:(I)V
        //   452: checkcast       Ljava/util/Collection;
        //   455: astore          destination$iv$iv
        //   457: iconst_0       
        //   458: istore          $i$f$mapTo
        //   460: aload           $this$mapTo$iv$iv
        //   462: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   467: astore          9
        //   469: aload           9
        //   471: invokeinterface java/util/Iterator.hasNext:()Z
        //   476: ifeq            519
        //   479: aload           9
        //   481: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   486: astore          item$iv$iv
        //   488: aload           destination$iv$iv
        //   490: aload           item$iv$iv
        //   492: checkcast       Ljava/lang/reflect/Method;
        //   495: astore          11
        //   497: astore          14
        //   499: iconst_0       
        //   500: istore          $i$a$-map-KFunctionImpl$caller$2$member$3
        //   502: aload           it
        //   504: invokevirtual   java/lang/reflect/Method.getName:()Ljava/lang/String;
        //   507: aload           14
        //   509: swap           
        //   510: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   515: pop            
        //   516: goto            469
        //   519: aload           destination$iv$iv
        //   521: checkcast       Ljava/util/List;
        //   524: nop            
        //   525: aload           13
        //   527: swap           
        //   528: getstatic       kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$CallMode.POSITIONAL_CALL:Lkotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$CallMode;
        //   531: getstatic       kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$Origin.JAVA:Lkotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$Origin;
        //   534: aload_3         /* methods */
        //   535: astore          22
        //   537: astore          23
        //   539: astore          24
        //   541: astore          25
        //   543: astore          26
        //   545: new             Lkotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller;
        //   548: dup            
        //   549: aload           26
        //   551: aload           25
        //   553: aload           24
        //   555: aload           23
        //   557: aload           22
        //   559: invokespecial   kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller.<init>:(Ljava/lang/Class;Ljava/util/List;Lkotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$CallMode;Lkotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$Origin;Ljava/util/List;)V
        //   562: checkcast       Lkotlin/reflect/jvm/internal/calls/Caller;
        //   565: areturn        
        //   566: new             Lkotlin/NoWhenBranchMatchedException;
        //   569: dup            
        //   570: invokespecial   kotlin/NoWhenBranchMatchedException.<init>:()V
        //   573: athrow         
        //   574: astore_1        /* member */
        //   575: aload_1         /* member */
        //   576: astore_2       
        //   577: aload_2        
        //   578: instanceof      Ljava/lang/reflect/Constructor;
        //   581: ifeq            603
        //   584: aload_0         /* this$0 */
        //   585: aload_1         /* member */
        //   586: checkcast       Ljava/lang/reflect/Constructor;
        //   589: aload_0         /* this$0 */
        //   590: invokevirtual   kotlin/reflect/jvm/internal/KFunctionImpl.getDescriptor:()Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   593: iconst_0       
        //   594: invokespecial   kotlin/reflect/jvm/internal/KFunctionImpl.createConstructorCaller:(Ljava/lang/reflect/Constructor;Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;Z)Lkotlin/reflect/jvm/internal/calls/CallerImpl;
        //   597: checkcast       Lkotlin/reflect/jvm/internal/calls/Caller;
        //   600: goto            729
        //   603: aload_2        
        //   604: instanceof      Ljava/lang/reflect/Method;
        //   607: ifeq            683
        //   610: aload_1         /* member */
        //   611: checkcast       Ljava/lang/reflect/Method;
        //   614: invokevirtual   java/lang/reflect/Method.getModifiers:()I
        //   617: invokestatic    java/lang/reflect/Modifier.isStatic:(I)Z
        //   620: ifne            637
        //   623: aload_0         /* this$0 */
        //   624: aload_1         /* member */
        //   625: checkcast       Ljava/lang/reflect/Method;
        //   628: invokespecial   kotlin/reflect/jvm/internal/KFunctionImpl.createInstanceMethodCaller:(Ljava/lang/reflect/Method;)Lkotlin/reflect/jvm/internal/calls/CallerImpl$Method;
        //   631: checkcast       Lkotlin/reflect/jvm/internal/calls/Caller;
        //   634: goto            729
        //   637: aload_0         /* this$0 */
        //   638: invokevirtual   kotlin/reflect/jvm/internal/KFunctionImpl.getDescriptor:()Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   641: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor.getAnnotations:()Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //   646: invokestatic    kotlin/reflect/jvm/internal/UtilKt.getJVM_STATIC:()Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   649: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations.findAnnotation:(Lkotlin/reflect/jvm/internal/impl/name/FqName;)Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor;
        //   654: ifnull          671
        //   657: aload_0         /* this$0 */
        //   658: aload_1         /* member */
        //   659: checkcast       Ljava/lang/reflect/Method;
        //   662: invokespecial   kotlin/reflect/jvm/internal/KFunctionImpl.createJvmStaticInObjectCaller:(Ljava/lang/reflect/Method;)Lkotlin/reflect/jvm/internal/calls/CallerImpl$Method;
        //   665: checkcast       Lkotlin/reflect/jvm/internal/calls/Caller;
        //   668: goto            729
        //   671: aload_0         /* this$0 */
        //   672: aload_1         /* member */
        //   673: checkcast       Ljava/lang/reflect/Method;
        //   676: iconst_0       
        //   677: invokespecial   kotlin/reflect/jvm/internal/KFunctionImpl.createStaticMethodCaller:(Ljava/lang/reflect/Method;Z)Lkotlin/reflect/jvm/internal/calls/Caller;
        //   680: goto            729
        //   683: new             Lkotlin/reflect/jvm/internal/KotlinReflectionInternalError;
        //   686: dup            
        //   687: new             Ljava/lang/StringBuilder;
        //   690: dup            
        //   691: invokespecial   java/lang/StringBuilder.<init>:()V
        //   694: ldc_w           "Could not compute caller for function: "
        //   697: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   700: aload_0         /* this$0 */
        //   701: invokevirtual   kotlin/reflect/jvm/internal/KFunctionImpl.getDescriptor:()Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   704: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   707: ldc_w           " (member = "
        //   710: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   713: aload_1         /* member */
        //   714: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   717: bipush          41
        //   719: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   722: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   725: invokespecial   kotlin/reflect/jvm/internal/KotlinReflectionInternalError.<init>:(Ljava/lang/String;)V
        //   728: athrow         
        //   729: aload_0         /* this$0 */
        //   730: invokevirtual   kotlin/reflect/jvm/internal/KFunctionImpl.getDescriptor:()Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   733: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;
        //   736: iconst_0       
        //   737: iconst_2       
        //   738: aconst_null    
        //   739: invokestatic    kotlin/reflect/jvm/internal/calls/ValueClassAwareCallerKt.createValueClassAwareCallerIfNeeded$default:(Lkotlin/reflect/jvm/internal/calls/Caller;Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;ZILjava/lang/Object;)Lkotlin/reflect/jvm/internal/calls/Caller;
        //   742: areturn        
        //    StackMapTable: 00 13 FF 00 4E 00 0E 00 00 00 00 00 00 07 01 26 00 07 01 2F 00 00 00 00 07 01 A3 00 00 FF 00 37 00 0E 00 00 00 00 00 00 07 01 26 00 00 00 00 00 00 07 01 A3 00 00 FF 00 39 00 03 07 00 02 00 07 00 63 00 00 13 3C 40 01 2D 1A 1A 1A FF 00 43 00 0E 00 00 00 07 02 95 00 00 00 07 01 26 00 07 01 2F 00 00 00 07 01 A3 00 00 FF 00 31 00 0E 00 00 00 07 02 95 00 00 00 07 01 26 00 00 00 00 00 07 01 A3 00 00 FF 00 2E 00 00 00 00 FF 00 07 00 01 07 00 02 00 01 07 01 52 FD 00 1C 07 01 52 07 01 52 FA 00 21 21 0B FF 00 2D 00 01 07 00 02 00 01 07 01 1B
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private static final Caller defaultCaller_delegate$lambda$10(final KFunctionImpl this$0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: aload_0         /* this$0 */
        //     4: invokevirtual   kotlin/reflect/jvm/internal/KFunctionImpl.getDescriptor:()Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //     7: invokevirtual   kotlin/reflect/jvm/internal/RuntimeTypeMapper.mapSignature:(Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;)Lkotlin/reflect/jvm/internal/JvmFunctionSignature;
        //    10: astore_2        /* jvmSignature */
        //    11: aload_2         /* jvmSignature */
        //    12: instanceof      Lkotlin/reflect/jvm/internal/JvmFunctionSignature$KotlinFunction;
        //    15: ifeq            244
        //    18: aload_0         /* this$0 */
        //    19: astore          $this$defaultCaller_delegate_u24lambda_u2410_u24lambda_u247
        //    21: iconst_0       
        //    22: istore          $i$a$-run-KFunctionImpl$defaultCaller$2$member$1
        //    24: aload           $this$defaultCaller_delegate_u24lambda_u2410_u24lambda_u247
        //    26: invokevirtual   kotlin/reflect/jvm/internal/KFunctionImpl.getDescriptor:()Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //    29: astore          it
        //    31: iconst_0       
        //    32: istore          $i$a$-let-KFunctionImpl$defaultCaller$2$member$1$1
        //    34: aload           it
        //    36: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor.getContainingDeclaration:()Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //    41: dup            
        //    42: ldc_w           "getContainingDeclaration(...)"
        //    45: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    48: invokestatic    kotlin/reflect/jvm/internal/impl/resolve/InlineClassesUtilsKt.isMultiFieldValueClass:(Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;)Z
        //    51: ifeq            79
        //    54: aload           it
        //    56: instanceof      Lkotlin/reflect/jvm/internal/impl/descriptors/ConstructorDescriptor;
        //    59: ifeq            79
        //    62: aload           it
        //    64: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ConstructorDescriptor;
        //    67: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ConstructorDescriptor.isPrimary:()Z
        //    72: ifeq            79
        //    75: iconst_1       
        //    76: goto            80
        //    79: iconst_0       
        //    80: nop            
        //    81: ifeq            121
        //    84: new             Lkotlin/reflect/jvm/internal/KotlinReflectionInternalError;
        //    87: dup            
        //    88: new             Ljava/lang/StringBuilder;
        //    91: dup            
        //    92: invokespecial   java/lang/StringBuilder.<init>:()V
        //    95: aload           $this$defaultCaller_delegate_u24lambda_u2410_u24lambda_u247
        //    97: invokevirtual   kotlin/reflect/jvm/internal/KFunctionImpl.getDescriptor:()Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   100: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor.getContainingDeclaration:()Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //   105: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   108: ldc_w           " cannot have default arguments"
        //   111: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   114: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   117: invokespecial   kotlin/reflect/jvm/internal/KotlinReflectionInternalError.<init>:(Ljava/lang/String;)V
        //   120: athrow         
        //   121: aload           $this$defaultCaller_delegate_u24lambda_u2410_u24lambda_u247
        //   123: aload           $this$defaultCaller_delegate_u24lambda_u2410_u24lambda_u247
        //   125: invokevirtual   kotlin/reflect/jvm/internal/KFunctionImpl.getDescriptor:()Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   128: invokespecial   kotlin/reflect/jvm/internal/KFunctionImpl.getFunctionWithDefaultParametersForValueClassOverride:(Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;)Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   131: dup            
        //   132: ifnull          185
        //   135: astore          defaultImplsFunction
        //   137: iconst_0       
        //   138: istore          $i$a$-let-KFunctionImpl$defaultCaller$2$member$1$2
        //   140: getstatic       kotlin/reflect/jvm/internal/RuntimeTypeMapper.INSTANCE:Lkotlin/reflect/jvm/internal/RuntimeTypeMapper;
        //   143: aload           defaultImplsFunction
        //   145: invokevirtual   kotlin/reflect/jvm/internal/RuntimeTypeMapper.mapSignature:(Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;)Lkotlin/reflect/jvm/internal/JvmFunctionSignature;
        //   148: dup            
        //   149: ldc_w           "null cannot be cast to non-null type kotlin.reflect.jvm.internal.JvmFunctionSignature.KotlinFunction"
        //   152: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   155: checkcast       Lkotlin/reflect/jvm/internal/JvmFunctionSignature$KotlinFunction;
        //   158: astore          replacingJvmSignature
        //   160: aload           $this$defaultCaller_delegate_u24lambda_u2410_u24lambda_u247
        //   162: invokevirtual   kotlin/reflect/jvm/internal/KFunctionImpl.getContainer:()Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;
        //   165: aload           replacingJvmSignature
        //   167: invokevirtual   kotlin/reflect/jvm/internal/JvmFunctionSignature$KotlinFunction.getMethodName:()Ljava/lang/String;
        //   170: aload           replacingJvmSignature
        //   172: invokevirtual   kotlin/reflect/jvm/internal/JvmFunctionSignature$KotlinFunction.getMethodDesc:()Ljava/lang/String;
        //   175: iconst_1       
        //   176: invokevirtual   kotlin/reflect/jvm/internal/KDeclarationContainerImpl.findDefaultMethod:(Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/reflect/Method;
        //   179: checkcast       Ljava/lang/reflect/Member;
        //   182: goto            241
        //   185: pop            
        //   186: aload           $this$defaultCaller_delegate_u24lambda_u2410_u24lambda_u247
        //   188: invokevirtual   kotlin/reflect/jvm/internal/KFunctionImpl.getContainer:()Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;
        //   191: aload_2         /* jvmSignature */
        //   192: checkcast       Lkotlin/reflect/jvm/internal/JvmFunctionSignature$KotlinFunction;
        //   195: invokevirtual   kotlin/reflect/jvm/internal/JvmFunctionSignature$KotlinFunction.getMethodName:()Ljava/lang/String;
        //   198: aload_2         /* jvmSignature */
        //   199: checkcast       Lkotlin/reflect/jvm/internal/JvmFunctionSignature$KotlinFunction;
        //   202: invokevirtual   kotlin/reflect/jvm/internal/JvmFunctionSignature$KotlinFunction.getMethodDesc:()Ljava/lang/String;
        //   205: aload           $this$defaultCaller_delegate_u24lambda_u2410_u24lambda_u247
        //   207: invokevirtual   kotlin/reflect/jvm/internal/KFunctionImpl.getCaller:()Lkotlin/reflect/jvm/internal/calls/Caller;
        //   210: invokeinterface kotlin/reflect/jvm/internal/calls/Caller.getMember:()Ljava/lang/reflect/Member;
        //   215: dup            
        //   216: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   219: invokeinterface java/lang/reflect/Member.getModifiers:()I
        //   224: invokestatic    java/lang/reflect/Modifier.isStatic:(I)Z
        //   227: ifne            234
        //   230: iconst_1       
        //   231: goto            235
        //   234: iconst_0       
        //   235: invokevirtual   kotlin/reflect/jvm/internal/KDeclarationContainerImpl.findDefaultMethod:(Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/reflect/Method;
        //   238: checkcast       Ljava/lang/reflect/Member;
        //   241: goto            611
        //   244: aload_2         /* jvmSignature */
        //   245: instanceof      Lkotlin/reflect/jvm/internal/JvmFunctionSignature$KotlinConstructor;
        //   248: ifeq            445
        //   251: aload_0         /* this$0 */
        //   252: invokevirtual   kotlin/reflect/jvm/internal/KFunctionImpl.isAnnotationConstructor:()Z
        //   255: ifeq            425
        //   258: aload_0         /* this$0 */
        //   259: invokevirtual   kotlin/reflect/jvm/internal/KFunctionImpl.getContainer:()Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;
        //   262: invokevirtual   kotlin/reflect/jvm/internal/KDeclarationContainerImpl.getJClass:()Ljava/lang/Class;
        //   265: aload_0         /* this$0 */
        //   266: invokevirtual   kotlin/reflect/jvm/internal/KFunctionImpl.getParameters:()Ljava/util/List;
        //   269: checkcast       Ljava/lang/Iterable;
        //   272: astore_3       
        //   273: astore          13
        //   275: iconst_0       
        //   276: istore          $i$f$map
        //   278: aload_3         /* $this$map$iv */
        //   279: astore          5
        //   281: new             Ljava/util/ArrayList;
        //   284: dup            
        //   285: aload_3         /* $this$map$iv */
        //   286: bipush          10
        //   288: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   291: invokespecial   java/util/ArrayList.<init>:(I)V
        //   294: checkcast       Ljava/util/Collection;
        //   297: astore          destination$iv$iv
        //   299: iconst_0       
        //   300: istore          $i$f$mapTo
        //   302: aload           $this$mapTo$iv$iv
        //   304: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   309: astore          8
        //   311: aload           8
        //   313: invokeinterface java/util/Iterator.hasNext:()Z
        //   318: ifeq            367
        //   321: aload           8
        //   323: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   328: astore          item$iv$iv
        //   330: aload           destination$iv$iv
        //   332: aload           item$iv$iv
        //   334: checkcast       Lkotlin/reflect/KParameter;
        //   337: astore          10
        //   339: astore          14
        //   341: iconst_0       
        //   342: istore          $i$a$-map-KFunctionImpl$defaultCaller$2$member$2
        //   344: aload           it
        //   346: invokeinterface kotlin/reflect/KParameter.getName:()Ljava/lang/String;
        //   351: dup            
        //   352: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   355: aload           14
        //   357: swap           
        //   358: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   363: pop            
        //   364: goto            311
        //   367: aload           destination$iv$iv
        //   369: checkcast       Ljava/util/List;
        //   372: nop            
        //   373: aload           13
        //   375: swap           
        //   376: getstatic       kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$CallMode.CALL_BY_NAME:Lkotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$CallMode;
        //   379: getstatic       kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$Origin.KOTLIN:Lkotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$Origin;
        //   382: aconst_null    
        //   383: bipush          16
        //   385: aconst_null    
        //   386: astore          15
        //   388: istore          16
        //   390: astore          17
        //   392: astore          18
        //   394: astore          19
        //   396: astore          20
        //   398: astore          21
        //   400: new             Lkotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller;
        //   403: dup            
        //   404: aload           21
        //   406: aload           20
        //   408: aload           19
        //   410: aload           18
        //   412: aload           17
        //   414: iload           16
        //   416: aload           15
        //   418: invokespecial   kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller.<init>:(Ljava/lang/Class;Ljava/util/List;Lkotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$CallMode;Lkotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$Origin;Ljava/util/List;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
        //   421: checkcast       Lkotlin/reflect/jvm/internal/calls/Caller;
        //   424: areturn        
        //   425: aload_0         /* this$0 */
        //   426: invokevirtual   kotlin/reflect/jvm/internal/KFunctionImpl.getContainer:()Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;
        //   429: aload_2         /* jvmSignature */
        //   430: checkcast       Lkotlin/reflect/jvm/internal/JvmFunctionSignature$KotlinConstructor;
        //   433: invokevirtual   kotlin/reflect/jvm/internal/JvmFunctionSignature$KotlinConstructor.getConstructorDesc:()Ljava/lang/String;
        //   436: invokevirtual   kotlin/reflect/jvm/internal/KDeclarationContainerImpl.findDefaultConstructor:(Ljava/lang/String;)Ljava/lang/reflect/Constructor;
        //   439: checkcast       Ljava/lang/reflect/Member;
        //   442: goto            611
        //   445: aload_2         /* jvmSignature */
        //   446: instanceof      Lkotlin/reflect/jvm/internal/JvmFunctionSignature$FakeJavaAnnotationConstructor;
        //   449: ifeq            610
        //   452: aload_2         /* jvmSignature */
        //   453: checkcast       Lkotlin/reflect/jvm/internal/JvmFunctionSignature$FakeJavaAnnotationConstructor;
        //   456: invokevirtual   kotlin/reflect/jvm/internal/JvmFunctionSignature$FakeJavaAnnotationConstructor.getMethods:()Ljava/util/List;
        //   459: astore_3        /* methods */
        //   460: aload_0         /* this$0 */
        //   461: invokevirtual   kotlin/reflect/jvm/internal/KFunctionImpl.getContainer:()Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;
        //   464: invokevirtual   kotlin/reflect/jvm/internal/KDeclarationContainerImpl.getJClass:()Ljava/lang/Class;
        //   467: aload_3         /* methods */
        //   468: checkcast       Ljava/lang/Iterable;
        //   471: astore          4
        //   473: astore          13
        //   475: iconst_0       
        //   476: istore          $i$f$map
        //   478: aload           $this$map$iv
        //   480: astore          6
        //   482: new             Ljava/util/ArrayList;
        //   485: dup            
        //   486: aload           $this$map$iv
        //   488: bipush          10
        //   490: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   493: invokespecial   java/util/ArrayList.<init>:(I)V
        //   496: checkcast       Ljava/util/Collection;
        //   499: astore          destination$iv$iv
        //   501: iconst_0       
        //   502: istore          $i$f$mapTo
        //   504: aload           $this$mapTo$iv$iv
        //   506: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   511: astore          9
        //   513: aload           9
        //   515: invokeinterface java/util/Iterator.hasNext:()Z
        //   520: ifeq            563
        //   523: aload           9
        //   525: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   530: astore          item$iv$iv
        //   532: aload           destination$iv$iv
        //   534: aload           item$iv$iv
        //   536: checkcast       Ljava/lang/reflect/Method;
        //   539: astore          11
        //   541: astore          14
        //   543: iconst_0       
        //   544: istore          $i$a$-map-KFunctionImpl$defaultCaller$2$member$3
        //   546: aload           it
        //   548: invokevirtual   java/lang/reflect/Method.getName:()Ljava/lang/String;
        //   551: aload           14
        //   553: swap           
        //   554: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   559: pop            
        //   560: goto            513
        //   563: aload           destination$iv$iv
        //   565: checkcast       Ljava/util/List;
        //   568: nop            
        //   569: aload           13
        //   571: swap           
        //   572: getstatic       kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$CallMode.CALL_BY_NAME:Lkotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$CallMode;
        //   575: getstatic       kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$Origin.JAVA:Lkotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$Origin;
        //   578: aload_3         /* methods */
        //   579: astore          22
        //   581: astore          23
        //   583: astore          24
        //   585: astore          25
        //   587: astore          26
        //   589: new             Lkotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller;
        //   592: dup            
        //   593: aload           26
        //   595: aload           25
        //   597: aload           24
        //   599: aload           23
        //   601: aload           22
        //   603: invokespecial   kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller.<init>:(Ljava/lang/Class;Ljava/util/List;Lkotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$CallMode;Lkotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$Origin;Ljava/util/List;)V
        //   606: checkcast       Lkotlin/reflect/jvm/internal/calls/Caller;
        //   609: areturn        
        //   610: aconst_null    
        //   611: astore_1        /* member */
        //   612: aload_1         /* member */
        //   613: astore_3       
        //   614: aload_3        
        //   615: instanceof      Ljava/lang/reflect/Constructor;
        //   618: ifeq            640
        //   621: aload_0         /* this$0 */
        //   622: aload_1         /* member */
        //   623: checkcast       Ljava/lang/reflect/Constructor;
        //   626: aload_0         /* this$0 */
        //   627: invokevirtual   kotlin/reflect/jvm/internal/KFunctionImpl.getDescriptor:()Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   630: iconst_1       
        //   631: invokespecial   kotlin/reflect/jvm/internal/KFunctionImpl.createConstructorCaller:(Ljava/lang/reflect/Constructor;Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;Z)Lkotlin/reflect/jvm/internal/calls/CallerImpl;
        //   634: checkcast       Lkotlin/reflect/jvm/internal/calls/Caller;
        //   637: goto            729
        //   640: aload_3        
        //   641: instanceof      Ljava/lang/reflect/Method;
        //   644: ifeq            728
        //   647: aload_0         /* this$0 */
        //   648: invokevirtual   kotlin/reflect/jvm/internal/KFunctionImpl.getDescriptor:()Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   651: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor.getAnnotations:()Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //   656: invokestatic    kotlin/reflect/jvm/internal/UtilKt.getJVM_STATIC:()Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   659: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations.findAnnotation:(Lkotlin/reflect/jvm/internal/impl/name/FqName;)Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor;
        //   664: ifnull          708
        //   667: aload_0         /* this$0 */
        //   668: invokevirtual   kotlin/reflect/jvm/internal/KFunctionImpl.getDescriptor:()Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   671: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor.getContainingDeclaration:()Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //   676: dup            
        //   677: ldc_w           "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor"
        //   680: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   683: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //   686: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.isCompanionObject:()Z
        //   691: ifne            708
        //   694: aload_0         /* this$0 */
        //   695: aload_1         /* member */
        //   696: checkcast       Ljava/lang/reflect/Method;
        //   699: invokespecial   kotlin/reflect/jvm/internal/KFunctionImpl.createJvmStaticInObjectCaller:(Ljava/lang/reflect/Method;)Lkotlin/reflect/jvm/internal/calls/CallerImpl$Method;
        //   702: checkcast       Lkotlin/reflect/jvm/internal/calls/Caller;
        //   705: goto            729
        //   708: aload_0         /* this$0 */
        //   709: aload_1         /* member */
        //   710: checkcast       Ljava/lang/reflect/Method;
        //   713: aload_0         /* this$0 */
        //   714: invokevirtual   kotlin/reflect/jvm/internal/KFunctionImpl.getCaller:()Lkotlin/reflect/jvm/internal/calls/Caller;
        //   717: invokeinterface kotlin/reflect/jvm/internal/calls/Caller.isBoundInstanceCallWithValueClasses:()Z
        //   722: invokespecial   kotlin/reflect/jvm/internal/KFunctionImpl.createStaticMethodCaller:(Ljava/lang/reflect/Method;Z)Lkotlin/reflect/jvm/internal/calls/Caller;
        //   725: goto            729
        //   728: aconst_null    
        //   729: astore_2       
        //   730: aload_2        
        //   731: ifnull          749
        //   734: aload_2        
        //   735: aload_0         /* this$0 */
        //   736: invokevirtual   kotlin/reflect/jvm/internal/KFunctionImpl.getDescriptor:()Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   739: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;
        //   742: iconst_1       
        //   743: invokestatic    kotlin/reflect/jvm/internal/calls/ValueClassAwareCallerKt.createValueClassAwareCallerIfNeeded:(Lkotlin/reflect/jvm/internal/calls/Caller;Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;Z)Lkotlin/reflect/jvm/internal/calls/Caller;
        //   746: goto            750
        //   749: aconst_null    
        //   750: areturn        
        //    StackMapTable: 00 16 FF 00 4F 00 05 07 00 02 00 07 00 63 00 07 00 02 00 00 40 01 28 F7 00 3F 07 00 EF FF 00 30 00 01 07 00 02 00 03 07 01 EF 07 01 F3 07 01 F3 FF 00 00 00 01 07 00 02 00 04 07 01 EF 07 01 F3 07 01 F3 01 45 07 01 52 FD 00 02 00 07 00 63 FF 00 42 00 0E 00 00 00 00 00 00 07 01 26 00 07 01 2F 00 00 00 00 07 01 A3 00 00 FF 00 37 00 0E 00 00 00 00 00 00 07 01 26 00 00 00 00 00 00 07 01 A3 00 00 FF 00 39 00 03 07 00 02 00 07 00 63 00 00 13 FF 00 43 00 0E 00 00 00 07 02 95 00 00 00 07 01 26 00 07 01 2F 00 00 00 07 01 A3 00 00 FF 00 31 00 0E 00 00 00 07 02 95 00 00 00 07 01 26 00 00 00 00 00 07 01 A3 00 00 FF 00 2E 00 01 07 00 02 00 00 40 07 01 52 FE 00 1C 07 01 52 00 07 01 52 F9 00 43 FA 00 13 40 07 01 1B FA 00 13 40 07 01 1B
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    static {
        $$delegatedProperties = new KProperty[] { Reflection.property1(new PropertyReference1Impl(KFunctionImpl.class, "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;", 0)) };
    }
}
