// 
// Decompiled by Procyon v0.6.0
// 

package ru.bd.energy.ability.energyblast;

import ru.bd.energy.Methods;
import org.bukkit.Sound;
import net.md_5.bungee.api.ChatColor;
import org.bukkit.Location;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import ru.bd.energy.EnergyAbility;

public class EnergyBlast extends EnergyAbility
{
    private int shots;
    private int currentshots;
    
    public EnergyBlast(final Player player) {
        super(player);
        if (!this.bPlayer.canBend((CoreAbility)this) || CoreAbility.hasAbility(player, (Class)this.getClass()) || this.bPlayer.isOnCooldown((Ability)this) || GeneralMethods.isRegionProtectedFromBuild((Ability)this, player.getLocation())) {
            return;
        }
        this.setFields();
        this.start();
        this.onClick();
    }
    
    private void setFields() {
        this.shots = this.config.getInt("Shots");
        this.cooldown = this.config.getLong("Cooldown");
        this.currentshots = 0;
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public Location getLocation() {
        return this.player.getLocation();
    }
    
    public String getName() {
        return "EnergyBlast";
    }
    
    public boolean isHarmlessAbility() {
        return false;
    }
    
    public boolean isSneakAbility() {
        return false;
    }
    
    public void progress() {
        if (this.player.isDead() || !this.player.isOnline() || this.bPlayer.isChiBlocked() || GeneralMethods.isRegionProtectedFromBuild((Ability)this, this.player.getLocation())) {
            this.remove();
            return;
        }
        if (ChatColor.stripColor(this.bPlayer.getBoundAbilityName()).equalsIgnoreCase("EnergyBlast")) {
            this.player.sendActionBar(String.valueOf(ChatColor.DARK_PURPLE) + "\u0417\u0430\u0440\u044f\u0434\u043e\u0432: " + (this.shots - this.currentshots) + "/" + this.shots);
        }
        if (this.currentshots >= this.shots) {
            this.remove();
        }
    }
    
    public void onClick() {
        new EnergyCharge(this.player);
        Methods.playSound(Sound.ENTITY_PARROT_IMITATE_WITHER, this.player.getLocation());
        ++this.currentshots;
    }
    
    public void remove() {
        this.bPlayer.addCooldown((Ability)this);
        super.remove();
    }
    
    public String getDescription() {
        return "EnergyBlast";
    }
    
    public String getInstructions() {
        return "\u0418\u0441\u043f\u043e\u043b\u044c\u0437\u043e\u0432\u0430\u043d\u0438\u0435: \u043d\u0430\u0436\u0430\u0442\u044c \u041b\u041a\u041c";
    }
    
    public boolean isExplosiveAbility() {
        return false;
    }
    
    public boolean isIgniteAbility() {
        return false;
    }
}
