// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.util;

import org.bukkit.entity.Player;
import org.bukkit.Material;
import org.bukkit.Location;
import org.bukkit.block.BlockState;
import org.bukkit.block.Block;

public class Information
{
    private static int ID;
    private final int id;
    private String string;
    private int integer;
    private long time;
    private double value;
    private byte data;
    private Block block;
    private BlockState state;
    private Location location;
    private Material type;
    private Player player;
    
    public Information() {
        this.id = Information.ID++;
        if (Information.ID >= Integer.MAX_VALUE) {
            Information.ID = Integer.MIN_VALUE;
        }
    }
    
    public Block getBlock() {
        return this.block;
    }
    
    public void setBlock(final Block block) {
        this.block = block;
    }
    
    public byte getData() {
        return this.data;
    }
    
    public void setData(final byte data) {
        this.data = data;
    }
    
    public double getDouble() {
        return this.value;
    }
    
    public void setDouble(final double value) {
        this.value = value;
    }
    
    public int getID() {
        return this.id;
    }
    
    public int getInteger() {
        return this.integer;
    }
    
    public void setInteger(final int integer) {
        this.integer = integer;
    }
    
    public Location getLocation() {
        return this.location;
    }
    
    public void setLocation(final Location location) {
        this.location = location;
    }
    
    public Player getPlayer() {
        return this.player;
    }
    
    public void setPlayer(final Player player) {
        this.player = player;
    }
    
    public BlockState getState() {
        return this.state;
    }
    
    public void setState(final BlockState state) {
        this.state = state;
    }
    
    public String getString() {
        return this.string;
    }
    
    public void setString(final String string) {
        this.string = string;
    }
    
    public long getTime() {
        return this.time;
    }
    
    public void setTime(final long time) {
        this.time = time;
    }
    
    public Material getType() {
        return this.type;
    }
    
    public void setType(final Material type) {
        this.type = type;
    }
    
    static {
        Information.ID = Integer.MIN_VALUE;
    }
}
