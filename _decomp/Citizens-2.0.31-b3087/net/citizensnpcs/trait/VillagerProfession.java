// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.trait;

import org.bukkit.entity.ZombieVillager;
import net.citizensnpcs.api.exception.NPCLoadException;
import net.citizensnpcs.api.util.DataKey;
import org.bukkit.entity.Villager;
import net.citizensnpcs.api.trait.TraitName;
import net.citizensnpcs.api.trait.Trait;

@TraitName("profession")
public class VillagerProfession extends Trait
{
    private Villager.Profession profession;
    private static boolean SUPPORT_ZOMBIE_VILLAGER;
    
    public VillagerProfession() {
        super("profession");
        this.profession = Villager.Profession.FARMER;
    }
    
    public Villager.Profession getProfession() {
        return this.profession;
    }
    
    @Override
    public void load(final DataKey key) throws NPCLoadException {
        try {
            this.profession = Villager.Profession.valueOf(key.getString(""));
            if ("NORMAL".equals(this.profession.name())) {
                this.profession = Villager.Profession.FARMER;
            }
        }
        catch (final IllegalArgumentException ex) {
            throw new NPCLoadException("Invalid profession.");
        }
    }
    
    @Override
    public void onSpawn() {
        if (!this.npc.isSpawned()) {
            return;
        }
        if (this.npc.getEntity() instanceof Villager) {
            ((Villager)this.npc.getEntity()).setProfession(this.profession);
            return;
        }
        if (VillagerProfession.SUPPORT_ZOMBIE_VILLAGER) {
            try {
                if (this.npc.getEntity() instanceof ZombieVillager) {
                    ((ZombieVillager)this.npc.getEntity()).setVillagerProfession(this.profession);
                }
            }
            catch (final Throwable t) {
                VillagerProfession.SUPPORT_ZOMBIE_VILLAGER = false;
            }
        }
    }
    
    @Override
    public void save(final DataKey key) {
        key.setString("", this.profession.name());
    }
    
    public void setProfession(Villager.Profession profession) {
        if ("NORMAL".equals(profession.name())) {
            profession = Villager.Profession.FARMER;
        }
        this.profession = profession;
        this.onSpawn();
    }
    
    @Override
    public String toString() {
        return "Profession{" + this.profession + "}";
    }
    
    static {
        VillagerProfession.SUPPORT_ZOMBIE_VILLAGER = true;
    }
}
