// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.skill.skills;

import org.bukkit.entity.AnimalTamer;
import java.util.Iterator;
import org.bukkit.plugin.Plugin;
import org.bukkit.util.Vector;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.Location;
import de.Keyle.MyPet.api.entity.MyPetBukkitEntity;
import org.bukkit.entity.Tameable;
import de.Keyle.MyPet.MyPetApi;
import org.bukkit.entity.Player;
import org.bukkit.entity.Entity;
import org.bukkit.Sound;
import de.Keyle.MyPet.api.compat.SoundCompat;
import org.bukkit.Material;
import org.bukkit.Effect;
import org.bukkit.entity.LivingEntity;
import de.Keyle.MyPet.api.Util;
import de.Keyle.MyPet.api.util.locale.Translation;
import org.bukkit.ChatColor;
import de.Keyle.MyPet.api.entity.MyPet;
import de.Keyle.MyPet.api.skill.UpgradeComputer;
import java.util.Random;
import de.Keyle.MyPet.api.skill.skills.Stomp;

public class StompImpl implements Stomp
{
    private static Random random;
    protected UpgradeComputer<Integer> chance;
    protected UpgradeComputer<Number> damage;
    private MyPet myPet;
    
    public StompImpl(final MyPet myPet) {
        this.chance = new UpgradeComputer<Integer>(0);
        this.damage = new UpgradeComputer<Number>(0);
        this.myPet = myPet;
    }
    
    public void setMyPet(final MyPet myPet) {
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
        this.chance.removeAllUpgrades();
        this.damage.removeAllUpgrades();
    }
    
    @Override
    public String toPrettyString(final String locale) {
        return "" + ChatColor.GOLD + this.chance.getValue() + ChatColor.RESET + "% -> " + ChatColor.GOLD + this.damage.getValue().doubleValue() + ChatColor.RESET + " " + Translation.getString("Name.Damage", locale);
    }
    
    @Override
    public String[] getUpgradeMessage() {
        return new String[] { Util.formatText(Translation.getString("Message.Skill.Stomp.Upgrade", this.myPet.getOwner().getLanguage()), this.myPet.getPetName(), this.getChance().getValue(), this.getChance().getValue()) };
    }
    
    @Override
    public boolean trigger() {
        return StompImpl.random.nextDouble() < this.chance.getValue() / 100.0;
    }
    
    @Override
    public void apply(final LivingEntity target) {
        final Location location = target.getLocation();
        location.getWorld().playEffect(location, Effect.STEP_SOUND, (Object)Material.BEDROCK);
        location.getWorld().playSound(location, Sound.valueOf((String)SoundCompat.FALL_BIG.get()), 0.9f, 0.7f);
        final double posX = location.getX();
        final double posY = location.getY();
        final double posZ = location.getZ();
        this.myPet.getEntity().ifPresent(petEntity -> {
            petEntity.getNearbyEntities(2.5, 2.5, 2.5).iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final Entity e = iterator.next();
                if (e instanceof LivingEntity) {
                    final LivingEntity livingEntity = (LivingEntity)e;
                    if (livingEntity instanceof Player) {
                        final Player targetPlayer = (Player)livingEntity;
                        if (this.myPet.getOwner().equals(targetPlayer)) {
                            continue;
                        }
                        else if (!MyPetApi.getHookHelper().canHurt(this.myPet.getOwner().getPlayer(), targetPlayer, true)) {
                            continue;
                        }
                    }
                    else if (livingEntity instanceof Tameable) {
                        final Tameable tameable = (Tameable)livingEntity;
                        if (tameable.isTamed() && tameable.getOwner() != null) {
                            final AnimalTamer tameableOwner = tameable.getOwner();
                            if (this.myPet.getOwner().equals(tameableOwner)) {
                                continue;
                            }
                            else if (!MyPetApi.getHookHelper().canHurt(this.myPet.getOwner().getPlayer(), (Entity)livingEntity)) {
                                continue;
                            }
                        }
                    }
                    else if (livingEntity instanceof MyPetBukkitEntity) {
                        final MyPet targetMyPet = ((MyPetBukkitEntity)livingEntity).getMyPet();
                        if (!MyPetApi.getHookHelper().canHurt(this.myPet.getOwner().getPlayer(), targetMyPet.getOwner().getPlayer(), true)) {
                            continue;
                        }
                    }
                    if (!MyPetApi.getHookHelper().canHurt(this.myPet.getOwner().getPlayer(), (Entity)livingEntity)) {
                        continue;
                    }
                    else {
                        ((LivingEntity)e).damage(this.damage.getValue().doubleValue(), (Entity)petEntity);
                        final double distancePercent = MyPetApi.getPlatformHelper().distance(livingEntity.getLocation(), new Location(livingEntity.getWorld(), posX, posY, posZ)) / 2.5;
                        if (distancePercent <= 1.0) {
                            final double distanceX = livingEntity.getLocation().getX() - posX;
                            final double distanceY = livingEntity.getLocation().getX() + livingEntity.getEyeHeight() - posY;
                            final double distanceZ = livingEntity.getLocation().getX() - posZ;
                            final double distance = Math.sqrt(distanceX * distanceX + distanceY * distanceY + distanceZ * distanceZ);
                            if (distance != 0.0) {
                                final double motFactor = 1.0 - distancePercent;
                                final Vector velocity = livingEntity.getVelocity();
                                velocity.multiply(motFactor);
                                new BukkitRunnable() {
                                    final /* synthetic */ LivingEntity val$livingEntity;
                                    final /* synthetic */ Vector val$velocity;
                                    
                                    public void run() {
                                        this.val$livingEntity.setVelocity(this.val$velocity);
                                    }
                                }.runTaskLater((Plugin)MyPetApi.getPlugin(), 0L);
                            }
                            else {
                                continue;
                            }
                        }
                        else {
                            continue;
                        }
                    }
                }
            }
        });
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
        return "StompImpl{chance=" + this.chance + ", damage=" + this.damage.getValue().doubleValue() + '}';
    }
    
    static {
        StompImpl.random = new Random();
    }
}
