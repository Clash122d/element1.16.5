// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.api.animations.text;

import java.util.Iterator;
import eu.decentsoftware.holograms.api.utils.Common;
import eu.decentsoftware.holograms.api.utils.color.IridiumColorAPI;
import lombok.NonNull;
import eu.decentsoftware.holograms.api.animations.TextAnimation;

public class WaveAnimation extends TextAnimation
{
    public WaveAnimation() {
        super("wave", 2, 40);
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
        final int size = length / 4;
        final int currentStep = this.getCurrentStep(step, length + size);
        final int index1 = (currentStep > size) ? (currentStep - size) : 0;
        final int index2 = (currentStep < size) ? (size - (size - currentStep)) : currentStep;
        final String start = (index1 != 0) ? stripped.substring(0, index1) : "";
        final String mid = (length > index2) ? stripped.substring(index1, index2) : stripped.substring(index1);
        final String end = (length > index2) ? stripped.substring(index2) : "";
        return args[0] + (Object)specialColors + start + args[1] + (Object)specialColors + mid + args[0] + (Object)specialColors + end;
    }
}
