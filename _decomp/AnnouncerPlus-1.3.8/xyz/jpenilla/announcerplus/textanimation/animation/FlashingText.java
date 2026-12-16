// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.textanimation.animation;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import xyz.jpenilla.announcerplus.textanimation.TextAnimation;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\t\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\f\u001a\u00020\u0004H\u0016J\b\u0010\r\u001a\u00020\u0004H\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f" }, d2 = { "Lxyz/jpenilla/announcerplus/textanimation/animation/FlashingText;", "Lxyz/jpenilla/announcerplus/textanimation/TextAnimation;", "colors", "", "", "ticks", "", "<init>", "(Ljava/util/List;I)V", "index", "ticksLived", "color", "getValue", "nextValue", "Companion", "AnnouncerPlus" })
public final class FlashingText implements TextAnimation
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final List<String> colors;
    private final int ticks;
    private int index;
    private int ticksLived;
    @NotNull
    private String color;
    
    public FlashingText(@NotNull final List<String> colors, final int ticks) {
        Intrinsics.checkNotNullParameter(colors, "colors");
        this.colors = colors;
        this.ticks = ticks;
        this.color = this.colors.get(0);
    }
    
    @NotNull
    @Override
    public String getValue() {
        return this.color;
    }
    
    @NotNull
    @Override
    public String nextValue() {
        ++this.ticksLived;
        if (this.ticksLived % this.ticks == 0) {
            ++this.index;
            if (this.index > CollectionsKt__CollectionsKt.getLastIndex((List<?>)this.colors)) {
                this.index = 0;
            }
            this.color = this.colors.get(this.index);
        }
        return this.getValue();
    }
    
    static {
        Companion = new Companion(null);
    }
    
    @Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0004\u001a\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\nH\u0016¨\u0006\u000b" }, d2 = { "Lxyz/jpenilla/announcerplus/textanimation/animation/FlashingText$Companion;", "Lxyz/jpenilla/announcerplus/textanimation/TextAnimation$Factory;", "<init>", "()V", "create", "Lxyz/jpenilla/announcerplus/textanimation/TextAnimation;", "stringProcessor", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "", "tokens", "", "AnnouncerPlus" })
    public static final class Companion implements Factory
    {
        private Companion() {
        }
        
        @NotNull
        @Override
        public TextAnimation create(@NotNull final Function1<? super String, String> stringProcessor, @NotNull final List<String> tokens) {
            Intrinsics.checkNotNullParameter(stringProcessor, "stringProcessor");
            Intrinsics.checkNotNullParameter(tokens, "tokens");
            int ticks = 0;
            try {
                ticks = Integer.parseInt(CollectionsKt___CollectionsKt.last((List<? extends String>)tokens));
                tokens.remove(CollectionsKt__CollectionsKt.getLastIndex((List<?>)tokens));
            }
            catch (final Exception e) {
                ticks = 10;
            }
            return new FlashingText(tokens, ticks);
        }
    }
}
