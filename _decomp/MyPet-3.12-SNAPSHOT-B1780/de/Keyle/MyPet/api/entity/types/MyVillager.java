// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.entity.types;

import de.Keyle.MyPet.util.nbt.TagCompound;
import de.Keyle.MyPet.api.entity.DefaultInfo;
import de.Keyle.MyPet.api.entity.MyPetEquipment;
import de.Keyle.MyPet.api.entity.MyPetBaby;
import de.Keyle.MyPet.api.entity.MyPet;

@DefaultInfo(food = { "apple" })
public interface MyVillager extends MyPet, MyPetBaby, MyPetEquipment
{
    int getProfession();
    
    void setProfession(final int p0);
    
    Type getType();
    
    void setType(final Type p0);
    
    int getVillagerLevel();
    
    void setVillagerLevel(final int p0);
    
    void setOriginalData(final TagCompound p0);
    
    TagCompound getOriginalData();
    
    boolean hasOriginalData();
    
    public enum Type
    {
        Desert("desert"), 
        Jungle("jungle"), 
        Plains("plains"), 
        Savanna("savanna"), 
        Snow("snow"), 
        Swamp("swamp"), 
        Taiga("taiga");
        
        String key;
        
        private Type(final String key) {
            this.key = key;
        }
        
        public String getKey() {
            return this.key;
        }
    }
    
    public enum Profession
    {
        NONE("none"), 
        ARMORER("armorer"), 
        BUTCHER("butcher"), 
        CARTOGRAPHER("cartographer"), 
        CLERIC("cleric"), 
        FARMER("farmer"), 
        FISHERMAN("fisherman"), 
        FLETCHER("fletcher"), 
        LEATHERWORKER("leatherworker"), 
        LIBRARIAN("librarian"), 
        MASON("mason"), 
        NITWIT("nitwit"), 
        SHEPHERD("shepherd"), 
        TOOLSMITH("toolsmith"), 
        WEAPONSMITH("weaponsmith");
        
        String key;
        
        private Profession(final String key) {
            this.key = key;
        }
        
        public String getKey() {
            return this.key;
        }
    }
}
