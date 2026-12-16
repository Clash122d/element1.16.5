// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.api.animations.text;

import com.google.common.collect.Lists;
import java.util.Collection;
import java.util.Arrays;
import lombok.NonNull;
import java.util.List;
import eu.decentsoftware.holograms.api.animations.TextAnimation;

public class ColorsAnimation extends TextAnimation
{
    private static final List<String> DEFAULT_COLORS;
    
    public ColorsAnimation() {
        super("colors", 4, 0, new String[] { "colours" });
    }
    
    @Override
    public String animate(@NonNull final String string, final long step, final String... args) {
        if (string == null) {
            throw new NullPointerException("string is marked non-null but is null");
        }
        final List<String> colors = ColorsAnimation.DEFAULT_COLORS;
        if (args != null && args.length > 0) {
            colors.clear();
            colors.addAll(Arrays.asList(args));
        }
        final int currentStep = this.getCurrentStep(step, colors.size());
        return colors.get(currentStep) + string;
    }
    
    static {
        DEFAULT_COLORS = Lists.newArrayList((Object[])new String[] { "&c", "&6", "&e", "&a", "&b", "&d" });
    }
}
