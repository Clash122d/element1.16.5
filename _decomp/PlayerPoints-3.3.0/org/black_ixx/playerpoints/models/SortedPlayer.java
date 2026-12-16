// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.models;

import org.black_ixx.playerpoints.util.NameFetcher;
import java.util.UUID;

public class SortedPlayer implements Comparable<SortedPlayer>
{
    private final UUID uuid;
    private final String username;
    private final int points;
    
    public SortedPlayer(final UUID uuid, final String username, final int points) {
        this.uuid = uuid;
        this.username = username;
        this.points = points;
    }
    
    public SortedPlayer(final UUID uuid, final int points) {
        this(uuid, NameFetcher.getName(uuid), points);
    }
    
    public UUID getUniqueId() {
        return this.uuid;
    }
    
    public String getUsername() {
        return this.username;
    }
    
    public int getPoints() {
        return this.points;
    }
    
    @Override
    public int compareTo(final SortedPlayer o) {
        if (this.getPoints() > o.getPoints()) {
            return -1;
        }
        if (this.getPoints() < o.getPoints()) {
            return 1;
        }
        return this.getUniqueId().compareTo(o.getUniqueId());
    }
}
