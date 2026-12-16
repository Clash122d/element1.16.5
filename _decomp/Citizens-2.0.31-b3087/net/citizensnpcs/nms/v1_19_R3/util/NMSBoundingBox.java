// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_19_R3.util;

import java.util.function.Supplier;
import net.citizensnpcs.api.npc.NPC;
import net.minecraft.world.phys.AxisAlignedBB;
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
        return new BoundingBox(bb.a, bb.b, bb.c, bb.d, bb.e, bb.f);
    }
}
