// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import lonelibs.dev.lone.fastnbt.nms.nbt.NItem;
import org.bukkit.util.Vector;
import com.comphenix.protocol.events.PacketContainer;
import org.bukkit.entity.Player;
import org.bukkit.entity.Entity;
import org.bukkit.Material;
import dev.lone.itemsadder.Main;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.EntityType;
import com.comphenix.protocol.events.PacketEvent;
import com.comphenix.protocol.PacketType;
import com.comphenix.protocol.events.ListenerPriority;
import org.bukkit.plugin.Plugin;
import com.comphenix.protocol.events.PacketAdapter;

class cq extends PacketAdapter
{
    cq(final Plugin plugin, final ListenerPriority listenerPriority, final PacketType... array) {
        super(plugin, listenerPriority, array);
    }
    
    public void onPacketReceiving(final PacketEvent packetEvent) {
        final Player player = packetEvent.getPlayer();
        if (player.getVehicle() == null) {
            return;
        }
        if (player.getVehicle().getType() != EntityType.SLIME && !(player.getVehicle() instanceof ArmorStand)) {
            return;
        }
        if (!player.hasMetadata("onIAVehicle")) {
            return;
        }
        packetEvent.setCancelled(true);
        if (!G.k().al) {
            rA.d(() -> {
                player2.addPotionEffect(new PotionEffect(PotionEffectType.DAMAGE_RESISTANCE, 200, 5));
                player2.leaveVehicle();
                return;
            });
            player.removeMetadata("onIAVehicle", (Plugin)Main.iU());
            return;
        }
        final ct ct = cp.oK.get(player);
        final PacketContainer packet = packetEvent.getPacket();
        final boolean booleanValue = (boolean)packet.getBooleans().read(0);
        final boolean booleanValue2 = (boolean)packet.getBooleans().read(1);
        ((Float)packet.getFloat().read(0)).floatValue();
        final float floatValue = (float)packet.getFloat().read(1);
        if (ct == null || ct.oT == null) {
            rA.d(() -> {
                player3.leaveVehicle();
                player3.removeMetadata("onIAVehicle", (Plugin)Main.iU());
            });
            return;
        }
        final ArmorStand ot = ct.oT;
        if (booleanValue2) {
            if (iY.Gb && !iY.Gd) {
                cp.d(player, false);
            }
            else {
                if (ot.getLocation().subtract(0.0, 1.0, 0.0).getBlock().getType().isSolid() || ot.getLocation().subtract(0.0, 1.0, 0.0).getBlock().getType() == Material.WATER || ot.getLocation().subtract(0.0, 1.0, 0.0).getBlock().getType() == Material.LAVA) {
                    cp.d(player, true);
                    return;
                }
                if (ct.oR.eI() > 0.0f) {
                    final Vector multiply = player.getLocation().getDirection().multiply(ct.oR.eI());
                    multiply.setY(-1);
                    ot.setVelocity(multiply);
                }
            }
        }
        final NItem ou = ct.oU;
        if (ct.oR.eK() != -1 && ou.getInt("Fuel") <= 0) {
            return;
        }
        ct.oW = ot.getLocation().getYaw();
        kL.a((Entity)ot, player.getLocation().getYaw());
        if (ot.getPassenger() != null && ot.getPassenger().getType() == EntityType.SLIME) {
            kL.a(ot.getPassenger(), ot.getLocation().getYaw());
        }
        if ((floatValue != 0.0f || booleanValue) && ct.oR.eK() != -1 && System.currentTimeMillis() - ct.oV >= 1000L) {
            ct.oV = System.currentTimeMillis();
            ou.setInt("Fuel", ou.getInt("Fuel") - 1);
            final cr t = R(player);
            t.cw();
            t.aA(Main.Ax.dR("fuel-indicator").replace((CharSequence)"{value}", "" + ou.getInt("Fuel")).replace((CharSequence)"{max}", "" + ct.oR.eK()));
            ou.save();
            ot.setHelmet(ou.getItem());
        }
        if (floatValue > 0.0f) {
            final boolean solid = ot.getLocation().subtract(0.0, 2.0, 0.0).getBlock().getType().isSolid();
            double n = ct.oR.eG();
            if (ct.oR.eI() > 0.0f && !solid) {
                n = ct.oR.eI();
            }
            final Vector direction = ot.getLocation().getDirection();
            if (ct.oR.eI() > 0.0f) {
                direction.setY(0.078);
            }
            else {
                direction.setY(-1);
            }
            ot.setVelocity(direction.multiply(n));
            if (ct.oR.eI() > 0.0f && !solid) {
                return;
            }
        }
        else if (floatValue < 0.0f) {
            final Vector multiply2 = ot.getLocation().getDirection().multiply(-ct.oR.eG() / 2.0f);
            multiply2.setY(ot.getVelocity().getY());
            ot.setVelocity(multiply2);
        }
        else if (ct.oR.eD() > 0) {
            ct.j(ot.getLocation());
        }
        if (booleanValue) {
            if (ot.getLocation().subtract(0.0, 1.0, 0.0).getBlock().getType().isSolid() && !ot.getLocation().subtract(0.0, 0.0, 0.0).getBlock().getType().isSolid()) {
                if (ct.oR.eH() > 0.0f) {
                    final Vector velocity = ot.getVelocity();
                    velocity.setY(1);
                    ot.setVelocity(velocity.multiply(ct.oR.eH()));
                }
            }
            else if (ct.oR.eI() > 0.0f) {
                final Vector direction2 = player.getLocation().getDirection();
                direction2.setY(1);
                ot.setVelocity(direction2.multiply(ct.oR.eI()));
            }
        }
    }
}
