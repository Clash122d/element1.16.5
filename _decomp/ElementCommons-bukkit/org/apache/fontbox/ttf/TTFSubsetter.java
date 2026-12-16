// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.fontbox.ttf;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.util.TimeZone;
import java.util.Calendar;
import java.io.EOFException;
import java.nio.charset.Charset;
import java.util.LinkedHashMap;
import java.io.InputStream;
import java.util.Collection;
import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.io.DataOutputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;
import java.util.TreeMap;
import java.io.IOException;
import java.util.SortedSet;
import java.util.List;
import java.util.SortedMap;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

public final class TTFSubsetter
{
    private static final Log LOG;
    private static final byte[] PAD_BUF;
    private final TrueTypeFont ttf;
    private final CmapLookup unicodeCmap;
    private final SortedMap<Integer, Integer> uniToGID;
    private final List<String> keepTables;
    private final SortedSet<Integer> glyphIds;
    private String prefix;
    private boolean hasAddedCompoundReferences;
    
    public TTFSubsetter(final TrueTypeFont ttf) throws IOException {
        this(ttf, null);
    }
    
    public TTFSubsetter(final TrueTypeFont ttf, final List<String> tables) throws IOException {
        this.ttf = ttf;
        this.keepTables = tables;
        this.uniToGID = new TreeMap<Integer, Integer>();
        this.glyphIds = new TreeSet<Integer>();
        this.unicodeCmap = ttf.getUnicodeCmapLookup();
        this.glyphIds.add(0);
    }
    
    public void setPrefix(final String prefix) {
        this.prefix = prefix;
    }
    
    public void add(final int unicode) {
        final int gid = this.unicodeCmap.getGlyphId(unicode);
        if (gid != 0) {
            this.uniToGID.put(unicode, gid);
            this.glyphIds.add(gid);
        }
    }
    
    public void addAll(final Set<Integer> unicodeSet) {
        for (final int unicode : unicodeSet) {
            this.add(unicode);
        }
    }
    
    public Map<Integer, Integer> getGIDMap() throws IOException {
        this.addCompoundReferences();
        final Map<Integer, Integer> newToOld = new HashMap<Integer, Integer>();
        int newGID = 0;
        for (final int oldGID : this.glyphIds) {
            newToOld.put(newGID, oldGID);
            ++newGID;
        }
        return newToOld;
    }
    
    private long writeFileHeader(final DataOutputStream out, final int nTables) throws IOException {
        out.writeInt(65536);
        out.writeShort(nTables);
        final int mask = Integer.highestOneBit(nTables);
        final int searchRange = mask * 16;
        out.writeShort(searchRange);
        final int entrySelector = this.log2(mask);
        out.writeShort(entrySelector);
        final int last = 16 * nTables - searchRange;
        out.writeShort(last);
        return 65536L + this.toUInt32(nTables, searchRange) + this.toUInt32(entrySelector, last);
    }
    
    private long writeTableHeader(final DataOutputStream out, final String tag, final long offset, final byte[] bytes) throws IOException {
        long checksum = 0L;
        for (int nup = 0, n = bytes.length; nup < n; ++nup) {
            checksum += ((long)bytes[nup] & 0xFFL) << 24 - nup % 4 * 8;
        }
        checksum &= 0xFFFFFFFFL;
        final byte[] tagbytes = tag.getBytes("US-ASCII");
        out.write(tagbytes, 0, 4);
        out.writeInt((int)checksum);
        out.writeInt((int)offset);
        out.writeInt(bytes.length);
        return this.toUInt32(tagbytes) + checksum + checksum + offset + bytes.length;
    }
    
    private void writeTableBody(final OutputStream os, final byte[] bytes) throws IOException {
        final int n = bytes.length;
        os.write(bytes);
        if (n % 4 != 0) {
            os.write(TTFSubsetter.PAD_BUF, 0, 4 - n % 4);
        }
    }
    
    private byte[] buildHeadTable() throws IOException {
        final ByteArrayOutputStream bos = new ByteArrayOutputStream();
        final DataOutputStream out = new DataOutputStream(bos);
        final HeaderTable h = this.ttf.getHeader();
        this.writeFixed(out, h.getVersion());
        this.writeFixed(out, h.getFontRevision());
        this.writeUint32(out, 0L);
        this.writeUint32(out, h.getMagicNumber());
        this.writeUint16(out, h.getFlags());
        this.writeUint16(out, h.getUnitsPerEm());
        this.writeLongDateTime(out, h.getCreated());
        this.writeLongDateTime(out, h.getModified());
        this.writeSInt16(out, h.getXMin());
        this.writeSInt16(out, h.getYMin());
        this.writeSInt16(out, h.getXMax());
        this.writeSInt16(out, h.getYMax());
        this.writeUint16(out, h.getMacStyle());
        this.writeUint16(out, h.getLowestRecPPEM());
        this.writeSInt16(out, h.getFontDirectionHint());
        this.writeSInt16(out, (short)1);
        this.writeSInt16(out, h.getGlyphDataFormat());
        out.flush();
        return bos.toByteArray();
    }
    
    private byte[] buildHheaTable() throws IOException {
        final ByteArrayOutputStream bos = new ByteArrayOutputStream();
        final DataOutputStream out = new DataOutputStream(bos);
        final HorizontalHeaderTable h = this.ttf.getHorizontalHeader();
        this.writeFixed(out, h.getVersion());
        this.writeSInt16(out, h.getAscender());
        this.writeSInt16(out, h.getDescender());
        this.writeSInt16(out, h.getLineGap());
        this.writeUint16(out, h.getAdvanceWidthMax());
        this.writeSInt16(out, h.getMinLeftSideBearing());
        this.writeSInt16(out, h.getMinRightSideBearing());
        this.writeSInt16(out, h.getXMaxExtent());
        this.writeSInt16(out, h.getCaretSlopeRise());
        this.writeSInt16(out, h.getCaretSlopeRun());
        this.writeSInt16(out, h.getReserved1());
        this.writeSInt16(out, h.getReserved2());
        this.writeSInt16(out, h.getReserved3());
        this.writeSInt16(out, h.getReserved4());
        this.writeSInt16(out, h.getReserved5());
        this.writeSInt16(out, h.getMetricDataFormat());
        int hmetrics = this.glyphIds.subSet(0, h.getNumberOfHMetrics()).size();
        if (this.glyphIds.last() >= h.getNumberOfHMetrics() && !this.glyphIds.contains(h.getNumberOfHMetrics() - 1)) {
            ++hmetrics;
        }
        this.writeUint16(out, hmetrics);
        out.flush();
        return bos.toByteArray();
    }
    
    private boolean shouldCopyNameRecord(final NameRecord nr) {
        return nr.getPlatformId() == 3 && nr.getPlatformEncodingId() == 1 && nr.getLanguageId() == 1033 && nr.getNameId() >= 0 && nr.getNameId() < 7;
    }
    
    private byte[] buildNameTable() throws IOException {
        final ByteArrayOutputStream bos = new ByteArrayOutputStream();
        final DataOutputStream out = new DataOutputStream(bos);
        final NamingTable name = this.ttf.getNaming();
        if (name == null || (this.keepTables != null && !this.keepTables.contains("name"))) {
            return null;
        }
        final List<NameRecord> nameRecords = name.getNameRecords();
        int numRecords = 0;
        for (final NameRecord record : nameRecords) {
            if (this.shouldCopyNameRecord(record)) {
                ++numRecords;
            }
        }
        this.writeUint16(out, 0);
        this.writeUint16(out, numRecords);
        this.writeUint16(out, 6 + 12 * numRecords);
        if (numRecords == 0) {
            return null;
        }
        final byte[][] names = new byte[numRecords][];
        int j = 0;
        for (final NameRecord record2 : nameRecords) {
            if (this.shouldCopyNameRecord(record2)) {
                final int platform = record2.getPlatformId();
                final int encoding = record2.getPlatformEncodingId();
                String charset = "ISO-8859-1";
                if (platform == 3 && encoding == 1) {
                    charset = "UTF-16BE";
                }
                else if (platform == 2) {
                    if (encoding == 0) {
                        charset = "US-ASCII";
                    }
                    else if (encoding == 1) {
                        charset = "UTF16-BE";
                    }
                    else if (encoding == 2) {
                        charset = "ISO-8859-1";
                    }
                }
                String value = record2.getString();
                if (record2.getNameId() == 6 && this.prefix != null) {
                    value = this.prefix + value;
                }
                names[j] = value.getBytes(charset);
                ++j;
            }
        }
        int offset = 0;
        j = 0;
        for (final NameRecord nr : nameRecords) {
            if (this.shouldCopyNameRecord(nr)) {
                this.writeUint16(out, nr.getPlatformId());
                this.writeUint16(out, nr.getPlatformEncodingId());
                this.writeUint16(out, nr.getLanguageId());
                this.writeUint16(out, nr.getNameId());
                this.writeUint16(out, names[j].length);
                this.writeUint16(out, offset);
                offset += names[j].length;
                ++j;
            }
        }
        for (int i = 0; i < numRecords; ++i) {
            out.write(names[i]);
        }
        out.flush();
        return bos.toByteArray();
    }
    
    private byte[] buildMaxpTable() throws IOException {
        final ByteArrayOutputStream bos = new ByteArrayOutputStream();
        final DataOutputStream out = new DataOutputStream(bos);
        final MaximumProfileTable p = this.ttf.getMaximumProfile();
        this.writeFixed(out, 1.0);
        this.writeUint16(out, this.glyphIds.size());
        this.writeUint16(out, p.getMaxPoints());
        this.writeUint16(out, p.getMaxContours());
        this.writeUint16(out, p.getMaxCompositePoints());
        this.writeUint16(out, p.getMaxCompositeContours());
        this.writeUint16(out, p.getMaxZones());
        this.writeUint16(out, p.getMaxTwilightPoints());
        this.writeUint16(out, p.getMaxStorage());
        this.writeUint16(out, p.getMaxFunctionDefs());
        this.writeUint16(out, p.getMaxInstructionDefs());
        this.writeUint16(out, p.getMaxStackElements());
        this.writeUint16(out, p.getMaxSizeOfInstructions());
        this.writeUint16(out, p.getMaxComponentElements());
        this.writeUint16(out, p.getMaxComponentDepth());
        out.flush();
        return bos.toByteArray();
    }
    
    private byte[] buildOS2Table() throws IOException {
        final OS2WindowsMetricsTable os2 = this.ttf.getOS2Windows();
        if (os2 == null || this.uniToGID.isEmpty() || (this.keepTables != null && !this.keepTables.contains("OS/2"))) {
            return null;
        }
        final ByteArrayOutputStream bos = new ByteArrayOutputStream();
        final DataOutputStream out = new DataOutputStream(bos);
        this.writeUint16(out, os2.getVersion());
        this.writeSInt16(out, os2.getAverageCharWidth());
        this.writeUint16(out, os2.getWeightClass());
        this.writeUint16(out, os2.getWidthClass());
        this.writeSInt16(out, os2.getFsType());
        this.writeSInt16(out, os2.getSubscriptXSize());
        this.writeSInt16(out, os2.getSubscriptYSize());
        this.writeSInt16(out, os2.getSubscriptXOffset());
        this.writeSInt16(out, os2.getSubscriptYOffset());
        this.writeSInt16(out, os2.getSuperscriptXSize());
        this.writeSInt16(out, os2.getSuperscriptYSize());
        this.writeSInt16(out, os2.getSuperscriptXOffset());
        this.writeSInt16(out, os2.getSuperscriptYOffset());
        this.writeSInt16(out, os2.getStrikeoutSize());
        this.writeSInt16(out, os2.getStrikeoutPosition());
        this.writeSInt16(out, (short)os2.getFamilyClass());
        out.write(os2.getPanose());
        this.writeUint32(out, 0L);
        this.writeUint32(out, 0L);
        this.writeUint32(out, 0L);
        this.writeUint32(out, 0L);
        out.write(os2.getAchVendId().getBytes("US-ASCII"));
        this.writeUint16(out, os2.getFsSelection());
        this.writeUint16(out, this.uniToGID.firstKey());
        this.writeUint16(out, this.uniToGID.lastKey());
        this.writeUint16(out, os2.getTypoAscender());
        this.writeUint16(out, os2.getTypoDescender());
        this.writeUint16(out, os2.getTypoLineGap());
        this.writeUint16(out, os2.getWinAscent());
        this.writeUint16(out, os2.getWinDescent());
        out.flush();
        return bos.toByteArray();
    }
    
    private byte[] buildLocaTable(final long[] newOffsets) throws IOException {
        final ByteArrayOutputStream bos = new ByteArrayOutputStream();
        final DataOutputStream out = new DataOutputStream(bos);
        for (final long offset : newOffsets) {
            this.writeUint32(out, offset);
        }
        out.flush();
        return bos.toByteArray();
    }
    
    private void addCompoundReferences() throws IOException {
        if (this.hasAddedCompoundReferences) {
            return;
        }
        this.hasAddedCompoundReferences = true;
        boolean hasNested;
        do {
            final GlyphTable g = this.ttf.getGlyph();
            final long[] offsets = this.ttf.getIndexToLocation().getOffsets();
            final InputStream is = this.ttf.getOriginalData();
            Set<Integer> glyphIdsToAdd = null;
            try {
                is.skip(g.getOffset());
                long lastOff = 0L;
                for (final Integer glyphId : this.glyphIds) {
                    final long offset = offsets[glyphId];
                    final long len = offsets[glyphId + 1] - offset;
                    is.skip(offset - lastOff);
                    final byte[] buf = new byte[(int)len];
                    is.read(buf);
                    if (buf.length >= 2 && buf[0] == -1 && buf[1] == -1) {
                        int off = 10;
                        int flags;
                        do {
                            flags = ((buf[off] & 0xFF) << 8 | (buf[off + 1] & 0xFF));
                            off += 2;
                            final int ogid = (buf[off] & 0xFF) << 8 | (buf[off + 1] & 0xFF);
                            if (!this.glyphIds.contains(ogid)) {
                                if (glyphIdsToAdd == null) {
                                    glyphIdsToAdd = new TreeSet<Integer>();
                                }
                                glyphIdsToAdd.add(ogid);
                            }
                            off += 2;
                            if ((flags & 0x1) != 0x0) {
                                off += 4;
                            }
                            else {
                                off += 2;
                            }
                            if ((flags & 0x80) != 0x0) {
                                off += 8;
                            }
                            else if ((flags & 0x40) != 0x0) {
                                off += 4;
                            }
                            else {
                                if ((flags & 0x8) == 0x0) {
                                    continue;
                                }
                                off += 2;
                            }
                        } while ((flags & 0x20) != 0x0);
                    }
                    lastOff = offsets[glyphId + 1];
                }
            }
            finally {
                is.close();
            }
            if (glyphIdsToAdd != null) {
                this.glyphIds.addAll((Collection<?>)glyphIdsToAdd);
            }
            hasNested = (glyphIdsToAdd != null);
        } while (hasNested);
    }
    
    private byte[] buildGlyfTable(final long[] newOffsets) throws IOException {
        final ByteArrayOutputStream bos = new ByteArrayOutputStream();
        final GlyphTable g = this.ttf.getGlyph();
        final long[] offsets = this.ttf.getIndexToLocation().getOffsets();
        final InputStream is = this.ttf.getOriginalData();
        try {
            is.skip(g.getOffset());
            long prevEnd = 0L;
            long newOffset = 0L;
            int newGid = 0;
            for (final Integer gid : this.glyphIds) {
                final long offset = offsets[gid];
                final long length = offsets[gid + 1] - offset;
                newOffsets[newGid++] = newOffset;
                is.skip(offset - prevEnd);
                final byte[] buf = new byte[(int)length];
                is.read(buf);
                if (buf.length >= 2 && buf[0] == -1 && buf[1] == -1) {
                    int off = 10;
                    int flags;
                    do {
                        flags = ((buf[off] & 0xFF) << 8 | (buf[off + 1] & 0xFF));
                        off += 2;
                        final int componentGid = (buf[off] & 0xFF) << 8 | (buf[off + 1] & 0xFF);
                        if (!this.glyphIds.contains(componentGid)) {
                            this.glyphIds.add(componentGid);
                        }
                        final int newComponentGid = this.getNewGlyphId(componentGid);
                        buf[off] = (byte)(newComponentGid >>> 8);
                        buf[off + 1] = (byte)newComponentGid;
                        off += 2;
                        if ((flags & 0x1) != 0x0) {
                            off += 4;
                        }
                        else {
                            off += 2;
                        }
                        if ((flags & 0x80) != 0x0) {
                            off += 8;
                        }
                        else if ((flags & 0x40) != 0x0) {
                            off += 4;
                        }
                        else {
                            if ((flags & 0x8) == 0x0) {
                                continue;
                            }
                            off += 2;
                        }
                    } while ((flags & 0x20) != 0x0);
                    if ((flags & 0x100) == 0x100) {
                        final int numInstr = (buf[off] & 0xFF) << 8 | (buf[off + 1] & 0xFF);
                        off += 2;
                        off += numInstr;
                    }
                    bos.write(buf, 0, off);
                    newOffset += off;
                }
                else if (buf.length > 0) {
                    bos.write(buf, 0, buf.length);
                    newOffset += buf.length;
                }
                if (newOffset % 4L != 0L) {
                    final int len = 4 - (int)(newOffset % 4L);
                    bos.write(TTFSubsetter.PAD_BUF, 0, len);
                    newOffset += len;
                }
                prevEnd = offset + length;
            }
            newOffsets[newGid++] = newOffset;
        }
        finally {
            is.close();
        }
        return bos.toByteArray();
    }
    
    private int getNewGlyphId(final Integer oldGid) {
        return this.glyphIds.headSet(oldGid).size();
    }
    
    private byte[] buildCmapTable() throws IOException {
        if (this.ttf.getCmap() == null || this.uniToGID.isEmpty() || (this.keepTables != null && !this.keepTables.contains("cmap"))) {
            return null;
        }
        final ByteArrayOutputStream bos = new ByteArrayOutputStream();
        final DataOutputStream out = new DataOutputStream(bos);
        this.writeUint16(out, 0);
        this.writeUint16(out, 1);
        this.writeUint16(out, 3);
        this.writeUint16(out, 1);
        this.writeUint32(out, 12L);
        final Iterator<Map.Entry<Integer, Integer>> it = this.uniToGID.entrySet().iterator();
        Map.Entry<Integer, Integer> prevChar;
        Map.Entry<Integer, Integer> lastChar = prevChar = it.next();
        int lastGid = this.getNewGlyphId(lastChar.getValue());
        final int[] startCode = new int[this.uniToGID.size() + 1];
        final int[] endCode = new int[this.uniToGID.size() + 1];
        final int[] idDelta = new int[this.uniToGID.size() + 1];
        int segCount = 0;
        while (it.hasNext()) {
            final Map.Entry<Integer, Integer> curChar2Gid = it.next();
            final int curGid = this.getNewGlyphId(curChar2Gid.getValue());
            if (curChar2Gid.getKey() > 65535) {
                throw new UnsupportedOperationException("non-BMP Unicode character");
            }
            if (curChar2Gid.getKey() != prevChar.getKey() + 1 || curGid - lastGid != curChar2Gid.getKey() - lastChar.getKey()) {
                if (lastGid != 0) {
                    startCode[segCount] = lastChar.getKey();
                    endCode[segCount] = prevChar.getKey();
                    idDelta[segCount] = lastGid - lastChar.getKey();
                    ++segCount;
                }
                else if (!lastChar.getKey().equals(prevChar.getKey())) {
                    startCode[segCount] = lastChar.getKey() + 1;
                    endCode[segCount] = prevChar.getKey();
                    idDelta[segCount] = lastGid - lastChar.getKey();
                    ++segCount;
                }
                lastGid = curGid;
                lastChar = curChar2Gid;
            }
            prevChar = curChar2Gid;
        }
        startCode[segCount] = lastChar.getKey();
        endCode[segCount] = prevChar.getKey();
        idDelta[segCount] = lastGid - lastChar.getKey();
        ++segCount;
        endCode[segCount] = (startCode[segCount] = 65535);
        idDelta[segCount] = 1;
        ++segCount;
        final int searchRange = 2 * (int)Math.pow(2.0, this.log2(segCount));
        this.writeUint16(out, 4);
        this.writeUint16(out, 16 + segCount * 4 * 2);
        this.writeUint16(out, 0);
        this.writeUint16(out, segCount * 2);
        this.writeUint16(out, searchRange);
        this.writeUint16(out, this.log2(searchRange / 2));
        this.writeUint16(out, 2 * segCount - searchRange);
        for (int i = 0; i < segCount; ++i) {
            this.writeUint16(out, endCode[i]);
        }
        this.writeUint16(out, 0);
        for (int i = 0; i < segCount; ++i) {
            this.writeUint16(out, startCode[i]);
        }
        for (int i = 0; i < segCount; ++i) {
            this.writeUint16(out, idDelta[i]);
        }
        for (int i = 0; i < segCount; ++i) {
            this.writeUint16(out, 0);
        }
        return bos.toByteArray();
    }
    
    private byte[] buildPostTable() throws IOException {
        final PostScriptTable post = this.ttf.getPostScript();
        if (post == null || (this.keepTables != null && !this.keepTables.contains("post"))) {
            return null;
        }
        final ByteArrayOutputStream bos = new ByteArrayOutputStream();
        final DataOutputStream out = new DataOutputStream(bos);
        this.writeFixed(out, 2.0);
        this.writeFixed(out, post.getItalicAngle());
        this.writeSInt16(out, post.getUnderlinePosition());
        this.writeSInt16(out, post.getUnderlineThickness());
        this.writeUint32(out, post.getIsFixedPitch());
        this.writeUint32(out, post.getMinMemType42());
        this.writeUint32(out, post.getMaxMemType42());
        this.writeUint32(out, post.getMinMemType1());
        this.writeUint32(out, post.getMaxMemType1());
        this.writeUint16(out, this.glyphIds.size());
        final Map<String, Integer> names = new LinkedHashMap<String, Integer>();
        for (final int gid : this.glyphIds) {
            final String name = post.getName(gid);
            final Integer macId = WGL4Names.MAC_GLYPH_NAMES_INDICES.get(name);
            if (macId != null) {
                this.writeUint16(out, macId);
            }
            else {
                Integer ordinal = names.get(name);
                if (ordinal == null) {
                    ordinal = names.size();
                    names.put(name, ordinal);
                }
                this.writeUint16(out, 258 + ordinal);
            }
        }
        for (final String name2 : names.keySet()) {
            final byte[] buf = name2.getBytes(Charset.forName("US-ASCII"));
            this.writeUint8(out, buf.length);
            out.write(buf);
        }
        out.flush();
        return bos.toByteArray();
    }
    
    private byte[] buildHmtxTable() throws IOException {
        final ByteArrayOutputStream bos = new ByteArrayOutputStream();
        final HorizontalHeaderTable h = this.ttf.getHorizontalHeader();
        final HorizontalMetricsTable hm = this.ttf.getHorizontalMetrics();
        final InputStream is = this.ttf.getOriginalData();
        final int lastgid = h.getNumberOfHMetrics() - 1;
        boolean needLastGidWidth = false;
        if (this.glyphIds.last() > lastgid && !this.glyphIds.contains(lastgid)) {
            needLastGidWidth = true;
        }
        try {
            is.skip(hm.getOffset());
            long lastOffset = 0L;
            for (final Integer glyphId : this.glyphIds) {
                if (glyphId <= lastgid) {
                    final long offset = glyphId * 4L;
                    lastOffset = this.copyBytes(is, bos, offset, lastOffset, 4);
                }
                else {
                    if (needLastGidWidth) {
                        needLastGidWidth = false;
                        final long offset = lastgid * 4L;
                        lastOffset = this.copyBytes(is, bos, offset, lastOffset, 2);
                    }
                    final long offset = h.getNumberOfHMetrics() * 4L + (glyphId - h.getNumberOfHMetrics()) * 2L;
                    lastOffset = this.copyBytes(is, bos, offset, lastOffset, 2);
                }
            }
            return bos.toByteArray();
        }
        finally {
            is.close();
        }
    }
    
    private long copyBytes(final InputStream is, final OutputStream os, final long newOffset, final long lastOffset, final int count) throws IOException {
        final long nskip = newOffset - lastOffset;
        if (nskip != is.skip(nskip)) {
            throw new EOFException("Unexpected EOF exception parsing glyphId of hmtx table.");
        }
        final byte[] buf = new byte[count];
        if (count != is.read(buf, 0, count)) {
            throw new EOFException("Unexpected EOF exception parsing glyphId of hmtx table.");
        }
        os.write(buf, 0, count);
        return newOffset + count;
    }
    
    public void writeToStream(final OutputStream os) throws IOException {
        if (this.glyphIds.isEmpty() || this.uniToGID.isEmpty()) {
            TTFSubsetter.LOG.info("font subset is empty");
        }
        this.addCompoundReferences();
        final DataOutputStream out = new DataOutputStream(os);
        try {
            final long[] newLoca = new long[this.glyphIds.size() + 1];
            final byte[] head = this.buildHeadTable();
            final byte[] hhea = this.buildHheaTable();
            final byte[] maxp = this.buildMaxpTable();
            final byte[] name = this.buildNameTable();
            final byte[] os2 = this.buildOS2Table();
            final byte[] glyf = this.buildGlyfTable(newLoca);
            final byte[] loca = this.buildLocaTable(newLoca);
            final byte[] cmap = this.buildCmapTable();
            final byte[] hmtx = this.buildHmtxTable();
            final byte[] post = this.buildPostTable();
            final Map<String, byte[]> tables = new TreeMap<String, byte[]>();
            if (os2 != null) {
                tables.put("OS/2", os2);
            }
            if (cmap != null) {
                tables.put("cmap", cmap);
            }
            tables.put("glyf", glyf);
            tables.put("head", head);
            tables.put("hhea", hhea);
            tables.put("hmtx", hmtx);
            tables.put("loca", loca);
            tables.put("maxp", maxp);
            if (name != null) {
                tables.put("name", name);
            }
            if (post != null) {
                tables.put("post", post);
            }
            for (final Map.Entry<String, TTFTable> entry : this.ttf.getTableMap().entrySet()) {
                final String tag = entry.getKey();
                final TTFTable table = entry.getValue();
                if (!tables.containsKey(tag) && (this.keepTables == null || this.keepTables.contains(tag))) {
                    tables.put(tag, this.ttf.getTableBytes(table));
                }
            }
            long checksum = this.writeFileHeader(out, tables.size());
            long offset = 12L + 16L * tables.size();
            for (final Map.Entry<String, byte[]> entry2 : tables.entrySet()) {
                checksum += this.writeTableHeader(out, entry2.getKey(), offset, entry2.getValue());
                offset += (entry2.getValue().length + 3) / 4 * 4;
            }
            checksum = 2981146554L - (checksum & 0xFFFFFFFFL);
            head[8] = (byte)(checksum >>> 24);
            head[9] = (byte)(checksum >>> 16);
            head[10] = (byte)(checksum >>> 8);
            head[11] = (byte)checksum;
            for (final byte[] bytes : tables.values()) {
                this.writeTableBody(out, bytes);
            }
        }
        finally {
            out.close();
        }
    }
    
    private void writeFixed(final DataOutputStream out, final double f) throws IOException {
        final double ip = Math.floor(f);
        final double fp = (f - ip) * 65536.0;
        out.writeShort((int)ip);
        out.writeShort((int)fp);
    }
    
    private void writeUint32(final DataOutputStream out, final long l) throws IOException {
        out.writeInt((int)l);
    }
    
    private void writeUint16(final DataOutputStream out, final int i) throws IOException {
        out.writeShort(i);
    }
    
    private void writeSInt16(final DataOutputStream out, final short i) throws IOException {
        out.writeShort(i);
    }
    
    private void writeUint8(final DataOutputStream out, final int i) throws IOException {
        out.writeByte(i);
    }
    
    private void writeLongDateTime(final DataOutputStream out, final Calendar calendar) throws IOException {
        final Calendar cal = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        cal.set(1904, 0, 1, 0, 0, 0);
        cal.set(14, 0);
        final long millisFor1904 = cal.getTimeInMillis();
        final long secondsSince1904 = (calendar.getTimeInMillis() - millisFor1904) / 1000L;
        out.writeLong(secondsSince1904);
    }
    
    private long toUInt32(final int high, final int low) {
        return ((long)high & 0xFFFFL) << 16 | ((long)low & 0xFFFFL);
    }
    
    private long toUInt32(final byte[] bytes) {
        return ((long)bytes[0] & 0xFFL) << 24 | ((long)bytes[1] & 0xFFL) << 16 | ((long)bytes[2] & 0xFFL) << 8 | ((long)bytes[3] & 0xFFL);
    }
    
    private int log2(final int num) {
        return (int)Math.round(Math.log(num) / Math.log(2.0));
    }
    
    static {
        LOG = LogFactory.getLog(TTFSubsetter.class);
        PAD_BUF = new byte[] { 0, 0, 0 };
    }
}
