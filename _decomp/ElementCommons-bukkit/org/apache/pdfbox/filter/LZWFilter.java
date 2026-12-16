// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.filter;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import javax.imageio.stream.MemoryCacheImageOutputStream;
import java.util.List;
import java.io.EOFException;
import java.util.Arrays;
import javax.imageio.stream.MemoryCacheImageInputStream;
import java.util.ArrayList;
import java.io.IOException;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;
import java.io.OutputStream;
import java.io.InputStream;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

public class LZWFilter extends Filter
{
    private static final Log LOG;
    public static final long CLEAR_TABLE = 256L;
    public static final long EOD = 257L;
    
    @Override
    public DecodeResult decode(final InputStream encoded, final OutputStream decoded, final COSDictionary parameters, final int index) throws IOException {
        final COSDictionary decodeParams = this.getDecodeParams(parameters, index);
        int earlyChange = decodeParams.getInt(COSName.EARLY_CHANGE, 1);
        if (earlyChange != 0 && earlyChange != 1) {
            earlyChange = 1;
        }
        this.doLZWDecode(encoded, Predictor.wrapPredictor(decoded, decodeParams), earlyChange);
        return new DecodeResult(parameters);
    }
    
    private void doLZWDecode(final InputStream encoded, final OutputStream decoded, final int earlyChange) throws IOException {
        List<byte[]> codeTable = new ArrayList<byte[]>();
        int chunk = 9;
        final MemoryCacheImageInputStream in = new MemoryCacheImageInputStream(encoded);
        long prevCommand = -1L;
        try {
            long nextCommand;
            while ((nextCommand = in.readBits(chunk)) != 257L) {
                if (nextCommand == 256L) {
                    chunk = 9;
                    codeTable = this.createCodeTable();
                    prevCommand = -1L;
                }
                else {
                    if (nextCommand < codeTable.size()) {
                        byte[] data = codeTable.get((int)nextCommand);
                        final byte firstByte = data[0];
                        decoded.write(data);
                        if (prevCommand != -1L) {
                            this.checkIndexBounds(codeTable, prevCommand, in);
                            data = codeTable.get((int)prevCommand);
                            final byte[] newData = Arrays.copyOf(data, data.length + 1);
                            newData[data.length] = firstByte;
                            codeTable.add(newData);
                        }
                    }
                    else {
                        this.checkIndexBounds(codeTable, prevCommand, in);
                        final byte[] data = codeTable.get((int)prevCommand);
                        final byte[] newData2 = Arrays.copyOf(data, data.length + 1);
                        newData2[data.length] = data[0];
                        decoded.write(newData2);
                        codeTable.add(newData2);
                    }
                    chunk = this.calculateChunk(codeTable.size(), earlyChange);
                    prevCommand = nextCommand;
                }
            }
        }
        catch (final EOFException ex) {
            LZWFilter.LOG.warn("Premature EOF in LZW stream, EOD code missing");
        }
        decoded.flush();
    }
    
    private void checkIndexBounds(final List<byte[]> codeTable, final long index, final MemoryCacheImageInputStream in) throws IOException {
        if (index < 0L) {
            throw new IOException("negative array index: " + index + " near offset " + in.getStreamPosition());
        }
        if (index >= codeTable.size()) {
            throw new IOException("array index overflow: " + index + " >= " + codeTable.size() + " near offset " + in.getStreamPosition());
        }
    }
    
    @Override
    protected void encode(final InputStream rawData, final OutputStream encoded, final COSDictionary parameters) throws IOException {
        List<byte[]> codeTable = this.createCodeTable();
        int chunk = 9;
        byte[] inputPattern = null;
        final MemoryCacheImageOutputStream out = new MemoryCacheImageOutputStream(encoded);
        out.writeBits(256L, chunk);
        int foundCode = -1;
        int r;
        while ((r = rawData.read()) != -1) {
            final byte by = (byte)r;
            if (inputPattern == null) {
                inputPattern = new byte[] { by };
                foundCode = (by & 0xFF);
            }
            else {
                inputPattern = Arrays.copyOf(inputPattern, inputPattern.length + 1);
                inputPattern[inputPattern.length - 1] = by;
                final int newFoundCode = this.findPatternCode(codeTable, inputPattern);
                if (newFoundCode == -1) {
                    chunk = this.calculateChunk(codeTable.size() - 1, 1);
                    out.writeBits(foundCode, chunk);
                    codeTable.add(inputPattern);
                    if (codeTable.size() == 4096) {
                        out.writeBits(256L, chunk);
                        codeTable = this.createCodeTable();
                    }
                    inputPattern = new byte[] { by };
                    foundCode = (by & 0xFF);
                }
                else {
                    foundCode = newFoundCode;
                }
            }
        }
        if (foundCode != -1) {
            chunk = this.calculateChunk(codeTable.size() - 1, 1);
            out.writeBits(foundCode, chunk);
        }
        chunk = this.calculateChunk(codeTable.size(), 1);
        out.writeBits(257L, chunk);
        out.writeBits(0L, 7);
        out.flush();
        out.close();
    }
    
    private int findPatternCode(final List<byte[]> codeTable, final byte[] pattern) {
        int foundCode = -1;
        int foundLen = 0;
        for (int i = codeTable.size() - 1; i >= 0; --i) {
            if (i <= 257L) {
                if (foundCode != -1) {
                    return foundCode;
                }
                if (pattern.length > 1) {
                    return -1;
                }
            }
            final byte[] tryPattern = codeTable.get(i);
            if ((foundCode != -1 || tryPattern.length > foundLen) && Arrays.equals(tryPattern, pattern)) {
                foundCode = i;
                foundLen = tryPattern.length;
            }
        }
        return foundCode;
    }
    
    private List<byte[]> createCodeTable() {
        final List<byte[]> codeTable = new ArrayList<byte[]>(4096);
        for (int i = 0; i < 256; ++i) {
            codeTable.add(new byte[] { (byte)(i & 0xFF) });
        }
        codeTable.add(null);
        codeTable.add(null);
        return codeTable;
    }
    
    private int calculateChunk(final int tabSize, final int earlyChange) {
        if (tabSize >= 2048 - earlyChange) {
            return 12;
        }
        if (tabSize >= 1024 - earlyChange) {
            return 11;
        }
        if (tabSize >= 512 - earlyChange) {
            return 10;
        }
        return 9;
    }
    
    static {
        LOG = LogFactory.getLog(LZWFilter.class);
    }
}
