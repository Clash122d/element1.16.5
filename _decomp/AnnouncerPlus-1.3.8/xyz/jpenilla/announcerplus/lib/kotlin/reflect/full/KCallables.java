// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.full;

import java.util.Map;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.Continuation;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.SinceKotlin;
import org.jetbrains.annotations.Nullable;
import java.util.Iterator;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KParameter;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KCallable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmName;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 2, xi = 48, d1 = { "\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\u001a\u001a\u0010\u000f\u001a\u0004\u0018\u00010\u0001*\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u0010\u001a\u00020\u0011H\u0007\u001a6\u0010\u0012\u001a\u0002H\u0013\"\u0004\b\u0000\u0010\u0013*\b\u0012\u0004\u0012\u0002H\u00130\u00022\u0016\u0010\u0014\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00160\u0015\"\u0004\u0018\u00010\u0016H\u0087@¢\u0006\u0002\u0010\u0017\u001a4\u0010\u0018\u001a\u0002H\u0013\"\u0004\b\u0000\u0010\u0013*\b\u0012\u0004\u0012\u0002H\u00130\u00022\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0019H\u0087@¢\u0006\u0002\u0010\u001a\"$\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u0006\u0012\u0002\b\u00030\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"$\u0010\u0007\u001a\u0004\u0018\u00010\u0001*\u0006\u0012\u0002\b\u00030\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006\"(\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u000b*\u0006\u0012\u0002\b\u00030\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\b\f\u0010\u0004\u001a\u0004\b\r\u0010\u000e¨\u0006\u001b" }, d2 = { "instanceParameter", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KParameter;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KCallable;", "getInstanceParameter$annotations", "(Lkotlin/reflect/KCallable;)V", "getInstanceParameter", "(Lkotlin/reflect/KCallable;)Lkotlin/reflect/KParameter;", "extensionReceiverParameter", "getExtensionReceiverParameter$annotations", "getExtensionReceiverParameter", "valueParameters", "", "getValueParameters$annotations", "getValueParameters", "(Lkotlin/reflect/KCallable;)Ljava/util/List;", "findParameterByName", "name", "", "callSuspend", "R", "args", "", "", "(Lkotlin/reflect/KCallable;[Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "callSuspendBy", "", "(Lkotlin/reflect/KCallable;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "xyz.jpenilla.announcerplus.lib.kotlin-reflection" })
@JvmName(name = "KCallables")
@SourceDebugExtension({ "SMAP\nKCallables.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KCallables.kt\nkotlin/reflect/full/KCallables\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,82:1\n669#2,11:83\n669#2,11:94\n774#2:105\n865#2,2:106\n669#2,11:108\n1#3:119\n*S KotlinDebug\n*F\n+ 1 KCallables.kt\nkotlin/reflect/full/KCallables\n*L\n23#1:83,11\n31#1:94,11\n38#1:105\n38#1:106,2\n45#1:108,11\n*E\n" })
public final class KCallables
{
    @Nullable
    public static final KParameter getInstanceParameter(@NotNull final KCallable<?> $this$instanceParameter) {
        Intrinsics.checkNotNullParameter($this$instanceParameter, "<this>");
        final Iterable $this$singleOrNull$iv = $this$instanceParameter.getParameters();
        final int $i$f$singleOrNull = 0;
        Object single$iv = null;
        boolean found$iv = false;
        for (final Object element$iv : $this$singleOrNull$iv) {
            final KParameter it = (KParameter)element$iv;
            final int n = 0;
            if (it.getKind() == KParameter.Kind.INSTANCE) {
                if (found$iv) {
                    final Object o = null;
                    return (KParameter)o;
                }
                single$iv = element$iv;
                found$iv = true;
            }
        }
        final Object o = found$iv ? single$iv : null;
        return (KParameter)o;
    }
    
    @Nullable
    public static final KParameter getExtensionReceiverParameter(@NotNull final KCallable<?> $this$extensionReceiverParameter) {
        Intrinsics.checkNotNullParameter($this$extensionReceiverParameter, "<this>");
        final Iterable $this$singleOrNull$iv = $this$extensionReceiverParameter.getParameters();
        final int $i$f$singleOrNull = 0;
        Object single$iv = null;
        boolean found$iv = false;
        for (final Object element$iv : $this$singleOrNull$iv) {
            final KParameter it = (KParameter)element$iv;
            final int n = 0;
            if (it.getKind() == KParameter.Kind.EXTENSION_RECEIVER) {
                if (found$iv) {
                    final Object o = null;
                    return (KParameter)o;
                }
                single$iv = element$iv;
                found$iv = true;
            }
        }
        final Object o = found$iv ? single$iv : null;
        return (KParameter)o;
    }
    
    @NotNull
    public static final List<KParameter> getValueParameters(@NotNull final KCallable<?> $this$valueParameters) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* $this$valueParameters */
        //     7: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/KCallable.getParameters:()Ljava/util/List;
        //    12: checkcast       Ljava/lang/Iterable;
        //    15: astore_1        /* $this$filter$iv */
        //    16: iconst_0       
        //    17: istore_2        /* $i$f$filter */
        //    18: aload_1         /* $this$filter$iv */
        //    19: astore_3       
        //    20: new             Ljava/util/ArrayList;
        //    23: dup            
        //    24: invokespecial   java/util/ArrayList.<init>:()V
        //    27: checkcast       Ljava/util/Collection;
        //    30: astore          destination$iv$iv
        //    32: iconst_0       
        //    33: istore          $i$f$filterTo
        //    35: aload_3         /* $this$filterTo$iv$iv */
        //    36: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    41: astore          6
        //    43: aload           6
        //    45: invokeinterface java/util/Iterator.hasNext:()Z
        //    50: ifeq            106
        //    53: aload           6
        //    55: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    60: astore          element$iv$iv
        //    62: aload           element$iv$iv
        //    64: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KParameter;
        //    67: astore          it
        //    69: iconst_0       
        //    70: istore          $i$a$-filter-KCallables$valueParameters$1
        //    72: aload           it
        //    74: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/KParameter.getKind:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KParameter$Kind;
        //    79: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/KParameter$Kind.VALUE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KParameter$Kind;
        //    82: if_acmpne       89
        //    85: iconst_1       
        //    86: goto            90
        //    89: iconst_0       
        //    90: ifeq            43
        //    93: aload           destination$iv$iv
        //    95: aload           element$iv$iv
        //    97: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   102: pop            
        //   103: goto            43
        //   106: aload           destination$iv$iv
        //   108: checkcast       Ljava/util/List;
        //   111: nop            
        //   112: areturn        
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KCallable<*>;)Ljava/util/List<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KParameter;>;
        //    StackMapTable: 00 04 FF 00 2B 00 07 00 00 00 00 07 00 7E 00 07 00 4F 00 00 FC 00 2D 07 00 04 40 01 F8 00 0F
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @SinceKotlin(version = "1.1")
    @Nullable
    public static final KParameter findParameterByName(@NotNull final KCallable<?> $this$findParameterByName, @NotNull final String name) {
        Intrinsics.checkNotNullParameter($this$findParameterByName, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        final Iterable $this$singleOrNull$iv = $this$findParameterByName.getParameters();
        final int $i$f$singleOrNull = 0;
        Object single$iv = null;
        boolean found$iv = false;
        for (final Object element$iv : $this$singleOrNull$iv) {
            final KParameter it = (KParameter)element$iv;
            final int n = 0;
            if (Intrinsics.areEqual(it.getName(), name)) {
                if (found$iv) {
                    final Object o = null;
                    return (KParameter)o;
                }
                single$iv = element$iv;
                found$iv = true;
            }
        }
        final Object o = found$iv ? single$iv : null;
        return (KParameter)o;
    }
    
    @SinceKotlin(version = "1.3")
    @Nullable
    public static final <R> Object callSuspend(@NotNull final KCallable<? extends R> $this$callSuspend, @NotNull final Object[] args, @NotNull final Continuation<? super R> $completion) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/full/KCallables$callSuspend$1;
        //     4: ifeq            39
        //     7: aload_2         /* $completion */
        //     8: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/full/KCallables$callSuspend$1;
        //    11: astore          8
        //    13: aload           8
        //    15: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/full/KCallables$callSuspend$1.label:I
        //    18: ldc             -2147483648
        //    20: iand           
        //    21: ifeq            39
        //    24: aload           8
        //    26: dup            
        //    27: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/full/KCallables$callSuspend$1.label:I
        //    30: ldc             -2147483648
        //    32: isub           
        //    33: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/full/KCallables$callSuspend$1.label:I
        //    36: goto            49
        //    39: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/full/KCallables$callSuspend$1;
        //    42: dup            
        //    43: aload_2         /* $completion */
        //    44: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/full/KCallables$callSuspend$1.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;)V
        //    47: astore          $continuation
        //    49: aload           $continuation
        //    51: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/full/KCallables$callSuspend$1.result:Ljava/lang/Object;
        //    54: astore          $result
        //    56: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/coroutines/intrinsics/IntrinsicsKt.getCOROUTINE_SUSPENDED:()Ljava/lang/Object;
        //    59: astore          9
        //    61: aload           $continuation
        //    63: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/full/KCallables$callSuspend$1.label:I
        //    66: tableswitch {
        //                0: 88
        //                1: 248
        //          default: 326
        //        }
        //    88: aload           $result
        //    90: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/ResultKt.throwOnFailure:(Ljava/lang/Object;)V
        //    93: aload_0        
        //    94: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/KCallable.isSuspend:()Z
        //    99: ifne            115
        //   102: aload_0        
        //   103: aload_1        
        //   104: aload_1        
        //   105: arraylength    
        //   106: invokestatic    java/util/Arrays.copyOf:([Ljava/lang/Object;I)[Ljava/lang/Object;
        //   109: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/KCallable.call:([Ljava/lang/Object;)Ljava/lang/Object;
        //   114: areturn        
        //   115: aload_0        
        //   116: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KFunction;
        //   119: ifne            154
        //   122: new             Ljava/lang/IllegalArgumentException;
        //   125: dup            
        //   126: new             Ljava/lang/StringBuilder;
        //   129: dup            
        //   130: invokespecial   java/lang/StringBuilder.<init>:()V
        //   133: ldc             "Cannot callSuspend on a property "
        //   135: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   138: aload_0        
        //   139: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   142: ldc             ": suspend properties are not supported yet"
        //   144: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   147: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   150: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //   153: athrow         
        //   154: aload           $continuation
        //   156: aload_0        
        //   157: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/full/KCallables$callSuspend$1.L$0:Ljava/lang/Object;
        //   160: aload           $continuation
        //   162: aload_1         /* args */
        //   163: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/full/KCallables$callSuspend$1.L$1:Ljava/lang/Object;
        //   166: aload           $continuation
        //   168: iconst_1       
        //   169: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/full/KCallables$callSuspend$1.label:I
        //   172: aload           $continuation
        //   174: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;
        //   177: astore          it
        //   179: iconst_0       
        //   180: istore          $i$a$-suspendCoroutineUninterceptedOrReturn-KCallables$callSuspend$result$1
        //   182: aload_0        
        //   183: new             Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/SpreadBuilder;
        //   186: dup            
        //   187: iconst_2       
        //   188: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/SpreadBuilder.<init>:(I)V
        //   191: astore          6
        //   193: aload           6
        //   195: aload_1         /* args */
        //   196: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/SpreadBuilder.addSpread:(Ljava/lang/Object;)V
        //   199: aload           6
        //   201: aload           it
        //   203: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/SpreadBuilder.add:(Ljava/lang/Object;)V
        //   206: aload           6
        //   208: aload           6
        //   210: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/SpreadBuilder.size:()I
        //   213: anewarray       Ljava/lang/Object;
        //   216: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/SpreadBuilder.toArray:([Ljava/lang/Object;)[Ljava/lang/Object;
        //   219: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/KCallable.call:([Ljava/lang/Object;)Ljava/lang/Object;
        //   224: dup            
        //   225: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/coroutines/intrinsics/IntrinsicsKt.getCOROUTINE_SUSPENDED:()Ljava/lang/Object;
        //   228: if_acmpne       239
        //   231: aload           $continuation
        //   233: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;
        //   236: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/coroutines/jvm/internal/DebugProbesKt.probeCoroutineSuspended:(Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;)V
        //   239: dup            
        //   240: aload           9
        //   242: if_acmpne       273
        //   245: aload           9
        //   247: areturn        
        //   248: aload           $continuation
        //   250: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/full/KCallables$callSuspend$1.L$1:Ljava/lang/Object;
        //   253: checkcast       [Ljava/lang/Object;
        //   256: pop            
        //   257: aload           $continuation
        //   259: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/full/KCallables$callSuspend$1.L$0:Ljava/lang/Object;
        //   262: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KCallable;
        //   265: astore_0        /* $this$callSuspend */
        //   266: aload           $result
        //   268: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/ResultKt.throwOnFailure:(Ljava/lang/Object;)V
        //   271: aload           $result
        //   273: astore_3       
        //   274: aload_0         /* $this$callSuspend */
        //   275: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KFunction;
        //   278: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/KFunction.getReturnType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KType;
        //   283: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/KType.getClassifier:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClassifier;
        //   288: ldc_w           Lxyz/jpenilla/announcerplus/lib/kotlin/Unit;.class
        //   291: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;
        //   294: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //   297: ifeq            324
        //   300: aload_0         /* $this$callSuspend */
        //   301: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KFunction;
        //   304: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/KFunction.getReturnType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KType;
        //   309: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/KType.isMarkedNullable:()Z
        //   314: ifne            324
        //   317: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/Unit.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/Unit;
        //   320: checkcast       Ljava/lang/Object;
        //   323: areturn        
        //   324: aload_3         /* result */
        //   325: areturn        
        //   326: new             Ljava/lang/IllegalStateException;
        //   329: dup            
        //   330: ldc_w           "call to 'resume' before 'invoke' with coroutine"
        //   333: invokespecial   java/lang/IllegalStateException.<init>:(Ljava/lang/String;)V
        //   336: athrow         
        //    Signature:
        //  <R:Ljava/lang/Object;>(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KCallable<+TR;>;[Ljava/lang/Object;Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation<-TR;>;)Ljava/lang/Object;
        //    StackMapTable: 00 0A 27 FF 00 09 00 09 07 00 43 07 00 AC 00 00 00 00 00 00 07 00 33 00 00 FF 00 26 00 0A 07 00 43 07 00 AC 00 00 00 00 00 07 00 04 07 00 33 07 00 04 00 00 FF 00 1A 00 0A 07 00 43 07 00 AC 00 00 00 00 00 00 07 00 33 07 00 04 00 00 26 FF 00 54 00 0A 07 00 43 00 00 00 00 00 00 00 00 07 00 04 00 01 07 00 04 FF 00 08 00 09 00 00 00 00 00 00 00 07 00 04 07 00 33 00 00 FF 00 18 00 01 07 00 43 00 01 07 00 04 FF 00 32 00 04 00 00 00 07 00 04 00 00 FF 00 01 00 00 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @SinceKotlin(version = "1.3")
    @Nullable
    public static final <R> Object callSuspendBy(@NotNull final KCallable<? extends R> $this$callSuspendBy, @NotNull final Map<KParameter, ?> args, @NotNull final Continuation<? super R> $completion) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/full/KCallables$callSuspendBy$1;
        //     4: ifeq            39
        //     7: aload_2         /* $completion */
        //     8: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/full/KCallables$callSuspendBy$1;
        //    11: astore          8
        //    13: aload           8
        //    15: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/full/KCallables$callSuspendBy$1.label:I
        //    18: ldc             -2147483648
        //    20: iand           
        //    21: ifeq            39
        //    24: aload           8
        //    26: dup            
        //    27: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/full/KCallables$callSuspendBy$1.label:I
        //    30: ldc             -2147483648
        //    32: isub           
        //    33: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/full/KCallables$callSuspendBy$1.label:I
        //    36: goto            49
        //    39: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/full/KCallables$callSuspendBy$1;
        //    42: dup            
        //    43: aload_2         /* $completion */
        //    44: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/full/KCallables$callSuspendBy$1.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;)V
        //    47: astore          $continuation
        //    49: aload           $continuation
        //    51: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/full/KCallables$callSuspendBy$1.result:Ljava/lang/Object;
        //    54: astore          $result
        //    56: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/coroutines/intrinsics/IntrinsicsKt.getCOROUTINE_SUSPENDED:()Ljava/lang/Object;
        //    59: astore          9
        //    61: aload           $continuation
        //    63: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/full/KCallables$callSuspendBy$1.label:I
        //    66: tableswitch {
        //                0: 88
        //                1: 253
        //          default: 342
        //        }
        //    88: aload           $result
        //    90: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/ResultKt.throwOnFailure:(Ljava/lang/Object;)V
        //    93: aload_0        
        //    94: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/KCallable.isSuspend:()Z
        //    99: ifne            110
        //   102: aload_0        
        //   103: aload_1        
        //   104: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/KCallable.callBy:(Ljava/util/Map;)Ljava/lang/Object;
        //   109: areturn        
        //   110: aload_0        
        //   111: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KFunction;
        //   114: ifne            150
        //   117: new             Ljava/lang/IllegalArgumentException;
        //   120: dup            
        //   121: new             Ljava/lang/StringBuilder;
        //   124: dup            
        //   125: invokespecial   java/lang/StringBuilder.<init>:()V
        //   128: ldc_w           "Cannot callSuspendBy on a property "
        //   131: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   134: aload_0        
        //   135: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   138: ldc             ": suspend properties are not supported yet"
        //   140: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   143: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   146: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //   149: athrow         
        //   150: aload_0        
        //   151: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/UtilKt.asKCallableImpl:(Ljava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KCallableImpl;
        //   154: dup            
        //   155: ifnonnull       187
        //   158: pop            
        //   159: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KotlinReflectionInternalError;
        //   162: dup            
        //   163: new             Ljava/lang/StringBuilder;
        //   166: dup            
        //   167: invokespecial   java/lang/StringBuilder.<init>:()V
        //   170: ldc_w           "This callable does not support a default call: "
        //   173: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   176: aload_0        
        //   177: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   180: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   183: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KotlinReflectionInternalError.<init>:(Ljava/lang/String;)V
        //   186: athrow         
        //   187: astore_3        /* kCallable */
        //   188: aload           $continuation
        //   190: aload_0        
        //   191: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/full/KCallables$callSuspendBy$1.L$0:Ljava/lang/Object;
        //   194: aload           $continuation
        //   196: aload_1         /* args */
        //   197: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/full/KCallables$callSuspendBy$1.L$1:Ljava/lang/Object;
        //   200: aload           $continuation
        //   202: aload_3         /* kCallable */
        //   203: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/full/KCallables$callSuspendBy$1.L$2:Ljava/lang/Object;
        //   206: aload           $continuation
        //   208: iconst_1       
        //   209: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/full/KCallables$callSuspendBy$1.label:I
        //   212: aload           $continuation
        //   214: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;
        //   217: astore          it
        //   219: iconst_0       
        //   220: istore          $i$a$-suspendCoroutineUninterceptedOrReturn-KCallables$callSuspendBy$result$1
        //   222: aload_3         /* kCallable */
        //   223: aload_1         /* args */
        //   224: aload           it
        //   226: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KCallableImpl.callDefaultMethod$kotlin_reflection:(Ljava/util/Map;Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;)Ljava/lang/Object;
        //   229: dup            
        //   230: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/coroutines/intrinsics/IntrinsicsKt.getCOROUTINE_SUSPENDED:()Ljava/lang/Object;
        //   233: if_acmpne       244
        //   236: aload           $continuation
        //   238: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;
        //   241: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/coroutines/jvm/internal/DebugProbesKt.probeCoroutineSuspended:(Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;)V
        //   244: dup            
        //   245: aload           9
        //   247: if_acmpne       287
        //   250: aload           9
        //   252: areturn        
        //   253: aload           $continuation
        //   255: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/full/KCallables$callSuspendBy$1.L$2:Ljava/lang/Object;
        //   258: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KCallableImpl;
        //   261: pop            
        //   262: aload           $continuation
        //   264: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/full/KCallables$callSuspendBy$1.L$1:Ljava/lang/Object;
        //   267: checkcast       Ljava/util/Map;
        //   270: pop            
        //   271: aload           $continuation
        //   273: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/full/KCallables$callSuspendBy$1.L$0:Ljava/lang/Object;
        //   276: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KCallable;
        //   279: astore_0        /* $this$callSuspendBy */
        //   280: aload           $result
        //   282: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/ResultKt.throwOnFailure:(Ljava/lang/Object;)V
        //   285: aload           $result
        //   287: astore          4
        //   289: aload_0         /* $this$callSuspendBy */
        //   290: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KFunction;
        //   293: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/KFunction.getReturnType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KType;
        //   298: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/KType.getClassifier:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClassifier;
        //   303: ldc_w           Lxyz/jpenilla/announcerplus/lib/kotlin/Unit;.class
        //   306: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;
        //   309: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //   312: ifeq            339
        //   315: aload_0         /* $this$callSuspendBy */
        //   316: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KFunction;
        //   319: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/KFunction.getReturnType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KType;
        //   324: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/KType.isMarkedNullable:()Z
        //   329: ifne            339
        //   332: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/Unit.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/Unit;
        //   335: checkcast       Ljava/lang/Object;
        //   338: areturn        
        //   339: aload           result
        //   341: areturn        
        //   342: new             Ljava/lang/IllegalStateException;
        //   345: dup            
        //   346: ldc_w           "call to 'resume' before 'invoke' with coroutine"
        //   349: invokespecial   java/lang/IllegalStateException.<init>:(Ljava/lang/String;)V
        //   352: athrow         
        //    Signature:
        //  <R:Ljava/lang/Object;>(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KCallable<+TR;>;Ljava/util/Map<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KParameter;*>;Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation<-TR;>;)Ljava/lang/Object; [from metadata: <R:Ljava/lang/Object;>(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KCallable<+TR;>;Ljava/util/Map<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KParameter;+Ljava/lang/Object;>;Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation<-TR;>;)Ljava/lang/Object;]
        //  
        //    StackMapTable: 00 0B 27 FF 00 09 00 09 07 00 43 07 01 27 00 00 00 00 00 00 07 00 35 00 00 FF 00 26 00 0A 07 00 43 07 01 27 00 00 00 00 00 07 00 04 07 00 35 07 00 04 00 00 FF 00 15 00 0A 07 00 43 07 01 27 00 00 00 00 00 00 07 00 35 07 00 04 00 00 27 64 07 01 3B FF 00 38 00 0A 07 00 43 00 00 00 00 00 00 00 00 07 00 04 00 01 07 00 04 FF 00 08 00 09 00 00 00 00 00 00 00 07 00 04 07 00 35 00 00 FF 00 21 00 01 07 00 43 00 01 07 00 04 FF 00 33 00 05 00 00 00 00 07 00 04 00 00 FF 00 02 00 00 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
}
