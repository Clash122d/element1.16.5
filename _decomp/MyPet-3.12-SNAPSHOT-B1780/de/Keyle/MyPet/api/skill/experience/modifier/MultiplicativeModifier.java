// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.skill.experience.modifier;

public class MultiplicativeModifier extends ExperienceModifier
{
    private double modifier;
    
    public MultiplicativeModifier(final double modifier) {
        this.modifier = 1.0;
        this.modifier = modifier;
    }
    
    public MultiplicativeModifier() {
        this.modifier = 1.0;
    }
    
    @Override
    public double modify(final double experience, final double baseExperience) {
        return experience * this.modifier;
    }
    
    public void setModifier(final double modifier) {
        this.modifier = modifier;
    }
    
    public double getModifier() {
        return this.modifier;
    }
}
