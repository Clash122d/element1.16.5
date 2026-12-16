// 
// Decompiled by Procyon v0.6.0
// 

package fr.mrmicky.fastparticle;

import org.bukkit.material.MaterialData;
import org.bukkit.inventory.ItemStack;
import org.bukkit.entity.Player;
import org.bukkit.World;
import org.bukkit.Color;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Constructor;

class ParticleSenderLegacy implements ParticleSender
{
    private static final boolean SERVER_IS_1_8;
    private static final Constructor<?> PACKET_PARTICLE;
    private static final Class<?> ENUM_PARTICLE;
    private static final Method WORLD_GET_HANDLE;
    private static final Method WORLD_SEND_PARTICLE;
    private static final Method PLAYER_GET_HANDLE;
    private static final Field PLAYER_CONNECTION;
    private static final Method SEND_PACKET;
    private static final int[] EMPTY;
    
    @Override
    public void spawnParticle(final Object receiver, final ParticleType particle, final double x, final double y, final double z, int count, double offsetX, double offsetY, double offsetZ, double extra, final Object data) {
        try {
            final int[] datas = this.toData(particle, data);
            if (data instanceof Color && particle.getDataType() == Color.class) {
                final Color color = (Color)data;
                count = 0;
                offsetX = this.color(color.getRed());
                offsetY = this.color(color.getGreen());
                offsetZ = this.color(color.getBlue());
                extra = 1.0;
            }
            if (receiver instanceof World) {
                final Object worldServer = ParticleSenderLegacy.WORLD_GET_HANDLE.invoke(receiver, new Object[0]);
                if (ParticleSenderLegacy.SERVER_IS_1_8) {
                    ParticleSenderLegacy.WORLD_SEND_PARTICLE.invoke(worldServer, null, this.getEnumParticle(particle), true, x, y, z, count, offsetX, offsetY, offsetZ, extra, datas);
                }
                else {
                    final String particleName = particle.getLegacyName() + ((datas.length != 2) ? "" : ("_" + datas[0] + "_" + datas[1]));
                    ParticleSenderLegacy.WORLD_SEND_PARTICLE.invoke(worldServer, particleName, x, y, z, count, offsetX, offsetY, offsetZ, extra);
                }
            }
            else if (receiver instanceof Player) {
                Object packet;
                if (ParticleSenderLegacy.SERVER_IS_1_8) {
                    packet = ParticleSenderLegacy.PACKET_PARTICLE.newInstance(this.getEnumParticle(particle), true, (float)x, (float)y, (float)z, (float)offsetX, (float)offsetY, (float)offsetZ, (float)extra, count, datas);
                }
                else {
                    final String particleName = particle.getLegacyName() + ((datas.length != 2) ? "" : ("_" + datas[0] + "_" + datas[1]));
                    packet = ParticleSenderLegacy.PACKET_PARTICLE.newInstance(particleName, (float)x, (float)y, (float)z, (float)offsetX, (float)offsetY, (float)offsetZ, (float)extra, count);
                }
                final Object entityPlayer = ParticleSenderLegacy.PLAYER_GET_HANDLE.invoke(receiver, new Object[0]);
                final Object playerConnection = ParticleSenderLegacy.PLAYER_CONNECTION.get(entityPlayer);
                ParticleSenderLegacy.SEND_PACKET.invoke(playerConnection, packet);
            }
        }
        catch (final ReflectiveOperationException e) {
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public boolean isValidData(final Object particle, final Object data) {
        return true;
    }
    
    @Override
    public Object getParticle(final ParticleType particle) {
        if (!ParticleSenderLegacy.SERVER_IS_1_8) {
            return particle.getLegacyName();
        }
        try {
            return this.getEnumParticle(particle);
        }
        catch (final IllegalArgumentException e) {
            return null;
        }
    }
    
    private Object getEnumParticle(final ParticleType particleType) {
        return FastReflection.enumValueOf(ParticleSenderLegacy.ENUM_PARTICLE, particleType.toString());
    }
    
    private int[] toData(final ParticleType particle, final Object data) {
        final Class<?> dataType = particle.getDataType();
        if (dataType == ItemStack.class) {
            if (!(data instanceof ItemStack)) {
                return ParticleSenderLegacy.SERVER_IS_1_8 ? new int[2] : new int[] { 1, 0 };
            }
            final ItemStack itemStack = (ItemStack)data;
            return new int[] { itemStack.getType().getId(), itemStack.getDurability() };
        }
        else {
            if (dataType != MaterialData.class) {
                return ParticleSenderLegacy.EMPTY;
            }
            if (!(data instanceof MaterialData)) {
                return ParticleSenderLegacy.SERVER_IS_1_8 ? new int[] { 0 } : new int[] { 1, 0 };
            }
            final MaterialData materialData = (MaterialData)data;
            if (ParticleSenderLegacy.SERVER_IS_1_8) {
                return new int[] { materialData.getItemType().getId() + (materialData.getData() << 12) };
            }
            return new int[] { materialData.getItemType().getId(), materialData.getData() };
        }
    }
    
    static {
        EMPTY = new int[0];
        ENUM_PARTICLE = FastReflection.nmsOptionalClass("EnumParticle").orElse(null);
        SERVER_IS_1_8 = (ParticleSenderLegacy.ENUM_PARTICLE != null);
        try {
            final Class<?> packetParticleClass = FastReflection.nmsClass("PacketPlayOutWorldParticles");
            final Class<?> playerClass = FastReflection.nmsClass("EntityPlayer");
            final Class<?> playerConnectionClass = FastReflection.nmsClass("PlayerConnection");
            final Class<?> worldClass = FastReflection.nmsClass("WorldServer");
            final Class<?> entityPlayerClass = FastReflection.nmsClass("EntityPlayer");
            final Class<?> craftPlayerClass = FastReflection.obcClass("entity.CraftPlayer");
            final Class<?> craftWorldClass = FastReflection.obcClass("CraftWorld");
            if (ParticleSenderLegacy.SERVER_IS_1_8) {
                PACKET_PARTICLE = packetParticleClass.getConstructor(ParticleSenderLegacy.ENUM_PARTICLE, Boolean.TYPE, Float.TYPE, Float.TYPE, Float.TYPE, Float.TYPE, Float.TYPE, Float.TYPE, Float.TYPE, Integer.TYPE, int[].class);
                WORLD_SEND_PARTICLE = worldClass.getDeclaredMethod("sendParticles", entityPlayerClass, ParticleSenderLegacy.ENUM_PARTICLE, Boolean.TYPE, Double.TYPE, Double.TYPE, Double.TYPE, Integer.TYPE, Double.TYPE, Double.TYPE, Double.TYPE, Double.TYPE, int[].class);
            }
            else {
                PACKET_PARTICLE = packetParticleClass.getConstructor(String.class, Float.TYPE, Float.TYPE, Float.TYPE, Float.TYPE, Float.TYPE, Float.TYPE, Float.TYPE, Integer.TYPE);
                WORLD_SEND_PARTICLE = worldClass.getDeclaredMethod("a", String.class, Double.TYPE, Double.TYPE, Double.TYPE, Integer.TYPE, Double.TYPE, Double.TYPE, Double.TYPE, Double.TYPE);
            }
            WORLD_GET_HANDLE = craftWorldClass.getDeclaredMethod("getHandle", (Class<?>[])new Class[0]);
            PLAYER_GET_HANDLE = craftPlayerClass.getDeclaredMethod("getHandle", (Class<?>[])new Class[0]);
            PLAYER_CONNECTION = playerClass.getField("playerConnection");
            SEND_PACKET = playerConnectionClass.getMethod("sendPacket", FastReflection.nmsClass("Packet"));
        }
        catch (final ReflectiveOperationException e) {
            throw new ExceptionInInitializerError(e);
        }
    }
}
