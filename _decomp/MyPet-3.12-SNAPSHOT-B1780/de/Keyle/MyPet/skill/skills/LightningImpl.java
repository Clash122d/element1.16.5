// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.skill.skills;

import de.Keyle.MyPet.api.entity.MyPetBukkitEntity;
import java.util.Iterator;
import org.bukkit.entity.Player;
import org.bukkit.entity.Entity;
import de.Keyle.MyPet.MyPetApi;
import org.bukkit.entity.LivingEntity;
import de.Keyle.MyPet.api.Util;
import de.Keyle.MyPet.api.util.locale.Translation;
import org.bukkit.ChatColor;
import de.Keyle.MyPet.api.skill.UpgradeComputer;
import de.Keyle.MyPet.api.entity.MyPet;
import java.util.Random;
import de.Keyle.MyPet.api.skill.skills.Lightning;

public class LightningImpl implements Lightning
{
    private static Random random;
    private MyPet myPet;
    private boolean isStriking;
    protected UpgradeComputer<Integer> chance;
    protected UpgradeComputer<Number> damage;
    
    public LightningImpl(final MyPet myPet) {
        this.isStriking = false;
        this.chance = new UpgradeComputer<Integer>(0);
        this.damage = new UpgradeComputer<Number>(0);
        this.myPet = myPet;
    }
    
    @Override
    public MyPet getMyPet() {
        return this.myPet;
    }
    
    @Override
    public boolean isActive() {
        return this.chance.getValue() > 0 && this.damage.getValue().doubleValue() > 0.0;
    }
    
    @Override
    public void reset() {
        this.damage.removeAllUpgrades();
        this.chance.removeAllUpgrades();
    }
    
    @Override
    public String toPrettyString(final String locale) {
        return "" + ChatColor.GOLD + this.chance.getValue() + ChatColor.RESET + "% -> " + ChatColor.GOLD + this.damage.getValue().doubleValue() + ChatColor.RESET + " " + Translation.getString("Name.Damage", locale);
    }
    
    @Override
    public String[] getUpgradeMessage() {
        return new String[] { Util.formatText(Translation.getString("Message.Skill.Lightning.Upgrade", this.myPet.getOwner().getLanguage()), this.myPet.getPetName(), this.getChance().getValue(), this.getDamage().getValue().doubleValue()) };
    }
    
    @Override
    public boolean trigger() {
        return !this.isStriking && LightningImpl.random.nextDouble() <= this.chance.getValue() / 100.0;
    }
    
    @Override
    public void apply(final LivingEntity target) {
        this.isStriking = true;
        this.myPet.getEntity().ifPresent(petEntity -> {
            final Player owner = this.myPet.getOwner().getPlayer();
            MyPetApi.getPlatformHelper().strikeLightning(target.getLocation(), 32.0f);
            target.damage(this.damage.getValue().doubleValue(), (Entity)petEntity);
            target.getNearbyEntities(1.5, 1.5, 1.5).iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final Entity entity = iterator.next();
                if (entity instanceof LivingEntity && entity != owner && entity != petEntity) {
                    ((LivingEntity)entity).damage(this.damage.getValue().doubleValue(), (Entity)petEntity);
                }
            }
            return;
        });
        this.isStriking = false;
    }
    
    @Override
    public UpgradeComputer<Integer> getChance() {
        return this.chance;
    }
    
    @Override
    public UpgradeComputer<Number> getDamage() {
        return this.damage;
    }
    
    @Override
    public String toString() {
        return "LightningImpl{chance=" + this.chance + ", damage=" + this.damage.getValue().doubleValue() + '}';
    }
    
    static {
        LightningImpl.random = new Random();
    }
}
