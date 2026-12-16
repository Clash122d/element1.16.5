// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.utils;

import org.bukkit.entity.Vehicle;
import org.bukkit.util.Vector;
import org.bukkit.ChatColor;
import java.text.DecimalFormat;
import org.bukkit.World;
import org.bukkit.Bukkit;
import java.util.Locale;
import org.bukkit.Location;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

@Deprecated
public class LocationManipulation
{
    private static Map<String, Integer> orientationInts;
    
    static {
        (LocationManipulation.orientationInts = new HashMap<String, Integer>()).put("n", 180);
        LocationManipulation.orientationInts.put("ne", 225);
        LocationManipulation.orientationInts.put("e", 270);
        LocationManipulation.orientationInts.put("se", 315);
        LocationManipulation.orientationInts.put("s", 0);
        LocationManipulation.orientationInts.put("sw", 45);
        LocationManipulation.orientationInts.put("w", 90);
        LocationManipulation.orientationInts.put("nw", 135);
        LocationManipulation.orientationInts = Collections.unmodifiableMap((Map<? extends String, ? extends Integer>)LocationManipulation.orientationInts);
    }
    
    private LocationManipulation() {
    }
    
    public static String locationToString(final Location location) {
        if (location == null) {
            return "";
        }
        return String.format(Locale.ENGLISH, "%s:%.2f,%.2f,%.2f:%.2f:%.2f", location.getWorld().getName(), location.getX(), location.getY(), location.getZ(), location.getYaw(), location.getPitch());
    }
    
    public static Location getBlockLocation(final Location l) {
        l.setX((double)l.getBlockX());
        l.setY((double)l.getBlockY());
        l.setZ((double)l.getBlockZ());
        return l;
    }
    
    public static Location stringToLocation(final String locationString) {
        if (locationString == null) {
            return null;
        }
        final String[] split = locationString.split(":");
        if (split.length < 2 || split.length > 4) {
            return null;
        }
        final String[] xyzsplit = split[1].split(",");
        if (xyzsplit.length != 3) {
            return null;
        }
        final World w = Bukkit.getWorld(split[0]);
        if (w == null) {
            return null;
        }
        try {
            float pitch = 0.0f;
            float yaw = 0.0f;
            if (split.length >= 3) {
                yaw = (float)Double.parseDouble(split[2]);
            }
            if (split.length == 4) {
                pitch = (float)Double.parseDouble(split[3]);
            }
            return new Location(w, Double.parseDouble(xyzsplit[0]), Double.parseDouble(xyzsplit[1]), Double.parseDouble(xyzsplit[2]), yaw, pitch);
        }
        catch (final NumberFormatException e) {
            return null;
        }
    }
    
    public static String strCoords(final Location l) {
        String result = "";
        final DecimalFormat df = new DecimalFormat();
        df.setMinimumFractionDigits(0);
        df.setMaximumFractionDigits(2);
        result = String.valueOf(result) + ChatColor.WHITE + "X: " + ChatColor.AQUA + df.format(l.getX()) + " ";
        result = String.valueOf(result) + ChatColor.WHITE + "Y: " + ChatColor.AQUA + df.format(l.getY()) + " ";
        result = String.valueOf(result) + ChatColor.WHITE + "Z: " + ChatColor.AQUA + df.format(l.getZ()) + " ";
        result = String.valueOf(result) + ChatColor.WHITE + "P: " + ChatColor.GOLD + df.format(l.getPitch()) + " ";
        result = String.valueOf(result) + ChatColor.WHITE + "Y: " + ChatColor.GOLD + df.format(l.getYaw()) + " ";
        return result;
    }
    
    public static String strCoordsRaw(final Location l) {
        if (l == null) {
            return "null";
        }
        String result = "";
        final DecimalFormat df = new DecimalFormat();
        df.setMinimumFractionDigits(0);
        df.setMaximumFractionDigits(2);
        result = String.valueOf(result) + "X: " + df.format(l.getX()) + " ";
        result = String.valueOf(result) + "Y: " + df.format(l.getY()) + " ";
        result = String.valueOf(result) + "Z: " + df.format(l.getZ()) + " ";
        result = String.valueOf(result) + "P: " + df.format(l.getPitch()) + " ";
        result = String.valueOf(result) + "Y: " + df.format(l.getYaw()) + " ";
        return result;
    }
    
    public static String getDirection(final Location location) {
        final double r = location.getYaw() % 360.0f + 180.0f;
        String dir;
        if (r < 22.5) {
            dir = "n";
        }
        else if (r < 67.5) {
            dir = "ne";
        }
        else if (r < 112.5) {
            dir = "e";
        }
        else if (r < 157.5) {
            dir = "se";
        }
        else if (r < 202.5) {
            dir = "s";
        }
        else if (r < 247.5) {
            dir = "sw";
        }
        else if (r < 292.5) {
            dir = "w";
        }
        else if (r < 337.5) {
            dir = "nw";
        }
        else {
            dir = "n";
        }
        return dir;
    }
    
    public static float getYaw(final String orientation) {
        if (orientation == null) {
            return 0.0f;
        }
        if (LocationManipulation.orientationInts.containsKey(orientation.toLowerCase())) {
            return LocationManipulation.orientationInts.get(orientation.toLowerCase());
        }
        return 0.0f;
    }
    
    public static float getSpeed(final Vector v) {
        return (float)Math.sqrt(v.getX() * v.getX() + v.getZ() * v.getZ());
    }
    
    public static Vector getTranslatedVector(final Vector v, final String direction) {
        if (direction == null) {
            return v;
        }
        final float speed = getSpeed(v);
        final float halfSpeed = (float)(speed / 2.0);
        if (direction.equalsIgnoreCase("n")) {
            return new Vector(0.0f, 0.0f, -1.0f * speed);
        }
        if (direction.equalsIgnoreCase("ne")) {
            return new Vector(halfSpeed, 0.0f, -1.0f * halfSpeed);
        }
        if (direction.equalsIgnoreCase("e")) {
            return new Vector(speed, 0.0f, 0.0f);
        }
        if (direction.equalsIgnoreCase("se")) {
            return new Vector(halfSpeed, 0.0f, halfSpeed);
        }
        if (direction.equalsIgnoreCase("s")) {
            return new Vector(0.0f, 0.0f, speed);
        }
        if (direction.equalsIgnoreCase("sw")) {
            return new Vector(-1.0f * halfSpeed, 0.0f, halfSpeed);
        }
        if (direction.equalsIgnoreCase("w")) {
            return new Vector(-1.0f * speed, 0.0f, 0.0f);
        }
        if (direction.equalsIgnoreCase("nw")) {
            return new Vector(-1.0f * halfSpeed, 0.0f, -1.0f * halfSpeed);
        }
        return v;
    }
    
    public static Location getNextBlock(final Vehicle v) {
        final Vector vector = v.getVelocity();
        final Location location = v.getLocation();
        final int x = (vector.getX() < 0.0) ? ((vector.getX() == 0.0) ? 0 : -1) : 1;
        final int z = (vector.getZ() < 0.0) ? ((vector.getZ() == 0.0) ? 0 : -1) : 1;
        return location.add((double)x, 0.0, (double)z);
    }
}
