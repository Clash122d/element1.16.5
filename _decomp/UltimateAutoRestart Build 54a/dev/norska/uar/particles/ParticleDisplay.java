// 
// Decompiled by Procyon v0.6.0
// 

package dev.norska.uar.particles;

import org.bukkit.World;
import org.bukkit.entity.Player;
import org.bukkit.entity.Entity;
import org.bukkit.material.MaterialData;
import org.bukkit.block.data.BlockData;
import java.util.Arrays;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Material;
import java.util.Locale;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.configuration.ConfigurationSection;
import java.util.Objects;
import java.awt.Color;
import java.util.function.Predicate;
import org.bukkit.util.Vector;
import java.util.concurrent.Callable;
import javax.annotation.Nullable;
import org.bukkit.Location;
import javax.annotation.Nonnull;
import org.bukkit.Particle;

public class ParticleDisplay implements Cloneable
{
    private static final boolean ISFLAT;
    private static final boolean SUPPORTS_DUST_TRANSITION;
    private static final Axis[] DEFAULT_ROTATION_ORDER;
    private static final Particle DEFAULT_PARTICLE;
    public int count;
    public double extra;
    public boolean force;
    @Nonnull
    private Particle particle;
    @Nullable
    private Location location;
    @Nullable
    private Callable<Location> locationCaller;
    @Nullable
    private Vector rotation;
    @Nullable
    private Vector offset;
    @Nonnull
    private Axis[] rotationOrder;
    @Nullable
    private Object data;
    @Nullable
    private Predicate<Location> onSpawn;
    
    public ParticleDisplay() {
        this.count = 1;
        this.particle = ParticleDisplay.DEFAULT_PARTICLE;
        this.offset = new Vector();
        this.rotationOrder = ParticleDisplay.DEFAULT_ROTATION_ORDER;
    }
    
    @Nonnull
    public static ParticleDisplay colored(@Nullable final Location location, final int r, final int g, final int b, final float size) {
        return simple(location, Particle.REDSTONE).withColor((float)r, (float)g, (float)b, size);
    }
    
    @Nonnull
    public static ParticleDisplay colored(@Nullable final Location location, @Nonnull final Color color, final float size) {
        return colored(location, color.getRed(), color.getGreen(), color.getBlue(), size);
    }
    
    @Nonnull
    public static ParticleDisplay simple(@Nullable final Location location, @Nonnull final Particle particle) {
        Objects.requireNonNull(particle, "Cannot build ParticleDisplay with null particle");
        final ParticleDisplay display = new ParticleDisplay();
        display.particle = particle;
        display.location = location;
        return display;
    }
    
    @Nonnull
    public static ParticleDisplay of(@Nonnull final Particle particle) {
        return simple(null, particle);
    }
    
    @Nonnull
    public static ParticleDisplay display(@Nonnull final Location location, @Nonnull final Particle particle) {
        Objects.requireNonNull(location, "Cannot display particle in null location");
        final ParticleDisplay display = simple(location, particle);
        display.spawn();
        return display;
    }
    
    public static ParticleDisplay fromConfig(@Nonnull final ConfigurationSection config) {
        return edit(new ParticleDisplay(), config);
    }
    
    private static int toInt(final String str) {
        try {
            return Integer.parseInt(str);
        }
        catch (final NumberFormatException nfe) {
            return 0;
        }
    }
    
    private static double toDouble(final String str) {
        try {
            return Double.parseDouble(str);
        }
        catch (final NumberFormatException nfe) {
            return 0.0;
        }
    }
    
    private static List<String> split(@Nonnull final String str, final char separatorChar) {
        final List<String> list = new ArrayList<String>(5);
        boolean match = false;
        boolean lastMatch = false;
        final int len = str.length();
        int start = 0;
        for (int i = 0; i < len; ++i) {
            if (str.charAt(i) == separatorChar) {
                if (match) {
                    list.add(str.substring(start, i));
                    match = false;
                    lastMatch = true;
                }
                start = i + 1;
            }
            else {
                lastMatch = false;
                match = true;
            }
        }
        if (match || lastMatch) {
            list.add(str.substring(start, len));
        }
        return list;
    }
    
    @Nonnull
    public static ParticleDisplay edit(@Nonnull final ParticleDisplay display, @Nonnull final ConfigurationSection config) {
        Objects.requireNonNull(display, "Cannot edit a null particle display");
        Objects.requireNonNull(config, "Cannot parse ParticleDisplay from a null config section");
        final String particleName = config.getString("particle");
        final Particle particle = (particleName == null) ? null : XParticle.getParticle(particleName);
        if (particle != null) {
            display.particle = particle;
        }
        if (config.isSet("count")) {
            display.withCount(config.getInt("count"));
        }
        if (config.isSet("extra")) {
            display.withExtra(config.getDouble("extra"));
        }
        if (config.isSet("force")) {
            display.forceSpawn(config.getBoolean("force"));
        }
        final String offset = config.getString("offset");
        if (offset != null) {
            final List<String> offsets = split(offset.replace(" ", ""), ',');
            if (offsets.size() >= 3) {
                final double offsetx = toDouble(offsets.get(0));
                final double offsety = toDouble(offsets.get(1));
                final double offsetz = toDouble(offsets.get(2));
                display.offset(offsetx, offsety, offsetz);
            }
            else {
                final double masterOffset = toDouble(offsets.get(0));
                display.offset(masterOffset);
            }
        }
        final String rotation = config.getString("rotation");
        if (rotation != null) {
            final List<String> rotations = split(rotation.replace(" ", ""), ',');
            if (rotations.size() >= 3) {
                final double x = Math.toRadians(toDouble(rotations.get(0)));
                final double y = Math.toRadians(toDouble(rotations.get(1)));
                final double z = Math.toRadians(toDouble(rotations.get(2)));
                display.rotation = new Vector(x, y, z);
            }
        }
        String rotationOrder = config.getString("rotation-order");
        if (rotationOrder != null) {
            rotationOrder = rotationOrder.replace(" ", "").toUpperCase(Locale.ENGLISH);
            display.rotationOrder(Axis.valueOf(String.valueOf(rotationOrder.charAt(0))), Axis.valueOf(String.valueOf(rotationOrder.charAt(1))), Axis.valueOf(String.valueOf(rotationOrder.charAt(2))));
        }
        final String color = config.getString("color");
        final String blockdata = config.getString("blockdata");
        final String item = config.getString("itemstack");
        final String materialdata = config.getString("materialdata");
        float size;
        if (config.isSet("size")) {
            size = (float)config.getDouble("size");
            if (display.data instanceof float[]) {
                final float[] datas = (float[])display.data;
                if (datas.length > 3) {
                    datas[3] = size;
                }
            }
        }
        else {
            size = 1.0f;
        }
        if (color != null) {
            final List<String> colors = split(color.replace(" ", ""), ',');
            if (colors.size() <= 3 || colors.size() == 6) {
                Color parsedColor1 = Color.white;
                Color parsedColor2 = null;
                if (colors.size() <= 2) {
                    try {
                        parsedColor1 = Color.decode(colors.get(0));
                        if (colors.size() == 2) {
                            parsedColor2 = Color.decode(colors.get(1));
                        }
                    }
                    catch (final NumberFormatException ex) {}
                }
                else {
                    parsedColor1 = new Color(toInt(colors.get(0)), toInt(colors.get(1)), toInt(colors.get(2)));
                    if (colors.size() == 6) {
                        parsedColor2 = new Color(toInt(colors.get(3)), toInt(colors.get(4)), toInt(colors.get(5)));
                    }
                }
                if (parsedColor2 != null) {
                    display.data = new float[] { (float)parsedColor1.getRed(), (float)parsedColor1.getGreen(), (float)parsedColor1.getBlue(), size, (float)parsedColor2.getRed(), (float)parsedColor2.getGreen(), (float)parsedColor2.getBlue() };
                }
                else {
                    display.data = new float[] { (float)parsedColor1.getRed(), (float)parsedColor1.getGreen(), (float)parsedColor1.getBlue(), size };
                }
            }
        }
        else if (blockdata != null) {
            final Material material = Material.getMaterial(blockdata);
            if (material != null && material.isBlock()) {
                display.data = material.createBlockData();
            }
        }
        else if (item != null) {
            final Material material = Material.getMaterial(item);
            if (material != null && material.isItem()) {
                display.data = new ItemStack(material, 1);
            }
        }
        else if (materialdata != null) {
            final Material material = Material.getMaterial(materialdata);
            if (material != null && material.isBlock()) {
                display.data = material.getData();
            }
        }
        return display;
    }
    
    public static Vector rotateAround(@Nonnull final Vector location, @Nonnull final Axis axis, @Nonnull final Vector rotation) {
        Objects.requireNonNull(axis, "Cannot rotate around null axis");
        Objects.requireNonNull(rotation, "Rotation vector cannot be null");
        switch (axis) {
            case X: {
                return rotateAround(location, axis, rotation.getX());
            }
            case Y: {
                return rotateAround(location, axis, rotation.getY());
            }
            case Z: {
                return rotateAround(location, axis, rotation.getZ());
            }
            default: {
                throw new AssertionError((Object)("Unknown rotation axis: " + axis));
            }
        }
    }
    
    public static Vector rotateAround(@Nonnull final Vector location, final double x, final double y, final double z) {
        rotateAround(location, Axis.X, x);
        rotateAround(location, Axis.Y, y);
        rotateAround(location, Axis.Z, z);
        return location;
    }
    
    public static Vector rotateAround(@Nonnull final Vector location, @Nonnull final Axis axis, final double angle) {
        Objects.requireNonNull(location, "Cannot rotate a null location");
        Objects.requireNonNull(axis, "Cannot rotate around null axis");
        if (angle == 0.0) {
            return location;
        }
        final double cos = Math.cos(angle);
        final double sin = Math.sin(angle);
        switch (axis) {
            case X: {
                final double y = location.getY() * cos - location.getZ() * sin;
                final double z = location.getY() * sin + location.getZ() * cos;
                return location.setY(y).setZ(z);
            }
            case Y: {
                final double x = location.getX() * cos + location.getZ() * sin;
                final double z = location.getX() * -sin + location.getZ() * cos;
                return location.setX(x).setZ(z);
            }
            case Z: {
                final double x = location.getX() * cos - location.getY() * sin;
                final double y2 = location.getX() * sin + location.getY() * cos;
                return location.setX(x).setY(y2);
            }
            default: {
                throw new AssertionError((Object)("Unknown rotation axis: " + axis));
            }
        }
    }
    
    public ParticleDisplay onSpawn(@Nullable final Predicate<Location> onSpawn) {
        this.onSpawn = onSpawn;
        return this;
    }
    
    public void withParticle(@Nonnull final Particle particle) {
        this.particle = Objects.requireNonNull(particle, "Particle cannot be null");
    }
    
    @Nullable
    public Object getData() {
        return this.data;
    }
    
    @Override
    public String toString() {
        final Location location = this.getLocation();
        return "ParticleDisplay:[Particle=" + this.particle + ", Count=" + this.count + ", Offset:{" + this.offset.getX() + ", " + this.offset.getY() + ", " + this.offset.getZ() + "}, " + ((location != null) ? ("Location:{" + location.getWorld().getName() + location.getX() + ", " + location.getY() + ", " + location.getZ() + "} " + '(' + ((this.locationCaller == null) ? "Static" : "Dynamic") + "), ") : "") + ((this.rotation != null) ? ("Rotation:{" + Math.toDegrees(this.rotation.getX()) + ", " + Math.toRadians(this.rotation.getY()) + ", " + Math.toDegrees(this.rotation.getZ()) + "}, ") : "") + ((this.rotationOrder != ParticleDisplay.DEFAULT_ROTATION_ORDER) ? ("RotationOrder:" + Arrays.toString(this.rotationOrder) + ", ") : "") + "Extra=" + this.extra + ", Force=" + this.force + ", Data=" + (Object)((this.data == null) ? "null" : ((this.data instanceof float[]) ? Arrays.toString((float[])this.data) : this.data));
    }
    
    @Nonnull
    public ParticleDisplay withCount(final int count) {
        this.count = count;
        return this;
    }
    
    @Nonnull
    public ParticleDisplay withExtra(final double extra) {
        this.extra = extra;
        return this;
    }
    
    @Nonnull
    public ParticleDisplay forceSpawn(final boolean force) {
        this.force = force;
        return this;
    }
    
    @Nonnull
    public ParticleDisplay withColor(@Nonnull final Color color, final float size) {
        return this.withColor((float)color.getRed(), (float)color.getGreen(), (float)color.getBlue(), size);
    }
    
    @Nonnull
    public ParticleDisplay withColor(final float red, final float green, final float blue, final float size) {
        this.data = new float[] { red, green, blue, size };
        return this;
    }
    
    @Nonnull
    public ParticleDisplay withTransitionColor(@Nonnull final Color color1, final float size, @Nonnull final Color color2) {
        return this.withTransitionColor((float)color1.getRed(), (float)color1.getGreen(), (float)color1.getBlue(), size, (float)color2.getRed(), (float)color2.getGreen(), (float)color2.getBlue());
    }
    
    @Nonnull
    public ParticleDisplay withTransitionColor(final float red1, final float green1, final float blue1, final float size, final float red2, final float green2, final float blue2) {
        this.data = new float[] { red1, green1, blue1, size, red2, green2, blue2 };
        return this;
    }
    
    @Nonnull
    public ParticleDisplay withBlock(@Nonnull final BlockData blockData) {
        this.data = blockData;
        return this;
    }
    
    @Nonnull
    public ParticleDisplay withBlock(@Nonnull final MaterialData materialData) {
        this.data = materialData;
        return this;
    }
    
    @Nonnull
    public ParticleDisplay withItem(@Nonnull final ItemStack item) {
        this.data = item;
        return this;
    }
    
    @Nullable
    public Vector getOffset() {
        return this.offset;
    }
    
    @Nonnull
    public ParticleDisplay withEntity(@Nonnull final Entity entity) {
        Objects.requireNonNull(entity);
        return this.withLocationCaller(entity::getLocation);
    }
    
    @Nonnull
    public ParticleDisplay withLocationCaller(@Nullable final Callable<Location> locationCaller) {
        this.locationCaller = locationCaller;
        return this;
    }
    
    public ParticleDisplay rotationOrder(@Nonnull final Axis first, @Nonnull final Axis second, @Nonnull final Axis third) {
        Objects.requireNonNull(first, "First rotation order axis is null");
        Objects.requireNonNull(second, "Second rotation order axis is null");
        Objects.requireNonNull(third, "Third rotation order axis is null");
        this.rotationOrder = new Axis[] { first, second, third };
        return this;
    }
    
    @Nullable
    public Location getLocation() {
        try {
            return (this.locationCaller == null) ? this.location : this.locationCaller.call();
        }
        catch (final Exception e) {
            e.printStackTrace();
            return this.location;
        }
    }
    
    public ParticleDisplay withLocation(@Nullable final Location location) {
        this.location = location;
        return this;
    }
    
    @Nonnull
    public ParticleDisplay face(@Nonnull final Entity entity) {
        return this.face(Objects.requireNonNull(entity, "Cannot face null entity").getLocation());
    }
    
    @Nonnull
    public ParticleDisplay face(@Nonnull final Location location) {
        Objects.requireNonNull(location, "Cannot face null location");
        this.rotation = new Vector(Math.toRadians(location.getPitch() + 90.0f), Math.toRadians(-location.getYaw()), 0.0);
        return this;
    }
    
    @Nullable
    public Location cloneLocation(final double x, final double y, final double z) {
        return (this.location == null) ? null : cloneLocation(this.location).add(x, y, z);
    }
    
    @Nonnull
    private static Location cloneLocation(@Nonnull final Location location) {
        return new Location(location.getWorld(), location.getX(), location.getY(), location.getZ(), location.getYaw(), location.getPitch());
    }
    
    @Nonnull
    public ParticleDisplay cloneWithLocation(final double x, final double y, final double z) {
        final ParticleDisplay display = this.clone();
        if (this.location == null) {
            return display;
        }
        display.location.add(x, y, z);
        return display;
    }
    
    @Nonnull
    public ParticleDisplay clone() {
        final ParticleDisplay display = of(this.particle).withLocationCaller(this.locationCaller).withCount(this.count).offset(this.offset.clone()).forceSpawn(this.force).onSpawn(this.onSpawn);
        if (this.location != null) {
            display.location = cloneLocation(this.location);
        }
        if (this.rotation != null) {
            display.rotation = this.rotation.clone();
        }
        display.rotationOrder = this.rotationOrder;
        display.data = this.data;
        return display;
    }
    
    @Nonnull
    public ParticleDisplay rotate(@Nonnull final Vector vector) {
        Objects.requireNonNull(vector, "Cannot rotate ParticleDisplay with null vector");
        if (this.rotation == null) {
            this.rotation = vector;
        }
        else {
            this.rotation.add(vector);
        }
        return this;
    }
    
    @Nonnull
    public ParticleDisplay rotate(final double x, final double y, final double z) {
        return this.rotate(new Vector(x, y, z));
    }
    
    @Nonnull
    public Location rotate(@Nonnull final Location location, final double x, final double y, final double z) {
        if (location == null) {
            throw new IllegalStateException("Attempting to spawn particle when no location is set");
        }
        if (this.rotation == null) {
            return cloneLocation(location).add(x, y, z);
        }
        final Vector rotate = new Vector(x, y, z);
        rotateAround(rotate, this.rotationOrder[0], this.rotation);
        rotateAround(rotate, this.rotationOrder[1], this.rotation);
        rotateAround(rotate, this.rotationOrder[2], this.rotation);
        return cloneLocation(location).add(rotate);
    }
    
    @Nonnull
    public ParticleDisplay offset(final double x, final double y, final double z) {
        return this.offset(new Vector(x, y, z));
    }
    
    @Nonnull
    public ParticleDisplay offset(@Nonnull final Vector offset) {
        this.offset = Objects.requireNonNull(offset, "Particle offset cannot be null");
        return this;
    }
    
    @Nonnull
    public ParticleDisplay offset(final double offset) {
        return this.offset(offset, offset, offset);
    }
    
    @Nullable
    public Vector getRotation() {
        return this.rotation;
    }
    
    public void setRotation(@Nullable final Vector rotation) {
        this.rotation = rotation;
    }
    
    @Nonnull
    public ParticleDisplay directional() {
        this.count = 0;
        return this;
    }
    
    public boolean isDirectional() {
        return this.count == 0;
    }
    
    public void spawn() {
        this.spawn(this.getLocation());
    }
    
    @Nonnull
    public Location spawn(@Nonnull final Vector location) {
        Objects.requireNonNull(location, "Cannot add xyz of null vector to ParticleDisplay");
        return this.spawn(location.getX(), location.getY(), location.getZ());
    }
    
    @Nonnull
    public Location spawn(final double x, final double y, final double z) {
        return this.spawn(this.rotate(this.getLocation(), x, y, z));
    }
    
    @Nonnull
    public Location spawn(@Nonnull final Location loc) {
        return this.spawn(loc, (Player[])null);
    }
    
    @Nonnull
    public Location spawn(final Location loc, @Nullable final Player... players) {
        if (loc == null) {
            throw new IllegalStateException("Attempting to spawn particle when no location is set");
        }
        if (this.onSpawn != null && !this.onSpawn.test(loc)) {
            return loc;
        }
        final World world = loc.getWorld();
        final double offsetx = this.offset.getX();
        final double offsety = this.offset.getY();
        final double offsetz = this.offset.getZ();
        if (this.data != null && this.data instanceof float[]) {
            final float[] datas = (float[])this.data;
            if (ParticleDisplay.ISFLAT && this.particle.getDataType() == Particle.DustOptions.class) {
                final Particle.DustOptions dust = new Particle.DustOptions(org.bukkit.Color.fromRGB((int)datas[0], (int)datas[1], (int)datas[2]), datas[3]);
                if (players == null) {
                    world.spawnParticle(this.particle, loc, this.count, offsetx, offsety, offsetz, this.extra, (Object)dust, this.force);
                }
                else {
                    for (final Player player : players) {
                        player.spawnParticle(this.particle, loc, this.count, offsetx, offsety, offsetz, this.extra, (Object)dust);
                    }
                }
            }
            else if (ParticleDisplay.SUPPORTS_DUST_TRANSITION && this.particle.getDataType() == Particle.DustTransition.class) {
                final Particle.DustTransition dust2 = new Particle.DustTransition(org.bukkit.Color.fromRGB((int)datas[0], (int)datas[1], (int)datas[2]), org.bukkit.Color.fromRGB((int)datas[4], (int)datas[5], (int)datas[6]), datas[3]);
                if (players == null) {
                    world.spawnParticle(this.particle, loc, this.count, offsetx, offsety, offsetz, this.extra, (Object)dust2, this.force);
                }
                else {
                    for (final Player player : players) {
                        player.spawnParticle(this.particle, loc, this.count, offsetx, offsety, offsetz, this.extra, (Object)dust2);
                    }
                }
            }
            else if (this.isDirectional()) {
                final float[] rgb = { datas[0] / 255.0f, datas[1] / 255.0f, datas[2] / 255.0f };
                if (players == null) {
                    if (ParticleDisplay.ISFLAT) {
                        world.spawnParticle(this.particle, loc, this.count, (double)rgb[0], (double)rgb[1], (double)rgb[2], (double)datas[3], (Object)null, this.force);
                    }
                    else {
                        world.spawnParticle(this.particle, loc, this.count, (double)rgb[0], (double)rgb[1], (double)rgb[2], (double)datas[3], (Object)null);
                    }
                }
                else {
                    for (final Player player : players) {
                        player.spawnParticle(this.particle, loc, this.count, (double)rgb[0], (double)rgb[1], (double)rgb[2], (double)datas[3]);
                    }
                }
            }
            else if (players == null) {
                if (ParticleDisplay.ISFLAT) {
                    world.spawnParticle(this.particle, loc, this.count, offsetx, offsety, offsetz, this.extra, (Object)null, this.force);
                }
                else {
                    world.spawnParticle(this.particle, loc, this.count, offsetx, offsety, offsetz, this.extra, (Object)null);
                }
            }
            else {
                for (final Player player2 : players) {
                    player2.spawnParticle(this.particle, loc, this.count, offsetx, offsety, offsetz, this.extra);
                }
            }
        }
        else {
            final Object datas2 = this.particle.getDataType().isInstance(this.data) ? this.data : null;
            if (players == null) {
                if (ParticleDisplay.ISFLAT) {
                    world.spawnParticle(this.particle, loc, this.count, offsetx, offsety, offsetz, this.extra, datas2, this.force);
                }
                else {
                    world.spawnParticle(this.particle, loc, this.count, offsetx, offsety, offsetz, this.extra, datas2);
                }
            }
            else {
                for (final Player player2 : players) {
                    player2.spawnParticle(this.particle, loc, this.count, offsetx, offsety, offsetz, this.extra, datas2);
                }
            }
        }
        return loc;
    }
    
    static {
        ISFLAT = (XParticle.getParticle("FOOTSTEP") == null);
        SUPPORTS_DUST_TRANSITION = (XParticle.getParticle("DUST_COLOR_TRANSITION") != null);
        DEFAULT_ROTATION_ORDER = new Axis[] { Axis.X, Axis.Y, Axis.Z };
        DEFAULT_PARTICLE = Particle.CLOUD;
    }
    
    public enum Axis
    {
        X, 
        Y, 
        Z;
    }
}
