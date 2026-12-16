// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.fontbox.cmap;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.util.Collection;
import java.io.IOException;
import java.util.Iterator;
import java.io.InputStream;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.Map;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

public class CMap
{
    private static final Log LOG;
    private int wmode;
    private String cmapName;
    private String cmapVersion;
    private int cmapType;
    private String registry;
    private String ordering;
    private int supplement;
    private int minCodeLength;
    private int maxCodeLength;
    private final List<CodespaceRange> codespaceRanges;
    private final Map<Integer, String> charToUnicode;
    private final Map<Integer, Integer> codeToCid;
    private final List<CIDRange> codeToCidRanges;
    private static final String SPACE = " ";
    private int spaceMapping;
    
    CMap() {
        this.wmode = 0;
        this.cmapName = null;
        this.cmapVersion = null;
        this.cmapType = -1;
        this.registry = null;
        this.ordering = null;
        this.supplement = 0;
        this.minCodeLength = 4;
        this.codespaceRanges = new ArrayList<CodespaceRange>();
        this.charToUnicode = new HashMap<Integer, String>();
        this.codeToCid = new HashMap<Integer, Integer>();
        this.codeToCidRanges = new ArrayList<CIDRange>();
        this.spaceMapping = -1;
    }
    
    public boolean hasCIDMappings() {
        return !this.codeToCid.isEmpty() || !this.codeToCidRanges.isEmpty();
    }
    
    public boolean hasUnicodeMappings() {
        return !this.charToUnicode.isEmpty();
    }
    
    public String toUnicode(final int code) {
        return this.charToUnicode.get(code);
    }
    
    public int readCode(final InputStream in) throws IOException {
        final byte[] bytes = new byte[this.maxCodeLength];
        in.read(bytes, 0, this.minCodeLength);
        in.mark(this.maxCodeLength);
        for (int i = this.minCodeLength - 1; i < this.maxCodeLength; ++i) {
            final int byteCount = i + 1;
            for (final CodespaceRange range : this.codespaceRanges) {
                if (range.isFullMatch(bytes, byteCount)) {
                    return toInt(bytes, byteCount);
                }
            }
            if (byteCount < this.maxCodeLength) {
                bytes[byteCount] = (byte)in.read();
            }
        }
        String seq = "";
        for (int j = 0; j < this.maxCodeLength; ++j) {
            seq += String.format("0x%02X (%04o) ", bytes[j], bytes[j]);
        }
        CMap.LOG.warn("Invalid character code sequence " + seq + "in CMap " + this.cmapName);
        if (in.markSupported()) {
            in.reset();
        }
        else {
            CMap.LOG.warn("mark() and reset() not supported, " + (this.maxCodeLength - 1) + " bytes have been skipped");
        }
        return toInt(bytes, this.minCodeLength);
    }
    
    static int toInt(final byte[] data, final int dataLen) {
        int code = 0;
        for (int i = 0; i < dataLen; ++i) {
            code <<= 8;
            code |= (data[i] & 0xFF);
        }
        return code;
    }
    
    public int toCID(final int code) {
        final Integer cid = this.codeToCid.get(code);
        if (cid != null) {
            return cid;
        }
        for (final CIDRange range : this.codeToCidRanges) {
            final int ch = range.map((char)code);
            if (ch != -1) {
                return ch;
            }
        }
        return 0;
    }
    
    private int getCodeFromArray(final byte[] data, final int offset, final int length) {
        int code = 0;
        for (int i = 0; i < length; ++i) {
            code <<= 8;
            code |= (data[offset + i] + 256) % 256;
        }
        return code;
    }
    
    void addCharMapping(final byte[] codes, final String unicode) {
        final int code = this.getCodeFromArray(codes, 0, codes.length);
        this.charToUnicode.put(code, unicode);
        if (" ".equals(unicode)) {
            this.spaceMapping = code;
        }
    }
    
    void addCIDMapping(final int code, final int cid) {
        this.codeToCid.put(cid, code);
    }
    
    void addCIDRange(final char from, final char to, final int cid) {
        CIDRange lastRange = null;
        if (!this.codeToCidRanges.isEmpty()) {
            lastRange = this.codeToCidRanges.get(this.codeToCidRanges.size() - 1);
        }
        if (lastRange == null || !lastRange.extend(from, to, cid)) {
            this.codeToCidRanges.add(new CIDRange(from, to, cid));
        }
    }
    
    void addCodespaceRange(final CodespaceRange range) {
        this.codespaceRanges.add(range);
        this.maxCodeLength = Math.max(this.maxCodeLength, range.getCodeLength());
        this.minCodeLength = Math.min(this.minCodeLength, range.getCodeLength());
    }
    
    void useCmap(final CMap cmap) {
        for (final CodespaceRange codespaceRange : cmap.codespaceRanges) {
            this.addCodespaceRange(codespaceRange);
        }
        this.charToUnicode.putAll(cmap.charToUnicode);
        this.codeToCid.putAll(cmap.codeToCid);
        this.codeToCidRanges.addAll(cmap.codeToCidRanges);
    }
    
    public int getWMode() {
        return this.wmode;
    }
    
    public void setWMode(final int newWMode) {
        this.wmode = newWMode;
    }
    
    public String getName() {
        return this.cmapName;
    }
    
    public void setName(final String name) {
        this.cmapName = name;
    }
    
    public String getVersion() {
        return this.cmapVersion;
    }
    
    public void setVersion(final String version) {
        this.cmapVersion = version;
    }
    
    public int getType() {
        return this.cmapType;
    }
    
    public void setType(final int type) {
        this.cmapType = type;
    }
    
    public String getRegistry() {
        return this.registry;
    }
    
    public void setRegistry(final String newRegistry) {
        this.registry = newRegistry;
    }
    
    public String getOrdering() {
        return this.ordering;
    }
    
    public void setOrdering(final String newOrdering) {
        this.ordering = newOrdering;
    }
    
    public int getSupplement() {
        return this.supplement;
    }
    
    public void setSupplement(final int newSupplement) {
        this.supplement = newSupplement;
    }
    
    public int getSpaceMapping() {
        return this.spaceMapping;
    }
    
    @Override
    public String toString() {
        return this.cmapName;
    }
    
    static {
        LOG = LogFactory.getLog(CMap.class);
    }
}
