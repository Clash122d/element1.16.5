// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.craftbukkit.v1_16_R3.util.CraftMagicNumbers;
import org.bukkit.Material;
import java.util.ArrayList;
import net.minecraft.server.v1_16_R3.PlayerChunkMap;
import java.io.IOException;
import net.minecraft.server.v1_16_R3.Packet;
import net.minecraft.server.v1_16_R3.PlayerChunkMap$EntityTracker;
import net.minecraft.server.v1_16_R3.ChunkProviderServer;
import net.minecraft.server.v1_16_R3.PacketPlayOutEntityEquipment;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.craftbukkit.v1_16_R3.entity.CraftEntity;
import org.bukkit.entity.Entity;
import com.comphenix.protocol.wrappers.EnumWrappers$ItemSlot;
import com.comphenix.protocol.events.PacketContainer;
import net.minecraft.server.v1_16_R3.InteractionResultWrapper;
import net.minecraft.server.v1_16_R3.EntityPlayer;
import net.minecraft.server.v1_16_R3.World;
import net.minecraft.server.v1_16_R3.EnumInteractionResult;
import net.minecraft.server.v1_16_R3.EntityHuman;
import net.minecraft.server.v1_16_R3.ItemActionContext;
import net.minecraft.server.v1_16_R3.MovingObjectPositionBlock;
import net.minecraft.server.v1_16_R3.BlockPosition;
import net.minecraft.server.v1_16_R3.EnumDirection;
import net.minecraft.server.v1_16_R3.Vec3D;
import net.minecraft.server.v1_16_R3.EnumHand;
import org.bukkit.craftbukkit.v1_16_R3.inventory.CraftItemStack;
import org.bukkit.craftbukkit.v1_16_R3.entity.CraftPlayer;
import org.bukkit.block.BlockFace;
import org.bukkit.Location;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.entity.Player;
import net.minecraft.server.v1_16_R3.EnumItemSlot;
import com.mojang.datafixers.util.Pair;
import java.util.List;
import net.minecraft.server.v1_16_R3.ItemStack;
import lonelibs.dev.lone.fastnbt.nms.Version;

@iS(type = mT.class, version = Version.v1_16_R3)
public class mZ implements mT
{
    static ItemStack Mh;
    static List<Pair<EnumItemSlot, ItemStack>> Mg;
    
    @Override
    public mU a(final Player player, final EquipmentSlot equipmentSlot, final Location location, final BlockFace blockFace) {
        final EntityPlayer handle = ((CraftPlayer)player).getHandle();
        final ItemStack nmsCopy = CraftItemStack.asNMSCopy(player.getInventory().getItem(equipmentSlot));
        final EnumHand enumHand = (equipmentSlot == EquipmentSlot.HAND) ? EnumHand.MAIN_HAND : EnumHand.OFF_HAND;
        final EnumInteractionResult a = nmsCopy.getItem().a(new ItemActionContext(handle.getWorld(), (EntityHuman)handle, enumHand, nmsCopy, new MovingObjectPositionBlock(new Vec3D(location.getX(), location.getY(), location.getZ()), (EnumDirection)mS.a((Class<? extends Enum>)EnumDirection.class, blockFace), new BlockPosition(location.getBlockX(), location.getBlockY(), location.getBlockZ()), false)));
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
        final List list = (List)packetContainer.getModifier().withType((Class)List.class).read(0);
        list.add(new Pair((Object)EnumItemSlot.fromName(enumWrappers$ItemSlot.name().toLowerCase()), (Object)CraftItemStack.asNMSCopy(itemStack)));
        packetContainer.getModifier().withType((Class)List.class).write(0, (Object)list);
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
        final PacketPlayOutEntityEquipment packetPlayOutEntityEquipment = new PacketPlayOutEntityEquipment(player.getEntityId(), (List)mZ.Mg);
        ms.a(packetPlayOutEntityEquipment, true);
        try (final PlayerChunkMap playerChunkMap = ((ChunkProviderServer)handle.getWorld().getChunkProvider()).playerChunkMap) {
            final PlayerChunkMap$EntityTracker playerChunkMap$EntityTracker = (PlayerChunkMap$EntityTracker)playerChunkMap.trackedEntities.get(handle.getId());
            if (playerChunkMap$EntityTracker != null) {
                playerChunkMap$EntityTracker.broadcastIncludingSelf((Packet)packetPlayOutEntityEquipment);
            }
        }
        catch (final IOException cause) {
            throw new RuntimeException(cause);
        }
    }
    
    @Override
    public void bb(final Player player) {
        final EntityPlayer handle = ((CraftPlayer)player).getHandle();
        final ArrayList list = new ArrayList();
        for (final EnumItemSlot enumItemSlot : EnumItemSlot.values()) {
            list.add(new Pair((Object)enumItemSlot, (Object)handle.getEquipment(enumItemSlot)));
        }
        final PacketPlayOutEntityEquipment packetPlayOutEntityEquipment = new PacketPlayOutEntityEquipment(player.getEntityId(), (List)list);
        try (final PlayerChunkMap playerChunkMap = ((ChunkProviderServer)handle.getWorld().getChunkProvider()).playerChunkMap) {
            final PlayerChunkMap$EntityTracker playerChunkMap$EntityTracker = (PlayerChunkMap$EntityTracker)playerChunkMap.trackedEntities.get(handle.getId());
            if (playerChunkMap$EntityTracker != null) {
                playerChunkMap$EntityTracker.broadcastIncludingSelf((Packet)packetPlayOutEntityEquipment);
            }
        }
        catch (final IOException cause) {
            throw new RuntimeException(cause);
        }
    }
    
    static {
        mZ.Mh = CraftMagicNumbers.getItem(Material.AIR).createItemStack();
        mZ.Mg = new ArrayList<Pair<EnumItemSlot, ItemStack>>();
        final EnumItemSlot[] values = EnumItemSlot.values();
        for (int length = values.length, i = 0; i < length; ++i) {
            mZ.Mg.add((Pair<EnumItemSlot, ItemStack>)new Pair((Object)values[i], (Object)mZ.Mh));
        }
    }
}
