// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.skill.skills;

import de.Keyle.MyPet.api.entity.MyPetBukkitEntity;
import de.Keyle.MyPet.util.nbt.TagString;
import de.Keyle.MyPet.util.nbt.TagCompound;
import de.Keyle.MyPet.api.compat.ParticleCompat;
import de.Keyle.MyPet.MyPetApi;
import de.Keyle.MyPet.api.player.Permissions;
import de.Keyle.MyPet.api.Util;
import de.Keyle.MyPet.api.util.locale.Translation;
import org.bukkit.ChatColor;
import java.util.List;
import com.google.common.collect.Iterables;
import java.util.Collections;
import java.util.Collection;
import java.util.ArrayList;
import java.util.HashSet;
import de.Keyle.MyPet.api.skill.UpgradeComputer;
import java.util.Iterator;
import java.util.Random;
import java.util.Set;
import de.Keyle.MyPet.api.entity.MyPet;
import de.Keyle.MyPet.api.skill.skills.Behavior;

public class BehaviorImpl implements Behavior
{
    protected MyPet myPet;
    protected Set<BehaviorMode> activeBehaviors;
    protected BehaviorMode selectedBehavior;
    protected static Random random;
    Iterator<BehaviorMode> behaviorCycler;
    UpgradeComputer<Boolean> farmBehavior;
    UpgradeComputer<Boolean> raidBehavior;
    UpgradeComputer<Boolean> duelBehavior;
    UpgradeComputer<Boolean> aggressiceBehavior;
    UpgradeComputer<Boolean> friendlyBehavior;
    
    public BehaviorImpl(final MyPet myPet) {
        this.activeBehaviors = new HashSet<BehaviorMode>();
        this.selectedBehavior = BehaviorMode.Normal;
        this.farmBehavior = new UpgradeComputer<Boolean>(false);
        this.raidBehavior = new UpgradeComputer<Boolean>(false);
        this.duelBehavior = new UpgradeComputer<Boolean>(false);
        this.aggressiceBehavior = new UpgradeComputer<Boolean>(false);
        this.friendlyBehavior = new UpgradeComputer<Boolean>(false);
        this.myPet = myPet;
        this.activeBehaviors.add(BehaviorMode.Normal);
        this.updateCycler();
        this.farmBehavior.addCallback((newValue, reason) -> this.setBehaviorMode(BehaviorMode.Farm, newValue));
        this.raidBehavior.addCallback((newValue, reason) -> this.setBehaviorMode(BehaviorMode.Raid, newValue));
        this.duelBehavior.addCallback((newValue, reason) -> this.setBehaviorMode(BehaviorMode.Duel, newValue));
        this.aggressiceBehavior.addCallback((newValue, reason) -> this.setBehaviorMode(BehaviorMode.Aggressive, newValue));
        this.friendlyBehavior.addCallback((newValue, reason) -> this.setBehaviorMode(BehaviorMode.Friendly, newValue));
    }
    
    @Override
    public MyPet getMyPet() {
        return this.myPet;
    }
    
    @Override
    public boolean isActive() {
        return this.activeBehaviors.size() > 1;
    }
    
    @Override
    public void reset() {
        this.activeBehaviors.clear();
        this.activeBehaviors.add(BehaviorMode.Normal);
        this.selectedBehavior = BehaviorMode.Normal;
        this.updateCycler();
    }
    
    protected void updateCycler() {
        final List<BehaviorMode> activeBehaviors = new ArrayList<BehaviorMode>(this.activeBehaviors);
        Collections.sort(activeBehaviors);
        this.behaviorCycler = Iterables.cycle((Iterable)activeBehaviors).iterator();
        while (this.behaviorCycler.next() != this.selectedBehavior) {}
    }
    
    @Override
    public void setBehavior(final BehaviorMode mode) {
        this.selectedBehavior = mode;
        while (this.behaviorCycler.next() != this.selectedBehavior) {}
    }
    
    protected void setBehaviorMode(final BehaviorMode mode, final boolean value) {
        if (value) {
            this.activeBehaviors.add(mode);
        }
        else {
            this.activeBehaviors.remove(mode);
            if (mode == this.selectedBehavior) {
                this.selectedBehavior = BehaviorMode.Normal;
            }
        }
        this.updateCycler();
    }
    
    @Override
    public BehaviorMode getBehavior() {
        return this.selectedBehavior;
    }
    
    public boolean isModeUsable(final BehaviorMode mode) {
        return this.activeBehaviors.contains(mode);
    }
    
    @Override
    public UpgradeComputer<Boolean> getFarmBehavior() {
        return this.farmBehavior;
    }
    
    @Override
    public UpgradeComputer<Boolean> getRaidBehavior() {
        return this.raidBehavior;
    }
    
    @Override
    public UpgradeComputer<Boolean> getDuelBehavior() {
        return this.duelBehavior;
    }
    
    @Override
    public UpgradeComputer<Boolean> getAggressiveBehavior() {
        return this.aggressiceBehavior;
    }
    
    @Override
    public UpgradeComputer<Boolean> getFriendlyBehavior() {
        return this.friendlyBehavior;
    }
    
    @Override
    public String toPrettyString(final String locale) {
        String activeModes = ChatColor.GOLD + Translation.getString("Name.Normal", locale) + ChatColor.RESET;
        if (this.activeBehaviors.contains(BehaviorMode.Friendly)) {
            activeModes = activeModes + ", " + ChatColor.GOLD + Translation.getString("Name.Friendly", locale) + ChatColor.RESET;
        }
        if (this.activeBehaviors.contains(BehaviorMode.Aggressive)) {
            if (!activeModes.equalsIgnoreCase("")) {
                activeModes += ", ";
            }
            activeModes = activeModes + ChatColor.GOLD + Translation.getString("Name.Aggressive", locale) + ChatColor.RESET;
        }
        if (this.activeBehaviors.contains(BehaviorMode.Farm)) {
            if (!activeModes.equalsIgnoreCase("")) {
                activeModes += ", ";
            }
            activeModes = activeModes + ChatColor.GOLD + Translation.getString("Name.Farm", locale) + ChatColor.RESET;
        }
        if (this.activeBehaviors.contains(BehaviorMode.Raid)) {
            if (!activeModes.equalsIgnoreCase("")) {
                activeModes += ", ";
            }
            activeModes = activeModes + ChatColor.GOLD + Translation.getString("Name.Raid", locale) + ChatColor.RESET;
        }
        if (this.activeBehaviors.contains(BehaviorMode.Duel)) {
            if (!activeModes.equalsIgnoreCase("")) {
                activeModes += ", ";
            }
            activeModes = activeModes + ChatColor.GOLD + Translation.getString("Name.Duel", locale) + ChatColor.RESET;
        }
        return Translation.getString("Name.Modes", locale) + ": " + activeModes;
    }
    
    @Override
    public String[] getUpgradeMessage() {
        return new String[] { Util.formatText(Translation.getString("Message.Skill.Behavior.Upgrade", this.myPet.getOwner().getLanguage()), this.myPet.getPetName()), "  " + this.toPrettyString(this.myPet.getOwner().getLanguage()) };
    }
    
    @Override
    public boolean activate() {
        if (this.isActive()) {
            do {
                this.selectedBehavior = this.behaviorCycler.next();
            } while (this.selectedBehavior != BehaviorMode.Normal && !Permissions.has(this.myPet.getOwner().getPlayer(), "MyPet.extended.behavior." + this.selectedBehavior.name().toLowerCase()));
            this.myPet.getOwner().sendMessage(Util.formatText(Translation.getString("Message.Skill.Behavior.NewMode", this.myPet.getOwner()), this.myPet.getPetName(), Translation.getString("Name." + this.selectedBehavior.name(), this.myPet.getOwner().getPlayer())));
            return true;
        }
        this.myPet.getOwner().sendMessage(Util.formatText(Translation.getString("Message.No.Skill", this.myPet.getOwner()), this.myPet.getPetName(), this.getName(this.myPet.getOwner().getLanguage())));
        return false;
    }
    
    @Override
    public void schedule() {
        if (this.selectedBehavior == BehaviorMode.Aggressive && BehaviorImpl.random.nextBoolean() && this.myPet.getStatus() == MyPet.PetState.Here) {
            this.myPet.getEntity().ifPresent(entity -> MyPetApi.getPlatformHelper().playParticleEffect(entity.getLocation().add(0.0, entity.getEyeHeight(), 0.0), ParticleCompat.VILLAGER_ANGRY.get(), 0.2f, 0.2f, 0.2f, 0.5f, 1, 20));
        }
    }
    
    @Override
    public String toString() {
        return "BehaviorImpl{activeBehaviors=" + this.activeBehaviors + ", selectedBehavior=" + this.selectedBehavior + '}';
    }
    
    @Override
    public TagCompound save() {
        final TagCompound nbtTagCompound = new TagCompound();
        nbtTagCompound.getCompoundData().put("selectedBehavior", new TagString(this.selectedBehavior.name()));
        return nbtTagCompound;
    }
    
    @Override
    public void load(final TagCompound tagCompound) {
        if (tagCompound.containsKey("selectedBehavior")) {
            final String stringData;
            final String behaviorString = stringData = tagCompound.getAs("selectedBehavior", TagString.class).getStringData();
            switch (stringData) {
                case "Friendly": {
                    this.setBehavior(BehaviorMode.Friendly);
                    break;
                }
                case "Aggressive": {
                    this.setBehavior(BehaviorMode.Aggressive);
                    break;
                }
                case "Raid": {
                    this.setBehavior(BehaviorMode.Raid);
                    break;
                }
                case "Farm": {
                    this.setBehavior(BehaviorMode.Farm);
                    break;
                }
                case "Duel": {
                    this.setBehavior(BehaviorMode.Duel);
                    break;
                }
                default: {
                    this.setBehavior(BehaviorMode.Normal);
                    break;
                }
            }
        }
    }
    
    static {
        BehaviorImpl.random = new Random();
    }
}
