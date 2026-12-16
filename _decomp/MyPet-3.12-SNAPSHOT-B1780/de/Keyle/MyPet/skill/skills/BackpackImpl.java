// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.skill.skills;

import de.Keyle.MyPet.util.nbt.TagCompound;
import org.bukkit.entity.Player;
import org.bukkit.Location;
import org.bukkit.event.Event;
import org.bukkit.Bukkit;
import de.Keyle.MyPet.api.event.MyPetInventoryActionEvent;
import de.Keyle.MyPet.api.player.Permissions;
import de.Keyle.MyPet.api.Configuration;
import org.bukkit.GameMode;
import de.Keyle.MyPet.api.Util;
import de.Keyle.MyPet.api.util.locale.Translation;
import org.bukkit.ChatColor;
import de.Keyle.MyPet.MyPetApi;
import de.Keyle.MyPet.api.entity.MyPet;
import de.Keyle.MyPet.api.util.inventory.CustomInventory;
import de.Keyle.MyPet.api.skill.UpgradeComputer;
import de.Keyle.MyPet.api.skill.skills.Backpack;

public class BackpackImpl implements Backpack
{
    protected UpgradeComputer<Number> rows;
    protected UpgradeComputer<Boolean> dropOnDeath;
    protected CustomInventory inv;
    protected MyPet myPet;
    
    public BackpackImpl(final MyPet myPet) {
        this.rows = new UpgradeComputer<Number>(0);
        this.dropOnDeath = new UpgradeComputer<Boolean>(false);
        this.myPet = myPet;
        this.inv = MyPetApi.getCompatUtil().getCompatInstance((Class<? extends CustomInventory>)CustomInventory.class, "util.inventory", "CustomInventory", new Object[0]);
        this.rows.addCallback((newValue, reason) -> this.inv.setSize(newValue.intValue() * 9));
    }
    
    @Override
    public CustomInventory getInventory() {
        return this.inv;
    }
    
    @Override
    public MyPet getMyPet() {
        return this.myPet;
    }
    
    @Override
    public String toPrettyString(final String locale) {
        return "" + ChatColor.GOLD + this.rows.getValue() + ChatColor.RESET + " " + Translation.getString("Name.Rows", locale);
    }
    
    @Override
    public String[] getUpgradeMessage() {
        return new String[] { Util.formatText(Translation.getString("Message.Skill.Inventory.Upgrade", this.myPet.getOwner()), this.myPet.getPetName(), this.getRows().getValue().intValue() * 9) };
    }
    
    @Override
    public boolean activate() {
        if (this.rows.getValue().intValue() <= 0) {
            this.myPet.getOwner().sendMessage(Util.formatText(Translation.getString("Message.Skill.Inventory.NotAvailable", this.myPet.getOwner()), this.myPet.getPetName()));
            return false;
        }
        if (this.myPet.getOwner().getPlayer().isSleeping()) {
            this.myPet.getOwner().sendMessage(Translation.getString("Message.No.CanUse", this.myPet.getOwner()));
            return false;
        }
        if (this.myPet.getOwner().getPlayer().getGameMode() == GameMode.CREATIVE && !Configuration.Skilltree.Skill.Backpack.OPEN_IN_CREATIVE && !Permissions.has(this.myPet.getOwner().getPlayer(), "MyPet.admin", false)) {
            this.myPet.getOwner().sendMessage(Translation.getString("Message.Skill.Inventory.Creative", this.myPet.getOwner()));
            return false;
        }
        final MyPetInventoryActionEvent event = new MyPetInventoryActionEvent(this.myPet, MyPetInventoryActionEvent.Action.Open);
        Bukkit.getServer().getPluginManager().callEvent((Event)event);
        if (event.isCancelled()) {
            this.myPet.getOwner().sendMessage(Util.formatText(Translation.getString("Message.No.AllowedHere", this.myPet.getOwner()), this.myPet.getPetName()));
            return false;
        }
        if (!this.myPet.getLocation().get().getBlock().isLiquid()) {
            this.openInventory(this.myPet.getOwner().getPlayer());
            return true;
        }
        this.myPet.getOwner().sendMessage(Util.formatText(Translation.getString("Message.Skill.Inventory.Swimming", this.myPet.getOwner()), this.myPet.getPetName()));
        return false;
    }
    
    public void openInventory(final Player p) {
        this.inv.setName(this.myPet.getPetName());
        this.inv.open(p);
    }
    
    public void closeInventory() {
        this.inv.close();
    }
    
    @Override
    public void load(final TagCompound tag) {
        this.inv.load(tag);
    }
    
    @Override
    public TagCompound save() {
        final TagCompound nbtTagCompound = new TagCompound();
        this.inv.save(nbtTagCompound);
        return nbtTagCompound;
    }
    
    @Override
    public boolean isActive() {
        return this.rows.getValue().intValue() > 0;
    }
    
    @Override
    public void reset() {
        this.rows.removeAllUpgrades();
        this.dropOnDeath.removeAllUpgrades();
    }
    
    @Override
    public UpgradeComputer<Boolean> getDropOnDeath() {
        return this.dropOnDeath;
    }
    
    @Override
    public UpgradeComputer<Number> getRows() {
        return this.rows;
    }
    
    @Override
    public String toString() {
        return "BackpackImpl{rows=" + this.rows + ", dropOnDeath=" + this.dropOnDeath + '}';
    }
}
