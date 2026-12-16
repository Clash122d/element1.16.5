// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.skill.skills;

import de.Keyle.MyPet.util.nbt.TagInt;
import de.Keyle.MyPet.util.nbt.TagString;
import de.Keyle.MyPet.util.nbt.TagByte;
import de.Keyle.MyPet.util.nbt.TagIntArray;
import de.Keyle.MyPet.util.nbt.TagCompound;
import java.util.List;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.potion.PotionEffect;
import java.util.ArrayList;
import de.Keyle.MyPet.api.compat.ParticleCompat;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.entity.HumanEntity;
import org.bukkit.plugin.Plugin;
import de.Keyle.MyPet.MyPetApi;
import de.Keyle.MyPet.api.gui.IconMenuItem;
import de.Keyle.MyPet.api.util.inventory.meta.IconMeta;
import org.bukkit.inventory.meta.ItemMeta;
import de.Keyle.MyPet.api.Util;
import java.util.Collection;
import de.Keyle.MyPet.api.gui.IconMenu;
import de.Keyle.MyPet.api.util.locale.Translation;
import org.bukkit.ChatColor;
import java.util.Iterator;
import org.bukkit.inventory.ItemStack;
import de.Keyle.MyPet.api.util.EnumSelector;
import org.bukkit.Material;
import de.Keyle.MyPet.api.Configuration;
import java.util.HashSet;
import java.util.HashMap;
import java.util.Set;
import de.Keyle.MyPet.api.entity.MyPet;
import java.util.Map;
import de.Keyle.MyPet.api.skill.UpgradeComputer;
import de.Keyle.MyPet.api.util.inventory.meta.SkullMeta;
import de.Keyle.MyPet.api.skill.skills.Beacon;

public class BeaconImpl implements Beacon
{
    SkullMeta disabledMeta;
    SkullMeta partyMeta;
    SkullMeta everyoneMeta;
    org.bukkit.inventory.meta.SkullMeta ownerMeta;
    protected UpgradeComputer<Integer> duration;
    protected UpgradeComputer<Number> range;
    protected UpgradeComputer<Integer> selectableBuffs;
    protected Map<Buff, UpgradeComputer> buffLevel;
    protected MyPet myPet;
    protected boolean active;
    protected int hungerDecreaseTimer;
    protected BuffReceiver receiver;
    protected int beaconTimer;
    protected Set<Buff> selectedBuffs;
    
    public BeaconImpl(final MyPet myPet) {
        this.disabledMeta = new SkullMeta();
        this.partyMeta = new SkullMeta();
        this.everyoneMeta = new SkullMeta();
        this.duration = new UpgradeComputer<Integer>(0);
        this.range = new UpgradeComputer<Number>(0);
        this.selectableBuffs = new UpgradeComputer<Integer>(0);
        this.buffLevel = new HashMap<Buff, UpgradeComputer>();
        this.active = false;
        this.receiver = BuffReceiver.Owner;
        this.beaconTimer = 0;
        this.selectedBuffs = new HashSet<Buff>();
        this.myPet = myPet;
        this.hungerDecreaseTimer = Configuration.Skilltree.Skill.Beacon.HUNGER_DECREASE_TIME;
        if (!Configuration.Skilltree.Skill.Beacon.DISABLE_HEAD_TEXTURE) {
            this.disabledMeta.setOwner("NeverUsed0000001");
            this.disabledMeta.setTexture("http://textures.minecraft.net/texture/de9b8aae7f9cc76d625ccb8abc686f30d38f9e6c42533098b9ad577f91c333c");
            this.everyoneMeta.setOwner("NeverUsed0000002");
            this.everyoneMeta.setTexture("http://textures.minecraft.net/texture/b1dd4fe4a429abd665dfdb3e21321d6efa6a6b5e7b956db9c5d59c9efab25");
            this.partyMeta.setOwner("NeverUsed0000003");
            this.partyMeta.setTexture("http://textures.minecraft.net/texture/5a5ab05ea254c32e3c48f3fdcf9fd9d77d3cba04e6b5ec2e68b3cbdcfac3fd");
            (this.ownerMeta = (org.bukkit.inventory.meta.SkullMeta)new ItemStack((Material)EnumSelector.find(Material.class, "SKULL_ITEM", "PLAYER_HEAD")).getItemMeta()).setOwner(myPet.getOwner().getName());
        }
        for (final Buff buff : Buff.values()) {
            UpgradeComputer upgradeComputer;
            if (buff.hasMoreThanOneLevel()) {
                upgradeComputer = new UpgradeComputer((T)0);
            }
            else {
                upgradeComputer = new UpgradeComputer((T)false);
            }
            this.buffLevel.put(buff, upgradeComputer);
            final UpgradeComputer.UpgradeCallback callback = (newValue, reason) -> {
                if (reason == UpgradeComputer.CallbackReason.Remove) {
                    if (upgradeComputer.getValue() instanceof Boolean) {
                        if (!(boolean)newValue) {
                            this.selectedBuffs.remove(buff);
                        }
                    }
                    else if (upgradeComputer.getValue() instanceof Integer && (int)newValue == 0) {
                        this.selectedBuffs.remove(buff);
                    }
                }
                return;
            };
            upgradeComputer.addCallback(callback);
        }
    }
    
    @Override
    public MyPet getMyPet() {
        return this.myPet;
    }
    
    @Override
    public boolean isActive() {
        if (this.selectableBuffs.getValue() == 0 || this.range.getValue().doubleValue() == 0.0) {
            return false;
        }
        for (final UpgradeComputer amp : this.buffLevel.values()) {
            if (amp.getValue() instanceof Boolean) {
                if (amp.getValue()) {
                    return this.duration.getValue() > 0;
                }
                continue;
            }
            else {
                if (amp.getValue() instanceof Integer && amp.getValue() > 0) {
                    return this.duration.getValue() > 0;
                }
                continue;
            }
        }
        return false;
    }
    
    @Override
    public void reset() {
        this.duration.removeAllUpgrades();
        this.range.removeAllUpgrades();
        this.selectableBuffs.removeAllUpgrades();
        this.selectedBuffs.clear();
        this.buffLevel.values().forEach(UpgradeComputer::removeAllUpgrades);
        this.beaconTimer = 0;
        this.hungerDecreaseTimer = Configuration.Skilltree.Skill.Beacon.HUNGER_DECREASE_TIME;
        this.receiver = BuffReceiver.Owner;
        this.active = false;
    }
    
    @Override
    public boolean activate() {
        final Player owner = this.myPet.getOwner().getPlayer();
        final BeaconImpl beacon = this;
        final String title = ChatColor.RESET + Translation.getString("Name.Skill.Beacon", this.myPet.getOwner());
        final IconMenu menu = new IconMenu(title, new IconMenu.OptionClickEventHandler() {
            Set<Buff> selectedBuffs = new HashSet<Buff>(beacon.selectedBuffs);
            boolean active = beacon.active;
            private BuffReceiver receiver = beacon.receiver;
            
            @Override
            public void onOptionClick(final IconMenu.OptionClickEvent event) {
                event.setWillClose(false);
                event.setWillDestroy(false);
                if (BeaconImpl.this.getMyPet().getStatus() != MyPet.PetState.Here) {
                    return;
                }
                final IconMenu menu = event.getMenu();
                switch (event.getPosition()) {
                    case 5: {
                        event.setWillClose(true);
                        event.setWillDestroy(true);
                        return;
                    }
                    case 4: {
                        if (this.active) {
                            menu.getOption(4).setMaterial(Material.REDSTONE_BLOCK).setTitle(Util.formatText(Translation.getString("Message.Skill.Beacon.Effect", BeaconImpl.this.myPet.getOwner()), ChatColor.RED + Translation.getString("Name.Off", BeaconImpl.this.myPet.getOwner()))).setLore(ChatColor.RESET + Translation.getString("Message.Skill.Beacon.ClickOn", BeaconImpl.this.myPet.getOwner()));
                            this.active = false;
                        }
                        else {
                            menu.getOption(4).setMaterial(Material.EMERALD_BLOCK).setTitle(Util.formatText(Translation.getString("Message.Skill.Beacon.Effect", BeaconImpl.this.myPet.getOwner()), ChatColor.GREEN + Translation.getString("Name.On", BeaconImpl.this.myPet.getOwner()))).setLore(ChatColor.RESET + Translation.getString("Message.Skill.Beacon.ClickOff", BeaconImpl.this.myPet.getOwner()));
                            this.active = true;
                        }
                        menu.update();
                        break;
                    }
                    case 3: {
                        beacon.active = this.active;
                        beacon.selectedBuffs.clear();
                        beacon.selectedBuffs.addAll(this.selectedBuffs);
                        beacon.receiver = this.receiver;
                        event.setWillClose(true);
                        event.setWillDestroy(true);
                        break;
                    }
                    case 21: {
                        if (this.receiver != BuffReceiver.Owner) {
                            menu.getOption(21).setMeta((ItemMeta)BeaconImpl.this.ownerMeta, false, false);
                            if (menu.getOption(22) != null) {
                                menu.getOption(22).setMeta(BeaconImpl.this.partyMeta);
                            }
                            menu.getOption(23).setMeta(BeaconImpl.this.disabledMeta);
                            this.receiver = BuffReceiver.Owner;
                            menu.update();
                            break;
                        }
                        break;
                    }
                    case 22: {
                        if (this.receiver != BuffReceiver.Party) {
                            menu.getOption(21).setMeta(BeaconImpl.this.disabledMeta);
                            menu.getOption(22).setMeta(BeaconImpl.this.partyMeta);
                            menu.getOption(23).setMeta(BeaconImpl.this.disabledMeta);
                            this.receiver = BuffReceiver.Party;
                            menu.update();
                            break;
                        }
                        break;
                    }
                    case 23: {
                        if (this.receiver != BuffReceiver.Everyone) {
                            menu.getOption(21).setMeta(BeaconImpl.this.disabledMeta);
                            if (menu.getOption(22) != null) {
                                menu.getOption(22).setMeta(BeaconImpl.this.disabledMeta);
                            }
                            menu.getOption(23).setMeta(BeaconImpl.this.everyoneMeta);
                            this.receiver = BuffReceiver.Everyone;
                            menu.update();
                            break;
                        }
                        break;
                    }
                    default: {
                        final Buff selectedBuff = Buff.getBuffAtPosition(event.getPosition());
                        if (selectedBuff == null) {
                            break;
                        }
                        if (BeaconImpl.this.selectableBuffs.getValue() > 1) {
                            if (this.selectedBuffs.contains(selectedBuff)) {
                                this.selectedBuffs.remove(selectedBuff);
                                menu.getOption(selectedBuff.getPosition()).setGlowing(false);
                                if (BeaconImpl.this.selectableBuffs.getValue() > this.selectedBuffs.size()) {
                                    menu.setOption(13, new IconMenuItem().setMaterial(Material.POTION).setTitle(ChatColor.BLUE + Util.formatText(Translation.getString("Message.Skill.Beacon.RemainingBuffs", BeaconImpl.this.myPet.getOwner()), BeaconImpl.this.selectableBuffs.getValue() - this.selectedBuffs.size())).setAmount(BeaconImpl.this.selectableBuffs.getValue() - this.selectedBuffs.size()));
                                }
                                else {
                                    menu.setOption(13, new IconMenuItem().setMaterial(Material.GLASS_BOTTLE).setTitle(ChatColor.GRAY + Util.formatText(Translation.getString("Message.Skill.Beacon.RemainingBuffs", BeaconImpl.this.myPet.getOwner()), 0)));
                                }
                                menu.update();
                            }
                            else {
                                if (BeaconImpl.this.selectableBuffs.getValue() <= this.selectedBuffs.size()) {
                                    break;
                                }
                                this.selectedBuffs.add(selectedBuff);
                                menu.getOption(selectedBuff.getPosition()).setGlowing(true);
                                if (BeaconImpl.this.selectableBuffs.getValue() > this.selectedBuffs.size()) {
                                    menu.setOption(13, new IconMenuItem().setMaterial(Material.POTION).setTitle(ChatColor.BLUE + Util.formatText(Translation.getString("Message.Skill.Beacon.RemainingBuffs", BeaconImpl.this.myPet.getOwner()), BeaconImpl.this.selectableBuffs.getValue() - this.selectedBuffs.size())).setAmount(BeaconImpl.this.selectableBuffs.getValue() - this.selectedBuffs.size()));
                                }
                                else {
                                    menu.setOption(13, new IconMenuItem().setMaterial(Material.GLASS_BOTTLE).setTitle(ChatColor.GRAY + Util.formatText(Translation.getString("Message.Skill.Beacon.RemainingBuffs", BeaconImpl.this.myPet.getOwner()), 0)));
                                }
                                menu.update();
                            }
                            if (BeaconImpl.this.selectableBuffs.getValue() > this.selectedBuffs.size()) {
                                menu.setOption(13, new IconMenuItem().setMaterial(Material.POTION).setTitle(ChatColor.BLUE + Util.formatText(Translation.getString("Message.Skill.Beacon.RemainingBuffs", BeaconImpl.this.myPet.getOwner()), BeaconImpl.this.selectableBuffs.getValue() - this.selectedBuffs.size())).setAmount(BeaconImpl.this.selectableBuffs.getValue() - this.selectedBuffs.size()));
                                break;
                            }
                            menu.setOption(13, new IconMenuItem().setMaterial(Material.GLASS_BOTTLE).setTitle(ChatColor.GRAY + Util.formatText(Translation.getString("Message.Skill.Beacon.RemainingBuffs", BeaconImpl.this.myPet.getOwner()), 0)));
                            break;
                        }
                        else {
                            if (!this.selectedBuffs.contains(selectedBuff)) {
                                if (this.selectedBuffs.size() != 0 && menu.getOption(selectedBuff.getPosition()) != null) {
                                    for (final Buff buff : this.selectedBuffs) {
                                        final IconMenuItem item = menu.getOption(buff.getPosition());
                                        if (item != null) {
                                            item.setGlowing(false);
                                        }
                                    }
                                    this.selectedBuffs.clear();
                                }
                                this.selectedBuffs.add(selectedBuff);
                                menu.getOption(selectedBuff.getPosition()).setGlowing(true);
                                menu.update();
                                break;
                            }
                            break;
                        }
                        break;
                    }
                }
            }
        }, (Plugin)MyPetApi.getPlugin());
        if (beacon.active) {
            menu.setOption(4, new IconMenuItem().setMaterial(Material.EMERALD_BLOCK).setTitle(Util.formatText(Translation.getString("Message.Skill.Beacon.Effect", this.myPet.getOwner()), ChatColor.GREEN + Translation.getString("Name.On", this.myPet.getOwner()))).addLoreLine(ChatColor.RESET + Translation.getString("Message.Skill.Beacon.ClickOff", this.myPet.getOwner())));
        }
        else {
            menu.setOption(4, new IconMenuItem().setMaterial(Material.REDSTONE_BLOCK).setTitle(Util.formatText(Translation.getString("Message.Skill.Beacon.Effect", this.myPet.getOwner()), ChatColor.RED + Translation.getString("Name.Off", this.myPet.getOwner()))).addLoreLine(ChatColor.RESET + Translation.getString("Message.Skill.Beacon.ClickOn", this.myPet.getOwner())));
        }
        menu.setOption(3, new IconMenuItem().setMaterial(EnumSelector.find(Material.class, "STAINED_GLASS_PANE", "GREEN_STAINED_GLASS")).setData(5).setTitle(ChatColor.GREEN + Translation.getString("Name.Done", this.myPet.getOwner())));
        menu.setOption(5, new IconMenuItem().setMaterial(EnumSelector.find(Material.class, "STAINED_GLASS_PANE", "RED_STAINED_GLASS")).setData(14).setTitle(ChatColor.RED + Translation.getString("Name.Cancel", this.myPet.getOwner())));
        if (this.receiver == BuffReceiver.Owner) {
            menu.setOption(21, new IconMenuItem().setMaterial(EnumSelector.find(Material.class, "SKULL_ITEM", "PLAYER_HEAD")).setData(3).setTitle(ChatColor.GOLD + Translation.getString("Name.Owner", this.myPet.getOwner())).setMeta((ItemMeta)this.ownerMeta, false, false));
        }
        else {
            menu.setOption(21, new IconMenuItem().setMaterial(EnumSelector.find(Material.class, "SKULL_ITEM", "PLAYER_HEAD")).setData(3).setTitle(ChatColor.GOLD + Translation.getString("Name.Owner", this.myPet.getOwner())).setMeta(this.disabledMeta));
        }
        if (Configuration.Skilltree.Skill.Beacon.PARTY_SUPPORT && MyPetApi.getHookHelper().isInParty(this.getMyPet().getOwner().getPlayer())) {
            if (this.receiver != BuffReceiver.Party) {
                menu.setOption(22, new IconMenuItem().setMaterial(EnumSelector.find(Material.class, "SKULL_ITEM", "PLAYER_HEAD")).setData(3).setTitle(ChatColor.GOLD + Translation.getString("Name.Party", this.myPet.getOwner())).setMeta(this.partyMeta));
            }
            else {
                menu.setOption(22, new IconMenuItem().setMaterial(EnumSelector.find(Material.class, "SKULL_ITEM", "PLAYER_HEAD")).setData(3).setTitle(ChatColor.GOLD + Translation.getString("Name.Party", this.myPet.getOwner())).setMeta(this.disabledMeta));
            }
        }
        if (this.receiver == BuffReceiver.Everyone) {
            menu.setOption(23, new IconMenuItem().setMaterial(EnumSelector.find(Material.class, "SKULL_ITEM", "PLAYER_HEAD")).setData(3).setTitle(ChatColor.GOLD + Translation.getString("Name.Everyone", this.myPet.getOwner())).setMeta(this.everyoneMeta));
        }
        else {
            menu.setOption(23, new IconMenuItem().setMaterial(EnumSelector.find(Material.class, "SKULL_ITEM", "PLAYER_HEAD")).setData(3).setTitle(ChatColor.GOLD + Translation.getString("Name.Everyone", this.myPet.getOwner())).setMeta(this.disabledMeta));
        }
        if (this.getBuffLevel(Buff.Speed) > 0) {
            menu.setOption(0, new IconMenuItem().setMaterial(Material.LEATHER_BOOTS).setAmount(this.getBuffLevel(Buff.Speed)).setTitle(ChatColor.GOLD + Translation.getString("Name." + Buff.Speed.getName(), this.myPet.getOwner()) + ChatColor.GRAY + " " + Util.decimal2roman(this.getBuffLevel(Buff.Speed))));
        }
        if (this.getBuffLevel(Buff.Haste) > 0) {
            menu.setOption(9, new IconMenuItem().setMaterial(EnumSelector.find(Material.class, "GOLD_PICKAXE", "GOLDEN_PICKAXE")).setAmount(this.getBuffLevel(Buff.Haste)).setTitle(ChatColor.GOLD + Translation.getString("Name." + Buff.Haste.getName(), this.myPet.getOwner()) + ChatColor.GRAY + " " + Util.decimal2roman(this.getBuffLevel(Buff.Haste))));
        }
        if (this.getBuffLevel(Buff.Strength) > 0) {
            menu.setOption(18, new IconMenuItem().setMaterial(Material.DIAMOND_SWORD).setAmount(this.getBuffLevel(Buff.Strength)).setTitle(ChatColor.GOLD + Translation.getString("Name." + Buff.Strength.getName(), this.myPet.getOwner()) + ChatColor.GRAY + " " + Util.decimal2roman(this.getBuffLevel(Buff.Strength))));
        }
        if (this.getBuffLevel(Buff.JumpBoost) > 0) {
            menu.setOption(1, new IconMenuItem().setMaterial(EnumSelector.find(Material.class, "FIREWORK", "FIREWORK_ROCKET")).setAmount(this.getBuffLevel(Buff.JumpBoost)).setTitle(ChatColor.GOLD + Translation.getString("Name." + Buff.JumpBoost.getName(), this.myPet.getOwner()) + ChatColor.GRAY + " " + Util.decimal2roman(this.getBuffLevel(Buff.JumpBoost))));
        }
        if (this.getBuffLevel(Buff.Regeneration) > 0) {
            menu.setOption(10, new IconMenuItem().setMaterial(Material.APPLE).setAmount(this.getBuffLevel(Buff.Regeneration)).setTitle(ChatColor.GOLD + Translation.getString("Name." + Buff.Regeneration.getName(), this.myPet.getOwner()) + ChatColor.GRAY + " " + Util.decimal2roman(this.getBuffLevel(Buff.Regeneration))));
        }
        if (this.getBuffLevel(Buff.Resistance) > 0) {
            menu.setOption(19, new IconMenuItem().setMaterial(Material.DIAMOND_CHESTPLATE).setAmount(this.getBuffLevel(Buff.Resistance)).setTitle(ChatColor.GOLD + Translation.getString("Name." + Buff.Resistance.getName(), this.myPet.getOwner()) + ChatColor.GRAY + " " + Util.decimal2roman(this.getBuffLevel(Buff.Resistance))));
        }
        if (this.getBuffLevel(Buff.FireResistance) > 0) {
            menu.setOption(7, new IconMenuItem().setMaterial(Material.LAVA_BUCKET).setAmount(this.getBuffLevel(Buff.FireResistance)).setTitle(ChatColor.GOLD + Translation.getString("Name." + Buff.FireResistance.getName(), this.myPet.getOwner()) + ChatColor.GRAY + " " + Util.decimal2roman(this.getBuffLevel(Buff.FireResistance))));
        }
        if (this.getBuffLevel(Buff.WaterBreathing) > 0) {
            menu.setOption(16, new IconMenuItem().setMaterial(EnumSelector.find(Material.class, "RAW_FISH", "PUFFERFISH")).setAmount(this.getBuffLevel(Buff.WaterBreathing)).setTitle(ChatColor.GOLD + Translation.getString("Name." + Buff.WaterBreathing.getName(), this.myPet.getOwner()) + ChatColor.GRAY + " " + Util.decimal2roman(this.getBuffLevel(Buff.WaterBreathing))));
        }
        if (this.getBuffLevel(Buff.Invisibility) > 0) {
            menu.setOption(25, new IconMenuItem().setMaterial(EnumSelector.find(Material.class, "EYE_OF_ENDER", "ENDER_EYE")).setAmount(this.getBuffLevel(Buff.Invisibility)).setTitle(ChatColor.GOLD + Translation.getString("Name." + Buff.Invisibility.getName(), this.myPet.getOwner()) + ChatColor.GRAY + " " + Util.decimal2roman(this.getBuffLevel(Buff.Invisibility))));
        }
        if (this.getBuffLevel(Buff.NightVision) > 0) {
            menu.setOption(8, new IconMenuItem().setMaterial(Material.TORCH).setAmount(this.getBuffLevel(Buff.NightVision)).setTitle(ChatColor.GOLD + Translation.getString("Name." + Buff.NightVision.getName(), this.myPet.getOwner()) + ChatColor.GRAY + " " + Util.decimal2roman(this.getBuffLevel(Buff.NightVision))));
        }
        if (MyPetApi.getCompatUtil().compareWithMinecraftVersion("1.9") >= 0 && this.getBuffLevel(Buff.Luck) > 0) {
            menu.setOption(17, new IconMenuItem().setMaterial(Material.DIAMOND).setAmount(this.getBuffLevel(Buff.Luck)).setTitle(ChatColor.GOLD + Translation.getString("Name." + Buff.Luck.getName(), this.myPet.getOwner()) + ChatColor.GRAY + " " + Util.decimal2roman(this.getBuffLevel(Buff.Luck))));
        }
        if (this.getBuffLevel(Buff.Absorption) > 0) {
            menu.setOption(26, new IconMenuItem().setMaterial(Material.SPONGE).setAmount(this.getBuffLevel(Buff.Absorption)).setTitle(ChatColor.GOLD + Translation.getString("Name." + Buff.Absorption.getName(), this.myPet.getOwner()) + ChatColor.GRAY + " " + Util.decimal2roman(this.getBuffLevel(Buff.Absorption))));
        }
        final Iterator<Buff> iterator = this.selectedBuffs.iterator();
        while (iterator.hasNext()) {
            final Buff buff = iterator.next();
            if (this.buffLevel.containsKey(buff) && this.getBuffLevel(buff) > 0) {
                menu.getOption(buff.getPosition()).setGlowing(true);
            }
            else {
                iterator.remove();
            }
        }
        if (this.selectableBuffs.getValue() > 1) {
            if (this.selectableBuffs.getValue() > this.selectedBuffs.size()) {
                menu.setOption(13, new IconMenuItem().setMaterial(Material.POTION).setTitle(ChatColor.BLUE + Util.formatText(Translation.getString("Message.Skill.Beacon.RemainingBuffs", this.myPet.getOwner()), this.selectableBuffs.getValue() - this.selectedBuffs.size())).setAmount(this.selectableBuffs.getValue() - this.selectedBuffs.size()));
            }
            else {
                menu.setOption(13, new IconMenuItem().setMaterial(Material.GLASS_BOTTLE).setTitle(ChatColor.GRAY + Util.formatText(Translation.getString("Message.Skill.Beacon.RemainingBuffs", this.myPet.getOwner()), 0)));
            }
        }
        menu.open((HumanEntity)owner);
        return true;
    }
    
    @Override
    public String toPrettyString(final String locale) {
        String availableBuffs = "";
        for (final Buff buff : Buff.values()) {
            if (this.getBuffLevel(buff) > 0) {
                if (!availableBuffs.equalsIgnoreCase("")) {
                    availableBuffs += ", ";
                }
                availableBuffs = availableBuffs + ChatColor.GOLD + Translation.getString("Name." + buff.getName(), locale);
                availableBuffs = availableBuffs + ChatColor.GRAY + " " + Util.decimal2roman(this.getBuffLevel(buff));
                availableBuffs += ChatColor.RESET;
            }
        }
        return availableBuffs;
    }
    
    @Override
    public String[] getUpgradeMessage() {
        return new String[] { Util.formatText(Translation.getString("Message.Skill.Beacon.Upgrade", this.myPet.getOwner().getLanguage()), this.myPet.getPetName(), String.format("%1.2f", this.getRange().getValue().doubleValue()), this.getDuration().getValue()), " " + this.toPrettyString(this.myPet.getOwner().getLanguage()) };
    }
    
    @Override
    public void schedule() {
        if (this.myPet.getStatus() == MyPet.PetState.Here && this.isActive() && this.active && this.selectedBuffs.size() != 0 && --this.beaconTimer <= 0) {
            this.beaconTimer = 2;
            double range = this.range.getValue().doubleValue();
            if (Configuration.HungerSystem.USE_HUNGER_SYSTEM && Configuration.HungerSystem.AFFECT_BEACON_RANGE) {
                range *= Math.log10(this.myPet.getSaturation()) / 2.0;
            }
            if (range < 0.7) {
                return;
            }
            if (this.selectedBuffs.size() == 0) {
                return;
            }
            if (this.selectedBuffs.size() > this.selectableBuffs.getValue()) {
                this.selectedBuffs.clear();
            }
            range *= range;
            MyPetApi.getPlatformHelper().playParticleEffect(this.myPet.getLocation().get().add(0.0, 1.0, 0.0), ParticleCompat.SPELL_WITCH.get(), 0.2f, 0.2f, 0.2f, 0.1f, 5, 20);
            List<Player> members = null;
            if (Configuration.Skilltree.Skill.Beacon.PARTY_SUPPORT && this.receiver == BuffReceiver.Party) {
                members = MyPetApi.getHookHelper().getPartyMembers(this.getMyPet().getOwner().getPlayer());
            }
            final int duration = this.duration.getValue() * 20;
            final List<PotionEffect> potionEffects = new ArrayList<PotionEffect>();
            for (final Buff buff : this.selectedBuffs) {
                final int amplification = this.getBuffLevel(buff) - 1;
                final PotionEffect effect = new PotionEffect(PotionEffectType.getById(buff.getId()), duration, amplification, true, true);
                potionEffects.add(effect);
            }
            final Location myPetLocation = this.myPet.getLocation().get();
        Label_0880:
            for (final Player player : myPetLocation.getWorld().getPlayers()) {
                if (MyPetApi.getPlatformHelper().distanceSquared(player.getLocation(), myPetLocation) > range) {
                    continue;
                }
                if (player.getGameMode().name().equals("SPECTATOR")) {
                    continue;
                }
                if (MyPetApi.getHookHelper().isVanished(player)) {
                    continue;
                }
                switch (this.receiver) {
                    case Owner: {
                        if (!this.myPet.getOwner().equals(player)) {
                            continue;
                        }
                        for (final PotionEffect effect2 : potionEffects) {
                            player.addPotionEffect(effect2, true);
                        }
                        if (!player.hasPotionEffect(PotionEffectType.INVISIBILITY)) {
                            MyPetApi.getPlatformHelper().playParticleEffect(player.getLocation().add(0.0, 1.0, 0.0), ParticleCompat.SPELL_INSTANT.get(), 0.2f, 0.2f, 0.2f, 0.1f, 5, 20);
                            break Label_0880;
                        }
                        break Label_0880;
                    }
                    case Everyone: {
                        for (final PotionEffect effect2 : potionEffects) {
                            player.addPotionEffect(effect2, true);
                        }
                        if (!player.hasPotionEffect(PotionEffectType.INVISIBILITY)) {
                            MyPetApi.getPlatformHelper().playParticleEffect(player.getLocation().add(0.0, 1.0, 0.0), ParticleCompat.SPELL_INSTANT.get(), 0.2f, 0.2f, 0.2f, 0.1f, 5, 20);
                            continue;
                        }
                        continue;
                    }
                    case Party: {
                        if (!Configuration.Skilltree.Skill.Beacon.PARTY_SUPPORT || members == null) {
                            this.receiver = BuffReceiver.Owner;
                            break Label_0880;
                        }
                        if (!members.contains(player)) {
                            continue;
                        }
                        for (final PotionEffect effect2 : potionEffects) {
                            player.addPotionEffect(effect2, true);
                        }
                        if (!player.hasPotionEffect(PotionEffectType.INVISIBILITY)) {
                            MyPetApi.getPlatformHelper().playParticleEffect(player.getLocation().add(0.0, 1.0, 0.0), ParticleCompat.SPELL_INSTANT.get(), 0.2f, 0.2f, 0.2f, 0.1f, 5, 20);
                            continue;
                        }
                        continue;
                    }
                }
            }
            if (Configuration.HungerSystem.USE_HUNGER_SYSTEM && Configuration.Skilltree.Skill.Beacon.HUNGER_DECREASE_TIME > 0 && this.hungerDecreaseTimer-- < 0) {
                this.myPet.decreaseSaturation(1.0);
                this.hungerDecreaseTimer = Configuration.Skilltree.Skill.Beacon.HUNGER_DECREASE_TIME;
            }
        }
    }
    
    @Override
    public UpgradeComputer<Integer> getDuration() {
        return this.duration;
    }
    
    @Override
    public UpgradeComputer<Integer> getNumberOfBuffs() {
        return this.selectableBuffs;
    }
    
    @Override
    public UpgradeComputer<Number> getRange() {
        return this.range;
    }
    
    @Override
    public UpgradeComputer getBuff(final Buff buff) {
        return this.buffLevel.get(buff);
    }
    
    public int getBuffLevel(final Buff buff) {
        final UpgradeComputer buffLevel = this.buffLevel.get(buff);
        if (buffLevel.getValue() instanceof Boolean) {
            return ((boolean)buffLevel.getValue()) ? 1 : 0;
        }
        if (buffLevel.getValue() instanceof Integer) {
            return buffLevel.getValue();
        }
        return 0;
    }
    
    @Override
    public TagCompound save() {
        final TagCompound nbtTagCompound = new TagCompound();
        nbtTagCompound.getCompoundData().put("Buffs", new TagIntArray(this.selectedBuffs.stream().mapToInt(Buff::getId).toArray()));
        nbtTagCompound.getCompoundData().put("Active", new TagByte(this.active));
        nbtTagCompound.getCompoundData().put("Receiver", new TagString(this.receiver.name()));
        return nbtTagCompound;
    }
    
    @Override
    public void load(final TagCompound compound) {
        if (compound.getCompoundData().containsKey("Buff")) {
            final Buff selectedBuff = Buff.getBuffByID(compound.getAs("Buff", TagInt.class).getIntData());
            if (selectedBuff != null) {
                this.selectedBuffs.add(selectedBuff);
            }
        }
        if (compound.getCompoundData().containsKey("Buffs")) {
            final int[] selectedBuffs = compound.getAs("Buffs", TagIntArray.class).getIntArrayData();
            if (selectedBuffs.length != 0) {
                for (final int selectedBuffId : selectedBuffs) {
                    final Buff selectedBuff2 = Buff.getBuffByID(selectedBuffId);
                    if (selectedBuff2 != null) {
                        this.selectedBuffs.add(selectedBuff2);
                    }
                }
            }
        }
        if (compound.getCompoundData().containsKey("Active")) {
            this.active = compound.getAs("Active", TagByte.class).getBooleanData();
        }
        if (compound.getCompoundData().containsKey("Receiver")) {
            this.receiver = BuffReceiver.valueOf(compound.getAs("Receiver", TagString.class).getStringData());
        }
    }
    
    @Override
    public String toString() {
        return "BeaconImpl{duration=" + this.duration + ", range=" + this.range + ", selectableBuffs=" + this.selectableBuffs + ", active=" + this.active + ", receiver=" + this.receiver + ", buffLevel=" + this.buffLevel + ", selectedBuffs=" + this.selectedBuffs + '}';
    }
}
