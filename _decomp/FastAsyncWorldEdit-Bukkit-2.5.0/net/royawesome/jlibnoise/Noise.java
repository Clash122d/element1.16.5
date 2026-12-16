// 
// Decompiled by Procyon v0.6.0
// 

package net.royawesome.jlibnoise;

public class Noise
{
    public static final int X_NOISE_GEN = 1619;
    public static final int Y_NOISE_GEN = 31337;
    public static final int Z_NOISE_GEN = 6971;
    public static final int SEED_NOISE_GEN = 1013;
    public static final int SHIFT_NOISE_GEN = 8;
    
    public static double GradientCoherentNoise3D(final double x, final double y, final double z, final int seed, final NoiseQuality quality) {
        final int x2 = (x > 0.0) ? ((int)x) : ((int)x - 1);
        final int x3 = x2 + 1;
        final int y2 = (y > 0.0) ? ((int)y) : ((int)y - 1);
        final int y3 = y2 + 1;
        final int z2 = (z > 0.0) ? ((int)z) : ((int)z - 1);
        final int z3 = z2 + 1;
        double xs;
        double ys;
        double zs;
        if (quality == NoiseQuality.FAST) {
            xs = x - x2;
            ys = y - y2;
            zs = z - z2;
        }
        else if (quality == NoiseQuality.STANDARD) {
            xs = Utils.SCurve3(x - x2);
            ys = Utils.SCurve3(y - y2);
            zs = Utils.SCurve3(z - z2);
        }
        else {
            xs = Utils.SCurve5(x - x2);
            ys = Utils.SCurve5(y - y2);
            zs = Utils.SCurve5(z - z2);
        }
        double n0 = GradientNoise3D(x, y, z, x2, y2, z2, seed);
        double n2 = GradientNoise3D(x, y, z, x3, y2, z2, seed);
        double ix0 = Utils.LinearInterp(n0, n2, xs);
        n0 = GradientNoise3D(x, y, z, x2, y3, z2, seed);
        n2 = GradientNoise3D(x, y, z, x3, y3, z2, seed);
        double ix2 = Utils.LinearInterp(n0, n2, xs);
        final double iy0 = Utils.LinearInterp(ix0, ix2, ys);
        n0 = GradientNoise3D(x, y, z, x2, y2, z3, seed);
        n2 = GradientNoise3D(x, y, z, x3, y2, z3, seed);
        ix0 = Utils.LinearInterp(n0, n2, xs);
        n0 = GradientNoise3D(x, y, z, x2, y3, z3, seed);
        n2 = GradientNoise3D(x, y, z, x3, y3, z3, seed);
        ix2 = Utils.LinearInterp(n0, n2, xs);
        final double iy2 = Utils.LinearInterp(ix0, ix2, ys);
        return Utils.LinearInterp(iy0, iy2, zs);
    }
    
    public static double GradientNoise3D(final double fx, final double fy, final double fz, final int ix, final int iy, final int iz, final int seed) {
        int vectorIndex = 1619 * ix + 31337 * iy + 6971 * iz + 1013 * seed;
        vectorIndex ^= vectorIndex >> 8;
        vectorIndex &= 0xFF;
        final double xvGradient = Utils.RandomVectors[vectorIndex << 2];
        final double yvGradient = Utils.RandomVectors[(vectorIndex << 2) + 1];
        final double zvGradient = Utils.RandomVectors[(vectorIndex << 2) + 2];
        final double xvPoint = fx - ix;
        final double yvPoint = fy - iy;
        final double zvPoint = fz - iz;
        return (xvGradient * xvPoint + yvGradient * yvPoint + zvGradient * zvPoint) * 2.12;
    }
    
    public static int IntValueNoise3D(final int x, final int y, final int z, final int seed) {
        int n = 1619 * x + 31337 * y + 6971 * z + 1013 * seed & Integer.MAX_VALUE;
        n ^= n >> 13;
        return n * (n * n * 60493 + 19990303) + 1376312589 & Integer.MAX_VALUE;
    }
    
    public static double ValueCoherentNoise3D(final double x, final double y, final double z, final int seed, final NoiseQuality quality) {
        final int x2 = (x > 0.0) ? ((int)x) : ((int)x - 1);
        final int x3 = x2 + 1;
        final int y2 = (y > 0.0) ? ((int)y) : ((int)y - 1);
        final int y3 = y2 + 1;
        final int z2 = (z > 0.0) ? ((int)z) : ((int)z - 1);
        final int z3 = z2 + 1;
        double xs;
        double ys;
        double zs;
        if (quality == NoiseQuality.FAST) {
            xs = x - x2;
            ys = y - y2;
            zs = z - z2;
        }
        else if (quality == NoiseQuality.STANDARD) {
            xs = Utils.SCurve3(x - x2);
            ys = Utils.SCurve3(y - y2);
            zs = Utils.SCurve3(z - z2);
        }
        else {
            xs = Utils.SCurve5(x - x2);
            ys = Utils.SCurve5(y - y2);
            zs = Utils.SCurve5(z - z2);
        }
        double n0 = ValueNoise3D(x2, y2, z2, seed);
        double n2 = ValueNoise3D(x3, y2, z2, seed);
        double ix0 = Utils.LinearInterp(n0, n2, xs);
        n0 = ValueNoise3D(x2, y3, z2, seed);
        n2 = ValueNoise3D(x3, y3, z2, seed);
        double ix2 = Utils.LinearInterp(n0, n2, xs);
        final double iy0 = Utils.LinearInterp(ix0, ix2, ys);
        n0 = ValueNoise3D(x2, y2, z3, seed);
        n2 = ValueNoise3D(x3, y2, z3, seed);
        ix0 = Utils.LinearInterp(n0, n2, xs);
        n0 = ValueNoise3D(x2, y3, z3, seed);
        n2 = ValueNoise3D(x3, y3, z3, seed);
        ix2 = Utils.LinearInterp(n0, n2, xs);
        final double iy2 = Utils.LinearInterp(ix0, ix2, ys);
        return Utils.LinearInterp(iy0, iy2, zs);
    }
    
    public static double ValueNoise3D(final int x, final int y, final int z, final int seed) {
        return 1.0 - IntValueNoise3D(x, y, z, seed) / 1.073741824E9;
    }
}
