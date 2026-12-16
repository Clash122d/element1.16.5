// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.wrappers;

import com.sk89q.worldedit.math.Vector3;
import com.sk89q.worldedit.entity.Player;
import com.sk89q.worldedit.util.Location;

public class LocationMaskedPlayerWrapper extends AsyncPlayer
{
    private final boolean allowTeleport;
    private Location position;
    
    public LocationMaskedPlayerWrapper(final Player parent, final Location position) {
        this(parent, position, false);
    }
    
    public LocationMaskedPlayerWrapper(final Player parent, final Location position, final boolean allowTeleport) {
        super(parent);
        this.position = position;
        this.allowTeleport = allowTeleport;
    }
    
    @Override
    public Location getLocation() {
        return this.position;
    }
    
    @Override
    public void setPosition(final Vector3 pos) {
        if (this.allowTeleport) {
            super.setPosition(pos);
            this.update();
        }
    }
    
    private void update() {
        this.position = super.getLocation();
    }
    
    @Override
    public void setPosition(final Vector3 pos, final float pitch, final float yaw) {
        if (this.allowTeleport) {
            super.setPosition(pos, pitch, yaw);
            this.update();
        }
    }
    
    @Override
    public void findFreePosition(final Location searchPos) {
        if (this.allowTeleport) {
            super.findFreePosition(searchPos);
            this.update();
        }
    }
    
    @Override
    public void setOnGround(final Location searchPos) {
        if (this.allowTeleport) {
            super.setOnGround(searchPos);
            this.update();
        }
    }
    
    @Override
    public void findFreePosition() {
        if (this.allowTeleport) {
            super.findFreePosition();
            this.update();
        }
    }
    
    @Override
    public boolean ascendLevel() {
        if (this.allowTeleport && super.ascendLevel()) {
            this.update();
            return true;
        }
        return false;
    }
    
    @Override
    public boolean descendLevel() {
        if (this.allowTeleport && super.descendLevel()) {
            this.update();
            return true;
        }
        return false;
    }
    
    @Override
    public boolean ascendToCeiling(final int clearance) {
        if (this.allowTeleport && super.ascendToCeiling(clearance)) {
            this.update();
            return true;
        }
        return false;
    }
    
    @Override
    public boolean ascendToCeiling(final int clearance, final boolean alwaysGlass) {
        if (this.allowTeleport && super.ascendToCeiling(clearance, alwaysGlass)) {
            this.update();
            return true;
        }
        return false;
    }
    
    @Override
    public boolean ascendUpwards(final int distance) {
        if (this.allowTeleport && super.ascendUpwards(distance)) {
            this.update();
            return true;
        }
        return false;
    }
    
    @Override
    public boolean ascendUpwards(final int distance, final boolean alwaysGlass) {
        if (this.allowTeleport && super.ascendUpwards(distance, alwaysGlass)) {
            this.update();
            return true;
        }
        return false;
    }
    
    @Override
    public void floatAt(final int x, final int y, final int z, final boolean alwaysGlass) {
        if (this.allowTeleport) {
            super.floatAt(x, y, z, alwaysGlass);
            this.update();
        }
    }
}
