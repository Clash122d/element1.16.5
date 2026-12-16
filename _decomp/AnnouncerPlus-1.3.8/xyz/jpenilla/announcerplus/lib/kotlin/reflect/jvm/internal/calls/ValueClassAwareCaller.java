// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.calls;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.KDeclarationContainerImpl;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import java.lang.reflect.Method;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeSubstitutionKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.InlineClassesUtilsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import org.jetbrains.annotations.Nullable;
import java.util.List;
import java.lang.reflect.Type;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import java.lang.reflect.Member;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000R\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0000\u0018\u0000*\f\b\u0000\u0010\u0001 \u0001*\u0004\u0018\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003:\u0002&'B%\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020 J\u001b\u0010\"\u001a\u0004\u0018\u00010#2\n\u0010$\u001a\u0006\u0012\u0002\b\u00030\u001bH\u0016¢\u0006\u0002\u0010%R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\u00028\u0000X\u0096\u0004¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001dR\u000e\u0010!\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006(" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller;", "M", "Ljava/lang/reflect/Member;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/Caller;", "descriptor", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;", "oldCaller", "isDefault", "", "<init>", "(Lorg/jetbrains/kotlin/descriptors/CallableMemberDescriptor;Lkotlin/reflect/jvm/internal/calls/Caller;Z)V", "caller", "member", "getMember", "()Ljava/lang/reflect/Member;", "Ljava/lang/reflect/Member;", "returnType", "Ljava/lang/reflect/Type;", "getReturnType", "()Ljava/lang/reflect/Type;", "parameterTypes", "", "getParameterTypes", "()Ljava/util/List;", "data", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller$BoxUnboxData;", "slices", "", "Lxyz/jpenilla/announcerplus/lib/kotlin/ranges/IntRange;", "[Lxyz/jpenilla/announcerplus/lib/kotlin/ranges/IntRange;", "getRealSlicesOfParameters", "index", "", "hasMfvcParameters", "call", "", "args", "([Ljava/lang/Object;)Ljava/lang/Object;", "BoxUnboxData", "MultiFieldValueClassPrimaryConstructorCaller", "xyz.jpenilla.announcerplus.lib.kotlin-reflection" })
@SourceDebugExtension({ "SMAP\nValueClassAwareCaller.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ValueClassAwareCaller.kt\nkotlin/reflect/jvm/internal/calls/ValueClassAwareCaller\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,387:1\n1755#2,3:388\n1557#2:391\n1628#2,3:392\n1755#2,3:400\n1628#2,3:403\n37#3,2:395\n37#3,2:398\n37#3,2:406\n1#4:397\n*S KotlinDebug\n*F\n+ 1 ValueClassAwareCaller.kt\nkotlin/reflect/jvm/internal/calls/ValueClassAwareCaller\n*L\n45#1:388,3\n48#1:391\n48#1:392,3\n161#1:400,3\n179#1:403,3\n48#1:395,2\n150#1:398,2\n187#1:406,2\n*E\n" })
public final class ValueClassAwareCaller<M extends Member> implements Caller<M>
{
    private final boolean isDefault;
    @NotNull
    private final Caller<M> caller;
    private final M member;
    @NotNull
    private final BoxUnboxData data;
    @NotNull
    private final IntRange[] slices;
    private final boolean hasMfvcParameters;
    
    public ValueClassAwareCaller(@NotNull final CallableMemberDescriptor descriptor, @NotNull final Caller<? extends M> oldCaller, final boolean isDefault) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "descriptor"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* oldCaller */
        //     7: ldc             "oldCaller"
        //     9: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_0         /* this */
        //    13: invokespecial   java/lang/Object.<init>:()V
        //    16: aload_0         /* this */
        //    17: iload_3         /* isDefault */
        //    18: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller.isDefault:Z
        //    21: aload_0         /* this */
        //    22: aload_2         /* oldCaller */
        //    23: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl$Method$BoundStatic;
        //    26: ifeq            377
        //    29: aload_1         /* descriptor */
        //    30: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor.getExtensionReceiverParameter:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor;
        //    35: dup            
        //    36: ifnonnull       46
        //    39: pop            
        //    40: aload_1         /* descriptor */
        //    41: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor.getDispatchReceiverParameter:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor;
        //    46: dup            
        //    47: ifnull          58
        //    50: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor.getType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //    55: goto            60
        //    58: pop            
        //    59: aconst_null    
        //    60: astore          receiverType
        //    62: aload           receiverType
        //    64: ifnull          373
        //    67: aload           receiverType
        //    69: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/InlineClassesUtilsKt.needsMfvcFlattening:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)Z
        //    72: ifeq            373
        //    75: aload_0         /* this */
        //    76: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller.isDefault:Z
        //    79: ifeq            191
        //    82: aload_1         /* descriptor */
        //    83: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor.getValueParameters:()Ljava/util/List;
        //    88: dup            
        //    89: ldc             "getValueParameters(...)"
        //    91: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    94: checkcast       Ljava/lang/Iterable;
        //    97: astore          5
        //    99: astore          22
        //   101: iconst_0       
        //   102: istore          $i$f$any
        //   104: aload           $this$any$iv
        //   106: instanceof      Ljava/util/Collection;
        //   109: ifeq            129
        //   112: aload           $this$any$iv
        //   114: checkcast       Ljava/util/Collection;
        //   117: invokeinterface java/util/Collection.isEmpty:()Z
        //   122: ifeq            129
        //   125: iconst_0       
        //   126: goto            182
        //   129: aload           $this$any$iv
        //   131: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   136: astore          7
        //   138: aload           7
        //   140: invokeinterface java/util/Iterator.hasNext:()Z
        //   145: ifeq            181
        //   148: aload           7
        //   150: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   155: astore          element$iv
        //   157: aload           element$iv
        //   159: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor;
        //   162: astore          it
        //   164: iconst_0       
        //   165: istore          $i$a$-any-ValueClassAwareCaller$caller$1
        //   167: aload           it
        //   169: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor.declaresDefaultValue:()Z
        //   174: ifeq            138
        //   177: iconst_1       
        //   178: goto            182
        //   181: iconst_0       
        //   182: istore          23
        //   184: aload           22
        //   186: iload           23
        //   188: ifeq            373
        //   191: aload           receiverType
        //   193: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeSubstitutionKt.asSimpleType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   196: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/ValueClassAwareCallerKt.getMfvcUnboxMethods:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;)Ljava/util/List;
        //   199: dup            
        //   200: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   203: astore          unboxMethods
        //   205: aload           unboxMethods
        //   207: checkcast       Ljava/lang/Iterable;
        //   210: astore          7
        //   212: astore          22
        //   214: iconst_0       
        //   215: istore          $i$f$map
        //   217: aload           $this$map$iv
        //   219: astore          9
        //   221: new             Ljava/util/ArrayList;
        //   224: dup            
        //   225: aload           $this$map$iv
        //   227: bipush          10
        //   229: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   232: invokespecial   java/util/ArrayList.<init>:(I)V
        //   235: checkcast       Ljava/util/Collection;
        //   238: astore          destination$iv$iv
        //   240: iconst_0       
        //   241: istore          $i$f$mapTo
        //   243: aload           $this$mapTo$iv$iv
        //   245: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   250: astore          12
        //   252: aload           12
        //   254: invokeinterface java/util/Iterator.hasNext:()Z
        //   259: ifeq            313
        //   262: aload           12
        //   264: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   269: astore          item$iv$iv
        //   271: aload           destination$iv$iv
        //   273: aload           item$iv$iv
        //   275: checkcast       Ljava/lang/reflect/Method;
        //   278: astore          14
        //   280: astore          23
        //   282: iconst_0       
        //   283: istore          $i$a$-map-ValueClassAwareCaller$caller$boundReceiverComponents$1
        //   285: aload           it
        //   287: aload_2         /* oldCaller */
        //   288: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl$Method$BoundStatic;
        //   291: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl$Method$BoundStatic.getBoundReceiver$kotlin_reflection:()Ljava/lang/Object;
        //   294: iconst_0       
        //   295: anewarray       Ljava/lang/Object;
        //   298: invokevirtual   java/lang/reflect/Method.invoke:(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
        //   301: aload           23
        //   303: swap           
        //   304: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   309: pop            
        //   310: goto            252
        //   313: aload           destination$iv$iv
        //   315: checkcast       Ljava/util/List;
        //   318: nop            
        //   319: aload           22
        //   321: swap           
        //   322: checkcast       Ljava/util/Collection;
        //   325: astore          7
        //   327: nop            
        //   328: iconst_0       
        //   329: istore          $i$f$toTypedArray
        //   331: aload           $this$toTypedArray$iv
        //   333: astore          thisCollection$iv
        //   335: aload           thisCollection$iv
        //   337: iconst_0       
        //   338: anewarray       Ljava/lang/Object;
        //   341: invokeinterface java/util/Collection.toArray:([Ljava/lang/Object;)[Ljava/lang/Object;
        //   346: astore          boundReceiverComponents
        //   348: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl$Method$BoundStaticMultiFieldValueClass;
        //   351: dup            
        //   352: aload_2         /* oldCaller */
        //   353: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl$Method;
        //   356: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl$Method.getMember:()Ljava/lang/reflect/Member;
        //   359: checkcast       Ljava/lang/reflect/Method;
        //   362: aload           boundReceiverComponents
        //   364: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl$Method$BoundStaticMultiFieldValueClass.<init>:(Ljava/lang/reflect/Method;[Ljava/lang/Object;)V
        //   367: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/Caller;
        //   370: goto            378
        //   373: aload_2         /* oldCaller */
        //   374: goto            378
        //   377: aload_2         /* oldCaller */
        //   378: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller.caller:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/Caller;
        //   381: aload_0         /* this */
        //   382: aload_0         /* this */
        //   383: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller.caller:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/Caller;
        //   386: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/Caller.getMember:()Ljava/lang/reflect/Member;
        //   391: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller.member:Ljava/lang/reflect/Member;
        //   394: aload_0         /* this */
        //   395: aload_0         /* this */
        //   396: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller;
        //   399: astore          5
        //   401: astore          22
        //   403: iconst_0       
        //   404: istore          $i$a$-run-ValueClassAwareCaller$data$1
        //   406: aload_1         /* descriptor */
        //   407: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor.getReturnType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   412: dup            
        //   413: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   416: astore          returnType
        //   418: aload_1         /* descriptor */
        //   419: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   422: ifeq            478
        //   425: aload_1         /* descriptor */
        //   426: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   429: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor.isSuspend:()Z
        //   434: ifeq            478
        //   437: aload           returnType
        //   439: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/InlineClassesUtilsKt.substitutedUnderlyingType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   442: dup            
        //   443: ifnull          469
        //   446: astore          it
        //   448: iconst_0       
        //   449: istore          $i$a$-let-ValueClassAwareCaller$data$1$box$1
        //   451: aload           it
        //   453: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.isPrimitiveType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)Z
        //   456: nop            
        //   457: iconst_1       
        //   458: if_icmpne       465
        //   461: iconst_1       
        //   462: goto            471
        //   465: iconst_0       
        //   466: goto            471
        //   469: pop            
        //   470: iconst_0       
        //   471: ifeq            478
        //   474: aconst_null    
        //   475: goto            496
        //   478: aload           returnType
        //   480: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/ValueClassAwareCallerKt.access$toInlineClass:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)Ljava/lang/Class;
        //   483: dup            
        //   484: ifnull          494
        //   487: aload_1         /* descriptor */
        //   488: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/ValueClassAwareCallerKt.access$getBoxMethod:(Ljava/lang/Class;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;)Ljava/lang/reflect/Method;
        //   491: goto            496
        //   494: pop            
        //   495: aconst_null    
        //   496: astore          box
        //   498: aload_1         /* descriptor */
        //   499: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor;
        //   502: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/InlineClassesUtilsKt.isGetterOfUnderlyingPropertyOfValueClass:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor;)Z
        //   505: ifeq            530
        //   508: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller$BoxUnboxData;
        //   511: dup            
        //   512: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/ranges/IntRange.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/ranges/IntRange$Companion;
        //   515: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/ranges/IntRange$Companion.getEMPTY:()Lxyz/jpenilla/announcerplus/lib/kotlin/ranges/IntRange;
        //   518: iconst_0       
        //   519: anewarray       Ljava/util/List;
        //   522: aload           box
        //   524: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller$BoxUnboxData.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/ranges/IntRange;[Ljava/util/List;Ljava/lang/reflect/Method;)V
        //   527: goto            1029
        //   530: nop            
        //   531: aload           $this$data_u24lambda_u245
        //   533: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller.caller:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/Caller;
        //   536: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl$Method$BoundStatic;
        //   539: ifne            553
        //   542: aload           $this$data_u24lambda_u245
        //   544: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller.caller:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/Caller;
        //   547: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl$Method$BoundStaticMultiFieldValueClass;
        //   550: ifeq            557
        //   553: iconst_m1      
        //   554: goto            631
        //   557: aload_1         /* descriptor */
        //   558: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ConstructorDescriptor;
        //   561: ifeq            583
        //   564: aload           $this$data_u24lambda_u245
        //   566: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller.caller:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/Caller;
        //   569: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/BoundCaller;
        //   572: ifeq            579
        //   575: iconst_m1      
        //   576: goto            631
        //   579: iconst_0       
        //   580: goto            631
        //   583: aload_1         /* descriptor */
        //   584: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor.getDispatchReceiverParameter:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor;
        //   589: ifnull          630
        //   592: aload           $this$data_u24lambda_u245
        //   594: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller.caller:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/Caller;
        //   597: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/BoundCaller;
        //   600: ifne            630
        //   603: aload_1         /* descriptor */
        //   604: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor.getContainingDeclaration:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //   609: dup            
        //   610: ldc_w           "getContainingDeclaration(...)"
        //   613: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   616: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/InlineClassesUtilsKt.isValueClass:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;)Z
        //   619: ifeq            626
        //   622: iconst_0       
        //   623: goto            631
        //   626: iconst_1       
        //   627: goto            631
        //   630: iconst_0       
        //   631: istore          shift
        //   633: aload           $this$data_u24lambda_u245
        //   635: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller.caller:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/Caller;
        //   638: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl$Method$BoundStaticMultiFieldValueClass;
        //   641: ifeq            659
        //   644: aload           $this$data_u24lambda_u245
        //   646: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller.caller:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/Caller;
        //   649: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl$Method$BoundStaticMultiFieldValueClass;
        //   652: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl$Method$BoundStaticMultiFieldValueClass.getReceiverComponentsCount:()I
        //   655: ineg           
        //   656: goto            661
        //   659: iload           shift
        //   661: istore          flattenedShift
        //   663: aload_1         /* descriptor */
        //   664: aload           $this$data_u24lambda_u245
        //   666: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller.caller:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/Caller;
        //   669: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/Caller.getMember:()Ljava/lang/reflect/Member;
        //   674: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller$$Lambda$0.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller$$Lambda$0;
        //   677: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/ValueClassAwareCallerKt.access$makeKotlinParameterTypes:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;Ljava/lang/reflect/Member;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;)Ljava/util/List;
        //   680: astore          kotlinParameterTypes
        //   682: aload           $this$data_u24lambda_u245
        //   684: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller.isDefault:Z
        //   687: ifeq            774
        //   690: aload           kotlinParameterTypes
        //   692: checkcast       Ljava/lang/Iterable;
        //   695: astore          13
        //   697: iconst_0       
        //   698: istore          14
        //   700: aload           13
        //   702: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   707: astore          15
        //   709: aload           15
        //   711: invokeinterface java/util/Iterator.hasNext:()Z
        //   716: ifeq            759
        //   719: aload           15
        //   721: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   726: astore          16
        //   728: iload           14
        //   730: aload           16
        //   732: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   735: astore          17
        //   737: istore          18
        //   739: iconst_0       
        //   740: istore          $i$a$-sumOfInt-ValueClassAwareCaller$data$1$extraArgumentsTail$1
        //   742: aload           p0
        //   744: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller.data$lambda$5$typeSize:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)I
        //   747: istore          20
        //   749: iload           18
        //   751: iload           20
        //   753: iadd           
        //   754: istore          14
        //   756: goto            709
        //   759: iload           14
        //   761: bipush          32
        //   763: iadd           
        //   764: iconst_1       
        //   765: isub           
        //   766: bipush          32
        //   768: idiv           
        //   769: iconst_1       
        //   770: iadd           
        //   771: goto            775
        //   774: iconst_0       
        //   775: aload_1         /* descriptor */
        //   776: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   779: ifeq            798
        //   782: aload_1         /* descriptor */
        //   783: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   786: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor.isSuspend:()Z
        //   791: ifeq            798
        //   794: iconst_1       
        //   795: goto            799
        //   798: iconst_0       
        //   799: iadd           
        //   800: istore          extraArgumentsTail
        //   802: aload           kotlinParameterTypes
        //   804: checkcast       Ljava/lang/Iterable;
        //   807: astore          14
        //   809: iconst_0       
        //   810: istore          15
        //   812: aload           14
        //   814: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   819: astore          16
        //   821: aload           16
        //   823: invokeinterface java/util/Iterator.hasNext:()Z
        //   828: ifeq            871
        //   831: aload           16
        //   833: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   838: astore          17
        //   840: iload           15
        //   842: aload           17
        //   844: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   847: astore          19
        //   849: istore          18
        //   851: iconst_0       
        //   852: istore          $i$a$-sumOfInt-ValueClassAwareCaller$data$1$expectedArgsSize$1
        //   854: aload           p0
        //   856: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller.data$lambda$5$typeSize:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)I
        //   859: istore          20
        //   861: iload           18
        //   863: iload           20
        //   865: iadd           
        //   866: istore          15
        //   868: goto            821
        //   871: iload           15
        //   873: iload           flattenedShift
        //   875: iadd           
        //   876: iload           extraArgumentsTail
        //   878: iadd           
        //   879: istore          expectedArgsSize
        //   881: aload           $this$data_u24lambda_u245
        //   883: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/Caller;
        //   886: iload           expectedArgsSize
        //   888: aload_1         /* descriptor */
        //   889: aload           $this$data_u24lambda_u245
        //   891: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller.isDefault:Z
        //   894: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/ValueClassAwareCallerKt.access$checkParametersSize:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/Caller;ILxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;Z)V
        //   897: iload           shift
        //   899: iconst_0       
        //   900: invokestatic    java/lang/Math.max:(II)I
        //   903: aload           kotlinParameterTypes
        //   905: invokeinterface java/util/List.size:()I
        //   910: iload           shift
        //   912: iadd           
        //   913: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/ranges/RangesKt.until:(II)Lxyz/jpenilla/announcerplus/lib/kotlin/ranges/IntRange;
        //   916: astore          argumentRange
        //   918: iconst_0       
        //   919: istore          16
        //   921: iload           expectedArgsSize
        //   923: anewarray       Ljava/util/List;
        //   926: astore          17
        //   928: iload           16
        //   930: iload           expectedArgsSize
        //   932: if_icmpge       1012
        //   935: iload           16
        //   937: istore          19
        //   939: aload           17
        //   941: iload           19
        //   943: aload           argumentRange
        //   945: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/ranges/IntRange.getFirst:()I
        //   948: istore          21
        //   950: iload           19
        //   952: aload           argumentRange
        //   954: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/ranges/IntRange.getLast:()I
        //   957: if_icmpgt       975
        //   960: iload           21
        //   962: iload           19
        //   964: if_icmpgt       971
        //   967: iconst_1       
        //   968: goto            976
        //   971: iconst_0       
        //   972: goto            976
        //   975: iconst_0       
        //   976: ifeq            1004
        //   979: aload           kotlinParameterTypes
        //   981: iload           19
        //   983: iload           shift
        //   985: isub           
        //   986: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   991: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   994: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeSubstitutionKt.asSimpleType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   997: aload_1         /* descriptor */
        //   998: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/ValueClassAwareCallerKt.access$getValueClassUnboxMethods:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;)Ljava/util/List;
        //  1001: goto            1005
        //  1004: aconst_null    
        //  1005: aastore        
        //  1006: iinc            16, 1
        //  1009: goto            928
        //  1012: aload           17
        //  1014: astore          unbox
        //  1016: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller$BoxUnboxData;
        //  1019: dup            
        //  1020: aload           argumentRange
        //  1022: aload           unbox
        //  1024: aload           box
        //  1026: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller$BoxUnboxData.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/ranges/IntRange;[Ljava/util/List;Ljava/lang/reflect/Method;)V
        //  1029: aload           22
        //  1031: swap           
        //  1032: nop            
        //  1033: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller.data:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller$BoxUnboxData;
        //  1036: aload_0         /* this */
        //  1037: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.createListBuilder:()Ljava/util/List;
        //  1040: astore          4
        //  1042: aload           4
        //  1044: astore          5
        //  1046: astore          22
        //  1048: iconst_0       
        //  1049: istore          $i$a$-buildList-ValueClassAwareCaller$slices$1
        //  1051: aload_0         /* this */
        //  1052: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller.caller:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/Caller;
        //  1055: astore          7
        //  1057: aload           7
        //  1059: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl$Method$BoundStaticMultiFieldValueClass;
        //  1062: ifeq            1079
        //  1065: aload_0         /* this */
        //  1066: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller.caller:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/Caller;
        //  1069: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl$Method$BoundStaticMultiFieldValueClass;
        //  1072: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl$Method$BoundStaticMultiFieldValueClass.getBoundReceiverComponents$kotlin_reflection:()[Ljava/lang/Object;
        //  1075: arraylength    
        //  1076: goto            1092
        //  1079: aload           7
        //  1081: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl$Method$BoundStatic;
        //  1084: ifeq            1091
        //  1087: iconst_1       
        //  1088: goto            1092
        //  1091: iconst_0       
        //  1092: istore          currentOffset
        //  1094: iload           currentOffset
        //  1096: ifle            1113
        //  1099: aload           $this$slices_u24lambda_u246
        //  1101: iconst_0       
        //  1102: iload           currentOffset
        //  1104: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/ranges/RangesKt.until:(II)Lxyz/jpenilla/announcerplus/lib/kotlin/ranges/IntRange;
        //  1107: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //  1112: pop            
        //  1113: aload_0         /* this */
        //  1114: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller.data:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller$BoxUnboxData;
        //  1117: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller$BoxUnboxData.getUnboxParameters:()[Ljava/util/List;
        //  1120: astore          7
        //  1122: iconst_0       
        //  1123: istore          9
        //  1125: aload           7
        //  1127: arraylength    
        //  1128: istore          10
        //  1130: iload           9
        //  1132: iload           10
        //  1134: if_icmpge       1193
        //  1137: aload           7
        //  1139: iload           9
        //  1141: aaload         
        //  1142: astore          parameterUnboxMethods
        //  1144: aload           parameterUnboxMethods
        //  1146: dup            
        //  1147: ifnull          1158
        //  1150: invokeinterface java/util/List.size:()I
        //  1155: goto            1160
        //  1158: pop            
        //  1159: iconst_1       
        //  1160: istore          length
        //  1162: aload           $this$slices_u24lambda_u246
        //  1164: iload           currentOffset
        //  1166: iload           currentOffset
        //  1168: iload           length
        //  1170: iadd           
        //  1171: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/ranges/RangesKt.until:(II)Lxyz/jpenilla/announcerplus/lib/kotlin/ranges/IntRange;
        //  1174: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //  1179: pop            
        //  1180: iload           currentOffset
        //  1182: iload           length
        //  1184: iadd           
        //  1185: istore          currentOffset
        //  1187: iinc            9, 1
        //  1190: goto            1130
        //  1193: nop            
        //  1194: aload           22
        //  1196: aload           4
        //  1198: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.build:(Ljava/util/List;)Ljava/util/List;
        //  1201: checkcast       Ljava/util/Collection;
        //  1204: astore          4
        //  1206: nop            
        //  1207: iconst_0       
        //  1208: istore          $i$f$toTypedArray
        //  1210: aload           $this$toTypedArray$iv
        //  1212: astore          thisCollection$iv
        //  1214: aload           thisCollection$iv
        //  1216: iconst_0       
        //  1217: anewarray       Lxyz/jpenilla/announcerplus/lib/kotlin/ranges/IntRange;
        //  1220: invokeinterface java/util/Collection.toArray:([Ljava/lang/Object;)[Ljava/lang/Object;
        //  1225: checkcast       [Lxyz/jpenilla/announcerplus/lib/kotlin/ranges/IntRange;
        //  1228: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller.slices:[Lxyz/jpenilla/announcerplus/lib/kotlin/ranges/IntRange;
        //  1231: aload_0         /* this */
        //  1232: aload_0         /* this */
        //  1233: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller.data:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller$BoxUnboxData;
        //  1236: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller$BoxUnboxData.getArgumentRange:()Lxyz/jpenilla/announcerplus/lib/kotlin/ranges/IntRange;
        //  1239: checkcast       Ljava/lang/Iterable;
        //  1242: astore          4
        //  1244: astore          22
        //  1246: iconst_0       
        //  1247: istore          $i$f$any
        //  1249: aload           $this$any$iv
        //  1251: instanceof      Ljava/util/Collection;
        //  1254: ifeq            1274
        //  1257: aload           $this$any$iv
        //  1259: checkcast       Ljava/util/Collection;
        //  1262: invokeinterface java/util/Collection.isEmpty:()Z
        //  1267: ifeq            1274
        //  1270: iconst_0       
        //  1271: goto            1351
        //  1274: aload           $this$any$iv
        //  1276: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //  1281: astore          6
        //  1283: aload           6
        //  1285: invokeinterface java/util/Iterator.hasNext:()Z
        //  1290: ifeq            1350
        //  1293: aload           6
        //  1295: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/collections/IntIterator;
        //  1298: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/collections/IntIterator.nextInt:()I
        //  1301: istore          element$iv
        //  1303: iload           element$iv
        //  1305: istore          it
        //  1307: iconst_0       
        //  1308: istore          $i$a$-any-ValueClassAwareCaller$hasMfvcParameters$1
        //  1310: aload_0         /* this */
        //  1311: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller.data:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller$BoxUnboxData;
        //  1314: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller$BoxUnboxData.getUnboxParameters:()[Ljava/util/List;
        //  1317: iload           it
        //  1319: aaload         
        //  1320: dup            
        //  1321: ifnonnull       1329
        //  1324: pop            
        //  1325: iconst_0       
        //  1326: goto            1343
        //  1329: invokeinterface java/util/List.size:()I
        //  1334: iconst_1       
        //  1335: if_icmple       1342
        //  1338: iconst_1       
        //  1339: goto            1343
        //  1342: iconst_0       
        //  1343: ifeq            1283
        //  1346: iconst_1       
        //  1347: goto            1351
        //  1350: iconst_0       
        //  1351: istore          23
        //  1353: aload           22
        //  1355: iload           23
        //  1357: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller.hasMfvcParameters:Z
        //  1360: return         
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/Caller<+TM;>;Z)V
        //    StackMapTable: 00 3C FF 00 2E 00 03 07 00 02 07 00 66 07 00 07 00 02 07 00 02 07 00 6F FF 00 0B 00 03 07 00 02 07 00 66 07 00 07 00 02 07 00 02 07 00 6F FF 00 01 00 03 07 00 02 07 00 66 07 00 07 00 02 07 00 02 07 00 75 FF 00 44 00 17 07 00 02 07 00 66 07 00 07 00 07 00 75 07 00 85 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 02 00 00 FF 00 08 00 17 07 00 02 07 00 66 07 00 07 00 07 00 75 00 00 07 00 91 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 02 00 00 FF 00 2A 00 17 07 00 02 07 00 66 07 00 07 00 07 00 75 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 02 00 00 40 01 FF 00 08 00 05 07 00 02 07 00 66 07 00 07 00 07 00 75 00 01 07 00 02 FF 00 3C 00 17 07 00 02 07 00 66 07 00 07 00 00 00 00 00 00 00 07 00 87 00 07 00 91 00 00 00 00 00 00 00 00 00 07 00 02 00 00 FF 00 3C 00 17 07 00 02 07 00 66 07 00 07 00 00 00 00 00 00 00 07 00 87 00 00 00 00 00 00 00 00 00 00 00 07 00 02 00 00 FF 00 3B 00 03 07 00 02 07 00 66 07 00 07 00 01 07 00 02 43 07 00 02 FF 00 00 00 02 07 00 02 07 00 66 00 02 07 00 02 07 00 07 FF 00 56 00 17 07 00 02 07 00 66 00 00 00 07 00 02 00 07 00 75 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 02 00 00 43 07 00 75 41 01 06 FF 00 0F 00 17 07 00 02 07 00 66 00 00 00 07 00 02 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 02 00 01 07 00 EF 41 07 00 BA FF 00 21 00 17 07 00 02 07 00 66 00 00 00 07 00 02 00 00 00 00 07 00 BA 00 00 00 00 00 00 00 00 00 00 00 07 00 02 00 00 16 03 15 03 2A 03 40 01 FF 00 1B 00 17 07 00 02 07 00 66 00 00 00 07 00 02 00 00 00 00 07 00 BA 01 00 00 00 00 00 00 00 00 00 00 07 00 02 00 00 41 01 FF 00 2F 00 17 07 00 02 07 00 66 00 00 00 07 00 02 00 00 07 00 C7 00 07 00 BA 01 01 00 01 07 00 91 00 00 00 00 00 00 07 00 02 00 00 FF 00 31 00 17 07 00 02 07 00 66 00 00 00 07 00 02 00 00 07 00 C7 00 07 00 BA 01 01 00 01 00 00 00 00 00 00 00 07 00 02 00 00 FF 00 0E 00 17 07 00 02 07 00 66 00 00 00 07 00 02 00 00 07 00 C7 00 07 00 BA 01 01 00 00 00 00 00 00 00 00 00 07 00 02 00 00 40 01 56 01 FF 00 00 00 17 07 00 02 07 00 66 00 00 00 07 00 02 00 00 07 00 C7 00 07 00 BA 01 01 00 00 00 00 00 00 00 00 00 07 00 02 00 02 01 01 FF 00 15 00 17 07 00 02 07 00 66 00 00 00 07 00 02 00 00 07 00 C7 01 07 00 BA 01 01 00 00 01 07 00 91 00 00 00 00 00 07 00 02 00 00 FF 00 31 00 17 07 00 02 07 00 66 00 00 00 07 00 02 00 00 07 00 C7 01 07 00 BA 01 01 00 00 01 00 00 00 00 00 00 07 00 02 00 00 FF 00 38 00 17 07 00 02 07 00 66 00 00 00 00 00 00 07 00 C7 00 07 00 BA 01 00 01 07 00 3E 00 01 07 01 34 00 00 00 00 07 00 02 00 00 FF 00 2A 00 17 07 00 02 07 00 66 00 00 00 00 00 00 07 00 C7 00 07 00 BA 01 00 01 07 00 3E 00 01 07 01 34 00 01 00 00 07 00 02 00 02 07 01 34 01 FF 00 03 00 17 07 00 02 07 00 66 00 00 00 00 00 00 07 00 C7 00 07 00 BA 01 00 01 07 00 3E 00 01 07 01 34 00 01 00 00 07 00 02 00 02 07 01 34 01 FF 00 00 00 17 07 00 02 07 00 66 00 00 00 00 00 00 07 00 C7 00 07 00 BA 01 00 01 07 00 3E 00 01 07 01 34 00 01 00 00 07 00 02 00 03 07 01 34 01 01 FF 00 1B 00 17 07 00 02 07 00 66 00 00 00 00 00 00 07 00 C7 00 07 00 BA 01 00 01 07 00 3E 00 01 07 01 34 00 00 00 00 07 00 02 00 02 07 01 34 01 FF 00 00 00 17 07 00 02 07 00 66 00 00 00 00 00 00 07 00 C7 00 07 00 BA 01 00 01 07 00 3E 00 01 07 01 34 00 00 00 00 07 00 02 00 03 07 01 34 01 07 00 C7 FF 00 06 00 17 07 00 02 00 00 00 00 00 00 00 00 00 07 00 BA 00 00 00 07 00 3E 00 00 07 01 34 00 00 00 00 07 00 02 00 00 FF 00 10 00 17 07 00 02 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 02 00 01 07 00 4F FF 00 31 00 17 07 00 02 00 00 00 07 00 C7 07 00 C7 00 07 00 07 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 02 00 00 FF 00 0B 00 17 07 00 02 00 00 00 07 00 C7 07 00 C7 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 02 00 00 40 01 FF 00 14 00 17 07 00 02 00 00 00 07 00 C7 07 00 C7 00 00 01 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 02 00 00 FF 00 10 00 17 07 00 02 00 00 00 07 00 C7 07 00 C7 00 07 01 34 01 01 01 00 00 00 00 00 00 00 00 00 00 00 07 00 02 00 00 5B 07 00 C7 41 01 FF 00 20 00 17 07 00 02 00 00 00 07 00 C7 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 02 00 00 FF 00 50 00 17 07 00 02 00 00 00 07 00 85 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 02 00 00 FF 00 08 00 17 07 00 02 00 00 00 00 00 07 00 91 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 02 00 00 6D 07 00 C7 0C 40 01 FF 00 06 00 17 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 02 00 00 40 01
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Override
    public M getMember() {
        return this.member;
    }
    
    @NotNull
    @Override
    public Type getReturnType() {
        return this.caller.getReturnType();
    }
    
    @NotNull
    @Override
    public List<Type> getParameterTypes() {
        return this.caller.getParameterTypes();
    }
    
    @NotNull
    public final IntRange getRealSlicesOfParameters(final int index) {
        IntRange intRange;
        if (0 <= index && index < this.slices.length) {
            intRange = this.slices[index];
        }
        else if (this.slices.length == 0) {
            intRange = new IntRange(index, index);
        }
        else {
            final int start = index - this.slices.length + (ArraysKt___ArraysKt.last(this.slices).getLast() + 1);
            intRange = new IntRange(start, start);
        }
        return intRange;
    }
    
    @Nullable
    @Override
    public Object call(@NotNull final Object[] args) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "args"
        //     4: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_0         /* this */
        //     8: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller.data:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller$BoxUnboxData;
        //    11: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller$BoxUnboxData.getArgumentRange:()Lxyz/jpenilla/announcerplus/lib/kotlin/ranges/IntRange;
        //    14: astore_2        /* range */
        //    15: aload_0         /* this */
        //    16: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller.data:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller$BoxUnboxData;
        //    19: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller$BoxUnboxData.getUnboxParameters:()[Ljava/util/List;
        //    22: astore_3        /* unbox */
        //    23: aload_0         /* this */
        //    24: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller.data:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller$BoxUnboxData;
        //    27: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller$BoxUnboxData.getBox:()Ljava/lang/reflect/Method;
        //    30: astore          box
        //    32: nop            
        //    33: aload_2         /* range */
        //    34: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/ranges/IntRange.isEmpty:()Z
        //    37: ifeq            44
        //    40: aload_1         /* args */
        //    41: goto            508
        //    44: aload_0         /* this */
        //    45: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller.hasMfvcParameters:Z
        //    48: ifeq            353
        //    51: aload_1         /* args */
        //    52: arraylength    
        //    53: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.createListBuilder:(I)Ljava/util/List;
        //    56: astore          7
        //    58: aload           7
        //    60: astore          $this$call_u24lambda_u249
        //    62: iconst_0       
        //    63: istore          $i$a$-buildList-ValueClassAwareCaller$call$unboxedArguments$1
        //    65: iconst_0       
        //    66: istore          index
        //    68: aload_2         /* range */
        //    69: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/ranges/IntRange.getFirst:()I
        //    72: istore          11
        //    74: iload           index
        //    76: iload           11
        //    78: if_icmpge       99
        //    81: aload           $this$call_u24lambda_u249
        //    83: aload_1         /* args */
        //    84: iload           index
        //    86: aaload         
        //    87: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //    92: pop            
        //    93: iinc            index, 1
        //    96: goto            74
        //    99: aload_2         /* range */
        //   100: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/ranges/IntRange.getFirst:()I
        //   103: istore          index
        //   105: aload_2         /* range */
        //   106: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/ranges/IntRange.getLast:()I
        //   109: istore          11
        //   111: iload           index
        //   113: iload           11
        //   115: if_icmpgt       274
        //   118: aload_3         /* unbox */
        //   119: iload           index
        //   121: aaload         
        //   122: astore          methods
        //   124: aload_1         /* args */
        //   125: iload           index
        //   127: aaload         
        //   128: astore          arg
        //   130: aload           methods
        //   132: ifnull          248
        //   135: aload           methods
        //   137: checkcast       Ljava/lang/Iterable;
        //   140: astore          $this$mapTo$iv
        //   142: iconst_0       
        //   143: istore          $i$f$mapTo
        //   145: aload           $this$mapTo$iv
        //   147: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   152: astore          16
        //   154: aload           16
        //   156: invokeinterface java/util/Iterator.hasNext:()Z
        //   161: ifeq            240
        //   164: aload           16
        //   166: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   171: astore          item$iv
        //   173: aload           $this$call_u24lambda_u249
        //   175: checkcast       Ljava/util/Collection;
        //   178: aload           item$iv
        //   180: checkcast       Ljava/lang/reflect/Method;
        //   183: astore          18
        //   185: astore          19
        //   187: iconst_0       
        //   188: istore          $i$a$-mapTo-ValueClassAwareCaller$call$unboxedArguments$1$1
        //   190: aload           arg
        //   192: dup            
        //   193: ifnull          209
        //   196: aload           it
        //   198: swap           
        //   199: iconst_0       
        //   200: anewarray       Ljava/lang/Object;
        //   203: invokevirtual   java/lang/reflect/Method.invoke:(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
        //   206: goto            228
        //   209: pop            
        //   210: aload           it
        //   212: invokevirtual   java/lang/reflect/Method.getReturnType:()Ljava/lang/Class;
        //   215: dup            
        //   216: ldc_w           "getReturnType(...)"
        //   219: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   222: checkcast       Ljava/lang/reflect/Type;
        //   225: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/UtilKt.defaultPrimitiveValue:(Ljava/lang/reflect/Type;)Ljava/lang/Object;
        //   228: aload           19
        //   230: swap           
        //   231: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   236: pop            
        //   237: goto            154
        //   240: aload           $this$call_u24lambda_u249
        //   242: checkcast       Ljava/util/Collection;
        //   245: goto            260
        //   248: aload           $this$call_u24lambda_u249
        //   250: aload           arg
        //   252: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   257: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //   260: pop            
        //   261: iload           index
        //   263: iload           11
        //   265: if_icmpeq       274
        //   268: iinc            index, 1
        //   271: goto            118
        //   274: aload_2         /* range */
        //   275: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/ranges/IntRange.getLast:()I
        //   278: iconst_1       
        //   279: iadd           
        //   280: istore          index
        //   282: aload_1         /* args */
        //   283: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/ArraysKt.getLastIndex:([Ljava/lang/Object;)I
        //   286: istore          11
        //   288: iload           index
        //   290: iload           11
        //   292: if_icmpgt       320
        //   295: aload           $this$call_u24lambda_u249
        //   297: aload_1         /* args */
        //   298: iload           index
        //   300: aaload         
        //   301: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   306: pop            
        //   307: iload           index
        //   309: iload           11
        //   311: if_icmpeq       320
        //   314: iinc            index, 1
        //   317: goto            295
        //   320: nop            
        //   321: aload           7
        //   323: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.build:(Ljava/util/List;)Ljava/util/List;
        //   326: checkcast       Ljava/util/Collection;
        //   329: astore          6
        //   331: nop            
        //   332: iconst_0       
        //   333: istore          $i$f$toTypedArray
        //   335: aload           $this$toTypedArray$iv
        //   337: astore          thisCollection$iv
        //   339: aload           thisCollection$iv
        //   341: iconst_0       
        //   342: anewarray       Ljava/lang/Object;
        //   345: invokeinterface java/util/Collection.toArray:([Ljava/lang/Object;)[Ljava/lang/Object;
        //   350: goto            508
        //   353: iconst_0       
        //   354: istore          6
        //   356: aload_1         /* args */
        //   357: arraylength    
        //   358: istore          7
        //   360: iload           7
        //   362: anewarray       Ljava/lang/Object;
        //   365: astore          8
        //   367: iload           6
        //   369: iload           7
        //   371: if_icmpge       506
        //   374: iload           6
        //   376: istore          9
        //   378: aload           8
        //   380: iload           9
        //   382: aload_2         /* range */
        //   383: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/ranges/IntRange.getFirst:()I
        //   386: istore          10
        //   388: iload           9
        //   390: aload_2         /* range */
        //   391: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/ranges/IntRange.getLast:()I
        //   394: if_icmpgt       412
        //   397: iload           10
        //   399: iload           9
        //   401: if_icmpgt       408
        //   404: iconst_1       
        //   405: goto            413
        //   408: iconst_0       
        //   409: goto            413
        //   412: iconst_0       
        //   413: ifeq            495
        //   416: aload_3         /* unbox */
        //   417: iload           9
        //   419: aaload         
        //   420: dup            
        //   421: ifnull          433
        //   424: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.single:(Ljava/util/List;)Ljava/lang/Object;
        //   427: checkcast       Ljava/lang/reflect/Method;
        //   430: goto            435
        //   433: pop            
        //   434: aconst_null    
        //   435: astore          method
        //   437: aload_1         /* args */
        //   438: iload           9
        //   440: aaload         
        //   441: astore          arg
        //   443: nop            
        //   444: aload           method
        //   446: ifnonnull       454
        //   449: aload           arg
        //   451: goto            499
        //   454: aload           arg
        //   456: dup            
        //   457: ifnull          473
        //   460: aload           method
        //   462: swap           
        //   463: iconst_0       
        //   464: anewarray       Ljava/lang/Object;
        //   467: invokevirtual   java/lang/reflect/Method.invoke:(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
        //   470: goto            499
        //   473: pop            
        //   474: aload           method
        //   476: invokevirtual   java/lang/reflect/Method.getReturnType:()Ljava/lang/Class;
        //   479: dup            
        //   480: ldc_w           "getReturnType(...)"
        //   483: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   486: checkcast       Ljava/lang/reflect/Type;
        //   489: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/UtilKt.defaultPrimitiveValue:(Ljava/lang/reflect/Type;)Ljava/lang/Object;
        //   492: goto            499
        //   495: aload_1         /* args */
        //   496: iload           9
        //   498: aaload         
        //   499: aastore        
        //   500: iinc            6, 1
        //   503: goto            367
        //   506: aload           8
        //   508: astore          unboxedArguments
        //   510: aload_0         /* this */
        //   511: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller.caller:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/Caller;
        //   514: aload           unboxedArguments
        //   516: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/Caller.call:([Ljava/lang/Object;)Ljava/lang/Object;
        //   521: astore          result
        //   523: aload           result
        //   525: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/coroutines/intrinsics/IntrinsicsKt.getCOROUTINE_SUSPENDED:()Ljava/lang/Object;
        //   528: if_acmpne       534
        //   531: aload           result
        //   533: areturn        
        //   534: aload           box
        //   536: dup            
        //   537: ifnull          562
        //   540: aconst_null    
        //   541: iconst_1       
        //   542: anewarray       Ljava/lang/Object;
        //   545: astore          8
        //   547: aload           8
        //   549: iconst_0       
        //   550: aload           result
        //   552: aastore        
        //   553: aload           8
        //   555: invokevirtual   java/lang/reflect/Method.invoke:(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
        //   558: dup            
        //   559: ifnonnull       565
        //   562: pop            
        //   563: aload           result
        //   565: areturn        
        //    StackMapTable: 00 1D FE 00 2C 07 00 3E 07 01 34 07 00 BA FF 00 1D 00 0C 07 00 02 07 01 AC 07 00 3E 07 01 34 07 00 BA 00 00 07 00 C7 07 00 C7 00 01 01 00 00 F8 00 18 FE 00 12 00 01 01 FF 00 23 00 11 07 00 02 07 01 AC 07 00 3E 07 01 34 07 00 BA 00 00 07 00 C7 07 00 C7 00 01 01 00 07 00 05 00 00 07 00 91 00 00 FF 00 36 00 14 07 00 02 07 01 AC 07 00 3E 07 01 34 07 00 BA 00 00 07 00 C7 07 00 C7 00 01 01 00 07 00 05 00 00 07 00 91 00 07 00 BA 07 00 87 00 01 07 00 05 FF 00 12 00 14 07 00 02 07 01 AC 07 00 3E 07 01 34 07 00 BA 00 00 07 00 C7 07 00 C7 00 01 01 00 07 00 05 00 00 07 00 91 00 00 07 00 87 00 01 07 00 05 FF 00 0B 00 0C 07 00 02 07 01 AC 07 00 3E 07 01 34 07 00 BA 00 00 07 00 C7 07 00 C7 00 01 01 00 00 FD 00 07 00 07 00 05 FF 00 0B 00 0C 07 00 02 07 01 AC 07 00 3E 07 01 34 07 00 BA 00 00 07 00 C7 07 00 C7 00 01 01 00 01 07 00 05 FF 00 0D 00 09 07 00 02 07 01 AC 07 00 3E 00 07 00 BA 00 00 07 00 C7 07 00 C7 00 00 FF 00 14 00 0C 07 00 02 07 01 AC 00 00 07 00 BA 00 00 07 00 C7 07 00 C7 00 01 01 00 00 FF 00 18 00 08 07 00 02 00 00 00 07 00 BA 00 00 07 00 C7 00 00 FF 00 20 00 05 07 00 02 07 01 AC 07 00 3E 07 01 34 07 00 BA 00 00 FF 00 0D 00 09 07 00 02 07 01 AC 07 00 3E 07 01 34 07 00 BA 00 01 01 07 01 AC 00 00 FF 00 28 00 0A 07 00 02 07 01 AC 07 00 3E 07 01 34 07 00 BA 00 01 01 07 01 AC 01 00 02 07 01 AC 01 FF 00 03 00 0A 07 00 02 07 01 AC 07 00 3E 07 01 34 07 00 BA 00 01 01 07 01 AC 01 00 02 07 01 AC 01 FF 00 00 00 0A 07 00 02 07 01 AC 07 00 3E 07 01 34 07 00 BA 00 01 01 07 01 AC 01 00 03 07 01 AC 01 01 FF 00 13 00 0A 07 00 02 07 01 AC 07 00 3E 07 01 34 07 00 BA 00 01 01 07 01 AC 01 00 03 07 01 AC 01 07 00 C7 FF 00 01 00 0A 07 00 02 07 01 AC 07 00 3E 07 01 34 07 00 BA 00 01 01 07 01 AC 01 00 03 07 01 AC 01 07 00 BA FF 00 12 00 0C 07 00 02 07 01 AC 07 00 3E 07 01 34 07 00 BA 00 01 01 07 01 AC 00 07 00 BA 07 00 05 00 02 07 01 AC 01 FF 00 12 00 0B 07 00 02 07 01 AC 07 00 3E 07 01 34 07 00 BA 00 01 01 07 01 AC 00 07 00 BA 00 03 07 01 AC 01 07 00 05 FF 00 15 00 0A 07 00 02 07 01 AC 07 00 3E 07 01 34 07 00 BA 00 01 01 07 01 AC 01 00 02 07 01 AC 01 FF 00 03 00 09 07 00 02 07 01 AC 07 00 3E 07 01 34 07 00 BA 00 01 01 07 01 AC 00 03 07 01 AC 01 07 00 05 FF 00 06 00 09 07 00 02 00 00 00 07 00 BA 00 00 00 07 01 AC 00 00 FF 00 01 00 05 07 00 02 00 00 00 07 00 BA 00 01 07 01 AC FF 00 19 00 07 00 00 00 00 07 00 BA 00 07 00 05 00 00 FF 00 1B 00 07 00 00 00 00 00 00 07 00 05 00 01 07 00 05 FF 00 02 00 00 00 01 07 00 05
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private static final boolean data$lambda$5$lambda$3(final ClassDescriptor $this$makeKotlinParameterTypes) {
        Intrinsics.checkNotNullParameter($this$makeKotlinParameterTypes, "$this$makeKotlinParameterTypes");
        return InlineClassesUtilsKt.isValueClass($this$makeKotlinParameterTypes);
    }
    
    private static final int data$lambda$5$typeSize(final KotlinType type) {
        final List<Method> mfvcUnboxMethods = ValueClassAwareCallerKt.getMfvcUnboxMethods(TypeSubstitutionKt.asSimpleType(type));
        return (mfvcUnboxMethods != null) ? mfvcUnboxMethods.size() : 1;
    }
    
    @Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0014\u0010\u0004\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00060\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR!\u0010\u0004\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00060\u0005¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller$BoxUnboxData;", "", "argumentRange", "Lxyz/jpenilla/announcerplus/lib/kotlin/ranges/IntRange;", "unboxParameters", "", "", "Ljava/lang/reflect/Method;", "box", "<init>", "(Lkotlin/ranges/IntRange;[Ljava/util/List;Ljava/lang/reflect/Method;)V", "getArgumentRange", "()Lkotlin/ranges/IntRange;", "getUnboxParameters", "()[Ljava/util/List;", "[Ljava/util/List;", "getBox", "()Ljava/lang/reflect/Method;", "xyz.jpenilla.announcerplus.lib.kotlin-reflection" })
    private static final class BoxUnboxData
    {
        @NotNull
        private final IntRange argumentRange;
        @NotNull
        private final List<Method>[] unboxParameters;
        @Nullable
        private final Method box;
        
        public BoxUnboxData(@NotNull final IntRange argumentRange, @NotNull final List<Method>[] unboxParameters, @Nullable final Method box) {
            Intrinsics.checkNotNullParameter(argumentRange, "argumentRange");
            Intrinsics.checkNotNullParameter(unboxParameters, "unboxParameters");
            this.argumentRange = argumentRange;
            this.unboxParameters = unboxParameters;
            this.box = box;
        }
        
        @NotNull
        public final IntRange getArgumentRange() {
            return this.argumentRange;
        }
        
        @NotNull
        public final List<Method>[] getUnboxParameters() {
            return this.unboxParameters;
        }
        
        @Nullable
        public final Method getBox() {
            return this.box;
        }
    }
    
    @Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u001f\u001a\u0004\u0018\u00010 2\n\u0010!\u001a\u0006\u0012\u0002\b\u00030\"H\u0016¢\u0006\u0002\u0010#R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0011\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\n0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R!\u0010\u0019\u001a\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001a0\n0\n¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00160\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001c¨\u0006$" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller$MultiFieldValueClassPrimaryConstructorCaller;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/Caller;", "", "descriptor", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;", "container", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "constructorDesc", "", "originalParameters", "", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ParameterDescriptor;", "<init>", "(Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;Ljava/lang/String;Ljava/util/List;)V", "constructorImpl", "Ljava/lang/reflect/Method;", "boxMethod", "parameterUnboxMethods", "member", "getMember", "()Ljava/lang/Void;", "returnType", "Ljava/lang/reflect/Type;", "getReturnType", "()Ljava/lang/reflect/Type;", "originalParametersGroups", "Ljava/lang/Class;", "getOriginalParametersGroups", "()Ljava/util/List;", "parameterTypes", "getParameterTypes", "call", "", "args", "", "([Ljava/lang/Object;)Ljava/lang/Object;", "xyz.jpenilla.announcerplus.lib.kotlin-reflection" })
    @SourceDebugExtension({ "SMAP\nValueClassAwareCaller.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ValueClassAwareCaller.kt\nkotlin/reflect/jvm/internal/calls/ValueClassAwareCaller$MultiFieldValueClassPrimaryConstructorCaller\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,387:1\n1557#2:388\n1628#2,3:389\n1567#2:392\n1598#2,3:393\n1557#2:396\n1628#2,3:397\n1601#2:400\n1368#2:401\n1454#2,2:402\n1557#2:404\n1628#2,3:405\n1456#2,3:408\n37#3,2:411\n*S KotlinDebug\n*F\n+ 1 ValueClassAwareCaller.kt\nkotlin/reflect/jvm/internal/calls/ValueClassAwareCaller$MultiFieldValueClassPrimaryConstructorCaller\n*L\n219#1:388\n219#1:389,3\n227#1:392\n227#1:393,3\n229#1:396\n229#1:397,3\n227#1:400\n236#1:401\n236#1:402,2\n236#1:404\n236#1:405,3\n236#1:408,3\n236#1:411,2\n*E\n" })
    public static final class MultiFieldValueClassPrimaryConstructorCaller implements Caller
    {
        @NotNull
        private final Method constructorImpl;
        @NotNull
        private final Method boxMethod;
        @NotNull
        private final List<List<Method>> parameterUnboxMethods;
        @NotNull
        private final List<List<Class<?>>> originalParametersGroups;
        @NotNull
        private final List<Type> parameterTypes;
        
        public MultiFieldValueClassPrimaryConstructorCaller(@NotNull final FunctionDescriptor descriptor, @NotNull final KDeclarationContainerImpl container, @NotNull final String constructorDesc, @NotNull final List<? extends ParameterDescriptor> originalParameters) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: ldc             "descriptor"
            //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
            //     6: aload_2         /* container */
            //     7: ldc             "container"
            //     9: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
            //    12: aload_3         /* constructorDesc */
            //    13: ldc             "constructorDesc"
            //    15: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
            //    18: aload           originalParameters
            //    20: ldc             "originalParameters"
            //    22: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
            //    25: aload_0         /* this */
            //    26: invokespecial   java/lang/Object.<init>:()V
            //    29: aload_0         /* this */
            //    30: aload_2         /* container */
            //    31: ldc             "constructor-impl"
            //    33: aload_3         /* constructorDesc */
            //    34: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KDeclarationContainerImpl.findMethodBySignature:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/reflect/Method;
            //    37: dup            
            //    38: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
            //    41: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller$MultiFieldValueClassPrimaryConstructorCaller.constructorImpl:Ljava/lang/reflect/Method;
            //    44: aload_0         /* this */
            //    45: aload_2         /* container */
            //    46: ldc             "box-impl"
            //    48: new             Ljava/lang/StringBuilder;
            //    51: dup            
            //    52: invokespecial   java/lang/StringBuilder.<init>:()V
            //    55: aload_3         /* constructorDesc */
            //    56: ldc             "V"
            //    58: checkcast       Ljava/lang/CharSequence;
            //    61: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/text/StringsKt.removeSuffix:(Ljava/lang/String;Ljava/lang/CharSequence;)Ljava/lang/String;
            //    64: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
            //    67: aload_2         /* container */
            //    68: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KDeclarationContainerImpl.getJClass:()Ljava/lang/Class;
            //    71: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectClassUtilKt.getDesc:(Ljava/lang/Class;)Ljava/lang/String;
            //    74: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
            //    77: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
            //    80: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KDeclarationContainerImpl.findMethodBySignature:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/reflect/Method;
            //    83: dup            
            //    84: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
            //    87: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller$MultiFieldValueClassPrimaryConstructorCaller.boxMethod:Ljava/lang/reflect/Method;
            //    90: aload_0         /* this */
            //    91: aload           originalParameters
            //    93: checkcast       Ljava/lang/Iterable;
            //    96: astore          5
            //    98: astore          28
            //   100: iconst_0       
            //   101: istore          $i$f$map
            //   103: aload           $this$map$iv
            //   105: astore          7
            //   107: new             Ljava/util/ArrayList;
            //   110: dup            
            //   111: aload           $this$map$iv
            //   113: bipush          10
            //   115: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
            //   118: invokespecial   java/util/ArrayList.<init>:(I)V
            //   121: checkcast       Ljava/util/Collection;
            //   124: astore          destination$iv$iv
            //   126: iconst_0       
            //   127: istore          $i$f$mapTo
            //   129: aload           $this$mapTo$iv$iv
            //   131: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //   136: astore          10
            //   138: aload           10
            //   140: invokeinterface java/util/Iterator.hasNext:()Z
            //   145: ifeq            206
            //   148: aload           10
            //   150: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //   155: astore          item$iv$iv
            //   157: aload           destination$iv$iv
            //   159: aload           item$iv$iv
            //   161: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ParameterDescriptor;
            //   164: astore          12
            //   166: astore          29
            //   168: iconst_0       
            //   169: istore          $i$a$-map-ValueClassAwareCaller$MultiFieldValueClassPrimaryConstructorCaller$parameterUnboxMethods$1
            //   171: aload           parameter
            //   173: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ParameterDescriptor.getType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
            //   178: dup            
            //   179: ldc             "getType(...)"
            //   181: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
            //   184: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeSubstitutionKt.asSimpleType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
            //   187: aload_1         /* descriptor */
            //   188: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;
            //   191: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/ValueClassAwareCallerKt.access$getValueClassUnboxMethods:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;)Ljava/util/List;
            //   194: aload           29
            //   196: swap           
            //   197: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //   202: pop            
            //   203: goto            138
            //   206: aload           destination$iv$iv
            //   208: checkcast       Ljava/util/List;
            //   211: nop            
            //   212: aload           28
            //   214: swap           
            //   215: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller$MultiFieldValueClassPrimaryConstructorCaller.parameterUnboxMethods:Ljava/util/List;
            //   218: aload_0         /* this */
            //   219: aload           originalParameters
            //   221: checkcast       Ljava/lang/Iterable;
            //   224: astore          5
            //   226: astore          28
            //   228: iconst_0       
            //   229: istore          $i$f$mapIndexed
            //   231: aload           $this$mapIndexed$iv
            //   233: astore          7
            //   235: new             Ljava/util/ArrayList;
            //   238: dup            
            //   239: aload           $this$mapIndexed$iv
            //   241: bipush          10
            //   243: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
            //   246: invokespecial   java/util/ArrayList.<init>:(I)V
            //   249: checkcast       Ljava/util/Collection;
            //   252: astore          destination$iv$iv
            //   254: iconst_0       
            //   255: istore          $i$f$mapIndexedTo
            //   257: iconst_0       
            //   258: istore          index$iv$iv
            //   260: aload           $this$mapIndexedTo$iv$iv
            //   262: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //   267: astore          11
            //   269: aload           11
            //   271: invokeinterface java/util/Iterator.hasNext:()Z
            //   276: ifeq            492
            //   279: aload           11
            //   281: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //   286: astore          item$iv$iv
            //   288: aload           destination$iv$iv
            //   290: iload           index$iv$iv
            //   292: iinc            index$iv$iv, 1
            //   295: istore          13
            //   297: iload           13
            //   299: ifge            305
            //   302: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.throwIndexOverflow:()V
            //   305: iload           13
            //   307: aload           item$iv$iv
            //   309: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ParameterDescriptor;
            //   312: astore          14
            //   314: istore          15
            //   316: astore          29
            //   318: iconst_0       
            //   319: istore          $i$a$-mapIndexed-ValueClassAwareCaller$MultiFieldValueClassPrimaryConstructorCaller$originalParametersGroups$1
            //   321: aload           it
            //   323: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ParameterDescriptor.getType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
            //   328: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType.getConstructor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor;
            //   331: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getDeclarationDescriptor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassifierDescriptor;
            //   336: dup            
            //   337: ldc             "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor"
            //   339: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
            //   342: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
            //   345: astore          classDescriptor
            //   347: aload_0         /* this */
            //   348: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller$MultiFieldValueClassPrimaryConstructorCaller.parameterUnboxMethods:Ljava/util/List;
            //   351: iload           index
            //   353: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
            //   358: checkcast       Ljava/util/List;
            //   361: dup            
            //   362: ifnull          467
            //   365: checkcast       Ljava/lang/Iterable;
            //   368: astore          $this$map$iv
            //   370: iconst_0       
            //   371: istore          $i$f$map
            //   373: aload           $this$map$iv
            //   375: astore          20
            //   377: new             Ljava/util/ArrayList;
            //   380: dup            
            //   381: aload           $this$map$iv
            //   383: bipush          10
            //   385: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
            //   388: invokespecial   java/util/ArrayList.<init>:(I)V
            //   391: checkcast       Ljava/util/Collection;
            //   394: astore          destination$iv$iv
            //   396: iconst_0       
            //   397: istore          $i$f$mapTo
            //   399: aload           $this$mapTo$iv$iv
            //   401: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //   406: astore          23
            //   408: aload           23
            //   410: invokeinterface java/util/Iterator.hasNext:()Z
            //   415: ifeq            458
            //   418: aload           23
            //   420: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //   425: astore          item$iv$iv
            //   427: aload           destination$iv$iv
            //   429: aload           item$iv$iv
            //   431: checkcast       Ljava/lang/reflect/Method;
            //   434: astore          25
            //   436: astore          26
            //   438: iconst_0       
            //   439: istore          $i$a$-map-ValueClassAwareCaller$MultiFieldValueClassPrimaryConstructorCaller$originalParametersGroups$1$1
            //   441: aload           it
            //   443: invokevirtual   java/lang/reflect/Method.getReturnType:()Ljava/lang/Class;
            //   446: aload           26
            //   448: swap           
            //   449: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //   454: pop            
            //   455: goto            408
            //   458: aload           destination$iv$iv
            //   460: checkcast       Ljava/util/List;
            //   463: nop            
            //   464: goto            480
            //   467: pop            
            //   468: aload           classDescriptor
            //   470: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/UtilKt.toJavaClass:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;)Ljava/lang/Class;
            //   473: dup            
            //   474: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
            //   477: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.listOf:(Ljava/lang/Object;)Ljava/util/List;
            //   480: aload           29
            //   482: swap           
            //   483: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //   488: pop            
            //   489: goto            269
            //   492: aload           destination$iv$iv
            //   494: checkcast       Ljava/util/List;
            //   497: nop            
            //   498: aload           28
            //   500: swap           
            //   501: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller$MultiFieldValueClassPrimaryConstructorCaller.originalParametersGroups:Ljava/util/List;
            //   504: aload_0         /* this */
            //   505: aload_0         /* this */
            //   506: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller$MultiFieldValueClassPrimaryConstructorCaller.originalParametersGroups:Ljava/util/List;
            //   509: checkcast       Ljava/lang/Iterable;
            //   512: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.flatten:(Ljava/lang/Iterable;)Ljava/util/List;
            //   515: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller$MultiFieldValueClassPrimaryConstructorCaller.parameterTypes:Ljava/util/List;
            //   518: return         
            //    Signature:
            //  (Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KDeclarationContainerImpl;Ljava/lang/String;Ljava/util/List<+Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ParameterDescriptor;>;)V
            //    StackMapTable: 00 09 FF 00 8A 00 1D 07 00 02 07 00 96 00 00 07 00 98 00 00 00 07 00 90 00 07 00 9A 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 02 00 00 FF 00 43 00 1D 07 00 02 00 00 00 07 00 98 00 00 00 07 00 90 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 02 00 00 FF 00 3E 00 1D 07 00 02 00 00 00 00 00 00 00 07 00 90 00 01 07 00 9A 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 02 00 00 FF 00 23 00 1D 07 00 02 00 00 00 00 00 00 00 07 00 90 00 01 07 00 9A 07 00 04 01 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 02 00 01 07 00 90 FF 00 66 00 1E 07 00 02 00 00 00 00 00 00 00 07 00 90 00 01 07 00 9A 00 00 00 00 00 00 00 00 00 07 00 90 00 07 00 9A 00 00 00 00 07 00 02 07 00 90 00 00 FF 00 31 00 1E 07 00 02 00 00 00 00 00 00 00 07 00 90 00 01 07 00 9A 00 00 00 00 00 00 00 00 00 07 00 90 00 00 00 00 00 00 07 00 02 07 00 90 00 00 FF 00 08 00 1E 07 00 02 00 00 00 00 00 00 00 07 00 90 00 01 07 00 9A 00 00 00 00 00 07 00 D6 00 00 00 00 00 00 00 00 00 00 07 00 02 07 00 90 00 01 07 00 98 FF 00 0C 00 1E 07 00 02 00 00 00 00 00 00 00 07 00 90 00 01 07 00 9A 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 02 07 00 90 00 01 07 00 98 FF 00 0B 00 1D 07 00 02 00 00 00 00 00 00 00 07 00 90 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 02 00 00
            // 
            // The error that occurred was:
            // 
            // java.lang.NullPointerException
            // 
            throw new IllegalStateException("An error occurred while decompiling this method.");
        }
        
        @Nullable
        public Void getMember() {
            return null;
        }
        
        @NotNull
        @Override
        public Type getReturnType() {
            final Class<?> returnType = this.boxMethod.getReturnType();
            Intrinsics.checkNotNullExpressionValue(returnType, "getReturnType(...)");
            return returnType;
        }
        
        @NotNull
        public final List<List<Class<?>>> getOriginalParametersGroups() {
            return this.originalParametersGroups;
        }
        
        @NotNull
        @Override
        public List<Type> getParameterTypes() {
            return this.parameterTypes;
        }
        
        @Nullable
        @Override
        public Object call(@NotNull final Object[] args) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: ldc_w           "args"
            //     4: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
            //     7: aload_1         /* args */
            //     8: aload_0         /* this */
            //     9: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller$MultiFieldValueClassPrimaryConstructorCaller.parameterUnboxMethods:Ljava/util/List;
            //    12: checkcast       Ljava/lang/Iterable;
            //    15: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/ArraysKt.zip:([Ljava/lang/Object;Ljava/lang/Iterable;)Ljava/util/List;
            //    18: checkcast       Ljava/lang/Iterable;
            //    21: astore_3       
            //    22: nop            
            //    23: iconst_0       
            //    24: istore          $i$f$flatMap
            //    26: aload_3         /* $this$flatMap$iv */
            //    27: astore          5
            //    29: new             Ljava/util/ArrayList;
            //    32: dup            
            //    33: invokespecial   java/util/ArrayList.<init>:()V
            //    36: checkcast       Ljava/util/Collection;
            //    39: astore          destination$iv$iv
            //    41: iconst_0       
            //    42: istore          $i$f$flatMapTo
            //    44: aload           $this$flatMapTo$iv$iv
            //    46: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //    51: astore          8
            //    53: aload           8
            //    55: invokeinterface java/util/Iterator.hasNext:()Z
            //    60: ifeq            235
            //    63: aload           8
            //    65: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //    70: astore          element$iv$iv
            //    72: aload           element$iv$iv
            //    74: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/Pair;
            //    77: astore          10
            //    79: iconst_0       
            //    80: istore          $i$a$-flatMap-ValueClassAwareCaller$MultiFieldValueClassPrimaryConstructorCaller$call$newArgs$1
            //    82: aload           10
            //    84: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/Pair.component1:()Ljava/lang/Object;
            //    87: astore          arg
            //    89: aload           10
            //    91: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/Pair.component2:()Ljava/lang/Object;
            //    94: checkcast       Ljava/util/List;
            //    97: astore          unboxMethods
            //    99: aload           unboxMethods
            //   101: dup            
            //   102: ifnull          213
            //   105: checkcast       Ljava/lang/Iterable;
            //   108: astore          $this$map$iv
            //   110: iconst_0       
            //   111: istore          $i$f$map
            //   113: aload           $this$map$iv
            //   115: astore          16
            //   117: new             Ljava/util/ArrayList;
            //   120: dup            
            //   121: aload           $this$map$iv
            //   123: bipush          10
            //   125: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
            //   128: invokespecial   java/util/ArrayList.<init>:(I)V
            //   131: checkcast       Ljava/util/Collection;
            //   134: astore          destination$iv$iv
            //   136: iconst_0       
            //   137: istore          $i$f$mapTo
            //   139: aload           $this$mapTo$iv$iv
            //   141: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //   146: astore          19
            //   148: aload           19
            //   150: invokeinterface java/util/Iterator.hasNext:()Z
            //   155: ifeq            204
            //   158: aload           19
            //   160: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //   165: astore          item$iv$iv
            //   167: aload           destination$iv$iv
            //   169: aload           item$iv$iv
            //   171: checkcast       Ljava/lang/reflect/Method;
            //   174: astore          21
            //   176: astore          22
            //   178: iconst_0       
            //   179: istore          $i$a$-map-ValueClassAwareCaller$MultiFieldValueClassPrimaryConstructorCaller$call$newArgs$1$1
            //   181: aload           it
            //   183: aload           arg
            //   185: iconst_0       
            //   186: anewarray       Ljava/lang/Object;
            //   189: invokevirtual   java/lang/reflect/Method.invoke:(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
            //   192: aload           22
            //   194: swap           
            //   195: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //   200: pop            
            //   201: goto            148
            //   204: aload           destination$iv$iv
            //   206: checkcast       Ljava/util/List;
            //   209: nop            
            //   210: goto            219
            //   213: pop            
            //   214: aload           arg
            //   216: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.listOf:(Ljava/lang/Object;)Ljava/util/List;
            //   219: checkcast       Ljava/lang/Iterable;
            //   222: astore          list$iv$iv
            //   224: aload           destination$iv$iv
            //   226: aload           list$iv$iv
            //   228: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.addAll:(Ljava/util/Collection;Ljava/lang/Iterable;)Z
            //   231: pop            
            //   232: goto            53
            //   235: aload           destination$iv$iv
            //   237: checkcast       Ljava/util/List;
            //   240: nop            
            //   241: checkcast       Ljava/util/Collection;
            //   244: astore_3       
            //   245: nop            
            //   246: iconst_0       
            //   247: istore          $i$f$toTypedArray
            //   249: aload_3         /* $this$toTypedArray$iv */
            //   250: astore          thisCollection$iv
            //   252: aload           thisCollection$iv
            //   254: iconst_0       
            //   255: anewarray       Ljava/lang/Object;
            //   258: invokeinterface java/util/Collection.toArray:([Ljava/lang/Object;)[Ljava/lang/Object;
            //   263: astore_2        /* newArgs */
            //   264: aload_0         /* this */
            //   265: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller$MultiFieldValueClassPrimaryConstructorCaller.constructorImpl:Ljava/lang/reflect/Method;
            //   268: aconst_null    
            //   269: aload_2         /* newArgs */
            //   270: aload_2         /* newArgs */
            //   271: arraylength    
            //   272: invokestatic    java/util/Arrays.copyOf:([Ljava/lang/Object;I)[Ljava/lang/Object;
            //   275: invokevirtual   java/lang/reflect/Method.invoke:(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
            //   278: pop            
            //   279: aload_0         /* this */
            //   280: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller$MultiFieldValueClassPrimaryConstructorCaller.boxMethod:Ljava/lang/reflect/Method;
            //   283: aconst_null    
            //   284: aload_2         /* newArgs */
            //   285: aload_2         /* newArgs */
            //   286: arraylength    
            //   287: invokestatic    java/util/Arrays.copyOf:([Ljava/lang/Object;I)[Ljava/lang/Object;
            //   290: invokevirtual   java/lang/reflect/Method.invoke:(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
            //   293: areturn        
            //    StackMapTable: 00 06 FF 00 35 00 09 07 00 02 00 00 00 00 00 07 00 90 00 07 00 9A 00 00 FF 00 5E 00 14 07 00 02 00 00 00 00 00 07 00 90 00 07 00 9A 00 00 00 07 00 04 00 00 00 00 07 00 90 00 07 00 9A 00 00 FF 00 37 00 12 07 00 02 00 00 00 00 00 07 00 90 00 07 00 9A 00 00 00 00 00 00 00 00 07 00 90 00 00 FF 00 08 00 0D 07 00 02 00 00 00 00 00 07 00 90 00 07 00 9A 00 00 00 07 00 04 00 01 07 00 98 FF 00 05 00 09 07 00 02 00 00 00 00 00 07 00 90 00 07 00 9A 00 01 07 00 98 F9 00 0F
            // 
            // The error that occurred was:
            // 
            // java.lang.NullPointerException
            // 
            throw new IllegalStateException("An error occurred while decompiling this method.");
        }
    }
}
