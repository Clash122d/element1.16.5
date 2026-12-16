// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.api.animations.text;

import java.util.Iterator;
import eu.decentsoftware.holograms.api.utils.Common;
import eu.decentsoftware.holograms.api.utils.color.IridiumColorAPI;
import lombok.NonNull;
import eu.decentsoftware.holograms.api.animations.TextAnimation;

public class ScrollAnimation extends TextAnimation
{
    public ScrollAnimation() {
        super("scroll", 3, 0);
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
        final int length = stripped.length();
        final int size = length / 3 * 2;
        final int currentStep = this.getCurrentStep(step, length);
        final int index2 = currentStep + size;
        if (index2 > length) {
            return (Object)specialColors + stripped.substring(currentStep) + " " + (Object)specialColors + stripped.substring(0, index2 - length);
        }
        return (Object)specialColors + stripped.substring(currentStep, index2);
    }
}
