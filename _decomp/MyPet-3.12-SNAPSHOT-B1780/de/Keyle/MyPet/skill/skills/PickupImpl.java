// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.skill.skills;

import de.Keyle.MyPet.api.entity.MyPetBukkitEntity;
import de.Keyle.MyPet.util.nbt.TagByte;
import de.Keyle.MyPet.util.nbt.TagCompound;
import de.Keyle.MyPet.api.util.inventory.CustomInventory;
import org.bukkit.inventory.ItemStack;
import java.util.Iterator;
import org.bukkit.entity.ExperienceOrb;
import de.Keyle.MyPet.api.compat.SoundCompat;
import de.Keyle.MyPet.MyPetApi;
import org.bukkit.event.player.PlayerPickupItemEvent;
import de.Keyle.MyPet.api.event.MyPetPickupItemEvent;
import org.bukkit.entity.Item;
import org.bukkit.entity.Entity;
import de.Keyle.MyPet.api.Configuration;
import org.bukkit.GameMode;
import de.Keyle.MyPet.api.player.Permissions;
import org.bukkit.event.Event;
import org.bukkit.Bukkit;
import de.Keyle.MyPet.api.event.MyPetInventoryActionEvent;
import de.Keyle.MyPet.api.skill.skilltree.Skill;
import de.Keyle.MyPet.api.Util;
import org.bukkit.ChatColor;
import de.Keyle.MyPet.api.util.locale.Translation;
import de.Keyle.MyPet.api.entity.MyPet;
import de.Keyle.MyPet.api.skill.UpgradeComputer;
import de.Keyle.MyPet.api.skill.skills.Pickup;

public class PickupImpl implements Pickup
{
    protected UpgradeComputer<Number> range;
    protected UpgradeComputer<Boolean> expPickup;
    private boolean pickup;
    private MyPet myPet;
    
    public PickupImpl(final MyPet myPet) {
        this.range = new UpgradeComputer<Number>(0);
        this.expPickup = new UpgradeComputer<Boolean>(false);
        this.pickup = false;
        this.myPet = myPet;
    }
    
    @Override
    public MyPet getMyPet() {
        return this.myPet;
    }
    
    @Override
    public boolean isActive() {
        return this.range.getValue().doubleValue() > 0.0;
    }
    
    @Override
    public void reset() {
        this.range.removeAllUpgrades();
        this.expPickup.removeAllUpgrades();
    }
    
    @Override
    public String toPrettyString(final String locale) {
        return Translation.getString("Name.Range", locale) + ": " + ChatColor.GOLD + String.format("%1.2f", this.range.getValue().doubleValue()) + ChatColor.RESET + " " + Translation.getString("Name.Blocks", locale);
    }
    
    @Override
    public String[] getUpgradeMessage() {
        return new String[] { Util.formatText(Translation.getString("Message.Skill.Pickup.Upgrade", this.myPet.getOwner().getLanguage()), this.myPet.getPetName(), String.format("%1.2f", this.getRange().getValue().doubleValue())) };
    }
    
    @Override
    public boolean activate() {
        if (!this.isActive()) {
            this.myPet.getOwner().sendMessage(Util.formatText(Translation.getString("Message.No.Skill", this.myPet.getOwner()), this.myPet.getPetName(), this.getName(this.myPet.getOwner().getLanguage())));
            return false;
        }
        if (this.myPet.getSkills().isActive(BackpackImpl.class)) {
            if (this.pickup) {
                this.pickup = false;
            }
            else {
                final MyPetInventoryActionEvent event = new MyPetInventoryActionEvent(this.myPet, MyPetInventoryActionEvent.Action.Pickup);
                Bukkit.getServer().getPluginManager().callEvent((Event)event);
                if (!event.isCancelled()) {
                    this.pickup = true;
                }
            }
            final String mode = this.pickup ? Translation.getString("Name.Enabled", this.myPet.getOwner()) : Translation.getString("Name.Disabled", this.myPet.getOwner());
            this.myPet.getOwner().sendMessage(Util.formatText(Translation.getString("Message.Skill.Pickup.StartStop", this.myPet.getOwner()), this.myPet.getPetName(), mode));
            return true;
        }
        this.myPet.getOwner().sendMessage(Util.formatText(Translation.getString("Message.Skill.Pickup.NoInventory", this.myPet.getOwner()), this.myPet.getPetName()));
        return false;
    }
    
    @Override
    public void schedule() {
        final MyPetInventoryActionEvent event = new MyPetInventoryActionEvent(this.myPet, MyPetInventoryActionEvent.Action.Use);
        Bukkit.getServer().getPluginManager().callEvent((Event)event);
        if (this.pickup && (event.isCancelled() || !Permissions.hasExtended(this.myPet.getOwner().getPlayer(), "MyPet.extended.pickup"))) {
            this.pickup = false;
            this.myPet.getOwner().sendMessage(Util.formatText(Translation.getString("Message.Skill.Pickup.StartStop", this.myPet.getOwner().getPlayer()), this.myPet.getPetName(), Translation.getString("Name.Disabled", this.myPet.getOwner())));
            return;
        }
        if (this.pickup && this.myPet.getOwner().getPlayer().getGameMode() == GameMode.CREATIVE && !Configuration.Skilltree.Skill.Backpack.OPEN_IN_CREATIVE && !Permissions.has(this.myPet.getOwner().getPlayer(), "MyPet.admin", false)) {
            this.myPet.getOwner().sendMessage(Translation.getString("Message.Skill.Pickup.Creative", this.myPet.getOwner()));
            this.pickup = false;
            return;
        }
        if (this.isActive() && this.pickup && this.myPet.getStatus() == MyPet.PetState.Here && this.myPet.getSkills().isActive(BackpackImpl.class)) {
            this.myPet.getEntity().ifPresent(petEntity -> {
                final double range = this.range.getValue().doubleValue();
                petEntity.getNearbyEntities(range, range, range).iterator();
                final Iterator iterator;
                while (iterator.hasNext()) {
                    final Entity entity = iterator.next();
                    if (!entity.isDead()) {
                        if (entity instanceof Item) {
                            final Item itemEntity = (Item)entity;
                            final ItemStack itemStack = itemEntity.getItemStack();
                            if (itemEntity.getPickupDelay() <= 0 && itemStack.getAmount() > 0) {
                                final MyPetPickupItemEvent petPickupEvent = new MyPetPickupItemEvent(this.myPet, itemEntity);
                                Bukkit.getServer().getPluginManager().callEvent((Event)petPickupEvent);
                                if (petPickupEvent.isCancelled()) {
                                    continue;
                                }
                                else {
                                    final PlayerPickupItemEvent playerPickupEvent = new PlayerPickupItemEvent(this.myPet.getOwner().getPlayer(), itemEntity, 0);
                                    Bukkit.getServer().getPluginManager().callEvent((Event)playerPickupEvent);
                                    if (playerPickupEvent.isCancelled()) {
                                        continue;
                                    }
                                    else {
                                        final ItemStack itemStack2 = itemEntity.getItemStack();
                                        final CustomInventory inv = this.myPet.getSkills().get(BackpackImpl.class).getInventory();
                                        final int itemAmount = inv.addItem(itemStack2);
                                        if (itemAmount == 0) {
                                            MyPetApi.getPlatformHelper().doPickupAnimation((Entity)petEntity, (Entity)itemEntity);
                                            petEntity.getHandle().makeSound(SoundCompat.ITEM_PICKUP.get(), 0.2f, 1.0f);
                                            itemStack2.setAmount(0);
                                            itemEntity.remove();
                                        }
                                        else {
                                            itemStack2.setAmount(itemAmount);
                                            itemEntity.setItemStack(itemStack2);
                                        }
                                    }
                                }
                            }
                            else {
                                continue;
                            }
                        }
                        else if (this.expPickup.getValue() && entity instanceof ExperienceOrb) {
                            final ExperienceOrb expEntity = (ExperienceOrb)entity;
                            this.myPet.getOwner().getPlayer().giveExp(expEntity.getExperience());
                            MyPetApi.getPlatformHelper().doPickupAnimation((Entity)petEntity, (Entity)expEntity);
                            expEntity.setExperience(0);
                            expEntity.remove();
                        }
                        else {
                            continue;
                        }
                    }
                }
            });
        }
    }
    
    @Override
    public void load(final TagCompound compound) {
        this.pickup = compound.getAs("Active", TagByte.class).getBooleanData();
    }
    
    @Override
    public TagCompound save() {
        final TagCompound nbtTagCompound = new TagCompound();
        nbtTagCompound.getCompoundData().put("Active", new TagByte(this.pickup));
        return nbtTagCompound;
    }
    
    @Override
    public UpgradeComputer<Number> getRange() {
        return this.range;
    }
    
    @Override
    public UpgradeComputer<Boolean> getExpPickup() {
        return this.expPickup;
    }
    
    @Override
    public String toString() {
        return "PickupImpl{range=" + this.range.getValue().doubleValue() + ", expPickup=" + this.expPickup + ", pickup=" + this.pickup + '}';
    }
}
