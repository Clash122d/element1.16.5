// 
// Decompiled by Procyon v0.6.0
// 

package net.royawesome.jlibnoise.module.source;

import net.royawesome.jlibnoise.MathHelper;
import net.royawesome.jlibnoise.Noise;
import net.royawesome.jlibnoise.module.Module;

public class Voronoi extends Module
{
    public static final double DEFAULT_VORONOI_DISPLACEMENT = 1.0;
    public static final double DEFAULT_VORONOI_FREQUENCY = 1.0;
    public static final int DEFAULT_VORONOI_SEED = 0;
    double displacement;
    boolean enableDistance;
    double frequency;
    int seed;
    
    public Voronoi() {
        super(0);
        this.displacement = 1.0;
        this.enableDistance = false;
        this.frequency = 1.0;
        this.seed = 0;
    }
    
    public double getDisplacement() {
        return this.displacement;
    }
    
    public void setDisplacement(final double displacement) {
        this.displacement = displacement;
    }
    
    public boolean isEnableDistance() {
        return this.enableDistance;
    }
    
    public void setEnableDistance(final boolean enableDistance) {
        this.enableDistance = enableDistance;
    }
    
    public double getFrequency() {
        return this.frequency;
    }
    
    public void setFrequency(final double frequency) {
        this.frequency = frequency;
    }
    
    public int getSeed() {
        return this.seed;
    }
    
    public void setSeed(final int seed) {
        this.seed = seed;
    }
    
    @Override
    public int GetSourceModuleCount() {
        return 0;
    }
    
    @Override
    public double GetValue(final double x, final double y, final double z) {
        double x2 = x;
        double y2 = y;
        double z2 = z;
        x2 *= this.frequency;
        y2 *= this.frequency;
        z2 *= this.frequency;
        final int xInt = (x2 > 0.0) ? ((int)x2) : ((int)x2 - 1);
        final int yInt = (y2 > 0.0) ? ((int)y2) : ((int)y2 - 1);
        final int zInt = (z2 > 0.0) ? ((int)z2) : ((int)z2 - 1);
        double minDist = 2.147483647E9;
        double xCandidate = 0.0;
        double yCandidate = 0.0;
        double zCandidate = 0.0;
        for (int zCur = zInt - 2; zCur <= zInt + 2; ++zCur) {
            for (int yCur = yInt - 2; yCur <= yInt + 2; ++yCur) {
                for (int xCur = xInt - 2; xCur <= xInt + 2; ++xCur) {
                    final double xPos = xCur + Noise.ValueNoise3D(xCur, yCur, zCur, this.seed);
                    final double yPos = yCur + Noise.ValueNoise3D(xCur, yCur, zCur, this.seed + 1);
                    final double zPos = zCur + Noise.ValueNoise3D(xCur, yCur, zCur, this.seed + 2);
                    final double xDist = xPos - x2;
                    final double yDist = yPos - y2;
                    final double zDist = zPos - z2;
                    final double dist = xDist * xDist + yDist * yDist + zDist * zDist;
                    if (dist < minDist) {
                        minDist = dist;
                        xCandidate = xPos;
                        yCandidate = yPos;
                        zCandidate = zPos;
                    }
                }
            }
        }
        double value;
        if (this.enableDistance) {
            final double xDist2 = xCandidate - x2;
            final double yDist2 = yCandidate - y2;
            final double zDist2 = zCandidate - z2;
            value = MathHelper.sqrt(xDist2 * xDist2 + yDist2 * yDist2 + zDist2 * zDist2) * 1.7320508075688772 - 1.0;
        }
        else {
            value = 0.0;
        }
        return value + this.displacement * Noise.ValueNoise3D(MathHelper.floor(xCandidate), MathHelper.floor(yCandidate), MathHelper.floor(zCandidate), this.seed);
    }
}
