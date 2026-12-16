// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.api.animations.custom;

import eu.decentsoftware.holograms.api.DecentHologramsAPI;
import java.util.ArrayList;
import eu.decentsoftware.holograms.api.utils.config.FileConfig;
import lombok.NonNull;
import java.util.List;
import eu.decentsoftware.holograms.api.DecentHolograms;
import eu.decentsoftware.holograms.api.animations.TextAnimation;

public class CustomTextAnimation extends TextAnimation
{
    private static final DecentHolograms DECENT_HOLOGRAMS;
    private final List<String> steps;
    
    public CustomTextAnimation(@NonNull final String name, final int speed, final int pause, @NonNull final List<String> steps) {
        super(name, speed, pause);
        if (name == null) {
            throw new NullPointerException("name is marked non-null but is null");
        }
        if (steps == null) {
            throw new NullPointerException("steps is marked non-null but is null");
        }
        this.steps = steps;
    }
    
    public CustomTextAnimation(@NonNull final String name, final int speed, final int pause, @NonNull final List<String> steps, final String... aliases) {
        super(name, speed, pause, aliases);
        if (name == null) {
            throw new NullPointerException("name is marked non-null but is null");
        }
        if (steps == null) {
            throw new NullPointerException("steps is marked non-null but is null");
        }
        this.steps = steps;
    }
    
    @Override
    public String animate(@NonNull final String string, final long step, final String... args) {
        if (string == null) {
            throw new NullPointerException("string is marked non-null but is null");
        }
        final int currentStepIndex = this.getCurrentStep(step, this.steps.size() - 1);
        String currentStep = this.steps.get(currentStepIndex);
        currentStep = currentStep.replace("{text}", string);
        return currentStep;
    }
    
    public static CustomTextAnimation fromFile(@NonNull final String fileName) {
        if (fileName == null) {
            throw new NullPointerException("fileName is marked non-null but is null");
        }
        final FileConfig config = new FileConfig(CustomTextAnimation.DECENT_HOLOGRAMS.getPlugin(), "animations/" + fileName);
        String name;
        if (fileName.toLowerCase().startsWith("animation_") && fileName.length() > "animation_".length()) {
            name = fileName.substring("animation_".length(), fileName.length() - 4);
        }
        else {
            name = fileName.substring(0, fileName.length() - 4);
        }
        final int speed = config.isInt("speed") ? config.getInt("speed") : 1;
        final int pause = config.isInt("pause") ? config.getInt("pause") : 1;
        final List<String> steps = config.isList("steps") ? config.getStringList("steps") : new ArrayList<String>();
        return new CustomTextAnimation(name, speed, pause, steps);
    }
    
    static {
        DECENT_HOLOGRAMS = DecentHologramsAPI.get();
    }
}
