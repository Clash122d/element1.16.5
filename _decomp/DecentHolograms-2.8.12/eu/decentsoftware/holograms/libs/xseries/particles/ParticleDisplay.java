// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.libs.xseries.particles;

import org.bukkit.World;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import org.bukkit.util.NumberConversions;
import java.util.concurrent.Callable;
import org.bukkit.entity.Entity;
import java.util.Optional;
import org.bukkit.material.MaterialData;
import org.bukkit.block.data.BlockData;
import java.util.StringJoiner;
import java.util.Arrays;
import java.util.Iterator;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Material;
import java.util.Locale;
import org.bukkit.configuration.ConfigurationSection;
import java.util.Objects;
import org.bukkit.Particle;
import java.awt.Color;
import java.util.Map;
import java.util.Collections;
import java.util.WeakHashMap;
import java.util.Collection;
import java.util.ArrayList;
import org.bukkit.entity.Player;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Consumer;
import java.util.List;
import org.bukkit.util.Vector;
import javax.annotation.Nullable;
import org.bukkit.Location;
import javax.annotation.Nonnull;

public class ParticleDisplay implements Cloneable
{
    private static final boolean ISFLAT;
    private static final boolean SUPPORTS_DUST_TRANSITION;
    @Nonnull
    private static final XParticle DEFAULT_PARTICLE;
    public int count;
    public double extra;
    public boolean force;
    @Nonnull
    private XParticle particle;
    @Nullable
    private Location location;
    @Nullable
    private Location lastLocation;
    @Nullable
    private Vector offset;
    @Nonnull
    private Vector direction;
    @Nonnull
    public List<List<Rotation>> rotations;
    @Nullable
    private List<Quaternion> cachedFinalRotationQuaternions;
    @Nullable
    private Object data;
    @Nullable
    private Consumer<CalculationContext> preCalculation;
    @Nullable
    private Consumer<CalculationContext> postCalculation;
    @Nullable
    private Function<Double, Double> onAdvance;
    @Nullable
    private Set<Player> players;
    
    public ParticleDisplay() {
        this.count = 1;
        this.particle = ParticleDisplay.DEFAULT_PARTICLE;
        this.offset = new Vector();
        this.direction = new Vector(0, 1, 0);
        this.rotations = new ArrayList<List<Rotation>>();
    }
    
    @Nonnull
    @Deprecated
    public static ParticleDisplay colored(@Nullable final Location location, final int r, final int g, final int b, final float size) {
        return of(XParticle.DUST).withLocation(location).withColor((float)r, (float)g, (float)b, size);
    }
    
    @Nullable
    public Set<Player> getPlayers() {
        return this.players;
    }
    
    public ParticleDisplay onlyVisibleTo(final Collection<Player> players) {
        if (players.isEmpty()) {
            return this;
        }
        if (this.players == null) {
            this.players = Collections.newSetFromMap(new WeakHashMap<Player, Boolean>());
        }
        this.players.addAll(players);
        return this;
    }
    
    public ParticleDisplay onlyVisibleTo(final Player... players) {
        if (players.length == 0) {
            return this;
        }
        if (this.players == null) {
            this.players = Collections.newSetFromMap(new WeakHashMap<Player, Boolean>());
        }
        Collections.addAll(this.players, players);
        return this;
    }
    
    @Nonnull
    @Deprecated
    public static ParticleDisplay colored(final Location location, @Nonnull final Color color, final float size) {
        return colored(location, color.getRed(), color.getGreen(), color.getBlue(), size);
    }
    
    @Nonnull
    @Deprecated
    public static ParticleDisplay simple(@Nullable final Location location, @Nonnull final Particle particle) {
        Objects.requireNonNull(particle, "Cannot build ParticleDisplay with null particle");
        final ParticleDisplay display = new ParticleDisplay();
        display.particle = XParticle.of(particle);
        display.location = location;
        return display;
    }
    
    @Nonnull
    @Deprecated
    public static ParticleDisplay of(@Nonnull final Particle particle) {
        return of(XParticle.of(particle));
    }
    
    @Nonnull
    public static ParticleDisplay of(@Nonnull final XParticle particle) {
        final ParticleDisplay display = new ParticleDisplay();
        display.particle = particle;
        return display;
    }
    
    @Nullable
    @Deprecated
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
        final XParticle particle = (particleName == null) ? null : XParticle.of(particleName);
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
        final ConfigurationSection rotations = config.getConfigurationSection("rotations");
        if (rotations != null) {
            for (final String rotationGroupName : rotations.getKeys(false)) {
                final ConfigurationSection rotationGroup = rotations.getConfigurationSection(rotationGroupName);
                final List<Rotation> grouped = new ArrayList<Rotation>();
                for (final String rotationName : rotationGroup.getKeys(false)) {
                    final ConfigurationSection rotation = rotationGroup.getConfigurationSection(rotationName);
                    final double angle = rotation.getDouble("angle");
                    final String axisStr = rotation.getString("vector").toUpperCase(Locale.ENGLISH).replace(" ", "");
                    Vector axis;
                    if (axisStr.length() == 1) {
                        axis = Axis.valueOf(axisStr).vector;
                    }
                    else {
                        final String[] split = axisStr.split(",");
                        axis = new Vector(Math.toRadians(Double.parseDouble(split[0])), Math.toRadians(Double.parseDouble(split[1])), Math.toRadians(Double.parseDouble(split[2])));
                    }
                    grouped.add(Rotation.of(angle, axis));
                }
                display.rotations.add(grouped);
            }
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
    
    public static void serialize(final ParticleDisplay display, final ConfigurationSection section) {
        section.set("particle", (Object)display.particle.name());
        if (display.count != 1) {
            section.set("count", (Object)display.count);
        }
        if (display.extra != 0.0) {
            section.set("extra", (Object)display.extra);
        }
        if (display.force) {
            section.set("force", (Object)true);
        }
        if (display.offset != null) {
            final Vector offset = display.offset;
            section.set("offset", (Object)(offset.getX() + ", " + offset.getY() + ", " + offset.getZ()));
        }
        if (!display.rotations.isEmpty()) {
            final ConfigurationSection rotations = section.createSection("rotations");
            int index = 1;
            for (final List<Rotation> rotationGroup : display.rotations) {
                final ConfigurationSection rotationGroupSection = rotations.createSection("group-" + index++);
                int groupIndex = 1;
                for (final Rotation rotation : rotationGroup) {
                    final ConfigurationSection rotationSection = rotationGroupSection.createSection(String.valueOf(groupIndex++));
                    rotationSection.set("angle", (Object)rotation.angle);
                    final Vector axis = rotation.axis;
                    final Optional<Axis> mainAxis = Arrays.stream(Axis.values()).filter(x -> x.vector.equals((Object)axis)).findFirst();
                    if (mainAxis.isPresent()) {
                        rotationSection.set("axis", (Object)mainAxis.get().name());
                    }
                    else {
                        rotationSection.set("axis", (Object)(axis.getX() + ", " + axis.getY() + ", " + axis.getZ()));
                    }
                }
            }
        }
        if (display.data instanceof float[]) {
            float size = 1.0f;
            final float[] datas = (float[])display.data;
            final StringJoiner colorJoiner = new StringJoiner(", ");
            if (datas.length >= 3) {
                if (datas.length > 3) {
                    size = datas[3];
                }
                final Color color1 = new Color(datas[0], datas[1], datas[2]);
                colorJoiner.add(Integer.toString(color1.getRed()));
                colorJoiner.add(Integer.toString(color1.getGreen()));
                colorJoiner.add(Integer.toString(color1.getBlue()));
            }
            if (datas.length >= 7) {
                final Color color2 = new Color(datas[4], datas[5], datas[6]);
                colorJoiner.add(Integer.toString(color2.getRed()));
                colorJoiner.add(Integer.toString(color2.getGreen()));
                colorJoiner.add(Integer.toString(color2.getBlue()));
            }
            section.set("color", (Object)colorJoiner.toString());
            section.set("size", (Object)size);
        }
        if (ParticleDisplay.ISFLAT && display.data instanceof BlockData) {
            section.set("blockdata", (Object)((BlockData)display.data).getMaterial().name());
        }
        if (display.data instanceof ItemStack) {
            section.set("itemstack", (Object)((ItemStack)display.data).getType().name());
        }
        else if (display.data instanceof MaterialData) {
            section.set("materialdata", (Object)((MaterialData)display.data).getItemType().name());
        }
    }
    
    public static Vector rotateAround(@Nonnull final Vector location, @Nonnull final Axis axis, @Nonnull final Vector rotation) {
        Objects.requireNonNull(axis, "Cannot rotate around null axis");
        Objects.requireNonNull(rotation, "Rotation vector cannot be null");
        switch (axis.ordinal()) {
            case 0: {
                return rotateAround(location, axis, rotation.getX());
            }
            case 1: {
                return rotateAround(location, axis, rotation.getY());
            }
            case 2: {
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
        switch (axis.ordinal()) {
            case 0: {
                final double y = location.getY() * cos - location.getZ() * sin;
                final double z = location.getY() * sin + location.getZ() * cos;
                return location.setY(y).setZ(z);
            }
            case 1: {
                final double x = location.getX() * cos + location.getZ() * sin;
                final double z = location.getX() * -sin + location.getZ() * cos;
                return location.setX(x).setZ(z);
            }
            case 2: {
                final double x = location.getX() * cos - location.getY() * sin;
                final double y2 = location.getX() * sin + location.getY() * cos;
                return location.setX(x).setY(y2);
            }
            default: {
                throw new AssertionError((Object)("Unknown rotation axis: " + axis));
            }
        }
    }
    
    public ParticleDisplay preCalculation(@Nullable final Consumer<CalculationContext> preCalculation) {
        this.preCalculation = preCalculation;
        return this;
    }
    
    public ParticleDisplay postCalculation(@Nullable final Consumer<CalculationContext> postCalculation) {
        this.postCalculation = postCalculation;
        return this;
    }
    
    public ParticleDisplay onAdvance(@Nullable final Function<Double, Double> onAdvance) {
        this.onAdvance = onAdvance;
        return this;
    }
    
    public ParticleDisplay withParticle(@Nonnull final Particle particle) {
        return this.withParticle(XParticle.of(Objects.requireNonNull(particle, "Particle cannot be null")));
    }
    
    public ParticleDisplay withParticle(@Nonnull final XParticle particle) {
        this.particle = Objects.requireNonNull(particle, "Particle cannot be null");
        return this;
    }
    
    @Nonnull
    public Vector getDirection() {
        return this.direction;
    }
    
    public void advanceInDirection(double distance) {
        Objects.requireNonNull(this.direction, "Cannot advance with null direction");
        if (distance == 0.0) {
            return;
        }
        if (this.onAdvance != null) {
            distance = this.onAdvance.apply(distance);
        }
        this.location.add(this.direction.clone().multiply(distance));
    }
    
    public ParticleDisplay withDirection(@Nullable final Vector direction) {
        this.direction = direction.clone().normalize();
        return this;
    }
    
    @Nonnull
    public XParticle getParticle() {
        return this.particle;
    }
    
    public int getCount() {
        return this.count;
    }
    
    public double getExtra() {
        return this.extra;
    }
    
    @Nullable
    public Object getData() {
        return this.data;
    }
    
    @Override
    public String toString() {
        return "ParticleDisplay:[Particle=" + this.particle + ", Count=" + this.count + ", Offset:{" + this.offset.getX() + ", " + this.offset.getY() + ", " + this.offset.getZ() + "}, " + ((this.location != null) ? ("Location:{" + this.location.getWorld().getName() + this.location.getX() + ", " + this.location.getY() + ", " + this.location.getZ() + "}, ") : "") + "Rotation:" + this.rotations + ", Extra=" + this.extra + ", Force=" + this.force + ", Data=" + (Object)((this.data == null) ? "null" : ((this.data instanceof float[]) ? Arrays.toString((float[])this.data) : this.data));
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
    public ParticleDisplay withColor(@Nonnull final Color color) {
        return this.withColor(color, 1.0f);
    }
    
    @Nonnull
    @Deprecated
    public ParticleDisplay withColor(final float red, final float green, final float blue, final float size) {
        this.data = new float[] { red, green, blue, size };
        return this;
    }
    
    @Nonnull
    public ParticleDisplay withTransitionColor(@Nonnull final Color fromColor, final float size, @Nonnull final Color toColor) {
        this.data = new float[] { (float)fromColor.getRed(), (float)fromColor.getGreen(), (float)fromColor.getBlue(), size, (float)toColor.getRed(), (float)toColor.getGreen(), (float)toColor.getBlue() };
        return this;
    }
    
    @Nonnull
    @Deprecated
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
        this.preCalculation = (loc -> {
            try {
                this.location = locationCaller.call();
            }
            catch (final Exception e) {
                throw new RuntimeException(e);
            }
            return;
        });
        return this;
    }
    
    @Nullable
    public Location getLocation() {
        return this.location;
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
        this.rotate(Rotation.of(Math.toRadians(location.getYaw()), Axis.Y), Rotation.of(Math.toRadians(-location.getPitch()), Axis.X));
        this.direction = location.getDirection().clone().normalize();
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
        final ParticleDisplay display = of(this.particle).withDirection(this.direction).withCount(this.count).offset(this.offset.clone()).forceSpawn(this.force).preCalculation(this.preCalculation).postCalculation(this.postCalculation);
        if (this.location != null) {
            display.location = cloneLocation(this.location);
        }
        if (!this.rotations.isEmpty()) {
            display.rotations = new ArrayList<List<Rotation>>(this.rotations);
        }
        display.data = this.data;
        return display;
    }
    
    public static Vector getPrincipalAxesRotation(final Location location) {
        return getPrincipalAxesRotation(location.getPitch(), location.getYaw(), 0.0f);
    }
    
    public static Vector getPrincipalAxesRotation(final float pitch, final float yaw, final float roll) {
        return new Vector(Math.toRadians(pitch + 90.0f), Math.toRadians(-yaw), (double)roll);
    }
    
    public static float[] getYawPitch(final Vector vector) {
        final double _2PI = 6.283185307179586;
        final double x = vector.getX();
        final double z = vector.getZ();
        float yaw;
        float pitch;
        if (x == 0.0 && z == 0.0) {
            yaw = 0.0f;
            pitch = ((vector.getY() > 0.0) ? -90.0f : 90.0f);
        }
        else {
            final double theta = Math.atan2(-x, z);
            yaw = (float)Math.toDegrees((theta + 6.283185307179586) % 6.283185307179586);
            final double x2 = NumberConversions.square(x);
            final double z2 = NumberConversions.square(z);
            final double xz = Math.sqrt(x2 + z2);
            pitch = (float)Math.toDegrees(Math.atan(-vector.getY() / xz));
        }
        return new float[] { yaw, pitch };
    }
    
    @Nonnull
    public List<Quaternion> getRotation(final boolean forceUpdate) {
        if (this.rotations.isEmpty()) {
            return new ArrayList<Quaternion>();
        }
        if (forceUpdate) {
            this.cachedFinalRotationQuaternions = null;
        }
        if (this.cachedFinalRotationQuaternions == null) {
            this.cachedFinalRotationQuaternions = new ArrayList<Quaternion>();
            for (final List<Rotation> rotationGroup : this.rotations) {
                Quaternion groupedQuat = null;
                for (final Rotation rotation : rotationGroup) {
                    final Quaternion q = Quaternion.rotation(rotation.angle, rotation.axis);
                    if (groupedQuat == null) {
                        groupedQuat = q;
                    }
                    else {
                        groupedQuat = groupedQuat.mul(q);
                    }
                }
                this.cachedFinalRotationQuaternions.add(groupedQuat);
            }
        }
        return this.cachedFinalRotationQuaternions;
    }
    
    @Nonnull
    public ParticleDisplay rotate(final double x, final double y, final double z) {
        return this.rotate(Rotation.of(x, Axis.X), Rotation.of(y, Axis.Y), Rotation.of(z, Axis.Z));
    }
    
    public ParticleDisplay rotate(final Rotation... rotations) {
        Objects.requireNonNull(rotations, "Null rotations");
        if (rotations.length != 0) {
            final List<Rotation> finalRots = Arrays.stream(rotations).filter(x -> x.angle != 0.0).collect((Collector<? super Rotation, ?, List<Rotation>>)Collectors.toList());
            if (!finalRots.isEmpty()) {
                this.rotations.add(finalRots);
                if (this.cachedFinalRotationQuaternions != null) {
                    this.cachedFinalRotationQuaternions.clear();
                }
            }
        }
        return this;
    }
    
    public ParticleDisplay rotate(final Rotation rotation) {
        Objects.requireNonNull(rotation, "Null rotation");
        if (rotation.angle != 0.0) {
            this.rotations.add(Collections.singletonList(rotation));
            if (this.cachedFinalRotationQuaternions != null) {
                this.cachedFinalRotationQuaternions.clear();
            }
        }
        return this;
    }
    
    @Nullable
    public Location getLastLocation() {
        return (this.lastLocation == null) ? this.getLocation() : this.lastLocation;
    }
    
    @Nullable
    public Location finalizeLocation(@Nullable Vector local) {
        final CalculationContext preContext = new CalculationContext(this.location, local);
        if (this.preCalculation != null) {
            this.preCalculation.accept(preContext);
        }
        if (!preContext.shouldSpawn) {
            return null;
        }
        local = preContext.local;
        Location location = preContext.location;
        if (local != null && !this.rotations.isEmpty()) {
            final List<Quaternion> rotations = this.getRotation(false);
            for (final Quaternion grouped : rotations) {
                local = Quaternion.rotate(local, grouped);
            }
        }
        if (location == null) {
            throw new IllegalStateException("Attempting to spawn particle when no location is set");
        }
        location = cloneLocation(location);
        if (local != null) {
            location.add(local);
        }
        final CalculationContext postContext = new CalculationContext(location, local);
        if (this.postCalculation != null) {
            this.postCalculation.accept(postContext);
        }
        if (!postContext.shouldSpawn) {
            return null;
        }
        return location;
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
    
    @Nonnull
    public ParticleDisplay directional() {
        this.count = 0;
        return this;
    }
    
    public boolean isDirectional() {
        return this.count == 0;
    }
    
    @Nullable
    public Location spawn() {
        return this.spawn(this.finalizeLocation(null));
    }
    
    @Nullable
    public Location spawn(@Nullable final Vector local) {
        return this.spawn(this.finalizeLocation(local));
    }
    
    @Nullable
    public Location spawn(final double x, final double y, final double z) {
        return this.spawn(this.finalizeLocation(new Vector(x, y, z)));
    }
    
    @Nullable
    public Location spawn(final Location loc) {
        if (loc == null) {
            return null;
        }
        final Particle particle = this.particle.get();
        final World world = loc.getWorld();
        final double offsetx = this.offset.getX();
        final double offsety = this.offset.getY();
        final double offsetz = this.offset.getZ();
        if (this.data != null && this.data instanceof float[]) {
            final float[] datas = (float[])this.data;
            if (ParticleDisplay.ISFLAT && particle.getDataType() == Particle.DustOptions.class) {
                final Particle.DustOptions dust = new Particle.DustOptions(org.bukkit.Color.fromRGB((int)datas[0], (int)datas[1], (int)datas[2]), datas[3]);
                if (this.players == null) {
                    world.spawnParticle(particle, loc, this.count, offsetx, offsety, offsetz, this.extra, (Object)dust, this.force);
                }
                else {
                    for (final Player player : this.players) {
                        player.spawnParticle(particle, loc, this.count, offsetx, offsety, offsetz, this.extra, (Object)dust);
                    }
                }
            }
            else if (ParticleDisplay.SUPPORTS_DUST_TRANSITION && particle.getDataType() == Particle.DustTransition.class) {
                final Particle.DustTransition dust2 = new Particle.DustTransition(org.bukkit.Color.fromRGB((int)datas[0], (int)datas[1], (int)datas[2]), org.bukkit.Color.fromRGB((int)datas[4], (int)datas[5], (int)datas[6]), datas[3]);
                if (this.players == null) {
                    world.spawnParticle(particle, loc, this.count, offsetx, offsety, offsetz, this.extra, (Object)dust2, this.force);
                }
                else {
                    for (final Player player : this.players) {
                        player.spawnParticle(particle, loc, this.count, offsetx, offsety, offsetz, this.extra, (Object)dust2);
                    }
                }
            }
            else if (this.isDirectional()) {
                final float[] rgb = { datas[0] / 255.0f, datas[1] / 255.0f, datas[2] / 255.0f };
                if (this.players == null) {
                    if (ParticleDisplay.ISFLAT) {
                        world.spawnParticle(particle, loc, this.count, (double)rgb[0], (double)rgb[1], (double)rgb[2], (double)datas[3], (Object)null, this.force);
                    }
                    else {
                        world.spawnParticle(particle, loc, this.count, (double)rgb[0], (double)rgb[1], (double)rgb[2], (double)datas[3], (Object)null);
                    }
                }
                else {
                    for (final Player player : this.players) {
                        player.spawnParticle(particle, loc, this.count, (double)rgb[0], (double)rgb[1], (double)rgb[2], (double)datas[3]);
                    }
                }
            }
            else if (this.players == null) {
                if (ParticleDisplay.ISFLAT) {
                    world.spawnParticle(particle, loc, this.count, offsetx, offsety, offsetz, this.extra, (Object)null, this.force);
                }
                else {
                    world.spawnParticle(particle, loc, this.count, offsetx, offsety, offsetz, this.extra, (Object)null);
                }
            }
            else {
                for (final Player player2 : this.players) {
                    player2.spawnParticle(particle, loc, this.count, offsetx, offsety, offsetz, this.extra);
                }
            }
        }
        else {
            final Object datas2 = particle.getDataType().isInstance(this.data) ? this.data : null;
            if (this.players == null) {
                if (ParticleDisplay.ISFLAT) {
                    world.spawnParticle(particle, loc, this.count, offsetx, offsety, offsetz, this.extra, datas2, this.force);
                }
                else {
                    world.spawnParticle(particle, loc, this.count, offsetx, offsety, offsetz, this.extra, datas2);
                }
            }
            else {
                for (final Player player2 : this.players) {
                    player2.spawnParticle(particle, loc, this.count, offsetx, offsety, offsetz, this.extra, datas2);
                }
            }
        }
        return this.lastLocation = loc;
    }
    
    static {
        ISFLAT = (XParticle.of("FOOTSTEP") == null);
        SUPPORTS_DUST_TRANSITION = XParticle.DUST_COLOR_TRANSITION.isSupported();
        DEFAULT_PARTICLE = XParticle.FLAME;
    }
    
    public final class CalculationContext
    {
        private Location location;
        private Vector local;
        private boolean shouldSpawn;
        
        public CalculationContext(final Location location, final Vector local) {
            this.shouldSpawn = true;
            this.location = location;
            this.local = local;
        }
        
        @Nullable
        public Location getLocation() {
            return this.location;
        }
        
        @Nullable
        public Vector getLocal() {
            return this.local;
        }
        
        public void setLocal(final Vector local) {
            this.local = local;
        }
        
        public void setLocation(final Location location) {
            this.location = location;
        }
        
        public void dontSpawn() {
            this.shouldSpawn = false;
        }
        
        public ParticleDisplay getDisplay() {
            return ParticleDisplay.this;
        }
    }
    
    public enum Axis
    {
        X(new Vector(1, 0, 0)), 
        Y(new Vector(0, 1, 0)), 
        Z(new Vector(0, 0, 1));
        
        private final Vector vector;
        
        private Axis(final Vector vector) {
            this.vector = vector;
        }
        
        public Vector getVector() {
            return this.vector;
        }
    }
    
    public static class Rotation implements Cloneable
    {
        public double angle;
        public Vector axis;
        
        public Rotation(final double angle, final Vector axis) {
            this.angle = angle;
            this.axis = axis;
        }
        
        public Object clone() {
            return new Rotation(this.angle, this.axis.clone());
        }
        
        public static Rotation of(final double angle, final Vector axis) {
            return new Rotation(angle, axis);
        }
        
        public static Rotation of(final double angle, final Axis axis) {
            return new Rotation(angle, axis.vector);
        }
    }
    
    public static class Quaternion implements Cloneable
    {
        public final double w;
        public final double x;
        public final double y;
        public final double z;
        
        public Quaternion(final double w, final double x, final double y, final double z) {
            this.w = w;
            this.x = x;
            this.y = y;
            this.z = z;
        }
        
        public Quaternion clone() {
            return new Quaternion(this.w, this.x, this.y, this.z);
        }
        
        public static Vector rotate(final Vector vector, final Quaternion rotation) {
            return rotation.mul(from(vector)).mul(rotation.inverse()).toVector();
        }
        
        public static Vector rotate(final Vector vector, final Vector axis, final double deg) {
            return rotate(vector, rotation(deg, axis));
        }
        
        public static Quaternion from(final Vector vector) {
            return new Quaternion(0.0, vector.getX(), vector.getY(), vector.getZ());
        }
        
        public static Quaternion rotation(double degrees, Vector vector) {
            vector = vector.normalize();
            degrees /= 2.0;
            final double sin = Math.sin(degrees);
            return new Quaternion(Math.cos(degrees), vector.getX() * sin, vector.getY() * sin, vector.getZ() * sin);
        }
        
        public String getInverseString() {
            final double rads = Math.acos(this.w);
            final double deg = Math.toDegrees(rads) * 2.0;
            final double sin = Math.sin(rads);
            final Vector axis = new Vector(this.x / sin, this.y / sin, this.z / sin);
            return deg + ", " + axis.getX() + ", " + axis.getY() + ", " + axis.getZ();
        }
        
        public Vector toVector() {
            return new Vector(this.x, this.y, this.z);
        }
        
        public Quaternion inverse() {
            final double l = this.w * this.w + this.x * this.x + this.y * this.y + this.z * this.z;
            return new Quaternion(this.w / l, -this.x / l, -this.y / l, -this.z / l);
        }
        
        public Quaternion conjugate() {
            return new Quaternion(this.w, -this.x, -this.y, -this.z);
        }
        
        public Quaternion mul(final Quaternion r) {
            final double n0 = r.w * this.w - r.x * this.x - r.y * this.y - r.z * this.z;
            final double n2 = r.w * this.x + r.x * this.w + r.y * this.z - r.z * this.y;
            final double n3 = r.w * this.y - r.x * this.z + r.y * this.w + r.z * this.x;
            final double n4 = r.w * this.z + r.x * this.y - r.y * this.x + r.z * this.w;
            return new Quaternion(n0, n2, n3, n4);
        }
        
        public Vector mul(final Vector point) {
            final double x = this.x * 2.0;
            final double y = this.y * 2.0;
            final double z = this.z * 2.0;
            final double xx = this.x * x;
            final double yy = this.y * y;
            final double zz = this.z * z;
            final double xy = this.x * y;
            final double xz = this.x * z;
            final double yz = this.y * z;
            final double wx = this.w * x;
            final double wy = this.w * y;
            final double wz = this.w * z;
            final double vx = (1.0 - (yy + zz)) * point.getX() + (xy - wz) * point.getY() + (xz + wy) * point.getZ();
            final double vy = (xy + wz) * point.getX() + (1.0 - (xx + zz)) * point.getY() + (yz - wx) * point.getZ();
            final double vz = (xz - wy) * point.getX() + (yz + wx) * point.getY() + (1.0 - (xx + yy)) * point.getZ();
            return new Vector(vx, vy, vz);
        }
    }
}
