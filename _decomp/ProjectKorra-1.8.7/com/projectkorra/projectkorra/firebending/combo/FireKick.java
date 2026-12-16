// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.firebending.combo;

import com.projectkorra.projectkorra.util.ClickType;
import com.projectkorra.projectkorra.ability.util.ComboManager;
import java.util.List;
import com.projectkorra.projectkorra.ability.util.Collision;
import java.util.Iterator;
import org.bukkit.util.Vector;
import org.bukkit.plugin.Plugin;
import com.projectkorra.projectkorra.ProjectKorra;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.Sound;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.entity.LivingEntity;
import java.util.ArrayList;
import org.bukkit.Location;
import com.projectkorra.projectkorra.ability.ComboAbility;
import com.projectkorra.projectkorra.ability.FireAbility;

public class FireKick extends FireAbility implements ComboAbility
{
    private long cooldown;
    private double damage;
    private double speed;
    private double range;
    private Location location;
    private Location destination;
    private ArrayList<LivingEntity> affectedEntities;
    private ArrayList<BukkitRunnable> tasks;
    
    public FireKick(final Player player) {
        super(player);
        if (!this.bPlayer.canBendIgnoreBindsCooldowns(this)) {
            return;
        }
        this.affectedEntities = new ArrayList<LivingEntity>();
        this.tasks = new ArrayList<BukkitRunnable>();
        this.damage = CoreAbility.getConfig().getDouble("Abilities.Fire.FireKick.Damage");
        this.range = CoreAbility.getConfig().getDouble("Abilities.Fire.FireKick.Range");
        this.cooldown = CoreAbility.getConfig().getLong("Abilities.Fire.FireKick.Cooldown");
        this.speed = (double)CoreAbility.getConfig().getLong("Abilities.Fire.FireKick.Speed");
        if (this.bPlayer.isAvatarState()) {
            this.cooldown = 0L;
            this.damage = CoreAbility.getConfig().getDouble("Abilities.Avatar.AvatarState.Fire.FireKick.Damage");
            this.range = CoreAbility.getConfig().getDouble("Abilities.Avatar.AvatarState.Fire.FireKick.Range");
        }
        this.start();
    }
    
    @Override
    public String getName() {
        return "FireKick";
    }
    
    @Override
    public boolean isCollidable() {
        return true;
    }
    
    @Override
    public void progress() {
        for (int i = 0; i < this.tasks.size(); ++i) {
            final BukkitRunnable br = this.tasks.get(i);
            if (br instanceof final FireComboStream fs) {
                if (fs.isCancelled()) {
                    this.tasks.remove(fs);
                }
            }
        }
        if (!this.bPlayer.canBendIgnoreBindsCooldowns(this)) {
            this.remove();
            return;
        }
        if (this.destination == null) {
            if (this.bPlayer.isOnCooldown("FireKick") && !this.bPlayer.isAvatarState()) {
                this.remove();
                return;
            }
            this.bPlayer.addCooldown("FireKick", this.cooldown);
            final Vector eyeDir = this.player.getEyeLocation().getDirection().normalize().multiply(this.range);
            this.destination = this.player.getEyeLocation().add(eyeDir);
            this.player.getWorld().playSound(this.player.getLocation(), Sound.ENTITY_HORSE_JUMP, 0.5f, 0.0f);
            this.player.getWorld().playSound(this.player.getLocation(), Sound.ENTITY_CREEPER_PRIMED, 0.5f, 1.0f);
            for (int j = -30; j <= 30; j += 5) {
                Vector vec = GeneralMethods.getDirection(this.player.getLocation(), this.destination.clone());
                vec = GeneralMethods.rotateXZ(vec, j);
                final FireComboStream fs2 = new FireComboStream(this.player, this, vec, this.player.getLocation(), this.range, this.speed);
                fs2.setSpread(0.2f);
                fs2.setDensity(5);
                fs2.setUseNewParticles(true);
                fs2.setDamage(this.damage);
                if (this.tasks.size() % 3 != 0) {
                    fs2.setCollides(false);
                }
                fs2.runTaskTimer((Plugin)ProjectKorra.plugin, 0L, 1L);
                this.tasks.add(fs2);
                this.player.getWorld().playSound(this.player.getLocation(), Sound.ITEM_FLINTANDSTEEL_USE, 0.5f, 1.0f);
            }
        }
        else if (this.tasks.size() == 0) {
            this.remove();
        }
    }
    
    @Override
    public void remove() {
        super.remove();
        for (final BukkitRunnable task : this.tasks) {
            task.cancel();
        }
    }
    
    @Override
    public void handleCollision(final Collision collision) {
        if (collision.isRemovingFirst()) {
            final ArrayList<BukkitRunnable> newTasks = new ArrayList<BukkitRunnable>();
            final double collisionDistanceSquared = Math.pow(this.getCollisionRadius() + collision.getAbilitySecond().getCollisionRadius(), 2.0);
            for (final BukkitRunnable task : this.getTasks()) {
                if (task instanceof final FireComboStream stream) {
                    if (stream.getLocation().distanceSquared(collision.getLocationSecond()) > collisionDistanceSquared) {
                        newTasks.add(stream);
                    }
                    else {
                        stream.cancel();
                    }
                }
                else {
                    newTasks.add(task);
                }
            }
            this.setTasks(newTasks);
        }
    }
    
    @Override
    public List<Location> getLocations() {
        final ArrayList<Location> locations = new ArrayList<Location>();
        for (final BukkitRunnable task : this.getTasks()) {
            if (task instanceof final FireComboStream stream) {
                locations.add(stream.getLocation());
            }
        }
        return locations;
    }
    
    @Override
    public boolean isSneakAbility() {
        return true;
    }
    
    @Override
    public boolean isHarmlessAbility() {
        return false;
    }
    
    @Override
    public long getCooldown() {
        return this.cooldown;
    }
    
    @Override
    public Location getLocation() {
        return this.location;
    }
    
    @Override
    public Object createNewComboInstance(final Player player) {
        return new FireKick(player);
    }
    
    @Override
    public ArrayList<ComboManager.AbilityInformation> getCombination() {
        final ArrayList<ComboManager.AbilityInformation> fireKick = new ArrayList<ComboManager.AbilityInformation>();
        fireKick.add(new ComboManager.AbilityInformation("FireBlast", ClickType.LEFT_CLICK));
        fireKick.add(new ComboManager.AbilityInformation("FireBlast", ClickType.LEFT_CLICK));
        fireKick.add(new ComboManager.AbilityInformation("FireBlast", ClickType.SHIFT_DOWN));
        fireKick.add(new ComboManager.AbilityInformation("FireBlast", ClickType.LEFT_CLICK));
        return fireKick;
    }
    
    public ArrayList<LivingEntity> getAffectedEntities() {
        return this.affectedEntities;
    }
    
    public ArrayList<BukkitRunnable> getTasks() {
        return this.tasks;
    }
    
    public void setTasks(final ArrayList<BukkitRunnable> tasks) {
        this.tasks = tasks;
    }
    
    @Override
    public String getInstructions() {
        return "FireBlast > FireBlast > (Hold sneak) > FireBlast";
    }
}
