// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.skill.skills;

import java.util.HashMap;
import java.util.Map;
import de.Keyle.MyPet.api.skill.UpgradeComputer;
import de.Keyle.MyPet.api.skill.SkillName;
import de.Keyle.MyPet.api.skill.ActiveSkill;
import de.Keyle.MyPet.api.util.NBTStorage;
import de.Keyle.MyPet.api.util.Scheduler;
import de.Keyle.MyPet.api.skill.skilltree.Skill;

@SkillName(value = "Beacon", translationNode = "Name.Skill.Beacon")
public interface Beacon extends Skill, Scheduler, NBTStorage, ActiveSkill
{
    UpgradeComputer<Integer> getDuration();
    
    UpgradeComputer<Integer> getNumberOfBuffs();
    
    UpgradeComputer<Number> getRange();
    
    UpgradeComputer getBuff(final Buff p0);
    
    public enum Buff
    {
        Speed("Speed", 1, 0), 
        Haste("Haste", 3, 9), 
        Strength("Strength", 5, 18), 
        JumpBoost("JumpBoost", 8, 1), 
        Regeneration("Regeneration", 10, 10), 
        Resistance("Resistance", 11, 19), 
        FireResistance("FireResistance", 12, 7, false), 
        WaterBreathing("WaterBreathing", 13, 16, false), 
        Invisibility("Invisibility", 14, 25, false), 
        NightVision("NightVision", 16, 8, false), 
        Absorption("Absorption", 22, 26), 
        Luck("Luck", 26, 17, false), 
        HealthBoost("HealthBoost", -1, -1);
        
        private final String name;
        private final int id;
        private final int position;
        private final boolean moreThanOneLevel;
        protected static Map<Integer, Buff> buffPositions;
        protected static Map<Integer, Buff> buffIds;
        
        private Buff(final String name, final int id, final int position) {
            this.name = name;
            this.id = id;
            this.position = position;
            this.moreThanOneLevel = true;
        }
        
        private Buff(final String name, final int id, final int position, final boolean moreThanOneLevel) {
            this.name = name;
            this.id = id;
            this.position = position;
            this.moreThanOneLevel = moreThanOneLevel;
        }
        
        public String getName() {
            return this.name;
        }
        
        public int getId() {
            return this.id;
        }
        
        public int getPosition() {
            return this.position;
        }
        
        public boolean hasMoreThanOneLevel() {
            return this.moreThanOneLevel;
        }
        
        public static Buff getBuffAtPosition(final int positiion) {
            if (Buff.buffPositions.size() == 0) {
                for (final Buff buff : values()) {
                    Buff.buffPositions.put(buff.position, buff);
                }
            }
            return Buff.buffPositions.get(positiion);
        }
        
        public static Buff getBuffByID(final int id) {
            if (Buff.buffIds.size() == 0) {
                for (final Buff buff : values()) {
                    Buff.buffIds.put(buff.id, buff);
                }
            }
            return Buff.buffIds.get(id);
        }
        
        static {
            Buff.buffPositions = new HashMap<Integer, Buff>();
            Buff.buffIds = new HashMap<Integer, Buff>();
        }
    }
    
    public enum BuffReceiver
    {
        Owner, 
        Party, 
        Everyone;
    }
}
