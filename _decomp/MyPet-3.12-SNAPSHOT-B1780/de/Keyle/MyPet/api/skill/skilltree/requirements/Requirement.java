// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.skill.skilltree.requirements;

import de.Keyle.MyPet.api.util.configuration.settings.Settings;
import de.Keyle.MyPet.api.entity.MyPet;
import de.Keyle.MyPet.api.skill.skilltree.Skilltree;

public interface Requirement
{
    boolean check(final Skilltree p0, final MyPet p1, final Settings p2);
}
