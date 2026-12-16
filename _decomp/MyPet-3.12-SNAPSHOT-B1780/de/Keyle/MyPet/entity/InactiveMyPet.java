// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.entity;

import java.util.Iterator;
import de.Keyle.MyPet.api.skill.skilltree.Skill;
import java.util.Collection;
import de.Keyle.MyPet.util.nbt.TagByte;
import de.Keyle.MyPet.util.nbt.TagLong;
import de.Keyle.MyPet.util.nbt.TagInt;
import de.Keyle.MyPet.util.nbt.TagDouble;
import de.Keyle.MyPet.util.nbt.TagString;
import org.bukkit.event.Event;
import org.bukkit.Bukkit;
import de.Keyle.MyPet.api.event.MyPetSelectSkilltreeEvent;
import de.Keyle.MyPet.api.Util;
import de.Keyle.MyPet.MyPetApi;
import de.Keyle.MyPet.util.nbt.TagCompound;
import de.Keyle.MyPet.api.skill.skilltree.Skilltree;
import de.Keyle.MyPet.api.entity.MyPetType;
import java.util.UUID;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import de.Keyle.MyPet.api.util.NBTStorage;
import de.Keyle.MyPet.api.entity.StoredMyPet;

public class InactiveMyPet implements StoredMyPet, NBTStorage
{
    private MyPetPlayer petOwner;
    private UUID uuid;
    private String petName;
    private String worldGroup;
    private double health;
    private double saturation;
    private int respawnTime;
    private double exp;
    protected long lastUsed;
    private MyPetType petType;
    private Skilltree skilltree;
    private TagCompound NBTSkills;
    private TagCompound NBTextendetInfo;
    public boolean wantsToRespawn;
    
    public InactiveMyPet(final MyPetPlayer petOwner) throws IllegalArgumentException {
        this.uuid = null;
        this.petName = "";
        this.worldGroup = "";
        this.health = -1.0;
        this.saturation = 100.0;
        this.respawnTime = 0;
        this.exp = 0.0;
        this.lastUsed = -1L;
        this.petType = MyPetType.Wolf;
        this.skilltree = null;
        this.wantsToRespawn = false;
        if (petOwner == null) {
            throw new IllegalArgumentException("Owner must not be null.");
        }
        this.petOwner = petOwner;
    }
    
    @Override
    public double getExp() {
        return this.exp;
    }
    
    @Override
    public void setExp(final double exp) {
        this.exp = exp;
    }
    
    @Override
    public double getHealth() {
        return this.health;
    }
    
    @Override
    public void setHealth(final double health) {
        this.health = health;
    }
    
    @Override
    public double getSaturation() {
        return this.saturation;
    }
    
    public double getHungerValue() {
        return this.getSaturation();
    }
    
    @Override
    public void setSaturation(final double value) {
        if (!Double.isNaN(value) && !Double.isInfinite(value)) {
            this.saturation = Math.max(1.0, Math.min(100.0, value));
        }
        else {
            MyPetApi.getLogger().warning("Saturation was set to an invalid number!\n" + Util.stackTraceToString());
        }
    }
    
    @Override
    public TagCompound getInfo() {
        if (this.NBTextendetInfo == null) {
            this.NBTextendetInfo = new TagCompound();
        }
        return this.NBTextendetInfo;
    }
    
    @Override
    public void setInfo(final TagCompound info) {
        this.NBTextendetInfo = info;
    }
    
    @Override
    public void setOwner(final MyPetPlayer owner) {
        this.petOwner = owner;
    }
    
    @Override
    public MyPetPlayer getOwner() {
        return this.petOwner;
    }
    
    @Override
    public String getPetName() {
        return this.petName;
    }
    
    @Override
    public void setPetName(final String petName) {
        this.petName = petName;
    }
    
    @Override
    public MyPetType getPetType() {
        return this.petType;
    }
    
    @Override
    public void setPetType(final MyPetType petType) {
        this.petType = petType;
        if (this.respawnTime <= 0 && this.health == -1.0) {
            this.health = MyPetApi.getMyPetInfo().getStartHP(petType);
        }
    }
    
    @Override
    public boolean wantsToRespawn() {
        return this.wantsToRespawn;
    }
    
    @Override
    public void setWantsToRespawn(final boolean wantsToRespawn) {
        this.wantsToRespawn = wantsToRespawn;
    }
    
    @Override
    public int getRespawnTime() {
        return this.respawnTime;
    }
    
    @Override
    public void setRespawnTime(final int respawnTime) {
        this.respawnTime = respawnTime;
    }
    
    @Override
    public Skilltree getSkilltree() {
        return this.skilltree;
    }
    
    @Override
    public boolean setSkilltree(final Skilltree skilltree) {
        this.skilltree = skilltree;
        return true;
    }
    
    public boolean setSkilltree(final Skilltree skilltree, final MyPetSelectSkilltreeEvent.Source source) {
        this.skilltree = skilltree;
        final MyPetSelectSkilltreeEvent selectEvent = new MyPetSelectSkilltreeEvent(this, skilltree, source);
        Bukkit.getServer().getPluginManager().callEvent((Event)selectEvent);
        return true;
    }
    
    @Override
    public TagCompound getSkillInfo() {
        if (this.NBTSkills == null) {
            this.NBTSkills = new TagCompound();
        }
        return this.NBTSkills;
    }
    
    @Override
    public void setSkills(final TagCompound skills) {
        this.NBTSkills = skills;
    }
    
    @Override
    public UUID getUUID() {
        if (this.uuid == null) {
            this.uuid = UUID.randomUUID();
        }
        return this.uuid;
    }
    
    @Override
    public void setUUID(final UUID uuid) {
        this.uuid = uuid;
    }
    
    @Override
    public String getWorldGroup() {
        return this.worldGroup;
    }
    
    @Override
    public long getLastUsed() {
        return this.lastUsed;
    }
    
    @Override
    public void setLastUsed(final long lastUsed) {
        this.lastUsed = lastUsed;
    }
    
    @Override
    public void setWorldGroup(final String worldGroup) {
        if (worldGroup != null) {
            this.worldGroup = worldGroup;
        }
    }
    
    @Override
    public void load(final TagCompound myPetNBT) {
        if (myPetNBT.getCompoundData().containsKey("UUID")) {
            this.uuid = UUID.fromString(myPetNBT.getAs("UUID", TagString.class).getStringData());
        }
        this.exp = myPetNBT.getAs("Exp", TagDouble.class).getDoubleData();
        if (myPetNBT.containsKeyAs("Health", TagInt.class)) {
            this.health = myPetNBT.getAs("Health", TagInt.class).getIntData();
        }
        else if (myPetNBT.containsKeyAs("Health", TagDouble.class)) {
            this.health = myPetNBT.getAs("Health", TagDouble.class).getDoubleData();
        }
        this.respawnTime = myPetNBT.getAs("Respawntime", TagInt.class).getIntData();
        this.petName = myPetNBT.getAs("Name", TagString.class).getStringData();
        if (myPetNBT.getCompoundData().containsKey("Type")) {
            this.petType = MyPetType.valueOf(myPetNBT.getAs("Type", TagString.class).getStringData());
        }
        if (myPetNBT.getCompoundData().containsKey("LastUsed")) {
            this.lastUsed = myPetNBT.getAs("LastUsed", TagLong.class).getLongData();
        }
        if (myPetNBT.getCompoundData().containsKey("Skilltree")) {
            final String skillTreeName = myPetNBT.getAs("Skilltree", TagString.class).getStringData();
            if (skillTreeName != null) {
                final Skilltree skilltree = MyPetApi.getSkilltreeManager().getSkilltree(skillTreeName);
                if (skilltree.getMobTypes().contains(this.getPetType())) {
                    this.skilltree = skilltree;
                }
            }
        }
        if (myPetNBT.containsKeyAs("Hunger", TagInt.class)) {
            this.saturation = myPetNBT.getAs("Hunger", TagInt.class).getIntData();
        }
        else if (myPetNBT.containsKeyAs("Hunger", TagDouble.class)) {
            this.saturation = myPetNBT.getAs("Hunger", TagDouble.class).getDoubleData();
        }
        if (myPetNBT.getCompoundData().containsKey("WorldGroup")) {
            this.worldGroup = myPetNBT.getAs("WorldGroup", TagString.class).getStringData();
        }
        if (myPetNBT.getCompoundData().containsKey("Wants-To-Respawn")) {
            this.wantsToRespawn = myPetNBT.getAs("Wants-To-Respawn", TagByte.class).getBooleanData();
        }
        this.setSkills(myPetNBT.getAs("Skills", TagCompound.class));
        this.setInfo(myPetNBT.getAs("Info", TagCompound.class));
    }
    
    @Override
    public TagCompound save() {
        final TagCompound petNBT = new TagCompound();
        petNBT.getCompoundData().put("UUID", new TagString(this.getUUID().toString()));
        petNBT.getCompoundData().put("Type", new TagString(this.petType.name()));
        petNBT.getCompoundData().put("Health", new TagDouble(this.health));
        petNBT.getCompoundData().put("Respawntime", new TagInt(this.respawnTime));
        petNBT.getCompoundData().put("Hunger", new TagDouble(this.saturation));
        petNBT.getCompoundData().put("Name", new TagString(this.petName));
        petNBT.getCompoundData().put("WorldGroup", new TagString(this.worldGroup));
        petNBT.getCompoundData().put("Exp", new TagDouble(this.exp));
        petNBT.getCompoundData().put("LastUsed", new TagLong(this.lastUsed));
        petNBT.getCompoundData().put("Info", this.getInfo());
        petNBT.getCompoundData().put("Internal-Owner-UUID", new TagString(this.petOwner.getInternalUUID().toString()));
        petNBT.getCompoundData().put("Wants-To-Respawn", new TagByte(this.wantsToRespawn));
        if (this.skilltree != null) {
            petNBT.getCompoundData().put("Skilltree", new TagString(this.skilltree.getName()));
        }
        petNBT.getCompoundData().put("Skills", this.getSkillInfo());
        return petNBT;
    }
    
    public void setSkills(final Collection<Skill> skills) {
        if (this.NBTSkills == null) {
            this.NBTSkills = new TagCompound();
        }
        for (final Skill skill : skills) {
            if (skill instanceof NBTStorage) {
                final NBTStorage storageSkill = (NBTStorage)skill;
                final TagCompound s = storageSkill.save();
                if (s == null) {
                    continue;
                }
                this.NBTSkills.getCompoundData().put(skill.getName(), s);
            }
        }
    }
    
    @Override
    public String toString() {
        return "InactiveMyPet{type=" + this.getPetType().name() + ", owner=" + this.getOwner().getName() + ", name=" + this.petName + ", exp=" + this.getExp() + ", health=" + this.getHealth() + ", worldgroup=" + this.worldGroup + ((this.skilltree != null) ? (", skilltree=" + this.skilltree.getName()) : "") + "}";
    }
}
