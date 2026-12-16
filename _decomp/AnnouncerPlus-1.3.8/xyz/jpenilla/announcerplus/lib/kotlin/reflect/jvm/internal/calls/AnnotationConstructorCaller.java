// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.calls;

import xyz.jpenilla.announcerplus.lib.kotlin.enums.EnumEntriesKt;
import xyz.jpenilla.announcerplus.lib.kotlin.enums.EnumEntries;
import java.lang.reflect.Member;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import java.lang.reflect.Type;
import java.lang.reflect.Method;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0004\b\u0000\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001:\u0002!\"BA\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\n\u0010\u001e\u001a\u0006\u0012\u0002\b\u00030\u001fH\u0016¢\u0006\u0002\u0010 R\u0012\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00140\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001a\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/Caller;", "", "jClass", "Ljava/lang/Class;", "parameterNames", "", "", "callMode", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$CallMode;", "origin", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$Origin;", "methods", "Ljava/lang/reflect/Method;", "<init>", "(Ljava/lang/Class;Ljava/util/List;Lkotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$CallMode;Lkotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$Origin;Ljava/util/List;)V", "member", "getMember", "()Ljava/lang/Void;", "returnType", "Ljava/lang/reflect/Type;", "getReturnType", "()Ljava/lang/reflect/Type;", "parameterTypes", "getParameterTypes", "()Ljava/util/List;", "erasedParameterTypes", "defaultValues", "", "call", "args", "", "([Ljava/lang/Object;)Ljava/lang/Object;", "CallMode", "Origin", "xyz.jpenilla.announcerplus.lib.kotlin-reflection" })
@SourceDebugExtension({ "SMAP\nAnnotationConstructorCaller.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnnotationConstructorCaller.kt\nkotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,181:1\n1557#2:182\n1628#2,3:183\n1557#2:186\n1628#2,2:187\n1630#2:190\n1557#2:191\n1628#2,3:192\n1557#2:195\n1628#2,3:196\n1#3:189\n11192#4:199\n11303#4,4:200\n*S KotlinDebug\n*F\n+ 1 AnnotationConstructorCaller.kt\nkotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller\n*L\n28#1:182\n28#1:183,3\n35#1:186\n35#1:187,2\n35#1:190\n37#1:191\n37#1:192,3\n20#1:195\n20#1:196,3\n53#1:199\n53#1:200,4\n*E\n" })
public final class AnnotationConstructorCaller implements Caller
{
    @NotNull
    private final Class<?> jClass;
    @NotNull
    private final List<String> parameterNames;
    @NotNull
    private final CallMode callMode;
    @NotNull
    private final List<Method> methods;
    @NotNull
    private final List<Type> parameterTypes;
    @NotNull
    private final List<Class<?>> erasedParameterTypes;
    @NotNull
    private final List<Object> defaultValues;
    
    public AnnotationConstructorCaller(@NotNull final Class<?> jClass, @NotNull final List<String> parameterNames, @NotNull final CallMode callMode, @NotNull final Origin origin, @NotNull final List<Method> methods) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "jClass"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* parameterNames */
        //     7: ldc             "parameterNames"
        //     9: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_3         /* callMode */
        //    13: ldc             "callMode"
        //    15: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    18: aload           origin
        //    20: ldc             "origin"
        //    22: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    25: aload           methods
        //    27: ldc             "methods"
        //    29: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    32: aload_0         /* this */
        //    33: invokespecial   java/lang/Object.<init>:()V
        //    36: aload_0         /* this */
        //    37: aload_1         /* jClass */
        //    38: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller.jClass:Ljava/lang/Class;
        //    41: aload_0         /* this */
        //    42: aload_2         /* parameterNames */
        //    43: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller.parameterNames:Ljava/util/List;
        //    46: aload_0         /* this */
        //    47: aload_3         /* callMode */
        //    48: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller.callMode:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$CallMode;
        //    51: aload_0         /* this */
        //    52: aload           methods
        //    54: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller.methods:Ljava/util/List;
        //    57: aload_0         /* this */
        //    58: aload_0         /* this */
        //    59: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller.methods:Ljava/util/List;
        //    62: checkcast       Ljava/lang/Iterable;
        //    65: astore          6
        //    67: astore          17
        //    69: iconst_0       
        //    70: istore          $i$f$map
        //    72: aload           $this$map$iv
        //    74: astore          8
        //    76: new             Ljava/util/ArrayList;
        //    79: dup            
        //    80: aload           $this$map$iv
        //    82: bipush          10
        //    84: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    87: invokespecial   java/util/ArrayList.<init>:(I)V
        //    90: checkcast       Ljava/util/Collection;
        //    93: astore          destination$iv$iv
        //    95: iconst_0       
        //    96: istore          $i$f$mapTo
        //    98: aload           $this$mapTo$iv$iv
        //   100: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   105: astore          11
        //   107: aload           11
        //   109: invokeinterface java/util/Iterator.hasNext:()Z
        //   114: ifeq            157
        //   117: aload           11
        //   119: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   124: astore          item$iv$iv
        //   126: aload           destination$iv$iv
        //   128: aload           item$iv$iv
        //   130: checkcast       Ljava/lang/reflect/Method;
        //   133: astore          13
        //   135: astore          18
        //   137: iconst_0       
        //   138: istore          $i$a$-map-AnnotationConstructorCaller$parameterTypes$1
        //   140: aload           it
        //   142: invokevirtual   java/lang/reflect/Method.getGenericReturnType:()Ljava/lang/reflect/Type;
        //   145: aload           18
        //   147: swap           
        //   148: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   153: pop            
        //   154: goto            107
        //   157: aload           destination$iv$iv
        //   159: checkcast       Ljava/util/List;
        //   162: nop            
        //   163: aload           17
        //   165: swap           
        //   166: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller.parameterTypes:Ljava/util/List;
        //   169: aload_0         /* this */
        //   170: aload_0         /* this */
        //   171: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller.methods:Ljava/util/List;
        //   174: checkcast       Ljava/lang/Iterable;
        //   177: astore          6
        //   179: astore          17
        //   181: iconst_0       
        //   182: istore          $i$f$map
        //   184: aload           $this$map$iv
        //   186: astore          8
        //   188: new             Ljava/util/ArrayList;
        //   191: dup            
        //   192: aload           $this$map$iv
        //   194: bipush          10
        //   196: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   199: invokespecial   java/util/ArrayList.<init>:(I)V
        //   202: checkcast       Ljava/util/Collection;
        //   205: astore          destination$iv$iv
        //   207: iconst_0       
        //   208: istore          $i$f$mapTo
        //   210: aload           $this$mapTo$iv$iv
        //   212: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   217: astore          11
        //   219: aload           11
        //   221: invokeinterface java/util/Iterator.hasNext:()Z
        //   226: ifeq            293
        //   229: aload           11
        //   231: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   236: astore          item$iv$iv
        //   238: aload           destination$iv$iv
        //   240: aload           item$iv$iv
        //   242: checkcast       Ljava/lang/reflect/Method;
        //   245: astore          13
        //   247: astore          18
        //   249: iconst_0       
        //   250: istore          $i$a$-map-AnnotationConstructorCaller$erasedParameterTypes$1
        //   252: aload           method
        //   254: invokevirtual   java/lang/reflect/Method.getReturnType:()Ljava/lang/Class;
        //   257: astore          it
        //   259: iconst_0       
        //   260: istore          $i$a$-let-AnnotationConstructorCaller$erasedParameterTypes$1$1
        //   262: aload           it
        //   264: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   267: aload           it
        //   269: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectClassUtilKt.getWrapperByPrimitive:(Ljava/lang/Class;)Ljava/lang/Class;
        //   272: dup            
        //   273: ifnonnull       279
        //   276: pop            
        //   277: aload           it
        //   279: nop            
        //   280: nop            
        //   281: aload           18
        //   283: swap           
        //   284: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   289: pop            
        //   290: goto            219
        //   293: aload           destination$iv$iv
        //   295: checkcast       Ljava/util/List;
        //   298: nop            
        //   299: aload           17
        //   301: swap           
        //   302: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller.erasedParameterTypes:Ljava/util/List;
        //   305: aload_0         /* this */
        //   306: aload_0         /* this */
        //   307: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller.methods:Ljava/util/List;
        //   310: checkcast       Ljava/lang/Iterable;
        //   313: astore          6
        //   315: astore          17
        //   317: iconst_0       
        //   318: istore          $i$f$map
        //   320: aload           $this$map$iv
        //   322: astore          8
        //   324: new             Ljava/util/ArrayList;
        //   327: dup            
        //   328: aload           $this$map$iv
        //   330: bipush          10
        //   332: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   335: invokespecial   java/util/ArrayList.<init>:(I)V
        //   338: checkcast       Ljava/util/Collection;
        //   341: astore          destination$iv$iv
        //   343: iconst_0       
        //   344: istore          $i$f$mapTo
        //   346: aload           $this$mapTo$iv$iv
        //   348: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   353: astore          11
        //   355: aload           11
        //   357: invokeinterface java/util/Iterator.hasNext:()Z
        //   362: ifeq            405
        //   365: aload           11
        //   367: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   372: astore          item$iv$iv
        //   374: aload           destination$iv$iv
        //   376: aload           item$iv$iv
        //   378: checkcast       Ljava/lang/reflect/Method;
        //   381: astore          13
        //   383: astore          18
        //   385: iconst_0       
        //   386: istore          $i$a$-map-AnnotationConstructorCaller$defaultValues$1
        //   388: aload           method
        //   390: invokevirtual   java/lang/reflect/Method.getDefaultValue:()Ljava/lang/Object;
        //   393: aload           18
        //   395: swap           
        //   396: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   401: pop            
        //   402: goto            355
        //   405: aload           destination$iv$iv
        //   407: checkcast       Ljava/util/List;
        //   410: nop            
        //   411: aload           17
        //   413: swap           
        //   414: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller.defaultValues:Ljava/util/List;
        //   417: nop            
        //   418: aload_0         /* this */
        //   419: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller.callMode:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$CallMode;
        //   422: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$CallMode.POSITIONAL_CALL:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$CallMode;
        //   425: if_acmpne       477
        //   428: aload           origin
        //   430: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$Origin.JAVA:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$Origin;
        //   433: if_acmpne       477
        //   436: aload_0         /* this */
        //   437: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller.parameterNames:Ljava/util/List;
        //   440: checkcast       Ljava/lang/Iterable;
        //   443: ldc             "value"
        //   445: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.minus:(Ljava/lang/Iterable;Ljava/lang/Object;)Ljava/util/List;
        //   448: checkcast       Ljava/util/Collection;
        //   451: invokeinterface java/util/Collection.isEmpty:()Z
        //   456: ifne            463
        //   459: iconst_1       
        //   460: goto            464
        //   463: iconst_0       
        //   464: ifeq            477
        //   467: new             Ljava/lang/UnsupportedOperationException;
        //   470: dup            
        //   471: ldc             "Positional call of a Java annotation constructor is allowed only if there are no parameters or one parameter named \"value\". This restriction exists because Java annotations (in contrast to Kotlin)do not impose any order on their arguments. Use KCallable#callBy instead."
        //   473: invokespecial   java/lang/UnsupportedOperationException.<init>:(Ljava/lang/String;)V
        //   476: athrow         
        //   477: nop            
        //   478: return         
        //    Signature:
        //  (Ljava/lang/Class<*>;Ljava/util/List<Ljava/lang/String;>;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$CallMode;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$Origin;Ljava/util/List<Ljava/lang/reflect/Method;>;)V
        //    StackMapTable: 00 0A FF 00 6B 00 12 07 00 02 00 00 00 07 00 39 00 00 00 00 07 00 6B 00 07 00 71 00 00 00 00 00 07 00 02 00 00 FF 00 31 00 12 07 00 02 00 00 00 07 00 39 00 00 00 00 07 00 6B 00 00 00 00 00 00 00 07 00 02 00 00 FF 00 3D 00 12 07 00 02 00 00 00 07 00 39 00 00 00 00 07 00 6B 00 07 00 71 00 00 00 00 00 07 00 02 00 00 FF 00 3B 00 13 07 00 02 00 00 00 07 00 39 00 00 00 00 07 00 6B 00 07 00 71 00 00 00 00 00 07 00 02 07 00 6B 00 01 07 00 95 FF 00 0D 00 12 07 00 02 00 00 00 07 00 39 00 00 00 00 07 00 6B 00 00 00 00 00 00 00 07 00 02 00 00 FF 00 3D 00 12 07 00 02 00 00 00 07 00 39 00 00 00 00 07 00 6B 00 07 00 71 00 00 00 00 00 07 00 02 00 00 FF 00 31 00 12 07 00 02 00 00 00 07 00 39 00 00 00 00 07 00 6B 00 00 00 00 00 00 00 07 00 02 00 00 FF 00 39 00 00 00 00 40 01 0C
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
        return this.jClass;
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
        //     1: ldc             "args"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* this */
        //     7: aload_1         /* args */
        //     8: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller.checkArguments:([Ljava/lang/Object;)V
        //    11: aload_1         /* args */
        //    12: astore_3        /* $this$mapIndexed$iv */
        //    13: iconst_0       
        //    14: istore          $i$f$mapIndexed
        //    16: aload_3         /* $this$mapIndexed$iv */
        //    17: astore          5
        //    19: new             Ljava/util/ArrayList;
        //    22: dup            
        //    23: aload_3         /* $this$mapIndexed$iv */
        //    24: arraylength    
        //    25: invokespecial   java/util/ArrayList.<init>:(I)V
        //    28: checkcast       Ljava/util/Collection;
        //    31: astore          destination$iv$iv
        //    33: iconst_0       
        //    34: istore          $i$f$mapIndexedTo
        //    36: iconst_0       
        //    37: istore          index$iv$iv
        //    39: iconst_0       
        //    40: istore          9
        //    42: aload           $this$mapIndexedTo$iv$iv
        //    44: arraylength    
        //    45: istore          10
        //    47: iload           9
        //    49: iload           10
        //    51: if_icmpge       187
        //    54: aload           $this$mapIndexedTo$iv$iv
        //    56: iload           9
        //    58: aaload         
        //    59: astore          item$iv$iv
        //    61: aload           destination$iv$iv
        //    63: iload           index$iv$iv
        //    65: iinc            index$iv$iv, 1
        //    68: aload           item$iv$iv
        //    70: astore          12
        //    72: istore          13
        //    74: astore          16
        //    76: iconst_0       
        //    77: istore          $i$a$-mapIndexed-AnnotationConstructorCaller$call$values$1
        //    79: aload           arg
        //    81: ifnonnull       108
        //    84: aload_0         /* this */
        //    85: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller.callMode:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$CallMode;
        //    88: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$CallMode.CALL_BY_NAME:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$CallMode;
        //    91: if_acmpne       108
        //    94: aload_0         /* this */
        //    95: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller.defaultValues:Ljava/util/List;
        //    98: iload           index
        //   100: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   105: goto            127
        //   108: aload           arg
        //   110: aload_0         /* this */
        //   111: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller.erasedParameterTypes:Ljava/util/List;
        //   114: iload           index
        //   116: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   121: checkcast       Ljava/lang/Class;
        //   124: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/AnnotationConstructorCallerKt.access$transformKotlinToJvm:(Ljava/lang/Object;Ljava/lang/Class;)Ljava/lang/Object;
        //   127: astore          value
        //   129: aload           value
        //   131: dup            
        //   132: ifnonnull       172
        //   135: pop            
        //   136: iload           index
        //   138: aload_0         /* this */
        //   139: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller.parameterNames:Ljava/util/List;
        //   142: iload           index
        //   144: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   149: checkcast       Ljava/lang/String;
        //   152: aload_0         /* this */
        //   153: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller.erasedParameterTypes:Ljava/util/List;
        //   156: iload           index
        //   158: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   163: checkcast       Ljava/lang/Class;
        //   166: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/AnnotationConstructorCallerKt.access$throwIllegalArgumentType:(ILjava/lang/String;Ljava/lang/Class;)Ljava/lang/Void;
        //   169: pop            
        //   170: aconst_null    
        //   171: athrow         
        //   172: aload           16
        //   174: swap           
        //   175: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   180: pop            
        //   181: iinc            9, 1
        //   184: goto            47
        //   187: aload           destination$iv$iv
        //   189: checkcast       Ljava/util/List;
        //   192: nop            
        //   193: astore_2        /* values */
        //   194: aload_0         /* this */
        //   195: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller.jClass:Ljava/lang/Class;
        //   198: aload_0         /* this */
        //   199: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller.parameterNames:Ljava/util/List;
        //   202: checkcast       Ljava/lang/Iterable;
        //   205: aload_2         /* values */
        //   206: checkcast       Ljava/lang/Iterable;
        //   209: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.zip:(Ljava/lang/Iterable;Ljava/lang/Iterable;)Ljava/util/List;
        //   212: checkcast       Ljava/lang/Iterable;
        //   215: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/MapsKt.toMap:(Ljava/lang/Iterable;)Ljava/util/Map;
        //   218: aload_0         /* this */
        //   219: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller.methods:Ljava/util/List;
        //   222: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/AnnotationConstructorCallerKt.createAnnotationInstance:(Ljava/lang/Class;Ljava/util/Map;Ljava/util/List;)Ljava/lang/Object;
        //   225: areturn        
        //    StackMapTable: 00 05 FF 00 2F 00 0B 07 00 02 00 00 00 00 07 00 D9 07 00 6B 00 01 01 01 00 00 FF 00 3C 00 11 07 00 02 00 00 00 00 07 00 D9 07 00 6B 00 01 01 01 00 07 00 04 01 00 00 07 00 6B 00 00 FF 00 12 00 11 07 00 02 00 00 00 00 07 00 D9 07 00 6B 00 01 01 01 00 00 01 00 00 07 00 6B 00 01 07 00 04 FF 00 2C 00 11 07 00 02 00 00 00 00 07 00 D9 07 00 6B 00 01 01 01 00 00 00 00 00 07 00 6B 00 01 07 00 04 FF 00 0E 00 07 07 00 02 00 00 00 00 00 07 00 6B 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    public void checkArguments(@NotNull final Object[] args) {
        DefaultImpls.checkArguments((Caller<? extends Member>)this, args);
    }
    
    @Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$CallMode;", "", "<init>", "(Ljava/lang/String;I)V", "CALL_BY_NAME", "POSITIONAL_CALL", "xyz.jpenilla.announcerplus.lib.kotlin-reflection" })
    public enum CallMode
    {
        CALL_BY_NAME, 
        POSITIONAL_CALL;
        
        private static final /* synthetic */ CallMode[] $VALUES;
        
        static {
            $VALUES = $values();
            $ENTRIES = EnumEntriesKt.enumEntries((Enum[])CallMode.$VALUES);
        }
    }
    
    @Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$Origin;", "", "<init>", "(Ljava/lang/String;I)V", "JAVA", "KOTLIN", "xyz.jpenilla.announcerplus.lib.kotlin-reflection" })
    public enum Origin
    {
        JAVA, 
        KOTLIN;
        
        private static final /* synthetic */ Origin[] $VALUES;
        
        static {
            $VALUES = $values();
            $ENTRIES = EnumEntriesKt.enumEntries((Enum[])Origin.$VALUES);
        }
    }
}
