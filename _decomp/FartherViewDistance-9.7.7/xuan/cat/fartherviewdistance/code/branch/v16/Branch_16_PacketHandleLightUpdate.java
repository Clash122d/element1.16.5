// 
// Decompiled by Procyon v0.6.0
// 

package xuan.cat.fartherviewdistance.code.branch.v16;

import java.util.ArrayList;
import com.google.common.collect.Lists;
import net.minecraft.server.v1_16_R3.PacketPlayOutLightUpdate;
import java.lang.reflect.Field;

public final class Branch_16_PacketHandleLightUpdate
{
    private Field field_positionX;
    private Field field_positionZ;
    private Field field_skyMask;
    private Field field_blockMask;
    private Field field_emptySkyMask;
    private Field field_emptyBlockMask;
    private Field field_skyArrays;
    private Field field_blockArrays;
    private Field field_trustEdges;
    private Field field_cleaner1;
    private Field field_cleaner2;
    
    public Branch_16_PacketHandleLightUpdate() {
        this.field_positionX = null;
        this.field_positionZ = null;
        this.field_skyMask = null;
        this.field_blockMask = null;
        this.field_emptySkyMask = null;
        this.field_emptyBlockMask = null;
        this.field_skyArrays = null;
        this.field_blockArrays = null;
        this.field_trustEdges = null;
        this.field_cleaner1 = null;
        this.field_cleaner2 = null;
        try {
            final Class<PacketPlayOutLightUpdate> atClass = PacketPlayOutLightUpdate.class;
            this.field_positionX = atClass.getDeclaredField("a");
            this.field_positionZ = atClass.getDeclaredField("b");
            this.field_skyMask = atClass.getDeclaredField("c");
            this.field_blockMask = atClass.getDeclaredField("d");
            this.field_emptySkyMask = atClass.getDeclaredField("e");
            this.field_emptyBlockMask = atClass.getDeclaredField("f");
            this.field_skyArrays = atClass.getDeclaredField("g");
            this.field_blockArrays = atClass.getDeclaredField("h");
            this.field_trustEdges = atClass.getDeclaredField("i");
            this.field_positionX.setAccessible(true);
            this.field_positionZ.setAccessible(true);
            this.field_skyMask.setAccessible(true);
            this.field_blockMask.setAccessible(true);
            this.field_emptySkyMask.setAccessible(true);
            this.field_emptyBlockMask.setAccessible(true);
            this.field_skyArrays.setAccessible(true);
            this.field_blockArrays.setAccessible(true);
            this.field_trustEdges.setAccessible(true);
            try {
                this.field_cleaner1 = atClass.getDeclaredField("cleaner1");
                this.field_cleaner2 = atClass.getDeclaredField("cleaner2");
                this.field_cleaner1.setAccessible(true);
                this.field_cleaner2.setAccessible(true);
            }
            catch (final Exception ex) {}
        }
        catch (final Exception exception) {
            exception.printStackTrace();
        }
    }
    
    public PacketPlayOutLightUpdate createLightUpdatePacket(final int chunkX, final int chunkZ, final Branch_16_ChunkLight light) {
        try {
            final PacketPlayOutLightUpdate packet = new PacketPlayOutLightUpdate();
            final ArrayList<byte[]> skyArrays = Lists.newArrayList();
            final ArrayList<byte[]> blockArrays = Lists.newArrayList();
            int skyMask = 0;
            int blockMask = 0;
            int emptySkyMask = 0;
            int emptyBlockMask = 0;
            for (int sectionY = 0; sectionY < 18; ++sectionY) {
                final byte[] skyLight = light.getSkyLights()[sectionY];
                final byte[] blockLight = light.getBlockLights()[sectionY];
                if (skyLight != Branch_16_ChunkLight.EMPTY) {
                    if (skyLight == null) {
                        emptySkyMask |= 1 << sectionY;
                    }
                    else {
                        skyMask |= 1 << sectionY;
                        skyArrays.add(skyLight);
                    }
                }
                if (blockLight != Branch_16_ChunkLight.EMPTY) {
                    if (blockLight == null) {
                        emptyBlockMask |= 1 << sectionY;
                    }
                    else {
                        blockMask |= 1 << sectionY;
                        blockArrays.add(blockLight);
                    }
                }
            }
            this.field_positionX.setInt(packet, chunkX);
            this.field_positionZ.setInt(packet, chunkZ);
            this.field_skyMask.setInt(packet, skyMask);
            this.field_blockMask.setInt(packet, blockMask);
            this.field_emptySkyMask.setInt(packet, emptySkyMask);
            this.field_emptyBlockMask.setInt(packet, emptyBlockMask);
            this.field_skyArrays.set(packet, skyArrays);
            this.field_blockArrays.set(packet, blockArrays);
            this.field_trustEdges.setBoolean(packet, true);
            if (this.field_cleaner1 != null) {
                this.field_cleaner1.set(packet, () -> {});
            }
            if (this.field_cleaner2 != null) {
                this.field_cleaner2.set(packet, () -> {});
            }
            return packet;
        }
        catch (final Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }
}
