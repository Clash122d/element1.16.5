// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.skill;

import java.util.Set;
import java.util.Iterator;
import de.Keyle.MyPet.api.Util;
import java.util.HashSet;
import de.Keyle.MyPet.MyPetApi;
import java.util.HashMap;
import com.google.common.collect.HashBiMap;
import de.Keyle.MyPet.api.entity.MyPet;
import java.util.Map;
import de.Keyle.MyPet.api.skill.skilltree.Skill;
import com.google.common.collect.BiMap;

public class Skills
{
    private BiMap<String, Skill> skills;
    private Map<Class<? extends Skill>, Skill> skillClasses;
    
    public Skills(final MyPet myPet) {
        this.skills = (BiMap<String, Skill>)HashBiMap.create();
        this.skillClasses = new HashMap<Class<? extends Skill>, Skill>();
        for (final Class<? extends Skill> clazz : MyPetApi.getSkillManager().getRegisteredSkills()) {
            try {
                final Skill skill = MyPetApi.getSkillManager().getNewSkillInstance(clazz, myPet);
                this.skills.put((Object)skill.getName(), (Object)skill);
                final Set<Class<? extends Skill>> result = new HashSet<Class<? extends Skill>>();
                Util.getClassParents(clazz, Skill.class, result);
                for (final Class<? extends Skill> c : result) {
                    this.skillClasses.put(c, skill);
                }
            }
            catch (final Exception e) {
                e.printStackTrace();
            }
        }
    }
    
    public Skill get(final String skillName) {
        return (Skill)this.skills.get((Object)skillName);
    }
    
    public <T extends Skill> T get(final Class<T> clazz) {
        return (T)this.skillClasses.get(clazz);
    }
    
    public Set<Skill> all() {
        return this.skills.values();
    }
    
    public Set<String> getNames() {
        return this.skills.keySet();
    }
    
    public boolean has(final String skillName) {
        return this.skills.containsKey((Object)skillName);
    }
    
    public boolean has(final Class<? extends Skill> clazz) {
        return this.skillClasses.containsKey(clazz);
    }
    
    public boolean isActive(final String skillName) {
        final Skill skill = this.get(skillName);
        return skill != null && skill.isActive();
    }
    
    public boolean isActive(final Class<? extends Skill> clazz) {
        final Skill skill = this.get(clazz);
        return skill != null && skill.isActive();
    }
}
