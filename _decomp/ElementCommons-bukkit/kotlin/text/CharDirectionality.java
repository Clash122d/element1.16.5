// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.text;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.enums.EnumEntriesKt;
import kotlin.enums.EnumEntries;
import java.util.Map;
import kotlin.Lazy;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u001a\b\u0086\u0081\u0002\u0018\u0000 \u001c2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u001cB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001b¨\u0006\u001d" }, d2 = { "Lkotlin/text/CharDirectionality;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "UNDEFINED", "LEFT_TO_RIGHT", "RIGHT_TO_LEFT", "RIGHT_TO_LEFT_ARABIC", "EUROPEAN_NUMBER", "EUROPEAN_NUMBER_SEPARATOR", "EUROPEAN_NUMBER_TERMINATOR", "ARABIC_NUMBER", "COMMON_NUMBER_SEPARATOR", "NONSPACING_MARK", "BOUNDARY_NEUTRAL", "PARAGRAPH_SEPARATOR", "SEGMENT_SEPARATOR", "WHITESPACE", "OTHER_NEUTRALS", "LEFT_TO_RIGHT_EMBEDDING", "LEFT_TO_RIGHT_OVERRIDE", "RIGHT_TO_LEFT_EMBEDDING", "RIGHT_TO_LEFT_OVERRIDE", "POP_DIRECTIONAL_FORMAT", "Companion", "kotlin-stdlib" })
@SourceDebugExtension({ "SMAP\nCharDirectionality.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CharDirectionality.kt\nkotlin/text/CharDirectionality\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,124:1\n1202#2,2:125\n1230#2,4:127\n*S KotlinDebug\n*F\n+ 1 CharDirectionality.kt\nkotlin/text/CharDirectionality\n*L\n118#1:125,2\n118#1:127,4\n*E\n" })
public enum CharDirectionality
{
    @NotNull
    public static final Companion Companion;
    private final int value;
    @NotNull
    private static final Lazy<Map<Integer, CharDirectionality>> directionalityMap$delegate;
    
    UNDEFINED(-1), 
    LEFT_TO_RIGHT(0), 
    RIGHT_TO_LEFT(1), 
    RIGHT_TO_LEFT_ARABIC(2), 
    EUROPEAN_NUMBER(3), 
    EUROPEAN_NUMBER_SEPARATOR(4), 
    EUROPEAN_NUMBER_TERMINATOR(5), 
    ARABIC_NUMBER(6), 
    COMMON_NUMBER_SEPARATOR(7), 
    NONSPACING_MARK(8), 
    BOUNDARY_NEUTRAL(9), 
    PARAGRAPH_SEPARATOR(10), 
    SEGMENT_SEPARATOR(11), 
    WHITESPACE(12), 
    OTHER_NEUTRALS(13), 
    LEFT_TO_RIGHT_EMBEDDING(14), 
    LEFT_TO_RIGHT_OVERRIDE(15), 
    RIGHT_TO_LEFT_EMBEDDING(16), 
    RIGHT_TO_LEFT_OVERRIDE(17), 
    POP_DIRECTIONAL_FORMAT(18);
    
    private static final /* synthetic */ CharDirectionality[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;
    
    private CharDirectionality(final int value) {
        this.value = value;
    }
    
    public final int getValue() {
        return this.value;
    }
    
    @NotNull
    public static EnumEntries<CharDirectionality> getEntries() {
        return CharDirectionality.$ENTRIES;
    }
    
    private static final Map directionalityMap_delegate$lambda$1() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: checkcast       Ljava/lang/Iterable;
        //     6: astore_0        /* $this$associateBy$iv */
        //     7: iconst_0       
        //     8: istore_1        /* $i$f$associateBy */
        //     9: aload_0         /* $this$associateBy$iv */
        //    10: bipush          10
        //    12: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    15: invokestatic    kotlin/collections/MapsKt.mapCapacity:(I)I
        //    18: bipush          16
        //    20: invokestatic    kotlin/ranges/RangesKt.coerceAtLeast:(II)I
        //    23: istore_2        /* capacity$iv */
        //    24: aload_0         /* $this$associateBy$iv */
        //    25: astore_3       
        //    26: new             Ljava/util/LinkedHashMap;
        //    29: dup            
        //    30: iload_2         /* capacity$iv */
        //    31: invokespecial   java/util/LinkedHashMap.<init>:(I)V
        //    34: checkcast       Ljava/util/Map;
        //    37: astore          destination$iv$iv
        //    39: iconst_0       
        //    40: istore          $i$f$associateByTo
        //    42: aload_3         /* $this$associateByTo$iv$iv */
        //    43: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    48: astore          6
        //    50: aload           6
        //    52: invokeinterface java/util/Iterator.hasNext:()Z
        //    57: ifeq            105
        //    60: aload           6
        //    62: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    67: astore          element$iv$iv
        //    69: aload           destination$iv$iv
        //    71: aload           element$iv$iv
        //    73: checkcast       Lkotlin/text/CharDirectionality;
        //    76: astore          8
        //    78: astore          10
        //    80: iconst_0       
        //    81: istore          $i$a$-associateBy-CharDirectionality$Companion$directionalityMap$2$1
        //    83: aload           it
        //    85: getfield        kotlin/text/CharDirectionality.value:I
        //    88: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //    91: aload           10
        //    93: swap           
        //    94: aload           element$iv$iv
        //    96: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   101: pop            
        //   102: goto            50
        //   105: aload           destination$iv$iv
        //   107: nop            
        //   108: areturn        
        //    StackMapTable: 00 02 FF 00 32 00 07 07 00 61 01 01 07 00 61 07 00 79 01 07 00 7F 00 00 36
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    public static final /* synthetic */ Lazy access$getDirectionalityMap$delegate$cp() {
        return CharDirectionality.directionalityMap$delegate;
    }
    
    static {
        $VALUES = $values();
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])CharDirectionality.$VALUES);
        Companion = new Companion(null);
        directionalityMap$delegate = LazyKt__LazyJVMKt.lazy((Function0<? extends Map<Integer, CharDirectionality>>)CharDirectionality::directionalityMap_delegate$lambda$1);
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0006R'\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\t¨\u0006\u000e" }, d2 = { "Lkotlin/text/CharDirectionality$Companion;", "", "<init>", "()V", "directionalityMap", "", "", "Lkotlin/text/CharDirectionality;", "getDirectionalityMap", "()Ljava/util/Map;", "directionalityMap$delegate", "Lkotlin/Lazy;", "valueOf", "directionality", "kotlin-stdlib" })
    public static final class Companion
    {
        private Companion() {
        }
        
        private final Map<Integer, CharDirectionality> getDirectionalityMap() {
            return CharDirectionality.access$getDirectionalityMap$delegate$cp().getValue();
        }
        
        @NotNull
        public final CharDirectionality valueOf(final int directionality) {
            final CharDirectionality charDirectionality = this.getDirectionalityMap().get(directionality);
            if (charDirectionality == null) {
                throw new IllegalArgumentException("Directionality #" + directionality + " is not defined.");
            }
            return charDirectionality;
        }
    }
}
