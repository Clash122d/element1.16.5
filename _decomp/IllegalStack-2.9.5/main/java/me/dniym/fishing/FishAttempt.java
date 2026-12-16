// 
// Decompiled by Procyon v0.6.0
// 

package main.java.me.dniym.fishing;

import java.util.Iterator;
import org.bukkit.entity.FishHook;
import java.util.ArrayList;
import org.bukkit.entity.Player;
import java.util.List;
import org.bukkit.Location;
import java.util.UUID;
import java.util.HashMap;

public class FishAttempt
{
    static HashMap<UUID, FishAttempt> attempts;
    Long lastFish;
    long spamThreshold;
    Location lastLocation;
    double range;
    private int count;
    private int sameSpotCount;
    private final List<Location> BLACKLIST;
    
    public FishAttempt(final Player p) {
        this.lastFish = 0L;
        this.spamThreshold = 1000L;
        this.lastLocation = null;
        this.range = 0.3;
        this.count = 0;
        this.sameSpotCount = 0;
        this.BLACKLIST = new ArrayList<Location>();
        FishAttempt.attempts.put(p.getUniqueId(), this);
    }
    
    public static FishAttempt findPlayer(final Player p) {
        if (FishAttempt.attempts.containsKey(p.getUniqueId())) {
            return FishAttempt.attempts.get(p.getUniqueId());
        }
        return new FishAttempt(p);
    }
    
    public static FishHook findHook(final Player player) {
        for (final FishHook fh : player.getWorld().getEntitiesByClass((Class)FishHook.class)) {
            if (fh.getShooter() instanceof Player && fh.getShooter() == player) {
                return fh;
            }
        }
        return null;
    }
    
    public void fishCaught(final Location hookLoc) {
        if (this.lastLocation == null || this.lastLocation.getWorld() != hookLoc.getWorld()) {
            this.lastLocation = hookLoc;
        }
        final Location testLoc = hookLoc.clone();
        testLoc.setY(this.lastLocation.getY());
        if (this.lastLocation.getWorld() == testLoc.getWorld() && this.lastLocation.distance(testLoc) <= this.range) {
            this.setSameSpotCount(this.getSameSpotCount() + 1);
        }
        else {
            this.setSameSpotCount(1);
            this.lastLocation = hookLoc;
        }
    }
    
    public void addAttempt() {
        if (System.currentTimeMillis() >= this.lastFish) {
            this.count = 1;
        }
        else {
            ++this.count;
        }
        this.lastFish = System.currentTimeMillis() + this.spamThreshold;
    }
    
    public int getCount() {
        return this.count;
    }
    
    public void setCount(final int count) {
        this.count = count;
    }
    
    public int getSameSpotCount() {
        return this.sameSpotCount;
    }
    
    public void setSameSpotCount(final int sameSpotCount) {
        this.sameSpotCount = sameSpotCount;
    }
    
    public void reset() {
        this.sameSpotCount = 0;
        this.lastLocation = null;
    }
    
    public void blackList(final Location location) {
        if (this.getBLACKLIST().size() > 3) {
            this.getBLACKLIST().remove(0);
        }
        this.getBLACKLIST().add(location);
    }
    
    public List<Location> getBLACKLIST() {
        return this.BLACKLIST;
    }
    
    public boolean isBlackListedSpot(final Location location) {
        for (final Location l : this.BLACKLIST) {
            final Location testLoc = l.clone();
            testLoc.setY(location.getY());
            if (location.getWorld() != testLoc.getWorld()) {
                continue;
            }
            if (testLoc.distance(location) <= this.range) {
                return true;
            }
        }
        return false;
    }
    
    static {
        FishAttempt.attempts = new HashMap<UUID, FishAttempt>();
    }
}
