// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.calls;

import kotlin.reflect.jvm.internal.impl.descriptors.ParameterDescriptor;
import kotlin.reflect.jvm.internal.KDeclarationContainerImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import java.lang.reflect.Method;
import kotlin.reflect.jvm.internal.impl.resolve.InlineClassesUtilsKt;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import org.jetbrains.annotations.Nullable;
import java.util.List;
import java.lang.reflect.Type;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import java.lang.reflect.Member;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { "\u0000R\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0000\u0018\u0000*\f\b\u0000\u0010\u0001 \u0001*\u0004\u0018\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003:\u0002()B%\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010 \u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\"J\u001b\u0010$\u001a\u0004\u0018\u00010%2\n\u0010&\u001a\u0006\u0012\u0002\b\u00030\u001dH\u0016¢\u0006\u0002\u0010'R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\u00028\u0000X\u0096\u0004¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001fR\u000e\u0010#\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006*" }, d2 = { "Lkotlin/reflect/jvm/internal/calls/ValueClassAwareCaller;", "M", "Ljava/lang/reflect/Member;", "Lkotlin/reflect/jvm/internal/calls/Caller;", "descriptor", "Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;", "oldCaller", "isDefault", "", "<init>", "(Lorg/jetbrains/kotlin/descriptors/CallableMemberDescriptor;Lkotlin/reflect/jvm/internal/calls/Caller;Z)V", "caller", "member", "getMember", "()Ljava/lang/reflect/Member;", "Ljava/lang/reflect/Member;", "returnType", "Ljava/lang/reflect/Type;", "getReturnType", "()Ljava/lang/reflect/Type;", "parameterTypes", "", "getParameterTypes", "()Ljava/util/List;", "isBoundInstanceCallWithValueClasses", "()Z", "data", "Lkotlin/reflect/jvm/internal/calls/ValueClassAwareCaller$BoxUnboxData;", "slices", "", "Lkotlin/ranges/IntRange;", "[Lkotlin/ranges/IntRange;", "getRealSlicesOfParameters", "index", "", "hasMfvcParameters", "call", "", "args", "([Ljava/lang/Object;)Ljava/lang/Object;", "BoxUnboxData", "MultiFieldValueClassPrimaryConstructorCaller", "kotlin-reflection" })
@SourceDebugExtension({ "SMAP\nValueClassAwareCaller.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ValueClassAwareCaller.kt\nkotlin/reflect/jvm/internal/calls/ValueClassAwareCaller\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,392:1\n1755#2,3:393\n1557#2:396\n1628#2,3:397\n1755#2,3:409\n1628#2,3:412\n37#3:400\n36#3,3:401\n37#3:405\n36#3,3:406\n37#3:415\n36#3,3:416\n1#4:404\n*S KotlinDebug\n*F\n+ 1 ValueClassAwareCaller.kt\nkotlin/reflect/jvm/internal/calls/ValueClassAwareCaller\n*L\n45#1:393,3\n48#1:396\n48#1:397,3\n166#1:409,3\n184#1:412,3\n48#1:400\n48#1:401,3\n155#1:405\n155#1:406,3\n192#1:415\n192#1:416,3\n*E\n" })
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
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* oldCaller */
        //     7: ldc             "oldCaller"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_0         /* this */
        //    13: invokespecial   java/lang/Object.<init>:()V
        //    16: aload_0         /* this */
        //    17: iload_3         /* isDefault */
        //    18: putfield        kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller.isDefault:Z
        //    21: aload_0         /* this */
        //    22: aload_2         /* oldCaller */
        //    23: instanceof      Lkotlin/reflect/jvm/internal/calls/CallerImpl$Method$BoundStatic;
        //    26: ifeq            377
        //    29: aload_1         /* descriptor */
        //    30: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor.getExtensionReceiverParameter:()Lkotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor;
        //    35: dup            
        //    36: ifnonnull       46
        //    39: pop            
        //    40: aload_1         /* descriptor */
        //    41: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor.getDispatchReceiverParameter:()Lkotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor;
        //    46: dup            
        //    47: ifnull          58
        //    50: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor.getType:()Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //    55: goto            60
        //    58: pop            
        //    59: aconst_null    
        //    60: astore          receiverType
        //    62: aload           receiverType
        //    64: ifnull          373
        //    67: aload           receiverType
        //    69: invokestatic    kotlin/reflect/jvm/internal/impl/resolve/InlineClassesUtilsKt.needsMfvcFlattening:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Z
        //    72: ifeq            373
        //    75: aload_0         /* this */
        //    76: getfield        kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller.isDefault:Z
        //    79: ifeq            191
        //    82: aload_1         /* descriptor */
        //    83: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor.getValueParameters:()Ljava/util/List;
        //    88: dup            
        //    89: ldc             "getValueParameters(...)"
        //    91: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    94: checkcast       Ljava/lang/Iterable;
        //    97: astore          5
        //    99: astore          23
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
        //   159: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor;
        //   162: astore          it
        //   164: iconst_0       
        //   165: istore          $i$a$-any-ValueClassAwareCaller$caller$1
        //   167: aload           it
        //   169: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor.declaresDefaultValue:()Z
        //   174: ifeq            138
        //   177: iconst_1       
        //   178: goto            182
        //   181: iconst_0       
        //   182: istore          24
        //   184: aload           23
        //   186: iload           24
        //   188: ifeq            373
        //   191: aload           receiverType
        //   193: invokestatic    kotlin/reflect/jvm/internal/impl/types/TypeSubstitutionKt.asSimpleType:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   196: invokestatic    kotlin/reflect/jvm/internal/calls/ValueClassAwareCallerKt.getMfvcUnboxMethods:(Lkotlin/reflect/jvm/internal/impl/types/SimpleType;)Ljava/util/List;
        //   199: dup            
        //   200: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   203: astore          unboxMethods
        //   205: aload           unboxMethods
        //   207: checkcast       Ljava/lang/Iterable;
        //   210: astore          7
        //   212: astore          23
        //   214: iconst_0       
        //   215: istore          $i$f$map
        //   217: aload           $this$map$iv
        //   219: astore          9
        //   221: new             Ljava/util/ArrayList;
        //   224: dup            
        //   225: aload           $this$map$iv
        //   227: bipush          10
        //   229: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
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
        //   280: astore          24
        //   282: iconst_0       
        //   283: istore          $i$a$-map-ValueClassAwareCaller$caller$boundReceiverComponents$1
        //   285: aload           it
        //   287: aload_2         /* oldCaller */
        //   288: checkcast       Lkotlin/reflect/jvm/internal/calls/CallerImpl$Method$BoundStatic;
        //   291: invokevirtual   kotlin/reflect/jvm/internal/calls/CallerImpl$Method$BoundStatic.getBoundReceiver$kotlin_reflection:()Ljava/lang/Object;
        //   294: iconst_0       
        //   295: anewarray       Ljava/lang/Object;
        //   298: invokevirtual   java/lang/reflect/Method.invoke:(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
        //   301: aload           24
        //   303: swap           
        //   304: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   309: pop            
        //   310: goto            252
        //   313: aload           destination$iv$iv
        //   315: checkcast       Ljava/util/List;
        //   318: nop            
        //   319: aload           23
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
        //   348: new             Lkotlin/reflect/jvm/internal/calls/CallerImpl$Method$BoundStaticMultiFieldValueClass;
        //   351: dup            
        //   352: aload_2         /* oldCaller */
        //   353: checkcast       Lkotlin/reflect/jvm/internal/calls/CallerImpl$Method;
        //   356: invokevirtual   kotlin/reflect/jvm/internal/calls/CallerImpl$Method.getMember:()Ljava/lang/reflect/Member;
        //   359: checkcast       Ljava/lang/reflect/Method;
        //   362: aload           boundReceiverComponents
        //   364: invokespecial   kotlin/reflect/jvm/internal/calls/CallerImpl$Method$BoundStaticMultiFieldValueClass.<init>:(Ljava/lang/reflect/Method;[Ljava/lang/Object;)V
        //   367: checkcast       Lkotlin/reflect/jvm/internal/calls/Caller;
        //   370: goto            378
        //   373: aload_2         /* oldCaller */
        //   374: goto            378
        //   377: aload_2         /* oldCaller */
        //   378: putfield        kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller.caller:Lkotlin/reflect/jvm/internal/calls/Caller;
        //   381: aload_0         /* this */
        //   382: aload_0         /* this */
        //   383: getfield        kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller.caller:Lkotlin/reflect/jvm/internal/calls/Caller;
        //   386: invokeinterface kotlin/reflect/jvm/internal/calls/Caller.getMember:()Ljava/lang/reflect/Member;
        //   391: putfield        kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller.member:Ljava/lang/reflect/Member;
        //   394: aload_0         /* this */
        //   395: aload_0         /* this */
        //   396: checkcast       Lkotlin/reflect/jvm/internal/calls/ValueClassAwareCaller;
        //   399: astore          5
        //   401: astore          23
        //   403: iconst_0       
        //   404: istore          $i$a$-run-ValueClassAwareCaller$data$1
        //   406: aload_1         /* descriptor */
        //   407: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor.getReturnType:()Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   412: dup            
        //   413: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   416: astore          returnType
        //   418: aload_1         /* descriptor */
        //   419: instanceof      Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   422: ifeq            478
        //   425: aload_1         /* descriptor */
        //   426: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   429: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor.isSuspend:()Z
        //   434: ifeq            478
        //   437: aload           returnType
        //   439: invokestatic    kotlin/reflect/jvm/internal/impl/resolve/InlineClassesUtilsKt.substitutedUnderlyingType:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   442: dup            
        //   443: ifnull          469
        //   446: astore          it
        //   448: iconst_0       
        //   449: istore          $i$a$-let-ValueClassAwareCaller$data$1$box$1
        //   451: aload           it
        //   453: invokestatic    kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.isPrimitiveType:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Z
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
        //   480: invokestatic    kotlin/reflect/jvm/internal/calls/ValueClassAwareCallerKt.access$toInlineClass:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Ljava/lang/Class;
        //   483: dup            
        //   484: ifnull          494
        //   487: aload_1         /* descriptor */
        //   488: invokestatic    kotlin/reflect/jvm/internal/calls/ValueClassAwareCallerKt.access$getBoxMethod:(Ljava/lang/Class;Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;)Ljava/lang/reflect/Method;
        //   491: goto            496
        //   494: pop            
        //   495: aconst_null    
        //   496: astore          box
        //   498: aload_1         /* descriptor */
        //   499: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor;
        //   502: invokestatic    kotlin/reflect/jvm/internal/impl/resolve/InlineClassesUtilsKt.isGetterOfUnderlyingPropertyOfValueClass:(Lkotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor;)Z
        //   505: ifeq            530
        //   508: new             Lkotlin/reflect/jvm/internal/calls/ValueClassAwareCaller$BoxUnboxData;
        //   511: dup            
        //   512: getstatic       kotlin/ranges/IntRange.Companion:Lkotlin/ranges/IntRange$Companion;
        //   515: invokevirtual   kotlin/ranges/IntRange$Companion.getEMPTY:()Lkotlin/ranges/IntRange;
        //   518: iconst_0       
        //   519: anewarray       Ljava/util/List;
        //   522: aload           box
        //   524: invokespecial   kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller$BoxUnboxData.<init>:(Lkotlin/ranges/IntRange;[Ljava/util/List;Ljava/lang/reflect/Method;)V
        //   527: goto            999
        //   530: nop            
        //   531: aload           $this$data_u24lambda_u245
        //   533: getfield        kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller.caller:Lkotlin/reflect/jvm/internal/calls/Caller;
        //   536: instanceof      Lkotlin/reflect/jvm/internal/calls/CallerImpl$Method$BoundStatic;
        //   539: ifeq            560
        //   542: aload           $this$data_u24lambda_u245
        //   544: getfield        kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller.caller:Lkotlin/reflect/jvm/internal/calls/Caller;
        //   547: checkcast       Lkotlin/reflect/jvm/internal/calls/CallerImpl$Method$BoundStatic;
        //   550: invokevirtual   kotlin/reflect/jvm/internal/calls/CallerImpl$Method$BoundStatic.isCallByToValueClassMangledMethod$kotlin_reflection:()Z
        //   553: ifne            560
        //   556: iconst_m1      
        //   557: goto            649
        //   560: aload           $this$data_u24lambda_u245
        //   562: getfield        kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller.caller:Lkotlin/reflect/jvm/internal/calls/Caller;
        //   565: instanceof      Lkotlin/reflect/jvm/internal/calls/CallerImpl$Method$BoundStaticMultiFieldValueClass;
        //   568: ifeq            575
        //   571: iconst_m1      
        //   572: goto            649
        //   575: aload_1         /* descriptor */
        //   576: instanceof      Lkotlin/reflect/jvm/internal/impl/descriptors/ConstructorDescriptor;
        //   579: ifeq            601
        //   582: aload           $this$data_u24lambda_u245
        //   584: getfield        kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller.caller:Lkotlin/reflect/jvm/internal/calls/Caller;
        //   587: instanceof      Lkotlin/reflect/jvm/internal/calls/BoundCaller;
        //   590: ifeq            597
        //   593: iconst_m1      
        //   594: goto            649
        //   597: iconst_0       
        //   598: goto            649
        //   601: aload_1         /* descriptor */
        //   602: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor.getDispatchReceiverParameter:()Lkotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor;
        //   607: ifnull          648
        //   610: aload           $this$data_u24lambda_u245
        //   612: getfield        kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller.caller:Lkotlin/reflect/jvm/internal/calls/Caller;
        //   615: instanceof      Lkotlin/reflect/jvm/internal/calls/BoundCaller;
        //   618: ifne            648
        //   621: aload_1         /* descriptor */
        //   622: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor.getContainingDeclaration:()Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //   627: dup            
        //   628: ldc_w           "getContainingDeclaration(...)"
        //   631: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   634: invokestatic    kotlin/reflect/jvm/internal/impl/resolve/InlineClassesUtilsKt.isValueClass:(Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;)Z
        //   637: ifeq            644
        //   640: iconst_0       
        //   641: goto            649
        //   644: iconst_1       
        //   645: goto            649
        //   648: iconst_0       
        //   649: istore          shift
        //   651: aload           $this$data_u24lambda_u245
        //   653: getfield        kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller.caller:Lkotlin/reflect/jvm/internal/calls/Caller;
        //   656: instanceof      Lkotlin/reflect/jvm/internal/calls/CallerImpl$Method$BoundStaticMultiFieldValueClass;
        //   659: ifeq            677
        //   662: aload           $this$data_u24lambda_u245
        //   664: getfield        kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller.caller:Lkotlin/reflect/jvm/internal/calls/Caller;
        //   667: checkcast       Lkotlin/reflect/jvm/internal/calls/CallerImpl$Method$BoundStaticMultiFieldValueClass;
        //   670: invokevirtual   kotlin/reflect/jvm/internal/calls/CallerImpl$Method$BoundStaticMultiFieldValueClass.getReceiverComponentsCount:()I
        //   673: ineg           
        //   674: goto            679
        //   677: iload           shift
        //   679: istore          flattenedShift
        //   681: aload_1         /* descriptor */
        //   682: aload           $this$data_u24lambda_u245
        //   684: getfield        kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller.caller:Lkotlin/reflect/jvm/internal/calls/Caller;
        //   687: invokeinterface kotlin/reflect/jvm/internal/calls/Caller.getMember:()Ljava/lang/reflect/Member;
        //   692: getstatic       kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller$$Lambda$0.INSTANCE:Lkotlin/reflect/jvm/internal/calls/ValueClassAwareCaller$$Lambda$0;
        //   695: invokestatic    kotlin/reflect/jvm/internal/calls/ValueClassAwareCallerKt.access$makeKotlinParameterTypes:(Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;Ljava/lang/reflect/Member;Lkotlin/jvm/functions/Function1;)Ljava/util/List;
        //   698: astore          kotlinParameterTypes
        //   700: aload           kotlinParameterTypes
        //   702: checkcast       Ljava/lang/Iterable;
        //   705: astore          13
        //   707: iconst_0       
        //   708: istore          14
        //   710: aload           13
        //   712: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   717: astore          15
        //   719: aload           15
        //   721: invokeinterface java/util/Iterator.hasNext:()Z
        //   726: ifeq            786
        //   729: aload           15
        //   731: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   736: astore          16
        //   738: iload           14
        //   740: aload           16
        //   742: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   745: astore          17
        //   747: istore          18
        //   749: iconst_0       
        //   750: istore          $i$a$-sumOfInt-ValueClassAwareCaller$data$1$totalParametersTypeSize$1
        //   752: aload           it
        //   754: invokestatic    kotlin/reflect/jvm/internal/impl/types/TypeSubstitutionKt.asSimpleType:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   757: invokestatic    kotlin/reflect/jvm/internal/calls/ValueClassAwareCallerKt.getMfvcUnboxMethods:(Lkotlin/reflect/jvm/internal/impl/types/SimpleType;)Ljava/util/List;
        //   760: dup            
        //   761: ifnull          772
        //   764: invokeinterface java/util/List.size:()I
        //   769: goto            774
        //   772: pop            
        //   773: iconst_1       
        //   774: istore          20
        //   776: iload           18
        //   778: iload           20
        //   780: iadd           
        //   781: istore          14
        //   783: goto            719
        //   786: iload           14
        //   788: istore          totalParametersTypeSize
        //   790: aload           $this$data_u24lambda_u245
        //   792: getfield        kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller.isDefault:Z
        //   795: ifeq            813
        //   798: iload           totalParametersTypeSize
        //   800: bipush          32
        //   802: iadd           
        //   803: iconst_1       
        //   804: isub           
        //   805: bipush          32
        //   807: idiv           
        //   808: iconst_1       
        //   809: iadd           
        //   810: goto            814
        //   813: iconst_0       
        //   814: aload_1         /* descriptor */
        //   815: instanceof      Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   818: ifeq            837
        //   821: aload_1         /* descriptor */
        //   822: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   825: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor.isSuspend:()Z
        //   830: ifeq            837
        //   833: iconst_1       
        //   834: goto            838
        //   837: iconst_0       
        //   838: iadd           
        //   839: istore          extraArgumentsTail
        //   841: iload           totalParametersTypeSize
        //   843: iload           flattenedShift
        //   845: iadd           
        //   846: iload           extraArgumentsTail
        //   848: iadd           
        //   849: istore          expectedArgsSize
        //   851: aload           $this$data_u24lambda_u245
        //   853: checkcast       Lkotlin/reflect/jvm/internal/calls/Caller;
        //   856: iload           expectedArgsSize
        //   858: aload_1         /* descriptor */
        //   859: aload           $this$data_u24lambda_u245
        //   861: getfield        kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller.isDefault:Z
        //   864: invokestatic    kotlin/reflect/jvm/internal/calls/ValueClassAwareCallerKt.access$checkParametersSize:(Lkotlin/reflect/jvm/internal/calls/Caller;ILkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;Z)V
        //   867: iload           shift
        //   869: iconst_0       
        //   870: invokestatic    java/lang/Math.max:(II)I
        //   873: aload           kotlinParameterTypes
        //   875: invokeinterface java/util/List.size:()I
        //   880: iload           shift
        //   882: iadd           
        //   883: invokestatic    kotlin/ranges/RangesKt.until:(II)Lkotlin/ranges/IntRange;
        //   886: astore          argumentRange
        //   888: iconst_0       
        //   889: istore          17
        //   891: iload           expectedArgsSize
        //   893: anewarray       Ljava/util/List;
        //   896: astore          19
        //   898: iload           17
        //   900: iload           expectedArgsSize
        //   902: if_icmpge       982
        //   905: iload           17
        //   907: istore          21
        //   909: aload           19
        //   911: iload           21
        //   913: aload           argumentRange
        //   915: invokevirtual   kotlin/ranges/IntRange.getFirst:()I
        //   918: istore          22
        //   920: iload           21
        //   922: aload           argumentRange
        //   924: invokevirtual   kotlin/ranges/IntRange.getLast:()I
        //   927: if_icmpgt       945
        //   930: iload           22
        //   932: iload           21
        //   934: if_icmpgt       941
        //   937: iconst_1       
        //   938: goto            946
        //   941: iconst_0       
        //   942: goto            946
        //   945: iconst_0       
        //   946: ifeq            974
        //   949: aload           kotlinParameterTypes
        //   951: iload           21
        //   953: iload           shift
        //   955: isub           
        //   956: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   961: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   964: invokestatic    kotlin/reflect/jvm/internal/impl/types/TypeSubstitutionKt.asSimpleType:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   967: aload_1         /* descriptor */
        //   968: invokestatic    kotlin/reflect/jvm/internal/calls/ValueClassAwareCallerKt.access$getValueClassUnboxMethods:(Lkotlin/reflect/jvm/internal/impl/types/SimpleType;Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;)Ljava/util/List;
        //   971: goto            975
        //   974: aconst_null    
        //   975: aastore        
        //   976: iinc            17, 1
        //   979: goto            898
        //   982: aload           19
        //   984: astore          unbox
        //   986: new             Lkotlin/reflect/jvm/internal/calls/ValueClassAwareCaller$BoxUnboxData;
        //   989: dup            
        //   990: aload           argumentRange
        //   992: aload           unbox
        //   994: aload           box
        //   996: invokespecial   kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller$BoxUnboxData.<init>:(Lkotlin/ranges/IntRange;[Ljava/util/List;Ljava/lang/reflect/Method;)V
        //   999: aload           23
        //  1001: swap           
        //  1002: nop            
        //  1003: putfield        kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller.data:Lkotlin/reflect/jvm/internal/calls/ValueClassAwareCaller$BoxUnboxData;
        //  1006: aload_0         /* this */
        //  1007: invokestatic    kotlin/collections/CollectionsKt.createListBuilder:()Ljava/util/List;
        //  1010: astore          4
        //  1012: aload           4
        //  1014: astore          5
        //  1016: astore          23
        //  1018: iconst_0       
        //  1019: istore          $i$a$-buildList-ValueClassAwareCaller$slices$1
        //  1021: aload_0         /* this */
        //  1022: getfield        kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller.caller:Lkotlin/reflect/jvm/internal/calls/Caller;
        //  1025: astore          7
        //  1027: aload           7
        //  1029: instanceof      Lkotlin/reflect/jvm/internal/calls/CallerImpl$Method$BoundStaticMultiFieldValueClass;
        //  1032: ifeq            1049
        //  1035: aload_0         /* this */
        //  1036: getfield        kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller.caller:Lkotlin/reflect/jvm/internal/calls/Caller;
        //  1039: checkcast       Lkotlin/reflect/jvm/internal/calls/CallerImpl$Method$BoundStaticMultiFieldValueClass;
        //  1042: invokevirtual   kotlin/reflect/jvm/internal/calls/CallerImpl$Method$BoundStaticMultiFieldValueClass.getBoundReceiverComponents$kotlin_reflection:()[Ljava/lang/Object;
        //  1045: arraylength    
        //  1046: goto            1062
        //  1049: aload           7
        //  1051: instanceof      Lkotlin/reflect/jvm/internal/calls/CallerImpl$Method$BoundStatic;
        //  1054: ifeq            1061
        //  1057: iconst_1       
        //  1058: goto            1062
        //  1061: iconst_0       
        //  1062: istore          currentOffset
        //  1064: iload           currentOffset
        //  1066: ifle            1083
        //  1069: aload           $this$slices_u24lambda_u246
        //  1071: iconst_0       
        //  1072: iload           currentOffset
        //  1074: invokestatic    kotlin/ranges/RangesKt.until:(II)Lkotlin/ranges/IntRange;
        //  1077: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //  1082: pop            
        //  1083: aload_0         /* this */
        //  1084: getfield        kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller.data:Lkotlin/reflect/jvm/internal/calls/ValueClassAwareCaller$BoxUnboxData;
        //  1087: invokevirtual   kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller$BoxUnboxData.getUnboxParameters:()[Ljava/util/List;
        //  1090: astore          7
        //  1092: iconst_0       
        //  1093: istore          9
        //  1095: aload           7
        //  1097: arraylength    
        //  1098: istore          10
        //  1100: iload           9
        //  1102: iload           10
        //  1104: if_icmpge       1163
        //  1107: aload           7
        //  1109: iload           9
        //  1111: aaload         
        //  1112: astore          parameterUnboxMethods
        //  1114: aload           parameterUnboxMethods
        //  1116: dup            
        //  1117: ifnull          1128
        //  1120: invokeinterface java/util/List.size:()I
        //  1125: goto            1130
        //  1128: pop            
        //  1129: iconst_1       
        //  1130: istore          length
        //  1132: aload           $this$slices_u24lambda_u246
        //  1134: iload           currentOffset
        //  1136: iload           currentOffset
        //  1138: iload           length
        //  1140: iadd           
        //  1141: invokestatic    kotlin/ranges/RangesKt.until:(II)Lkotlin/ranges/IntRange;
        //  1144: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //  1149: pop            
        //  1150: iload           currentOffset
        //  1152: iload           length
        //  1154: iadd           
        //  1155: istore          currentOffset
        //  1157: iinc            9, 1
        //  1160: goto            1100
        //  1163: nop            
        //  1164: aload           23
        //  1166: aload           4
        //  1168: invokestatic    kotlin/collections/CollectionsKt.build:(Ljava/util/List;)Ljava/util/List;
        //  1171: checkcast       Ljava/util/Collection;
        //  1174: astore          4
        //  1176: nop            
        //  1177: iconst_0       
        //  1178: istore          $i$f$toTypedArray
        //  1180: aload           $this$toTypedArray$iv
        //  1182: astore          thisCollection$iv
        //  1184: aload           thisCollection$iv
        //  1186: iconst_0       
        //  1187: anewarray       Lkotlin/ranges/IntRange;
        //  1190: invokeinterface java/util/Collection.toArray:([Ljava/lang/Object;)[Ljava/lang/Object;
        //  1195: checkcast       [Lkotlin/ranges/IntRange;
        //  1198: putfield        kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller.slices:[Lkotlin/ranges/IntRange;
        //  1201: aload_0         /* this */
        //  1202: aload_0         /* this */
        //  1203: getfield        kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller.data:Lkotlin/reflect/jvm/internal/calls/ValueClassAwareCaller$BoxUnboxData;
        //  1206: invokevirtual   kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller$BoxUnboxData.getArgumentRange:()Lkotlin/ranges/IntRange;
        //  1209: checkcast       Ljava/lang/Iterable;
        //  1212: astore          4
        //  1214: astore          23
        //  1216: iconst_0       
        //  1217: istore          $i$f$any
        //  1219: aload           $this$any$iv
        //  1221: instanceof      Ljava/util/Collection;
        //  1224: ifeq            1244
        //  1227: aload           $this$any$iv
        //  1229: checkcast       Ljava/util/Collection;
        //  1232: invokeinterface java/util/Collection.isEmpty:()Z
        //  1237: ifeq            1244
        //  1240: iconst_0       
        //  1241: goto            1321
        //  1244: aload           $this$any$iv
        //  1246: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //  1251: astore          6
        //  1253: aload           6
        //  1255: invokeinterface java/util/Iterator.hasNext:()Z
        //  1260: ifeq            1320
        //  1263: aload           6
        //  1265: checkcast       Lkotlin/collections/IntIterator;
        //  1268: invokevirtual   kotlin/collections/IntIterator.nextInt:()I
        //  1271: istore          element$iv
        //  1273: iload           element$iv
        //  1275: istore          it
        //  1277: iconst_0       
        //  1278: istore          $i$a$-any-ValueClassAwareCaller$hasMfvcParameters$1
        //  1280: aload_0         /* this */
        //  1281: getfield        kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller.data:Lkotlin/reflect/jvm/internal/calls/ValueClassAwareCaller$BoxUnboxData;
        //  1284: invokevirtual   kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller$BoxUnboxData.getUnboxParameters:()[Ljava/util/List;
        //  1287: iload           it
        //  1289: aaload         
        //  1290: dup            
        //  1291: ifnonnull       1299
        //  1294: pop            
        //  1295: iconst_0       
        //  1296: goto            1313
        //  1299: invokeinterface java/util/List.size:()I
        //  1304: iconst_1       
        //  1305: if_icmple       1312
        //  1308: iconst_1       
        //  1309: goto            1313
        //  1312: iconst_0       
        //  1313: ifeq            1253
        //  1316: iconst_1       
        //  1317: goto            1321
        //  1320: iconst_0       
        //  1321: istore          24
        //  1323: aload           23
        //  1325: iload           24
        //  1327: putfield        kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller.hasMfvcParameters:Z
        //  1330: return         
        //    Signature:
        //  (Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;Lkotlin/reflect/jvm/internal/calls/Caller<+TM;>;Z)V
        //    StackMapTable: 00 3C FF 00 2E 00 03 07 00 02 07 00 68 07 00 07 00 02 07 00 02 07 00 71 FF 00 0B 00 03 07 00 02 07 00 68 07 00 07 00 02 07 00 02 07 00 71 FF 00 01 00 03 07 00 02 07 00 68 07 00 07 00 02 07 00 02 07 00 77 FF 00 44 00 18 07 00 02 07 00 68 07 00 07 00 07 00 77 07 00 87 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 02 00 00 FF 00 08 00 18 07 00 02 07 00 68 07 00 07 00 07 00 77 00 00 07 00 92 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 02 00 00 FF 00 2A 00 18 07 00 02 07 00 68 07 00 07 00 07 00 77 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 02 00 00 40 01 FF 00 08 00 05 07 00 02 07 00 68 07 00 07 00 07 00 77 00 01 07 00 02 FF 00 3C 00 18 07 00 02 07 00 68 07 00 07 00 00 00 00 00 00 00 07 00 89 00 07 00 92 00 00 00 00 00 00 00 00 00 00 07 00 02 00 00 FF 00 3C 00 18 07 00 02 07 00 68 07 00 07 00 00 00 00 00 00 00 07 00 89 00 00 00 00 00 00 00 00 00 00 00 00 07 00 02 00 00 FF 00 3B 00 03 07 00 02 07 00 68 07 00 07 00 01 07 00 02 43 07 00 02 FF 00 00 00 02 07 00 02 07 00 68 00 02 07 00 02 07 00 07 FF 00 56 00 18 07 00 02 07 00 68 00 00 00 07 00 02 00 07 00 77 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 02 00 00 43 07 00 77 41 01 06 FF 00 0F 00 18 07 00 02 07 00 68 00 00 00 07 00 02 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 02 00 01 07 00 F0 41 07 00 BB FF 00 21 00 18 07 00 02 07 00 68 00 00 00 07 00 02 00 00 00 00 07 00 BB 00 00 00 00 00 00 00 00 00 00 00 00 07 00 02 00 00 1D 0E 15 03 2A 03 40 01 FF 00 1B 00 18 07 00 02 07 00 68 00 00 00 07 00 02 00 00 00 00 07 00 BB 01 00 00 00 00 00 00 00 00 00 00 00 07 00 02 00 00 41 01 FF 00 27 00 18 07 00 02 07 00 68 00 00 00 07 00 02 00 00 07 00 C8 00 07 00 BB 01 01 00 01 07 00 92 00 00 00 00 00 00 00 07 00 02 00 00 FF 00 34 00 18 07 00 02 07 00 68 00 00 00 07 00 02 00 00 07 00 C8 00 07 00 BB 01 01 00 00 07 00 92 00 00 01 00 00 00 00 07 00 02 00 01 07 00 C8 41 01 FF 00 0B 00 18 07 00 02 07 00 68 00 00 00 07 00 02 00 00 07 00 C8 00 07 00 BB 01 01 00 01 00 00 00 00 00 00 00 00 07 00 02 00 00 FF 00 1A 00 18 07 00 02 07 00 68 00 00 00 07 00 02 00 00 07 00 C8 01 07 00 BB 01 01 00 00 00 00 00 00 00 00 00 00 07 00 02 00 00 40 01 56 01 FF 00 00 00 18 07 00 02 07 00 68 00 00 00 07 00 02 00 00 07 00 C8 01 07 00 BB 01 01 00 00 00 00 00 00 00 00 00 00 07 00 02 00 02 01 01 FF 00 3B 00 18 07 00 02 07 00 68 00 00 00 00 00 00 07 00 C8 00 07 00 BB 01 00 00 01 07 00 40 00 01 00 07 01 34 00 00 00 07 00 02 00 00 FF 00 2A 00 18 07 00 02 07 00 68 00 00 00 00 00 00 07 00 C8 00 07 00 BB 01 00 00 01 07 00 40 00 01 00 07 01 34 00 01 00 07 00 02 00 02 07 01 34 01 FF 00 03 00 18 07 00 02 07 00 68 00 00 00 00 00 00 07 00 C8 00 07 00 BB 01 00 00 01 07 00 40 00 01 00 07 01 34 00 01 00 07 00 02 00 02 07 01 34 01 FF 00 00 00 18 07 00 02 07 00 68 00 00 00 00 00 00 07 00 C8 00 07 00 BB 01 00 00 01 07 00 40 00 01 00 07 01 34 00 01 00 07 00 02 00 03 07 01 34 01 01 FF 00 1B 00 18 07 00 02 07 00 68 00 00 00 00 00 00 07 00 C8 00 07 00 BB 01 00 00 01 07 00 40 00 01 00 07 01 34 00 00 00 07 00 02 00 02 07 01 34 01 FF 00 00 00 18 07 00 02 07 00 68 00 00 00 00 00 00 07 00 C8 00 07 00 BB 01 00 00 01 07 00 40 00 01 00 07 01 34 00 00 00 07 00 02 00 03 07 01 34 01 07 00 C8 FF 00 06 00 18 07 00 02 00 00 00 00 00 00 00 00 00 07 00 BB 00 00 00 00 07 00 40 00 00 00 07 01 34 00 00 00 07 00 02 00 00 FF 00 10 00 18 07 00 02 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 02 00 01 07 00 51 FF 00 31 00 18 07 00 02 00 00 00 07 00 C8 07 00 C8 00 07 00 07 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 02 00 00 FF 00 0B 00 18 07 00 02 00 00 00 07 00 C8 07 00 C8 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 02 00 00 40 01 FF 00 14 00 18 07 00 02 00 00 00 07 00 C8 07 00 C8 00 00 01 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 02 00 00 FF 00 10 00 18 07 00 02 00 00 00 07 00 C8 07 00 C8 00 07 01 34 01 01 01 00 00 00 00 00 00 00 00 00 00 00 00 07 00 02 00 00 5B 07 00 C8 41 01 FF 00 20 00 18 07 00 02 00 00 00 07 00 C8 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 02 00 00 FF 00 50 00 18 07 00 02 00 00 00 07 00 87 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 02 00 00 FF 00 08 00 18 07 00 02 00 00 00 00 00 07 00 92 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 02 00 00 6D 07 00 C8 0C 40 01 FF 00 06 00 18 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 02 00 00 40 01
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
    
    @Override
    public boolean isBoundInstanceCallWithValueClasses() {
        return this.caller instanceof CallerImpl.Method.BoundInstance;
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
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_0         /* this */
        //     8: getfield        kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller.data:Lkotlin/reflect/jvm/internal/calls/ValueClassAwareCaller$BoxUnboxData;
        //    11: invokevirtual   kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller$BoxUnboxData.getArgumentRange:()Lkotlin/ranges/IntRange;
        //    14: astore_2        /* range */
        //    15: aload_0         /* this */
        //    16: getfield        kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller.data:Lkotlin/reflect/jvm/internal/calls/ValueClassAwareCaller$BoxUnboxData;
        //    19: invokevirtual   kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller$BoxUnboxData.getUnboxParameters:()[Ljava/util/List;
        //    22: astore_3        /* unbox */
        //    23: aload_0         /* this */
        //    24: getfield        kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller.data:Lkotlin/reflect/jvm/internal/calls/ValueClassAwareCaller$BoxUnboxData;
        //    27: invokevirtual   kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller$BoxUnboxData.getBox:()Ljava/lang/reflect/Method;
        //    30: astore          box
        //    32: nop            
        //    33: aload_2         /* range */
        //    34: invokevirtual   kotlin/ranges/IntRange.isEmpty:()Z
        //    37: ifeq            44
        //    40: aload_1         /* args */
        //    41: goto            508
        //    44: aload_0         /* this */
        //    45: getfield        kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller.hasMfvcParameters:Z
        //    48: ifeq            353
        //    51: aload_1         /* args */
        //    52: arraylength    
        //    53: invokestatic    kotlin/collections/CollectionsKt.createListBuilder:(I)Ljava/util/List;
        //    56: astore          7
        //    58: aload           7
        //    60: astore          $this$call_u24lambda_u249
        //    62: iconst_0       
        //    63: istore          $i$a$-buildList-ValueClassAwareCaller$call$unboxedArguments$1
        //    65: iconst_0       
        //    66: istore          index
        //    68: aload_2         /* range */
        //    69: invokevirtual   kotlin/ranges/IntRange.getFirst:()I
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
        //   100: invokevirtual   kotlin/ranges/IntRange.getFirst:()I
        //   103: istore          index
        //   105: aload_2         /* range */
        //   106: invokevirtual   kotlin/ranges/IntRange.getLast:()I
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
        //   219: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   222: checkcast       Ljava/lang/reflect/Type;
        //   225: invokestatic    kotlin/reflect/jvm/internal/UtilKt.defaultPrimitiveValue:(Ljava/lang/reflect/Type;)Ljava/lang/Object;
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
        //   275: invokevirtual   kotlin/ranges/IntRange.getLast:()I
        //   278: iconst_1       
        //   279: iadd           
        //   280: istore          index
        //   282: aload_1         /* args */
        //   283: invokestatic    kotlin/collections/ArraysKt.getLastIndex:([Ljava/lang/Object;)I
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
        //   323: invokestatic    kotlin/collections/CollectionsKt.build:(Ljava/util/List;)Ljava/util/List;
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
        //   383: invokevirtual   kotlin/ranges/IntRange.getFirst:()I
        //   386: istore          10
        //   388: iload           9
        //   390: aload_2         /* range */
        //   391: invokevirtual   kotlin/ranges/IntRange.getLast:()I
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
        //   424: invokestatic    kotlin/collections/CollectionsKt.single:(Ljava/util/List;)Ljava/lang/Object;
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
        //   483: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   486: checkcast       Ljava/lang/reflect/Type;
        //   489: invokestatic    kotlin/reflect/jvm/internal/UtilKt.defaultPrimitiveValue:(Ljava/lang/reflect/Type;)Ljava/lang/Object;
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
        //   511: getfield        kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller.caller:Lkotlin/reflect/jvm/internal/calls/Caller;
        //   514: aload           unboxedArguments
        //   516: invokeinterface kotlin/reflect/jvm/internal/calls/Caller.call:([Ljava/lang/Object;)Ljava/lang/Object;
        //   521: astore          result
        //   523: aload           result
        //   525: invokestatic    kotlin/coroutines/intrinsics/IntrinsicsKt.getCOROUTINE_SUSPENDED:()Ljava/lang/Object;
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
        //    StackMapTable: 00 1D FE 00 2C 07 00 40 07 01 34 07 00 BB FF 00 1D 00 0C 07 00 02 07 01 AD 07 00 40 07 01 34 07 00 BB 00 00 07 00 C8 07 00 C8 00 01 01 00 00 F8 00 18 FE 00 12 00 01 01 FF 00 23 00 11 07 00 02 07 01 AD 07 00 40 07 01 34 07 00 BB 00 00 07 00 C8 07 00 C8 00 01 01 00 07 00 05 00 00 07 00 92 00 00 FF 00 36 00 14 07 00 02 07 01 AD 07 00 40 07 01 34 07 00 BB 00 00 07 00 C8 07 00 C8 00 01 01 00 07 00 05 00 00 07 00 92 00 07 00 BB 07 00 89 00 01 07 00 05 FF 00 12 00 14 07 00 02 07 01 AD 07 00 40 07 01 34 07 00 BB 00 00 07 00 C8 07 00 C8 00 01 01 00 07 00 05 00 00 07 00 92 00 00 07 00 89 00 01 07 00 05 FF 00 0B 00 0C 07 00 02 07 01 AD 07 00 40 07 01 34 07 00 BB 00 00 07 00 C8 07 00 C8 00 01 01 00 00 FD 00 07 00 07 00 05 FF 00 0B 00 0C 07 00 02 07 01 AD 07 00 40 07 01 34 07 00 BB 00 00 07 00 C8 07 00 C8 00 01 01 00 01 07 00 05 FF 00 0D 00 09 07 00 02 07 01 AD 07 00 40 00 07 00 BB 00 00 07 00 C8 07 00 C8 00 00 FF 00 14 00 0C 07 00 02 07 01 AD 00 00 07 00 BB 00 00 07 00 C8 07 00 C8 00 01 01 00 00 FF 00 18 00 08 07 00 02 00 00 00 07 00 BB 00 00 07 00 C8 00 00 FF 00 20 00 05 07 00 02 07 01 AD 07 00 40 07 01 34 07 00 BB 00 00 FF 00 0D 00 09 07 00 02 07 01 AD 07 00 40 07 01 34 07 00 BB 00 01 01 07 01 AD 00 00 FF 00 28 00 0A 07 00 02 07 01 AD 07 00 40 07 01 34 07 00 BB 00 01 01 07 01 AD 01 00 02 07 01 AD 01 FF 00 03 00 0A 07 00 02 07 01 AD 07 00 40 07 01 34 07 00 BB 00 01 01 07 01 AD 01 00 02 07 01 AD 01 FF 00 00 00 0A 07 00 02 07 01 AD 07 00 40 07 01 34 07 00 BB 00 01 01 07 01 AD 01 00 03 07 01 AD 01 01 FF 00 13 00 0A 07 00 02 07 01 AD 07 00 40 07 01 34 07 00 BB 00 01 01 07 01 AD 01 00 03 07 01 AD 01 07 00 C8 FF 00 01 00 0A 07 00 02 07 01 AD 07 00 40 07 01 34 07 00 BB 00 01 01 07 01 AD 01 00 03 07 01 AD 01 07 00 BB FF 00 12 00 0C 07 00 02 07 01 AD 07 00 40 07 01 34 07 00 BB 00 01 01 07 01 AD 00 07 00 BB 07 00 05 00 02 07 01 AD 01 FF 00 12 00 0B 07 00 02 07 01 AD 07 00 40 07 01 34 07 00 BB 00 01 01 07 01 AD 00 07 00 BB 00 03 07 01 AD 01 07 00 05 FF 00 15 00 0A 07 00 02 07 01 AD 07 00 40 07 01 34 07 00 BB 00 01 01 07 01 AD 01 00 02 07 01 AD 01 FF 00 03 00 09 07 00 02 07 01 AD 07 00 40 07 01 34 07 00 BB 00 01 01 07 01 AD 00 03 07 01 AD 01 07 00 05 FF 00 06 00 09 07 00 02 00 00 00 07 00 BB 00 00 00 07 01 AD 00 00 FF 00 01 00 05 07 00 02 00 00 00 07 00 BB 00 01 07 01 AD FF 00 19 00 07 00 00 00 00 07 00 BB 00 07 00 05 00 00 FF 00 1B 00 07 00 00 00 00 00 00 07 00 05 00 01 07 00 05 FF 00 02 00 00 00 01 07 00 05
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
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0014\u0010\u0004\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00060\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR!\u0010\u0004\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00060\u0005¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012" }, d2 = { "Lkotlin/reflect/jvm/internal/calls/ValueClassAwareCaller$BoxUnboxData;", "", "argumentRange", "Lkotlin/ranges/IntRange;", "unboxParameters", "", "", "Ljava/lang/reflect/Method;", "box", "<init>", "(Lkotlin/ranges/IntRange;[Ljava/util/List;Ljava/lang/reflect/Method;)V", "getArgumentRange", "()Lkotlin/ranges/IntRange;", "getUnboxParameters", "()[Ljava/util/List;", "[Ljava/util/List;", "getBox", "()Ljava/lang/reflect/Method;", "kotlin-reflection" })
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
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { "\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u001f\u001a\u0004\u0018\u00010 2\n\u0010!\u001a\u0006\u0012\u0002\b\u00030\"H\u0016¢\u0006\u0002\u0010#R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0011\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\n0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R!\u0010\u0019\u001a\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001a0\n0\n¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00160\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001c¨\u0006$" }, d2 = { "Lkotlin/reflect/jvm/internal/calls/ValueClassAwareCaller$MultiFieldValueClassPrimaryConstructorCaller;", "Lkotlin/reflect/jvm/internal/calls/Caller;", "", "descriptor", "Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;", "container", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "constructorDesc", "", "originalParameters", "", "Lkotlin/reflect/jvm/internal/impl/descriptors/ParameterDescriptor;", "<init>", "(Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;Ljava/lang/String;Ljava/util/List;)V", "constructorImpl", "Ljava/lang/reflect/Method;", "boxMethod", "parameterUnboxMethods", "member", "getMember", "()Ljava/lang/Void;", "returnType", "Ljava/lang/reflect/Type;", "getReturnType", "()Ljava/lang/reflect/Type;", "originalParametersGroups", "Ljava/lang/Class;", "getOriginalParametersGroups", "()Ljava/util/List;", "parameterTypes", "getParameterTypes", "call", "", "args", "", "([Ljava/lang/Object;)Ljava/lang/Object;", "kotlin-reflection" })
    @SourceDebugExtension({ "SMAP\nValueClassAwareCaller.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ValueClassAwareCaller.kt\nkotlin/reflect/jvm/internal/calls/ValueClassAwareCaller$MultiFieldValueClassPrimaryConstructorCaller\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,392:1\n1557#2:393\n1628#2,3:394\n1567#2:397\n1598#2,3:398\n1557#2:401\n1628#2,3:402\n1601#2:405\n1368#2:406\n1454#2,2:407\n1557#2:409\n1628#2,3:410\n1456#2,3:413\n37#3:416\n36#3,3:417\n*S KotlinDebug\n*F\n+ 1 ValueClassAwareCaller.kt\nkotlin/reflect/jvm/internal/calls/ValueClassAwareCaller$MultiFieldValueClassPrimaryConstructorCaller\n*L\n224#1:393\n224#1:394,3\n232#1:397\n232#1:398,3\n234#1:401\n234#1:402,3\n232#1:405\n241#1:406\n241#1:407,2\n241#1:409\n241#1:410,3\n241#1:413,3\n241#1:416\n241#1:417,3\n*E\n" })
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
            //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
            //     6: aload_2         /* container */
            //     7: ldc             "container"
            //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
            //    12: aload_3         /* constructorDesc */
            //    13: ldc             "constructorDesc"
            //    15: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
            //    18: aload           originalParameters
            //    20: ldc             "originalParameters"
            //    22: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
            //    25: aload_0         /* this */
            //    26: invokespecial   java/lang/Object.<init>:()V
            //    29: aload_0         /* this */
            //    30: aload_2         /* container */
            //    31: ldc             "constructor-impl"
            //    33: aload_3         /* constructorDesc */
            //    34: invokevirtual   kotlin/reflect/jvm/internal/KDeclarationContainerImpl.findMethodBySignature:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/reflect/Method;
            //    37: dup            
            //    38: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
            //    41: putfield        kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller$MultiFieldValueClassPrimaryConstructorCaller.constructorImpl:Ljava/lang/reflect/Method;
            //    44: aload_0         /* this */
            //    45: aload_2         /* container */
            //    46: ldc             "box-impl"
            //    48: new             Ljava/lang/StringBuilder;
            //    51: dup            
            //    52: invokespecial   java/lang/StringBuilder.<init>:()V
            //    55: aload_3         /* constructorDesc */
            //    56: ldc             "V"
            //    58: checkcast       Ljava/lang/CharSequence;
            //    61: invokestatic    kotlin/text/StringsKt.removeSuffix:(Ljava/lang/String;Ljava/lang/CharSequence;)Ljava/lang/String;
            //    64: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
            //    67: aload_2         /* container */
            //    68: invokevirtual   kotlin/reflect/jvm/internal/KDeclarationContainerImpl.getJClass:()Ljava/lang/Class;
            //    71: invokestatic    kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectClassUtilKt.getDesc:(Ljava/lang/Class;)Ljava/lang/String;
            //    74: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
            //    77: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
            //    80: invokevirtual   kotlin/reflect/jvm/internal/KDeclarationContainerImpl.findMethodBySignature:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/reflect/Method;
            //    83: dup            
            //    84: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
            //    87: putfield        kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller$MultiFieldValueClassPrimaryConstructorCaller.boxMethod:Ljava/lang/reflect/Method;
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
            //   115: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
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
            //   161: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ParameterDescriptor;
            //   164: astore          12
            //   166: astore          29
            //   168: iconst_0       
            //   169: istore          $i$a$-map-ValueClassAwareCaller$MultiFieldValueClassPrimaryConstructorCaller$parameterUnboxMethods$1
            //   171: aload           parameter
            //   173: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ParameterDescriptor.getType:()Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
            //   178: dup            
            //   179: ldc             "getType(...)"
            //   181: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
            //   184: invokestatic    kotlin/reflect/jvm/internal/impl/types/TypeSubstitutionKt.asSimpleType:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
            //   187: aload_1         /* descriptor */
            //   188: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;
            //   191: invokestatic    kotlin/reflect/jvm/internal/calls/ValueClassAwareCallerKt.access$getValueClassUnboxMethods:(Lkotlin/reflect/jvm/internal/impl/types/SimpleType;Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;)Ljava/util/List;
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
            //   215: putfield        kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller$MultiFieldValueClassPrimaryConstructorCaller.parameterUnboxMethods:Ljava/util/List;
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
            //   243: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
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
            //   302: invokestatic    kotlin/collections/CollectionsKt.throwIndexOverflow:()V
            //   305: iload           13
            //   307: aload           item$iv$iv
            //   309: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ParameterDescriptor;
            //   312: astore          14
            //   314: istore          15
            //   316: astore          29
            //   318: iconst_0       
            //   319: istore          $i$a$-mapIndexed-ValueClassAwareCaller$MultiFieldValueClassPrimaryConstructorCaller$originalParametersGroups$1
            //   321: aload           it
            //   323: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ParameterDescriptor.getType:()Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
            //   328: invokevirtual   kotlin/reflect/jvm/internal/impl/types/KotlinType.getConstructor:()Lkotlin/reflect/jvm/internal/impl/types/TypeConstructor;
            //   331: invokeinterface kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getDeclarationDescriptor:()Lkotlin/reflect/jvm/internal/impl/descriptors/ClassifierDescriptor;
            //   336: dup            
            //   337: ldc             "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor"
            //   339: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
            //   342: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
            //   345: astore          classDescriptor
            //   347: aload_0         /* this */
            //   348: getfield        kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller$MultiFieldValueClassPrimaryConstructorCaller.parameterUnboxMethods:Ljava/util/List;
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
            //   385: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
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
            //   470: invokestatic    kotlin/reflect/jvm/internal/UtilKt.toJavaClass:(Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;)Ljava/lang/Class;
            //   473: dup            
            //   474: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
            //   477: invokestatic    kotlin/collections/CollectionsKt.listOf:(Ljava/lang/Object;)Ljava/util/List;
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
            //   501: putfield        kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller$MultiFieldValueClassPrimaryConstructorCaller.originalParametersGroups:Ljava/util/List;
            //   504: aload_0         /* this */
            //   505: aload_0         /* this */
            //   506: getfield        kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller$MultiFieldValueClassPrimaryConstructorCaller.originalParametersGroups:Ljava/util/List;
            //   509: checkcast       Ljava/lang/Iterable;
            //   512: invokestatic    kotlin/collections/CollectionsKt.flatten:(Ljava/lang/Iterable;)Ljava/util/List;
            //   515: putfield        kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller$MultiFieldValueClassPrimaryConstructorCaller.parameterTypes:Ljava/util/List;
            //   518: return         
            //    Signature:
            //  (Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;Ljava/lang/String;Ljava/util/List<+Lkotlin/reflect/jvm/internal/impl/descriptors/ParameterDescriptor;>;)V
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
            //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
            //     7: aload_1         /* args */
            //     8: aload_0         /* this */
            //     9: getfield        kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller$MultiFieldValueClassPrimaryConstructorCaller.parameterUnboxMethods:Ljava/util/List;
            //    12: checkcast       Ljava/lang/Iterable;
            //    15: invokestatic    kotlin/collections/ArraysKt.zip:([Ljava/lang/Object;Ljava/lang/Iterable;)Ljava/util/List;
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
            //    74: checkcast       Lkotlin/Pair;
            //    77: astore          10
            //    79: iconst_0       
            //    80: istore          $i$a$-flatMap-ValueClassAwareCaller$MultiFieldValueClassPrimaryConstructorCaller$call$newArgs$1
            //    82: aload           10
            //    84: invokevirtual   kotlin/Pair.component1:()Ljava/lang/Object;
            //    87: astore          arg
            //    89: aload           10
            //    91: invokevirtual   kotlin/Pair.component2:()Ljava/lang/Object;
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
            //   125: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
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
            //   216: invokestatic    kotlin/collections/CollectionsKt.listOf:(Ljava/lang/Object;)Ljava/util/List;
            //   219: checkcast       Ljava/lang/Iterable;
            //   222: astore          list$iv$iv
            //   224: aload           destination$iv$iv
            //   226: aload           list$iv$iv
            //   228: invokestatic    kotlin/collections/CollectionsKt.addAll:(Ljava/util/Collection;Ljava/lang/Iterable;)Z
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
            //   265: getfield        kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller$MultiFieldValueClassPrimaryConstructorCaller.constructorImpl:Ljava/lang/reflect/Method;
            //   268: aconst_null    
            //   269: aload_2         /* newArgs */
            //   270: aload_2         /* newArgs */
            //   271: arraylength    
            //   272: invokestatic    java/util/Arrays.copyOf:([Ljava/lang/Object;I)[Ljava/lang/Object;
            //   275: invokevirtual   java/lang/reflect/Method.invoke:(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
            //   278: pop            
            //   279: aload_0         /* this */
            //   280: getfield        kotlin/reflect/jvm/internal/calls/ValueClassAwareCaller$MultiFieldValueClassPrimaryConstructorCaller.boxMethod:Ljava/lang/reflect/Method;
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
        
        @Override
        public boolean isBoundInstanceCallWithValueClasses() {
            return DefaultImpls.isBoundInstanceCallWithValueClasses((Caller<? extends Member>)this);
        }
    }
}
