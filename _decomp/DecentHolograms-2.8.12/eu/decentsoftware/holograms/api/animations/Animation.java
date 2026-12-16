// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.api.animations;

import lombok.Generated;
import java.util.Arrays;
import lombok.NonNull;
import java.util.List;

public abstract class Animation
{
    private final String name;
    private final List<String> aliases;
    private final int speed;
    private final int pause;
    
    protected Animation(@NonNull final String name, final int speed, final int pause) {
        this(name, speed, pause, new String[0]);
        if (name == null) {
            throw new NullPointerException("name is marked non-null but is null");
        }
    }
    
    protected Animation(@NonNull final String name, final int speed, final int pause, final String... aliases) {
        if (name == null) {
            throw new NullPointerException("name is marked non-null but is null");
        }
        this.name = name;
        this.speed = speed;
        this.pause = pause;
        this.aliases = Arrays.asList((aliases == null) ? new String[0] : aliases);
    }
    
    protected int getCurrentStep(final long step, final int maxSteps) {
        if (maxSteps <= 0) {
            return 0;
        }
        final long actualStep = step / this.speed;
        final int actualPause = (this.pause <= 0) ? 0 : (this.pause / this.speed);
        final int currentStep = (int)(actualStep % (maxSteps + actualPause));
        return Math.min(currentStep, maxSteps);
    }
    
    public boolean isIdentifier(@NonNull final String string) {
        if (string == null) {
            throw new NullPointerException("string is marked non-null but is null");
        }
        return this.name.equalsIgnoreCase(string) || this.aliases.contains(string.toLowerCase());
    }
    
    @Generated
    public String getName() {
        return this.name;
    }
    
    @Generated
    public List<String> getAliases() {
        return this.aliases;
    }
    
    @Generated
    public int getSpeed() {
        return this.speed;
    }
    
    @Generated
    public int getPause() {
        return this.pause;
    }
}
