// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import com.comphenix.protocol.wrappers.EnumWrappers$ItemSlot;
import org.bukkit.EntityEffect;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import com.comphenix.protocol.utility.MinecraftReflection;
import java.util.Set;
import com.comphenix.protocol.wrappers.BlockPosition;
import org.bukkit.event.player.PlayerTeleportEvent$TeleportCause;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import dev.lone.LoneLibs.nbt.nbtapi.utils.MinecraftVersion;
import org.bukkit.inventory.PlayerInventory;
import com.comphenix.protocol.events.PacketContainer;
import com.comphenix.protocol.PacketType$Play$Server;
import com.comphenix.protocol.ProtocolLibrary;
import java.util.Iterator;
import org.bukkit.util.Vector;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.GameMode;
import org.bukkit.Sound;
import org.bukkit.SoundCategory;
import org.bukkit.block.BlockFace;
import org.bukkit.block.Block;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;
import org.bukkit.entity.Player;

public final class mW
{
    public static final int Ma = 36;
    private final mT Mb;
    private static mW Mc;
    
    mW() {
        this.Mb = iR.l(mT.class);
    }
    
    private static mW kM() {
        if (mW.Mc == null) {
            mW.Mc = new mW();
        }
        return mW.Mc;
    }
    
    public static mT kN() {
        return kM().Mb;
    }
    
    public static mV a(final Player player, final ItemStack itemStack, final EquipmentSlot equipmentSlot, final Block block, final BlockFace blockFace) {
        final ItemStack clone = itemStack.clone();
        Location location = block.getLocation();
        if (itemStack.getType().isBlock()) {
            final Vector a = nu.a(player.getEyeLocation(), 8.0);
            if (a != null) {
                location = a.toLocation(block.getWorld());
            }
        }
        final mU a2 = kN().a(player, equipmentSlot, location, blockFace);
        if (a2.LY == mV.CONSUME) {
            if (a2.LZ != null) {
                boolean b = false;
                final Material type = itemStack.getType();
                final Material type2 = a2.LZ.getType();
                switch (mX.Md[type.ordinal()]) {
                    case 1: {
                        rK.a(block.getLocation(), SoundCategory.BLOCKS, Sound.ITEM_BUCKET_EMPTY);
                        b = true;
                        break;
                    }
                    case 2: {
                        rK.a(block.getLocation(), SoundCategory.BLOCKS, Sound.ITEM_BUCKET_EMPTY_LAVA);
                        b = true;
                        break;
                    }
                    case 3: {
                        rK.a(block.getLocation(), SoundCategory.BLOCKS, Sound.ITEM_FLINTANDSTEEL_USE);
                        b = true;
                        break;
                    }
                }
                switch (mX.Md[type2.ordinal()]) {
                    case 1: {
                        rK.a(block.getLocation(), SoundCategory.BLOCKS, Sound.ITEM_BUCKET_FILL);
                        b = true;
                        break;
                    }
                    case 2: {
                        rK.a(block.getLocation(), SoundCategory.BLOCKS, Sound.ITEM_BUCKET_FILL_LAVA);
                        b = true;
                        break;
                    }
                }
                if (!clone.equals((Object)a2.LZ)) {
                    b = true;
                }
                if (b) {
                    player.getEquipment().setItem(equipmentSlot, a2.LZ);
                }
            }
            else if (player.getGameMode() != GameMode.CREATIVE) {
                itemStack.setAmount(itemStack.getAmount() - 1);
            }
        }
        if (a2.LY != mV.FAIL && !player.isSneaking() && clone.getType() != Material.AIR && clone.getType().isBlock()) {
            final Iterator<Player> iterator = rs.J(location).iterator();
            while (iterator.hasNext()) {
                iterator.next().playSound(location, jQ.jW().z(clone.getType()), 1.0f, 1.0f);
            }
        }
        return a2.LY;
    }
    
    public static void a(final Player player, final EquipmentSlot equipmentSlot) {
        final PacketContainer packet = ProtocolLibrary.getProtocolManager().createPacket(PacketType$Play$Server.ANIMATION, true);
        packet.getEntityModifier(player.getWorld()).write(0, (Object)player);
        packet.getIntegers().write(1, (Object)((equipmentSlot == EquipmentSlot.HAND) ? 0 : 3));
        try {
            ProtocolLibrary.getProtocolManager().sendServerPacket(player, packet);
        }
        catch (final Exception ex) {
            ex.printStackTrace();
        }
    }
    
    public static void bc(final Player player) {
        a(player, player.getInventory().getItemInOffHand(), 45, 0);
    }
    
    public static void b(final Player player, final ItemStack itemStack) {
        a(player, itemStack, 36 + player.getInventory().getHeldItemSlot(), 0);
    }
    
    public static void c(final Player player, final ItemStack itemStack) {
        player.getInventory();
        a(player, itemStack, 45, 0);
    }
    
    public static void c(final Player player, final ItemStack itemStack, final int n) {
        player.getInventory();
        a(player, itemStack, 36 + n, 0);
    }
    
    public static void bd(final Player player) {
        i(player, true);
    }
    
    public static void i(final Player player, final boolean b) {
        final int heldItemSlot = player.getInventory().getHeldItemSlot();
        final PlayerInventory inventory = player.getInventory();
        int n = 36;
        for (int i = 0; i <= 8; ++i) {
            if (b || heldItemSlot != i) {
                a(player, inventory.getItem(i), n, 0);
            }
            ++n;
        }
    }
    
    public static void b(final Player player, final ItemStack itemStack, final int n) {
        a(player, itemStack, n, kM().Mb.aX(player));
    }
    
    public static void a(final Player player, ItemStack itemStack, final int n, final int n2) {
        if (itemStack == null) {
            itemStack = new ItemStack(Material.AIR);
        }
        nr nr;
        if (MinecraftVersion.isAtLeastVersion(MinecraftVersion.MC1_17_R1)) {
            nr = new ns();
        }
        else {
            nr = new nr();
        }
        nr.R(n2);
        nr.ag(itemStack);
        nr.S(n);
        nr.bk(player);
    }
    
    public static void ba(final Player player) {
        kN().ba(player);
    }
    
    public static void bb(final Player player) {
        kN().bb(player);
    }
    
    public static String a(final EquipmentSlot equipmentSlot) {
        switch (mX.Me[equipmentSlot.ordinal()]) {
            case 1: {
                return "mainhand";
            }
            case 2: {
                return "offhand";
            }
            case 3: {
                return "feet";
            }
            case 4: {
                return "legs";
            }
            case 5: {
                return "chest";
            }
            case 6: {
                return "head";
            }
            default: {
                return null;
            }
        }
    }
    
    public static void a(final Player player, final PotionEffectType potionEffectType, final byte b, final byte b2, final boolean b3) {
        ms.kG().a(player, potionEffectType, b, b2, b3, player.getEntityId());
    }
    
    public static void a(final Player player, final PotionEffectType potionEffectType) {
        ms.kG().a(player, potionEffectType);
        final PotionEffect potionEffect = player.getPotionEffect(potionEffectType);
        if (potionEffect != null) {
            player.removePotionEffect(potionEffectType);
            player.addPotionEffect(potionEffect);
        }
    }
    
    public static boolean d(final PlayerTeleportEvent playerTeleportEvent) {
        return playerTeleportEvent.getCause() == PlayerTeleportEvent$TeleportCause.PLUGIN && playerTeleportEvent.getFrom().getX() == playerTeleportEvent.getTo().getX() && playerTeleportEvent.getFrom().getZ() == playerTeleportEvent.getTo().getZ() && playerTeleportEvent.getTo().getY() - playerTeleportEvent.getFrom().getY() >= 0.004900000058114529 && playerTeleportEvent.getTo().getY() - playerTeleportEvent.getFrom().getY() <= 0.005090000107884407;
    }
    
    public static void be(final Player player) {
        lw.ky().aW(player);
    }
    
    public static void bf(final Player player) {
        c(player, 6000L);
    }
    
    public static void c(final Player player, final long n) {
        final Location location = player.getLocation();
        location.setY(location.getY() + 0.005);
        player.teleport(location);
        lw.ky().a(player, false, true, 0.0f);
        player.setVelocity(new Vector(0, 0, 0));
    }
    
    public static void a(final Player player, final Vector vector, final int i, final int j) {
        final PacketContainer packetContainer = new PacketContainer(PacketType$Play$Server.BLOCK_BREAK_ANIMATION);
        packetContainer.getBlockPositionModifier().write(0, (Object)new BlockPosition(vector));
        packetContainer.getIntegers().write(0, (Object)j).write(1, (Object)i);
        for (final Player player2 : player.getLocation().getWorld().getPlayers()) {
            if (player2.getLocation().distance(player.getLocation()) <= 6.0) {
                ms.a(player2, packetContainer, false);
            }
        }
    }
    
    public static Block bg(final Player player) {
        return player.getTargetBlock((Set)rs.TJ, 8);
    }
    
    public static Block bh(final Player player) {
        return player.getTargetBlock((Set)rs.TK, 8);
    }
    
    public static void bi(final Player obj) {
        try {
            final Class profilePublicKeyClass = MinecraftReflection.getProfilePublicKeyClass();
            final Object invoke = MinecraftReflection.getCraftPlayerClass().getMethod("getHandle", (Class[])new Class[0]).invoke(obj, new Object[0]);
            for (final Field field : invoke.getClass().getSuperclass().getDeclaredFields()) {
                if (field.getType() == profilePublicKeyClass) {
                    field.setAccessible(true);
                    field.set(invoke, null);
                    break;
                }
            }
        }
        catch (final NoSuchMethodException | InvocationTargetException | IllegalAccessException ex) {
            ((Throwable)ex).printStackTrace();
        }
    }
    
    public static void bj(final Player player) {
        final PacketContainer packetContainer = new PacketContainer(PacketType$Play$Server.ENTITY_STATUS);
        packetContainer.getIntegers().write(0, (Object)player.getEntityId());
        packetContainer.getBytes().write(0, (Object)EntityEffect.TOTEM_RESURRECT.getData());
        ms.a(player, packetContainer);
    }
    
    public static void a(final Player player, final EnumWrappers$ItemSlot enumWrappers$ItemSlot, final boolean b) {
        a(player, enumWrappers$ItemSlot, null, b);
    }
    
    public static void a(final Player player, final EnumWrappers$ItemSlot enumWrappers$ItemSlot, final ItemStack itemStack, final boolean b) {
        final ni a = a(player, enumWrappers$ItemSlot, itemStack);
        if (a == null) {
            return;
        }
        if (b) {
            a.kP();
        }
        else {
            a.bk(player);
        }
    }
    
    public static ni a(final Player player, final EnumWrappers$ItemSlot enumWrappers$ItemSlot, final ItemStack itemStack) {
        nm nm = null;
        if (MinecraftVersion.isAtLeastVersion(MinecraftVersion.MC1_18_R1)) {
            nm = new np();
            ((np)nm).a(enumWrappers$ItemSlot, itemStack);
        }
        else if (MinecraftVersion.isAtLeastVersion(MinecraftVersion.MC1_17_R1)) {
            nm = new no();
            ((no)nm).a(enumWrappers$ItemSlot, itemStack);
        }
        else if (MinecraftVersion.isAtLeastVersion(MinecraftVersion.MC1_16_R1)) {
            nm = new nn();
            ((nn)nm).a(enumWrappers$ItemSlot, itemStack);
        }
        if (nm == null) {
            return null;
        }
        nm.Q(player.getEntityId());
        return nm;
    }
}
