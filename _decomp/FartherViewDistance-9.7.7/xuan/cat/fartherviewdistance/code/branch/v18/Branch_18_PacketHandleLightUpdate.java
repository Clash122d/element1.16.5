// 
// Decompiled by Procyon v0.6.0
// 

package xuan.cat.fartherviewdistance.code.branch.v18;

import java.util.List;
import java.util.Collection;
import java.util.BitSet;
import java.util.ArrayList;
import net.minecraft.network.PacketDataSerializer;

public final class Branch_18_PacketHandleLightUpdate
{
    public void write(final PacketDataSerializer serializer, final Branch_18_ChunkLight light, final boolean trustEdges) {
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
        serializer.writeBoolean(trustEdges);
        serializer.a(notSkyEmpty);
        serializer.a(notBlockEmpty);
        serializer.a(isSkyEmpty);
        serializer.a(isBlockEmpty);
        serializer.a((Collection)dataSky, PacketDataSerializer::a);
        serializer.a((Collection)dataBlock, PacketDataSerializer::a);
    }
    
    private static void saveBitSet(final byte[][] nibbleArrays, final int index, final BitSet notEmpty, final BitSet isEmpty, final List<byte[]> list) {
        final byte[] nibbleArray = nibbleArrays[index];
        if (nibbleArray != Branch_18_ChunkLight.EMPTY) {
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
