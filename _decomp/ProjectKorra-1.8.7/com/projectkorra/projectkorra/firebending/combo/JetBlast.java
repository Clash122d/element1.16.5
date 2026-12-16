// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.firebending.combo;

import org.bukkit.Location;
import org.bukkit.plugin.Plugin;
import com.projectkorra.projectkorra.ProjectKorra;
import org.bukkit.Sound;
import com.projectkorra.projectkorra.util.ParticleEffect;
import com.projectkorra.projectkorra.firebending.FireJet;
import com.projectkorra.projectkorra.util.ClickType;
import com.projectkorra.projectkorra.ability.util.ComboManager;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import java.util.ArrayList;
import com.projectkorra.projectkorra.ability.ComboAbility;
import com.projectkorra.projectkorra.ability.FireAbility;

public class JetBlast extends FireAbility implements ComboAbility
{
    private boolean firstTime;
    private long time;
    private long cooldown;
    private double speed;
    private ArrayList<FireComboStream> tasks;
    private long duration;
    
    public JetBlast(final Player player) {
        super(player);
        if (!this.bPlayer.canBendIgnoreBindsCooldowns(this)) {
            return;
        }
        this.firstTime = true;
        this.time = System.currentTimeMillis();
        this.tasks = new ArrayList<FireComboStream>();
        this.speed = CoreAbility.getConfig().getDouble("Abilities.Fire.JetBlast.Speed");
        this.cooldown = CoreAbility.getConfig().getLong("Abilities.Fire.JetBlast.Cooldown");
        this.duration = CoreAbility.getConfig().getLong("Abilities.Fire.JetBlast.Duration");
        if (this.bPlayer.isAvatarState()) {
            this.cooldown = 0L;
        }
        this.start();
    }
    
    @Override
    public Object createNewComboInstance(final Player player) {
        return new JetBlast(player);
    }
    
    @Override
    public ArrayList<ComboManager.AbilityInformation> getCombination() {
        final ArrayList<ComboManager.AbilityInformation> jetBlast = new ArrayList<ComboManager.AbilityInformation>();
        jetBlast.add(new ComboManager.AbilityInformation("FireJet", ClickType.SHIFT_DOWN));
        jetBlast.add(new ComboManager.AbilityInformation("FireJet", ClickType.SHIFT_UP));
        jetBlast.add(new ComboManager.AbilityInformation("FireJet", ClickType.SHIFT_DOWN));
        jetBlast.add(new ComboManager.AbilityInformation("FireJet", ClickType.SHIFT_UP));
        jetBlast.add(new ComboManager.AbilityInformation("FireShield", ClickType.SHIFT_DOWN));
        jetBlast.add(new ComboManager.AbilityInformation("FireShield", ClickType.SHIFT_UP));
        jetBlast.add(new ComboManager.AbilityInformation("FireJet", ClickType.LEFT_CLICK));
        return jetBlast;
    }
    
    @Override
    public void progress() {
        if (System.currentTimeMillis() - this.time > this.duration) {
            this.remove();
            return;
        }
        if (CoreAbility.hasAbility(this.player, FireJet.class)) {
            if (this.firstTime) {
                if (this.bPlayer.isOnCooldown("JetBlast") && !this.bPlayer.isAvatarState()) {
                    this.remove();
                    return;
                }
                this.bPlayer.addCooldown("JetBlast", this.cooldown);
                this.firstTime = false;
                final float spread = 0.0f;
                ParticleEffect.LARGE_EXPLODE.display(this.player.getLocation(), 0.0f, 0.0f, 0.0f, 0.0f, 1);
                this.player.getWorld().playSound(this.player.getLocation(), Sound.ENTITY_GENERIC_EXPLODE, 15.0f, 0.0f);
            }
            final FireJet fj = CoreAbility.getAbility(this.player, FireJet.class);
            fj.setSpeed(this.speed);
            fj.setDuration(this.duration);
            final FireComboStream fs = new FireComboStream(this.player, this, this.player.getVelocity().clone().multiply(-1), this.player.getLocation(), 3.0, 0.5);
            fs.setDensity(1);
            fs.setSpread(0.9f);
            fs.setUseNewParticles(true);
            fs.setCollides(false);
            fs.runTaskTimer((Plugin)ProjectKorra.plugin, 0L, 1L);
            this.tasks.add(fs);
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
        return "JetBlast";
    }
    
    @Override
    public Location getLocation() {
        return this.player.getLocation();
    }
    
    @Override
    public boolean isHarmlessAbility() {
        return false;
    }
    
    @Override
    public String getInstructions() {
        return "FireJet (Tap Shift) > FireJet (Tap Shift) > FireShield (Tap Shift) > FireJet";
    }
}
