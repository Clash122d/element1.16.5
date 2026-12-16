// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.skill.experience;

import de.Keyle.MyPet.api.entity.MyPet;

public interface ExperienceCalculator
{
    double getExpByLevel(final MyPet p0, final int p1);
    
    long getVersion();
    
    boolean isUsable();
    
    String getIdentifier();
}
