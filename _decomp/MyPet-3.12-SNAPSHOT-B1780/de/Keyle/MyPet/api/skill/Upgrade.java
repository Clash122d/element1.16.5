// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.skill;

import de.Keyle.MyPet.api.skill.skilltree.Skill;

public interface Upgrade<T extends Skill>
{
    void apply(final T p0);
    
    void invert(final T p0);
}
