// 
// Decompiled by Procyon v0.6.0
// 

package dev.geco.gsit.event.feature;

import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.entity.Pose;
import dev.geco.gsit.api.event.PlayerStopPoseEvent;
import dev.geco.gsit.GSitMain;
import org.bukkit.event.Listener;

public class SpinConfusionEventHandler implements Listener
{
    private final GSitMain gSitMain;
    
    public SpinConfusionEventHandler(final GSitMain gSitMain) {
        this.gSitMain = gSitMain;
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void playerStopPoseEvent(final PlayerStopPoseEvent event) {
        if (event.getPose().getPose() != Pose.SPIN_ATTACK) {
            return;
        }
        if (!this.gSitMain.getConfigService().FEATUREFLAGS.contains("SPIN_CONFUSION")) {
            return;
        }
        event.getPlayer().addPotionEffect(new PotionEffect(PotionEffectType.getByName(this.gSitMain.getVersionManager().isNewerOrVersion(20, 5) ? "NAUSEA" : "CONFUSION"), 120, 2));
    }
}
