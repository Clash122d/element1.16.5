// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.skill;

import java.lang.reflect.Constructor;
import de.Keyle.MyPet.api.entity.MyPet;
import java.util.Set;
import de.Keyle.MyPet.MyPetApi;
import java.util.HashMap;
import de.Keyle.MyPet.api.skill.skilltree.Skill;
import java.util.Map;
import de.Keyle.MyPet.api.util.service.Load;
import de.Keyle.MyPet.api.util.service.ServiceName;
import de.Keyle.MyPet.api.util.service.ServiceContainer;

@ServiceName("SkillManager")
@Load(Load.State.OnEnable)
public class SkillManager implements ServiceContainer
{
    private Map<Class<? extends Skill>, String> registeredSkillsNames;
    private Map<String, Class<? extends Skill>> registeredNamesSkills;
    
    public SkillManager() {
        this.registeredSkillsNames = new HashMap<Class<? extends Skill>, String>();
        this.registeredNamesSkills = new HashMap<String, Class<? extends Skill>>();
    }
    
    @Override
    public void onDisable() {
        this.registeredSkillsNames.clear();
    }
    
    public void registerSkill(final Class<? extends Skill> clazz) {
        if (!Skill.class.isAssignableFrom(clazz)) {
            MyPetApi.getLogger().warning(clazz.getName() + " doesn't implements Skill!");
            return;
        }
        try {
            final String skillName = this.getSkillName(clazz);
            if (skillName != null) {
                if (!this.registeredNamesSkills.containsKey(skillName) && !this.registeredSkillsNames.containsKey(clazz)) {
                    this.registeredSkillsNames.put(clazz, skillName);
                    this.registeredNamesSkills.put(skillName, clazz);
                }
                else {
                    MyPetApi.getLogger().warning("There is already a skill registered with the the name " + skillName);
                }
                return;
            }
            MyPetApi.getLogger().warning(clazz.getName() + " is not annotated with @SkillName!");
        }
        catch (final Exception e) {
            MyPetApi.getLogger().warning(clazz.getName() + " is not a valid skill!");
        }
    }
    
    public Set<Class<? extends Skill>> getRegisteredSkills() {
        return this.registeredSkillsNames.keySet();
    }
    
    public boolean isValidSkill(final Class clazz) {
        if (clazz == Object.class) {
            return false;
        }
        if (Skill.class.isAssignableFrom(clazz) && clazz.getAnnotation(SkillName.class) != null) {
            return true;
        }
        if (this.isValidSkill(clazz.getSuperclass())) {
            return true;
        }
        for (final Class c : clazz.getInterfaces()) {
            if (this.isValidSkill(c)) {
                return true;
            }
        }
        return false;
    }
    
    public String getSkillName(final Class clazz) {
        if (clazz == Object.class) {
            return null;
        }
        if (Skill.class.isAssignableFrom(clazz)) {
            final SkillName sn = clazz.getAnnotation(SkillName.class);
            if (sn != null) {
                return sn.value();
            }
        }
        String skillName = this.getSkillName(clazz.getSuperclass());
        if (skillName != null) {
            return skillName;
        }
        for (final Class c : clazz.getInterfaces()) {
            skillName = this.getSkillName(c);
            if (skillName != null) {
                return skillName;
            }
        }
        return null;
    }
    
    public Class<? extends Skill> getSkillClass(final String name) {
        return this.registeredNamesSkills.get(name);
    }
    
    public Skill getNewSkillInstance(final Class<? extends Skill> clazz, final MyPet myPet) {
        if (clazz == null) {
            return null;
        }
        try {
            final Constructor<?> ctor = clazz.getConstructor(MyPet.class);
            final Object obj = ctor.newInstance(myPet);
            return (Skill)obj;
        }
        catch (final Exception e) {
            MyPetApi.getLogger().warning(clazz.getName() + " is not a valid skill)!");
            e.printStackTrace();
            return null;
        }
    }
}
