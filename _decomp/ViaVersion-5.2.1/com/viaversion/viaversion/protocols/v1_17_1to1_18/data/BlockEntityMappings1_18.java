// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_17_1to1_18.data;

import java.util.Arrays;
import com.viaversion.viaversion.protocols.v1_17_1to1_18.Protocol1_17_1To1_18;

public final class BlockEntityMappings1_18
{
    private static final int[] IDS;
    
    public static int newId(final int id) {
        final int newId;
        if (id < 0 || id > BlockEntityMappings1_18.IDS.length || (newId = BlockEntityMappings1_18.IDS[id]) == -1) {
            Protocol1_17_1To1_18.LOGGER.warning("Received out of bounds block entity id: " + id);
            return -1;
        }
        return newId;
    }
    
    public static int[] getIds() {
        return BlockEntityMappings1_18.IDS;
    }
    
    static {
        Arrays.fill(IDS = new int[14], -1);
        BlockEntityMappings1_18.IDS[1] = 8;
        BlockEntityMappings1_18.IDS[2] = 21;
        BlockEntityMappings1_18.IDS[3] = 13;
        BlockEntityMappings1_18.IDS[4] = 14;
        BlockEntityMappings1_18.IDS[5] = 24;
        BlockEntityMappings1_18.IDS[6] = 18;
        BlockEntityMappings1_18.IDS[7] = 19;
        BlockEntityMappings1_18.IDS[8] = 20;
        BlockEntityMappings1_18.IDS[9] = 7;
        BlockEntityMappings1_18.IDS[10] = 22;
        BlockEntityMappings1_18.IDS[11] = 23;
        BlockEntityMappings1_18.IDS[12] = 30;
        BlockEntityMappings1_18.IDS[13] = 31;
    }
}
