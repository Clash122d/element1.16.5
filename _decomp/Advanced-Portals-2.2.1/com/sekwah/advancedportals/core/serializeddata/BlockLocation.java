// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.core.serializeddata;

import com.sekwah.advancedportals.core.data.Direction;

public class BlockLocation
{
    private final int posX;
    private final int posY;
    private final int posZ;
    private final String worldName;
    
    public BlockLocation() {
        this.worldName = "";
        this.posX = 0;
        this.posY = 0;
        this.posZ = 0;
    }
    
    public BlockLocation(final String worldName, final int posX, final int posY, final int posZ) {
        this.worldName = worldName;
        this.posX = posX;
        this.posY = posY;
        this.posZ = posZ;
    }
    
    public BlockLocation(final BlockLocation location, final Direction direction) {
        this.worldName = location.worldName;
        this.posX = location.posX + direction.x;
        this.posY = location.posY + direction.y;
        this.posZ = location.posZ + direction.z;
    }
    
    public int getPosX() {
        return this.posX;
    }
    
    public int getPosY() {
        return this.posY;
    }
    
    public int getPosZ() {
        return this.posZ;
    }
    
    public String getWorldName() {
        return this.worldName;
    }
    
    public boolean equals(final BlockLocation location) {
        return location.posX == this.posX && location.posY == this.posY && location.posZ == this.posZ && location.worldName.equals(this.worldName);
    }
    
    public double distanceTo(final BlockLocation pos) {
        return Math.sqrt(this.distanceToSq(pos));
    }
    
    public double distanceToSq(final BlockLocation pos) {
        final double dx = this.posX - pos.posX;
        final double dy = this.posY - pos.posY;
        final double dz = this.posZ - pos.posZ;
        return dx * dx + dy * dy + dz * dz;
    }
    
    public BlockLocation addY(final double offsetY) {
        return this.addY((int)Math.floor(offsetY));
    }
    
    public BlockLocation addY(final int offsetY) {
        return new BlockLocation(this.worldName, this.posX, this.posY + offsetY, this.posZ);
    }
    
    public int getSize(final BlockLocation pos2) {
        final int minX = Math.min(this.getPosX(), pos2.getPosX());
        final int minY = Math.min(this.getPosY(), pos2.getPosY());
        final int minZ = Math.min(this.getPosZ(), pos2.getPosZ());
        final int maxX = Math.max(this.getPosX(), pos2.getPosX());
        final int maxY = Math.max(this.getPosY(), pos2.getPosY());
        final int maxZ = Math.max(this.getPosZ(), pos2.getPosZ());
        final int widthX = maxX - minX + 1;
        final int widthY = maxY - minY + 1;
        final int widthZ = maxZ - minZ + 1;
        return widthX * widthY * widthZ;
    }
    
    public Vector toVector() {
        return new Vector(this.posX, this.posY, this.posZ);
    }
    
    public WorldLocation toWorldLocation() {
        return new WorldLocation(this.worldName, this.posX, this.posY, this.posZ);
    }
    
    public BlockLocation add(final int x, final int y, final int z) {
        return new BlockLocation(this.worldName, this.posX + x, this.posY + y, this.posZ + z);
    }
}
