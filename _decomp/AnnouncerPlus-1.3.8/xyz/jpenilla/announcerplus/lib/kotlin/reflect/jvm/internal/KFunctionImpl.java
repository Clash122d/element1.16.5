// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.PropertyReference1Impl;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Reflection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KDeclarationContainer;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.PropertyReference1;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.calls.CallerKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.jvm.InlineClassManglingRulesKt;
import java.lang.reflect.Constructor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.calls.CallerImpl;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.InlineClassesUtilsKt;
import java.lang.reflect.Method;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.calls.ValueClassAwareCallerKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.calls.Caller;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.CallableReference;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.LazyThreadSafetyMode;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.Lazy;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KProperty;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KFunction;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.FunctionBase;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0000\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00032\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00042\u00020\u0005B7\b\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000e\u0010\u000fB+\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000e\u0010\u0011B\u0019\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\u0012\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u0013J\u0012\u0010(\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0012\u001a\u00020\fH\u0002J\u0010\u0010+\u001a\u00020\u00172\u0006\u0010,\u001a\u00020-H\u0002J\u0010\u0010.\u001a\u00020/2\u0006\u0010,\u001a\u00020-H\u0002J\u0010\u00100\u001a\u00020/2\u0006\u0010,\u001a\u00020-H\u0002J\u0010\u00101\u001a\u00020/2\u0006\u0010,\u001a\u00020-H\u0002J.\u00102\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u000304032\n\u0010,\u001a\u0006\u0012\u0002\b\u0003042\u0006\u0010\u0012\u001a\u00020\f2\u0006\u00105\u001a\u00020\u0017H\u0002J\u0013\u0010?\u001a\u00020\u00172\b\u0010@\u001a\u0004\u0018\u00010\u0002H\u0096\u0002J\b\u0010A\u001a\u000207H\u0016J\b\u0010B\u001a\u00020\tH\u0016R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u0002X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0018R\u001b\u0010\u0012\u001a\u00020\f8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\b\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u001f\u0010\u001f\u001a\u0006\u0012\u0002\b\u00030 8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b!\u0010\"R!\u0010%\u001a\b\u0012\u0002\b\u0003\u0018\u00010 8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b'\u0010$\u001a\u0004\b&\u0010\"R\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*R\u0014\u00106\u001a\u0002078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b8\u00109R\u0014\u0010:\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b:\u0010\u0018R\u0014\u0010;\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b;\u0010\u0018R\u0014\u0010<\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b<\u0010\u0018R\u0014\u0010=\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b=\u0010\u0018R\u0014\u0010>\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b>\u0010\u0018¨\u0006C" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KFunctionImpl;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KCallableImpl;", "", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KFunction;", "Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/FunctionBase;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/FunctionWithAllInvokes;", "container", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "name", "", "signature", "descriptorInitialValue", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;", "rawBoundReceiver", "<init>", "(Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;Ljava/lang/String;Ljava/lang/String;Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;Ljava/lang/Object;)V", "boundReceiver", "(Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "descriptor", "(Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;)V", "getContainer", "()Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "isBound", "", "()Z", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;", "descriptor$delegate", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;", "getName", "()Ljava/lang/String;", "caller", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/Caller;", "getCaller", "()Lkotlin/reflect/jvm/internal/calls/Caller;", "caller$delegate", "Lxyz/jpenilla/announcerplus/lib/kotlin/Lazy;", "defaultCaller", "getDefaultCaller", "defaultCaller$delegate", "getFunctionWithDefaultParametersForValueClassOverride", "getBoundReceiver", "()Ljava/lang/Object;", "useBoxedBoundReceiver", "member", "Ljava/lang/reflect/Method;", "createStaticMethodCaller", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl$Method;", "createJvmStaticInObjectCaller", "createInstanceMethodCaller", "createConstructorCaller", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl;", "Ljava/lang/reflect/Constructor;", "isDefault", "arity", "", "getArity", "()I", "isInline", "isExternal", "isOperator", "isInfix", "isSuspend", "equals", "other", "hashCode", "toString", "xyz.jpenilla.announcerplus.lib.kotlin-reflection" })
@SourceDebugExtension({ "SMAP\nKFunctionImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KFunctionImpl.kt\nkotlin/reflect/jvm/internal/KFunctionImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,231:1\n2632#2,3:232\n1755#2,3:236\n1557#2:240\n1628#2,3:241\n1557#2:245\n1628#2,3:246\n1557#2:249\n1628#2,3:250\n1557#2:253\n1628#2,3:254\n183#3:235\n184#3:239\n1#4:244\n*S KotlinDebug\n*F\n+ 1 KFunctionImpl.kt\nkotlin/reflect/jvm/internal/KFunctionImpl\n*L\n156#1:232,3\n163#1:236,3\n72#1:240\n72#1:241,3\n87#1:245\n87#1:246,3\n123#1:249\n123#1:250,3\n128#1:253\n128#1:254,3\n163#1:235\n163#1:239\n*E\n" })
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
        //     1: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor.getValueParameters:()Ljava/util/List;
        //     6: dup            
        //     7: ldc_w           "getValueParameters(...)"
        //    10: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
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
        //    71: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor;
        //    74: astore          it
        //    76: iconst_0       
        //    77: istore          $i$a$-none-KFunctionImpl$getFunctionWithDefaultParametersForValueClassOverride$1
        //    79: aload           it
        //    81: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor.declaresDefaultValue:()Z
        //    86: ifeq            50
        //    89: iconst_0       
        //    90: goto            94
        //    93: iconst_1       
        //    94: ifeq            317
        //    97: aload_1         /* descriptor */
        //    98: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor.getContainingDeclaration:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //   103: dup            
        //   104: ldc_w           "getContainingDeclaration(...)"
        //   107: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   110: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/InlineClassesUtilsKt.isValueClass:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;)Z
        //   113: ifeq            317
        //   116: aload_0         /* this */
        //   117: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KFunctionImpl.getCaller:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/Caller;
        //   120: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/Caller.getMember:()Ljava/lang/reflect/Member;
        //   125: dup            
        //   126: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   129: invokeinterface java/lang/reflect/Member.getModifiers:()I
        //   134: invokestatic    java/lang/reflect/Modifier.isStatic:(I)Z
        //   137: ifeq            317
        //   140: aload_1         /* descriptor */
        //   141: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;
        //   144: iconst_0       
        //   145: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/descriptorUtil/DescriptorUtilsKt.overriddenTreeAsSequence:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;Z)Lxyz/jpenilla/announcerplus/lib/kotlin/sequences/Sequence;
        //   148: astore_3       
        //   149: nop            
        //   150: iconst_0       
        //   151: istore          $i$f$firstOrNull
        //   153: aload_3         /* $this$firstOrNull$iv */
        //   154: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/sequences/Sequence.iterator:()Ljava/util/Iterator;
        //   159: astore          5
        //   161: aload           5
        //   163: invokeinterface java/util/Iterator.hasNext:()Z
        //   168: ifeq            299
        //   171: aload           5
        //   173: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   178: astore          element$iv
        //   180: aload           element$iv
        //   182: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;
        //   185: astore          function
        //   187: iconst_0       
        //   188: istore          $i$a$-firstOrNull-KFunctionImpl$getFunctionWithDefaultParametersForValueClassOverride$2
        //   190: aload           function
        //   192: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor.getValueParameters:()Ljava/util/List;
        //   197: dup            
        //   198: ldc_w           "getValueParameters(...)"
        //   201: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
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
        //   267: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor;
        //   270: astore          it
        //   272: iconst_0       
        //   273: istore          $i$a$-any-KFunctionImpl$getFunctionWithDefaultParametersForValueClassOverride$2$1
        //   275: aload           it
        //   277: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor.declaresDefaultValue:()Z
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
        //   302: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   305: ifeq            315
        //   308: aload_2        
        //   309: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   312: goto            316
        //   315: aconst_null    
        //   316: areturn        
        //   317: aconst_null    
        //   318: areturn        
        //    StackMapTable: 00 0E FC 00 2A 07 01 26 FF 00 07 00 05 07 00 02 07 00 F0 00 00 07 01 31 00 00 F8 00 2A 40 01 FF 00 42 00 06 00 00 00 00 00 07 01 31 00 00 FF 00 4B 00 0A 00 00 00 00 00 07 01 31 07 01 6B 00 00 07 01 26 00 00 FF 00 08 00 0C 00 00 00 00 00 07 01 31 07 01 6B 00 00 00 00 07 01 31 00 00 FF 00 2A 00 07 00 00 00 00 00 07 01 31 07 01 6B 00 00 40 01 FF 00 08 00 00 00 00 40 07 01 6B 0E 40 07 00 F0 00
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
    
    private final CallerImpl.Method createStaticMethodCaller(final Method member) {
        return this.isBound() ? new CallerImpl.Method.BoundStatic(member, this.useBoxedBoundReceiver(member) ? this.rawBoundReceiver : this.getBoundReceiver()) : ((CallerImpl.Method)new CallerImpl.Method.Static(member));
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
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($name, "$name");
        return this$0.getContainer().findFunctionDescriptor($name, this$0.signature);
    }
    
    private static final Caller caller_delegate$lambda$4(final KFunctionImpl this$0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "this$0"
        //     4: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/RuntimeTypeMapper.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/RuntimeTypeMapper;
        //    10: aload_0         /* this$0 */
        //    11: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KFunctionImpl.getDescriptor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //    14: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/RuntimeTypeMapper.mapSignature:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/JvmFunctionSignature;
        //    17: astore_2        /* jvmSignature */
        //    18: aload_2         /* jvmSignature */
        //    19: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/JvmFunctionSignature$KotlinConstructor;
        //    22: ifeq            219
        //    25: aload_0         /* this$0 */
        //    26: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KFunctionImpl.isAnnotationConstructor:()Z
        //    29: ifeq            199
        //    32: aload_0         /* this$0 */
        //    33: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KFunctionImpl.getContainer:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KDeclarationContainerImpl;
        //    36: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KDeclarationContainerImpl.getJClass:()Ljava/lang/Class;
        //    39: aload_0         /* this$0 */
        //    40: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KFunctionImpl.getParameters:()Ljava/util/List;
        //    43: checkcast       Ljava/lang/Iterable;
        //    46: astore_3       
        //    47: astore          13
        //    49: iconst_0       
        //    50: istore          $i$f$map
        //    52: aload_3         /* $this$map$iv */
        //    53: astore          5
        //    55: new             Ljava/util/ArrayList;
        //    58: dup            
        //    59: aload_3         /* $this$map$iv */
        //    60: bipush          10
        //    62: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    65: invokespecial   java/util/ArrayList.<init>:(I)V
        //    68: checkcast       Ljava/util/Collection;
        //    71: astore          destination$iv$iv
        //    73: iconst_0       
        //    74: istore          $i$f$mapTo
        //    76: aload           $this$mapTo$iv$iv
        //    78: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    83: astore          8
        //    85: aload           8
        //    87: invokeinterface java/util/Iterator.hasNext:()Z
        //    92: ifeq            141
        //    95: aload           8
        //    97: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   102: astore          item$iv$iv
        //   104: aload           destination$iv$iv
        //   106: aload           item$iv$iv
        //   108: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KParameter;
        //   111: astore          10
        //   113: astore          14
        //   115: iconst_0       
        //   116: istore          $i$a$-map-KFunctionImpl$caller$2$member$1
        //   118: aload           it
        //   120: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/KParameter.getName:()Ljava/lang/String;
        //   125: dup            
        //   126: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   129: aload           14
        //   131: swap           
        //   132: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   137: pop            
        //   138: goto            85
        //   141: aload           destination$iv$iv
        //   143: checkcast       Ljava/util/List;
        //   146: nop            
        //   147: aload           13
        //   149: swap           
        //   150: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$CallMode.POSITIONAL_CALL:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$CallMode;
        //   153: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$Origin.KOTLIN:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$Origin;
        //   156: aconst_null    
        //   157: bipush          16
        //   159: aconst_null    
        //   160: astore          15
        //   162: istore          16
        //   164: astore          17
        //   166: astore          18
        //   168: astore          19
        //   170: astore          20
        //   172: astore          21
        //   174: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller;
        //   177: dup            
        //   178: aload           21
        //   180: aload           20
        //   182: aload           19
        //   184: aload           18
        //   186: aload           17
        //   188: iload           16
        //   190: aload           15
        //   192: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller.<init>:(Ljava/lang/Class;Ljava/util/List;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$CallMode;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$Origin;Ljava/util/List;ILxyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/DefaultConstructorMarker;)V
        //   195: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/Caller;
        //   198: areturn        
        //   199: aload_0         /* this$0 */
        //   200: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KFunctionImpl.getContainer:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KDeclarationContainerImpl;
        //   203: aload_2         /* jvmSignature */
        //   204: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/JvmFunctionSignature$KotlinConstructor;
        //   207: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/JvmFunctionSignature$KotlinConstructor.getConstructorDesc:()Ljava/lang/String;
        //   210: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KDeclarationContainerImpl.findConstructorBySignature:(Ljava/lang/String;)Ljava/lang/reflect/Constructor;
        //   213: checkcast       Ljava/lang/reflect/Member;
        //   216: goto            581
        //   219: aload_2         /* jvmSignature */
        //   220: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/JvmFunctionSignature$KotlinFunction;
        //   223: ifeq            354
        //   226: aload_0         /* this$0 */
        //   227: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KFunctionImpl.getDescriptor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   230: astore          it
        //   232: iconst_0       
        //   233: istore          $i$a$-let-KFunctionImpl$caller$2$member$2
        //   235: aload           it
        //   237: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor.getContainingDeclaration:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //   242: dup            
        //   243: ldc_w           "getContainingDeclaration(...)"
        //   246: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   249: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/InlineClassesUtilsKt.isMultiFieldValueClass:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;)Z
        //   252: ifeq            280
        //   255: aload           it
        //   257: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ConstructorDescriptor;
        //   260: ifeq            280
        //   263: aload           it
        //   265: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ConstructorDescriptor;
        //   268: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ConstructorDescriptor.isPrimary:()Z
        //   273: ifeq            280
        //   276: iconst_1       
        //   277: goto            281
        //   280: iconst_0       
        //   281: nop            
        //   282: ifeq            327
        //   285: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller$MultiFieldValueClassPrimaryConstructorCaller;
        //   288: dup            
        //   289: aload_0         /* this$0 */
        //   290: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KFunctionImpl.getDescriptor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   293: aload_0         /* this$0 */
        //   294: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KFunctionImpl.getContainer:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KDeclarationContainerImpl;
        //   297: aload_2         /* jvmSignature */
        //   298: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/JvmFunctionSignature$KotlinFunction;
        //   301: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/JvmFunctionSignature$KotlinFunction.getMethodDesc:()Ljava/lang/String;
        //   304: aload_0         /* this$0 */
        //   305: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KFunctionImpl.getDescriptor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   308: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor.getValueParameters:()Ljava/util/List;
        //   313: dup            
        //   314: ldc_w           "getValueParameters(...)"
        //   317: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   320: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller$MultiFieldValueClassPrimaryConstructorCaller.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KDeclarationContainerImpl;Ljava/lang/String;Ljava/util/List;)V
        //   323: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/Caller;
        //   326: areturn        
        //   327: aload_0         /* this$0 */
        //   328: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KFunctionImpl.getContainer:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KDeclarationContainerImpl;
        //   331: aload_2         /* jvmSignature */
        //   332: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/JvmFunctionSignature$KotlinFunction;
        //   335: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/JvmFunctionSignature$KotlinFunction.getMethodName:()Ljava/lang/String;
        //   338: aload_2         /* jvmSignature */
        //   339: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/JvmFunctionSignature$KotlinFunction;
        //   342: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/JvmFunctionSignature$KotlinFunction.getMethodDesc:()Ljava/lang/String;
        //   345: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KDeclarationContainerImpl.findMethodBySignature:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/reflect/Method;
        //   348: checkcast       Ljava/lang/reflect/Member;
        //   351: goto            581
        //   354: aload_2         /* jvmSignature */
        //   355: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/JvmFunctionSignature$JavaMethod;
        //   358: ifeq            381
        //   361: aload_2         /* jvmSignature */
        //   362: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/JvmFunctionSignature$JavaMethod;
        //   365: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/JvmFunctionSignature$JavaMethod.getMethod:()Ljava/lang/reflect/Method;
        //   368: dup            
        //   369: ldc_w           "null cannot be cast to non-null type java.lang.reflect.Member"
        //   372: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   375: checkcast       Ljava/lang/reflect/Member;
        //   378: goto            581
        //   381: aload_2         /* jvmSignature */
        //   382: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/JvmFunctionSignature$JavaConstructor;
        //   385: ifeq            408
        //   388: aload_2         /* jvmSignature */
        //   389: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/JvmFunctionSignature$JavaConstructor;
        //   392: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/JvmFunctionSignature$JavaConstructor.getConstructor:()Ljava/lang/reflect/Constructor;
        //   395: dup            
        //   396: ldc_w           "null cannot be cast to non-null type java.lang.reflect.Member"
        //   399: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   402: checkcast       Ljava/lang/reflect/Member;
        //   405: goto            581
        //   408: aload_2         /* jvmSignature */
        //   409: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/JvmFunctionSignature$FakeJavaAnnotationConstructor;
        //   412: ifeq            573
        //   415: aload_2         /* jvmSignature */
        //   416: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/JvmFunctionSignature$FakeJavaAnnotationConstructor;
        //   419: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/JvmFunctionSignature$FakeJavaAnnotationConstructor.getMethods:()Ljava/util/List;
        //   422: astore_3        /* methods */
        //   423: aload_0         /* this$0 */
        //   424: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KFunctionImpl.getContainer:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KDeclarationContainerImpl;
        //   427: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KDeclarationContainerImpl.getJClass:()Ljava/lang/Class;
        //   430: aload_3         /* methods */
        //   431: checkcast       Ljava/lang/Iterable;
        //   434: astore          4
        //   436: astore          13
        //   438: iconst_0       
        //   439: istore          $i$f$map
        //   441: aload           $this$map$iv
        //   443: astore          6
        //   445: new             Ljava/util/ArrayList;
        //   448: dup            
        //   449: aload           $this$map$iv
        //   451: bipush          10
        //   453: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   456: invokespecial   java/util/ArrayList.<init>:(I)V
        //   459: checkcast       Ljava/util/Collection;
        //   462: astore          destination$iv$iv
        //   464: iconst_0       
        //   465: istore          $i$f$mapTo
        //   467: aload           $this$mapTo$iv$iv
        //   469: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   474: astore          9
        //   476: aload           9
        //   478: invokeinterface java/util/Iterator.hasNext:()Z
        //   483: ifeq            526
        //   486: aload           9
        //   488: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   493: astore          item$iv$iv
        //   495: aload           destination$iv$iv
        //   497: aload           item$iv$iv
        //   499: checkcast       Ljava/lang/reflect/Method;
        //   502: astore          11
        //   504: astore          14
        //   506: iconst_0       
        //   507: istore          $i$a$-map-KFunctionImpl$caller$2$member$3
        //   509: aload           it
        //   511: invokevirtual   java/lang/reflect/Method.getName:()Ljava/lang/String;
        //   514: aload           14
        //   516: swap           
        //   517: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   522: pop            
        //   523: goto            476
        //   526: aload           destination$iv$iv
        //   528: checkcast       Ljava/util/List;
        //   531: nop            
        //   532: aload           13
        //   534: swap           
        //   535: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$CallMode.POSITIONAL_CALL:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$CallMode;
        //   538: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$Origin.JAVA:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$Origin;
        //   541: aload_3         /* methods */
        //   542: astore          22
        //   544: astore          23
        //   546: astore          24
        //   548: astore          25
        //   550: astore          26
        //   552: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller;
        //   555: dup            
        //   556: aload           26
        //   558: aload           25
        //   560: aload           24
        //   562: aload           23
        //   564: aload           22
        //   566: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller.<init>:(Ljava/lang/Class;Ljava/util/List;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$CallMode;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$Origin;Ljava/util/List;)V
        //   569: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/Caller;
        //   572: areturn        
        //   573: new             Lxyz/jpenilla/announcerplus/lib/kotlin/NoWhenBranchMatchedException;
        //   576: dup            
        //   577: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/NoWhenBranchMatchedException.<init>:()V
        //   580: athrow         
        //   581: astore_1        /* member */
        //   582: aload_1         /* member */
        //   583: astore_2       
        //   584: aload_2        
        //   585: instanceof      Ljava/lang/reflect/Constructor;
        //   588: ifeq            607
        //   591: aload_0         /* this$0 */
        //   592: aload_1         /* member */
        //   593: checkcast       Ljava/lang/reflect/Constructor;
        //   596: aload_0         /* this$0 */
        //   597: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KFunctionImpl.getDescriptor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   600: iconst_0       
        //   601: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KFunctionImpl.createConstructorCaller:(Ljava/lang/reflect/Constructor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;Z)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl;
        //   604: goto            729
        //   607: aload_2        
        //   608: instanceof      Ljava/lang/reflect/Method;
        //   611: ifeq            683
        //   614: aload_1         /* member */
        //   615: checkcast       Ljava/lang/reflect/Method;
        //   618: invokevirtual   java/lang/reflect/Method.getModifiers:()I
        //   621: invokestatic    java/lang/reflect/Modifier.isStatic:(I)Z
        //   624: ifne            638
        //   627: aload_0         /* this$0 */
        //   628: aload_1         /* member */
        //   629: checkcast       Ljava/lang/reflect/Method;
        //   632: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KFunctionImpl.createInstanceMethodCaller:(Ljava/lang/reflect/Method;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl$Method;
        //   635: goto            677
        //   638: aload_0         /* this$0 */
        //   639: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KFunctionImpl.getDescriptor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   642: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor.getAnnotations:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //   647: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/UtilKt.getJVM_STATIC:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   650: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations.findAnnotation:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor;
        //   655: ifnull          669
        //   658: aload_0         /* this$0 */
        //   659: aload_1         /* member */
        //   660: checkcast       Ljava/lang/reflect/Method;
        //   663: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KFunctionImpl.createJvmStaticInObjectCaller:(Ljava/lang/reflect/Method;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl$Method;
        //   666: goto            677
        //   669: aload_0         /* this$0 */
        //   670: aload_1         /* member */
        //   671: checkcast       Ljava/lang/reflect/Method;
        //   674: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KFunctionImpl.createStaticMethodCaller:(Ljava/lang/reflect/Method;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl$Method;
        //   677: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl;
        //   680: goto            729
        //   683: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KotlinReflectionInternalError;
        //   686: dup            
        //   687: new             Ljava/lang/StringBuilder;
        //   690: dup            
        //   691: invokespecial   java/lang/StringBuilder.<init>:()V
        //   694: ldc_w           "Could not compute caller for function: "
        //   697: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   700: aload_0         /* this$0 */
        //   701: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KFunctionImpl.getDescriptor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   704: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   707: ldc_w           " (member = "
        //   710: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   713: aload_1         /* member */
        //   714: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   717: bipush          41
        //   719: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   722: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   725: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KotlinReflectionInternalError.<init>:(Ljava/lang/String;)V
        //   728: athrow         
        //   729: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/Caller;
        //   732: aload_0         /* this$0 */
        //   733: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KFunctionImpl.getDescriptor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   736: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;
        //   739: iconst_0       
        //   740: iconst_2       
        //   741: aconst_null    
        //   742: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/ValueClassAwareCallerKt.createValueClassAwareCallerIfNeeded$default:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/Caller;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;ZILjava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/Caller;
        //   745: areturn        
        //    StackMapTable: 00 14 FF 00 55 00 0E 00 00 00 00 00 00 07 01 28 00 07 01 31 00 00 00 00 07 01 A5 00 00 FF 00 37 00 0E 00 00 00 00 00 00 07 01 28 00 00 00 00 00 00 07 01 A5 00 00 FF 00 39 00 03 07 00 02 00 07 00 62 00 00 13 3C 40 01 2D 1A 1A 1A FF 00 43 00 0E 00 00 00 07 02 95 00 00 00 07 01 28 00 07 01 31 00 00 00 07 01 A5 00 00 FF 00 31 00 0E 00 00 00 07 02 95 00 00 00 07 01 28 00 00 00 00 00 07 01 A5 00 00 FF 00 2E 00 00 00 00 FF 00 07 00 01 07 00 02 00 01 07 01 54 FD 00 19 07 01 54 07 01 54 FA 00 1E 1E FF 00 07 00 01 07 00 02 00 01 07 00 8C FC 00 05 07 01 54 FF 00 2D 00 01 07 00 02 00 01 07 00 80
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
        //     1: ldc_w           "this$0"
        //     4: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/RuntimeTypeMapper.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/RuntimeTypeMapper;
        //    10: aload_0         /* this$0 */
        //    11: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KFunctionImpl.getDescriptor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //    14: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/RuntimeTypeMapper.mapSignature:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/JvmFunctionSignature;
        //    17: astore_2        /* jvmSignature */
        //    18: aload_2         /* jvmSignature */
        //    19: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/JvmFunctionSignature$KotlinFunction;
        //    22: ifeq            251
        //    25: aload_0         /* this$0 */
        //    26: astore          $this$defaultCaller_delegate_u24lambda_u2410_u24lambda_u247
        //    28: iconst_0       
        //    29: istore          $i$a$-run-KFunctionImpl$defaultCaller$2$member$1
        //    31: aload           $this$defaultCaller_delegate_u24lambda_u2410_u24lambda_u247
        //    33: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KFunctionImpl.getDescriptor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //    36: astore          it
        //    38: iconst_0       
        //    39: istore          $i$a$-let-KFunctionImpl$defaultCaller$2$member$1$1
        //    41: aload           it
        //    43: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor.getContainingDeclaration:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //    48: dup            
        //    49: ldc_w           "getContainingDeclaration(...)"
        //    52: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    55: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/InlineClassesUtilsKt.isMultiFieldValueClass:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;)Z
        //    58: ifeq            86
        //    61: aload           it
        //    63: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ConstructorDescriptor;
        //    66: ifeq            86
        //    69: aload           it
        //    71: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ConstructorDescriptor;
        //    74: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ConstructorDescriptor.isPrimary:()Z
        //    79: ifeq            86
        //    82: iconst_1       
        //    83: goto            87
        //    86: iconst_0       
        //    87: nop            
        //    88: ifeq            128
        //    91: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KotlinReflectionInternalError;
        //    94: dup            
        //    95: new             Ljava/lang/StringBuilder;
        //    98: dup            
        //    99: invokespecial   java/lang/StringBuilder.<init>:()V
        //   102: aload           $this$defaultCaller_delegate_u24lambda_u2410_u24lambda_u247
        //   104: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KFunctionImpl.getDescriptor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   107: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor.getContainingDeclaration:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //   112: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   115: ldc_w           " cannot have default arguments"
        //   118: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   121: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   124: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KotlinReflectionInternalError.<init>:(Ljava/lang/String;)V
        //   127: athrow         
        //   128: aload           $this$defaultCaller_delegate_u24lambda_u2410_u24lambda_u247
        //   130: aload           $this$defaultCaller_delegate_u24lambda_u2410_u24lambda_u247
        //   132: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KFunctionImpl.getDescriptor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   135: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KFunctionImpl.getFunctionWithDefaultParametersForValueClassOverride:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   138: dup            
        //   139: ifnull          192
        //   142: astore          defaultImplsFunction
        //   144: iconst_0       
        //   145: istore          $i$a$-let-KFunctionImpl$defaultCaller$2$member$1$2
        //   147: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/RuntimeTypeMapper.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/RuntimeTypeMapper;
        //   150: aload           defaultImplsFunction
        //   152: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/RuntimeTypeMapper.mapSignature:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/JvmFunctionSignature;
        //   155: dup            
        //   156: ldc_w           "null cannot be cast to non-null type kotlin.reflect.jvm.internal.JvmFunctionSignature.KotlinFunction"
        //   159: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   162: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/JvmFunctionSignature$KotlinFunction;
        //   165: astore          replacingJvmSignature
        //   167: aload           $this$defaultCaller_delegate_u24lambda_u2410_u24lambda_u247
        //   169: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KFunctionImpl.getContainer:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KDeclarationContainerImpl;
        //   172: aload           replacingJvmSignature
        //   174: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/JvmFunctionSignature$KotlinFunction.getMethodName:()Ljava/lang/String;
        //   177: aload           replacingJvmSignature
        //   179: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/JvmFunctionSignature$KotlinFunction.getMethodDesc:()Ljava/lang/String;
        //   182: iconst_1       
        //   183: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KDeclarationContainerImpl.findDefaultMethod:(Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/reflect/Method;
        //   186: checkcast       Ljava/lang/reflect/Member;
        //   189: goto            248
        //   192: pop            
        //   193: aload           $this$defaultCaller_delegate_u24lambda_u2410_u24lambda_u247
        //   195: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KFunctionImpl.getContainer:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KDeclarationContainerImpl;
        //   198: aload_2         /* jvmSignature */
        //   199: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/JvmFunctionSignature$KotlinFunction;
        //   202: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/JvmFunctionSignature$KotlinFunction.getMethodName:()Ljava/lang/String;
        //   205: aload_2         /* jvmSignature */
        //   206: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/JvmFunctionSignature$KotlinFunction;
        //   209: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/JvmFunctionSignature$KotlinFunction.getMethodDesc:()Ljava/lang/String;
        //   212: aload           $this$defaultCaller_delegate_u24lambda_u2410_u24lambda_u247
        //   214: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KFunctionImpl.getCaller:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/Caller;
        //   217: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/Caller.getMember:()Ljava/lang/reflect/Member;
        //   222: dup            
        //   223: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   226: invokeinterface java/lang/reflect/Member.getModifiers:()I
        //   231: invokestatic    java/lang/reflect/Modifier.isStatic:(I)Z
        //   234: ifne            241
        //   237: iconst_1       
        //   238: goto            242
        //   241: iconst_0       
        //   242: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KDeclarationContainerImpl.findDefaultMethod:(Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/reflect/Method;
        //   245: checkcast       Ljava/lang/reflect/Member;
        //   248: goto            618
        //   251: aload_2         /* jvmSignature */
        //   252: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/JvmFunctionSignature$KotlinConstructor;
        //   255: ifeq            452
        //   258: aload_0         /* this$0 */
        //   259: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KFunctionImpl.isAnnotationConstructor:()Z
        //   262: ifeq            432
        //   265: aload_0         /* this$0 */
        //   266: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KFunctionImpl.getContainer:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KDeclarationContainerImpl;
        //   269: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KDeclarationContainerImpl.getJClass:()Ljava/lang/Class;
        //   272: aload_0         /* this$0 */
        //   273: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KFunctionImpl.getParameters:()Ljava/util/List;
        //   276: checkcast       Ljava/lang/Iterable;
        //   279: astore_3       
        //   280: astore          13
        //   282: iconst_0       
        //   283: istore          $i$f$map
        //   285: aload_3         /* $this$map$iv */
        //   286: astore          5
        //   288: new             Ljava/util/ArrayList;
        //   291: dup            
        //   292: aload_3         /* $this$map$iv */
        //   293: bipush          10
        //   295: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   298: invokespecial   java/util/ArrayList.<init>:(I)V
        //   301: checkcast       Ljava/util/Collection;
        //   304: astore          destination$iv$iv
        //   306: iconst_0       
        //   307: istore          $i$f$mapTo
        //   309: aload           $this$mapTo$iv$iv
        //   311: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   316: astore          8
        //   318: aload           8
        //   320: invokeinterface java/util/Iterator.hasNext:()Z
        //   325: ifeq            374
        //   328: aload           8
        //   330: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   335: astore          item$iv$iv
        //   337: aload           destination$iv$iv
        //   339: aload           item$iv$iv
        //   341: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KParameter;
        //   344: astore          10
        //   346: astore          14
        //   348: iconst_0       
        //   349: istore          $i$a$-map-KFunctionImpl$defaultCaller$2$member$2
        //   351: aload           it
        //   353: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/KParameter.getName:()Ljava/lang/String;
        //   358: dup            
        //   359: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   362: aload           14
        //   364: swap           
        //   365: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   370: pop            
        //   371: goto            318
        //   374: aload           destination$iv$iv
        //   376: checkcast       Ljava/util/List;
        //   379: nop            
        //   380: aload           13
        //   382: swap           
        //   383: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$CallMode.CALL_BY_NAME:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$CallMode;
        //   386: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$Origin.KOTLIN:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$Origin;
        //   389: aconst_null    
        //   390: bipush          16
        //   392: aconst_null    
        //   393: astore          15
        //   395: istore          16
        //   397: astore          17
        //   399: astore          18
        //   401: astore          19
        //   403: astore          20
        //   405: astore          21
        //   407: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller;
        //   410: dup            
        //   411: aload           21
        //   413: aload           20
        //   415: aload           19
        //   417: aload           18
        //   419: aload           17
        //   421: iload           16
        //   423: aload           15
        //   425: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller.<init>:(Ljava/lang/Class;Ljava/util/List;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$CallMode;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$Origin;Ljava/util/List;ILxyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/DefaultConstructorMarker;)V
        //   428: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/Caller;
        //   431: areturn        
        //   432: aload_0         /* this$0 */
        //   433: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KFunctionImpl.getContainer:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KDeclarationContainerImpl;
        //   436: aload_2         /* jvmSignature */
        //   437: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/JvmFunctionSignature$KotlinConstructor;
        //   440: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/JvmFunctionSignature$KotlinConstructor.getConstructorDesc:()Ljava/lang/String;
        //   443: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KDeclarationContainerImpl.findDefaultConstructor:(Ljava/lang/String;)Ljava/lang/reflect/Constructor;
        //   446: checkcast       Ljava/lang/reflect/Member;
        //   449: goto            618
        //   452: aload_2         /* jvmSignature */
        //   453: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/JvmFunctionSignature$FakeJavaAnnotationConstructor;
        //   456: ifeq            617
        //   459: aload_2         /* jvmSignature */
        //   460: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/JvmFunctionSignature$FakeJavaAnnotationConstructor;
        //   463: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/JvmFunctionSignature$FakeJavaAnnotationConstructor.getMethods:()Ljava/util/List;
        //   466: astore_3        /* methods */
        //   467: aload_0         /* this$0 */
        //   468: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KFunctionImpl.getContainer:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KDeclarationContainerImpl;
        //   471: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KDeclarationContainerImpl.getJClass:()Ljava/lang/Class;
        //   474: aload_3         /* methods */
        //   475: checkcast       Ljava/lang/Iterable;
        //   478: astore          4
        //   480: astore          13
        //   482: iconst_0       
        //   483: istore          $i$f$map
        //   485: aload           $this$map$iv
        //   487: astore          6
        //   489: new             Ljava/util/ArrayList;
        //   492: dup            
        //   493: aload           $this$map$iv
        //   495: bipush          10
        //   497: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   500: invokespecial   java/util/ArrayList.<init>:(I)V
        //   503: checkcast       Ljava/util/Collection;
        //   506: astore          destination$iv$iv
        //   508: iconst_0       
        //   509: istore          $i$f$mapTo
        //   511: aload           $this$mapTo$iv$iv
        //   513: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   518: astore          9
        //   520: aload           9
        //   522: invokeinterface java/util/Iterator.hasNext:()Z
        //   527: ifeq            570
        //   530: aload           9
        //   532: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   537: astore          item$iv$iv
        //   539: aload           destination$iv$iv
        //   541: aload           item$iv$iv
        //   543: checkcast       Ljava/lang/reflect/Method;
        //   546: astore          11
        //   548: astore          14
        //   550: iconst_0       
        //   551: istore          $i$a$-map-KFunctionImpl$defaultCaller$2$member$3
        //   553: aload           it
        //   555: invokevirtual   java/lang/reflect/Method.getName:()Ljava/lang/String;
        //   558: aload           14
        //   560: swap           
        //   561: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   566: pop            
        //   567: goto            520
        //   570: aload           destination$iv$iv
        //   572: checkcast       Ljava/util/List;
        //   575: nop            
        //   576: aload           13
        //   578: swap           
        //   579: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$CallMode.CALL_BY_NAME:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$CallMode;
        //   582: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$Origin.JAVA:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$Origin;
        //   585: aload_3         /* methods */
        //   586: astore          22
        //   588: astore          23
        //   590: astore          24
        //   592: astore          25
        //   594: astore          26
        //   596: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller;
        //   599: dup            
        //   600: aload           26
        //   602: aload           25
        //   604: aload           24
        //   606: aload           23
        //   608: aload           22
        //   610: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller.<init>:(Ljava/lang/Class;Ljava/util/List;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$CallMode;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$Origin;Ljava/util/List;)V
        //   613: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/Caller;
        //   616: areturn        
        //   617: aconst_null    
        //   618: astore_1        /* member */
        //   619: aload_1         /* member */
        //   620: astore_3       
        //   621: aload_3        
        //   622: instanceof      Ljava/lang/reflect/Constructor;
        //   625: ifeq            644
        //   628: aload_0         /* this$0 */
        //   629: aload_1         /* member */
        //   630: checkcast       Ljava/lang/reflect/Constructor;
        //   633: aload_0         /* this$0 */
        //   634: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KFunctionImpl.getDescriptor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   637: iconst_1       
        //   638: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KFunctionImpl.createConstructorCaller:(Ljava/lang/reflect/Constructor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;Z)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl;
        //   641: goto            724
        //   644: aload_3        
        //   645: instanceof      Ljava/lang/reflect/Method;
        //   648: ifeq            723
        //   651: aload_0         /* this$0 */
        //   652: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KFunctionImpl.getDescriptor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   655: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor.getAnnotations:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //   660: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/UtilKt.getJVM_STATIC:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   663: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations.findAnnotation:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor;
        //   668: ifnull          709
        //   671: aload_0         /* this$0 */
        //   672: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KFunctionImpl.getDescriptor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   675: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor.getContainingDeclaration:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //   680: dup            
        //   681: ldc_w           "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor"
        //   684: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   687: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //   690: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.isCompanionObject:()Z
        //   695: ifne            709
        //   698: aload_0         /* this$0 */
        //   699: aload_1         /* member */
        //   700: checkcast       Ljava/lang/reflect/Method;
        //   703: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KFunctionImpl.createJvmStaticInObjectCaller:(Ljava/lang/reflect/Method;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl$Method;
        //   706: goto            717
        //   709: aload_0         /* this$0 */
        //   710: aload_1         /* member */
        //   711: checkcast       Ljava/lang/reflect/Method;
        //   714: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KFunctionImpl.createStaticMethodCaller:(Ljava/lang/reflect/Method;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl$Method;
        //   717: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl;
        //   720: goto            724
        //   723: aconst_null    
        //   724: astore_2       
        //   725: aload_2        
        //   726: ifnull          747
        //   729: aload_2        
        //   730: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/Caller;
        //   733: aload_0         /* this$0 */
        //   734: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KFunctionImpl.getDescriptor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   737: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;
        //   740: iconst_1       
        //   741: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/ValueClassAwareCallerKt.createValueClassAwareCallerIfNeeded:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/Caller;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;Z)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/Caller;
        //   744: goto            748
        //   747: aconst_null    
        //   748: areturn        
        //    StackMapTable: 00 17 FF 00 56 00 05 07 00 02 00 07 00 62 00 07 00 02 00 00 40 01 28 F7 00 3F 07 00 F0 FF 00 30 00 01 07 00 02 00 03 07 01 ED 07 01 F1 07 01 F1 FF 00 00 00 01 07 00 02 00 04 07 01 ED 07 01 F1 07 01 F1 01 45 07 01 54 FD 00 02 00 07 00 62 FF 00 42 00 0E 00 00 00 00 00 00 07 01 28 00 07 01 31 00 00 00 00 07 01 A5 00 00 FF 00 37 00 0E 00 00 00 00 00 00 07 01 28 00 00 00 00 00 00 07 01 A5 00 00 FF 00 39 00 03 07 00 02 00 07 00 62 00 00 13 FF 00 43 00 0E 00 00 00 07 02 95 00 00 00 07 01 28 00 07 01 31 00 00 00 07 01 A5 00 00 FF 00 31 00 0E 00 00 00 07 02 95 00 00 00 07 01 28 00 00 00 00 00 07 01 A5 00 00 FF 00 2E 00 01 07 00 02 00 00 40 07 01 54 FE 00 19 07 01 54 00 07 01 54 F9 00 40 FF 00 07 00 01 07 00 02 00 01 07 00 8C 05 40 07 00 80 FA 00 16 40 07 01 1D
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    static {
        $$delegatedProperties = new KProperty[] { Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(KFunctionImpl.class), "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;")) };
    }
}
