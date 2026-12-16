// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.enums.EnumEntries;
import java.util.Map;
import java.util.List;
import java.util.Set;
import java.util.HashMap;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nKotlinTarget.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KotlinTarget.kt\norg/jetbrains/kotlin/descriptors/annotations/KotlinTarget\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,140:1\n774#2:141\n865#2,2:142\n*S KotlinDebug\n*F\n+ 1 KotlinTarget.kt\norg/jetbrains/kotlin/descriptors/annotations/KotlinTarget\n*L\n81#1:141\n81#1:142,2\n*E\n" })
public enum KotlinTarget
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final String description;
    private final boolean isDefault;
    @NotNull
    private static final HashMap<String, KotlinTarget> map;
    @NotNull
    private static final Set<KotlinTarget> DEFAULT_TARGET_SET;
    @NotNull
    private static final Set<KotlinTarget> ALL_TARGET_SET;
    @NotNull
    private static final List<KotlinTarget> ANNOTATION_CLASS_LIST;
    @NotNull
    private static final List<KotlinTarget> LOCAL_CLASS_LIST;
    @NotNull
    private static final List<KotlinTarget> CLASS_LIST;
    @NotNull
    private static final List<KotlinTarget> COMPANION_OBJECT_LIST;
    @NotNull
    private static final List<KotlinTarget> OBJECT_LIST;
    @NotNull
    private static final List<KotlinTarget> INTERFACE_LIST;
    @NotNull
    private static final List<KotlinTarget> ENUM_LIST;
    @NotNull
    private static final List<KotlinTarget> ENUM_ENTRY_LIST;
    @NotNull
    private static final List<KotlinTarget> PROPERTY_SETTER_LIST;
    @NotNull
    private static final List<KotlinTarget> PROPERTY_GETTER_LIST;
    @NotNull
    private static final List<KotlinTarget> FUNCTION_LIST;
    @NotNull
    private static final List<KotlinTarget> FILE_LIST;
    @NotNull
    private static final Map<AnnotationUseSiteTarget, KotlinTarget> USE_SITE_MAPPING;
    public static final enum KotlinTarget CLASS;
    public static final enum KotlinTarget ANNOTATION_CLASS;
    public static final enum KotlinTarget TYPE_PARAMETER;
    public static final enum KotlinTarget PROPERTY;
    public static final enum KotlinTarget FIELD;
    public static final enum KotlinTarget LOCAL_VARIABLE;
    public static final enum KotlinTarget VALUE_PARAMETER;
    public static final enum KotlinTarget CONSTRUCTOR;
    public static final enum KotlinTarget FUNCTION;
    public static final enum KotlinTarget PROPERTY_GETTER;
    public static final enum KotlinTarget PROPERTY_SETTER;
    public static final enum KotlinTarget TYPE;
    public static final enum KotlinTarget EXPRESSION;
    public static final enum KotlinTarget FILE;
    public static final enum KotlinTarget TYPEALIAS;
    public static final enum KotlinTarget TYPE_PROJECTION;
    public static final enum KotlinTarget STAR_PROJECTION;
    public static final enum KotlinTarget PROPERTY_PARAMETER;
    public static final enum KotlinTarget CLASS_ONLY;
    public static final enum KotlinTarget OBJECT;
    public static final enum KotlinTarget STANDALONE_OBJECT;
    public static final enum KotlinTarget COMPANION_OBJECT;
    public static final enum KotlinTarget INTERFACE;
    public static final enum KotlinTarget ENUM_CLASS;
    public static final enum KotlinTarget ENUM_ENTRY;
    public static final enum KotlinTarget LOCAL_CLASS;
    public static final enum KotlinTarget LOCAL_FUNCTION;
    public static final enum KotlinTarget MEMBER_FUNCTION;
    public static final enum KotlinTarget TOP_LEVEL_FUNCTION;
    public static final enum KotlinTarget MEMBER_PROPERTY;
    public static final enum KotlinTarget MEMBER_PROPERTY_WITH_BACKING_FIELD;
    public static final enum KotlinTarget MEMBER_PROPERTY_WITH_DELEGATE;
    public static final enum KotlinTarget MEMBER_PROPERTY_WITHOUT_FIELD_OR_DELEGATE;
    public static final enum KotlinTarget TOP_LEVEL_PROPERTY;
    public static final enum KotlinTarget TOP_LEVEL_PROPERTY_WITH_BACKING_FIELD;
    public static final enum KotlinTarget TOP_LEVEL_PROPERTY_WITH_DELEGATE;
    public static final enum KotlinTarget TOP_LEVEL_PROPERTY_WITHOUT_FIELD_OR_DELEGATE;
    public static final enum KotlinTarget BACKING_FIELD;
    public static final enum KotlinTarget INITIALIZER;
    public static final enum KotlinTarget DESTRUCTURING_DECLARATION;
    public static final enum KotlinTarget LAMBDA_EXPRESSION;
    public static final enum KotlinTarget ANONYMOUS_FUNCTION;
    public static final enum KotlinTarget OBJECT_LITERAL;
    private static final /* synthetic */ EnumEntries $ENTRIES;
    
    private KotlinTarget(final String description, final boolean isDefault) {
        this.description = description;
        this.isDefault = isDefault;
    }
    
    @NotNull
    public static EnumEntries<KotlinTarget> getEntries() {
        return KotlinTarget.$ENTRIES;
    }
    
    static {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: dup            
        //     4: ldc             "CLASS"
        //     6: iconst_0       
        //     7: ldc             "class"
        //     9: iconst_0       
        //    10: iconst_2       
        //    11: aconst_null    
        //    12: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.<init>:(Ljava/lang/String;ILjava/lang/String;ZILxyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/DefaultConstructorMarker;)V
        //    15: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.CLASS:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //    18: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //    21: dup            
        //    22: ldc             "ANNOTATION_CLASS"
        //    24: iconst_1       
        //    25: ldc             "annotation class"
        //    27: iconst_0       
        //    28: iconst_2       
        //    29: aconst_null    
        //    30: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.<init>:(Ljava/lang/String;ILjava/lang/String;ZILxyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/DefaultConstructorMarker;)V
        //    33: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.ANNOTATION_CLASS:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //    36: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //    39: dup            
        //    40: ldc             "TYPE_PARAMETER"
        //    42: iconst_2       
        //    43: ldc             "type parameter"
        //    45: iconst_0       
        //    46: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.<init>:(Ljava/lang/String;ILjava/lang/String;Z)V
        //    49: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.TYPE_PARAMETER:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //    52: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //    55: dup            
        //    56: ldc             "PROPERTY"
        //    58: iconst_3       
        //    59: ldc             "property"
        //    61: iconst_0       
        //    62: iconst_2       
        //    63: aconst_null    
        //    64: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.<init>:(Ljava/lang/String;ILjava/lang/String;ZILxyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/DefaultConstructorMarker;)V
        //    67: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.PROPERTY:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //    70: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //    73: dup            
        //    74: ldc             "FIELD"
        //    76: iconst_4       
        //    77: ldc             "field"
        //    79: iconst_0       
        //    80: iconst_2       
        //    81: aconst_null    
        //    82: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.<init>:(Ljava/lang/String;ILjava/lang/String;ZILxyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/DefaultConstructorMarker;)V
        //    85: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.FIELD:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //    88: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //    91: dup            
        //    92: ldc             "LOCAL_VARIABLE"
        //    94: iconst_5       
        //    95: ldc             "local variable"
        //    97: iconst_0       
        //    98: iconst_2       
        //    99: aconst_null    
        //   100: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.<init>:(Ljava/lang/String;ILjava/lang/String;ZILxyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/DefaultConstructorMarker;)V
        //   103: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.LOCAL_VARIABLE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   106: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   109: dup            
        //   110: ldc             "VALUE_PARAMETER"
        //   112: bipush          6
        //   114: ldc             "value parameter"
        //   116: iconst_0       
        //   117: iconst_2       
        //   118: aconst_null    
        //   119: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.<init>:(Ljava/lang/String;ILjava/lang/String;ZILxyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/DefaultConstructorMarker;)V
        //   122: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.VALUE_PARAMETER:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   125: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   128: dup            
        //   129: ldc             "CONSTRUCTOR"
        //   131: bipush          7
        //   133: ldc             "constructor"
        //   135: iconst_0       
        //   136: iconst_2       
        //   137: aconst_null    
        //   138: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.<init>:(Ljava/lang/String;ILjava/lang/String;ZILxyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/DefaultConstructorMarker;)V
        //   141: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.CONSTRUCTOR:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   144: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   147: dup            
        //   148: ldc             "FUNCTION"
        //   150: bipush          8
        //   152: ldc             "function"
        //   154: iconst_0       
        //   155: iconst_2       
        //   156: aconst_null    
        //   157: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.<init>:(Ljava/lang/String;ILjava/lang/String;ZILxyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/DefaultConstructorMarker;)V
        //   160: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.FUNCTION:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   163: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   166: dup            
        //   167: ldc             "PROPERTY_GETTER"
        //   169: bipush          9
        //   171: ldc             "getter"
        //   173: iconst_0       
        //   174: iconst_2       
        //   175: aconst_null    
        //   176: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.<init>:(Ljava/lang/String;ILjava/lang/String;ZILxyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/DefaultConstructorMarker;)V
        //   179: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.PROPERTY_GETTER:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   182: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   185: dup            
        //   186: ldc             "PROPERTY_SETTER"
        //   188: bipush          10
        //   190: ldc             "setter"
        //   192: iconst_0       
        //   193: iconst_2       
        //   194: aconst_null    
        //   195: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.<init>:(Ljava/lang/String;ILjava/lang/String;ZILxyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/DefaultConstructorMarker;)V
        //   198: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.PROPERTY_SETTER:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   201: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   204: dup            
        //   205: ldc             "TYPE"
        //   207: bipush          11
        //   209: ldc             "type usage"
        //   211: iconst_0       
        //   212: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.<init>:(Ljava/lang/String;ILjava/lang/String;Z)V
        //   215: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.TYPE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   218: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   221: dup            
        //   222: ldc_w           "EXPRESSION"
        //   225: bipush          12
        //   227: ldc_w           "expression"
        //   230: iconst_0       
        //   231: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.<init>:(Ljava/lang/String;ILjava/lang/String;Z)V
        //   234: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.EXPRESSION:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   237: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   240: dup            
        //   241: ldc_w           "FILE"
        //   244: bipush          13
        //   246: ldc_w           "file"
        //   249: iconst_0       
        //   250: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.<init>:(Ljava/lang/String;ILjava/lang/String;Z)V
        //   253: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.FILE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   256: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   259: dup            
        //   260: ldc_w           "TYPEALIAS"
        //   263: bipush          14
        //   265: ldc_w           "typealias"
        //   268: iconst_0       
        //   269: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.<init>:(Ljava/lang/String;ILjava/lang/String;Z)V
        //   272: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.TYPEALIAS:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   275: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   278: dup            
        //   279: ldc_w           "TYPE_PROJECTION"
        //   282: bipush          15
        //   284: ldc_w           "type projection"
        //   287: iconst_0       
        //   288: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.<init>:(Ljava/lang/String;ILjava/lang/String;Z)V
        //   291: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.TYPE_PROJECTION:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   294: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   297: dup            
        //   298: ldc_w           "STAR_PROJECTION"
        //   301: bipush          16
        //   303: ldc_w           "star projection"
        //   306: iconst_0       
        //   307: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.<init>:(Ljava/lang/String;ILjava/lang/String;Z)V
        //   310: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.STAR_PROJECTION:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   313: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   316: dup            
        //   317: ldc_w           "PROPERTY_PARAMETER"
        //   320: bipush          17
        //   322: ldc_w           "property constructor parameter"
        //   325: iconst_0       
        //   326: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.<init>:(Ljava/lang/String;ILjava/lang/String;Z)V
        //   329: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.PROPERTY_PARAMETER:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   332: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   335: dup            
        //   336: ldc_w           "CLASS_ONLY"
        //   339: bipush          18
        //   341: ldc             "class"
        //   343: iconst_0       
        //   344: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.<init>:(Ljava/lang/String;ILjava/lang/String;Z)V
        //   347: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.CLASS_ONLY:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   350: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   353: dup            
        //   354: ldc_w           "OBJECT"
        //   357: bipush          19
        //   359: ldc_w           "object"
        //   362: iconst_0       
        //   363: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.<init>:(Ljava/lang/String;ILjava/lang/String;Z)V
        //   366: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.OBJECT:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   369: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   372: dup            
        //   373: ldc_w           "STANDALONE_OBJECT"
        //   376: bipush          20
        //   378: ldc_w           "standalone object"
        //   381: iconst_0       
        //   382: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.<init>:(Ljava/lang/String;ILjava/lang/String;Z)V
        //   385: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.STANDALONE_OBJECT:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   388: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   391: dup            
        //   392: ldc_w           "COMPANION_OBJECT"
        //   395: bipush          21
        //   397: ldc_w           "companion object"
        //   400: iconst_0       
        //   401: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.<init>:(Ljava/lang/String;ILjava/lang/String;Z)V
        //   404: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.COMPANION_OBJECT:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   407: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   410: dup            
        //   411: ldc_w           "INTERFACE"
        //   414: bipush          22
        //   416: ldc_w           "interface"
        //   419: iconst_0       
        //   420: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.<init>:(Ljava/lang/String;ILjava/lang/String;Z)V
        //   423: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.INTERFACE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   426: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   429: dup            
        //   430: ldc_w           "ENUM_CLASS"
        //   433: bipush          23
        //   435: ldc_w           "enum class"
        //   438: iconst_0       
        //   439: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.<init>:(Ljava/lang/String;ILjava/lang/String;Z)V
        //   442: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.ENUM_CLASS:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   445: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   448: dup            
        //   449: ldc_w           "ENUM_ENTRY"
        //   452: bipush          24
        //   454: ldc_w           "enum entry"
        //   457: iconst_0       
        //   458: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.<init>:(Ljava/lang/String;ILjava/lang/String;Z)V
        //   461: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.ENUM_ENTRY:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   464: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   467: dup            
        //   468: ldc_w           "LOCAL_CLASS"
        //   471: bipush          25
        //   473: ldc_w           "local class"
        //   476: iconst_0       
        //   477: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.<init>:(Ljava/lang/String;ILjava/lang/String;Z)V
        //   480: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.LOCAL_CLASS:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   483: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   486: dup            
        //   487: ldc_w           "LOCAL_FUNCTION"
        //   490: bipush          26
        //   492: ldc_w           "local function"
        //   495: iconst_0       
        //   496: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.<init>:(Ljava/lang/String;ILjava/lang/String;Z)V
        //   499: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.LOCAL_FUNCTION:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   502: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   505: dup            
        //   506: ldc_w           "MEMBER_FUNCTION"
        //   509: bipush          27
        //   511: ldc_w           "member function"
        //   514: iconst_0       
        //   515: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.<init>:(Ljava/lang/String;ILjava/lang/String;Z)V
        //   518: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.MEMBER_FUNCTION:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   521: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   524: dup            
        //   525: ldc_w           "TOP_LEVEL_FUNCTION"
        //   528: bipush          28
        //   530: ldc_w           "top level function"
        //   533: iconst_0       
        //   534: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.<init>:(Ljava/lang/String;ILjava/lang/String;Z)V
        //   537: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.TOP_LEVEL_FUNCTION:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   540: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   543: dup            
        //   544: ldc_w           "MEMBER_PROPERTY"
        //   547: bipush          29
        //   549: ldc_w           "member property"
        //   552: iconst_0       
        //   553: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.<init>:(Ljava/lang/String;ILjava/lang/String;Z)V
        //   556: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.MEMBER_PROPERTY:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   559: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   562: dup            
        //   563: ldc_w           "MEMBER_PROPERTY_WITH_BACKING_FIELD"
        //   566: bipush          30
        //   568: ldc_w           "member property with backing field"
        //   571: iconst_0       
        //   572: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.<init>:(Ljava/lang/String;ILjava/lang/String;Z)V
        //   575: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.MEMBER_PROPERTY_WITH_BACKING_FIELD:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   578: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   581: dup            
        //   582: ldc_w           "MEMBER_PROPERTY_WITH_DELEGATE"
        //   585: bipush          31
        //   587: ldc_w           "member property with delegate"
        //   590: iconst_0       
        //   591: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.<init>:(Ljava/lang/String;ILjava/lang/String;Z)V
        //   594: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.MEMBER_PROPERTY_WITH_DELEGATE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   597: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   600: dup            
        //   601: ldc_w           "MEMBER_PROPERTY_WITHOUT_FIELD_OR_DELEGATE"
        //   604: bipush          32
        //   606: ldc_w           "member property without backing field or delegate"
        //   609: iconst_0       
        //   610: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.<init>:(Ljava/lang/String;ILjava/lang/String;Z)V
        //   613: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.MEMBER_PROPERTY_WITHOUT_FIELD_OR_DELEGATE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   616: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   619: dup            
        //   620: ldc_w           "TOP_LEVEL_PROPERTY"
        //   623: bipush          33
        //   625: ldc_w           "top level property"
        //   628: iconst_0       
        //   629: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.<init>:(Ljava/lang/String;ILjava/lang/String;Z)V
        //   632: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.TOP_LEVEL_PROPERTY:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   635: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   638: dup            
        //   639: ldc_w           "TOP_LEVEL_PROPERTY_WITH_BACKING_FIELD"
        //   642: bipush          34
        //   644: ldc_w           "top level property with backing field"
        //   647: iconst_0       
        //   648: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.<init>:(Ljava/lang/String;ILjava/lang/String;Z)V
        //   651: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.TOP_LEVEL_PROPERTY_WITH_BACKING_FIELD:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   654: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   657: dup            
        //   658: ldc_w           "TOP_LEVEL_PROPERTY_WITH_DELEGATE"
        //   661: bipush          35
        //   663: ldc_w           "top level property with delegate"
        //   666: iconst_0       
        //   667: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.<init>:(Ljava/lang/String;ILjava/lang/String;Z)V
        //   670: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.TOP_LEVEL_PROPERTY_WITH_DELEGATE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   673: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   676: dup            
        //   677: ldc_w           "TOP_LEVEL_PROPERTY_WITHOUT_FIELD_OR_DELEGATE"
        //   680: bipush          36
        //   682: ldc_w           "top level property without backing field or delegate"
        //   685: iconst_0       
        //   686: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.<init>:(Ljava/lang/String;ILjava/lang/String;Z)V
        //   689: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.TOP_LEVEL_PROPERTY_WITHOUT_FIELD_OR_DELEGATE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   692: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   695: dup            
        //   696: ldc_w           "BACKING_FIELD"
        //   699: bipush          37
        //   701: ldc_w           "backing field"
        //   704: iconst_0       
        //   705: iconst_2       
        //   706: aconst_null    
        //   707: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.<init>:(Ljava/lang/String;ILjava/lang/String;ZILxyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/DefaultConstructorMarker;)V
        //   710: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.BACKING_FIELD:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   713: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   716: dup            
        //   717: ldc_w           "INITIALIZER"
        //   720: bipush          38
        //   722: ldc_w           "initializer"
        //   725: iconst_0       
        //   726: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.<init>:(Ljava/lang/String;ILjava/lang/String;Z)V
        //   729: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.INITIALIZER:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   732: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   735: dup            
        //   736: ldc_w           "DESTRUCTURING_DECLARATION"
        //   739: bipush          39
        //   741: ldc_w           "destructuring declaration"
        //   744: iconst_0       
        //   745: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.<init>:(Ljava/lang/String;ILjava/lang/String;Z)V
        //   748: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.DESTRUCTURING_DECLARATION:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   751: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   754: dup            
        //   755: ldc_w           "LAMBDA_EXPRESSION"
        //   758: bipush          40
        //   760: ldc_w           "lambda expression"
        //   763: iconst_0       
        //   764: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.<init>:(Ljava/lang/String;ILjava/lang/String;Z)V
        //   767: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.LAMBDA_EXPRESSION:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   770: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   773: dup            
        //   774: ldc_w           "ANONYMOUS_FUNCTION"
        //   777: bipush          41
        //   779: ldc_w           "anonymous function"
        //   782: iconst_0       
        //   783: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.<init>:(Ljava/lang/String;ILjava/lang/String;Z)V
        //   786: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.ANONYMOUS_FUNCTION:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   789: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   792: dup            
        //   793: ldc_w           "OBJECT_LITERAL"
        //   796: bipush          42
        //   798: ldc_w           "object literal"
        //   801: iconst_0       
        //   802: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.<init>:(Ljava/lang/String;ILjava/lang/String;Z)V
        //   805: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.OBJECT_LITERAL:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   808: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.$values:()[Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   811: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.$VALUES:[Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   814: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.$VALUES:[Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   817: checkcast       [Ljava/lang/Enum;
        //   820: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/enums/EnumEntriesKt.enumEntries:([Ljava/lang/Enum;)Lxyz/jpenilla/announcerplus/lib/kotlin/enums/EnumEntries;
        //   823: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.$ENTRIES:Lxyz/jpenilla/announcerplus/lib/kotlin/enums/EnumEntries;
        //   826: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget$Companion;
        //   829: dup            
        //   830: aconst_null    
        //   831: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget$Companion.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/DefaultConstructorMarker;)V
        //   834: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget$Companion;
        //   837: new             Ljava/util/HashMap;
        //   840: dup            
        //   841: invokespecial   java/util/HashMap.<init>:()V
        //   844: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.map:Ljava/util/HashMap;
        //   847: nop            
        //   848: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.getEntries:()Lxyz/jpenilla/announcerplus/lib/kotlin/enums/EnumEntries;
        //   851: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/enums/EnumEntries.iterator:()Ljava/util/Iterator;
        //   856: astore_0       
        //   857: aload_0        
        //   858: invokeinterface java/util/Iterator.hasNext:()Z
        //   863: ifeq            896
        //   866: aload_0        
        //   867: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   872: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   875: astore_1        /* target */
        //   876: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.map:Ljava/util/HashMap;
        //   879: checkcast       Ljava/util/Map;
        //   882: aload_1         /* target */
        //   883: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.name:()Ljava/lang/String;
        //   886: aload_1         /* target */
        //   887: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   892: pop            
        //   893: goto            857
        //   896: nop            
        //   897: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.getEntries:()Lxyz/jpenilla/announcerplus/lib/kotlin/enums/EnumEntries;
        //   900: checkcast       Ljava/lang/Iterable;
        //   903: astore_0        /* $this$filter$iv */
        //   904: iconst_0       
        //   905: istore_1        /* $i$f$filter */
        //   906: aload_0         /* $this$filter$iv */
        //   907: astore_2       
        //   908: new             Ljava/util/ArrayList;
        //   911: dup            
        //   912: invokespecial   java/util/ArrayList.<init>:()V
        //   915: checkcast       Ljava/util/Collection;
        //   918: astore_3        /* destination$iv$iv */
        //   919: iconst_0       
        //   920: istore          $i$f$filterTo
        //   922: aload_2         /* $this$filterTo$iv$iv */
        //   923: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   928: astore          5
        //   930: aload           5
        //   932: invokeinterface java/util/Iterator.hasNext:()Z
        //   937: ifeq            979
        //   940: aload           5
        //   942: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   947: astore          element$iv$iv
        //   949: aload           element$iv$iv
        //   951: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   954: astore          it
        //   956: iconst_0       
        //   957: istore          $i$a$-filter-KotlinTarget$Companion$DEFAULT_TARGET_SET$1
        //   959: aload           it
        //   961: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.isDefault:Z
        //   964: ifeq            930
        //   967: aload_3         /* destination$iv$iv */
        //   968: aload           element$iv$iv
        //   970: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   975: pop            
        //   976: goto            930
        //   979: aload_3         /* destination$iv$iv */
        //   980: checkcast       Ljava/util/List;
        //   983: nop            
        //   984: checkcast       Ljava/lang/Iterable;
        //   987: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.toSet:(Ljava/lang/Iterable;)Ljava/util/Set;
        //   990: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.DEFAULT_TARGET_SET:Ljava/util/Set;
        //   993: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.getEntries:()Lxyz/jpenilla/announcerplus/lib/kotlin/enums/EnumEntries;
        //   996: checkcast       Ljava/lang/Iterable;
        //   999: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.toSet:(Ljava/lang/Iterable;)Ljava/util/Set;
        //  1002: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.ALL_TARGET_SET:Ljava/util/Set;
        //  1005: iconst_2       
        //  1006: anewarray       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //  1009: astore_0       
        //  1010: aload_0        
        //  1011: iconst_0       
        //  1012: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.ANNOTATION_CLASS:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //  1015: aastore        
        //  1016: aload_0        
        //  1017: iconst_1       
        //  1018: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.CLASS:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //  1021: aastore        
        //  1022: aload_0        
        //  1023: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.listOf:([Ljava/lang/Object;)Ljava/util/List;
        //  1026: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.ANNOTATION_CLASS_LIST:Ljava/util/List;
        //  1029: iconst_2       
        //  1030: anewarray       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //  1033: astore_0       
        //  1034: aload_0        
        //  1035: iconst_0       
        //  1036: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.LOCAL_CLASS:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //  1039: aastore        
        //  1040: aload_0        
        //  1041: iconst_1       
        //  1042: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.CLASS:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //  1045: aastore        
        //  1046: aload_0        
        //  1047: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.listOf:([Ljava/lang/Object;)Ljava/util/List;
        //  1050: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.LOCAL_CLASS_LIST:Ljava/util/List;
        //  1053: iconst_2       
        //  1054: anewarray       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //  1057: astore_0       
        //  1058: aload_0        
        //  1059: iconst_0       
        //  1060: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.CLASS_ONLY:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //  1063: aastore        
        //  1064: aload_0        
        //  1065: iconst_1       
        //  1066: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.CLASS:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //  1069: aastore        
        //  1070: aload_0        
        //  1071: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.listOf:([Ljava/lang/Object;)Ljava/util/List;
        //  1074: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.CLASS_LIST:Ljava/util/List;
        //  1077: iconst_3       
        //  1078: anewarray       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //  1081: astore_0       
        //  1082: aload_0        
        //  1083: iconst_0       
        //  1084: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.COMPANION_OBJECT:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //  1087: aastore        
        //  1088: aload_0        
        //  1089: iconst_1       
        //  1090: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.OBJECT:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //  1093: aastore        
        //  1094: aload_0        
        //  1095: iconst_2       
        //  1096: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.CLASS:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //  1099: aastore        
        //  1100: aload_0        
        //  1101: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.listOf:([Ljava/lang/Object;)Ljava/util/List;
        //  1104: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.COMPANION_OBJECT_LIST:Ljava/util/List;
        //  1107: iconst_3       
        //  1108: anewarray       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //  1111: astore_0       
        //  1112: aload_0        
        //  1113: iconst_0       
        //  1114: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.STANDALONE_OBJECT:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //  1117: aastore        
        //  1118: aload_0        
        //  1119: iconst_1       
        //  1120: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.OBJECT:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //  1123: aastore        
        //  1124: aload_0        
        //  1125: iconst_2       
        //  1126: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.CLASS:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //  1129: aastore        
        //  1130: aload_0        
        //  1131: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.listOf:([Ljava/lang/Object;)Ljava/util/List;
        //  1134: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.OBJECT_LIST:Ljava/util/List;
        //  1137: iconst_2       
        //  1138: anewarray       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //  1141: astore_0       
        //  1142: aload_0        
        //  1143: iconst_0       
        //  1144: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.INTERFACE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //  1147: aastore        
        //  1148: aload_0        
        //  1149: iconst_1       
        //  1150: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.CLASS:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //  1153: aastore        
        //  1154: aload_0        
        //  1155: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.listOf:([Ljava/lang/Object;)Ljava/util/List;
        //  1158: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.INTERFACE_LIST:Ljava/util/List;
        //  1161: iconst_2       
        //  1162: anewarray       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //  1165: astore_0       
        //  1166: aload_0        
        //  1167: iconst_0       
        //  1168: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.ENUM_CLASS:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //  1171: aastore        
        //  1172: aload_0        
        //  1173: iconst_1       
        //  1174: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.CLASS:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //  1177: aastore        
        //  1178: aload_0        
        //  1179: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.listOf:([Ljava/lang/Object;)Ljava/util/List;
        //  1182: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.ENUM_LIST:Ljava/util/List;
        //  1185: iconst_3       
        //  1186: anewarray       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //  1189: astore_0       
        //  1190: aload_0        
        //  1191: iconst_0       
        //  1192: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.ENUM_ENTRY:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //  1195: aastore        
        //  1196: aload_0        
        //  1197: iconst_1       
        //  1198: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.PROPERTY:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //  1201: aastore        
        //  1202: aload_0        
        //  1203: iconst_2       
        //  1204: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.FIELD:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //  1207: aastore        
        //  1208: aload_0        
        //  1209: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.listOf:([Ljava/lang/Object;)Ljava/util/List;
        //  1212: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.ENUM_ENTRY_LIST:Ljava/util/List;
        //  1215: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.PROPERTY_SETTER:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //  1218: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.listOf:(Ljava/lang/Object;)Ljava/util/List;
        //  1221: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.PROPERTY_SETTER_LIST:Ljava/util/List;
        //  1224: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.PROPERTY_GETTER:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //  1227: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.listOf:(Ljava/lang/Object;)Ljava/util/List;
        //  1230: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.PROPERTY_GETTER_LIST:Ljava/util/List;
        //  1233: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.FUNCTION:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //  1236: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.listOf:(Ljava/lang/Object;)Ljava/util/List;
        //  1239: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.FUNCTION_LIST:Ljava/util/List;
        //  1242: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.FILE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //  1245: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.listOf:(Ljava/lang/Object;)Ljava/util/List;
        //  1248: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.FILE_LIST:Ljava/util/List;
        //  1251: bipush          9
        //  1253: anewarray       Lxyz/jpenilla/announcerplus/lib/kotlin/Pair;
        //  1256: astore_0       
        //  1257: aload_0        
        //  1258: iconst_0       
        //  1259: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationUseSiteTarget.CONSTRUCTOR_PARAMETER:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationUseSiteTarget;
        //  1262: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.VALUE_PARAMETER:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //  1265: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/Pair;
        //  1268: aastore        
        //  1269: aload_0        
        //  1270: iconst_1       
        //  1271: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationUseSiteTarget.FIELD:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationUseSiteTarget;
        //  1274: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.FIELD:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //  1277: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/Pair;
        //  1280: aastore        
        //  1281: aload_0        
        //  1282: iconst_2       
        //  1283: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationUseSiteTarget.PROPERTY:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationUseSiteTarget;
        //  1286: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.PROPERTY:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //  1289: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/Pair;
        //  1292: aastore        
        //  1293: aload_0        
        //  1294: iconst_3       
        //  1295: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationUseSiteTarget.FILE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationUseSiteTarget;
        //  1298: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.FILE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //  1301: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/Pair;
        //  1304: aastore        
        //  1305: aload_0        
        //  1306: iconst_4       
        //  1307: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationUseSiteTarget.PROPERTY_GETTER:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationUseSiteTarget;
        //  1310: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.PROPERTY_GETTER:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //  1313: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/Pair;
        //  1316: aastore        
        //  1317: aload_0        
        //  1318: iconst_5       
        //  1319: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationUseSiteTarget.PROPERTY_SETTER:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationUseSiteTarget;
        //  1322: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.PROPERTY_SETTER:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //  1325: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/Pair;
        //  1328: aastore        
        //  1329: aload_0        
        //  1330: bipush          6
        //  1332: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationUseSiteTarget.RECEIVER:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationUseSiteTarget;
        //  1335: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.VALUE_PARAMETER:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //  1338: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/Pair;
        //  1341: aastore        
        //  1342: aload_0        
        //  1343: bipush          7
        //  1345: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationUseSiteTarget.SETTER_PARAMETER:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationUseSiteTarget;
        //  1348: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.VALUE_PARAMETER:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //  1351: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/Pair;
        //  1354: aastore        
        //  1355: aload_0        
        //  1356: bipush          8
        //  1358: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationUseSiteTarget.PROPERTY_DELEGATE_FIELD:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationUseSiteTarget;
        //  1361: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.FIELD:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //  1364: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/Pair;
        //  1367: aastore        
        //  1368: aload_0        
        //  1369: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/MapsKt.mapOf:([Lxyz/jpenilla/announcerplus/lib/kotlin/Pair;)Ljava/util/Map;
        //  1372: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.USE_SITE_MAPPING:Ljava/util/Map;
        //  1375: return         
        //    StackMapTable: 00 04 FC 03 59 07 01 79 FA 00 26 FF 00 21 00 06 00 00 00 07 01 91 00 07 01 79 00 00 F9 00 30
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    public static final class Companion
    {
        private Companion() {
        }
    }
}
