// 
// Decompiled by Procyon v0.6.0
// 

package ru.bd.energy.ability.energydash;

import java.util.HashMap;
import ru.bd.energy.EnergyElement;
import com.projectkorra.projectkorra.Element;
import org.bukkit.util.Vector;
import org.bukkit.Location;
import ru.bd.energy.Methods;
import org.bukkit.Sound;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import java.util.UUID;
import java.util.Map;
import ru.bd.energy.EnergyAbility;

public class EnergyDash extends EnergyAbility
{
    private static final Map<UUID, Long> JUMPED_PLAYERS;
    private long startTime;
    
    public EnergyDash(final Player player) {
        super(player);
        if (!this.bPlayer.canBend((CoreAbility)this) || CoreAbility.hasAbility(player, (Class)this.getClass()) || this.bPlayer.isOnCooldown((Ability)this) || GeneralMethods.isRegionProtectedFromBuild((Ability)this, player.getLocation())) {
            return;
        }
        this.setFields();
        Methods.playSound(Sound.ENTITY_ENDER_DRAGON_FLAP, player.getLocation());
        this.start();
    }
    
    private void setFields() {
        this.startTime = System.currentTimeMillis();
        final double speed = this.config.getDouble("Speed");
        this.cooldown = this.config.getLong("Cooldown");
        EnergyDash.JUMPED_PLAYERS.put(this.player.getUniqueId(), System.currentTimeMillis());
        final Location origin = this.player.getLocation();
        final Vector dir = origin.getDirection().multiply(speed);
        this.player.setVelocity(dir);
        final int noDamageTicks = (int)(this.config.getDouble("NoDamageSeconds") * 20.0);
        this.player.setNoDamageTicks(noDamageTicks);
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public Location getLocation() {
        return this.player.getLocation();
    }
    
    public String getName() {
        return "EnergyDash";
    }
    
    public boolean isHarmlessAbility() {
        return false;
    }
    
    public boolean isSneakAbility() {
        return false;
    }
    
    public void progress() {
        if (this.player.isDead() || !this.player.isOnline() || this.bPlayer.isChiBlocked() || GeneralMethods.isRegionProtectedFromBuild((Ability)this, this.player.getLocation())) {
            this.bPlayer.addCooldown((Ability)this);
            this.remove();
        }
        for (double i = -3.0; i <= 3.0; i += 0.5) {
            this.spawnParticles(i);
        }
        if (System.currentTimeMillis() - this.startTime < 1000L) {
            return;
        }
        if (this.player.isOnGround() || this.player.getEyeLocation().add(0.0, -1.0, 0.0).getBlock().isLiquid()) {
            this.bPlayer.addCooldown((Ability)this);
            this.remove();
        }
    }
    
    public String getDescription() {
        return "EnergyDash";
    }
    
    public String getInstructions() {
        return "\u0418\u0441\u043f\u043e\u043b\u044c\u0437\u043e\u0432\u0430\u043d\u0438\u0435: \u041d\u0430\u0436\u0430\u0442\u044c Shift";
    }
    
    public boolean isExplosiveAbility() {
        return false;
    }
    
    public boolean isIgniteAbility() {
        return false;
    }
    
    @Override
    public Element getElement() {
        return EnergyElement.ENERGY;
    }
    
    public void spawnParticles(final double y) {
        Methods.displayParticle(GeneralMethods.getRightSide(this.player.getLocation(), 1.0).add(0.0, y, 0.0), 0.91, 0.09, 0.92);
        Methods.displayParticle(GeneralMethods.getLeftSide(this.player.getLocation(), 1.0).add(0.0, y, 0.0), 0.91, 0.09, 0.92);
    }
    
    public static boolean canUseBow(final Player player) {
        final Long time = EnergyDash.JUMPED_PLAYERS.get(player.getUniqueId());
        return time == null || System.currentTimeMillis() - time > 1000L;
    }
    
    static {
        JUMPED_PLAYERS = new HashMap<UUID, Long>();
    }
}
