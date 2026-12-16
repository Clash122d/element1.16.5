// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.kotlin.header;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmStatic;
import xyz.jpenilla.announcerplus.lib.kotlin.enums.EnumEntries;
import java.util.Map;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMetadataVersion;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nKotlinClassHeader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KotlinClassHeader.kt\norg/jetbrains/kotlin/load/kotlin/header/KotlinClassHeader\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,75:1\n1#2:76\n*E\n" })
public final class KotlinClassHeader
{
    @NotNull
    private final Kind kind;
    @NotNull
    private final JvmMetadataVersion metadataVersion;
    @Nullable
    private final String[] data;
    @Nullable
    private final String[] incompatibleData;
    @Nullable
    private final String[] strings;
    @Nullable
    private final String extraString;
    private final int extraInt;
    @Nullable
    private final String packageName;
    @Nullable
    private final byte[] serializedIr;
    
    public KotlinClassHeader(@NotNull final Kind kind, @NotNull final JvmMetadataVersion metadataVersion, @Nullable final String[] data, @Nullable final String[] incompatibleData, @Nullable final String[] strings, @Nullable final String extraString, final int extraInt, @Nullable final String packageName, @Nullable final byte[] serializedIr) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(metadataVersion, "metadataVersion");
        this.kind = kind;
        this.metadataVersion = metadataVersion;
        this.data = data;
        this.incompatibleData = incompatibleData;
        this.strings = strings;
        this.extraString = extraString;
        this.extraInt = extraInt;
        this.packageName = packageName;
        this.serializedIr = serializedIr;
    }
    
    @NotNull
    public final Kind getKind() {
        return this.kind;
    }
    
    @NotNull
    public final JvmMetadataVersion getMetadataVersion() {
        return this.metadataVersion;
    }
    
    @Nullable
    public final String[] getData() {
        return this.data;
    }
    
    @Nullable
    public final String[] getIncompatibleData() {
        return this.incompatibleData;
    }
    
    @Nullable
    public final String[] getStrings() {
        return this.strings;
    }
    
    @Nullable
    public final String getMultifileClassName() {
        final String it = this.extraString;
        final int n = 0;
        return (this.kind == Kind.MULTIFILE_CLASS_PART) ? it : null;
    }
    
    @NotNull
    public final List<String> getMultifilePartNames() {
        final String[] it = this.data;
        final int n = 0;
        final String[] $this$asList = (String[])((this.kind == Kind.MULTIFILE_CLASS) ? it : null);
        Object emptyList = ($this$asList != null) ? ArraysKt___ArraysJvmKt.asList($this$asList) : null;
        if (emptyList == null) {
            emptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        return (List<String>)emptyList;
    }
    
    public final boolean isUnstableJvmIrBinary() {
        return this.has(this.extraInt, 16) && !this.has(this.extraInt, 32);
    }
    
    public final boolean isPreRelease() {
        return this.has(this.extraInt, 2);
    }
    
    @NotNull
    @Override
    public String toString() {
        return this.kind + " version=" + this.metadataVersion;
    }
    
    private final boolean has(final int $this$has, final int flag) {
        return ($this$has & flag) != 0x0;
    }
    
    @SourceDebugExtension({ "SMAP\nKotlinClassHeader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KotlinClassHeader.kt\norg/jetbrains/kotlin/load/kotlin/header/KotlinClassHeader$Kind\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,75:1\n8578#2,2:76\n8838#2,4:78\n*S KotlinDebug\n*F\n+ 1 KotlinClassHeader.kt\norg/jetbrains/kotlin/load/kotlin/header/KotlinClassHeader$Kind\n*L\n34#1:76,2\n34#1:78,4\n*E\n" })
    public enum Kind
    {
        @NotNull
        public static final Companion Companion;
        private final int id;
        @NotNull
        private static final Map<Integer, Kind> entryById;
        public static final enum Kind UNKNOWN;
        public static final enum Kind CLASS;
        public static final enum Kind FILE_FACADE;
        public static final enum Kind SYNTHETIC_CLASS;
        public static final enum Kind MULTIFILE_CLASS;
        public static final enum Kind MULTIFILE_CLASS_PART;
        
        private Kind(final int id) {
            this.id = id;
        }
        
        @JvmStatic
        @NotNull
        public static final Kind getById(final int id) {
            return Kind.Companion.getById(id);
        }
        
        public static final /* synthetic */ Map access$getEntryById$cp() {
            return Kind.entryById;
        }
        
        static {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     3: dup            
            //     4: ldc             "UNKNOWN"
            //     6: iconst_0       
            //     7: iconst_0       
            //     8: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader$Kind.<init>:(Ljava/lang/String;II)V
            //    11: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader$Kind.UNKNOWN:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader$Kind;
            //    14: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader$Kind;
            //    17: dup            
            //    18: ldc             "CLASS"
            //    20: iconst_1       
            //    21: iconst_1       
            //    22: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader$Kind.<init>:(Ljava/lang/String;II)V
            //    25: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader$Kind.CLASS:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader$Kind;
            //    28: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader$Kind;
            //    31: dup            
            //    32: ldc             "FILE_FACADE"
            //    34: iconst_2       
            //    35: iconst_2       
            //    36: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader$Kind.<init>:(Ljava/lang/String;II)V
            //    39: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader$Kind.FILE_FACADE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader$Kind;
            //    42: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader$Kind;
            //    45: dup            
            //    46: ldc             "SYNTHETIC_CLASS"
            //    48: iconst_3       
            //    49: iconst_3       
            //    50: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader$Kind.<init>:(Ljava/lang/String;II)V
            //    53: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader$Kind.SYNTHETIC_CLASS:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader$Kind;
            //    56: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader$Kind;
            //    59: dup            
            //    60: ldc             "MULTIFILE_CLASS"
            //    62: iconst_4       
            //    63: iconst_4       
            //    64: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader$Kind.<init>:(Ljava/lang/String;II)V
            //    67: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader$Kind.MULTIFILE_CLASS:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader$Kind;
            //    70: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader$Kind;
            //    73: dup            
            //    74: ldc             "MULTIFILE_CLASS_PART"
            //    76: iconst_5       
            //    77: iconst_5       
            //    78: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader$Kind.<init>:(Ljava/lang/String;II)V
            //    81: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader$Kind.MULTIFILE_CLASS_PART:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader$Kind;
            //    84: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader$Kind.$values:()[Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader$Kind;
            //    87: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader$Kind.$VALUES:[Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader$Kind;
            //    90: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader$Kind.$VALUES:[Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader$Kind;
            //    93: checkcast       [Ljava/lang/Enum;
            //    96: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/enums/EnumEntriesKt.enumEntries:([Ljava/lang/Enum;)Lxyz/jpenilla/announcerplus/lib/kotlin/enums/EnumEntries;
            //    99: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader$Kind.$ENTRIES:Lxyz/jpenilla/announcerplus/lib/kotlin/enums/EnumEntries;
            //   102: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader$Kind$Companion;
            //   105: dup            
            //   106: aconst_null    
            //   107: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader$Kind$Companion.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/DefaultConstructorMarker;)V
            //   110: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader$Kind.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader$Kind$Companion;
            //   113: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader$Kind.values:()[Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader$Kind;
            //   116: astore_0        /* $this$associateBy$iv */
            //   117: iconst_0       
            //   118: istore_1        /* $i$f$associateBy */
            //   119: aload_0         /* $this$associateBy$iv */
            //   120: arraylength    
            //   121: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/MapsKt.mapCapacity:(I)I
            //   124: bipush          16
            //   126: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/ranges/RangesKt.coerceAtLeast:(II)I
            //   129: istore_2        /* capacity$iv */
            //   130: aload_0         /* $this$associateBy$iv */
            //   131: astore_3       
            //   132: new             Ljava/util/LinkedHashMap;
            //   135: dup            
            //   136: iload_2         /* capacity$iv */
            //   137: invokespecial   java/util/LinkedHashMap.<init>:(I)V
            //   140: checkcast       Ljava/util/Map;
            //   143: astore          destination$iv$iv
            //   145: iconst_0       
            //   146: istore          $i$f$associateByTo
            //   148: iconst_0       
            //   149: istore          6
            //   151: aload_3         /* $this$associateByTo$iv$iv */
            //   152: arraylength    
            //   153: istore          7
            //   155: iload           6
            //   157: iload           7
            //   159: if_icmpge       204
            //   162: aload_3         /* $this$associateByTo$iv$iv */
            //   163: iload           6
            //   165: aaload         
            //   166: astore          element$iv$iv
            //   168: aload           destination$iv$iv
            //   170: aload           element$iv$iv
            //   172: astore          9
            //   174: astore          11
            //   176: iconst_0       
            //   177: istore          $i$a$-associateBy-KotlinClassHeader$Kind$Companion$entryById$1
            //   179: aload           p0
            //   181: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader$Kind.id:I
            //   184: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
            //   187: aload           11
            //   189: swap           
            //   190: aload           element$iv$iv
            //   192: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
            //   197: pop            
            //   198: iinc            6, 1
            //   201: goto            155
            //   204: aload           destination$iv$iv
            //   206: nop            
            //   207: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader$Kind.entryById:Ljava/util/Map;
            //   210: return         
            //    StackMapTable: 00 02 FF 00 9B 00 08 00 00 00 07 00 38 07 00 82 00 01 01 00 00 FF 00 30 00 05 00 00 00 00 07 00 82 00 00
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
            
            @JvmStatic
            @NotNull
            public final Kind getById(final int id) {
                Kind unknown;
                if ((unknown = Kind.access$getEntryById$cp().get(id)) == null) {
                    unknown = Kind.UNKNOWN;
                }
                return unknown;
            }
        }
    }
}
