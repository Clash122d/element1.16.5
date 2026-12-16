// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.textanimation;

import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.textanimation.animation.ScrollingText;
import xyz.jpenilla.announcerplus.textanimation.animation.RandomColor;
import xyz.jpenilla.announcerplus.textanimation.animation.Typewriter;
import xyz.jpenilla.announcerplus.textanimation.animation.PulsingColor;
import xyz.jpenilla.announcerplus.textanimation.animation.FlashingText;
import xyz.jpenilla.announcerplus.textanimation.animation.ScrollingGradient;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u0000 \u00062\u00020\u0001:\u0002\u0005\u0006J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u0007" }, d2 = { "Lxyz/jpenilla/announcerplus/textanimation/TextAnimation;", "", "getValue", "", "nextValue", "Factory", "Companion", "AnnouncerPlus" })
public interface TextAnimation
{
    @NotNull
    public static final Companion Companion = TextAnimation.Companion.$$INSTANCE;
    
    @NotNull
    String getValue();
    
    @NotNull
    String nextValue();
    
    @Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n" }, d2 = { "Lxyz/jpenilla/announcerplus/textanimation/TextAnimation$Companion;", "", "<init>", "()V", "types", "", "", "Lxyz/jpenilla/announcerplus/textanimation/TextAnimation$Factory;", "getTypes", "()Ljava/util/Map;", "AnnouncerPlus" })
    public static final class Companion
    {
        static final /* synthetic */ Companion $$INSTANCE;
        @NotNull
        private static final Map<String, Factory> types;
        
        private Companion() {
        }
        
        @NotNull
        public final Map<String, Factory> getTypes() {
            return Companion.types;
        }
        
        static {
            $$INSTANCE = new Companion();
            final Map $this$types_u24lambda_u240;
            final Map<Object, Object> builder = $this$types_u24lambda_u240 = MapsKt__MapsJVMKt.createMapBuilder();
            final int n = 0;
            $this$types_u24lambda_u240.put("scroll", ScrollingGradient.Companion);
            $this$types_u24lambda_u240.put("flash", FlashingText.Companion);
            $this$types_u24lambda_u240.put("pulse", PulsingColor.Companion);
            $this$types_u24lambda_u240.put("type", Typewriter.Companion);
            $this$types_u24lambda_u240.put("randomcolor", RandomColor.Companion);
            $this$types_u24lambda_u240.put("scrolltext", ScrollingText.Companion);
            types = MapsKt__MapsJVMKt.build((Map<String, Factory>)builder);
        }
    }
    
    @Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0000\b\u00e6\u0080\u0001\u0018\u00002\u00020\u0001J*\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\bH&¨\u0006\t" }, d2 = { "Lxyz/jpenilla/announcerplus/textanimation/TextAnimation$Factory;", "", "create", "Lxyz/jpenilla/announcerplus/textanimation/TextAnimation;", "stringProcessor", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "", "tokens", "", "AnnouncerPlus" })
    public interface Factory
    {
        @NotNull
        TextAnimation create(@NotNull final Function1<? super String, String> p0, @NotNull final List<String> p1);
    }
}
