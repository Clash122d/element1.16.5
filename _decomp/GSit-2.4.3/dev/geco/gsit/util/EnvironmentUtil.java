// 
// Decompiled by Procyon v0.6.0
// 

package dev.geco.gsit.util;

import org.bukkit.entity.Player;
import org.bukkit.Location;
import org.bukkit.permissions.Permissible;
import org.jetbrains.annotations.NotNull;
import org.bukkit.entity.Entity;
import dev.geco.gsit.GSitMain;

public class EnvironmentUtil
{
    private final GSitMain gSitMain;
    
    public EnvironmentUtil(final GSitMain gSitMain) {
        this.gSitMain = gSitMain;
    }
    
    public boolean isEntityInAllowedWorld(@NotNull final Entity entity) {
        boolean allowed = !this.gSitMain.getConfigService().WORLDBLACKLIST.contains(entity.getWorld().getName());
        if (!this.gSitMain.getConfigService().WORLDWHITELIST.isEmpty() && !this.gSitMain.getConfigService().WORLDWHITELIST.contains(entity.getWorld().getName())) {
            allowed = false;
        }
        return allowed || this.gSitMain.getPermissionService().hasPermission((Permissible)entity, "ByPass.World", "ByPass.*");
    }
    
    public boolean canUseInLocation(@NotNull final Location location, @NotNull final Player player, @NotNull final String flag) {
        if (this.gSitMain.getPermissionService().hasPermission((Permissible)player, "ByPass.Region", "ByPass.*")) {
            return true;
        }
        if (this.gSitMain.getPlotSquaredLink() != null) {
            if (flag.equalsIgnoreCase("sit")) {
                if (!this.gSitMain.getPlotSquaredLink().canUseSitInLocation(location, player)) {
                    return false;
                }
            }
            else if (flag.equalsIgnoreCase("playersit")) {
                if (!this.gSitMain.getPlotSquaredLink().canUsePlayerSitInLocation(location, player)) {
                    return false;
                }
            }
            else if (!this.gSitMain.getPlotSquaredLink().canUseInLocation(location, player)) {
                return false;
            }
        }
        return (this.gSitMain.getWorldGuardLink() == null || this.gSitMain.getWorldGuardLink().canUseInLocation(location, player, flag)) && (this.gSitMain.getGriefPreventionLink() == null || this.gSitMain.getGriefPreventionLink().canUseInLocation(location, player));
    }
}
