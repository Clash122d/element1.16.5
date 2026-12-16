// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.repository;

import java.util.Iterator;
import java.util.Collection;
import org.bukkit.event.Event;
import de.Keyle.MyPet.api.event.MyPetActivatedEvent;
import de.Keyle.MyPet.util.nbt.TagCompound;
import de.Keyle.MyPet.api.util.NBTStorage;
import de.Keyle.MyPet.api.skill.skilltree.Skill;
import de.Keyle.MyPet.entity.MyPetClass;
import org.bukkit.Bukkit;
import de.Keyle.MyPet.api.event.MyPetLoadEvent;
import de.Keyle.MyPet.api.entity.MyPet;
import java.util.Optional;
import de.Keyle.MyPet.entity.InactiveMyPet;
import de.Keyle.MyPet.api.entity.StoredMyPet;

public class MyPetManager extends de.Keyle.MyPet.api.repository.MyPetManager
{
    @Override
    public StoredMyPet getInactiveMyPetFromMyPet(final StoredMyPet myPet) {
        final InactiveMyPet inactiveMyPet = new InactiveMyPet(myPet.getOwner());
        inactiveMyPet.setUUID(myPet.getUUID());
        inactiveMyPet.setPetName(myPet.getPetName());
        inactiveMyPet.setWorldGroup(myPet.getWorldGroup());
        inactiveMyPet.setExp(myPet.getExp());
        inactiveMyPet.setHealth(myPet.getHealth());
        inactiveMyPet.setSaturation(myPet.getSaturation());
        inactiveMyPet.setRespawnTime(myPet.getRespawnTime());
        inactiveMyPet.setSkills(myPet.getSkillInfo());
        inactiveMyPet.setInfo(myPet.getInfo());
        inactiveMyPet.setPetType(myPet.getPetType());
        inactiveMyPet.setSkilltree(myPet.getSkilltree());
        inactiveMyPet.setLastUsed(myPet.getLastUsed());
        inactiveMyPet.wantsToRespawn = myPet.wantsToRespawn();
        return inactiveMyPet;
    }
    
    @Override
    public Optional<MyPet> activateMyPet(final StoredMyPet storedMyPet) {
        if (storedMyPet == null) {
            return Optional.empty();
        }
        if (!storedMyPet.getOwner().isOnline()) {
            return Optional.empty();
        }
        if (storedMyPet.getOwner().hasMyPet() && !this.deactivateMyPet(storedMyPet.getOwner(), true)) {
            return Optional.empty();
        }
        Event event = new MyPetLoadEvent(storedMyPet);
        Bukkit.getServer().getPluginManager().callEvent(event);
        final MyPet myPet = MyPetClass.getByMyPetType(storedMyPet.getPetType()).getNewMyPetInstance(storedMyPet.getOwner());
        myPet.setUUID(storedMyPet.getUUID());
        myPet.setPetName(storedMyPet.getPetName());
        myPet.setRespawnTime(storedMyPet.getRespawnTime());
        myPet.setWorldGroup(storedMyPet.getWorldGroup());
        myPet.setInfo(storedMyPet.getInfo());
        myPet.setLastUsed(storedMyPet.getLastUsed());
        myPet.setWantsToRespawn(storedMyPet.wantsToRespawn());
        myPet.getExperience().setExp(storedMyPet.getExp());
        myPet.setSkilltree(storedMyPet.getSkilltree());
        final Collection<Skill> skills = myPet.getSkills().all();
        if (skills.size() > 0) {
            for (final Skill skill : skills) {
                if (skill instanceof NBTStorage) {
                    final NBTStorage storageSkill = (NBTStorage)skill;
                    if (!storedMyPet.getSkillInfo().getCompoundData().containsKey(skill.getName())) {
                        continue;
                    }
                    storageSkill.load(storedMyPet.getSkillInfo().getAs(skill.getName(), TagCompound.class));
                }
            }
        }
        myPet.setHealth(storedMyPet.getHealth());
        myPet.setSaturation(storedMyPet.getSaturation());
        this.mActivePetsPlayer.put((Object)myPet, (Object)myPet.getOwner());
        event = new MyPetActivatedEvent(myPet);
        Bukkit.getServer().getPluginManager().callEvent(event);
        return Optional.of(myPet);
    }
}
