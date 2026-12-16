// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.entity.LivingEntity;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.entity.EntityDamageEvent$DamageCause;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.player.PlayerArmorStandManipulateEvent;
import org.spigotmc.event.entity.EntityDismountEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.metadata.MetadataValue;
import org.bukkit.metadata.FixedMetadataValue;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.entity.Slime;
import lonelibs.dev.lone.fastnbt.nms.nbt.NItem;
import org.bukkit.Material;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.event.player.PlayerInteractAtEntityEvent;
import org.bukkit.entity.EntityType;
import dev.lone.itemsadder.Core.OtherPlugins.ProtectionPlugins.ProtectionPlugins;
import org.bukkit.event.block.Action;
import org.bukkit.event.EventHandler;
import java.util.Iterator;
import org.bukkit.HeightMap;
import org.bukkit.Bukkit;
import org.bukkit.event.server.PluginDisableEvent;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.GameMode;
import org.bukkit.entity.ArmorStand;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.block.Block;
import org.bukkit.inventory.ItemStack;
import org.bukkit.boss.BarStyle;
import org.bukkit.boss.BarColor;
import com.comphenix.protocol.ProtocolLibrary;
import com.comphenix.protocol.events.PacketListener;
import com.comphenix.protocol.PacketType$Play$Client;
import com.comphenix.protocol.PacketType;
import com.comphenix.protocol.events.ListenerPriority;
import dev.lone.itemsadder.Main;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.block.BlockMultiPlaceEvent;
import org.bukkit.event.Event;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.Listener;
import org.bukkit.entity.Player;
import java.util.WeakHashMap;
import com.comphenix.protocol.events.PacketAdapter;
import org.bukkit.plugin.Plugin;

public class cp extends cE
{
    private final Plugin oH;
    private final G oI;
    public static PacketAdapter oJ;
    public static final WeakHashMap<Player, ct> oK;
    public static final WeakHashMap<Player, cr> oL;
    
    public cp(final Plugin oh, final G oi) {
        this.oH = oh;
        this.oI = oi;
        sf.a((Listener)this, oh);
        oi.aZ.a(new dr<Event>((Class<Event>)BlockPlaceEvent.class, (dv<Event>)this::c));
        oi.aZ.a(new dr<Event>((Class<Event>)BlockMultiPlaceEvent.class, (dv<Event>)this::c));
        oi.aZ.a(new dr<Event>((Class<Event>)PlayerInteractEvent.class, (dv<Event>)this::f));
        eP();
    }
    
    private static void eP() {
        ms.a((PacketListener)(cp.oJ = new cq((Plugin)Main.iU(), ListenerPriority.NORMAL, new PacketType[] { PacketType$Play$Client.STEER_VEHICLE })));
    }
    
    @Override
    public void unregister() {
        super.unregister();
        ProtocolLibrary.getProtocolManager().removePacketListener((PacketListener)cp.oJ);
    }
    
    private static cr R(final Player key) {
        cr cr = cp.oL.get(key);
        if (cr == null) {
            cp.oL.put(key, new cr(key, "", BarColor.BLUE, BarStyle.SOLID));
            cr = cp.oL.get(key);
        }
        return cr;
    }
    
    private static void S(final Player player) {
        if (cp.oK.containsKey(player)) {
            cp.oK.get(player).eU();
            cp.oK.remove(player);
        }
        if (cp.oL.containsKey(player)) {
            cp.oL.get(player).eR();
        }
        cp.oL.remove(player);
    }
    
    void a(final bR br, final ItemStack itemStack, final Block block, final Player player, final EquipmentSlot equipmentSlot) {
        if (this.Y(player)) {
            return;
        }
        final Location location = block.getLocation();
        location.setX(location.getX() + 0.5);
        location.setY(location.getY());
        location.setZ(location.getZ() + 0.5);
        if (br.ef()) {
            location.setYaw((float)rs.b(player.getLocation().getYaw(), false));
        }
        else {
            location.setYaw(player.getLocation().getYaw());
        }
        final ArmorStand armorStand = (ArmorStand)block.getWorld().spawn(location, (Class)ArmorStand.class, armorStand -> {
            armorStand.setVisible(false);
            armorStand.setAI(true);
            armorStand.setRemoveWhenFarAway(false);
            armorStand.setCanPickupItems(false);
            armorStand.setInvulnerable(false);
            armorStand.setSilent(true);
            armorStand.setSmall(br.eg());
            armorStand.setGravity(true);
            armorStand.setCollidable(true);
            ItemStack itemStack2;
            if (br.nY.getType() == itemStack.getType()) {
                itemStack2 = itemStack.clone();
            }
            else {
                itemStack2 = br.nY.clone();
            }
            eL.c(itemStack2, player.getUniqueId().toString());
            final NItem nItem = new NItem(itemStack2);
            if (!nItem.hasKey("Fuel")) {
                nItem.setInt("Fuel", br.eJ());
            }
            nItem.save();
            rA.b(() -> armorStand2.setHelmet(helmet), 2L);
            br.m((Entity)armorStand);
        });
        br.mt.vP.c(player, location);
        mW.a(player, equipmentSlot);
        if (player.getGameMode() != GameMode.CREATIVE) {
            itemStack.setAmount(itemStack.getAmount() - 1);
        }
        this.Z(player);
        if (armorStand != null) {
            br.a((Entity)armorStand, br.nY);
        }
        this.oI.bi.d(player, (Entity)armorStand);
    }
    
    void c(final Player key, final boolean b) {
        Location location;
        if (key.getVehicle() != null) {
            location = key.getVehicle().getLocation();
        }
        else {
            location = key.getLocation().clone();
        }
        location.add(0.0, 0.5, 0.0);
        final ct ct = cp.oK.get(key);
        if (ct != null) {
            final ArmorStand ot = ct.oT;
            key.leaveVehicle();
            key.teleport(location);
            if (b && ot != null) {
                kL.a(ot, false);
            }
            key.removeMetadata("onIAVehicle", (Plugin)Main.iU());
            S(key);
            rA.b(() -> ct2.oR.m((Entity)armorStand), 20L);
        }
        else {
            key.leaveVehicle();
            key.teleport(location);
            key.removeMetadata("onIAVehicle", (Plugin)Main.iU());
        }
    }
    
    static void d(final Player player, final boolean b) {
        Location location;
        if (player.getVehicle() != null) {
            location = player.getVehicle().getLocation();
        }
        else {
            location = player.getLocation().clone();
        }
        location.add(0.0, 0.5, 0.0);
        rA.d(() -> {
            final ct ct = cp.oK.get(key);
            if (ct != null) {
                final ArmorStand ot = ct.oT;
                key.leaveVehicle();
                key.teleport(location2);
                if (b2 && ot != null) {
                    kL.a(ot, false);
                }
                key.removeMetadata("onIAVehicle", (Plugin)Main.iU());
                S(key);
                rA.b(() -> ct2.oR.m((Entity)armorStand), 20L);
            }
        });
    }
    
    @EventHandler
    void a(final PluginDisableEvent pluginDisableEvent) {
        if (!pluginDisableEvent.getPlugin().getName().equals(this.oH.getName())) {
            return;
        }
        for (final Player key : Bukkit.getOnlinePlayers()) {
            if (key.getVehicle() != null && cp.oK.containsKey(key)) {
                final Location location = key.getVehicle().getLocation();
                this.c(key, jr.a(key.getVehicle().getChunk(), location.getBlockX() >> 4, location.getBlockZ() >> 4, HeightMap.MOTION_BLOCKING) <= 1);
            }
        }
    }
    
    @ds
    void c(final BlockPlaceEvent blockPlaceEvent, final eL el, final ItemStack itemStack) {
        if (!el.uu.aJ("vehicle")) {
            return;
        }
        blockPlaceEvent.setCancelled(true);
        if (blockPlaceEvent.getBlockAgainst() == null) {
            return;
        }
        this.a((bR)el.uu.aK("vehicle"), itemStack, blockPlaceEvent.getBlockPlaced(), blockPlaceEvent.getPlayer(), blockPlaceEvent.getHand());
    }
    
    @ds
    void f(final PlayerInteractEvent playerInteractEvent, final eL el, final ItemStack itemStack) {
        if (playerInteractEvent.getAction() != Action.RIGHT_CLICK_BLOCK) {
            return;
        }
        if (itemStack.getType().isBlock()) {
            return;
        }
        if (!el.uu.aJ("vehicle")) {
            return;
        }
        playerInteractEvent.setCancelled(true);
        if (playerInteractEvent.getClickedBlock() == null) {
            return;
        }
        final Player player = playerInteractEvent.getPlayer();
        final Block relative = playerInteractEvent.getClickedBlock().getRelative(playerInteractEvent.getBlockFace());
        if (!ProtectionPlugins.canPlaceVehicle(player, relative)) {
            return;
        }
        if (rs.d(player, relative)) {
            return;
        }
        if (playerInteractEvent.getHand() == EquipmentSlot.OFF_HAND && G.k().b(playerInteractEvent.getPlayer().getItemInHand(), "furniture")) {
            return;
        }
        if (ra.b(relative, EntityType.ARMOR_STAND) != null) {
            return;
        }
        this.a((bR)el.uu.aK("vehicle"), itemStack, relative, playerInteractEvent.getPlayer(), playerInteractEvent.getHand());
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    void e(final PlayerInteractAtEntityEvent playerInteractAtEntityEvent) {
        if (rm.b((PlayerInteractEntityEvent)playerInteractAtEntityEvent)) {
            return;
        }
        if (!(playerInteractAtEntityEvent.getRightClicked() instanceof ArmorStand)) {
            return;
        }
        final ArmorStand armorStand2 = (ArmorStand)playerInteractAtEntityEvent.getRightClicked();
        if (armorStand2.getLocation().getBlock().getType() == Material.WATER) {
            return;
        }
        final ItemStack helmet = armorStand2.getHelmet();
        if (helmet == null) {
            return;
        }
        final eL c = this.oI.c(helmet);
        if (c == null) {
            return;
        }
        if (!c.uu.aJ("vehicle")) {
            return;
        }
        final bR br = (bR)c.uu.aK("vehicle");
        if (!ProtectionPlugins.canSitOnVehicle(playerInteractAtEntityEvent, helmet)) {
            return;
        }
        playerInteractAtEntityEvent.setCancelled(true);
        final NItem nItem = new NItem(helmet);
        final Player player2 = playerInteractAtEntityEvent.getPlayer();
        if (br.eK() != -1) {
            final cr r = R(player2);
            r.cw();
            r.aA(Main.Ax.dR("fuel-indicator").replace((CharSequence)"{value}", "" + nItem.getInt("Fuel")).replace((CharSequence)"{max}", "" + br.eK()));
            r.eQ();
            final ItemStack bl = rm.bL(player2);
            if (br.i(bl)) {
                final int j = br.j(bl);
                if (nItem.getInt("Fuel") + j <= br.eK()) {
                    final ItemStack k = br.k(bl);
                    rm.bI(player2);
                    nItem.setInt("Fuel", nItem.getInt("Fuel") + j);
                    nItem.save();
                    armorStand2.setHelmet(helmet);
                    if (k != null) {
                        rm.d(player2, k);
                    }
                    return;
                }
            }
        }
        if (nItem.getInt("Fuel") == 0) {
            return;
        }
        if (!V.U().s(player2)) {
            if ((int)br.eF() - 2 != 0) {
                rA.b(() -> {
                    final ArmorStand armorStand2;
                    final Player player2;
                    final double n;
                    final Object o = player2.getWorld().spawn(player2.getLocation(), (Class)Slime.class, passenger2 -> {
                        passenger2.addPotionEffect(new PotionEffect(PotionEffectType.ABSORPTION, 99999999, 1, false, false));
                        if (iY.Gd) {
                            ia.m.oK.a((Entity)passenger2, (int)n - 2);
                        }
                        else {
                            passenger2.setSize((int)n - 2);
                        }
                        passenger2.setAI(false);
                        passenger2.setSilent(true);
                        passenger2.setInvulnerable(true);
                        passenger2.setCustomNameVisible(false);
                        armorStand2.setPassenger((Entity)passenger2);
                        passenger2.setPassenger((Entity)player2);
                        passenger2.setCustomName("IASlimeVehicle");
                        kL.ks().a(player2, (LivingEntity)passenger2);
                    });
                    kL.e((Entity)slime, true);
                    slime.addPotionEffect(new PotionEffect(PotionEffectType.INVISIBILITY, Integer.MAX_VALUE, 1, false, false));
                    return;
                }, 5L);
            }
            else {
                armorStand2.setPassenger((Entity)player2);
            }
            final ct value = new ct(br, armorStand2, player2.getVehicle(), new NItem(helmet), System.currentTimeMillis());
            cp.oK.put(player2, value);
            value.eT();
            player2.setMetadata("onIAVehicle", (MetadataValue)new FixedMetadataValue((Plugin)Main.iU(), (Object)true));
            kL.a(armorStand2, true);
            br.m((Entity)armorStand2);
        }
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    void b(final EntityDismountEvent entityDismountEvent) {
        if (entityDismountEvent.getEntity().getType() == EntityType.PLAYER && entityDismountEvent.getDismounted() instanceof ArmorStand && entityDismountEvent.getEntity().hasMetadata("onIAVehicle")) {
            entityDismountEvent.getEntity().removeMetadata("onIAVehicle", (Plugin)Main.iU());
            this.c((Player)entityDismountEvent.getEntity(), false);
            R((Player)entityDismountEvent.getEntity()).cv();
        }
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    void c(final EntityDismountEvent entityDismountEvent) {
        if (entityDismountEvent.getEntity().getType() == EntityType.PLAYER && entityDismountEvent.getDismounted().getType() == EntityType.SLIME) {
            if (entityDismountEvent.getDismounted().getCustomName() != null && entityDismountEvent.getDismounted().getCustomName().equals("IASlimeVehicle")) {
                entityDismountEvent.getDismounted().remove();
                entityDismountEvent.getEntity().removeMetadata("onIAVehicle", (Plugin)Main.iU());
                this.c((Player)entityDismountEvent.getEntity(), false);
            }
            R((Player)entityDismountEvent.getEntity()).cv();
        }
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    void d(final EntityDismountEvent entityDismountEvent) {
        if (entityDismountEvent.getEntity().getType() != EntityType.SLIME) {
            return;
        }
        if (entityDismountEvent.getEntity().getCustomName() == null) {
            return;
        }
        if (entityDismountEvent.getEntity().getCustomName().equals("IASlimeVehicle")) {
            entityDismountEvent.getEntity().eject();
            entityDismountEvent.getEntity().remove();
        }
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    void b(final PlayerArmorStandManipulateEvent playerArmorStandManipulateEvent) {
        final ItemStack helmet = playerArmorStandManipulateEvent.getRightClicked().getHelmet();
        if (!eL.isCustomItem(helmet)) {
            return;
        }
        if (!this.oI.c(helmet).uu.aJ("vehicle")) {
            return;
        }
        playerArmorStandManipulateEvent.setCancelled(true);
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    void b(final EntityDamageEvent entityDamageEvent) {
        if (entityDamageEvent.getEntity().getType() != EntityType.PLAYER) {
            return;
        }
        if (entityDamageEvent.getCause() != EntityDamageEvent$DamageCause.FALL && entityDamageEvent.getCause() != EntityDamageEvent$DamageCause.SUFFOCATION) {
            return;
        }
        if (entityDamageEvent.getEntity().hasMetadata("onIAVehicle")) {
            if (entityDamageEvent.getEntity().getVehicle() == null) {
                entityDamageEvent.getEntity().removeMetadata("onIAVehicle", (Plugin)Main.iU());
            }
            else {
                entityDamageEvent.setCancelled(true);
            }
        }
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    void c(final PlayerQuitEvent playerQuitEvent) {
        S(playerQuitEvent.getPlayer());
    }
    
    static {
        oK = new WeakHashMap<Player, ct>();
        oL = new WeakHashMap<Player, cr>();
    }
}
