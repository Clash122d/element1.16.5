// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.textanimation.animation;

import java.util.Locale;
import xyz.jpenilla.announcerplus.lib.kotlin.enums.EnumEntriesKt;
import xyz.jpenilla.announcerplus.lib.kotlin.enums.EnumEntries;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.util.FunctionsKt;
import java.util.ArrayList;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.format.TextColor;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import xyz.jpenilla.announcerplus.textanimation.TextAnimation;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00102\u00020\u0001:\u0002\u0010\u0011B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016J\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u000f\u001a\u00020\u0005H\u0002R\u000e\u0010\b\u001a\u00020\u0001X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012" }, d2 = { "Lxyz/jpenilla/announcerplus/textanimation/animation/RandomColor;", "Lxyz/jpenilla/announcerplus/textanimation/TextAnimation;", "type", "Lxyz/jpenilla/announcerplus/textanimation/animation/RandomColor$Type;", "ticks", "", "<init>", "(Lxyz/jpenilla/announcerplus/textanimation/animation/RandomColor$Type;I)V", "animation", "getValue", "", "nextValue", "randomColors", "", "Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/format/TextColor;", "amount", "Companion", "Type", "AnnouncerPlus" })
@SourceDebugExtension({ "SMAP\nRandomColor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RandomColor.kt\nxyz/jpenilla/announcerplus/textanimation/animation/RandomColor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,75:1\n1557#2:76\n1628#2,3:77\n*S KotlinDebug\n*F\n+ 1 RandomColor.kt\nxyz/jpenilla/announcerplus/textanimation/animation/RandomColor\n*L\n48#1:76\n48#1:77,3\n*E\n" })
public final class RandomColor implements TextAnimation
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private TextAnimation animation;
    
    public RandomColor(@NotNull final Type type, final int ticks) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "type"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* this */
        //     7: invokespecial   java/lang/Object.<init>:()V
        //    10: aload_0         /* this */
        //    11: aload_1         /* type */
        //    12: getstatic       xyz/jpenilla/announcerplus/textanimation/animation/RandomColor$WhenMappings.$EnumSwitchMapping$0:[I
        //    15: swap           
        //    16: invokevirtual   xyz/jpenilla/announcerplus/textanimation/animation/RandomColor$Type.ordinal:()I
        //    19: iaload         
        //    20: tableswitch {
        //                2: 44
        //                3: 176
        //          default: 197
        //        }
        //    44: aload_0         /* this */
        //    45: sipush          128
        //    48: invokespecial   xyz/jpenilla/announcerplus/textanimation/animation/RandomColor.randomColors:(I)Ljava/util/List;
        //    51: checkcast       Ljava/lang/Iterable;
        //    54: astore_3       
        //    55: astore          12
        //    57: iconst_0       
        //    58: istore          $i$f$map
        //    60: aload_3         /* $this$map$iv */
        //    61: astore          5
        //    63: new             Ljava/util/ArrayList;
        //    66: dup            
        //    67: aload_3         /* $this$map$iv */
        //    68: bipush          10
        //    70: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    73: invokespecial   java/util/ArrayList.<init>:(I)V
        //    76: checkcast       Ljava/util/Collection;
        //    79: astore          destination$iv$iv
        //    81: iconst_0       
        //    82: istore          $i$f$mapTo
        //    84: aload           $this$mapTo$iv$iv
        //    86: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    91: astore          8
        //    93: aload           8
        //    95: invokeinterface java/util/Iterator.hasNext:()Z
        //   100: ifeq            145
        //   103: aload           8
        //   105: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   110: astore          item$iv$iv
        //   112: aload           destination$iv$iv
        //   114: aload           item$iv$iv
        //   116: checkcast       Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/format/TextColor;
        //   119: astore          10
        //   121: astore          13
        //   123: iconst_0       
        //   124: istore          $i$a$-map-RandomColor$animation$1
        //   126: aload           p0
        //   128: invokeinterface xyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/format/TextColor.asHexString:()Ljava/lang/String;
        //   133: aload           13
        //   135: swap           
        //   136: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   141: pop            
        //   142: goto            93
        //   145: aload           destination$iv$iv
        //   147: checkcast       Ljava/util/List;
        //   150: nop            
        //   151: aload           12
        //   153: swap           
        //   154: iload_2         /* ticks */
        //   155: istore          14
        //   157: astore          15
        //   159: new             Lxyz/jpenilla/announcerplus/textanimation/animation/FlashingText;
        //   162: dup            
        //   163: aload           15
        //   165: iload           14
        //   167: invokespecial   xyz/jpenilla/announcerplus/textanimation/animation/FlashingText.<init>:(Ljava/util/List;I)V
        //   170: checkcast       Lxyz/jpenilla/announcerplus/textanimation/TextAnimation;
        //   173: goto            205
        //   176: new             Lxyz/jpenilla/announcerplus/textanimation/animation/PulsingColor;
        //   179: dup            
        //   180: aload_0         /* this */
        //   181: sipush          128
        //   184: invokespecial   xyz/jpenilla/announcerplus/textanimation/animation/RandomColor.randomColors:(I)Ljava/util/List;
        //   187: iload_2         /* ticks */
        //   188: invokespecial   xyz/jpenilla/announcerplus/textanimation/animation/PulsingColor.<init>:(Ljava/util/List;I)V
        //   191: checkcast       Lxyz/jpenilla/announcerplus/textanimation/TextAnimation;
        //   194: goto            205
        //   197: new             Lxyz/jpenilla/announcerplus/lib/kotlin/NoWhenBranchMatchedException;
        //   200: dup            
        //   201: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/NoWhenBranchMatchedException.<init>:()V
        //   204: athrow         
        //   205: putfield        xyz/jpenilla/announcerplus/textanimation/animation/RandomColor.animation:Lxyz/jpenilla/announcerplus/textanimation/TextAnimation;
        //   208: return         
        //    StackMapTable: 00 06 FF 00 2C 00 03 07 00 02 07 00 2A 01 00 01 07 00 02 FF 00 30 00 0D 07 00 02 07 00 2A 01 07 00 46 01 07 00 46 07 00 53 01 07 00 59 00 00 00 07 00 02 00 00 33 FF 00 1E 00 03 07 00 02 07 00 2A 01 00 01 07 00 02 54 07 00 02 FF 00 07 00 03 07 00 02 07 00 2A 01 00 02 07 00 02 07 00 06
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    @Override
    public String getValue() {
        return this.animation.getValue();
    }
    
    @NotNull
    @Override
    public String nextValue() {
        return this.animation.nextValue();
    }
    
    private final List<TextColor> randomColors(final int amount) {
        final ArrayList randomColors = new ArrayList();
        for (int i = 0; i < amount; ++i) {
            randomColors.add(FunctionsKt.randomColor());
        }
        return randomColors;
    }
    
    static {
        Companion = new Companion(null);
    }
    
    @Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0004\u001a\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\nH\u0016¨\u0006\u000b" }, d2 = { "Lxyz/jpenilla/announcerplus/textanimation/animation/RandomColor$Companion;", "Lxyz/jpenilla/announcerplus/textanimation/TextAnimation$Factory;", "<init>", "()V", "create", "Lxyz/jpenilla/announcerplus/textanimation/TextAnimation;", "stringProcessor", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "", "tokens", "", "AnnouncerPlus" })
    public static final class Companion implements Factory
    {
        private Companion() {
        }
        
        @NotNull
        @Override
        public TextAnimation create(@NotNull final Function1<? super String, String> stringProcessor, @NotNull final List<String> tokens) {
            Intrinsics.checkNotNullParameter(stringProcessor, "stringProcessor");
            Intrinsics.checkNotNullParameter(tokens, "tokens");
            Type type2;
            try {
                type2 = Type.Companion.of(tokens.get(0));
            }
            catch (final Exception e) {
                type2 = Type.PULSE;
            }
            final Type type = type2;
            int int1;
            try {
                int1 = Integer.parseInt(tokens.get(1));
            }
            catch (final Exception e2) {
                int1 = 10;
            }
            final int ticks = int1;
            return new RandomColor(type, ticks);
        }
    }
    
    @Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u0000 \u00062\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0006B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0007" }, d2 = { "Lxyz/jpenilla/announcerplus/textanimation/animation/RandomColor$Type;", "", "<init>", "(Ljava/lang/String;I)V", "FLASH", "PULSE", "Companion", "AnnouncerPlus" })
    public enum Type
    {
        @NotNull
        public static final Companion Companion;
        
        FLASH, 
        PULSE;
        
        private static final /* synthetic */ Type[] $VALUES;
        private static final /* synthetic */ EnumEntries $ENTRIES;
        
        @NotNull
        public static EnumEntries<Type> getEntries() {
            return Type.$ENTRIES;
        }
        
        static {
            $VALUES = $values();
            $ENTRIES = EnumEntriesKt.enumEntries((Enum[])Type.$VALUES);
            Companion = new Companion(null);
        }
        
        @Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b" }, d2 = { "Lxyz/jpenilla/announcerplus/textanimation/animation/RandomColor$Type$Companion;", "", "<init>", "()V", "of", "Lxyz/jpenilla/announcerplus/textanimation/animation/RandomColor$Type;", "text", "", "AnnouncerPlus" })
        public static final class Companion
        {
            private Companion() {
            }
            
            @NotNull
            public final Type of(@NotNull final String text) {
                Intrinsics.checkNotNullParameter(text, "text");
                final String upperCase = text.toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                return Type.valueOf(upperCase);
            }
        }
    }
}
