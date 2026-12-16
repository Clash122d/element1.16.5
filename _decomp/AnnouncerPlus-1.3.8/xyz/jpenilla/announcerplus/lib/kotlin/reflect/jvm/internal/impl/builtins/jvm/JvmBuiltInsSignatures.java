// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.jvm;

import java.util.Arrays;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.kotlin.SignatureBuildingComponents;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.ClassId;
import java.io.Serializable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nJvmBuiltInsSignatures.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JvmBuiltInsSignatures.kt\norg/jetbrains/kotlin/builtins/jvm/JvmBuiltInsSignatures\n+ 2 SignatureBuildingComponents.kt\norg/jetbrains/kotlin/load/kotlin/SignatureBuildingComponentsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,212:1\n13#2:213\n13#2:219\n13#2:225\n13#2:226\n13#2:227\n13#2:228\n13#2:229\n13#2:230\n1454#3,5:214\n1454#3,5:220\n*S KotlinDebug\n*F\n+ 1 JvmBuiltInsSignatures.kt\norg/jetbrains/kotlin/builtins/jvm/JvmBuiltInsSignatures\n*L\n64#1:213\n185#1:219\n23#1:225\n71#1:226\n80#1:227\n136#1:228\n163#1:229\n180#1:230\n65#1:214,5\n189#1:220,5\n*E\n" })
public final class JvmBuiltInsSignatures
{
    @NotNull
    public static final JvmBuiltInsSignatures INSTANCE;
    @NotNull
    private static final Set<String> DROP_LIST_METHOD_SIGNATURES;
    @NotNull
    private static final Set<String> HIDDEN_METHOD_SIGNATURES;
    @NotNull
    private static final Set<String> DEPRECATED_LIST_METHODS;
    @NotNull
    private static final Set<String> VISIBLE_METHOD_SIGNATURES;
    @NotNull
    private static final Set<String> MUTABLE_METHOD_SIGNATURES;
    @NotNull
    private static final Set<String> HIDDEN_CONSTRUCTOR_SIGNATURES;
    @NotNull
    private static final Set<String> VISIBLE_CONSTRUCTOR_SIGNATURES;
    
    private JvmBuiltInsSignatures() {
    }
    
    @NotNull
    public final Set<String> getDROP_LIST_METHOD_SIGNATURES() {
        return JvmBuiltInsSignatures.DROP_LIST_METHOD_SIGNATURES;
    }
    
    @NotNull
    public final Set<String> getHIDDEN_METHOD_SIGNATURES() {
        return JvmBuiltInsSignatures.HIDDEN_METHOD_SIGNATURES;
    }
    
    private final Set<String> buildPrimitiveValueMethodsSet() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: istore_1        /* $i$f$signatures */
        //     2: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents;
        //     5: astore_2        /* $this$buildPrimitiveValueMethodsSet_u24lambda_u242 */
        //     6: iconst_0       
        //     7: istore_3        /* $i$a$-signatures-JvmBuiltInsSignatures$buildPrimitiveValueMethodsSet$1 */
        //     8: iconst_2       
        //     9: anewarray       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType;
        //    12: astore          4
        //    14: aload           4
        //    16: iconst_0       
        //    17: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.BOOLEAN:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType;
        //    20: aastore        
        //    21: aload           4
        //    23: iconst_1       
        //    24: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.CHAR:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType;
        //    27: aastore        
        //    28: aload           4
        //    30: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.listOf:([Ljava/lang/Object;)Ljava/util/List;
        //    33: checkcast       Ljava/lang/Iterable;
        //    36: astore          4
        //    38: new             Ljava/util/LinkedHashSet;
        //    41: dup            
        //    42: invokespecial   java/util/LinkedHashSet.<init>:()V
        //    45: checkcast       Ljava/util/Collection;
        //    48: astore          destination$iv
        //    50: iconst_0       
        //    51: istore          $i$f$flatMapTo
        //    53: aload           $this$flatMapTo$iv
        //    55: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    60: astore          7
        //    62: aload           7
        //    64: invokeinterface java/util/Iterator.hasNext:()Z
        //    69: ifeq            171
        //    72: aload           7
        //    74: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    79: astore          element$iv
        //    81: aload           element$iv
        //    83: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType;
        //    86: astore          it
        //    88: iconst_0       
        //    89: istore          $i$a$-flatMapTo-JvmBuiltInsSignatures$buildPrimitiveValueMethodsSet$1$1
        //    91: aload_2         /* $this$buildPrimitiveValueMethodsSet_u24lambda_u242 */
        //    92: aload           it
        //    94: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.getWrapperFqName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //    97: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName.shortName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   100: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name.asString:()Ljava/lang/String;
        //   103: dup            
        //   104: ldc             "asString(...)"
        //   106: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   109: iconst_1       
        //   110: anewarray       Ljava/lang/String;
        //   113: astore          11
        //   115: aload           11
        //   117: iconst_0       
        //   118: new             Ljava/lang/StringBuilder;
        //   121: dup            
        //   122: invokespecial   java/lang/StringBuilder.<init>:()V
        //   125: aload           it
        //   127: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.getJavaKeywordName:()Ljava/lang/String;
        //   130: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   133: ldc             "Value()"
        //   135: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   138: aload           it
        //   140: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.getDesc:()Ljava/lang/String;
        //   143: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   146: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   149: aastore        
        //   150: aload           11
        //   152: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.inJavaLang:(Ljava/lang/String;[Ljava/lang/String;)Ljava/util/Set;
        //   155: checkcast       Ljava/lang/Iterable;
        //   158: astore          list$iv
        //   160: aload           destination$iv
        //   162: aload           list$iv
        //   164: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.addAll:(Ljava/util/Collection;Ljava/lang/Iterable;)Z
        //   167: pop            
        //   168: goto            62
        //   171: aload           destination$iv
        //   173: checkcast       Ljava/util/LinkedHashSet;
        //   176: nop            
        //   177: nop            
        //   178: nop            
        //   179: checkcast       Ljava/util/Set;
        //   182: areturn        
        //    Signature:
        //  ()Ljava/util/Set<Ljava/lang/String;>;
        //    StackMapTable: 00 02 FF 00 3E 00 08 00 00 07 00 29 00 00 07 00 42 00 07 00 48 00 00 FF 00 6C 00 06 00 00 00 00 00 07 00 42 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    public final Set<String> getDEPRECATED_LIST_METHODS() {
        return JvmBuiltInsSignatures.DEPRECATED_LIST_METHODS;
    }
    
    @NotNull
    public final Set<String> getVISIBLE_METHOD_SIGNATURES() {
        return JvmBuiltInsSignatures.VISIBLE_METHOD_SIGNATURES;
    }
    
    @NotNull
    public final Set<String> getMUTABLE_METHOD_SIGNATURES() {
        return JvmBuiltInsSignatures.MUTABLE_METHOD_SIGNATURES;
    }
    
    @NotNull
    public final Set<String> getHIDDEN_CONSTRUCTOR_SIGNATURES() {
        return JvmBuiltInsSignatures.HIDDEN_CONSTRUCTOR_SIGNATURES;
    }
    
    @NotNull
    public final Set<String> getVISIBLE_CONSTRUCTOR_SIGNATURES() {
        return JvmBuiltInsSignatures.VISIBLE_CONSTRUCTOR_SIGNATURES;
    }
    
    private final Set<String> buildPrimitiveStringConstructorsSet() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: istore_1        /* $i$f$signatures */
        //     2: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents;
        //     5: astore_2        /* $this$buildPrimitiveStringConstructorsSet_u24lambda_u249 */
        //     6: iconst_0       
        //     7: istore_3        /* $i$a$-signatures-JvmBuiltInsSignatures$buildPrimitiveStringConstructorsSet$1 */
        //     8: bipush          8
        //    10: anewarray       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType;
        //    13: astore          4
        //    15: aload           4
        //    17: iconst_0       
        //    18: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.BOOLEAN:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType;
        //    21: aastore        
        //    22: aload           4
        //    24: iconst_1       
        //    25: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.BYTE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType;
        //    28: aastore        
        //    29: aload           4
        //    31: iconst_2       
        //    32: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.DOUBLE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType;
        //    35: aastore        
        //    36: aload           4
        //    38: iconst_3       
        //    39: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.FLOAT:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType;
        //    42: aastore        
        //    43: aload           4
        //    45: iconst_4       
        //    46: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.BYTE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType;
        //    49: aastore        
        //    50: aload           4
        //    52: iconst_5       
        //    53: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.INT:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType;
        //    56: aastore        
        //    57: aload           4
        //    59: bipush          6
        //    61: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.LONG:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType;
        //    64: aastore        
        //    65: aload           4
        //    67: bipush          7
        //    69: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.SHORT:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType;
        //    72: aastore        
        //    73: aload           4
        //    75: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.listOf:([Ljava/lang/Object;)Ljava/util/List;
        //    78: checkcast       Ljava/lang/Iterable;
        //    81: astore          4
        //    83: new             Ljava/util/LinkedHashSet;
        //    86: dup            
        //    87: invokespecial   java/util/LinkedHashSet.<init>:()V
        //    90: checkcast       Ljava/util/Collection;
        //    93: astore          destination$iv
        //    95: iconst_0       
        //    96: istore          $i$f$flatMapTo
        //    98: aload           $this$flatMapTo$iv
        //   100: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   105: astore          7
        //   107: aload           7
        //   109: invokeinterface java/util/Iterator.hasNext:()Z
        //   114: ifeq            204
        //   117: aload           7
        //   119: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   124: astore          element$iv
        //   126: aload           element$iv
        //   128: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType;
        //   131: astore          it
        //   133: iconst_0       
        //   134: istore          $i$a$-flatMapTo-JvmBuiltInsSignatures$buildPrimitiveStringConstructorsSet$1$1
        //   136: aload_2         /* $this$buildPrimitiveStringConstructorsSet_u24lambda_u249 */
        //   137: aload           it
        //   139: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.getWrapperFqName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   142: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName.shortName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   145: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name.asString:()Ljava/lang/String;
        //   148: dup            
        //   149: ldc             "asString(...)"
        //   151: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   154: aload_2         /* $this$buildPrimitiveStringConstructorsSet_u24lambda_u249 */
        //   155: iconst_1       
        //   156: anewarray       Ljava/lang/String;
        //   159: astore          11
        //   161: aload           11
        //   163: iconst_0       
        //   164: ldc             "Ljava/lang/String;"
        //   166: aastore        
        //   167: aload           11
        //   169: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.constructors:([Ljava/lang/String;)[Ljava/lang/String;
        //   172: astore          12
        //   174: aload           12
        //   176: aload           12
        //   178: arraylength    
        //   179: invokestatic    java/util/Arrays.copyOf:([Ljava/lang/Object;I)[Ljava/lang/Object;
        //   182: checkcast       [Ljava/lang/String;
        //   185: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.inJavaLang:(Ljava/lang/String;[Ljava/lang/String;)Ljava/util/Set;
        //   188: checkcast       Ljava/lang/Iterable;
        //   191: astore          list$iv
        //   193: aload           destination$iv
        //   195: aload           list$iv
        //   197: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.addAll:(Ljava/util/Collection;Ljava/lang/Iterable;)Z
        //   200: pop            
        //   201: goto            107
        //   204: aload           destination$iv
        //   206: checkcast       Ljava/util/LinkedHashSet;
        //   209: nop            
        //   210: nop            
        //   211: nop            
        //   212: checkcast       Ljava/util/Set;
        //   215: areturn        
        //    Signature:
        //  ()Ljava/util/Set<Ljava/lang/String;>;
        //    StackMapTable: 00 02 FF 00 6B 00 08 00 00 07 00 29 00 00 07 00 42 00 07 00 48 00 00 FF 00 60 00 06 00 00 00 00 00 07 00 42 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    public final boolean isSerializableInJava(@NotNull final FqNameUnsafe fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        if (this.isArrayOrPrimitiveArray(fqName)) {
            return true;
        }
        final ClassId mapKotlinToJava = JavaToKotlinClassMap.INSTANCE.mapKotlinToJava(fqName);
        if (mapKotlinToJava == null) {
            return false;
        }
        final ClassId javaClassId = mapKotlinToJava;
        Class<?> forName;
        try {
            forName = Class.forName(javaClassId.asSingleFqName().asString());
        }
        catch (final ClassNotFoundException e) {
            return false;
        }
        final Class classViaReflection = forName;
        return Serializable.class.isAssignableFrom(classViaReflection);
    }
    
    public final boolean isArrayOrPrimitiveArray(@NotNull final FqNameUnsafe fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        return Intrinsics.areEqual(fqName, StandardNames.FqNames.array) || StandardNames.isPrimitiveArray(fqName);
    }
    
    static {
        INSTANCE = new JvmBuiltInsSignatures();
        DROP_LIST_METHOD_SIGNATURES = SetsKt___SetsKt.plus(SignatureBuildingComponents.INSTANCE.inJavaUtil("Collection", "toArray()[Ljava/lang/Object;", "toArray([Ljava/lang/Object;)[Ljava/lang/Object;"), "java/lang/annotation/Annotation.annotationType()Ljava/lang/Class;");
        int $i$f$signatures = 0;
        final SignatureBuildingComponents $this$HIDDEN_METHOD_SIGNATURES_u24lambda_u240 = SignatureBuildingComponents.INSTANCE;
        final int n = 0;
        HIDDEN_METHOD_SIGNATURES = SetsKt___SetsKt.plus(SetsKt___SetsKt.plus(SetsKt___SetsKt.plus(SetsKt___SetsKt.plus(SetsKt___SetsKt.plus(SetsKt___SetsKt.plus((Set<? extends String>)JvmBuiltInsSignatures.INSTANCE.buildPrimitiveValueMethodsSet(), (Iterable<? extends String>)$this$HIDDEN_METHOD_SIGNATURES_u24lambda_u240.inJavaUtil("List", "sort(Ljava/util/Comparator;)V", "reversed()Ljava/util/List;")), (Iterable<? extends String>)$this$HIDDEN_METHOD_SIGNATURES_u24lambda_u240.inJavaLang("String", "codePointAt(I)I", "codePointBefore(I)I", "codePointCount(II)I", "compareToIgnoreCase(Ljava/lang/String;)I", "concat(Ljava/lang/String;)Ljava/lang/String;", "contains(Ljava/lang/CharSequence;)Z", "contentEquals(Ljava/lang/CharSequence;)Z", "contentEquals(Ljava/lang/StringBuffer;)Z", "endsWith(Ljava/lang/String;)Z", "equalsIgnoreCase(Ljava/lang/String;)Z", "getBytes()[B", "getBytes(II[BI)V", "getBytes(Ljava/lang/String;)[B", "getBytes(Ljava/nio/charset/Charset;)[B", "getChars(II[CI)V", "indexOf(I)I", "indexOf(II)I", "indexOf(Ljava/lang/String;)I", "indexOf(Ljava/lang/String;I)I", "intern()Ljava/lang/String;", "isEmpty()Z", "lastIndexOf(I)I", "lastIndexOf(II)I", "lastIndexOf(Ljava/lang/String;)I", "lastIndexOf(Ljava/lang/String;I)I", "matches(Ljava/lang/String;)Z", "offsetByCodePoints(II)I", "regionMatches(ILjava/lang/String;II)Z", "regionMatches(ZILjava/lang/String;II)Z", "replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "replace(CC)Ljava/lang/String;", "replaceFirst(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;", "split(Ljava/lang/String;I)[Ljava/lang/String;", "split(Ljava/lang/String;)[Ljava/lang/String;", "startsWith(Ljava/lang/String;I)Z", "startsWith(Ljava/lang/String;)Z", "substring(II)Ljava/lang/String;", "substring(I)Ljava/lang/String;", "toCharArray()[C", "toLowerCase()Ljava/lang/String;", "toLowerCase(Ljava/util/Locale;)Ljava/lang/String;", "toUpperCase()Ljava/lang/String;", "toUpperCase(Ljava/util/Locale;)Ljava/lang/String;", "trim()Ljava/lang/String;", "isBlank()Z", "lines()Ljava/util/stream/Stream;", "repeat(I)Ljava/lang/String;")), (Iterable<? extends String>)$this$HIDDEN_METHOD_SIGNATURES_u24lambda_u240.inJavaLang("Double", "isInfinite()Z", "isNaN()Z")), (Iterable<? extends String>)$this$HIDDEN_METHOD_SIGNATURES_u24lambda_u240.inJavaLang("Float", "isInfinite()Z", "isNaN()Z")), (Iterable<? extends String>)$this$HIDDEN_METHOD_SIGNATURES_u24lambda_u240.inJavaLang("Enum", "getDeclaringClass()Ljava/lang/Class;", "finalize()V")), (Iterable<? extends String>)$this$HIDDEN_METHOD_SIGNATURES_u24lambda_u240.inJavaLang("CharSequence", "isEmpty()Z"));
        $i$f$signatures = 0;
        final SignatureBuildingComponents $this$DEPRECATED_LIST_METHODS_u24lambda_u243 = SignatureBuildingComponents.INSTANCE;
        final int n2 = 0;
        DEPRECATED_LIST_METHODS = $this$DEPRECATED_LIST_METHODS_u24lambda_u243.inJavaUtil("List", "getFirst()Ljava/lang/Object;", "getLast()Ljava/lang/Object;");
        $i$f$signatures = 0;
        final SignatureBuildingComponents $this$VISIBLE_METHOD_SIGNATURES_u24lambda_u244 = SignatureBuildingComponents.INSTANCE;
        final int n3 = 0;
        VISIBLE_METHOD_SIGNATURES = SetsKt___SetsKt.plus(SetsKt___SetsKt.plus(SetsKt___SetsKt.plus(SetsKt___SetsKt.plus(SetsKt___SetsKt.plus(SetsKt___SetsKt.plus((Set<? extends String>)$this$VISIBLE_METHOD_SIGNATURES_u24lambda_u244.inJavaLang("CharSequence", "codePoints()Ljava/util/stream/IntStream;", "chars()Ljava/util/stream/IntStream;"), (Iterable<? extends String>)$this$VISIBLE_METHOD_SIGNATURES_u24lambda_u244.inJavaUtil("Iterator", "forEachRemaining(Ljava/util/function/Consumer;)V")), (Iterable<? extends String>)$this$VISIBLE_METHOD_SIGNATURES_u24lambda_u244.inJavaLang("Iterable", "forEach(Ljava/util/function/Consumer;)V", "spliterator()Ljava/util/Spliterator;")), (Iterable<? extends String>)$this$VISIBLE_METHOD_SIGNATURES_u24lambda_u244.inJavaLang("Throwable", "setStackTrace([Ljava/lang/StackTraceElement;)V", "fillInStackTrace()Ljava/lang/Throwable;", "getLocalizedMessage()Ljava/lang/String;", "printStackTrace()V", "printStackTrace(Ljava/io/PrintStream;)V", "printStackTrace(Ljava/io/PrintWriter;)V", "getStackTrace()[Ljava/lang/StackTraceElement;", "initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;", "getSuppressed()[Ljava/lang/Throwable;", "addSuppressed(Ljava/lang/Throwable;)V")), (Iterable<? extends String>)$this$VISIBLE_METHOD_SIGNATURES_u24lambda_u244.inJavaUtil("Collection", "spliterator()Ljava/util/Spliterator;", "parallelStream()Ljava/util/stream/Stream;", "stream()Ljava/util/stream/Stream;", "removeIf(Ljava/util/function/Predicate;)Z")), (Iterable<? extends String>)$this$VISIBLE_METHOD_SIGNATURES_u24lambda_u244.inJavaUtil("List", "replaceAll(Ljava/util/function/UnaryOperator;)V", "addFirst(Ljava/lang/Object;)V", "addLast(Ljava/lang/Object;)V", "removeFirst()Ljava/lang/Object;", "removeLast()Ljava/lang/Object;")), (Iterable<? extends String>)$this$VISIBLE_METHOD_SIGNATURES_u24lambda_u244.inJavaUtil("Map", "getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "forEach(Ljava/util/function/BiConsumer;)V", "replaceAll(Ljava/util/function/BiFunction;)V", "merge(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "computeIfPresent(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "replace(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z", "replace(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "computeIfAbsent(Ljava/lang/Object;Ljava/util/function/Function;)Ljava/lang/Object;", "compute(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;"));
        $i$f$signatures = 0;
        final SignatureBuildingComponents $this$MUTABLE_METHOD_SIGNATURES_u24lambda_u245 = SignatureBuildingComponents.INSTANCE;
        final int n4 = 0;
        MUTABLE_METHOD_SIGNATURES = SetsKt___SetsKt.plus(SetsKt___SetsKt.plus((Set<? extends String>)$this$MUTABLE_METHOD_SIGNATURES_u24lambda_u245.inJavaUtil("Collection", "removeIf(Ljava/util/function/Predicate;)Z"), (Iterable<? extends String>)$this$MUTABLE_METHOD_SIGNATURES_u24lambda_u245.inJavaUtil("List", "replaceAll(Ljava/util/function/UnaryOperator;)V", "sort(Ljava/util/Comparator;)V", "addFirst(Ljava/lang/Object;)V", "addLast(Ljava/lang/Object;)V", "removeFirst()Ljava/lang/Object;", "removeLast()Ljava/lang/Object;")), (Iterable<? extends String>)$this$MUTABLE_METHOD_SIGNATURES_u24lambda_u245.inJavaUtil("Map", "computeIfAbsent(Ljava/lang/Object;Ljava/util/function/Function;)Ljava/lang/Object;", "computeIfPresent(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "compute(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "merge(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "remove(Ljava/lang/Object;Ljava/lang/Object;)Z", "replaceAll(Ljava/util/function/BiFunction;)V", "replace(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "replace(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z"));
        $i$f$signatures = 0;
        final SignatureBuildingComponents $this$HIDDEN_CONSTRUCTOR_SIGNATURES_u24lambda_u246 = SignatureBuildingComponents.INSTANCE;
        final int n5 = 0;
        final Set<String> buildPrimitiveStringConstructorsSet = JvmBuiltInsSignatures.INSTANCE.buildPrimitiveStringConstructorsSet();
        final SignatureBuildingComponents signatureBuildingComponents = $this$HIDDEN_CONSTRUCTOR_SIGNATURES_u24lambda_u246;
        final String name = "Float";
        final String[] constructors = $this$HIDDEN_CONSTRUCTOR_SIGNATURES_u24lambda_u246.constructors("D");
        final Set<Object> plus = SetsKt___SetsKt.plus((Set<?>)buildPrimitiveStringConstructorsSet, (Iterable<?>)signatureBuildingComponents.inJavaLang(name, (String[])Arrays.copyOf(constructors, constructors.length)));
        final SignatureBuildingComponents signatureBuildingComponents2 = $this$HIDDEN_CONSTRUCTOR_SIGNATURES_u24lambda_u246;
        final String name2 = "String";
        final String[] constructors2 = $this$HIDDEN_CONSTRUCTOR_SIGNATURES_u24lambda_u246.constructors("[C", "[CII", "[III", "[BIILjava/lang/String;", "[BIILjava/nio/charset/Charset;", "[BLjava/lang/String;", "[BLjava/nio/charset/Charset;", "[BII", "[B", "Ljava/lang/StringBuffer;", "Ljava/lang/StringBuilder;");
        HIDDEN_CONSTRUCTOR_SIGNATURES = SetsKt___SetsKt.plus((Set<?>)plus, (Iterable<?>)signatureBuildingComponents2.inJavaLang(name2, (String[])Arrays.copyOf(constructors2, constructors2.length)));
        $i$f$signatures = 0;
        final SignatureBuildingComponents $this$VISIBLE_CONSTRUCTOR_SIGNATURES_u24lambda_u247 = SignatureBuildingComponents.INSTANCE;
        final int n6 = 0;
        final SignatureBuildingComponents signatureBuildingComponents3 = $this$VISIBLE_CONSTRUCTOR_SIGNATURES_u24lambda_u247;
        final String name3 = "Throwable";
        final String[] constructors3 = $this$VISIBLE_CONSTRUCTOR_SIGNATURES_u24lambda_u247.constructors("Ljava/lang/String;Ljava/lang/Throwable;ZZ");
        VISIBLE_CONSTRUCTOR_SIGNATURES = signatureBuildingComponents3.inJavaLang(name3, (String[])Arrays.copyOf(constructors3, constructors3.length));
    }
}
