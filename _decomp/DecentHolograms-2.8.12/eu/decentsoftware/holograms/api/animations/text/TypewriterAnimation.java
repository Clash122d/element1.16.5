// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.api.animations.text;

import java.util.Iterator;
import java.util.Arrays;
import eu.decentsoftware.holograms.api.utils.Common;
import eu.decentsoftware.holograms.api.utils.color.IridiumColorAPI;
import lombok.NonNull;
import eu.decentsoftware.holograms.api.animations.TextAnimation;

public class TypewriterAnimation extends TextAnimation
{
    public TypewriterAnimation() {
        super("typewriter", 3, 20);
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
        return (Object)specialColors + String.valueOf(Arrays.copyOfRange(stripped.toCharArray(), 0, currentStep));
    }
}
