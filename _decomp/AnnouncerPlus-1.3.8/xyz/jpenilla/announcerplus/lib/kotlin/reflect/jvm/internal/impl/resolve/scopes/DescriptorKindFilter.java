// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes;

import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import java.util.Iterator;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmField;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nMemberScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MemberScope.kt\norg/jetbrains/kotlin/resolve/scopes/DescriptorKindFilter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 MemberScope.kt\norg/jetbrains/kotlin/resolve/scopes/DescriptorKindFilter$Companion\n+ 5 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,261:1\n1863#2,2:262\n1734#2,3:264\n295#2,2:267\n1611#2,9:269\n1863#2:278\n1864#2:280\n1620#2:281\n1611#2,9:286\n1863#2:295\n1864#2:297\n1620#2:298\n774#2:303\n865#2,2:304\n1611#2,9:306\n1863#2:315\n1864#2:317\n1620#2:318\n1#3:279\n1#3:296\n1#3:316\n210#4:282\n210#4:299\n3829#5:283\n4344#5,2:284\n3829#5:300\n4344#5,2:301\n*S KotlinDebug\n*F\n+ 1 MemberScope.kt\norg/jetbrains/kotlin/resolve/scopes/DescriptorKindFilter\n*L\n98#1:262,2\n103#1:264,3\n129#1:267,2\n131#1:269,9\n131#1:278\n131#1:280\n131#1:281\n197#1:286,9\n197#1:295\n197#1:297\n197#1:298\n203#1:303\n203#1:304,2\n204#1:306,9\n204#1:315\n204#1:317\n204#1:318\n131#1:279\n197#1:296\n204#1:316\n196#1:282\n202#1:299\n196#1:283\n196#1:284,2\n202#1:300\n202#1:301,2\n*E\n" })
public final class DescriptorKindFilter
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final List<DescriptorKindExclude> excludes;
    private final int kindMask;
    private static int nextMaskValue;
    private static final int NON_SINGLETON_CLASSIFIERS_MASK;
    private static final int SINGLETON_CLASSIFIERS_MASK;
    private static final int TYPE_ALIASES_MASK;
    private static final int PACKAGES_MASK;
    private static final int FUNCTIONS_MASK;
    private static final int VARIABLES_MASK;
    private static final int ALL_KINDS_MASK;
    private static final int CLASSIFIERS_MASK;
    private static final int VALUES_MASK;
    private static final int CALLABLES_MASK;
    @JvmField
    @NotNull
    public static final DescriptorKindFilter ALL;
    @JvmField
    @NotNull
    public static final DescriptorKindFilter CALLABLES;
    @JvmField
    @NotNull
    public static final DescriptorKindFilter NON_SINGLETON_CLASSIFIERS;
    @JvmField
    @NotNull
    public static final DescriptorKindFilter SINGLETON_CLASSIFIERS;
    @JvmField
    @NotNull
    public static final DescriptorKindFilter TYPE_ALIASES;
    @JvmField
    @NotNull
    public static final DescriptorKindFilter CLASSIFIERS;
    @JvmField
    @NotNull
    public static final DescriptorKindFilter PACKAGES;
    @JvmField
    @NotNull
    public static final DescriptorKindFilter FUNCTIONS;
    @JvmField
    @NotNull
    public static final DescriptorKindFilter VARIABLES;
    @JvmField
    @NotNull
    public static final DescriptorKindFilter VALUES;
    @NotNull
    private static final List<Companion.MaskToName> DEBUG_PREDEFINED_FILTERS_MASK_NAMES;
    @NotNull
    private static final List<Companion.MaskToName> DEBUG_MASK_BIT_NAMES;
    
    public DescriptorKindFilter(final int kindMask, @NotNull final List<? extends DescriptorKindExclude> excludes) {
        Intrinsics.checkNotNullParameter(excludes, "excludes");
        this.excludes = (List<DescriptorKindExclude>)excludes;
        int mask = 0;
        mask = kindMask;
        final Iterable $this$forEach$iv = this.excludes;
        final int $i$f$forEach = 0;
        for (final Object element$iv : $this$forEach$iv) {
            final DescriptorKindExclude it = (DescriptorKindExclude)element$iv;
            final int n = 0;
            mask &= ~it.getFullyExcludedDescriptorKinds();
        }
        this.kindMask = mask;
    }
    
    @NotNull
    public final List<DescriptorKindExclude> getExcludes() {
        return this.excludes;
    }
    
    public final int getKindMask() {
        return this.kindMask;
    }
    
    public final boolean acceptsKinds(final int kinds) {
        return (this.kindMask & kinds) != 0x0;
    }
    
    @Nullable
    public final DescriptorKindFilter restrictedToKindsOrNull(final int kinds) {
        final int mask = this.kindMask & kinds;
        if (mask == 0) {
            return null;
        }
        return new DescriptorKindFilter(mask, this.excludes);
    }
    
    @NotNull
    @Override
    public String toString() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: checkcast       Ljava/lang/Iterable;
        //     6: astore_3        /* $this$firstOrNull$iv */
        //     7: iconst_0       
        //     8: istore          $i$f$firstOrNull
        //    10: aload_3         /* $this$firstOrNull$iv */
        //    11: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    16: astore          5
        //    18: aload           5
        //    20: invokeinterface java/util/Iterator.hasNext:()Z
        //    25: ifeq            72
        //    28: aload           5
        //    30: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    35: astore          element$iv
        //    37: aload           element$iv
        //    39: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion$MaskToName;
        //    42: astore          it
        //    44: iconst_0       
        //    45: istore          $i$a$-firstOrNull-DescriptorKindFilter$toString$predefinedFilterName$1
        //    47: aload           it
        //    49: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion$MaskToName.getMask:()I
        //    52: aload_0         /* this */
        //    53: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.kindMask:I
        //    56: if_icmpne       63
        //    59: iconst_1       
        //    60: goto            64
        //    63: iconst_0       
        //    64: ifeq            18
        //    67: aload           element$iv
        //    69: goto            73
        //    72: aconst_null    
        //    73: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion$MaskToName;
        //    76: dup            
        //    77: ifnull          86
        //    80: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion$MaskToName.getName:()Ljava/lang/String;
        //    83: goto            88
        //    86: pop            
        //    87: aconst_null    
        //    88: astore_1        /* predefinedFilterName */
        //    89: aload_1         /* predefinedFilterName */
        //    90: dup            
        //    91: ifnonnull       250
        //    94: pop            
        //    95: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.DEBUG_MASK_BIT_NAMES:Ljava/util/List;
        //    98: checkcast       Ljava/lang/Iterable;
        //   101: astore_3       
        //   102: nop            
        //   103: iconst_0       
        //   104: istore          $i$f$mapNotNull
        //   106: aload_3         /* $this$mapNotNull$iv */
        //   107: astore          5
        //   109: new             Ljava/util/ArrayList;
        //   112: dup            
        //   113: invokespecial   java/util/ArrayList.<init>:()V
        //   116: checkcast       Ljava/util/Collection;
        //   119: astore          destination$iv$iv
        //   121: iconst_0       
        //   122: istore          $i$f$mapNotNullTo
        //   124: aload           $this$mapNotNullTo$iv$iv
        //   126: astore          $this$forEach$iv$iv$iv
        //   128: iconst_0       
        //   129: istore          $i$f$forEach
        //   131: aload           $this$forEach$iv$iv$iv
        //   133: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   138: astore          10
        //   140: aload           10
        //   142: invokeinterface java/util/Iterator.hasNext:()Z
        //   147: ifeq            224
        //   150: aload           10
        //   152: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   157: astore          element$iv$iv$iv
        //   159: aload           element$iv$iv$iv
        //   161: astore          element$iv$iv
        //   163: iconst_0       
        //   164: istore          $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv
        //   166: aload           element$iv$iv
        //   168: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion$MaskToName;
        //   171: astore          it
        //   173: iconst_0       
        //   174: istore          $i$a$-mapNotNull-DescriptorKindFilter$toString$kindString$1
        //   176: aload_0         /* this */
        //   177: aload           it
        //   179: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion$MaskToName.getMask:()I
        //   182: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.acceptsKinds:(I)Z
        //   185: ifeq            196
        //   188: aload           it
        //   190: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion$MaskToName.getName:()Ljava/lang/String;
        //   193: goto            197
        //   196: aconst_null    
        //   197: dup            
        //   198: ifnull          219
        //   201: astore          it$iv$iv
        //   203: iconst_0       
        //   204: istore          $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv
        //   206: aload           destination$iv$iv
        //   208: aload           it$iv$iv
        //   210: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   215: pop            
        //   216: goto            220
        //   219: pop            
        //   220: nop            
        //   221: goto            140
        //   224: nop            
        //   225: aload           destination$iv$iv
        //   227: checkcast       Ljava/util/List;
        //   230: nop            
        //   231: checkcast       Ljava/lang/Iterable;
        //   234: ldc             " | "
        //   236: checkcast       Ljava/lang/CharSequence;
        //   239: aconst_null    
        //   240: aconst_null    
        //   241: iconst_0       
        //   242: aconst_null    
        //   243: aconst_null    
        //   244: bipush          62
        //   246: aconst_null    
        //   247: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.joinToString$default:(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;
        //   250: astore_2        /* kindString */
        //   251: new             Ljava/lang/StringBuilder;
        //   254: dup            
        //   255: invokespecial   java/lang/StringBuilder.<init>:()V
        //   258: ldc             "DescriptorKindFilter("
        //   260: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   263: aload_2         /* kindString */
        //   264: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   267: ldc             ", "
        //   269: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   272: aload_0         /* this */
        //   273: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.excludes:Ljava/util/List;
        //   276: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   279: bipush          41
        //   281: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   284: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   287: areturn        
        //    StackMapTable: 00 0E FF 00 12 00 06 07 00 02 00 00 00 00 07 00 4B 00 00 FC 00 2C 07 00 04 40 01 FF 00 07 00 01 07 00 02 00 00 40 07 00 04 4C 07 00 12 41 07 00 83 FF 00 33 00 0B 07 00 02 00 00 00 00 00 07 00 8A 00 00 00 07 00 4B 00 00 37 40 07 00 83 55 07 00 83 00 FF 00 03 00 07 07 00 02 00 00 00 00 00 07 00 8A 00 00 FF 00 19 00 01 07 00 02 00 01 07 00 83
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
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(this.getClass(), (other != null) ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.scopes.DescriptorKindFilter");
        final DescriptorKindFilter descriptorKindFilter = (DescriptorKindFilter)other;
        return Intrinsics.areEqual(this.excludes, ((DescriptorKindFilter)other).excludes) && this.kindMask == ((DescriptorKindFilter)other).kindMask;
    }
    
    @Override
    public int hashCode() {
        int result = this.excludes.hashCode();
        result = 31 * result + this.kindMask;
        return result;
    }
    
    public static final /* synthetic */ int access$getNextMaskValue$cp() {
        return DescriptorKindFilter.nextMaskValue;
    }
    
    public static final /* synthetic */ int access$getNON_SINGLETON_CLASSIFIERS_MASK$cp() {
        return DescriptorKindFilter.NON_SINGLETON_CLASSIFIERS_MASK;
    }
    
    public static final /* synthetic */ int access$getSINGLETON_CLASSIFIERS_MASK$cp() {
        return DescriptorKindFilter.SINGLETON_CLASSIFIERS_MASK;
    }
    
    public static final /* synthetic */ int access$getTYPE_ALIASES_MASK$cp() {
        return DescriptorKindFilter.TYPE_ALIASES_MASK;
    }
    
    public static final /* synthetic */ int access$getPACKAGES_MASK$cp() {
        return DescriptorKindFilter.PACKAGES_MASK;
    }
    
    public static final /* synthetic */ int access$getFUNCTIONS_MASK$cp() {
        return DescriptorKindFilter.FUNCTIONS_MASK;
    }
    
    public static final /* synthetic */ int access$getVARIABLES_MASK$cp() {
        return DescriptorKindFilter.VARIABLES_MASK;
    }
    
    public static final /* synthetic */ int access$getALL_KINDS_MASK$cp() {
        return DescriptorKindFilter.ALL_KINDS_MASK;
    }
    
    public static final /* synthetic */ int access$getCLASSIFIERS_MASK$cp() {
        return DescriptorKindFilter.CLASSIFIERS_MASK;
    }
    
    public static final /* synthetic */ void access$setNextMaskValue$cp(final int <set-?>) {
        DescriptorKindFilter.nextMaskValue = <set-?>;
    }
    
    static {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: dup            
        //     4: aconst_null    
        //     5: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/DefaultConstructorMarker;)V
        //     8: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion;
        //    11: iconst_1       
        //    12: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.nextMaskValue:I
        //    15: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion;
        //    18: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion.access$nextMask:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion;)I
        //    21: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.NON_SINGLETON_CLASSIFIERS_MASK:I
        //    24: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion;
        //    27: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion.access$nextMask:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion;)I
        //    30: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.SINGLETON_CLASSIFIERS_MASK:I
        //    33: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion;
        //    36: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion.access$nextMask:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion;)I
        //    39: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.TYPE_ALIASES_MASK:I
        //    42: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion;
        //    45: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion.access$nextMask:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion;)I
        //    48: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.PACKAGES_MASK:I
        //    51: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion;
        //    54: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion.access$nextMask:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion;)I
        //    57: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.FUNCTIONS_MASK:I
        //    60: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion;
        //    63: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion.access$nextMask:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion;)I
        //    66: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.VARIABLES_MASK:I
        //    69: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion;
        //    72: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion.access$nextMask:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion;)I
        //    75: iconst_1       
        //    76: isub           
        //    77: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.ALL_KINDS_MASK:I
        //    80: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.NON_SINGLETON_CLASSIFIERS_MASK:I
        //    83: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.SINGLETON_CLASSIFIERS_MASK:I
        //    86: ior            
        //    87: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.TYPE_ALIASES_MASK:I
        //    90: ior            
        //    91: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.CLASSIFIERS_MASK:I
        //    94: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.SINGLETON_CLASSIFIERS_MASK:I
        //    97: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.FUNCTIONS_MASK:I
        //   100: ior            
        //   101: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.VARIABLES_MASK:I
        //   104: ior            
        //   105: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.VALUES_MASK:I
        //   108: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.FUNCTIONS_MASK:I
        //   111: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.VARIABLES_MASK:I
        //   114: ior            
        //   115: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.CALLABLES_MASK:I
        //   118: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;
        //   121: dup            
        //   122: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.ALL_KINDS_MASK:I
        //   125: aconst_null    
        //   126: iconst_2       
        //   127: aconst_null    
        //   128: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.<init>:(ILjava/util/List;ILxyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/DefaultConstructorMarker;)V
        //   131: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.ALL:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;
        //   134: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;
        //   137: dup            
        //   138: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.CALLABLES_MASK:I
        //   141: aconst_null    
        //   142: iconst_2       
        //   143: aconst_null    
        //   144: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.<init>:(ILjava/util/List;ILxyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/DefaultConstructorMarker;)V
        //   147: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.CALLABLES:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;
        //   150: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;
        //   153: dup            
        //   154: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.NON_SINGLETON_CLASSIFIERS_MASK:I
        //   157: aconst_null    
        //   158: iconst_2       
        //   159: aconst_null    
        //   160: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.<init>:(ILjava/util/List;ILxyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/DefaultConstructorMarker;)V
        //   163: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.NON_SINGLETON_CLASSIFIERS:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;
        //   166: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;
        //   169: dup            
        //   170: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.SINGLETON_CLASSIFIERS_MASK:I
        //   173: aconst_null    
        //   174: iconst_2       
        //   175: aconst_null    
        //   176: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.<init>:(ILjava/util/List;ILxyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/DefaultConstructorMarker;)V
        //   179: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.SINGLETON_CLASSIFIERS:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;
        //   182: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;
        //   185: dup            
        //   186: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.TYPE_ALIASES_MASK:I
        //   189: aconst_null    
        //   190: iconst_2       
        //   191: aconst_null    
        //   192: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.<init>:(ILjava/util/List;ILxyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/DefaultConstructorMarker;)V
        //   195: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.TYPE_ALIASES:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;
        //   198: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;
        //   201: dup            
        //   202: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.CLASSIFIERS_MASK:I
        //   205: aconst_null    
        //   206: iconst_2       
        //   207: aconst_null    
        //   208: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.<init>:(ILjava/util/List;ILxyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/DefaultConstructorMarker;)V
        //   211: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.CLASSIFIERS:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;
        //   214: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;
        //   217: dup            
        //   218: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.PACKAGES_MASK:I
        //   221: aconst_null    
        //   222: iconst_2       
        //   223: aconst_null    
        //   224: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.<init>:(ILjava/util/List;ILxyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/DefaultConstructorMarker;)V
        //   227: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.PACKAGES:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;
        //   230: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;
        //   233: dup            
        //   234: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.FUNCTIONS_MASK:I
        //   237: aconst_null    
        //   238: iconst_2       
        //   239: aconst_null    
        //   240: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.<init>:(ILjava/util/List;ILxyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/DefaultConstructorMarker;)V
        //   243: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.FUNCTIONS:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;
        //   246: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;
        //   249: dup            
        //   250: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.VARIABLES_MASK:I
        //   253: aconst_null    
        //   254: iconst_2       
        //   255: aconst_null    
        //   256: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.<init>:(ILjava/util/List;ILxyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/DefaultConstructorMarker;)V
        //   259: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.VARIABLES:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;
        //   262: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;
        //   265: dup            
        //   266: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.VALUES_MASK:I
        //   269: aconst_null    
        //   270: iconst_2       
        //   271: aconst_null    
        //   272: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.<init>:(ILjava/util/List;ILxyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/DefaultConstructorMarker;)V
        //   275: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.VALUES:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;
        //   278: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion;
        //   281: astore_0        /* this_$iv */
        //   282: iconst_0       
        //   283: istore_1        /* $i$f$staticFields */
        //   284: ldc             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;.class
        //   286: invokevirtual   java/lang/Class.getFields:()[Ljava/lang/reflect/Field;
        //   289: dup            
        //   290: ldc_w           "getFields(...)"
        //   293: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   296: checkcast       [Ljava/lang/Object;
        //   299: astore_2        /* $this$filter$iv$iv */
        //   300: iconst_0       
        //   301: istore_3        /* $i$f$filter */
        //   302: aload_2         /* $this$filter$iv$iv */
        //   303: astore          4
        //   305: new             Ljava/util/ArrayList;
        //   308: dup            
        //   309: invokespecial   java/util/ArrayList.<init>:()V
        //   312: checkcast       Ljava/util/Collection;
        //   315: astore          destination$iv$iv$iv
        //   317: iconst_0       
        //   318: istore          $i$f$filterTo
        //   320: iconst_0       
        //   321: istore          7
        //   323: aload           $this$filterTo$iv$iv$iv
        //   325: arraylength    
        //   326: istore          8
        //   328: iload           7
        //   330: iload           8
        //   332: if_icmpge       379
        //   335: aload           $this$filterTo$iv$iv$iv
        //   337: iload           7
        //   339: aaload         
        //   340: astore          element$iv$iv$iv
        //   342: aload           element$iv$iv$iv
        //   344: checkcast       Ljava/lang/reflect/Field;
        //   347: astore          it$iv
        //   349: iconst_0       
        //   350: istore          $i$a$-filter-DescriptorKindFilter$Companion$staticFields$1$iv
        //   352: aload           it$iv
        //   354: invokevirtual   java/lang/reflect/Field.getModifiers:()I
        //   357: invokestatic    java/lang/reflect/Modifier.isStatic:(I)Z
        //   360: ifeq            373
        //   363: aload           destination$iv$iv$iv
        //   365: aload           element$iv$iv$iv
        //   367: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   372: pop            
        //   373: iinc            7, 1
        //   376: goto            328
        //   379: aload           destination$iv$iv$iv
        //   381: checkcast       Ljava/util/List;
        //   384: nop            
        //   385: nop            
        //   386: checkcast       Ljava/lang/Iterable;
        //   389: astore_0       
        //   390: nop            
        //   391: iconst_0       
        //   392: istore_1        /* $i$f$mapNotNull */
        //   393: aload_0         /* $this$mapNotNull$iv */
        //   394: astore_2       
        //   395: new             Ljava/util/ArrayList;
        //   398: dup            
        //   399: invokespecial   java/util/ArrayList.<init>:()V
        //   402: checkcast       Ljava/util/Collection;
        //   405: astore_3        /* destination$iv$iv */
        //   406: iconst_0       
        //   407: istore          $i$f$mapNotNullTo
        //   409: aload_2         /* $this$mapNotNullTo$iv$iv */
        //   410: astore          $this$forEach$iv$iv$iv
        //   412: iconst_0       
        //   413: istore          $i$f$forEach
        //   415: aload           $this$forEach$iv$iv$iv
        //   417: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   422: astore          7
        //   424: aload           7
        //   426: invokeinterface java/util/Iterator.hasNext:()Z
        //   431: ifeq            546
        //   434: aload           7
        //   436: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   441: astore          element$iv$iv$iv
        //   443: aload           element$iv$iv$iv
        //   445: astore          element$iv$iv
        //   447: iconst_0       
        //   448: istore          $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv
        //   450: aload           element$iv$iv
        //   452: checkcast       Ljava/lang/reflect/Field;
        //   455: astore          field
        //   457: iconst_0       
        //   458: istore          $i$a$-mapNotNull-DescriptorKindFilter$Companion$DEBUG_PREDEFINED_FILTERS_MASK_NAMES$1
        //   460: aload           field
        //   462: aconst_null    
        //   463: invokevirtual   java/lang/reflect/Field.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   466: astore          13
        //   468: aload           13
        //   470: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;
        //   473: ifeq            484
        //   476: aload           13
        //   478: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;
        //   481: goto            485
        //   484: aconst_null    
        //   485: astore          filter
        //   487: aload           filter
        //   489: ifnull          519
        //   492: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion$MaskToName;
        //   495: dup            
        //   496: aload           filter
        //   498: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.kindMask:I
        //   501: aload           field
        //   503: invokevirtual   java/lang/reflect/Field.getName:()Ljava/lang/String;
        //   506: dup            
        //   507: ldc_w           "getName(...)"
        //   510: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   513: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion$MaskToName.<init>:(ILjava/lang/String;)V
        //   516: goto            520
        //   519: aconst_null    
        //   520: dup            
        //   521: ifnull          541
        //   524: astore          it$iv$iv
        //   526: iconst_0       
        //   527: istore          $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv
        //   529: aload_3         /* destination$iv$iv */
        //   530: aload           it$iv$iv
        //   532: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   537: pop            
        //   538: goto            542
        //   541: pop            
        //   542: nop            
        //   543: goto            424
        //   546: nop            
        //   547: aload_3         /* destination$iv$iv */
        //   548: checkcast       Ljava/util/List;
        //   551: nop            
        //   552: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.DEBUG_PREDEFINED_FILTERS_MASK_NAMES:Ljava/util/List;
        //   555: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion;
        //   558: astore_0        /* this_$iv */
        //   559: iconst_0       
        //   560: istore_1        /* $i$f$staticFields */
        //   561: ldc             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;.class
        //   563: invokevirtual   java/lang/Class.getFields:()[Ljava/lang/reflect/Field;
        //   566: dup            
        //   567: ldc_w           "getFields(...)"
        //   570: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   573: checkcast       [Ljava/lang/Object;
        //   576: astore_2        /* $this$filter$iv$iv */
        //   577: iconst_0       
        //   578: istore_3        /* $i$f$filter */
        //   579: aload_2         /* $this$filter$iv$iv */
        //   580: astore          4
        //   582: new             Ljava/util/ArrayList;
        //   585: dup            
        //   586: invokespecial   java/util/ArrayList.<init>:()V
        //   589: checkcast       Ljava/util/Collection;
        //   592: astore          destination$iv$iv$iv
        //   594: iconst_0       
        //   595: istore          $i$f$filterTo
        //   597: iconst_0       
        //   598: istore          7
        //   600: aload           $this$filterTo$iv$iv$iv
        //   602: arraylength    
        //   603: istore          8
        //   605: iload           7
        //   607: iload           8
        //   609: if_icmpge       656
        //   612: aload           $this$filterTo$iv$iv$iv
        //   614: iload           7
        //   616: aaload         
        //   617: astore          element$iv$iv$iv
        //   619: aload           element$iv$iv$iv
        //   621: checkcast       Ljava/lang/reflect/Field;
        //   624: astore          it$iv
        //   626: iconst_0       
        //   627: istore          $i$a$-filter-DescriptorKindFilter$Companion$staticFields$1$iv
        //   629: aload           it$iv
        //   631: invokevirtual   java/lang/reflect/Field.getModifiers:()I
        //   634: invokestatic    java/lang/reflect/Modifier.isStatic:(I)Z
        //   637: ifeq            650
        //   640: aload           destination$iv$iv$iv
        //   642: aload           element$iv$iv$iv
        //   644: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   649: pop            
        //   650: iinc            7, 1
        //   653: goto            605
        //   656: aload           destination$iv$iv$iv
        //   658: checkcast       Ljava/util/List;
        //   661: nop            
        //   662: nop            
        //   663: checkcast       Ljava/lang/Iterable;
        //   666: astore_0       
        //   667: nop            
        //   668: iconst_0       
        //   669: istore_1        /* $i$f$filter */
        //   670: aload_0         /* $this$filter$iv */
        //   671: astore_2       
        //   672: new             Ljava/util/ArrayList;
        //   675: dup            
        //   676: invokespecial   java/util/ArrayList.<init>:()V
        //   679: checkcast       Ljava/util/Collection;
        //   682: astore_3        /* destination$iv$iv */
        //   683: iconst_0       
        //   684: istore          $i$f$filterTo
        //   686: aload_2         /* $this$filterTo$iv$iv */
        //   687: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   692: astore          5
        //   694: aload           5
        //   696: invokeinterface java/util/Iterator.hasNext:()Z
        //   701: ifeq            749
        //   704: aload           5
        //   706: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   711: astore          element$iv$iv
        //   713: aload           element$iv$iv
        //   715: checkcast       Ljava/lang/reflect/Field;
        //   718: astore          it
        //   720: iconst_0       
        //   721: istore          $i$a$-filter-DescriptorKindFilter$Companion$DEBUG_MASK_BIT_NAMES$1
        //   723: aload           it
        //   725: invokevirtual   java/lang/reflect/Field.getType:()Ljava/lang/Class;
        //   728: getstatic       java/lang/Integer.TYPE:Ljava/lang/Class;
        //   731: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //   734: ifeq            694
        //   737: aload_3         /* destination$iv$iv */
        //   738: aload           element$iv$iv
        //   740: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   745: pop            
        //   746: goto            694
        //   749: aload_3         /* destination$iv$iv */
        //   750: checkcast       Ljava/util/List;
        //   753: nop            
        //   754: checkcast       Ljava/lang/Iterable;
        //   757: astore_0       
        //   758: nop            
        //   759: iconst_0       
        //   760: istore_1        /* $i$f$mapNotNull */
        //   761: aload_0         /* $this$mapNotNull$iv */
        //   762: astore_2       
        //   763: new             Ljava/util/ArrayList;
        //   766: dup            
        //   767: invokespecial   java/util/ArrayList.<init>:()V
        //   770: checkcast       Ljava/util/Collection;
        //   773: astore_3        /* destination$iv$iv */
        //   774: iconst_0       
        //   775: istore          $i$f$mapNotNullTo
        //   777: aload_2         /* $this$mapNotNullTo$iv$iv */
        //   778: astore          $this$forEach$iv$iv$iv
        //   780: iconst_0       
        //   781: istore          $i$f$forEach
        //   783: aload           $this$forEach$iv$iv$iv
        //   785: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   790: astore          7
        //   792: aload           7
        //   794: invokeinterface java/util/Iterator.hasNext:()Z
        //   799: ifeq            923
        //   802: aload           7
        //   804: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   809: astore          element$iv$iv$iv
        //   811: aload           element$iv$iv$iv
        //   813: astore          element$iv$iv
        //   815: iconst_0       
        //   816: istore          $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv
        //   818: aload           element$iv$iv
        //   820: checkcast       Ljava/lang/reflect/Field;
        //   823: astore          field
        //   825: iconst_0       
        //   826: istore          $i$a$-mapNotNull-DescriptorKindFilter$Companion$DEBUG_MASK_BIT_NAMES$2
        //   828: aload           field
        //   830: aconst_null    
        //   831: invokevirtual   java/lang/reflect/Field.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   834: dup            
        //   835: ldc_w           "null cannot be cast to non-null type kotlin.Int"
        //   838: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   841: checkcast       Ljava/lang/Integer;
        //   844: invokevirtual   java/lang/Integer.intValue:()I
        //   847: istore          mask
        //   849: iload           mask
        //   851: iload           mask
        //   853: iload           mask
        //   855: ineg           
        //   856: iand           
        //   857: if_icmpne       864
        //   860: iconst_1       
        //   861: goto            865
        //   864: iconst_0       
        //   865: istore          isOneBitMask
        //   867: iload           isOneBitMask
        //   869: ifeq            896
        //   872: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion$MaskToName;
        //   875: dup            
        //   876: iload           mask
        //   878: aload           field
        //   880: invokevirtual   java/lang/reflect/Field.getName:()Ljava/lang/String;
        //   883: dup            
        //   884: ldc_w           "getName(...)"
        //   887: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   890: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion$MaskToName.<init>:(ILjava/lang/String;)V
        //   893: goto            897
        //   896: aconst_null    
        //   897: dup            
        //   898: ifnull          918
        //   901: astore          it$iv$iv
        //   903: iconst_0       
        //   904: istore          $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv
        //   906: aload_3         /* destination$iv$iv */
        //   907: aload           it$iv$iv
        //   909: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   914: pop            
        //   915: goto            919
        //   918: pop            
        //   919: nop            
        //   920: goto            792
        //   923: nop            
        //   924: aload_3         /* destination$iv$iv */
        //   925: checkcast       Ljava/util/List;
        //   928: nop            
        //   929: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.DEBUG_MASK_BIT_NAMES:Ljava/util/List;
        //   932: return         
        //    StackMapTable: 00 18 FF 01 48 00 09 00 00 00 00 07 01 23 07 00 8A 00 01 01 00 00 2C FF 00 05 00 06 00 00 00 00 00 07 00 8A 00 00 FF 00 2C 00 08 00 00 00 07 00 8A 00 00 00 07 00 4B 00 00 FF 00 3B 00 0C 00 00 00 07 00 8A 00 00 00 07 00 4B 00 00 00 07 01 25 00 00 40 07 00 02 FF 00 21 00 08 00 00 00 07 00 8A 00 00 00 07 00 4B 00 00 40 07 00 12 54 07 00 12 00 FF 00 03 00 04 00 00 00 07 00 8A 00 00 FF 00 3A 00 09 00 00 00 00 07 01 23 07 00 8A 00 01 01 00 00 2C FF 00 05 00 06 00 00 00 00 00 07 00 8A 00 00 FF 00 25 00 06 00 00 00 07 00 8A 00 07 00 4B 00 00 F9 00 36 FF 00 2A 00 08 00 00 00 07 00 8A 00 00 00 07 00 4B 00 00 FF 00 47 00 0E 00 00 00 07 00 8A 00 00 00 07 00 4B 00 00 00 07 01 25 00 01 00 00 40 01 FF 00 1E 00 08 00 00 00 07 00 8A 00 00 00 07 00 4B 00 00 40 07 00 12 54 07 00 12 00 FF 00 03 00 04 00 00 00 07 00 8A 00 00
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
    
    @SourceDebugExtension({ "SMAP\nMemberScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MemberScope.kt\norg/jetbrains/kotlin/resolve/scopes/DescriptorKindFilter$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,261:1\n1#2:262\n3829#3:263\n4344#3,2:264\n*S KotlinDebug\n*F\n+ 1 MemberScope.kt\norg/jetbrains/kotlin/resolve/scopes/DescriptorKindFilter$Companion\n*L\n210#1:263\n210#1:264,2\n*E\n" })
    public static final class Companion
    {
        private Companion() {
        }
        
        private final int nextMask() {
            final int $this$nextMask_u24lambda_u240 = DescriptorKindFilter.access$getNextMaskValue$cp();
            final int n = 0;
            final Companion companion = DescriptorKindFilter.Companion;
            DescriptorKindFilter.access$setNextMaskValue$cp(DescriptorKindFilter.access$getNextMaskValue$cp() << 1);
            return $this$nextMask_u24lambda_u240;
        }
        
        public final int getNON_SINGLETON_CLASSIFIERS_MASK() {
            return DescriptorKindFilter.access$getNON_SINGLETON_CLASSIFIERS_MASK$cp();
        }
        
        public final int getSINGLETON_CLASSIFIERS_MASK() {
            return DescriptorKindFilter.access$getSINGLETON_CLASSIFIERS_MASK$cp();
        }
        
        public final int getTYPE_ALIASES_MASK() {
            return DescriptorKindFilter.access$getTYPE_ALIASES_MASK$cp();
        }
        
        public final int getPACKAGES_MASK() {
            return DescriptorKindFilter.access$getPACKAGES_MASK$cp();
        }
        
        public final int getFUNCTIONS_MASK() {
            return DescriptorKindFilter.access$getFUNCTIONS_MASK$cp();
        }
        
        public final int getVARIABLES_MASK() {
            return DescriptorKindFilter.access$getVARIABLES_MASK$cp();
        }
        
        public final int getALL_KINDS_MASK() {
            return DescriptorKindFilter.access$getALL_KINDS_MASK$cp();
        }
        
        public final int getCLASSIFIERS_MASK() {
            return DescriptorKindFilter.access$getCLASSIFIERS_MASK$cp();
        }
        
        private static final class MaskToName
        {
            private final int mask;
            @NotNull
            private final String name;
            
            public MaskToName(final int mask, @NotNull final String name) {
                Intrinsics.checkNotNullParameter(name, "name");
                this.mask = mask;
                this.name = name;
            }
            
            public final int getMask() {
                return this.mask;
            }
            
            @NotNull
            public final String getName() {
                return this.name;
            }
        }
    }
}
