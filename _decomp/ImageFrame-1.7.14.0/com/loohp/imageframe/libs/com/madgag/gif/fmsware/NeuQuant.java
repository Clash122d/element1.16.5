// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.libs.com.madgag.gif.fmsware;

public class NeuQuant
{
    protected static final int netsize = 256;
    protected static final int prime1 = 499;
    protected static final int prime2 = 491;
    protected static final int prime3 = 487;
    protected static final int prime4 = 503;
    protected static final int minpicturebytes = 1509;
    protected static final int maxnetpos = 255;
    protected static final int netbiasshift = 4;
    protected static final int ncycles = 100;
    protected static final int intbiasshift = 16;
    protected static final int intbias = 65536;
    protected static final int gammashift = 10;
    protected static final int gamma = 1024;
    protected static final int betashift = 10;
    protected static final int beta = 64;
    protected static final int betagamma = 65536;
    protected static final int initrad = 32;
    protected static final int radiusbiasshift = 6;
    protected static final int radiusbias = 64;
    protected static final int initradius = 2048;
    protected static final int radiusdec = 30;
    protected static final int alphabiasshift = 10;
    protected static final int initalpha = 1024;
    protected int alphadec;
    protected static final int radbiasshift = 8;
    protected static final int radbias = 256;
    protected static final int alpharadbshift = 18;
    protected static final int alpharadbias = 262144;
    protected byte[] thepicture;
    protected int lengthcount;
    protected int samplefac;
    protected int[][] network;
    protected int[] netindex;
    protected int[] bias;
    protected int[] freq;
    protected int[] radpower;
    
    public NeuQuant(final byte[] thepic, final int len, final int sample) {
        this.netindex = new int[256];
        this.bias = new int[256];
        this.freq = new int[256];
        this.radpower = new int[32];
        this.thepicture = thepic;
        this.lengthcount = len;
        this.samplefac = sample;
        this.network = new int[256][];
        for (int i = 0; i < 256; ++i) {
            this.network[i] = new int[4];
            final int[] array;
            final int[] p = array = this.network[i];
            final int n = 0;
            final int[] array2 = p;
            final int n2 = 1;
            final int[] array3 = p;
            final int n3 = 2;
            final int n4 = (i << 12) / 256;
            array3[n3] = n4;
            array[n] = (array2[n2] = n4);
            this.freq[i] = 256;
            this.bias[i] = 0;
        }
    }
    
    public byte[] colorMap() {
        final byte[] map = new byte[768];
        final int[] index = new int[256];
        for (int i = 0; i < 256; ++i) {
            index[this.network[i][3]] = i;
        }
        int k = 0;
        for (int j = 0; j < 256; ++j) {
            final int l = index[j];
            map[k++] = (byte)this.network[l][0];
            map[k++] = (byte)this.network[l][1];
            map[k++] = (byte)this.network[l][2];
        }
        return map;
    }
    
    public void inxbuild() {
        int previouscol = 0;
        int startpos = 0;
        for (int i = 0; i < 256; ++i) {
            final int[] p = this.network[i];
            int smallpos = i;
            int smallval = p[1];
            for (int j = i + 1; j < 256; ++j) {
                final int[] q = this.network[j];
                if (q[1] < smallval) {
                    smallpos = j;
                    smallval = q[1];
                }
            }
            final int[] q = this.network[smallpos];
            if (i != smallpos) {
                int j = q[0];
                q[0] = p[0];
                p[0] = j;
                j = q[1];
                q[1] = p[1];
                p[1] = j;
                j = q[2];
                q[2] = p[2];
                p[2] = j;
                j = q[3];
                q[3] = p[3];
                p[3] = j;
            }
            if (smallval != previouscol) {
                this.netindex[previouscol] = startpos + i >> 1;
                for (int j = previouscol + 1; j < smallval; ++j) {
                    this.netindex[j] = i;
                }
                previouscol = smallval;
                startpos = i;
            }
        }
        this.netindex[previouscol] = startpos + 255 >> 1;
        for (int j = previouscol + 1; j < 256; ++j) {
            this.netindex[j] = 255;
        }
    }
    
    public void learn() {
        if (this.lengthcount < 1509) {
            this.samplefac = 1;
        }
        this.alphadec = 30 + (this.samplefac - 1) / 3;
        final byte[] p = this.thepicture;
        int pix = 0;
        final int lim = this.lengthcount;
        final int samplepixels = this.lengthcount / (3 * this.samplefac);
        int delta = samplepixels / 100;
        int alpha = 1024;
        int radius = 2048;
        int rad = radius >> 6;
        if (rad <= 1) {
            rad = 0;
        }
        for (int i = 0; i < rad; ++i) {
            this.radpower[i] = alpha * ((rad * rad - i * i) * 256 / (rad * rad));
        }
        int step;
        if (this.lengthcount < 1509) {
            step = 3;
        }
        else if (this.lengthcount % 499 != 0) {
            step = 1497;
        }
        else if (this.lengthcount % 491 != 0) {
            step = 1473;
        }
        else if (this.lengthcount % 487 != 0) {
            step = 1461;
        }
        else {
            step = 1509;
        }
        int i = 0;
        while (i < samplepixels) {
            final int b = (p[pix + 0] & 0xFF) << 4;
            final int g = (p[pix + 1] & 0xFF) << 4;
            final int r = (p[pix + 2] & 0xFF) << 4;
            int j = this.contest(b, g, r);
            this.altersingle(alpha, j, b, g, r);
            if (rad != 0) {
                this.alterneigh(rad, j, b, g, r);
            }
            pix += step;
            if (pix >= lim) {
                pix -= this.lengthcount;
            }
            ++i;
            if (delta == 0) {
                delta = 1;
            }
            if (i % delta == 0) {
                alpha -= alpha / this.alphadec;
                radius -= radius / 30;
                rad = radius >> 6;
                if (rad <= 1) {
                    rad = 0;
                }
                for (j = 0; j < rad; ++j) {
                    this.radpower[j] = alpha * ((rad * rad - j * j) * 256 / (rad * rad));
                }
            }
        }
    }
    
    public int map(final int b, final int g, final int r) {
        int bestd = 1000;
        int best = -1;
        int i = this.netindex[g];
        int j = i - 1;
        while (i < 256 || j >= 0) {
            if (i < 256) {
                final int[] p = this.network[i];
                int dist = p[1] - g;
                if (dist >= bestd) {
                    i = 256;
                }
                else {
                    ++i;
                    if (dist < 0) {
                        dist = -dist;
                    }
                    int a = p[0] - b;
                    if (a < 0) {
                        a = -a;
                    }
                    dist += a;
                    if (dist < bestd) {
                        a = p[2] - r;
                        if (a < 0) {
                            a = -a;
                        }
                        dist += a;
                        if (dist < bestd) {
                            bestd = dist;
                            best = p[3];
                        }
                    }
                }
            }
            if (j >= 0) {
                final int[] p = this.network[j];
                int dist = g - p[1];
                if (dist >= bestd) {
                    j = -1;
                }
                else {
                    --j;
                    if (dist < 0) {
                        dist = -dist;
                    }
                    int a = p[0] - b;
                    if (a < 0) {
                        a = -a;
                    }
                    dist += a;
                    if (dist >= bestd) {
                        continue;
                    }
                    a = p[2] - r;
                    if (a < 0) {
                        a = -a;
                    }
                    dist += a;
                    if (dist >= bestd) {
                        continue;
                    }
                    bestd = dist;
                    best = p[3];
                }
            }
        }
        return best;
    }
    
    public byte[] process() {
        this.learn();
        this.unbiasnet();
        this.inxbuild();
        return this.colorMap();
    }
    
    public void unbiasnet() {
        for (int i = 0; i < 256; ++i) {
            final int[] array = this.network[i];
            final int n = 0;
            array[n] >>= 4;
            final int[] array2 = this.network[i];
            final int n2 = 1;
            array2[n2] >>= 4;
            final int[] array3 = this.network[i];
            final int n3 = 2;
            array3[n3] >>= 4;
            this.network[i][3] = i;
        }
    }
    
    protected void alterneigh(final int rad, final int i, final int b, final int g, final int r) {
        int lo = i - rad;
        if (lo < -1) {
            lo = -1;
        }
        int hi = i + rad;
        if (hi > 256) {
            hi = 256;
        }
        int j = i + 1;
        int k = i - 1;
        int m = 1;
        while (j < hi || k > lo) {
            final int a = this.radpower[m++];
            if (j < hi) {
                final int[] p = this.network[j++];
                try {
                    final int[] array = p;
                    final int n = 0;
                    array[n] -= a * (p[0] - b) / 262144;
                    final int[] array2 = p;
                    final int n2 = 1;
                    array2[n2] -= a * (p[1] - g) / 262144;
                    final int[] array3 = p;
                    final int n3 = 2;
                    array3[n3] -= a * (p[2] - r) / 262144;
                }
                catch (final Exception ex) {}
            }
            if (k > lo) {
                final int[] p = this.network[k--];
                try {
                    final int[] array4 = p;
                    final int n4 = 0;
                    array4[n4] -= a * (p[0] - b) / 262144;
                    final int[] array5 = p;
                    final int n5 = 1;
                    array5[n5] -= a * (p[1] - g) / 262144;
                    final int[] array6 = p;
                    final int n6 = 2;
                    array6[n6] -= a * (p[2] - r) / 262144;
                }
                catch (final Exception ex2) {}
            }
        }
    }
    
    protected void altersingle(final int alpha, final int i, final int b, final int g, final int r) {
        final int[] array;
        final int[] n = array = this.network[i];
        final int n2 = 0;
        array[n2] -= alpha * (n[0] - b) / 1024;
        final int[] array2 = n;
        final int n3 = 1;
        array2[n3] -= alpha * (n[1] - g) / 1024;
        final int[] array3 = n;
        final int n4 = 2;
        array3[n4] -= alpha * (n[2] - r) / 1024;
    }
    
    protected int contest(final int b, final int g, final int r) {
        int bestbiasd;
        int bestd = bestbiasd = Integer.MAX_VALUE;
        int bestbiaspos;
        int bestpos = bestbiaspos = -1;
        for (int i = 0; i < 256; ++i) {
            final int[] n = this.network[i];
            int dist = n[0] - b;
            if (dist < 0) {
                dist = -dist;
            }
            int a = n[1] - g;
            if (a < 0) {
                a = -a;
            }
            dist += a;
            a = n[2] - r;
            if (a < 0) {
                a = -a;
            }
            dist += a;
            if (dist < bestd) {
                bestd = dist;
                bestpos = i;
            }
            final int biasdist = dist - (this.bias[i] >> 12);
            if (biasdist < bestbiasd) {
                bestbiasd = biasdist;
                bestbiaspos = i;
            }
            final int betafreq = this.freq[i] >> 10;
            final int[] freq = this.freq;
            final int n2 = i;
            freq[n2] -= betafreq;
            final int[] bias = this.bias;
            final int n3 = i;
            bias[n3] += betafreq << 10;
        }
        final int[] freq2 = this.freq;
        final int n4 = bestpos;
        freq2[n4] += 64;
        final int[] bias2 = this.bias;
        final int n5 = bestpos;
        bias2[n5] -= 65536;
        return bestbiaspos;
    }
}
