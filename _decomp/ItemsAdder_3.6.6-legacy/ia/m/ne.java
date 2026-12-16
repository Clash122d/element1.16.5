// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import net.minecraft.world.phys.MovingObjectPositionBlock;
import net.minecraft.world.phys.MovingObjectPosition$EnumMovingObjectType;
import net.minecraft.world.level.RayTrace;
import net.minecraft.world.level.RayTrace$FluidCollisionOption;
import net.minecraft.world.level.RayTrace$BlockCollisionOption;
import net.minecraft.world.phys.Vec3D;
import org.bukkit.craftbukkit.v1_20_R2.CraftWorld;
import org.bukkit.util.Vector;
import org.bukkit.Location;
import net.minecraft.world.phys.AxisAlignedBB;
import net.minecraft.util.MathHelper;
import org.bukkit.craftbukkit.v1_20_R2.entity.CraftEntity;
import net.minecraft.world.level.block.state.IBlockData;
import net.minecraft.world.level.World;
import net.minecraft.core.BlockPosition$MutableBlockPosition;
import java.util.HashSet;
import lonelibs.dev.lone.fastnbt.nms.Version;
import net.minecraft.world.entity.Entity;
import net.minecraft.core.BlockPosition;

@iS(type = nt.class, version = Version.v1_20_R2)
public class nE implements nt<BlockPosition, Entity>
{
    @Override
    public nv a(final Entity entity, final BlockPosition blockPosition, final BlockPosition blockPosition2, final HashSet set) {
        boolean b = true;
        final World dl = entity.dL();
        final BlockPosition$MutableBlockPosition blockPosition$MutableBlockPosition = new BlockPosition$MutableBlockPosition();
        if (dl.a(blockPosition, blockPosition2)) {
            for (int i = blockPosition.u(); i <= blockPosition2.u(); ++i) {
                for (int j = blockPosition.v(); j <= blockPosition2.v(); ++j) {
                    for (int k = blockPosition.w(); k <= blockPosition2.w(); ++k) {
                        blockPosition$MutableBlockPosition.d(i, j, k);
                        final IBlockData a_ = dl.a_((BlockPosition)blockPosition$MutableBlockPosition);
                        if (!a_.i()) {
                            b = false;
                            if (set.contains(a_.b())) {
                                return nv.MATCHED_BLOCK;
                            }
                        }
                    }
                }
            }
        }
        if (b) {
            return nv.NOTHING;
        }
        return nv.ANOTHER_BLOCK;
    }
    
    @Override
    public nv a(final org.bukkit.entity.Entity entity, final HashSet set) {
        final Entity handle = ((CraftEntity)entity).getHandle();
        final AxisAlignedBB cg = handle.cG();
        return this.a(handle, new BlockPosition(MathHelper.a(cg.a - 0.001), MathHelper.a(cg.b - 0.001), MathHelper.a(cg.c - 0.001)), new BlockPosition(MathHelper.a(cg.d + 0.001), MathHelper.a(cg.e + 0.001), MathHelper.a(cg.f + 0.001)), set);
    }
    
    @Override
    public nv b(final org.bukkit.entity.Entity entity, final HashSet set) {
        final Entity handle = ((CraftEntity)entity).getHandle();
        final AxisAlignedBB cg = handle.cG();
        return this.a(handle, new BlockPosition(MathHelper.a(cg.a + 0.001), MathHelper.a(cg.b + 0.001), MathHelper.a(cg.c + 0.001)), new BlockPosition(MathHelper.a(cg.d - 0.001), MathHelper.a(cg.e - 0.001), MathHelper.a(cg.f - 0.001)), set);
    }
    
    @Override
    public Vector a(final Location location, final Location location2, final boolean b) {
        final MovingObjectPositionBlock a = ((CraftWorld)location.getWorld()).getHandle().a(new RayTrace(new Vec3D(location.getX(), location.getY(), location.getZ()), new Vec3D(location2.getX(), location2.getY(), location2.getZ()), b ? RayTrace$BlockCollisionOption.a : RayTrace$BlockCollisionOption.b, RayTrace$FluidCollisionOption.c, (Entity)null));
        if (a.c() == MovingObjectPosition$EnumMovingObjectType.a) {
            return null;
        }
        return new Vector(a.e().c, a.e().d, a.e().e);
    }
}
