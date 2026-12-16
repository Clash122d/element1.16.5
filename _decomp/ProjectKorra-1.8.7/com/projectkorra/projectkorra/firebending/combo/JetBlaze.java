// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.firebending.combo;

import org.bukkit.Location;
import org.bukkit.Sound;
import org.bukkit.plugin.Plugin;
import com.projectkorra.projectkorra.ProjectKorra;
import com.projectkorra.projectkorra.util.ParticleEffect;
import com.projectkorra.projectkorra.firebending.FireJet;
import com.projectkorra.projectkorra.util.ClickType;
import com.projectkorra.projectkorra.ability.util.ComboManager;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import org.bukkit.entity.LivingEntity;
import java.util.ArrayList;
import org.bukkit.util.Vector;
import com.projectkorra.projectkorra.ability.ComboAbility;
import com.projectkorra.projectkorra.ability.FireAbility;

public class JetBlaze extends FireAbility implements ComboAbility
{
    private boolean firstTime;
    private int progressCounter;
    private long time;
    private long cooldown;
    private double damage;
    private double speed;
    private double fireTicks;
    private Vector direction;
    private ArrayList<LivingEntity> affectedEntities;
    private ArrayList<FireComboStream> tasks;
    private long duration;
    
    public JetBlaze(final Player player) {
        super(player);
        if (!this.bPlayer.canBendIgnoreBindsCooldowns(this)) {
            return;
        }
        this.firstTime = true;
        this.time = System.currentTimeMillis();
        this.affectedEntities = new ArrayList<LivingEntity>();
        this.tasks = new ArrayList<FireComboStream>();
        this.damage = CoreAbility.getConfig().getDouble("Abilities.Fire.JetBlaze.Damage");
        this.duration = CoreAbility.getConfig().getLong("Abilities.Fire.JetBlaze.Duration");
        this.speed = CoreAbility.getConfig().getDouble("Abilities.Fire.JetBlaze.Speed");
        this.cooldown = CoreAbility.getConfig().getLong("Abilities.Fire.JetBlaze.Cooldown");
        this.fireTicks = CoreAbility.getConfig().getDouble("Abilities.Fire.JetBlaze.FireTicks");
        if (this.bPlayer.isAvatarState()) {
            this.cooldown = 0L;
            this.damage = CoreAbility.getConfig().getDouble("Abilities.Avatar.AvatarState.Fire.JetBlaze.Damage");
            this.fireTicks = CoreAbility.getConfig().getDouble("Abilities.Avatar.AvatarState.Fire.JetBlaze.FireTicks");
        }
        this.start();
    }
    
    @Override
    public Object createNewComboInstance(final Player player) {
        return new JetBlaze(player);
    }
    
    @Override
    public ArrayList<ComboManager.AbilityInformation> getCombination() {
        final ArrayList<ComboManager.AbilityInformation> jetBlaze = new ArrayList<ComboManager.AbilityInformation>();
        jetBlaze.add(new ComboManager.AbilityInformation("FireJet", ClickType.SHIFT_DOWN));
        jetBlaze.add(new ComboManager.AbilityInformation("FireJet", ClickType.SHIFT_UP));
        jetBlaze.add(new ComboManager.AbilityInformation("FireJet", ClickType.SHIFT_DOWN));
        jetBlaze.add(new ComboManager.AbilityInformation("FireJet", ClickType.SHIFT_UP));
        jetBlaze.add(new ComboManager.AbilityInformation("Blaze", ClickType.SHIFT_DOWN));
        jetBlaze.add(new ComboManager.AbilityInformation("Blaze", ClickType.SHIFT_UP));
        jetBlaze.add(new ComboManager.AbilityInformation("FireJet", ClickType.LEFT_CLICK));
        return jetBlaze;
    }
    
    @Override
    public void progress() {
        if (this.firstTime) {
            if (this.bPlayer.isOnCooldown("JetBlaze") && !this.bPlayer.isAvatarState()) {
                this.remove();
                return;
            }
            this.bPlayer.addCooldown("JetBlaze", this.cooldown);
            this.firstTime = false;
        }
        else {
            if (System.currentTimeMillis() - this.time > this.duration) {
                this.remove();
                return;
            }
            if (CoreAbility.hasAbility(this.player, FireJet.class)) {
                this.direction = this.player.getVelocity().clone().multiply(-1);
                final FireJet fj = CoreAbility.getAbility(this.player, FireJet.class);
                fj.setSpeed(this.speed);
                fj.setDuration(this.duration);
                final FireComboStream fs = new FireComboStream(this.player, this, this.direction, this.player.getLocation(), 5.0, 1.0);
                fs.setDensity(8);
                fs.setSpread(1.0f);
                fs.setUseNewParticles(true);
                fs.setCollisionRadius(3.0);
                fs.setParticleEffect(ParticleEffect.LARGE_SMOKE);
                fs.setDamage(this.damage);
                fs.setFireTicks(this.fireTicks);
                fs.runTaskTimer((Plugin)ProjectKorra.plugin, 0L, 1L);
                this.tasks.add(fs);
                if (this.progressCounter % 4 == 0) {
                    this.player.getWorld().playSound(this.player.getLocation(), Sound.ENTITY_CREEPER_PRIMED, 1.0f, 0.0f);
                }
            }
        }
    }
    
    @Override
    public boolean isSneakAbility() {
        return false;
    }
    
    @Override
    public long getCooldown() {
        return this.cooldown;
    }
    
    @Override
    public String getName() {
        return "JetBlaze";
    }
    
    @Override
    public Location getLocation() {
        return this.player.getLocation();
    }
    
    @Override
    public boolean isHarmlessAbility() {
        return false;
    }
    
    public ArrayList<LivingEntity> getAffectedEntities() {
        return this.affectedEntities;
    }
    
    @Override
    public String getInstructions() {
        return "FireJet (Tap Shift) > FireJet (Tap Shift) > Blaze (Tap Shift) > FireJet";
    }
}
