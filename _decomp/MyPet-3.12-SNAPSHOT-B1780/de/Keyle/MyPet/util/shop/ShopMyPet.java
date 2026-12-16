// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.shop;

import java.util.List;
import java.util.Iterator;
import de.Keyle.MyPet.commands.admin.CommandOptionCreate;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.event.Event;
import org.bukkit.Bukkit;
import de.Keyle.MyPet.api.event.MyPetSelectSkilltreeEvent;
import de.Keyle.MyPet.api.util.locale.Translation;
import de.Keyle.MyPet.api.util.NotImplemented;
import java.util.Optional;
import de.Keyle.MyPet.api.util.Colorizer;
import org.bukkit.ChatColor;
import de.Keyle.MyPet.api.util.service.types.EggIconService;
import de.Keyle.MyPet.MyPetApi;
import de.Keyle.MyPet.util.nbt.TagCompound;
import de.Keyle.MyPet.api.skill.skilltree.Skilltree;
import de.Keyle.MyPet.api.entity.MyPetType;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import java.util.UUID;
import de.Keyle.MyPet.api.gui.IconMenuItem;
import de.Keyle.MyPet.api.entity.StoredMyPet;

public class ShopMyPet implements StoredMyPet
{
    protected double price;
    protected IconMenuItem icon;
    protected String name;
    protected int position;
    protected UUID uuid;
    protected MyPetPlayer petOwner;
    protected String petName;
    protected String worldGroup;
    protected double exp;
    protected MyPetType petType;
    protected Skilltree skilltree;
    protected TagCompound NBTSkills;
    protected TagCompound NBTextendetInfo;
    
    public ShopMyPet(final String name) {
        this.price = 0.0;
        this.position = -1;
        this.uuid = null;
        this.petOwner = null;
        this.petName = "";
        this.worldGroup = "";
        this.exp = 0.0;
        this.petType = MyPetType.Wolf;
        this.skilltree = null;
        this.name = name;
        this.icon = new IconMenuItem();
    }
    
    public int getPosition() {
        return this.position;
    }
    
    public void setPosition(final int position) {
        this.position = position;
    }
    
    public IconMenuItem getIcon() {
        final IconMenuItem icon = this.icon.clone();
        final Optional<EggIconService> egg = MyPetApi.getServiceManager().getService((Class<? extends EggIconService>)EggIconService.class);
        egg.ifPresent(eggIconService -> eggIconService.updateIcon(this.petType, icon));
        icon.setTitle(ChatColor.AQUA + Colorizer.setColors(this.getPetName()));
        return icon;
    }
    
    public void setIcon(final IconMenuItem icon) {
        this.icon = icon;
    }
    
    public double getPrice() {
        return this.price;
    }
    
    public void setPrice(final double price) {
        this.price = price;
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
        return MyPetApi.getMyPetInfo().getStartHP(this.getPetType());
    }
    
    @NotImplemented
    @Override
    public void setHealth(final double health) {
    }
    
    @Override
    public double getSaturation() {
        return 100.0;
    }
    
    @NotImplemented
    @Override
    public void setSaturation(final double value) {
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
        if (this.petName != null) {
            return Colorizer.setColors(this.petName);
        }
        if (this.petOwner != null) {
            return Colorizer.setColors(Translation.getString("Name." + this.petType.name(), this.petOwner));
        }
        return "MyPet";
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
    }
    
    @Override
    public boolean wantsToRespawn() {
        return true;
    }
    
    @NotImplemented
    @Override
    public void setWantsToRespawn(final boolean wantsToRespawn) {
    }
    
    @Override
    public int getRespawnTime() {
        return 0;
    }
    
    @NotImplemented
    @Override
    public void setRespawnTime(final int respawnTime) {
    }
    
    @Override
    public Skilltree getSkilltree() {
        return this.skilltree;
    }
    
    @Override
    public boolean setSkilltree(final Skilltree skilltree) {
        this.skilltree = skilltree;
        final MyPetSelectSkilltreeEvent selectEvent = new MyPetSelectSkilltreeEvent(this, skilltree, MyPetSelectSkilltreeEvent.Source.Shop);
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
    
    @NotImplemented
    @Override
    public void setUUID(final UUID uuid) {
    }
    
    @Override
    public String getWorldGroup() {
        return this.worldGroup;
    }
    
    @Override
    public long getLastUsed() {
        return System.currentTimeMillis();
    }
    
    @NotImplemented
    @Override
    public void setLastUsed(final long lastUsed) {
    }
    
    @Override
    public void setWorldGroup(final String worldGroup) {
        if (worldGroup != null) {
            this.worldGroup = worldGroup;
        }
    }
    
    public void load(final ConfigurationSection config) {
        if (config == null) {
            return;
        }
        this.price = config.getDouble("Price", 0.0);
        this.position = config.getInt("Position", -1);
        this.petType = MyPetType.byName(config.getString("PetType", "Pig"));
        this.exp = config.getDouble("EXP");
        this.petName = config.getString("Name", (String)null);
        final Skilltree skilltree = MyPetApi.getSkilltreeManager().getSkilltree(config.getString("Skilltree", (String)null));
        if (skilltree != null && skilltree.getMobTypes().contains(this.petType)) {
            this.skilltree = skilltree;
        }
        for (final String line : config.getStringList("Description")) {
            this.icon.addLoreLine(ChatColor.RESET + Colorizer.setColors(line));
        }
        final List<String> options = config.getStringList("Options");
        if (options != null && options.size() > 0) {
            final TagCompound compound = new TagCompound();
            final String[] optionsArray = options.toArray(new String[0]);
            CommandOptionCreate.createInfo(this.petType, optionsArray, compound);
            this.NBTextendetInfo = compound;
        }
    }
    
    @Override
    public String toString() {
        return "ShopMyPet{type=" + this.getPetType().name() + ", exp=" + this.getExp() + ", worldgroup=" + this.worldGroup + ((this.skilltree != null) ? (", skilltree=" + this.skilltree.getName()) : "") + "}";
    }
}
