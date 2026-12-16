// 
// Decompiled by Procyon v0.6.0
// 

package ru.bd.energy.ability.energyhole;

import org.bukkit.Location;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import ru.bd.energy.EnergyAbility;

public class EnergyHole extends EnergyAbility
{
    private Hole hole;
    
    public EnergyHole(final Player player) {
        super(player);
        if (!this.bPlayer.canBend((CoreAbility)this) || this.bPlayer.isOnCooldown((Ability)this) || GeneralMethods.isRegionProtectedFromBuild((Ability)this, player.getLocation()) || CoreAbility.hasAbility(player, (Class)this.getClass())) {
            return;
        }
        this.setFields();
        this.start();
    }
    
    private void setFields() {
        this.cooldown = this.config.getInt("Cooldown");
        final int radius = this.config.getInt("Radius");
        final double power = this.config.getDouble("Power");
        final int damage = this.config.getInt("Damage");
        this.hole = new Hole(this, power, radius, this.player.getEyeLocation().getDirection(), this.player, damage);
    }
    
    public void progress() {
        if (this.player.isDead() || !this.player.isOnline() || this.bPlayer.isChiBlocked()) {
            this.remove();
            return;
        }
        if (this.hole.isStopped()) {
            this.remove();
            this.bPlayer.addCooldown((Ability)this);
            return;
        }
        this.hole.update();
    }
    
    public void remove() {
        super.remove();
        this.hole.remove();
    }
    
    public boolean isSneakAbility() {
        return false;
    }
    
    public boolean isHarmlessAbility() {
        return false;
    }
    
    public boolean isIgniteAbility() {
        return false;
    }
    
    public boolean isExplosiveAbility() {
        return false;
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public String getInstructions() {
        return "\u0418\u0441\u043f\u043e\u043b\u044c\u0437\u043e\u0432\u0430\u043d\u0438\u0435: \u043d\u0430\u0436\u0430\u0442\u044c Shift";
    }
    
    public String getName() {
        return "EnergyHole";
    }
    
    public Location getLocation() {
        return null;
    }
}
