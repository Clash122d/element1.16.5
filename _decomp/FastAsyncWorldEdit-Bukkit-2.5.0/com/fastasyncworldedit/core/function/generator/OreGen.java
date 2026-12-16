// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.function.generator;

import com.sk89q.worldedit.WorldEditException;
import com.fastasyncworldedit.core.util.MathMan;
import com.sk89q.worldedit.math.BlockVector3;
import java.util.Random;
import com.fastasyncworldedit.core.math.MutableBlockVector3;
import com.sk89q.worldedit.function.mask.Mask;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.function.pattern.Pattern;

public class OreGen implements Resource
{
    private final int maxSize;
    private final double maxSizeO8;
    private final double maxSizeO16;
    private final double sizeInverse;
    private final int minY;
    private final int maxY;
    private final Pattern pattern;
    private final Extent extent;
    private final Mask mask;
    private final MutableBlockVector3 mutable;
    private final double ONE_2 = 0.5;
    private final double ONE_8 = 0.125;
    private final double ONE_16 = 0.0625;
    
    public OreGen(final Extent extent, final Mask mask, final Pattern pattern, final int size, final int minY, final int maxY) {
        this.mutable = new MutableBlockVector3();
        this.maxSize = size;
        this.maxSizeO8 = size * 0.125;
        this.maxSizeO16 = size * 0.0625;
        this.sizeInverse = 1.0 / size;
        this.minY = minY;
        this.maxY = maxY;
        this.mask = mask;
        this.pattern = pattern;
        this.extent = extent;
    }
    
    @Override
    public boolean spawn(final Random rand, final int x, final int z) throws WorldEditException {
        final int y = rand.nextInt(this.maxY - this.minY) + this.minY;
        if (!this.mask.test(this.mutable.setComponents(x, y, z))) {
            return false;
        }
        final double f = rand.nextDouble() * 3.141592653589793;
        final double so8 = this.maxSizeO8;
        final double sf = MathMan.sinInexact(f) * so8;
        final double cf = MathMan.cosInexact(f) * so8;
        final double d1 = x + sf;
        final double d2 = x - sf;
        final double d3 = z + cf;
        final double d4 = z - cf;
        final double d5 = y + rand.nextInt(3) - 2;
        final double d6 = y + rand.nextInt(3) - 2;
        final double xd = d2 - d1;
        final double yd = d6 - d5;
        final double zd = d4 - d3;
        double iFactor = 0.0;
        for (int i = 0; i < this.maxSize; ++i, iFactor += this.sizeInverse) {
            final double d7 = d1 + xd * iFactor;
            final double d8 = d5 + yd * iFactor;
            final double d9 = d3 + zd * iFactor;
            final double d10 = rand.nextDouble() * this.maxSizeO16;
            final double sif = MathMan.sinInexact(3.141592653589793 * iFactor);
            final double d11 = (sif + 1.0) * d10 + 1.0;
            final double d12 = (sif + 1.0) * d10 + 1.0;
            final double d11o2 = d11 * 0.5;
            final double d12o2 = d12 * 0.5;
            final int minX = MathMan.floorZero(d7 - d11o2);
            final int minY = Math.max(this.minY + 1, MathMan.floorZero(d8 - d12o2));
            final int minZ = MathMan.floorZero(d9 - d11o2);
            final int maxX = MathMan.floorZero(d7 + d11o2);
            final int maxY = Math.min(this.maxY, MathMan.floorZero(d8 + d12o2));
            final int maxZ = MathMan.floorZero(d9 + d11o2);
            final double id11o2 = 1.0 / d11o2;
            final double id12o2 = 1.0 / d12o2;
            for (int xx = minX; xx <= maxX; ++xx) {
                final double dx = (xx + 0.5 - d7) * id11o2;
                final double dx2 = dx * dx;
                if (dx2 < 1.0) {
                    this.mutable.mutX(xx);
                    for (int yy = minY; yy <= maxY; ++yy) {
                        final double dy = (yy + 0.5 - d8) * id12o2;
                        final double dxy2 = dx2 + dy * dy;
                        if (dxy2 < 1.0) {
                            this.mutable.mutY(yy);
                            for (int zz = minZ; zz <= maxZ; ++zz) {
                                this.mutable.mutZ(zz);
                                final double dz = (zz + 0.5 - d9) * id11o2;
                                final double dxyz2 = dxy2 + dz * dz;
                                if (dxyz2 < 1.0 && this.mask.test(this.mutable)) {
                                    this.pattern.apply(this.extent, this.mutable, this.mutable);
                                }
                            }
                        }
                    }
                }
            }
        }
        return true;
    }
}
