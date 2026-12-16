// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.functions;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.SimpleType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.impl.ValueParameterDescriptorImpl;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import java.util.Locale;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.util.OperatorNameConventions;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.impl.SimpleFunctionDescriptorImpl;

@SourceDebugExtension({ "SMAP\nFunctionInvokeDescriptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FunctionInvokeDescriptor.kt\norg/jetbrains/kotlin/builtins/functions/FunctionInvokeDescriptor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,161:1\n2632#2,3:162\n1557#2:165\n1628#2,3:166\n1734#2,3:169\n1557#2:172\n1628#2,3:173\n1755#2,3:176\n*S KotlinDebug\n*F\n+ 1 FunctionInvokeDescriptor.kt\norg/jetbrains/kotlin/builtins/functions/FunctionInvokeDescriptor\n*L\n63#1:162,3\n64#1:165\n64#1:166,3\n88#1:169,3\n92#1:172\n92#1:173,3\n106#1:176,3\n*E\n" })
public final class FunctionInvokeDescriptor extends SimpleFunctionDescriptorImpl
{
    @NotNull
    public static final Factory Factory;
    
    private FunctionInvokeDescriptor(final DeclarationDescriptor container, final FunctionInvokeDescriptor original, final CallableMemberDescriptor.Kind callableKind, final boolean isSuspend) {
        super(container, original, Annotations.Companion.getEMPTY(), OperatorNameConventions.INVOKE, callableKind, SourceElement.NO_SOURCE);
        this.setOperator(true);
        this.setSuspend(isSuspend);
        this.setHasStableParameterNames(false);
    }
    
    @Nullable
    @Override
    protected FunctionDescriptor doSubstitute(@NotNull final CopyConfiguration configuration) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "configuration"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* this */
        //     7: aload_1         /* configuration */
        //     8: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/SimpleFunctionDescriptorImpl.doSubstitute:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl$CopyConfiguration;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //    11: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionInvokeDescriptor;
        //    14: dup            
        //    15: ifnonnull       21
        //    18: pop            
        //    19: aconst_null    
        //    20: areturn        
        //    21: astore_2        /* substituted */
        //    22: aload_2         /* substituted */
        //    23: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionInvokeDescriptor.getValueParameters:()Ljava/util/List;
        //    26: dup            
        //    27: ldc             "getValueParameters(...)"
        //    29: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    32: checkcast       Ljava/lang/Iterable;
        //    35: astore_3        /* $this$none$iv */
        //    36: iconst_0       
        //    37: istore          $i$f$none
        //    39: aload_3         /* $this$none$iv */
        //    40: instanceof      Ljava/util/Collection;
        //    43: ifeq            62
        //    46: aload_3         /* $this$none$iv */
        //    47: checkcast       Ljava/util/Collection;
        //    50: invokeinterface java/util/Collection.isEmpty:()Z
        //    55: ifeq            62
        //    58: iconst_1       
        //    59: goto            131
        //    62: aload_3         /* $this$none$iv */
        //    63: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    68: astore          5
        //    70: aload           5
        //    72: invokeinterface java/util/Iterator.hasNext:()Z
        //    77: ifeq            130
        //    80: aload           5
        //    82: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    87: astore          element$iv
        //    89: aload           element$iv
        //    91: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor;
        //    94: astore          it
        //    96: iconst_0       
        //    97: istore          $i$a$-none-FunctionInvokeDescriptor$doSubstitute$1
        //    99: aload           it
        //   101: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor.getType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   106: dup            
        //   107: ldc             "getType(...)"
        //   109: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   112: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/FunctionTypesKt.extractParameterNameFromFunctionTypeArgument:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   115: ifnull          122
        //   118: iconst_1       
        //   119: goto            123
        //   122: iconst_0       
        //   123: ifeq            70
        //   126: iconst_0       
        //   127: goto            131
        //   130: iconst_1       
        //   131: ifeq            139
        //   134: aload_2         /* substituted */
        //   135: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   138: areturn        
        //   139: aload_2         /* substituted */
        //   140: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionInvokeDescriptor.getValueParameters:()Ljava/util/List;
        //   143: dup            
        //   144: ldc             "getValueParameters(...)"
        //   146: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   149: checkcast       Ljava/lang/Iterable;
        //   152: astore          $this$map$iv
        //   154: iconst_0       
        //   155: istore          $i$f$map
        //   157: aload           $this$map$iv
        //   159: astore          6
        //   161: new             Ljava/util/ArrayList;
        //   164: dup            
        //   165: aload           $this$map$iv
        //   167: bipush          10
        //   169: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   172: invokespecial   java/util/ArrayList.<init>:(I)V
        //   175: checkcast       Ljava/util/Collection;
        //   178: astore          destination$iv$iv
        //   180: iconst_0       
        //   181: istore          $i$f$mapTo
        //   183: aload           $this$mapTo$iv$iv
        //   185: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   190: astore          9
        //   192: aload           9
        //   194: invokeinterface java/util/Iterator.hasNext:()Z
        //   199: ifeq            253
        //   202: aload           9
        //   204: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   209: astore          item$iv$iv
        //   211: aload           destination$iv$iv
        //   213: aload           item$iv$iv
        //   215: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor;
        //   218: astore          11
        //   220: astore          13
        //   222: iconst_0       
        //   223: istore          $i$a$-map-FunctionInvokeDescriptor$doSubstitute$parameterNames$1
        //   225: aload           it
        //   227: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor.getType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   232: dup            
        //   233: ldc             "getType(...)"
        //   235: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   238: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/FunctionTypesKt.extractParameterNameFromFunctionTypeArgument:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   241: aload           13
        //   243: swap           
        //   244: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   249: pop            
        //   250: goto            192
        //   253: aload           destination$iv$iv
        //   255: checkcast       Ljava/util/List;
        //   258: nop            
        //   259: astore_3        /* parameterNames */
        //   260: aload_2         /* substituted */
        //   261: aload_3         /* parameterNames */
        //   262: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionInvokeDescriptor.replaceParameterNames:(Ljava/util/List;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   265: areturn        
        //    StackMapTable: 00 0A FF 00 15 00 00 00 01 07 00 02 FF 00 28 00 04 00 00 07 00 02 07 00 61 00 00 FF 00 07 00 06 00 00 07 00 02 00 00 07 00 6D 00 00 33 40 01 F8 00 06 40 01 07 FF 00 34 00 0A 00 00 07 00 02 00 00 00 00 07 00 63 00 07 00 6D 00 00 F9 00 3C
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    @Override
    protected FunctionDescriptorImpl createSubstitutedCopy(@NotNull final DeclarationDescriptor newOwner, @Nullable final FunctionDescriptor original, @NotNull final CallableMemberDescriptor.Kind kind, @Nullable final Name newName, @NotNull final Annotations annotations, @NotNull final SourceElement source) {
        Intrinsics.checkNotNullParameter(newOwner, "newOwner");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        Intrinsics.checkNotNullParameter(source, "source");
        return new FunctionInvokeDescriptor(newOwner, (FunctionInvokeDescriptor)original, kind, this.isSuspend());
    }
    
    @Override
    public boolean isExternal() {
        return false;
    }
    
    @Override
    public boolean isInline() {
        return false;
    }
    
    @Override
    public boolean isTailrec() {
        return false;
    }
    
    private final FunctionDescriptor replaceParameterNames(final List<Name> parameterNames) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionInvokeDescriptor.getValueParameters:()Ljava/util/List;
        //     4: invokeinterface java/util/List.size:()I
        //     9: aload_1         /* parameterNames */
        //    10: invokeinterface java/util/List.size:()I
        //    15: isub           
        //    16: istore_2        /* indexShift */
        //    17: iload_2         /* indexShift */
        //    18: ifeq            26
        //    21: iload_2         /* indexShift */
        //    22: iconst_1       
        //    23: if_icmpne       30
        //    26: iconst_1       
        //    27: goto            31
        //    30: iconst_0       
        //    31: istore_3       
        //    32: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/_Assertions.ENABLED:Z
        //    35: ifeq            56
        //    38: iload_3        
        //    39: ifne            56
        //    42: ldc             "Assertion failed"
        //    44: astore          4
        //    46: new             Ljava/lang/AssertionError;
        //    49: dup            
        //    50: aload           4
        //    52: invokespecial   java/lang/AssertionError.<init>:(Ljava/lang/Object;)V
        //    55: athrow         
        //    56: iload_2         /* indexShift */
        //    57: ifne            195
        //    60: aload_1         /* parameterNames */
        //    61: checkcast       Ljava/lang/Iterable;
        //    64: aload_0         /* this */
        //    65: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionInvokeDescriptor.getValueParameters:()Ljava/util/List;
        //    68: dup            
        //    69: ldc             "getValueParameters(...)"
        //    71: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    74: checkcast       Ljava/lang/Iterable;
        //    77: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.zip:(Ljava/lang/Iterable;Ljava/lang/Iterable;)Ljava/util/List;
        //    80: checkcast       Ljava/lang/Iterable;
        //    83: astore_3        /* $this$all$iv */
        //    84: iconst_0       
        //    85: istore          $i$f$all
        //    87: aload_3         /* $this$all$iv */
        //    88: instanceof      Ljava/util/Collection;
        //    91: ifeq            110
        //    94: aload_3         /* $this$all$iv */
        //    95: checkcast       Ljava/util/Collection;
        //    98: invokeinterface java/util/Collection.isEmpty:()Z
        //   103: ifeq            110
        //   106: iconst_1       
        //   107: goto            187
        //   110: aload_3         /* $this$all$iv */
        //   111: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   116: astore          5
        //   118: aload           5
        //   120: invokeinterface java/util/Iterator.hasNext:()Z
        //   125: ifeq            186
        //   128: aload           5
        //   130: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   135: astore          element$iv
        //   137: aload           element$iv
        //   139: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/Pair;
        //   142: astore          7
        //   144: iconst_0       
        //   145: istore          $i$a$-all-FunctionInvokeDescriptor$replaceParameterNames$1
        //   147: aload           7
        //   149: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/Pair.component1:()Ljava/lang/Object;
        //   152: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   155: astore          name
        //   157: aload           7
        //   159: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/Pair.component2:()Ljava/lang/Object;
        //   162: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor;
        //   165: astore          parameter
        //   167: aload           name
        //   169: aload           parameter
        //   171: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor.getName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   176: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //   179: ifne            118
        //   182: iconst_0       
        //   183: goto            187
        //   186: iconst_1       
        //   187: ifeq            195
        //   190: aload_0         /* this */
        //   191: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   194: areturn        
        //   195: aload_0         /* this */
        //   196: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionInvokeDescriptor.getValueParameters:()Ljava/util/List;
        //   199: dup            
        //   200: ldc             "getValueParameters(...)"
        //   202: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   205: checkcast       Ljava/lang/Iterable;
        //   208: astore          $this$map$iv
        //   210: iconst_0       
        //   211: istore          $i$f$map
        //   213: aload           $this$map$iv
        //   215: astore          6
        //   217: new             Ljava/util/ArrayList;
        //   220: dup            
        //   221: aload           $this$map$iv
        //   223: bipush          10
        //   225: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   228: invokespecial   java/util/ArrayList.<init>:(I)V
        //   231: checkcast       Ljava/util/Collection;
        //   234: astore          destination$iv$iv
        //   236: iconst_0       
        //   237: istore          $i$f$mapTo
        //   239: aload           $this$mapTo$iv$iv
        //   241: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   246: astore          9
        //   248: aload           9
        //   250: invokeinterface java/util/Iterator.hasNext:()Z
        //   255: ifeq            365
        //   258: aload           9
        //   260: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   265: astore          item$iv$iv
        //   267: aload           destination$iv$iv
        //   269: aload           item$iv$iv
        //   271: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor;
        //   274: astore          11
        //   276: astore          17
        //   278: iconst_0       
        //   279: istore          $i$a$-map-FunctionInvokeDescriptor$replaceParameterNames$newValueParameters$1
        //   281: aload           it
        //   283: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor.getName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   288: dup            
        //   289: ldc             "getName(...)"
        //   291: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   294: astore          newName
        //   296: aload           it
        //   298: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor.getIndex:()I
        //   303: istore          parameterIndex
        //   305: iload           parameterIndex
        //   307: iload_2         /* indexShift */
        //   308: isub           
        //   309: istore          nameIndex
        //   311: iload           nameIndex
        //   313: iflt            338
        //   316: aload_1         /* parameterNames */
        //   317: iload           nameIndex
        //   319: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   324: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   327: astore          parameterName
        //   329: aload           parameterName
        //   331: ifnull          338
        //   334: aload           parameterName
        //   336: astore          newName
        //   338: aload           it
        //   340: aload_0         /* this */
        //   341: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor;
        //   344: aload           newName
        //   346: iload           parameterIndex
        //   348: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor.copy:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;I)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor;
        //   353: aload           17
        //   355: swap           
        //   356: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   361: pop            
        //   362: goto            248
        //   365: aload           destination$iv$iv
        //   367: checkcast       Ljava/util/List;
        //   370: nop            
        //   371: astore_3        /* newValueParameters */
        //   372: aload_0         /* this */
        //   373: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor.EMPTY:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor;
        //   376: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionInvokeDescriptor.newCopyBuilder:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl$CopyConfiguration;
        //   379: aload_1         /* parameterNames */
        //   380: checkcast       Ljava/lang/Iterable;
        //   383: astore          6
        //   385: astore          17
        //   387: iconst_0       
        //   388: istore          $i$f$any
        //   390: aload           $this$any$iv
        //   392: instanceof      Ljava/util/Collection;
        //   395: ifeq            415
        //   398: aload           $this$any$iv
        //   400: checkcast       Ljava/util/Collection;
        //   403: invokeinterface java/util/Collection.isEmpty:()Z
        //   408: ifeq            415
        //   411: iconst_0       
        //   412: goto            471
        //   415: aload           $this$any$iv
        //   417: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   422: astore          8
        //   424: aload           8
        //   426: invokeinterface java/util/Iterator.hasNext:()Z
        //   431: ifeq            470
        //   434: aload           8
        //   436: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   441: astore          element$iv
        //   443: aload           element$iv
        //   445: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   448: astore          it
        //   450: iconst_0       
        //   451: istore          $i$a$-any-FunctionInvokeDescriptor$replaceParameterNames$copyConfiguration$1
        //   453: aload           it
        //   455: ifnonnull       462
        //   458: iconst_1       
        //   459: goto            463
        //   462: iconst_0       
        //   463: ifeq            424
        //   466: iconst_1       
        //   467: goto            471
        //   470: iconst_0       
        //   471: istore          18
        //   473: aload           17
        //   475: iload           18
        //   477: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl$CopyConfiguration.setHasSynthesizedParameterNames:(Z)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl$CopyConfiguration;
        //   480: aload_3         /* newValueParameters */
        //   481: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl$CopyConfiguration.setValueParameters:(Ljava/util/List;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl$CopyConfiguration;
        //   484: aload_0         /* this */
        //   485: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionInvokeDescriptor.getOriginal:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;
        //   488: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;
        //   491: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl$CopyConfiguration.setOriginal:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl$CopyConfiguration;
        //   494: dup            
        //   495: ldc_w           "setOriginal(...)"
        //   498: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   501: astore          copyConfiguration
        //   503: aload_0         /* this */
        //   504: aload           copyConfiguration
        //   506: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/SimpleFunctionDescriptorImpl.doSubstitute:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl$CopyConfiguration;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   509: dup            
        //   510: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   513: areturn        
        //    Signature:
        //  (Ljava/util/List<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;>;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //    StackMapTable: 00 12 FC 00 1A 01 03 40 01 18 FC 00 35 07 00 61 FF 00 07 00 06 07 00 02 07 00 95 01 00 00 07 00 6D 00 00 F8 00 43 40 01 07 FF 00 34 00 0A 07 00 02 07 00 95 01 00 00 00 00 07 00 63 00 07 00 6D 00 00 FF 00 59 00 12 07 00 02 07 00 95 01 00 00 00 00 07 00 63 00 07 00 6D 00 07 00 76 00 07 00 DE 01 00 00 07 00 63 00 00 FF 00 1A 00 08 07 00 02 07 00 95 00 00 00 00 00 07 00 63 00 00 FF 00 31 00 12 07 00 02 00 00 07 00 95 00 00 07 00 61 00 00 00 00 00 00 00 00 00 00 07 00 17 00 00 FF 00 08 00 12 07 00 02 00 00 07 00 95 00 00 00 00 07 00 6D 00 00 00 00 00 00 00 00 07 00 17 00 00 25 40 01 FF 00 06 00 12 07 00 02 00 00 07 00 95 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 17 00 00 40 01
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    static {
        Factory = new Factory(null);
    }
    
    @SourceDebugExtension({ "SMAP\nFunctionInvokeDescriptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FunctionInvokeDescriptor.kt\norg/jetbrains/kotlin/builtins/functions/FunctionInvokeDescriptor$Factory\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,161:1\n967#2,7:162\n1557#2:169\n1628#2,3:170\n*S KotlinDebug\n*F\n+ 1 FunctionInvokeDescriptor.kt\norg/jetbrains/kotlin/builtins/functions/FunctionInvokeDescriptor$Factory\n*L\n122#1:162,7\n124#1:169\n124#1:170,3\n*E\n" })
    public static final class Factory
    {
        private Factory() {
        }
        
        @NotNull
        public final FunctionInvokeDescriptor create(@NotNull final FunctionClassDescriptor functionClass, final boolean isSuspend) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: ldc             "functionClass"
            //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
            //     6: aload_1         /* functionClass */
            //     7: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor.getDeclaredTypeParameters:()Ljava/util/List;
            //    10: astore_3        /* typeParameters */
            //    11: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionInvokeDescriptor;
            //    14: dup            
            //    15: aload_1         /* functionClass */
            //    16: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
            //    19: aconst_null    
            //    20: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor$Kind.DECLARATION:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor$Kind;
            //    23: iload_2         /* isSuspend */
            //    24: aconst_null    
            //    25: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionInvokeDescriptor.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionInvokeDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor$Kind;ZLxyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/DefaultConstructorMarker;)V
            //    28: astore          result
            //    30: aload           result
            //    32: aconst_null    
            //    33: aload_1         /* functionClass */
            //    34: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor.getThisAsReceiverParameter:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor;
            //    37: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
            //    40: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
            //    43: aload_3         /* typeParameters */
            //    44: checkcast       Ljava/lang/Iterable;
            //    47: astore          5
            //    49: astore          18
            //    51: astore          17
            //    53: astore          16
            //    55: astore          15
            //    57: astore          14
            //    59: iconst_0       
            //    60: istore          $i$f$takeWhile
            //    62: new             Ljava/util/ArrayList;
            //    65: dup            
            //    66: invokespecial   java/util/ArrayList.<init>:()V
            //    69: astore          list$iv
            //    71: aload           $this$takeWhile$iv
            //    73: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //    78: astore          8
            //    80: aload           8
            //    82: invokeinterface java/util/Iterator.hasNext:()Z
            //    87: ifeq            144
            //    90: aload           8
            //    92: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //    97: astore          item$iv
            //    99: aload           item$iv
            //   101: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
            //   104: astore          it
            //   106: iconst_0       
            //   107: istore          $i$a$-takeWhile-FunctionInvokeDescriptor$Factory$create$1
            //   109: aload           it
            //   111: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor.getVariance:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/Variance;
            //   116: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/Variance.IN_VARIANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/Variance;
            //   119: if_acmpne       126
            //   122: iconst_1       
            //   123: goto            127
            //   126: iconst_0       
            //   127: ifne            133
            //   130: goto            144
            //   133: aload           list$iv
            //   135: aload           item$iv
            //   137: invokevirtual   java/util/ArrayList.add:(Ljava/lang/Object;)Z
            //   140: pop            
            //   141: goto            80
            //   144: aload           list$iv
            //   146: checkcast       Ljava/util/List;
            //   149: astore          19
            //   151: aload           14
            //   153: aload           15
            //   155: aload           16
            //   157: aload           17
            //   159: aload           18
            //   161: aload           19
            //   163: checkcast       Ljava/lang/Iterable;
            //   166: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.withIndex:(Ljava/lang/Iterable;)Ljava/lang/Iterable;
            //   169: astore          5
            //   171: astore          18
            //   173: astore          17
            //   175: astore          16
            //   177: astore          15
            //   179: astore          14
            //   181: iconst_0       
            //   182: istore          $i$f$map
            //   184: aload           $this$map$iv
            //   186: astore          7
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
            //   217: astore          10
            //   219: aload           10
            //   221: invokeinterface java/util/Iterator.hasNext:()Z
            //   226: ifeq            285
            //   229: aload           10
            //   231: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //   236: astore          item$iv$iv
            //   238: aload           destination$iv$iv
            //   240: aload           item$iv$iv
            //   242: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/collections/IndexedValue;
            //   245: astore          12
            //   247: astore          19
            //   249: iconst_0       
            //   250: istore          $i$a$-map-FunctionInvokeDescriptor$Factory$create$2
            //   252: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionInvokeDescriptor.Factory:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionInvokeDescriptor$Factory;
            //   255: aload           result
            //   257: aload           it
            //   259: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/collections/IndexedValue.getIndex:()I
            //   262: aload           it
            //   264: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/collections/IndexedValue.getValue:()Ljava/lang/Object;
            //   267: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
            //   270: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionInvokeDescriptor$Factory.createValueParameter:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionInvokeDescriptor;ILxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor;
            //   273: aload           19
            //   275: swap           
            //   276: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //   281: pop            
            //   282: goto            219
            //   285: aload           destination$iv$iv
            //   287: checkcast       Ljava/util/List;
            //   290: nop            
            //   291: astore          19
            //   293: aload           14
            //   295: aload           15
            //   297: aload           16
            //   299: aload           17
            //   301: aload           18
            //   303: aload           19
            //   305: aload_3         /* typeParameters */
            //   306: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.last:(Ljava/util/List;)Ljava/lang/Object;
            //   309: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
            //   312: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor.getDefaultType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
            //   317: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
            //   320: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/Modality.ABSTRACT:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/Modality;
            //   323: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities.PUBLIC:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibility;
            //   326: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionInvokeDescriptor.initialize:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/Modality;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibility;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/SimpleFunctionDescriptorImpl;
            //   329: pop            
            //   330: aload           result
            //   332: iconst_1       
            //   333: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionInvokeDescriptor.setHasSynthesizedParameterNames:(Z)V
            //   336: aload           result
            //   338: areturn        
            //    StackMapTable: 00 07 FF 00 50 00 13 00 00 00 07 00 49 07 00 0A 00 00 07 00 42 07 00 4B 00 00 00 00 00 07 00 0A 05 07 00 4D 07 00 49 07 00 49 00 00 FF 00 2D 00 13 00 00 00 07 00 49 07 00 0A 00 00 07 00 42 07 00 4B 07 00 04 00 00 00 00 07 00 0A 05 07 00 4D 07 00 49 07 00 49 00 00 40 01 05 FF 00 0A 00 13 00 00 00 07 00 49 07 00 0A 00 00 07 00 42 00 00 00 00 00 00 07 00 0A 05 07 00 4D 07 00 49 07 00 49 00 00 FF 00 4A 00 13 00 00 00 07 00 49 07 00 0A 00 00 00 07 00 72 00 07 00 4B 00 00 00 07 00 0A 05 07 00 4D 07 00 49 07 00 49 00 00 FF 00 41 00 13 00 00 00 07 00 49 07 00 0A 00 00 00 07 00 72 00 00 00 00 00 07 00 0A 05 07 00 4D 07 00 49 07 00 49 00 00
            // 
            // The error that occurred was:
            // 
            // java.lang.NullPointerException
            // 
            throw new IllegalStateException("An error occurred while decompiling this method.");
        }
        
        private final ValueParameterDescriptor createValueParameter(final FunctionInvokeDescriptor containingDeclaration, final int index, final TypeParameterDescriptor typeParameter) {
            final String string = typeParameter.getName().asString();
            Intrinsics.checkNotNullExpressionValue(string, "asString(...)");
            final String typeParameterName = string;
            String lowerCase;
            if (Intrinsics.areEqual(typeParameterName, "T")) {
                lowerCase = "instance";
            }
            else if (Intrinsics.areEqual(typeParameterName, "E")) {
                lowerCase = "receiver";
            }
            else {
                Intrinsics.checkNotNullExpressionValue(lowerCase = typeParameterName.toLowerCase(Locale.ROOT), "toLowerCase(...)");
            }
            final String name = lowerCase;
            final CallableDescriptor containingDeclaration2 = containingDeclaration;
            final ValueParameterDescriptor original = null;
            final Annotations empty = Annotations.Companion.getEMPTY();
            final Name identifier = Name.identifier(name);
            Intrinsics.checkNotNullExpressionValue(identifier, "identifier(...)");
            final SimpleType defaultType = typeParameter.getDefaultType();
            Intrinsics.checkNotNullExpressionValue(defaultType, "getDefaultType(...)");
            final KotlinType outType = defaultType;
            final boolean declaresDefaultValue = false;
            final boolean isCrossinline = false;
            final boolean isNoinline = false;
            final KotlinType varargElementType = null;
            final SourceElement no_SOURCE = SourceElement.NO_SOURCE;
            Intrinsics.checkNotNullExpressionValue(no_SOURCE, "NO_SOURCE");
            return new ValueParameterDescriptorImpl(containingDeclaration2, original, index, empty, identifier, outType, declaresDefaultValue, isCrossinline, isNoinline, varargElementType, no_SOURCE);
        }
    }
}
