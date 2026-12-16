// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.api.animations.text;

import java.util.Iterator;
import eu.decentsoftware.holograms.api.utils.Common;
import eu.decentsoftware.holograms.api.utils.color.IridiumColorAPI;
import lombok.NonNull;
import eu.decentsoftware.holograms.api.animations.TextAnimation;

public class BurnAnimation extends TextAnimation
{
    public BurnAnimation() {
        super("burn", 2, 40);
    }
    
    @Override
    public String animate(@NonNull String string, final long step, final String... args) {
        if (string == null) {
            throw new NullPointerException("string is marked non-null but is null");
        }
        final StringBuilder specialColors = new StringBuilder();
        for (final String color : IridiumColorAPI.SPECIAL_COLORS) {
            if (string.contains(color)) {
                specialColors.append(color);
                string = string.replace(color, "");
            }
        }
        final String stripped = Common.stripColors(string);
        final int currentStep = this.getCurrentStep(step, stripped.length());
        final String start = stripped.substring(0, currentStep);
        final String end = stripped.substring(currentStep);
        return args[1] + (Object)specialColors + start + args[0] + (Object)specialColors + end;
    }
}
