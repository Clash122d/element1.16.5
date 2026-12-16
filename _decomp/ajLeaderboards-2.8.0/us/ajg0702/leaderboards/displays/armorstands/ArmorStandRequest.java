// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.displays.armorstands;

import java.util.UUID;
import org.bukkit.Location;
import us.ajg0702.leaderboards.displays.signs.BoardSign;

public class ArmorStandRequest
{
    private final BoardSign sign;
    private final Location location;
    private final String name;
    private final UUID id;
    
    public ArmorStandRequest(final BoardSign sign, final Location location, final String name, final UUID id) {
        this.sign = sign;
        this.location = location;
        this.name = name;
        this.id = id;
    }
    
    public BoardSign getSign() {
        return this.sign;
    }
    
    public Location getLocation() {
        return this.location;
    }
    
    public String getName() {
        return this.name;
    }
    
    public UUID getId() {
        return this.id;
    }
}
