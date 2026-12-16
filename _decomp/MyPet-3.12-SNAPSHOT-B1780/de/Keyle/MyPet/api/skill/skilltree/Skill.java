// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.skill.skilltree;

import de.Keyle.MyPet.api.entity.MyPet;
import de.Keyle.MyPet.api.util.locale.Translation;
import de.Keyle.MyPet.api.Util;
import de.Keyle.MyPet.api.skill.SkillName;

public interface Skill
{
    default String getName() {
        final SkillName sn = Util.getClassAnnotation(this.getClass(), SkillName.class);
        if (sn != null) {
            return sn.value();
        }
        return null;
    }
    
    default String getName(final String locale) {
        final SkillName sn = Util.getClassAnnotation(this.getClass(), SkillName.class);
        if (sn == null) {
            return null;
        }
        if (sn.translationNode().equalsIgnoreCase("")) {
            return sn.value();
        }
        final String translatedName = Translation.getString(sn.translationNode(), locale);
        if (translatedName.equals(sn.translationNode())) {
            return sn.value();
        }
        return translatedName;
    }
    
    MyPet getMyPet();
    
    boolean isActive();
    
    void reset();
    
    String toPrettyString(final String p0);
    
    String[] getUpgradeMessage();
}
