// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementtraining.data.level;

import lombok.Generated;
import org.bukkit.entity.Player;
import org.bukkit.Location;
import ru.cwcode.soul_krt.elementcraft.elementtraining.data.arena.ArenaSession;
import java.util.Collection;
import ru.cwcode.cwutils.commands.CommandsUtils;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import ru.cwcode.soul_krt.elementcraft.elementtraining.wrapper.persistent.LocationWrapper;
import java.util.List;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonProperty;
import ru.cwcode.soul_krt.elementcraft.elementtraining.service.LevelDataService;
import ru.cwcode.soul_krt.elementcraft.elementtraining.config.GeneralConfig;

public abstract class Level
{
    private static GeneralConfig generalConfig;
    private static LevelDataService levelDataService;
    @JsonProperty("level-number")
    private final int levelNumber;
    @JsonProperty("world-name")
    private String worldName;
    @JsonProperty("schematic-name")
    private String schematicName;
    @JsonProperty("schematic-offset-x")
    private int schematicOffsetX;
    @JsonProperty("schematic-offset-y")
    private int schematicOffsetY;
    @JsonProperty("schematic-offset-z")
    private int schematicOffsetZ;
    @JsonProperty("max-distance")
    private int maxDistance;
    @JsonProperty("available-commands")
    private List<String> availableCommands;
    @JsonProperty("location-teleport")
    private LocationWrapper locationTeleport;
    @JsonProperty("location-tasks")
    private LocationWrapper locationTasks;
    @JsonProperty("location-portal-pos-1")
    private LocationWrapper locationPortalPos1;
    @JsonProperty("location-portal-pos-2")
    private LocationWrapper locationPortalPos2;
    
    public Level(final Level level) {
        this(level.getLevelNumber());
        for (final Field declaredField : Level.class.getDeclaredFields()) {
            try {
                if (!Modifier.isFinal(declaredField.getModifiers())) {
                    declaredField.setAccessible(true);
                    declaredField.set(this, declaredField.get(level));
                }
            }
            catch (final IllegalAccessException e) {
                throw new RuntimeException(e);
            }
        }
        for (final Field declaredField : this.getClass().getDeclaredFields()) {
            try {
                if (!Modifier.isFinal(declaredField.getModifiers())) {
                    declaredField.setAccessible(true);
                    declaredField.set(this, declaredField.get(level));
                }
            }
            catch (final IllegalAccessException e) {
                throw new RuntimeException(e);
            }
        }
    }
    
    public boolean isAvailableCommand(final String message) {
        return CommandsUtils.containsCommand((Collection)this.getAvailableCommands(), message);
    }
    
    public Location getLocationTeleport(final ArenaSession arenaSession) {
        if (this.getLocationTeleport() == null) {
            return arenaSession.getPasteLocation().add(0.0, 100.0, 0.0);
        }
        return this.getLocationTeleport().toModifiedLocation(arenaSession);
    }
    
    public Location getLocationTasks(final ArenaSession arenaSession) {
        if (this.getLocationTasks() == null) {
            return null;
        }
        return this.getLocationTasks().toModifiedLocation(arenaSession);
    }
    
    public Location getLocationPortalPos1(final ArenaSession arenaSession) {
        if (this.getLocationPortalPos1() == null) {
            return null;
        }
        return this.getLocationPortalPos1().toModifiedLocation(arenaSession);
    }
    
    public Location getLocationPortalPos2(final ArenaSession arenaSession) {
        if (this.getLocationPortalPos2() == null) {
            return null;
        }
        return this.getLocationPortalPos2().toModifiedLocation(arenaSession);
    }
    
    public void setLocationTeleport(final ArenaSession arenaSession, final Location location) {
        this.setLocationTeleport(new LocationWrapper(arenaSession.unmodifyLocation(location)));
    }
    
    public void setLocationTasks(final ArenaSession arenaSession, final Location location) {
        this.setLocationTasks(new LocationWrapper(arenaSession.unmodifyLocation(location)));
    }
    
    public void setLocationPortalPos1(final ArenaSession arenaSession, final Location location) {
        this.setLocationPortalPos1(new LocationWrapper(arenaSession.unmodifyLocation(location)));
    }
    
    public void setLocationPortalPos2(final ArenaSession arenaSession, final Location location) {
        this.setLocationPortalPos2(new LocationWrapper(arenaSession.unmodifyLocation(location)));
    }
    
    public boolean canJoin(final Player player) {
        final int passedLevel = Level.levelDataService.getMaxPassedLevelCached(player);
        final boolean isRetake = passedLevel >= this.getLevelNumber();
        if (!Level.generalConfig.isCanRetakeTraining() && isRetake) {
            return false;
        }
        final boolean isFirstLevel = this.getLevelNumber() == 1;
        return isFirstLevel || passedLevel + 1 >= this.getLevelNumber();
    }
    
    public abstract Stage<? extends Level> createFirstStage(final LevelRunner levelRunner);
    
    public abstract int getNextLevelNumber();
    
    public abstract void giveReward(final Player player);
    
    @Generated
    public int getLevelNumber() {
        return this.levelNumber;
    }
    
    @Generated
    public String getWorldName() {
        return this.worldName;
    }
    
    @Generated
    public String getSchematicName() {
        return this.schematicName;
    }
    
    @Generated
    public int getSchematicOffsetX() {
        return this.schematicOffsetX;
    }
    
    @Generated
    public int getSchematicOffsetY() {
        return this.schematicOffsetY;
    }
    
    @Generated
    public int getSchematicOffsetZ() {
        return this.schematicOffsetZ;
    }
    
    @Generated
    public int getMaxDistance() {
        return this.maxDistance;
    }
    
    @Generated
    public void setWorldName(final String worldName) {
        this.worldName = worldName;
    }
    
    @Generated
    public void setSchematicName(final String schematicName) {
        this.schematicName = schematicName;
    }
    
    @Generated
    public void setSchematicOffsetX(final int schematicOffsetX) {
        this.schematicOffsetX = schematicOffsetX;
    }
    
    @Generated
    public void setSchematicOffsetY(final int schematicOffsetY) {
        this.schematicOffsetY = schematicOffsetY;
    }
    
    @Generated
    public void setSchematicOffsetZ(final int schematicOffsetZ) {
        this.schematicOffsetZ = schematicOffsetZ;
    }
    
    @Generated
    public void setMaxDistance(final int maxDistance) {
        this.maxDistance = maxDistance;
    }
    
    @Generated
    public void setAvailableCommands(final List<String> availableCommands) {
        this.availableCommands = availableCommands;
    }
    
    @Generated
    public Level(final int levelNumber) {
        this.schematicOffsetX = 1000;
        this.schematicOffsetY = 100;
        this.schematicOffsetZ = 0;
        this.maxDistance = 16;
        this.availableCommands = List.of("elementtraining", "training", "b elements", "b bind", "b choose", "choose");
        this.levelNumber = levelNumber;
    }
    
    @Generated
    private List<String> getAvailableCommands() {
        return this.availableCommands;
    }
    
    @Generated
    private LocationWrapper getLocationTeleport() {
        return this.locationTeleport;
    }
    
    @Generated
    private void setLocationTeleport(final LocationWrapper locationTeleport) {
        this.locationTeleport = locationTeleport;
    }
    
    @Generated
    private LocationWrapper getLocationTasks() {
        return this.locationTasks;
    }
    
    @Generated
    private void setLocationTasks(final LocationWrapper locationTasks) {
        this.locationTasks = locationTasks;
    }
    
    @Generated
    private LocationWrapper getLocationPortalPos1() {
        return this.locationPortalPos1;
    }
    
    @Generated
    private void setLocationPortalPos1(final LocationWrapper locationPortalPos1) {
        this.locationPortalPos1 = locationPortalPos1;
    }
    
    @Generated
    private LocationWrapper getLocationPortalPos2() {
        return this.locationPortalPos2;
    }
    
    @Generated
    private void setLocationPortalPos2(final LocationWrapper locationPortalPos2) {
        this.locationPortalPos2 = locationPortalPos2;
    }
}
