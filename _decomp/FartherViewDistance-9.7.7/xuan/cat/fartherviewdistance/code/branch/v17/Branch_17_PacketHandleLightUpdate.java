// 
// Decompiled by Procyon v0.6.0
// 

package xuan.cat.fartherviewdistance.code.branch.v17;

import java.util.List;
import java.util.Collection;
import java.util.BitSet;
import java.util.ArrayList;
import net.minecraft.network.PacketDataSerializer;
import io.netty.buffer.Unpooled;
import java.util.function.Consumer;
import net.minecraft.network.protocol.game.PacketPlayOutLightUpdate;
import java.lang.reflect.Field;

public final class Branch_17_PacketHandleLightUpdate
{
    private Field field_cleaner1;
    private Field field_cleaner2;
    
    public Branch_17_PacketHandleLightUpdate() {
        this.field_cleaner1 = null;
        this.field_cleaner2 = null;
        final Class<PacketPlayOutLightUpdate> atClass = PacketPlayOutLightUpdate.class;
        try {
            this.field_cleaner1 = atClass.getDeclaredField("cleaner1");
            this.field_cleaner2 = atClass.getDeclaredField("cleaner2");
            this.field_cleaner1.setAccessible(true);
            this.field_cleaner2.setAccessible(true);
        }
        catch (final Exception ex) {}
    }
    
    public PacketPlayOutLightUpdate createLightUpdatePacket(final int chunkX, final int chunkZ, final Branch_17_ChunkLight light, final boolean trustEdges, final Consumer<Integer> consumeTraffic) {
        final PacketDataSerializer serializer = new PacketDataSerializer(Unpooled.buffer().writerIndex(0));
        final List<byte[]> dataSky = new ArrayList<byte[]>();
        final List<byte[]> dataBlock = new ArrayList<byte[]>();
        final BitSet notSkyEmpty = new BitSet();
        final BitSet notBlockEmpty = new BitSet();
        final BitSet isSkyEmpty = new BitSet();
        final BitSet isBlockEmpty = new BitSet();
        for (int index = 0; index < light.getArrayLength(); ++index) {
            saveBitSet(light.getSkyLights(), index, notSkyEmpty, isSkyEmpty, dataSky);
            saveBitSet(light.getBlockLights(), index, notBlockEmpty, isBlockEmpty, dataBlock);
        }
        serializer.d(chunkX);
        serializer.d(chunkZ);
        serializer.writeBoolean(trustEdges);
        serializer.a(notSkyEmpty);
        serializer.a(notBlockEmpty);
        serializer.a(isSkyEmpty);
        serializer.a(isBlockEmpty);
        serializer.a((Collection)dataSky, PacketDataSerializer::a);
        serializer.a((Collection)dataBlock, PacketDataSerializer::a);
        consumeTraffic.accept(serializer.readableBytes());
        final PacketPlayOutLightUpdate packet = new PacketPlayOutLightUpdate(serializer);
        try {
            if (this.field_cleaner1 != null) {
                this.field_cleaner1.set(packet, () -> {});
            }
            if (this.field_cleaner2 != null) {
                this.field_cleaner2.set(packet, () -> {});
            }
        }
        catch (final Exception exception) {
            exception.printStackTrace();
        }
        return packet;
    }
    
    private static void saveBitSet(final byte[][] nibbleArrays, final int index, final BitSet notEmpty, final BitSet isEmpty, final List<byte[]> list) {
        final byte[] nibbleArray = nibbleArrays[index];
        if (nibbleArray != Branch_17_ChunkLight.EMPTY) {
            if (nibbleArray == null) {
                isEmpty.set(index);
            }
            else {
                notEmpty.set(index);
                list.add(nibbleArray);
            }
        }
    }
}
