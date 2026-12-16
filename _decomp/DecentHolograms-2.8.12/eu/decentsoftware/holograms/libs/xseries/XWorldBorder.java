// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.libs.xseries;

import org.bukkit.event.EventPriority;
import org.bukkit.event.player.PlayerChangedWorldEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.event.Listener;
import java.util.function.Function;
import java.util.HashMap;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles;
import java.util.Iterator;
import javax.annotation.Nonnull;
import org.bukkit.util.Vector;
import org.bukkit.Location;
import org.bukkit.Bukkit;
import java.util.Objects;
import javax.annotation.Nullable;
import org.bukkit.WorldBorder;
import org.bukkit.entity.Player;
import java.util.EnumSet;
import java.util.Set;
import org.bukkit.World;
import java.time.Duration;
import java.util.UUID;
import java.util.Map;
import java.lang.invoke.MethodHandle;

public class XWorldBorder implements Cloneable
{
    private static final MethodHandle WORLD_HANDLE;
    private static final MethodHandle WORLDBORDER;
    private static final MethodHandle WORLDBORDER_WORLD;
    private static final MethodHandle CENTER;
    private static final MethodHandle WARNING_DISTANCE;
    private static final MethodHandle WARNING_TIME;
    private static final MethodHandle SIZE;
    private static final MethodHandle TRANSITION;
    private static final MethodHandle PACKET_WARNING_DISTANCE;
    private static final MethodHandle PACKET_WARNING_DELAY;
    private static final MethodHandle PACKET_LERP_SIZE;
    private static final MethodHandle PACKET_INIT;
    private static final MethodHandle PACKET_CENTER;
    private static final MethodHandle PACKET_SIZE;
    private static final Object INITIALIZE;
    public static final double MAX_SIZE = 5.9999968E7;
    public static final double MAX_CENTER_COORDINATE = 2.9999984E7;
    private static final boolean SUPPORTS_SEPARATE_PACKETS;
    private static final Map<UUID, XWorldBorder> WORLD_BORDERS;
    private Object handle;
    public int absoluteMaxSize;
    private double damagePerBlock;
    private double damageSafeZone;
    private double size;
    private double sizeLerpTarget;
    private BorderBounds borderBounds;
    private Duration warningTime;
    private Duration sizeLerpTime;
    private int warningBlocks;
    private World world;
    private double centerX;
    private double centerZ;
    private final Set<Component> updateRequired;
    private UUID player;
    private boolean init;
    
    private XWorldBorder() {
        this.absoluteMaxSize = 29999984;
        this.damagePerBlock = 0.2;
        this.damageSafeZone = 5.0;
        this.size = 100.0;
        this.sizeLerpTarget = 0.0;
        this.warningTime = Duration.ofSeconds(15L);
        this.sizeLerpTime = Duration.ZERO;
        this.warningBlocks = 5;
        this.updateRequired = EnumSet.noneOf(Component.class);
        this.init = true;
    }
    
    public static XWorldBorder getOrCreate(final Player player) {
        final XWorldBorder wb = get(player);
        if (wb != null) {
            return wb;
        }
        return of(player.getLocation()).setPlayer(player);
    }
    
    public static XWorldBorder get(final Player player) {
        return XWorldBorder.WORLD_BORDERS.get(player.getUniqueId());
    }
    
    public XWorldBorder clone() {
        final XWorldBorder wb = new XWorldBorder();
        wb.world = this.world;
        wb.centerX = this.centerX;
        wb.centerZ = this.centerZ;
        wb.size = this.size;
        wb.sizeLerpTime = this.sizeLerpTime;
        wb.damagePerBlock = this.damagePerBlock;
        wb.damageSafeZone = this.damageSafeZone;
        wb.warningTime = this.warningTime;
        wb.warningBlocks = this.warningBlocks;
        wb.handle = wb.createHandle();
        wb.player = this.player;
        return wb;
    }
    
    public static XWorldBorder from(final WorldBorder bukkitWb) {
        final XWorldBorder wb = new XWorldBorder();
        wb.world = bukkitWb.getWorld();
        wb.centerX = bukkitWb.getCenter().getX();
        wb.centerZ = bukkitWb.getCenter().getZ();
        wb.size = bukkitWb.getSize();
        wb.sizeLerpTime = Duration.ZERO;
        wb.damagePerBlock = bukkitWb.getDamageAmount();
        wb.damageSafeZone = bukkitWb.getDamageBuffer();
        wb.warningTime = Duration.ofSeconds(bukkitWb.getWarningTime());
        wb.warningBlocks = bukkitWb.getWarningDistance();
        wb.handle = wb.createHandle();
        return wb;
    }
    
    @Nullable
    public UUID getPlayerId() {
        return this.player;
    }
    
    @Nullable
    public Player getPlayer() {
        return Bukkit.getPlayer((UUID)Objects.requireNonNull(this.player, "No player provided"));
    }
    
    public static XWorldBorder of(final Location center) {
        final XWorldBorder wb = new XWorldBorder();
        wb.world = Objects.requireNonNull(center.getWorld());
        wb.centerX = center.getX();
        wb.centerZ = center.getZ();
        wb.handle = wb.createHandle();
        wb.update(Component.CENTER);
        return wb;
    }
    
    public XWorldBorder setDamageAmount(final double damage) {
        this.damagePerBlock = damage;
        return this;
    }
    
    public double getDamageAmount() {
        return this.damagePerBlock;
    }
    
    public XWorldBorder setDamageBuffer(final double blocks) {
        this.damageSafeZone = blocks;
        return this;
    }
    
    public double getDamageBuffer() {
        return this.damageSafeZone;
    }
    
    public XWorldBorder setWarningTime(final Duration time) {
        if (this.warningTime == time) {
            return this;
        }
        this.warningTime = time;
        this.update(Component.WARNING_DELAY);
        return this;
    }
    
    public Duration getWarningTime() {
        return this.warningTime;
    }
    
    public XWorldBorder setWarningDistance(final int blocks) {
        if (this.warningBlocks == blocks) {
            return this;
        }
        this.warningBlocks = blocks;
        this.update(Component.WARNING_DISTANCE);
        return this;
    }
    
    public double getSizeLerpTarget() {
        return this.sizeLerpTarget;
    }
    
    public XWorldBorder setSizeLerpTarget(final double sizeLerpTarget) {
        if (this.sizeLerpTarget == sizeLerpTarget) {
            return this;
        }
        this.sizeLerpTarget = sizeLerpTarget;
        this.update(Component.SIZE_LERP);
        return this;
    }
    
    public int getWarningDistance() {
        return this.warningBlocks;
    }
    
    public XWorldBorder setCenter(final double x, final double z) {
        if (this.centerX == x && this.centerZ == z) {
            return this;
        }
        this.centerX = x;
        this.centerZ = z;
        this.updateBorderBounds();
        this.update(Component.CENTER);
        return this;
    }
    
    public Vector getCenter() {
        return new Vector(this.centerX, 0.0, this.centerZ);
    }
    
    public XWorldBorder setSize(final double newSize, @Nonnull final Duration duration) {
        if (this.size == newSize && this.sizeLerpTime == duration) {
            return this;
        }
        this.size = newSize;
        this.sizeLerpTime = duration;
        this.updateBorderBounds();
        this.update(Component.SIZE);
        if (Duration.ZERO != duration) {
            this.update(Component.SIZE_LERP);
        }
        return this;
    }
    
    private void updateBorderBounds() {
        if (this.size <= 0.0) {
            this.borderBounds = null;
        }
        else {
            this.borderBounds = new BorderBounds();
        }
    }
    
    private void update(final Component comp) {
        if (XWorldBorder.SUPPORTS_SEPARATE_PACKETS) {
            this.updateRequired.add(comp);
        }
    }
    
    public boolean isWithinBorder(final Vector location) {
        return this.borderBounds != null && location.getX() + 1.0 > this.borderBounds.minX && location.getX() < this.borderBounds.maxX && location.getZ() + 1.0 > this.borderBounds.minZ && location.getZ() < this.borderBounds.maxZ;
    }
    
    public double getDistanceToBorder(final Vector location) {
        if (this.borderBounds == null) {
            return this.getCenter().distanceSquared(location);
        }
        final double x = location.getX();
        final double z = location.getZ();
        final double d2 = z - this.borderBounds.minZ;
        final double d3 = this.borderBounds.maxZ - z;
        final double d4 = x - this.borderBounds.minX;
        final double d5 = this.borderBounds.maxX - x;
        double d6 = Math.min(d4, d5);
        d6 = Math.min(d6, d2);
        return Math.min(d6, d3);
    }
    
    public void remove() {
        XWorldBorder.WORLD_BORDERS.remove(this.player);
        final Player player = this.getPlayer();
        if (player == null) {
            return;
        }
        final WorldBorder wb = player.getWorld().getWorldBorder();
        from(wb).setPlayer(player).send(true);
    }
    
    public static void remove(final Player player) {
        final XWorldBorder wb = get(player);
        if (wb == null) {
            return;
        }
        wb.remove();
    }
    
    public XWorldBorder setPlayer(final Player player) {
        if (player.getUniqueId().equals(this.player)) {
            return this;
        }
        XWorldBorder.WORLD_BORDERS.remove(this.player, this);
        XWorldBorder.WORLD_BORDERS.put(player.getUniqueId(), this);
        this.player = player.getUniqueId();
        this.init = true;
        return this;
    }
    
    public XWorldBorder send() {
        return this.send(false);
    }
    
    public XWorldBorder send(final boolean forceInit) {
        final Player player = this.getPlayer();
        if (player == null) {
            return this;
        }
        final boolean init = forceInit || this.init;
        this.init = false;
        try {
            if (XWorldBorder.SUPPORTS_SEPARATE_PACKETS && !init) {
                final Object[] packets = new Object[this.updateRequired.size()];
                int i = 0;
                for (final Component component : this.updateRequired) {
                    component.setHandle(this);
                    packets[i++] = component.createPacket(this);
                }
                ReflectionUtils.sendPacketSync(player, packets);
            }
            else {
                for (final Component component2 : this.updateRequired) {
                    component2.setHandle(this);
                }
                final Object packet = ReflectionUtils.supports(17) ? XWorldBorder.PACKET_INIT.invoke(this.handle) : XWorldBorder.PACKET_INIT.invoke(this.handle, XWorldBorder.INITIALIZE);
                ReflectionUtils.sendPacketSync(player, packet);
            }
        }
        catch (final Throwable throwable) {
            throwable.printStackTrace();
        }
        finally {
            this.updateRequired.clear();
        }
        return this;
    }
    
    private Object createHandle() {
        Objects.requireNonNull(this.world, "No world specified");
        try {
            final Object worldBorder = XWorldBorder.WORLDBORDER.invoke();
            final Object world = XWorldBorder.WORLD_HANDLE.invoke(this.world);
            XWorldBorder.WORLDBORDER_WORLD.invoke(worldBorder, world);
            return worldBorder;
        }
        catch (final Throwable throwable) {
            throwable.printStackTrace();
            return null;
        }
    }
    
    static {
        WORLD_BORDERS = new HashMap<UUID, XWorldBorder>();
        final MethodHandles.Lookup lookup = MethodHandles.lookup();
        Object initialize = null;
        MethodHandle world = null;
        MethodHandle worldborder = null;
        MethodHandle worldborderWorld = null;
        MethodHandle center = null;
        MethodHandle distance = null;
        MethodHandle warnTime = null;
        MethodHandle size = null;
        MethodHandle transition = null;
        MethodHandle packetInit = null;
        MethodHandle packetWarnDist = null;
        MethodHandle packetWarnDelay = null;
        MethodHandle packetLerpSize = null;
        MethodHandle packetCenter = null;
        MethodHandle packetSize = null;
        final Class<?> wb = ReflectionUtils.getNMSClass("world.level.border", "WorldBorder");
        final Class<?> worldServer = ReflectionUtils.getNMSClass("server.level", "WorldServer");
        final Class<?> craftWorld = ReflectionUtils.getCraftClass("CraftWorld");
        try {
            if (!ReflectionUtils.supports(17)) {
                Class<?> wbType;
                try {
                    wbType = Class.forName("EnumWorldBorderAction");
                }
                catch (final ClassNotFoundException e) {
                    wbType = ReflectionUtils.getNMSClass("PacketPlayOutWorldBorder$EnumWorldBorderAction");
                }
                packetInit = lookup.findConstructor(ReflectionUtils.getNMSClass("PacketPlayOutWorldBorder"), MethodType.methodType(Void.TYPE, wb, wbType));
                for (final Object type : wbType.getEnumConstants()) {
                    if (type.toString().equals("INITIALIZE")) {
                        initialize = type;
                        break;
                    }
                }
            }
            world = lookup.findVirtual(craftWorld, "getHandle", MethodType.methodType(ReflectionUtils.getNMSClass("server.level", "WorldServer")));
            worldborder = lookup.findConstructor(wb, MethodType.methodType(Void.TYPE));
            worldborderWorld = lookup.findSetter(wb, "world", worldServer);
            center = lookup.findVirtual(wb, ReflectionUtils.v(18, "c").orElse("setCenter"), MethodType.methodType(Void.TYPE, Double.TYPE, Double.TYPE));
            warnTime = lookup.findVirtual(wb, ReflectionUtils.v(18, "b").orElse("setWarningTime"), MethodType.methodType(Void.TYPE, Integer.TYPE));
            distance = lookup.findVirtual(wb, ReflectionUtils.v(20, "c").v(18, "b").orElse("setWarningDistance"), MethodType.methodType(Void.TYPE, Integer.TYPE));
            size = lookup.findVirtual(wb, ReflectionUtils.v(18, "a").orElse("setSize"), MethodType.methodType(Void.TYPE, Double.TYPE));
            transition = lookup.findVirtual(wb, ReflectionUtils.v(18, "a").orElse("transitionSizeBetween"), MethodType.methodType(Void.TYPE, Double.TYPE, Double.TYPE, Long.TYPE));
        }
        catch (final Exception ex) {
            ex.printStackTrace();
        }
        boolean supportsSeperatePackets;
        try {
            final Function<String, MethodHandle> getPacket = (Function<String, MethodHandle>)(packet -> {
                try {
                    return lookup.findConstructor(ReflectionUtils.getNMSClass("network.protocol.game", packet), MethodType.methodType(Void.TYPE, wb));
                }
                catch (final NoSuchMethodException | IllegalAccessException e2) {
                    throw new RuntimeException(e2);
                }
            });
            packetWarnDist = getPacket.apply("ClientboundSetBorderWarningDistancePacket");
            packetWarnDelay = getPacket.apply("ClientboundSetBorderWarningDelayPacket");
            packetLerpSize = getPacket.apply("ClientboundSetBorderLerpSizePacket");
            packetInit = getPacket.apply("ClientboundInitializeBorderPacket");
            packetCenter = getPacket.apply("ClientboundSetBorderCenterPacket");
            packetSize = getPacket.apply("ClientboundSetBorderSizePacket");
            supportsSeperatePackets = true;
        }
        catch (final Throwable ignored) {
            supportsSeperatePackets = false;
        }
        WORLD_HANDLE = world;
        PACKET_INIT = packetInit;
        PACKET_SIZE = packetSize;
        PACKET_CENTER = packetCenter;
        PACKET_LERP_SIZE = packetLerpSize;
        PACKET_WARNING_DELAY = packetWarnDelay;
        PACKET_WARNING_DISTANCE = packetWarnDist;
        SUPPORTS_SEPARATE_PACKETS = supportsSeperatePackets;
        WORLDBORDER = worldborder;
        WORLDBORDER_WORLD = worldborderWorld;
        CENTER = center;
        SIZE = size;
        WARNING_TIME = warnTime;
        WARNING_DISTANCE = distance;
        TRANSITION = transition;
        INITIALIZE = initialize;
    }
    
    public static final class Events implements Listener
    {
        @EventHandler
        public void onJoin(final PlayerMoveEvent event) {
            final XWorldBorder wb = XWorldBorder.get(event.getPlayer());
            if (wb == null) {
                return;
            }
            final Player p = event.getPlayer();
            final Vector loc = p.getLocation().toVector();
            if (wb.isWithinBorder(loc)) {
                return;
            }
            final double distance = wb.getDistanceToBorder(loc);
            if (distance < wb.damageSafeZone) {
                return;
            }
            p.damage(wb.damagePerBlock * distance);
        }
        
        @EventHandler
        public void onJoin(final PlayerJoinEvent event) {
            final XWorldBorder wb = XWorldBorder.get(event.getPlayer());
            if (wb == null) {
                return;
            }
            wb.send(true);
        }
        
        @EventHandler(ignoreCancelled = true, priority = EventPriority.MONITOR)
        public void onWorldChange(final PlayerChangedWorldEvent event) {
            final XWorldBorder wb = XWorldBorder.get(event.getPlayer());
            if (wb == null) {
                return;
            }
            wb.send(true);
        }
    }
    
    private final class BorderBounds
    {
        public final double minX;
        public final double minZ;
        public final double maxX;
        public final double maxZ;
        
        private double clamp(final double var0, final double var2, final double var4) {
            return (var0 < var2) ? var2 : Math.min(var0, var4);
        }
        
        public BorderBounds() {
            this.minX = this.clamp(XWorldBorder.this.centerX - XWorldBorder.this.size / 2.0, -XWorldBorder.this.absoluteMaxSize, XWorldBorder.this.absoluteMaxSize);
            this.minZ = this.clamp(XWorldBorder.this.centerZ - XWorldBorder.this.size / 2.0, -XWorldBorder.this.absoluteMaxSize, XWorldBorder.this.absoluteMaxSize);
            this.maxX = this.clamp(XWorldBorder.this.centerX + XWorldBorder.this.size / 2.0, -XWorldBorder.this.absoluteMaxSize, XWorldBorder.this.absoluteMaxSize);
            this.maxZ = this.clamp(XWorldBorder.this.centerZ + XWorldBorder.this.size / 2.0, -XWorldBorder.this.absoluteMaxSize, XWorldBorder.this.absoluteMaxSize);
        }
    }
    
    private enum Component
    {
        SIZE {
            @Override
            protected void setHandle(final XWorldBorder wb) throws Throwable {
                XWorldBorder.SIZE.invoke(wb.handle, wb.size);
            }
            
            @Override
            protected Object createPacket(final XWorldBorder wb) throws Throwable {
                return XWorldBorder.PACKET_SIZE.invoke(wb.handle);
            }
        }, 
        SIZE_LERP {
            @Override
            protected void setHandle(final XWorldBorder wb) throws Throwable {
                XWorldBorder.TRANSITION.invoke(wb.handle, wb.sizeLerpTarget, wb.size, wb.sizeLerpTime.toMillis());
            }
            
            @Override
            protected Object createPacket(final XWorldBorder wb) throws Throwable {
                return XWorldBorder.PACKET_LERP_SIZE.invoke(wb.handle);
            }
        }, 
        WARNING_DISTANCE {
            @Override
            protected void setHandle(final XWorldBorder wb) throws Throwable {
                XWorldBorder.WARNING_DISTANCE.invoke(wb.handle, wb.warningBlocks);
            }
            
            @Override
            protected Object createPacket(final XWorldBorder wb) throws Throwable {
                return XWorldBorder.PACKET_WARNING_DISTANCE.invoke(wb.handle);
            }
        }, 
        WARNING_DELAY {
            @Override
            protected void setHandle(final XWorldBorder wb) throws Throwable {
                XWorldBorder.WARNING_TIME.invoke(wb.handle, wb.warningBlocks);
            }
            
            @Override
            protected Object createPacket(final XWorldBorder wb) throws Throwable {
                return XWorldBorder.PACKET_WARNING_DELAY.invoke(wb.handle);
            }
        }, 
        CENTER {
            @Override
            protected void setHandle(final XWorldBorder wb) throws Throwable {
                XWorldBorder.CENTER.invoke(wb.handle, wb.centerX, wb.centerZ);
            }
            
            @Override
            protected Object createPacket(final XWorldBorder wb) throws Throwable {
                return XWorldBorder.PACKET_CENTER.invoke(wb.handle);
            }
        };
        
        protected abstract void setHandle(final XWorldBorder p0) throws Throwable;
        
        protected abstract Object createPacket(final XWorldBorder p0) throws Throwable;
    }
}
