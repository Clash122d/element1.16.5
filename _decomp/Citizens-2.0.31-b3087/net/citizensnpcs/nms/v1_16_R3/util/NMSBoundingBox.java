// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_16_R3.util;

import java.util.function.Supplier;
import net.citizensnpcs.api.npc.NPC;
import net.minecraft.server.v1_16_R3.AxisAlignedBB;
import net.citizensnpcs.api.util.BoundingBox;

public class NMSBoundingBox
{
    private NMSBoundingBox() {
    }
    
    public static AxisAlignedBB convert(final BoundingBox box) {
        return new AxisAlignedBB(box.minX, box.minY, box.minZ, box.maxX, box.maxY, box.maxZ);
    }
    
    public static AxisAlignedBB makeBB(final NPC npc, final AxisAlignedBB def) {
        return (npc == null || !npc.data().has(NPC.Metadata.BOUNDING_BOX_FUNCTION)) ? def : convert(npc.data().get(NPC.Metadata.BOUNDING_BOX_FUNCTION).get());
    }
    
    public static BoundingBox wrap(final AxisAlignedBB bb) {
        double minX = 0.0;
        double minY = 0.0;
        double minZ = 0.0;
        double maxX = 0.0;
        double maxY = 0.0;
        double maxZ = 0.0;
        minX = bb.minX;
        minY = bb.minY;
        minZ = bb.minZ;
        maxX = bb.maxX;
        maxY = bb.maxY;
        maxZ = bb.maxZ;
        return new BoundingBox(minX, minY, minZ, maxX, maxY, maxZ);
    }
}
