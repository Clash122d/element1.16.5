// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.skill.experience;

import de.Keyle.MyPet.api.entity.MyPet;

public class DefaultExperienceCalculator implements ExperienceCalculator
{
    @Override
    public double getExpByLevel(final MyPet myPet, final int level) {
        if (level <= 1) {
            return 0.0;
        }
        double tmpExp = 0.0;
        for (int tmpLvl = 1; tmpLvl < level; ++tmpLvl) {
            tmpExp += 7.0 + Math.floor((tmpLvl - 1) * 3.5);
        }
        return tmpExp;
    }
    
    @Override
    public long getVersion() {
        return 1L;
    }
    
    @Override
    public boolean isUsable() {
        return true;
    }
    
    @Override
    public String getIdentifier() {
        return "MyPet";
    }
}
