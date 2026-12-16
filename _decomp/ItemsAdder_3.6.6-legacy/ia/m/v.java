// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.util.EulerAngle;
import java.util.Iterator;
import java.util.Map;
import org.bukkit.block.BlockFace;
import org.bukkit.Location;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.ItemFrame;
import org.bukkit.block.Block;
import org.bukkit.event.EventHandler;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.entity.ArmorStand;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.Listener;
import dev.lone.itemsadder.Main;
import org.bukkit.entity.Player;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import java.util.WeakHashMap;
import org.bukkit.NamespacedKey;

public class V implements U
{
    private static V eK;
    public static final NamespacedKey eL;
    private final WeakHashMap<LivingEntity, Entity> eM;
    private final WeakHashMap<Player, Entity> eN;
    
    V() {
        this.eM = new WeakHashMap<LivingEntity, Entity>();
        this.eN = new WeakHashMap<Player, Entity>();
        sf.a((Listener)(V.eK = this), Main.iV());
    }
    
    @EventHandler
    private void b(final PlayerJoinEvent playerJoinEvent) {
        final Player player = playerJoinEvent.getPlayer();
        if (!player.isInsideVehicle()) {
            return;
        }
        final Entity vehicle = player.getVehicle();
        if (vehicle instanceof ArmorStand && vehicle.getPersistentDataContainer().has(V.eL, PersistentDataType.BYTE)) {
            this.eM.put((LivingEntity)player, vehicle);
        }
    }
    
    public static V U() {
        if (V.eK == null) {
            V.eK = new V();
        }
        return V.eK;
    }
    
    public boolean a(final Player player, final Entity entity, final Block block, final double n, final boolean b, final boolean b2, final boolean b3, final boolean b4) {
        return this.a(player, entity, block, n, b2 ? -0.9875 : -1.975, b, b2, b3, b4);
    }
    
    public boolean a(final Player player, final Entity value, final Block block, final double n, final double n2, final boolean b, final boolean b2, final boolean b3, final boolean b4) {
        Location location;
        if (block != null) {
            location = block.getLocation();
            location.add(0.5, 0.0, 0.5);
        }
        else {
            location = value.getLocation().clone();
        }
        if (kL.d(value.getType())) {
            location.setPitch(0.0f);
            BlockFace blockFace = rs.a(((ItemFrame)value).getRotation());
            if (!b4) {
                blockFace = blockFace.getOppositeFace();
            }
            location.setYaw((float)rs.a(blockFace));
        }
        else if (b4) {
            location.setYaw(value.getLocation().getYaw() + 180.0f);
        }
        if (rs.a(location, 0.5, EntityType.PLAYER).size() > 0) {
            return false;
        }
        player.teleport(location);
        final ArmorStand value2 = (ArmorStand)location.getWorld().spawn(location.add(0.0, n2 + n, 0.0), (Class)ArmorStand.class, armorStand -> {
            armorStand.setVisible(false);
            armorStand.setGravity(b);
            armorStand.setSmall(b2);
            armorStand.setCollidable(b3);
            armorStand.setAI(true);
            armorStand.setBasePlate(false);
            armorStand.setCanPickupItems(false);
            armorStand.setRemoveWhenFarAway(false);
            armorStand.setInvulnerable(false);
            armorStand.setSilent(true);
            armorStand.getPersistentDataContainer().set(V.eL, PersistentDataType.BYTE, (Object)1);
            armorStand.setBodyPose(new EulerAngle(0.0, 30.0, 0.0));
        });
        if (!this.eM.containsKey(player)) {
            this.eM.put((LivingEntity)player, (Entity)value2);
        }
        this.eN.put(player, value);
        value2.setPassenger((Entity)player);
        return true;
    }
    
    public ArmorStand a(final LivingEntity passenger, Location clone, final double n, final boolean b) {
        clone = clone.clone();
        passenger.teleport(clone);
        final ArmorStand value = (ArmorStand)clone.getWorld().spawn(clone.add(0.0, n, 0.0), (Class)ArmorStand.class, armorStand -> {
            armorStand.setVisible(false);
            armorStand.setGravity(false);
            armorStand.setAI(true);
            armorStand.setCollidable(false);
            armorStand.setCanPickupItems(false);
            armorStand.setRemoveWhenFarAway(false);
            armorStand.setInvulnerable(false);
            armorStand.setSilent(true);
            armorStand.getPersistentDataContainer().set(V.eL, PersistentDataType.BYTE, (Object)1);
        });
        if (!this.eM.containsKey(passenger)) {
            this.eM.put(passenger, (Entity)value);
        }
        value.setPassenger((Entity)passenger);
        return value;
    }
    
    public void r(final Player player) {
        if (this.eM.containsKey(player)) {
            this.eM.get(player).remove();
        }
        this.eN.remove(player);
        this.eM.remove(player);
    }
    
    public void b(final Entity entity) {
        for (final Map.Entry<K, Entity> entry : this.eN.entrySet()) {
            if (entry.getValue().getUniqueId().equals(entity.getUniqueId())) {
                this.r((Player)entry.getKey());
            }
        }
    }
    
    public boolean s(final Player key) {
        return this.eM.containsKey(key);
    }
    
    static {
        eL = new NamespacedKey("itemsadder", "sit_manager_seat");
    }
}
