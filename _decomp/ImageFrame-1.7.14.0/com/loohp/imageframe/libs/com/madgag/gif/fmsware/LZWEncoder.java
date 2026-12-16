// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.libs.com.madgag.gif.fmsware;

import java.io.IOException;
import java.io.OutputStream;

class LZWEncoder
{
    private static final int EOF = -1;
    private int imgW;
    private int imgH;
    private byte[] pixAry;
    private int initCodeSize;
    private int remaining;
    private int curPixel;
    static final int BITS = 12;
    static final int HSIZE = 5003;
    int n_bits;
    int maxbits;
    int maxcode;
    int maxmaxcode;
    int[] htab;
    int[] codetab;
    int hsize;
    int free_ent;
    boolean clear_flg;
    int g_init_bits;
    int ClearCode;
    int EOFCode;
    int cur_accum;
    int cur_bits;
    int[] masks;
    int a_count;
    byte[] accum;
    
    LZWEncoder(final int width, final int height, final byte[] pixels, final int color_depth) {
        this.maxbits = 12;
        this.maxmaxcode = 4096;
        this.htab = new int[5003];
        this.codetab = new int[5003];
        this.hsize = 5003;
        this.free_ent = 0;
        this.clear_flg = false;
        this.cur_accum = 0;
        this.cur_bits = 0;
        this.masks = new int[] { 0, 1, 3, 7, 15, 31, 63, 127, 255, 511, 1023, 2047, 4095, 8191, 16383, 32767, 65535 };
        this.accum = new byte[256];
        this.imgW = width;
        this.imgH = height;
        this.pixAry = pixels;
        this.initCodeSize = Math.max(2, color_depth);
    }
    
    void char_out(final byte c, final OutputStream outs) throws IOException {
        this.accum[this.a_count++] = c;
        if (this.a_count >= 254) {
            this.flush_char(outs);
        }
    }
    
    void cl_block(final OutputStream outs) throws IOException {
        this.cl_hash(this.hsize);
        this.free_ent = this.ClearCode + 2;
        this.clear_flg = true;
        this.output(this.ClearCode, outs);
    }
    
    void cl_hash(final int hsize) {
        for (int i = 0; i < hsize; ++i) {
            this.htab[i] = -1;
        }
    }
    
    void compress(final int init_bits, final OutputStream outs) throws IOException {
        this.g_init_bits = init_bits;
        this.clear_flg = false;
        this.n_bits = this.g_init_bits;
        this.maxcode = this.MAXCODE(this.n_bits);
        this.ClearCode = 1 << init_bits - 1;
        this.EOFCode = this.ClearCode + 1;
        this.free_ent = this.ClearCode + 2;
        this.a_count = 0;
        int ent = this.nextPixel();
        int hshift = 0;
        for (int fcode = this.hsize; fcode < 65536; fcode *= 2) {
            ++hshift;
        }
        hshift = 8 - hshift;
        final int hsize_reg = this.hsize;
        this.cl_hash(hsize_reg);
        this.output(this.ClearCode, outs);
        int c;
    Label_0122:
        while ((c = this.nextPixel()) != -1) {
            final int fcode = (c << this.maxbits) + ent;
            int i = c << hshift ^ ent;
            if (this.htab[i] == fcode) {
                ent = this.codetab[i];
            }
            else {
                if (this.htab[i] >= 0) {
                    int disp = hsize_reg - i;
                    if (i == 0) {
                        disp = 1;
                    }
                    do {
                        if ((i -= disp) < 0) {
                            i += hsize_reg;
                        }
                        if (this.htab[i] == fcode) {
                            ent = this.codetab[i];
                            continue Label_0122;
                        }
                    } while (this.htab[i] >= 0);
                }
                this.output(ent, outs);
                ent = c;
                if (this.free_ent < this.maxmaxcode) {
                    this.codetab[i] = this.free_ent++;
                    this.htab[i] = fcode;
                }
                else {
                    this.cl_block(outs);
                }
            }
        }
        this.output(ent, outs);
        this.output(this.EOFCode, outs);
    }
    
    void encode(final OutputStream os) throws IOException {
        os.write(this.initCodeSize);
        this.remaining = this.imgW * this.imgH;
        this.curPixel = 0;
        this.compress(this.initCodeSize + 1, os);
        os.write(0);
    }
    
    void flush_char(final OutputStream outs) throws IOException {
        if (this.a_count > 0) {
            outs.write(this.a_count);
            outs.write(this.accum, 0, this.a_count);
            this.a_count = 0;
        }
    }
    
    final int MAXCODE(final int n_bits) {
        return (1 << n_bits) - 1;
    }
    
    private int nextPixel() {
        if (this.remaining == 0) {
            return -1;
        }
        --this.remaining;
        final byte pix = this.pixAry[this.curPixel++];
        return pix & 0xFF;
    }
    
    void output(final int code, final OutputStream outs) throws IOException {
        this.cur_accum &= this.masks[this.cur_bits];
        if (this.cur_bits > 0) {
            this.cur_accum |= code << this.cur_bits;
        }
        else {
            this.cur_accum = code;
        }
        this.cur_bits += this.n_bits;
        while (this.cur_bits >= 8) {
            this.char_out((byte)(this.cur_accum & 0xFF), outs);
            this.cur_accum >>= 8;
            this.cur_bits -= 8;
        }
        if (this.free_ent > this.maxcode || this.clear_flg) {
            if (this.clear_flg) {
                final int g_init_bits = this.g_init_bits;
                this.n_bits = g_init_bits;
                this.maxcode = this.MAXCODE(g_init_bits);
                this.clear_flg = false;
            }
            else {
                ++this.n_bits;
                if (this.n_bits == this.maxbits) {
                    this.maxcode = this.maxmaxcode;
                }
                else {
                    this.maxcode = this.MAXCODE(this.n_bits);
                }
            }
        }
        if (code == this.EOFCode) {
            while (this.cur_bits > 0) {
                this.char_out((byte)(this.cur_accum & 0xFF), outs);
                this.cur_accum >>= 8;
                this.cur_bits -= 8;
            }
            this.flush_char(outs);
        }
    }
}
