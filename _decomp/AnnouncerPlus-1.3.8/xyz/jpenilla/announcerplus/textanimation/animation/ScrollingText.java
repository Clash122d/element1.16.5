// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.textanimation.animation;

import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import xyz.jpenilla.announcerplus.textanimation.TextAnimation;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B3\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0007H\u0002J\b\u0010\u0010\u001a\u00020\u0004H\u0016J\b\u0010\u0011\u001a\u00020\u0004H\u0016R\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013" }, d2 = { "Lxyz/jpenilla/announcerplus/textanimation/animation/ScrollingText;", "Lxyz/jpenilla/announcerplus/textanimation/TextAnimation;", "stringProcessor", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "", "text", "windowSize", "", "ticks", "<init>", "(Lkotlin/jvm/functions/Function1;Ljava/lang/String;II)V", "spaces", "index", "ticksLived", "getSpaces", "amount", "getValue", "nextValue", "Companion", "AnnouncerPlus" })
public final class ScrollingText implements TextAnimation
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final Function1<String, String> stringProcessor;
    private final int windowSize;
    private final int ticks;
    @NotNull
    private final String spaces;
    @NotNull
    private final String text;
    private int index;
    private int ticksLived;
    
    public ScrollingText(@NotNull final Function1<? super String, String> stringProcessor, @NotNull final String text, final int windowSize, final int ticks) {
        Intrinsics.checkNotNullParameter(stringProcessor, "stringProcessor");
        Intrinsics.checkNotNullParameter(text, "text");
        this.stringProcessor = (Function1<String, String>)stringProcessor;
        this.windowSize = windowSize;
        this.ticks = ticks;
        this.spaces = this.getSpaces(this.windowSize);
        this.text = this.spaces + text + this.spaces;
    }
    
    private final String getSpaces(final int amount) {
        final StringBuilder sb = new StringBuilder();
        int i = 1;
        if (i <= amount) {
            while (true) {
                sb.append(" ");
                if (i == amount) {
                    break;
                }
                ++i;
            }
        }
        final String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
    
    @NotNull
    @Override
    public String getValue() {
        String s;
        try {
            final String substring = this.stringProcessor.invoke(this.text).substring(this.index, this.index + this.windowSize);
            Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
            s = substring;
        }
        catch (final Exception e) {
            this.index = 0;
            final String substring2 = this.stringProcessor.invoke(this.text).substring(this.index, this.index + this.windowSize);
            Intrinsics.checkNotNullExpressionValue(substring2, "substring(...)");
            s = substring2;
        }
        return s;
    }
    
    @NotNull
    @Override
    public String nextValue() {
        ++this.ticksLived;
        if (this.ticksLived % this.ticks == 0) {
            ++this.index;
            if (this.index > this.stringProcessor.invoke(this.text).length() - this.windowSize) {
                this.index = 0;
            }
        }
        return this.getValue();
    }
    
    static {
        Companion = new Companion(null);
    }
    
    @Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0004\u001a\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\nH\u0016¨\u0006\u000b" }, d2 = { "Lxyz/jpenilla/announcerplus/textanimation/animation/ScrollingText$Companion;", "Lxyz/jpenilla/announcerplus/textanimation/TextAnimation$Factory;", "<init>", "()V", "create", "Lxyz/jpenilla/announcerplus/textanimation/TextAnimation;", "stringProcessor", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "", "tokens", "", "AnnouncerPlus" })
    public static final class Companion implements Factory
    {
        private Companion() {
        }
        
        @NotNull
        @Override
        public TextAnimation create(@NotNull final Function1<? super String, String> stringProcessor, @NotNull final List<String> tokens) {
            Intrinsics.checkNotNullParameter(stringProcessor, "stringProcessor");
            Intrinsics.checkNotNullParameter(tokens, "tokens");
            final String text = tokens.get(0);
            int int1;
            try {
                int1 = Integer.parseInt(tokens.get(1));
            }
            catch (final Exception e) {
                int1 = 10;
            }
            final int window = int1;
            int int2;
            try {
                int2 = Integer.parseInt(tokens.get(2));
            }
            catch (final Exception e2) {
                int2 = 4;
            }
            final int ticks = int2;
            return new ScrollingText(stringProcessor, text, window, ticks);
        }
    }
}
