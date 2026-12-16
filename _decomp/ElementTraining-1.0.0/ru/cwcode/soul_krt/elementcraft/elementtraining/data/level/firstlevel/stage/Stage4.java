// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementtraining.data.level.firstlevel.stage;

import lombok.Generated;
import ru.cwcode.soul_krt.elementcraft.elementtraining.data.level.Stage;
import java.util.Optional;
import java.util.function.Supplier;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.event.AbilityBookOpenEvent;
import org.bukkit.util.Vector;
import org.bukkit.Color;
import org.bukkit.Particle;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import ru.cwcode.cwutils.location.LocationUtils;
import org.bukkit.World;
import org.bukkit.Sound;
import ru.cwcode.soul_krt.elementcraft.elementtraining.data.level.firstlevel.FirstLevel;
import org.bukkit.Location;
import ru.cwcode.soul_krt.elementcraft.elementtraining.data.level.LevelRunner;
import ru.cwcode.soul_krt.elementcraft.elementtraining.ElementTraining;

public class Stage4 implements FirstLevelStage
{
    private static ElementTraining elementTraining;
    private final LevelRunner levelRunner;
    private final Location portalCenter;
    private boolean leaved;
    
    public Stage4(final LevelRunner levelRunner) {
        this.leaved = false;
        this.levelRunner = levelRunner;
        final Location pos1 = this.getLevel().getLocationPortalPos1(this.getArenaSession()).toCenterLocation();
        final Location pos2 = this.getLevel().getLocationPortalPos2(this.getArenaSession()).toCenterLocation();
        final World world = this.getArenaSession().worldSession().getWorld();
        final double x = (pos1.getX() + pos2.getX()) / 2.0;
        final double y = Math.min(pos1.getY(), pos2.getY()) + 1.0;
        final double z = (pos1.getZ() + pos2.getZ()) / 2.0;
        this.portalCenter = new Location(world, x, y, z);
        this.fillPortal();
        this.getPlayer().playSound(this.getPlayer().getLocation(), Sound.ENTITY_PLAYER_LEVELUP, 1.0f, 1.0f);
    }
    
    @Override
    public void onTickPassedAsync() {
        super.onTickPassedAsync();
        if (this.condition()) {
            return;
        }
        final Location pos1 = this.getLevel().getLocationPortalPos1(this.getArenaSession()).toCenterLocation();
        final Location pos2 = this.getLevel().getLocationPortalPos2(this.getArenaSession()).toCenterLocation();
        final Location location = this.getPlayer().getLocation().toCenterLocation();
        if (LocationUtils.isInRegion(location, pos1, pos2)) {
            this.leaved = true;
            Bukkit.getScheduler().runTask((Plugin)Stage4.elementTraining, () -> this.complete());
            return;
        }
        final double distance = location.distance(this.portalCenter);
        final Vector vector = this.portalCenter.toVector().subtract(location.toVector()).normalize();
        for (int step = 0; step <= distance; ++step) {
            Particle.REDSTONE.builder().color(Color.RED).count(1).location(location.add(vector)).spawn();
        }
    }
    
    @Override
    public void onAbilityBookOpen(final AbilityBookOpenEvent event, final Player player) {
        event.setCancelled(true);
    }
    
    @Override
    public int getStageNumber() {
        return 4;
    }
    
    @Override
    public Supplier<Optional<Stage<FirstLevel>>> getNextStage() {
        return Optional::empty;
    }
    
    @Override
    public boolean condition() {
        return this.leaved;
    }
    
    @Override
    public void remove() {
    }
    
    @Generated
    @Override
    public LevelRunner getLevelRunner() {
        return this.levelRunner;
    }
}
