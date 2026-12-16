// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.hooks;

import com.intellectualcrafters.plot.flag.BooleanFlag;
import com.intellectualcrafters.plot.object.PlotPlayer;
import com.intellectualcrafters.plot.object.Plot;
import com.intellectualcrafters.plot.object.PlotArea;
import com.intellectualcrafters.plot.object.Location;
import org.bukkit.entity.Vehicle;
import org.bukkit.entity.Creature;
import org.bukkit.entity.Tameable;
import org.bukkit.entity.EnderDragon;
import org.bukkit.entity.Monster;
import com.intellectualcrafters.plot.util.Permissions;
import com.intellectualcrafters.plot.flag.Flag;
import com.intellectualcrafters.plot.flag.Flags;
import org.bukkit.entity.Hanging;
import com.plotsquared.bukkit.util.BukkitUtil;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import de.Keyle.MyPet.api.util.hooks.PluginHookName;
import de.Keyle.MyPet.api.util.hooks.types.MountInsideHook;
import de.Keyle.MyPet.api.util.hooks.types.PlayerVersusEntityHook;
import de.Keyle.MyPet.api.util.hooks.types.PlayerVersusPlayerHook;

@PluginHookName("PlotSquared")
public class PlotSquaredHook implements PlayerVersusPlayerHook, PlayerVersusEntityHook, MountInsideHook
{
    protected boolean isV4;
    
    public PlotSquaredHook() {
        this.isV4 = false;
    }
    
    @Override
    public String getActivationMessage() {
        return this.isV4 ? "" : " (Legacy)";
    }
    
    @Override
    public boolean onEnable() {
        try {
            Class.forName("com.github.intellectualsites.plotsquared.plot.object.Plot");
            this.isV4 = true;
        }
        catch (final ClassNotFoundException e) {
            try {
                Class.forName("com.intellectualcrafters.plot.flag.BooleanFlag");
                this.isV4 = false;
            }
            catch (final ClassNotFoundException e2) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public boolean canHurt(final Player attacker, final Entity defender) {
        if (this.isV4) {
            return V4.canHurt(attacker, defender);
        }
        return V3.canHurt(attacker, defender);
    }
    
    @Override
    public boolean playerCanMount(final MyPetPlayer player, final Entity pet) {
        return true;
    }
    
    @Override
    public boolean canHurt(final Player attacker, final Player defender) {
        return this.canHurt(attacker, (Entity)defender);
    }
    
    private static class V3
    {
        public static boolean canHurt(final Player attacker, final Entity defender) {
            try {
                final Location dloc = BukkitUtil.getLocation((Entity)attacker);
                final Location vloc = BukkitUtil.getLocation(defender);
                final PlotArea dArea = dloc.getPlotArea();
                final PlotArea vArea = (dArea != null && dArea.contains(vloc.getX(), vloc.getZ())) ? dArea : vloc.getPlotArea();
                if (dArea != null || vArea != null) {
                    final Plot dplot = (dArea != null) ? dArea.getPlot(dloc) : null;
                    final Plot vplot = (vArea != null) ? vArea.getPlot(vloc) : null;
                    Plot plot;
                    String stub;
                    if (dplot == null && vplot == null) {
                        if (dArea == null) {
                            return true;
                        }
                        plot = null;
                        stub = "road";
                    }
                    else {
                        if (defender.getTicksLived() > attacker.getTicksLived()) {
                            if (dplot != null && defender instanceof Player) {
                                plot = dplot;
                            }
                            else if (vplot == null) {
                                plot = dplot;
                            }
                            else {
                                plot = vplot;
                            }
                        }
                        else if (dplot != null && defender instanceof Player) {
                            plot = ((vplot == null) ? dplot : vplot);
                        }
                        else if (vplot == null) {
                            plot = dplot;
                        }
                        else {
                            plot = vplot;
                        }
                        stub = (plot.hasOwner() ? "other" : "unowned");
                    }
                    final PlotPlayer plotPlayer1 = BukkitUtil.getPlayer(attacker);
                    if (defender instanceof Hanging) {
                        final BooleanFlag flag = Flags.HANGING_BREAK;
                        if (plot != null && ((boolean)plot.getFlag((Flag)flag, (Object)Boolean.FALSE) || plot.isAdded(plotPlayer1.getUUID()))) {
                            return true;
                        }
                        if (!Permissions.hasPermission(plotPlayer1, "plots.admin.destroy." + stub)) {
                            return false;
                        }
                    }
                    else if (defender.getEntityId() == 30) {
                        final BooleanFlag flag = Flags.MISC_BREAK;
                        if (plot != null && ((boolean)plot.getFlag((Flag)flag, (Object)Boolean.FALSE) || plot.isAdded(plotPlayer1.getUUID()))) {
                            return true;
                        }
                        if (!Permissions.hasPermission(plotPlayer1, "plots.admin.destroy." + stub)) {
                            return false;
                        }
                    }
                    else if (!(defender instanceof Monster) && !(defender instanceof EnderDragon)) {
                        if (defender instanceof Tameable) {
                            if (plot != null) {
                                BooleanFlag flag = Flags.TAMED_ATTACK;
                                if (plot.getFlag((Flag)flag, (Object)Boolean.FALSE)) {
                                    return true;
                                }
                                flag = Flags.PVE;
                                if (plot.getFlag((Flag)flag, (Object)Boolean.FALSE)) {
                                    return true;
                                }
                                if (plot.isAdded(plotPlayer1.getUUID())) {
                                    return true;
                                }
                            }
                            if (!Permissions.hasPermission(plotPlayer1, "plots.admin.pve." + stub)) {
                                return false;
                            }
                        }
                        else if (defender instanceof Player) {
                            if (plot != null) {
                                final BooleanFlag flag = Flags.PVP;
                                return !flag.isFalse(plot) || Permissions.hasPermission(plotPlayer1, "plots.admin.pvp." + stub);
                            }
                            if (!Permissions.hasPermission(plotPlayer1, "plots.admin.pvp." + stub)) {
                                return false;
                            }
                        }
                        else if (!(defender instanceof Creature)) {
                            if (defender instanceof Vehicle) {
                                return true;
                            }
                            final BooleanFlag flag = Flags.PVE;
                            if (plot != null && ((boolean)plot.getFlag((Flag)flag, (Object)Boolean.FALSE) || plot.isAdded(plotPlayer1.getUUID()))) {
                                return true;
                            }
                            if (!Permissions.hasPermission(plotPlayer1, "plots.admin.pve." + stub)) {
                                return false;
                            }
                        }
                        else {
                            if (plot != null) {
                                BooleanFlag flag = Flags.ANIMAL_ATTACK;
                                if (plot.getFlag((Flag)flag, (Object)Boolean.FALSE)) {
                                    return true;
                                }
                                flag = Flags.PVE;
                                if (plot.getFlag((Flag)flag, (Object)Boolean.FALSE)) {
                                    return true;
                                }
                                if (plot.isAdded(plotPlayer1.getUUID())) {
                                    return true;
                                }
                            }
                            if (!Permissions.hasPermission(plotPlayer1, "plots.admin.pve." + stub)) {
                                return false;
                            }
                        }
                    }
                    else {
                        if (plot != null) {
                            BooleanFlag flag = Flags.HOSTILE_ATTACK;
                            if (plot.getFlag((Flag)flag, (Object)Boolean.FALSE)) {
                                return true;
                            }
                            flag = Flags.PVE;
                            if (plot.getFlag((Flag)flag, (Object)Boolean.FALSE)) {
                                return true;
                            }
                            if (plot.isAdded(plotPlayer1.getUUID())) {
                                return true;
                            }
                        }
                        if (!Permissions.hasPermission(plotPlayer1, "plots.admin.pve." + stub)) {
                            return false;
                        }
                    }
                }
            }
            catch (final Throwable t) {}
            return true;
        }
    }
    
    private static class V4
    {
        public static boolean canHurt(final Player attacker, final Entity defender) {
            try {
                final com.github.intellectualsites.plotsquared.plot.object.Location dloc = com.github.intellectualsites.plotsquared.bukkit.util.BukkitUtil.getLocation((Entity)attacker);
                final com.github.intellectualsites.plotsquared.plot.object.Location vloc = com.github.intellectualsites.plotsquared.bukkit.util.BukkitUtil.getLocation(defender);
                final com.github.intellectualsites.plotsquared.plot.object.PlotArea dArea = dloc.getPlotArea();
                final com.github.intellectualsites.plotsquared.plot.object.PlotArea vArea = (dArea != null && dArea.contains(vloc.getX(), vloc.getZ())) ? dArea : vloc.getPlotArea();
                if (dArea == null && vArea == null) {
                    return true;
                }
                final com.github.intellectualsites.plotsquared.plot.object.Plot dplot = (dArea != null) ? dArea.getPlot(dloc) : null;
                final com.github.intellectualsites.plotsquared.plot.object.Plot vplot = (vArea != null) ? vArea.getPlot(vloc) : null;
                com.github.intellectualsites.plotsquared.plot.object.Plot plot;
                String stub;
                if (dplot == null && vplot == null) {
                    if (dArea == null) {
                        return true;
                    }
                    plot = null;
                    stub = "road";
                }
                else {
                    if (defender.getTicksLived() > attacker.getTicksLived()) {
                        if (dplot == null || !(defender instanceof Player)) {
                            plot = ((vplot == null) ? dplot : vplot);
                        }
                        else {
                            plot = dplot;
                        }
                    }
                    else if (dplot == null || !(defender instanceof Player)) {
                        plot = ((vplot == null) ? dplot : vplot);
                    }
                    else if (vplot == null) {
                        plot = dplot;
                    }
                    else {
                        plot = vplot;
                    }
                    stub = (plot.hasOwner() ? "other" : "unowned");
                }
                final com.github.intellectualsites.plotsquared.plot.object.PlotPlayer plotPlayer = com.github.intellectualsites.plotsquared.bukkit.util.BukkitUtil.getPlayer(attacker);
                if (defender instanceof Hanging) {
                    return (plot != null && ((boolean)plot.getFlag((com.github.intellectualsites.plotsquared.plot.flag.Flag)com.github.intellectualsites.plotsquared.plot.flag.Flags.HANGING_BREAK, (Object)false) || plot.isAdded(plotPlayer.getUUID()))) || com.github.intellectualsites.plotsquared.plot.util.Permissions.hasPermission(plotPlayer, "plots.admin.destroy." + stub);
                }
                if (defender.getEntityId() == 30) {
                    return (plot != null && ((boolean)plot.getFlag((com.github.intellectualsites.plotsquared.plot.flag.Flag)com.github.intellectualsites.plotsquared.plot.flag.Flags.MISC_BREAK, (Object)false) || plot.isAdded(plotPlayer.getUUID()))) || com.github.intellectualsites.plotsquared.plot.util.Permissions.hasPermission(plotPlayer, "plots.admin.destroy." + stub);
                }
                if (defender instanceof Monster || defender instanceof EnderDragon) {
                    return (plot != null && ((boolean)plot.getFlag((com.github.intellectualsites.plotsquared.plot.flag.Flag)com.github.intellectualsites.plotsquared.plot.flag.Flags.HOSTILE_ATTACK, (Object)false) || (boolean)plot.getFlag((com.github.intellectualsites.plotsquared.plot.flag.Flag)com.github.intellectualsites.plotsquared.plot.flag.Flags.PVE, (Object)false) || plot.isAdded(plotPlayer.getUUID()))) || com.github.intellectualsites.plotsquared.plot.util.Permissions.hasPermission(plotPlayer, "plots.admin.pve." + stub);
                }
                if (defender instanceof Tameable) {
                    return (plot != null && ((boolean)plot.getFlag((com.github.intellectualsites.plotsquared.plot.flag.Flag)com.github.intellectualsites.plotsquared.plot.flag.Flags.TAMED_ATTACK, (Object)false) || (boolean)plot.getFlag((com.github.intellectualsites.plotsquared.plot.flag.Flag)com.github.intellectualsites.plotsquared.plot.flag.Flags.PVE, (Object)false) || plot.isAdded(plotPlayer.getUUID()))) || com.github.intellectualsites.plotsquared.plot.util.Permissions.hasPermission(plotPlayer, "plots.admin.pve." + stub);
                }
                if (defender instanceof Player) {
                    if (plot != null) {
                        return !com.github.intellectualsites.plotsquared.plot.flag.Flags.PVP.isFalse(plot) || com.github.intellectualsites.plotsquared.plot.util.Permissions.hasPermission(plotPlayer, "plots.admin.pvp." + stub);
                    }
                    return com.github.intellectualsites.plotsquared.plot.util.Permissions.hasPermission(plotPlayer, "plots.admin.pvp." + stub);
                }
                else {
                    if (defender instanceof Creature) {
                        return (plot != null && ((boolean)plot.getFlag((com.github.intellectualsites.plotsquared.plot.flag.Flag)com.github.intellectualsites.plotsquared.plot.flag.Flags.ANIMAL_ATTACK, (Object)false) || (boolean)plot.getFlag((com.github.intellectualsites.plotsquared.plot.flag.Flag)com.github.intellectualsites.plotsquared.plot.flag.Flags.PVE, (Object)false) || plot.isAdded(plotPlayer.getUUID()))) || com.github.intellectualsites.plotsquared.plot.util.Permissions.hasPermission(plotPlayer, "plots.admin.pve." + stub);
                    }
                    return (plot != null && ((boolean)plot.getFlag((com.github.intellectualsites.plotsquared.plot.flag.Flag)com.github.intellectualsites.plotsquared.plot.flag.Flags.PVE, (Object)false) || plot.isAdded(plotPlayer.getUUID()))) || com.github.intellectualsites.plotsquared.plot.util.Permissions.hasPermission(plotPlayer, "plots.admin.pve." + stub);
                }
            }
            catch (final Throwable t) {
                return true;
            }
        }
    }
}
