// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.textanimation.animation;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.ranges.ClosedFloatingPointRange;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import xyz.jpenilla.announcerplus.textanimation.TextAnimation;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000b" }, d2 = { "Lxyz/jpenilla/announcerplus/textanimation/animation/ScrollingGradient;", "Lxyz/jpenilla/announcerplus/textanimation/TextAnimation;", "increment", "", "<init>", "(F)V", "phase", "getValue", "", "nextValue", "Companion", "AnnouncerPlus" })
public final class ScrollingGradient implements TextAnimation
{
    @NotNull
    public static final Companion Companion;
    private final float increment;
    private float phase;
    @NotNull
    private static final ClosedFloatingPointRange<Float> GRADIENT_PHASE_RANGE;
    
    public ScrollingGradient(final float increment) {
        this.increment = increment;
        this.phase = -1.0f;
    }
    
    @NotNull
    @Override
    public String getValue() {
        return String.valueOf(RangesKt___RangesKt.coerceIn(this.phase, ScrollingGradient.GRADIENT_PHASE_RANGE).floatValue());
    }
    
    @NotNull
    @Override
    public String nextValue() {
        if (this.phase >= 1.0f) {
            this.phase = -1.0f;
        }
        this.phase += this.increment;
        return this.getValue();
    }
    
    static {
        Companion = new Companion(null);
        GRADIENT_PHASE_RANGE = RangesKt__RangesKt.rangeTo(-1.0f, 1.0f);
    }
    
    @Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0007\u001a\u00020\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\rH\u0016R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e" }, d2 = { "Lxyz/jpenilla/announcerplus/textanimation/animation/ScrollingGradient$Companion;", "Lxyz/jpenilla/announcerplus/textanimation/TextAnimation$Factory;", "<init>", "()V", "GRADIENT_PHASE_RANGE", "Lxyz/jpenilla/announcerplus/lib/kotlin/ranges/ClosedFloatingPointRange;", "", "create", "Lxyz/jpenilla/announcerplus/textanimation/TextAnimation;", "stringProcessor", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "", "tokens", "", "AnnouncerPlus" })
    public static final class Companion implements Factory
    {
        private Companion() {
        }
        
        @NotNull
        @Override
        public TextAnimation create(@NotNull final Function1<? super String, String> stringProcessor, @NotNull final List<String> tokens) {
            Intrinsics.checkNotNullParameter(stringProcessor, "stringProcessor");
            Intrinsics.checkNotNullParameter(tokens, "tokens");
            float float1;
            try {
                float1 = Float.parseFloat(tokens.get(0));
            }
            catch (final Exception e) {
                float1 = 0.1f;
            }
            final float speed = float1;
            return new ScrollingGradient(speed);
        }
    }
}
