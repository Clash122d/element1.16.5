// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import net.minecraft.server.v1_15_R1.IMaterial;
import org.bukkit.craftbukkit.v1_15_R1.util.CraftMagicNumbers;
import org.bukkit.Material;
import java.util.ArrayList;
import net.minecraft.server.v1_15_R1.PlayerChunkMap;
import java.util.Iterator;
import java.io.IOException;
import net.minecraft.server.v1_15_R1.Packet;
import net.minecraft.server.v1_15_R1.PlayerChunkMap$EntityTracker;
import net.minecraft.server.v1_15_R1.ChunkProviderServer;
import net.minecraft.server.v1_15_R1.PacketPlayOutEntityEquipment;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.craftbukkit.v1_15_R1.entity.CraftEntity;
import org.bukkit.entity.Entity;
import com.comphenix.protocol.wrappers.EnumWrappers$ItemSlot;
import com.comphenix.protocol.events.PacketContainer;
import net.minecraft.server.v1_15_R1.InteractionResultWrapper;
import net.minecraft.server.v1_15_R1.EntityPlayer;
import net.minecraft.server.v1_15_R1.World;
import net.minecraft.server.v1_15_R1.EnumInteractionResult;
import org.apache.commons.lang.reflect.FieldUtils;
import net.minecraft.server.v1_15_R1.EntityHuman;
import net.minecraft.server.v1_15_R1.ItemActionContext;
import net.minecraft.server.v1_15_R1.MovingObjectPositionBlock;
import net.minecraft.server.v1_15_R1.BlockPosition;
import net.minecraft.server.v1_15_R1.EnumDirection;
import net.minecraft.server.v1_15_R1.Vec3D;
import net.minecraft.server.v1_15_R1.EnumHand;
import org.bukkit.craftbukkit.v1_15_R1.inventory.CraftItemStack;
import org.bukkit.craftbukkit.v1_15_R1.entity.CraftPlayer;
import org.bukkit.block.BlockFace;
import org.bukkit.Location;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.entity.Player;
import net.minecraft.server.v1_15_R1.EnumItemSlot;
import com.mojang.datafixers.util.Pair;
import java.util.List;
import net.minecraft.server.v1_15_R1.ItemStack;
import lonelibs.dev.lone.fastnbt.nms.Version;

@iS(type = mT.class, version = Version.v1_15_R1)
public class mY implements mT
{
    static ItemStack Mf;
    static List<Pair<EnumItemSlot, ItemStack>> Mg;
    
    @Override
    public mU a(final Player player, final EquipmentSlot equipmentSlot, final Location location, final BlockFace blockFace) {
        final EntityPlayer handle = ((CraftPlayer)player).getHandle();
        final ItemStack nmsCopy = CraftItemStack.asNMSCopy(player.getInventory().getItem(equipmentSlot));
        final EnumHand enumHand = (equipmentSlot == EquipmentSlot.HAND) ? EnumHand.MAIN_HAND : EnumHand.OFF_HAND;
        final ItemActionContext itemActionContext = new ItemActionContext((EntityHuman)handle, enumHand, new MovingObjectPositionBlock(new Vec3D(location.getX(), location.getY(), location.getZ()), (EnumDirection)mS.a((Class<? extends Enum>)EnumDirection.class, blockFace), new BlockPosition(location.getBlockX(), location.getBlockY(), location.getBlockZ()), false));
        try {
            FieldUtils.writeField((Object)itemActionContext, "f", (Object)nmsCopy, true);
        }
        catch (final IllegalAccessException ex) {
            ex.printStackTrace();
        }
        final EnumInteractionResult a = nmsCopy.getItem().a(itemActionContext);
        if (a == EnumInteractionResult.PASS) {
            final InteractionResultWrapper a2 = nmsCopy.getItem().a((World)handle.getWorldServer(), (EntityHuman)handle, enumHand);
            return new mU(mV.a(a2.a()), (org.bukkit.inventory.ItemStack)CraftItemStack.asCraftMirror((ItemStack)a2.b()));
        }
        return new mU(mV.a(a), (org.bukkit.inventory.ItemStack)CraftItemStack.asCraftMirror(nmsCopy));
    }
    
    @Override
    public void aW(final Player player) {
        ((CraftPlayer)player).getHandle().updateAbilities();
    }
    
    @Override
    public int aX(final Player player) {
        return ((CraftPlayer)player).getHandle().activeContainer.windowId;
    }
    
    @Override
    public void a(final PacketContainer packetContainer, final EnumWrappers$ItemSlot enumWrappers$ItemSlot, final org.bukkit.inventory.ItemStack itemStack) {
        throw new RuntimeException("Not implemented");
    }
    
    @Override
    public void g(final Player player, final Entity entity) {
        ((CraftPlayer)player).getHandle().attack(((CraftEntity)entity).getHandle());
    }
    
    @Override
    public void h(final Player player, final Entity entity) {
        ((CraftPlayer)player).getHandle().a(((CraftEntity)entity).getHandle(), EnumHand.MAIN_HAND);
    }
    
    @Override
    public Object a(final PotionEffectType potionEffectType) {
        throw new RuntimeException("Not implemented!");
    }
    
    @Override
    public void a(final Player player, final Location location, final Location location2) {
    }
    
    @Override
    public void ba(final Player player) {
        final EntityPlayer handle = ((CraftPlayer)player).getHandle();
        for (final Pair pair : mY.Mg) {
            final PacketPlayOutEntityEquipment packetPlayOutEntityEquipment = new PacketPlayOutEntityEquipment(player.getEntityId(), (EnumItemSlot)pair.getFirst(), (ItemStack)pair.getSecond());
            ms.a(packetPlayOutEntityEquipment, true);
            try (final PlayerChunkMap playerChunkMap = ((ChunkProviderServer)handle.getWorld().getChunkProvider()).playerChunkMap) {
                final PlayerChunkMap$EntityTracker playerChunkMap$EntityTracker = (PlayerChunkMap$EntityTracker)playerChunkMap.trackedEntities.get(handle.getId());
                if (playerChunkMap$EntityTracker != null) {
                    playerChunkMap$EntityTracker.broadcastIncludingSelf((Packet)packetPlayOutEntityEquipment);
                }
                if (playerChunkMap == null) {
                    continue;
                }
            }
            catch (final IOException cause) {
                throw new RuntimeException(cause);
            }
        }
    }
    
    @Override
    public void bb(final Player player) {
        final EntityPlayer handle = ((CraftPlayer)player).getHandle();
        final ArrayList list = new ArrayList();
        for (final EnumItemSlot enumItemSlot : EnumItemSlot.values()) {
            list.add(new Pair((Object)enumItemSlot, (Object)handle.getEquipment(enumItemSlot)));
        }
        for (final Pair pair : list) {
            final PacketPlayOutEntityEquipment packetPlayOutEntityEquipment = new PacketPlayOutEntityEquipment(player.getEntityId(), (EnumItemSlot)pair.getFirst(), (ItemStack)pair.getSecond());
            try (final PlayerChunkMap playerChunkMap = ((ChunkProviderServer)handle.getWorld().getChunkProvider()).playerChunkMap) {
                final PlayerChunkMap$EntityTracker playerChunkMap$EntityTracker = (PlayerChunkMap$EntityTracker)playerChunkMap.trackedEntities.get(handle.getId());
                if (playerChunkMap$EntityTracker != null) {
                    playerChunkMap$EntityTracker.broadcastIncludingSelf((Packet)packetPlayOutEntityEquipment);
                }
                if (playerChunkMap == null) {
                    continue;
                }
            }
            catch (final IOException cause) {
                throw new RuntimeException(cause);
            }
        }
    }
    
    static {
        mY.Mf = new ItemStack((IMaterial)CraftMagicNumbers.getItem(Material.AIR), 1);
        mY.Mg = new ArrayList<Pair<EnumItemSlot, ItemStack>>();
        final EnumItemSlot[] values = EnumItemSlot.values();
        for (int length = values.length, i = 0; i < length; ++i) {
            mY.Mg.add((Pair<EnumItemSlot, ItemStack>)new Pair((Object)values[i], (Object)mY.Mf));
        }
    }
}
