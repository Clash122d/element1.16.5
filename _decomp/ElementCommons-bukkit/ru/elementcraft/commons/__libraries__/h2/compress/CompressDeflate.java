// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.compress;

import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import ru.elementcraft.commons.__libraries__.h2.mvstore.DataUtils;
import java.util.zip.Deflater;
import java.util.StringTokenizer;

public class CompressDeflate implements Compressor
{
    private int level;
    private int strategy;
    
    public CompressDeflate() {
        this.level = -1;
        this.strategy = 0;
    }
    
    @Override
    public void setOptions(final String str) {
        if (str == null) {
            return;
        }
        try {
            final StringTokenizer stringTokenizer = new StringTokenizer(str);
            while (stringTokenizer.hasMoreElements()) {
                final String nextToken = stringTokenizer.nextToken();
                if ("level".equals(nextToken) || "l".equals(nextToken)) {
                    this.level = Integer.parseInt(stringTokenizer.nextToken());
                }
                else if ("strategy".equals(nextToken) || "s".equals(nextToken)) {
                    this.strategy = Integer.parseInt(stringTokenizer.nextToken());
                }
                new Deflater(this.level).setStrategy(this.strategy);
            }
        }
        catch (final Exception ex) {
            throw DataUtils.newMVStoreException(90102, str, new Object[0]);
        }
    }
    
    @Override
    public int compress(final byte[] input, final int off, final int len, final byte[] output, final int off2) {
        final Deflater deflater = new Deflater(this.level);
        deflater.setStrategy(this.strategy);
        deflater.setInput(input, off, len);
        deflater.finish();
        final int deflate = deflater.deflate(output, off2, output.length - off2);
        if (deflate == 0) {
            this.strategy = 0;
            this.level = -1;
            return this.compress(input, off, len, output, off2);
        }
        deflater.end();
        return off2 + deflate;
    }
    
    @Override
    public int getAlgorithm() {
        return 2;
    }
    
    @Override
    public void expand(final byte[] input, final int off, final int len, final byte[] output, final int off2, final int n) {
        final Inflater inflater = new Inflater();
        inflater.setInput(input, off, len);
        inflater.finished();
        try {
            final int inflate = inflater.inflate(output, off2, n);
            if (inflate != n) {
                throw new DataFormatException(inflate + " " + n);
            }
        }
        catch (final DataFormatException ex) {
            throw DataUtils.newMVStoreException(90104, ex.getMessage(), ex);
        }
        inflater.end();
    }
}
