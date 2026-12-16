// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.textanimation.animation;

import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.format.NamedTextColor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.format.TextColor;
import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import xyz.jpenilla.announcerplus.textanimation.TextAnimation;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\t\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u0012\u001a\u00020\u000eH\u0016J\b\u0010\u0013\u001a\u00020\u000eH\u0016J \u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0011H\u0002J\b\u0010\u0018\u001a\u00020\u0004H\u0002R\u000e\u0010\t\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0002\u001a\u0010\u0012\f\u0012\n \f*\u0004\u0018\u00010\u00040\u00040\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\r\u001a\u00070\u000e¢\u0006\u0002\b\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a" }, d2 = { "Lxyz/jpenilla/announcerplus/textanimation/animation/PulsingColor;", "Lxyz/jpenilla/announcerplus/textanimation/TextAnimation;", "colors", "", "Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/format/TextColor;", "ticks", "", "<init>", "(Ljava/util/List;I)V", "index", "colorIndex", "Ljava/util/ArrayList;", "xyz.jpenilla.announcerplus.lib.kotlin.jvm.PlatformType", "color", "", "Lorg/jetbrains/annotations/NotNull;", "factorStep", "", "getValue", "nextValue", "interpolate", "color1", "color2", "factor", "nextColor", "Companion", "AnnouncerPlus" })
public final class PulsingColor implements TextAnimation
{
    @NotNull
    public static final Companion Companion;
    private int index;
    private int colorIndex;
    @NotNull
    private final ArrayList<TextColor> colors;
    @NotNull
    private String color;
    private final float factorStep;
    
    public PulsingColor(@NotNull final List<? extends TextColor> colors, final int ticks) {
        Intrinsics.checkNotNullParameter(colors, "colors");
        (this.colors = new ArrayList<TextColor>(colors)).add(this.colors.get(0));
        final String hexString = this.colors.get(0).asHexString();
        Intrinsics.checkNotNullExpressionValue(hexString, "asHexString(...)");
        this.color = hexString;
        this.factorStep = 1.0f / ticks;
    }
    
    @NotNull
    @Override
    public String getValue() {
        return this.color;
    }
    
    @NotNull
    @Override
    public String nextValue() {
        this.color = this.nextColor().asHexString();
        return this.getValue();
    }
    
    private final TextColor interpolate(final TextColor color1, final TextColor color2, final float factor) {
        final TextColor color3 = TextColor.color(MathKt__MathJVMKt.roundToInt(color1.red() + factor * (color2.red() - color1.red())), MathKt__MathJVMKt.roundToInt(color1.green() + factor * (color2.green() - color1.green())), MathKt__MathJVMKt.roundToInt(color1.blue() + factor * (color2.blue() - color1.blue())));
        Intrinsics.checkNotNullExpressionValue(color3, "color(...)");
        return color3;
    }
    
    private final TextColor nextColor() {
        if (this.factorStep * this.index > 1.0f) {
            ++this.colorIndex;
            this.index = 0;
        }
        final float factor = this.factorStep * this.index++;
        if (this.colorIndex + 1 > CollectionsKt__CollectionsKt.getLastIndex((List<?>)this.colors)) {
            this.colorIndex = 0;
        }
        final TextColor value = this.colors.get(this.colorIndex);
        Intrinsics.checkNotNullExpressionValue(value, "get(...)");
        final TextColor color1 = value;
        final TextColor value2 = this.colors.get(this.colorIndex + 1);
        Intrinsics.checkNotNullExpressionValue(value2, "get(...)");
        return this.interpolate(color1, value2, factor);
    }
    
    static {
        Companion = new Companion(null);
    }
    
    @Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0004\u001a\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\nH\u0016J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\bH\u0002¨\u0006\u000e" }, d2 = { "Lxyz/jpenilla/announcerplus/textanimation/animation/PulsingColor$Companion;", "Lxyz/jpenilla/announcerplus/textanimation/TextAnimation$Factory;", "<init>", "()V", "create", "Lxyz/jpenilla/announcerplus/textanimation/TextAnimation;", "stringProcessor", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "", "tokens", "", "decodeColor", "Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/format/TextColor;", "string", "AnnouncerPlus" })
    @SourceDebugExtension({ "SMAP\nPulsingColor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PulsingColor.kt\nxyz/jpenilla/announcerplus/textanimation/animation/PulsingColor$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,93:1\n1557#2:94\n1628#2,3:95\n*S KotlinDebug\n*F\n+ 1 PulsingColor.kt\nxyz/jpenilla/announcerplus/textanimation/animation/PulsingColor$Companion\n*L\n41#1:94\n41#1:95,3\n*E\n" })
    public static final class Companion implements Factory
    {
        private Companion() {
        }
        
        @NotNull
        @Override
        public TextAnimation create(@NotNull final Function1<? super String, String> stringProcessor, @NotNull final List<String> tokens) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: ldc             "stringProcessor"
            //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
            //     6: aload_2         /* tokens */
            //     7: ldc             "tokens"
            //     9: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
            //    12: iconst_0       
            //    13: istore_3        /* ticks */
            //    14: nop            
            //    15: aload_2         /* tokens */
            //    16: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.last:(Ljava/util/List;)Ljava/lang/Object;
            //    19: checkcast       Ljava/lang/String;
            //    22: invokestatic    java/lang/Integer.parseInt:(Ljava/lang/String;)I
            //    25: istore_3        /* ticks */
            //    26: aload_2         /* tokens */
            //    27: aload_2         /* tokens */
            //    28: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.getLastIndex:(Ljava/util/List;)I
            //    31: invokeinterface java/util/List.remove:(I)Ljava/lang/Object;
            //    36: pop            
            //    37: goto            45
            //    40: astore          e
            //    42: bipush          10
            //    44: istore_3        /* ticks */
            //    45: aload_2         /* tokens */
            //    46: checkcast       Ljava/lang/Iterable;
            //    49: astore          $this$map$iv
            //    51: iconst_0       
            //    52: istore          $i$f$map
            //    54: aload           $this$map$iv
            //    56: astore          6
            //    58: new             Ljava/util/ArrayList;
            //    61: dup            
            //    62: aload           $this$map$iv
            //    64: bipush          10
            //    66: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
            //    69: invokespecial   java/util/ArrayList.<init>:(I)V
            //    72: checkcast       Ljava/util/Collection;
            //    75: astore          destination$iv$iv
            //    77: iconst_0       
            //    78: istore          $i$f$mapTo
            //    80: aload           $this$mapTo$iv$iv
            //    82: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //    87: astore          9
            //    89: aload           9
            //    91: invokeinterface java/util/Iterator.hasNext:()Z
            //    96: ifeq            140
            //    99: aload           9
            //   101: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //   106: astore          item$iv$iv
            //   108: aload           destination$iv$iv
            //   110: aload           item$iv$iv
            //   112: checkcast       Ljava/lang/String;
            //   115: astore          11
            //   117: astore          13
            //   119: iconst_0       
            //   120: istore          $i$a$-map-PulsingColor$Companion$create$1
            //   122: aload_0         /* this */
            //   123: aload           p0
            //   125: invokespecial   xyz/jpenilla/announcerplus/textanimation/animation/PulsingColor$Companion.decodeColor:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/format/TextColor;
            //   128: aload           13
            //   130: swap           
            //   131: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //   136: pop            
            //   137: goto            89
            //   140: aload           destination$iv$iv
            //   142: checkcast       Ljava/util/List;
            //   145: nop            
            //   146: iload_3         /* ticks */
            //   147: istore          14
            //   149: astore          15
            //   151: new             Lxyz/jpenilla/announcerplus/textanimation/animation/PulsingColor;
            //   154: dup            
            //   155: aload           15
            //   157: iload           14
            //   159: invokespecial   xyz/jpenilla/announcerplus/textanimation/animation/PulsingColor.<init>:(Ljava/util/List;I)V
            //   162: checkcast       Lxyz/jpenilla/announcerplus/textanimation/TextAnimation;
            //   165: areturn        
            //    Signature:
            //  (Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1<-Ljava/lang/String;Ljava/lang/String;>;Ljava/util/List<Ljava/lang/String;>;)Lxyz/jpenilla/announcerplus/textanimation/TextAnimation;
            //    StackMapTable: 00 04 FF 00 28 00 04 07 00 02 07 00 53 07 00 4D 01 00 01 07 00 31 04 FF 00 2B 00 0A 07 00 02 07 00 53 07 00 4D 01 07 00 55 01 07 00 55 07 00 60 01 07 00 66 00 00 32
            //    Exceptions:
            //  Try           Handler
            //  Start  End    Start  End    Type                 
            //  -----  -----  -----  -----  ---------------------
            //  14     37     40     45     Ljava/lang/Exception;
            // 
            // The error that occurred was:
            // 
            // java.lang.NullPointerException
            // 
            throw new IllegalStateException("An error occurred while decompiling this method.");
        }
        
        private final TextColor decodeColor(final String string) {
            final NamedTextColor namedTextColor = NamedTextColor.NAMES.value(string);
            TextColor fromHexString;
            if (namedTextColor != null) {
                fromHexString = namedTextColor;
            }
            else if ((fromHexString = TextColor.fromHexString(string)) == null) {
                final NamedTextColor white = NamedTextColor.WHITE;
                Intrinsics.checkNotNullExpressionValue(white, "WHITE");
                fromHexString = white;
            }
            return fromHexString;
        }
    }
}
