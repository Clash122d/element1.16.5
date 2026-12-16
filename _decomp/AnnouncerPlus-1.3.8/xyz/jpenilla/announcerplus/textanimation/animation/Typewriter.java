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

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B+\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u000e\u001a\u00020\u0004H\u0016J\b\u0010\u000f\u001a\u00020\u0004H\u0016R\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011" }, d2 = { "Lxyz/jpenilla/announcerplus/textanimation/animation/Typewriter;", "Lxyz/jpenilla/announcerplus/textanimation/TextAnimation;", "stringProcessor", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "", "text", "ticks", "", "<init>", "(Lkotlin/jvm/functions/Function1;Ljava/lang/String;I)V", "index", "ticksLived", "showUnderscore", "", "getValue", "nextValue", "Companion", "AnnouncerPlus" })
public final class Typewriter implements TextAnimation
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final Function1<String, String> stringProcessor;
    @NotNull
    private final String text;
    private final int ticks;
    private int index;
    private int ticksLived;
    private boolean showUnderscore;
    
    public Typewriter(@NotNull final Function1<? super String, String> stringProcessor, @NotNull final String text, final int ticks) {
        Intrinsics.checkNotNullParameter(stringProcessor, "stringProcessor");
        Intrinsics.checkNotNullParameter(text, "text");
        this.stringProcessor = (Function1<String, String>)stringProcessor;
        this.text = text;
        this.ticks = ticks;
        this.showUnderscore = true;
    }
    
    @NotNull
    @Override
    public String getValue() {
        String s2;
        try {
            final String substring = this.stringProcessor.invoke(this.text).substring(0, this.index);
            Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
            s2 = substring;
        }
        catch (final Exception e) {
            this.index = 0;
            final String substring2 = this.stringProcessor.invoke(this.text).substring(0, this.index);
            Intrinsics.checkNotNullExpressionValue(substring2, "substring(...)");
            s2 = substring2;
        }
        final String s = s2;
        return s + (this.showUnderscore ? "_" : " ");
    }
    
    @NotNull
    @Override
    public String nextValue() {
        ++this.ticksLived;
        if (this.ticksLived % 5 == 0) {
            this.showUnderscore = !this.showUnderscore;
        }
        if (this.ticksLived % this.ticks == 0) {
            ++this.index;
            if (this.index > this.stringProcessor.invoke(this.text).length()) {
                this.index = 0;
            }
        }
        return this.getValue();
    }
    
    static {
        Companion = new Companion(null);
    }
    
    @Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0004\u001a\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\nH\u0016¨\u0006\u000b" }, d2 = { "Lxyz/jpenilla/announcerplus/textanimation/animation/Typewriter$Companion;", "Lxyz/jpenilla/announcerplus/textanimation/TextAnimation$Factory;", "<init>", "()V", "create", "Lxyz/jpenilla/announcerplus/textanimation/TextAnimation;", "stringProcessor", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "", "tokens", "", "AnnouncerPlus" })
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
                int1 = 6;
            }
            final int ticks = int1;
            return new Typewriter(stringProcessor, text, ticks);
        }
    }
}
