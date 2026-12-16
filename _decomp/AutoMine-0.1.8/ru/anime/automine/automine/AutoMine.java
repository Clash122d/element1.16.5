// 
// Decompiled by Procyon v0.6.0
// 

package ru.anime.automine.automine;

import org.bukkit.entity.Player;
import org.bukkit.Bukkit;
import java.util.Iterator;
import java.util.Random;
import ru.anime.automine.util.UtilHologram;
import org.bukkit.World;
import java.util.List;
import org.bukkit.Location;
import org.bukkit.util.Vector;

public class AutoMine
{
    private final String id;
    private final Vector firstPos;
    private final Vector secondPos;
    private final String spawnHologram;
    private final Location hologramPos;
    private final List<String> lines;
    private final World world;
    private final List<TypeMine> typeMine;
    private final int timeUpdate;
    private int time;
    private TypeMine presently;
    private TypeMine next;
    
    public AutoMine(final String id, final Vector firstPos, final Vector secondPos, final String spawnHologram, final Location hologramPos, final List<String> lines, final World world, final List<TypeMine> typeMine, final Integer timeUpdate) {
        this.id = id;
        this.firstPos = firstPos;
        this.secondPos = secondPos;
        this.spawnHologram = spawnHologram;
        this.hologramPos = hologramPos;
        this.lines = lines;
        this.world = world;
        this.typeMine = typeMine;
        this.timeUpdate = timeUpdate;
    }
    
    public void tick() {
        if (this.time == 0) {
            this.presently = null;
            this.update();
        }
        if (this.spawnHologram.equals("true")) {
            UtilHologram.createOrUpdateHologram(this.lines, this.hologramPos, this.id);
        }
        --this.time;
    }
    
    public void update() {
        this.time = this.timeUpdate;
        if (this.presently == null && this.next == null) {
            this.presently = this.genRandomType(this.typeMine);
        }
        if (this.next == null) {
            this.next = this.genRandomType(this.typeMine);
            FullAutoMine.fillBlocks(this.firstPos, this.secondPos, this.world, this.presently);
        }
        else {
            this.presently = this.next;
            FullAutoMine.fillBlocks(this.firstPos, this.secondPos, this.world, this.presently);
            this.next = this.genRandomType(this.typeMine);
        }
    }
    
    public void stop() {
        UtilHologram.remove(this.id);
    }
    
    private TypeMine genRandomType(final List<TypeMine> mine) {
        final Random random = new Random();
        TypeMine type = null;
    Block_2:
        while (true) {
            final int randomChance = random.nextInt(100);
            final Iterator<TypeMine> iterator = mine.iterator();
            while (iterator.hasNext()) {
                type = iterator.next();
                if (type.getChance() >= randomChance) {
                    break Block_2;
                }
            }
        }
        return type;
    }
    
    public static boolean isBetweenLocations(final Location point, final Location loc1, final Location loc2) {
        if (!point.getWorld().equals(loc1.getWorld()) || !point.getWorld().equals(loc2.getWorld())) {
            return false;
        }
        final double x1 = Math.min(loc1.getX(), loc2.getX());
        final double y1 = Math.min(loc1.getY(), loc2.getY());
        final double z1 = Math.min(loc1.getZ(), loc2.getZ());
        final double x2 = Math.max(loc1.getX(), loc2.getX());
        final double y2 = Math.max(loc1.getY(), loc2.getY());
        final double z2 = Math.max(loc1.getZ(), loc2.getZ());
        final double x3 = point.getX();
        final double y3 = point.getY();
        final double z3 = point.getZ();
        return x3 >= x1 && x3 <= x2 && y3 >= y1 && y3 <= y2 && z3 >= z1 && z3 <= z2;
    }
    
    public static void teleportPlayer(final Vector firstPos, final Vector secondPos, final World world) {
        final double maxY = Math.max(firstPos.getY(), secondPos.getY());
        for (final Player player : Bukkit.getOnlinePlayers()) {
            final Location playerLocation = player.getLocation().toCenterLocation();
            final Location first = firstPos.toLocation(world).toCenterLocation();
            final Location second = secondPos.toLocation(world).toCenterLocation();
            if (isBetweenLocations(playerLocation, first, second)) {
                final Vector headDirection = player.getEyeLocation().getDirection();
                playerLocation.setDirection(headDirection).setY(maxY + 1.0);
                player.teleport(playerLocation);
            }
        }
    }
    
    public void setTime(final int time) {
        this.time = time;
    }
    
    public void setPresently(final TypeMine presently) {
        this.presently = presently;
    }
    
    public void setNext(final TypeMine next) {
        this.next = next;
    }
    
    public String getId() {
        return this.id;
    }
    
    public Vector getFirstPos() {
        return this.firstPos;
    }
    
    public Vector getSecondPos() {
        return this.secondPos;
    }
    
    public String getSpawnHologram() {
        return this.spawnHologram;
    }
    
    public Location getHologramPos() {
        return this.hologramPos;
    }
    
    public List<String> getLines() {
        return this.lines;
    }
    
    public World getWorld() {
        return this.world;
    }
    
    public List<TypeMine> getTypeMine() {
        return this.typeMine;
    }
    
    public int getTimeUpdate() {
        return this.timeUpdate;
    }
    
    public int getTime() {
        return this.time;
    }
    
    public TypeMine getPresently() {
        return this.presently;
    }
    
    public TypeMine getNext() {
        return this.next;
    }
}
