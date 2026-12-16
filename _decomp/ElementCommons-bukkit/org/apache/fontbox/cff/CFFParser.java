// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.fontbox.cff;

import java.util.Collection;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import org.apache.fontbox.util.Charsets;
import java.util.Arrays;
import java.util.ArrayList;
import java.io.IOException;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

public class CFFParser
{
    private static final Log LOG;
    private static final String TAG_OTTO = "OTTO";
    private static final String TAG_TTCF = "ttcf";
    private static final String TAG_TTFONLY = "\u0000\u0001\u0000\u0000";
    private String[] stringIndex;
    private ByteSource source;
    private String debugFontName;
    
    public CFFParser() {
        this.stringIndex = null;
    }
    
    public List<CFFFont> parse(final byte[] bytes, final ByteSource source) throws IOException {
        this.source = source;
        return this.parse(bytes);
    }
    
    public List<CFFFont> parse(final byte[] bytes) throws IOException {
        CFFDataInput input = new CFFDataInput(bytes);
        final String firstTag = readTagName(input);
        if ("OTTO".equals(firstTag)) {
            input = this.createTaggedCFFDataInput(input, bytes);
        }
        else {
            if ("ttcf".equals(firstTag)) {
                throw new IOException("True Type Collection fonts are not supported.");
            }
            if ("\u0000\u0001\u0000\u0000".equals(firstTag)) {
                throw new IOException("OpenType fonts containing a true type font are not supported.");
            }
            input.setPosition(0);
        }
        final Header header = readHeader(input);
        final String[] nameIndex = readStringIndexData(input);
        if (nameIndex == null) {
            throw new IOException("Name index missing in CFF font");
        }
        final byte[][] topDictIndex = readIndexData(input);
        this.stringIndex = readStringIndexData(input);
        final byte[][] globalSubrIndex = readIndexData(input);
        final List<CFFFont> fonts = new ArrayList<CFFFont>();
        for (int i = 0; i < nameIndex.length; ++i) {
            final CFFFont font = this.parseFont(input, nameIndex[i], topDictIndex[i]);
            font.setGlobalSubrIndex(globalSubrIndex);
            font.setData(this.source);
            fonts.add(font);
        }
        return fonts;
    }
    
    private CFFDataInput createTaggedCFFDataInput(final CFFDataInput input, final byte[] bytes) throws IOException {
        final short numTables = input.readShort();
        final short searchRange = input.readShort();
        final short entrySelector = input.readShort();
        final short rangeShift = input.readShort();
        for (int q = 0; q < numTables; ++q) {
            final String tagName = readTagName(input);
            final long checksum = readLong(input);
            final long offset = readLong(input);
            final long length = readLong(input);
            if ("CFF ".equals(tagName)) {
                final byte[] bytes2 = Arrays.copyOfRange(bytes, (int)offset, (int)(offset + length));
                return new CFFDataInput(bytes2);
            }
        }
        throw new IOException("CFF tag not found in this OpenType font.");
    }
    
    private static String readTagName(final CFFDataInput input) throws IOException {
        final byte[] b = input.readBytes(4);
        return new String(b, Charsets.ISO_8859_1);
    }
    
    private static long readLong(final CFFDataInput input) throws IOException {
        return input.readCard16() << 16 | input.readCard16();
    }
    
    private static Header readHeader(final CFFDataInput input) throws IOException {
        final Header cffHeader = new Header();
        cffHeader.major = input.readCard8();
        cffHeader.minor = input.readCard8();
        cffHeader.hdrSize = input.readCard8();
        cffHeader.offSize = input.readOffSize();
        return cffHeader;
    }
    
    private static int[] readIndexDataOffsets(final CFFDataInput input) throws IOException {
        final int count = input.readCard16();
        if (count == 0) {
            return null;
        }
        final int offSize = input.readOffSize();
        final int[] offsets = new int[count + 1];
        for (int i = 0; i <= count; ++i) {
            final int offset = input.readOffset(offSize);
            if (offset > input.length()) {
                throw new IOException("illegal offset value " + offset + " in CFF font");
            }
            offsets[i] = offset;
        }
        return offsets;
    }
    
    private static byte[][] readIndexData(final CFFDataInput input) throws IOException {
        final int[] offsets = readIndexDataOffsets(input);
        if (offsets == null) {
            return null;
        }
        final int count = offsets.length - 1;
        final byte[][] indexDataValues = new byte[count][];
        for (int i = 0; i < count; ++i) {
            final int length = offsets[i + 1] - offsets[i];
            indexDataValues[i] = input.readBytes(length);
        }
        return indexDataValues;
    }
    
    private static String[] readStringIndexData(final CFFDataInput input) throws IOException {
        final int[] offsets = readIndexDataOffsets(input);
        if (offsets == null) {
            return null;
        }
        final int count = offsets.length - 1;
        final String[] indexDataValues = new String[count];
        for (int i = 0; i < count; ++i) {
            final int length = offsets[i + 1] - offsets[i];
            if (length < 0) {
                throw new IOException("Negative index data length + " + length + " at " + i + ": offsets[" + (i + 1) + "]=" + offsets[i + 1] + ", offsets[" + i + "]=" + offsets[i]);
            }
            indexDataValues[i] = new String(input.readBytes(length), Charsets.ISO_8859_1);
        }
        return indexDataValues;
    }
    
    private static DictData readDictData(final CFFDataInput input) throws IOException {
        final DictData dict = new DictData();
        while (input.hasRemaining()) {
            dict.add(readEntry(input));
        }
        return dict;
    }
    
    private static DictData readDictData(final CFFDataInput input, final int dictSize) throws IOException {
        final DictData dict = new DictData();
        final int endPosition = input.getPosition() + dictSize;
        while (input.getPosition() < endPosition) {
            dict.add(readEntry(input));
        }
        return dict;
    }
    
    private static DictData.Entry readEntry(final CFFDataInput input) throws IOException {
        final DictData.Entry entry = new DictData.Entry();
        while (true) {
            final int b0 = input.readUnsignedByte();
            if (b0 >= 0 && b0 <= 21) {
                entry.operator = readOperator(input, b0);
                return entry;
            }
            if (b0 == 28 || b0 == 29) {
                entry.operands.add(readIntegerNumber(input, b0));
            }
            else if (b0 == 30) {
                entry.operands.add(readRealNumber(input, b0));
            }
            else {
                if (b0 < 32 || b0 > 254) {
                    throw new IOException("invalid DICT data b0 byte: " + b0);
                }
                entry.operands.add(readIntegerNumber(input, b0));
            }
        }
    }
    
    private static CFFOperator readOperator(final CFFDataInput input, final int b0) throws IOException {
        final CFFOperator.Key key = readOperatorKey(input, b0);
        return CFFOperator.getOperator(key);
    }
    
    private static CFFOperator.Key readOperatorKey(final CFFDataInput input, final int b0) throws IOException {
        if (b0 == 12) {
            final int b = input.readUnsignedByte();
            return new CFFOperator.Key(b0, b);
        }
        return new CFFOperator.Key(b0);
    }
    
    private static Integer readIntegerNumber(final CFFDataInput input, final int b0) throws IOException {
        if (b0 == 28) {
            return (int)input.readShort();
        }
        if (b0 == 29) {
            return input.readInt();
        }
        if (b0 >= 32 && b0 <= 246) {
            return b0 - 139;
        }
        if (b0 >= 247 && b0 <= 250) {
            final int b = input.readUnsignedByte();
            return (b0 - 247) * 256 + b + 108;
        }
        if (b0 >= 251 && b0 <= 254) {
            final int b = input.readUnsignedByte();
            return -(b0 - 251) * 256 - b - 108;
        }
        throw new IllegalArgumentException();
    }
    
    private static Double readRealNumber(final CFFDataInput input, final int b0) throws IOException {
        final StringBuilder sb = new StringBuilder();
        boolean done = false;
        boolean exponentMissing = false;
        boolean hasExponent = false;
        while (!done) {
            final int b = input.readUnsignedByte();
            final int[] array;
            final int[] nibbles = array = new int[] { b / 16, b % 16 };
            for (final int nibble : array) {
                switch (nibble) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9: {
                        sb.append(nibble);
                        exponentMissing = false;
                        break;
                    }
                    case 10: {
                        sb.append(".");
                        break;
                    }
                    case 11: {
                        if (hasExponent) {
                            CFFParser.LOG.warn("duplicate 'E' ignored after " + (Object)sb);
                            break;
                        }
                        sb.append("E");
                        exponentMissing = true;
                        hasExponent = true;
                        break;
                    }
                    case 12: {
                        if (hasExponent) {
                            CFFParser.LOG.warn("duplicate 'E-' ignored after " + (Object)sb);
                            break;
                        }
                        sb.append("E-");
                        exponentMissing = true;
                        hasExponent = true;
                        break;
                    }
                    case 13: {
                        break;
                    }
                    case 14: {
                        sb.append("-");
                        break;
                    }
                    case 15: {
                        done = true;
                        break;
                    }
                    default: {
                        throw new IllegalArgumentException();
                    }
                }
            }
        }
        if (exponentMissing) {
            sb.append("0");
        }
        if (sb.length() == 0) {
            return 0.0;
        }
        try {
            return Double.valueOf(sb.toString());
        }
        catch (final NumberFormatException ex) {
            throw new IOException(ex);
        }
    }
    
    private CFFFont parseFont(final CFFDataInput input, final String name, final byte[] topDictIndex) throws IOException {
        final CFFDataInput topDictInput = new CFFDataInput(topDictIndex);
        final DictData topDict = readDictData(topDictInput);
        final DictData.Entry syntheticBaseEntry = topDict.getEntry("SyntheticBase");
        if (syntheticBaseEntry != null) {
            throw new IOException("Synthetic Fonts are not supported");
        }
        final boolean isCIDFont = topDict.getEntry("ROS") != null;
        CFFFont font;
        if (isCIDFont) {
            font = new CFFCIDFont();
            final DictData.Entry rosEntry = topDict.getEntry("ROS");
            ((CFFCIDFont)font).setRegistry(this.readString(rosEntry.getNumber(0).intValue()));
            ((CFFCIDFont)font).setOrdering(this.readString(rosEntry.getNumber(1).intValue()));
            ((CFFCIDFont)font).setSupplement(rosEntry.getNumber(2).intValue());
        }
        else {
            font = new CFFType1Font();
        }
        font.setName(this.debugFontName = name);
        font.addValueToTopDict("version", this.getString(topDict, "version"));
        font.addValueToTopDict("Notice", this.getString(topDict, "Notice"));
        font.addValueToTopDict("Copyright", this.getString(topDict, "Copyright"));
        font.addValueToTopDict("FullName", this.getString(topDict, "FullName"));
        font.addValueToTopDict("FamilyName", this.getString(topDict, "FamilyName"));
        font.addValueToTopDict("Weight", this.getString(topDict, "Weight"));
        font.addValueToTopDict("isFixedPitch", topDict.getBoolean("isFixedPitch", false));
        font.addValueToTopDict("ItalicAngle", topDict.getNumber("ItalicAngle", 0));
        font.addValueToTopDict("UnderlinePosition", topDict.getNumber("UnderlinePosition", -100));
        font.addValueToTopDict("UnderlineThickness", topDict.getNumber("UnderlineThickness", 50));
        font.addValueToTopDict("PaintType", topDict.getNumber("PaintType", 0));
        font.addValueToTopDict("CharstringType", topDict.getNumber("CharstringType", 2));
        font.addValueToTopDict("FontMatrix", topDict.getArray("FontMatrix", Arrays.asList(0.001, 0.0, 0.0, 0.001, 0.0, 0.0)));
        font.addValueToTopDict("UniqueID", topDict.getNumber("UniqueID", null));
        font.addValueToTopDict("FontBBox", topDict.getArray("FontBBox", Arrays.asList(0, 0, 0, 0)));
        font.addValueToTopDict("StrokeWidth", topDict.getNumber("StrokeWidth", 0));
        font.addValueToTopDict("XUID", topDict.getArray("XUID", null));
        final DictData.Entry charStringsEntry = topDict.getEntry("CharStrings");
        final int charStringsOffset = charStringsEntry.getNumber(0).intValue();
        input.setPosition(charStringsOffset);
        final byte[][] charStringsIndex = readIndexData(input);
        final DictData.Entry charsetEntry = topDict.getEntry("charset");
        CFFCharset charset;
        if (charsetEntry != null) {
            final int charsetId = charsetEntry.getNumber(0).intValue();
            if (!isCIDFont && charsetId == 0) {
                charset = CFFISOAdobeCharset.getInstance();
            }
            else if (!isCIDFont && charsetId == 1) {
                charset = CFFExpertCharset.getInstance();
            }
            else if (!isCIDFont && charsetId == 2) {
                charset = CFFExpertSubsetCharset.getInstance();
            }
            else {
                input.setPosition(charsetId);
                charset = this.readCharset(input, charStringsIndex.length, isCIDFont);
            }
        }
        else if (isCIDFont) {
            charset = new EmptyCharset(charStringsIndex.length);
        }
        else {
            charset = CFFISOAdobeCharset.getInstance();
        }
        font.setCharset(charset);
        font.charStrings = charStringsIndex;
        if (isCIDFont) {
            this.parseCIDFontDicts(input, topDict, (CFFCIDFont)font, charStringsIndex.length);
            List<Number> privMatrix = null;
            final List<Map<String, Object>> fontDicts = ((CFFCIDFont)font).getFontDicts();
            if (!fontDicts.isEmpty() && fontDicts.get(0).containsKey("FontMatrix")) {
                privMatrix = (List)fontDicts.get(0).get("FontMatrix");
            }
            final List<Number> matrix = topDict.getArray("FontMatrix", null);
            if (matrix == null) {
                if (privMatrix != null) {
                    font.addValueToTopDict("FontMatrix", privMatrix);
                }
                else {
                    font.addValueToTopDict("FontMatrix", topDict.getArray("FontMatrix", Arrays.asList(0.001, 0.0, 0.0, 0.001, 0.0, 0.0)));
                }
            }
            else if (privMatrix != null) {
                this.concatenateMatrix(matrix, privMatrix);
            }
        }
        else {
            this.parseType1Dicts(input, topDict, (CFFType1Font)font, charset);
        }
        return font;
    }
    
    private void concatenateMatrix(final List<Number> matrixDest, final List<Number> matrixConcat) {
        final double a1 = matrixDest.get(0).doubleValue();
        final double b1 = matrixDest.get(1).doubleValue();
        final double c1 = matrixDest.get(2).doubleValue();
        final double d1 = matrixDest.get(3).doubleValue();
        final double x1 = matrixDest.get(4).doubleValue();
        final double y1 = matrixDest.get(5).doubleValue();
        final double a2 = matrixConcat.get(0).doubleValue();
        final double b2 = matrixConcat.get(1).doubleValue();
        final double c2 = matrixConcat.get(2).doubleValue();
        final double d2 = matrixConcat.get(3).doubleValue();
        final double x2 = matrixConcat.get(4).doubleValue();
        final double y2 = matrixConcat.get(5).doubleValue();
        matrixDest.set(0, a1 * a2 + b1 * c2);
        matrixDest.set(1, a1 * b2 + b1 * d1);
        matrixDest.set(2, c1 * a2 + d1 * c2);
        matrixDest.set(3, c1 * b2 + d1 * d2);
        matrixDest.set(4, x1 * a2 + y1 * c2 + x2);
        matrixDest.set(5, x1 * b2 + y1 * d2 + y2);
    }
    
    private void parseCIDFontDicts(final CFFDataInput input, final DictData topDict, final CFFCIDFont font, final int nrOfcharStrings) throws IOException {
        final DictData.Entry fdArrayEntry = topDict.getEntry("FDArray");
        if (fdArrayEntry == null) {
            throw new IOException("FDArray is missing for a CIDKeyed Font.");
        }
        final int fontDictOffset = fdArrayEntry.getNumber(0).intValue();
        input.setPosition(fontDictOffset);
        final byte[][] fdIndex = readIndexData(input);
        if (fdIndex == null) {
            throw new IOException("Font dict index is missing for a CIDKeyed Font");
        }
        final List<Map<String, Object>> privateDictionaries = new LinkedList<Map<String, Object>>();
        final List<Map<String, Object>> fontDictionaries = new LinkedList<Map<String, Object>>();
        for (final byte[] bytes : fdIndex) {
            final CFFDataInput fontDictInput = new CFFDataInput(bytes);
            final DictData fontDict = readDictData(fontDictInput);
            final DictData.Entry privateEntry = fontDict.getEntry("Private");
            if (privateEntry == null) {
                throw new IOException("Font DICT invalid without \"Private\" entry");
            }
            final Map<String, Object> fontDictMap = new LinkedHashMap<String, Object>(4);
            fontDictMap.put("FontName", this.getString(fontDict, "FontName"));
            fontDictMap.put("FontType", fontDict.getNumber("FontType", 0));
            fontDictMap.put("FontBBox", fontDict.getArray("FontBBox", null));
            fontDictMap.put("FontMatrix", fontDict.getArray("FontMatrix", null));
            fontDictionaries.add(fontDictMap);
            final int privateOffset = privateEntry.getNumber(1).intValue();
            input.setPosition(privateOffset);
            final int privateSize = privateEntry.getNumber(0).intValue();
            final DictData privateDict = readDictData(input, privateSize);
            final Map<String, Object> privDict = this.readPrivateDict(privateDict);
            privateDictionaries.add(privDict);
            final int localSubrOffset = (int)privateDict.getNumber("Subrs", 0);
            if (localSubrOffset > 0) {
                input.setPosition(privateOffset + localSubrOffset);
                privDict.put("Subrs", readIndexData(input));
            }
        }
        final DictData.Entry fdSelectEntry = topDict.getEntry("FDSelect");
        final int fdSelectPos = fdSelectEntry.getNumber(0).intValue();
        input.setPosition(fdSelectPos);
        final FDSelect fdSelect = readFDSelect(input, nrOfcharStrings, font);
        font.setFontDict(fontDictionaries);
        font.setPrivDict(privateDictionaries);
        font.setFdSelect(fdSelect);
    }
    
    private Map<String, Object> readPrivateDict(final DictData privateDict) {
        final Map<String, Object> privDict = new LinkedHashMap<String, Object>(17);
        privDict.put("BlueValues", privateDict.getDelta("BlueValues", null));
        privDict.put("OtherBlues", privateDict.getDelta("OtherBlues", null));
        privDict.put("FamilyBlues", privateDict.getDelta("FamilyBlues", null));
        privDict.put("FamilyOtherBlues", privateDict.getDelta("FamilyOtherBlues", null));
        privDict.put("BlueScale", privateDict.getNumber("BlueScale", 0.039625));
        privDict.put("BlueShift", privateDict.getNumber("BlueShift", 7));
        privDict.put("BlueFuzz", privateDict.getNumber("BlueFuzz", 1));
        privDict.put("StdHW", privateDict.getNumber("StdHW", null));
        privDict.put("StdVW", privateDict.getNumber("StdVW", null));
        privDict.put("StemSnapH", privateDict.getDelta("StemSnapH", null));
        privDict.put("StemSnapV", privateDict.getDelta("StemSnapV", null));
        privDict.put("ForceBold", privateDict.getBoolean("ForceBold", false));
        privDict.put("LanguageGroup", privateDict.getNumber("LanguageGroup", 0));
        privDict.put("ExpansionFactor", privateDict.getNumber("ExpansionFactor", 0.06));
        privDict.put("initialRandomSeed", privateDict.getNumber("initialRandomSeed", 0));
        privDict.put("defaultWidthX", privateDict.getNumber("defaultWidthX", 0));
        privDict.put("nominalWidthX", privateDict.getNumber("nominalWidthX", 0));
        return privDict;
    }
    
    private void parseType1Dicts(final CFFDataInput input, final DictData topDict, final CFFType1Font font, final CFFCharset charset) throws IOException {
        final DictData.Entry encodingEntry = topDict.getEntry("Encoding");
        final int encodingId = (encodingEntry != null) ? encodingEntry.getNumber(0).intValue() : 0;
        CFFEncoding encoding = null;
        switch (encodingId) {
            case 0: {
                encoding = CFFStandardEncoding.getInstance();
                break;
            }
            case 1: {
                encoding = CFFExpertEncoding.getInstance();
                break;
            }
            default: {
                input.setPosition(encodingId);
                encoding = this.readEncoding(input, charset);
                break;
            }
        }
        font.setEncoding(encoding);
        final DictData.Entry privateEntry = topDict.getEntry("Private");
        if (privateEntry == null) {
            throw new IOException("Private dictionary entry missing for font " + font.fontName);
        }
        final int privateOffset = privateEntry.getNumber(1).intValue();
        input.setPosition(privateOffset);
        final int privateSize = privateEntry.getNumber(0).intValue();
        final DictData privateDict = readDictData(input, privateSize);
        final Map<String, Object> privDict = this.readPrivateDict(privateDict);
        for (final Map.Entry<String, Object> entry : privDict.entrySet()) {
            font.addToPrivateDict(entry.getKey(), entry.getValue());
        }
        final int localSubrOffset = (int)privateDict.getNumber("Subrs", 0);
        if (localSubrOffset > 0) {
            input.setPosition(privateOffset + localSubrOffset);
            font.addToPrivateDict("Subrs", readIndexData(input));
        }
    }
    
    private String readString(final int index) {
        if (index >= 0 && index <= 390) {
            return CFFStandardString.getName(index);
        }
        if (index - 391 < this.stringIndex.length) {
            return this.stringIndex[index - 391];
        }
        return "SID" + index;
    }
    
    private String getString(final DictData dict, final String name) {
        final DictData.Entry entry = dict.getEntry(name);
        return (entry != null) ? this.readString(entry.getNumber(0).intValue()) : null;
    }
    
    private CFFEncoding readEncoding(final CFFDataInput dataInput, final CFFCharset charset) throws IOException {
        final int format = dataInput.readCard8();
        final int baseFormat = format & 0x7F;
        switch (baseFormat) {
            case 0: {
                return this.readFormat0Encoding(dataInput, charset, format);
            }
            case 1: {
                return this.readFormat1Encoding(dataInput, charset, format);
            }
            default: {
                throw new IllegalArgumentException();
            }
        }
    }
    
    private Format0Encoding readFormat0Encoding(final CFFDataInput dataInput, final CFFCharset charset, final int format) throws IOException {
        final Format0Encoding encoding = new Format0Encoding();
        encoding.format = format;
        encoding.nCodes = dataInput.readCard8();
        encoding.add(0, 0, ".notdef");
        for (int gid = 1; gid <= encoding.nCodes; ++gid) {
            final int code = dataInput.readCard8();
            final int sid = charset.getSIDForGID(gid);
            encoding.add(code, sid, this.readString(sid));
        }
        if ((format & 0x80) != 0x0) {
            this.readSupplement(dataInput, encoding);
        }
        return encoding;
    }
    
    private Format1Encoding readFormat1Encoding(final CFFDataInput dataInput, final CFFCharset charset, final int format) throws IOException {
        final Format1Encoding encoding = new Format1Encoding();
        encoding.format = format;
        encoding.nRanges = dataInput.readCard8();
        encoding.add(0, 0, ".notdef");
        int gid = 1;
        for (int i = 0; i < encoding.nRanges; ++i) {
            final int rangeFirst = dataInput.readCard8();
            for (int rangeLeft = dataInput.readCard8(), j = 0; j < 1 + rangeLeft; ++j) {
                final int sid = charset.getSIDForGID(gid);
                final int code = rangeFirst + j;
                encoding.add(code, sid, this.readString(sid));
                ++gid;
            }
        }
        if ((format & 0x80) != 0x0) {
            this.readSupplement(dataInput, encoding);
        }
        return encoding;
    }
    
    private void readSupplement(final CFFDataInput dataInput, final CFFBuiltInEncoding encoding) throws IOException {
        encoding.nSups = dataInput.readCard8();
        encoding.supplement = new CFFBuiltInEncoding.Supplement[encoding.nSups];
        for (int i = 0; i < encoding.supplement.length; ++i) {
            final CFFBuiltInEncoding.Supplement supplement = new CFFBuiltInEncoding.Supplement();
            supplement.code = dataInput.readCard8();
            supplement.sid = dataInput.readSID();
            supplement.name = this.readString(supplement.sid);
            encoding.supplement[i] = supplement;
            encoding.add(supplement.code, supplement.sid, this.readString(supplement.sid));
        }
    }
    
    private static FDSelect readFDSelect(final CFFDataInput dataInput, final int nGlyphs, final CFFCIDFont ros) throws IOException {
        final int format = dataInput.readCard8();
        switch (format) {
            case 0: {
                return readFormat0FDSelect(dataInput, format, nGlyphs, ros);
            }
            case 3: {
                return readFormat3FDSelect(dataInput, format, nGlyphs, ros);
            }
            default: {
                throw new IllegalArgumentException();
            }
        }
    }
    
    private static Format0FDSelect readFormat0FDSelect(final CFFDataInput dataInput, final int format, final int nGlyphs, final CFFCIDFont ros) throws IOException {
        final Format0FDSelect fdselect = new Format0FDSelect(ros);
        fdselect.format = format;
        fdselect.fds = new int[nGlyphs];
        for (int i = 0; i < fdselect.fds.length; ++i) {
            fdselect.fds[i] = dataInput.readCard8();
        }
        return fdselect;
    }
    
    private static Format3FDSelect readFormat3FDSelect(final CFFDataInput dataInput, final int format, final int nGlyphs, final CFFCIDFont ros) throws IOException {
        final Format3FDSelect fdselect = new Format3FDSelect(ros);
        fdselect.format = format;
        fdselect.nbRanges = dataInput.readCard16();
        fdselect.range3 = new Range3[fdselect.nbRanges];
        for (int i = 0; i < fdselect.nbRanges; ++i) {
            final Range3 r3 = new Range3();
            r3.first = dataInput.readCard16();
            r3.fd = dataInput.readCard8();
            fdselect.range3[i] = r3;
        }
        fdselect.sentinel = dataInput.readCard16();
        return fdselect;
    }
    
    private CFFCharset readCharset(final CFFDataInput dataInput, final int nGlyphs, final boolean isCIDFont) throws IOException {
        final int format = dataInput.readCard8();
        switch (format) {
            case 0: {
                return this.readFormat0Charset(dataInput, format, nGlyphs, isCIDFont);
            }
            case 1: {
                return this.readFormat1Charset(dataInput, format, nGlyphs, isCIDFont);
            }
            case 2: {
                return this.readFormat2Charset(dataInput, format, nGlyphs, isCIDFont);
            }
            default: {
                throw new IllegalArgumentException();
            }
        }
    }
    
    private Format0Charset readFormat0Charset(final CFFDataInput dataInput, final int format, final int nGlyphs, final boolean isCIDFont) throws IOException {
        final Format0Charset charset = new Format0Charset(isCIDFont);
        charset.format = format;
        if (isCIDFont) {
            charset.addCID(0, 0);
        }
        else {
            charset.addSID(0, 0, ".notdef");
        }
        for (int gid = 1; gid < nGlyphs; ++gid) {
            final int sid = dataInput.readSID();
            if (isCIDFont) {
                charset.addCID(gid, sid);
            }
            else {
                charset.addSID(gid, sid, this.readString(sid));
            }
        }
        return charset;
    }
    
    private Format1Charset readFormat1Charset(final CFFDataInput dataInput, final int format, final int nGlyphs, final boolean isCIDFont) throws IOException {
        final Format1Charset charset = new Format1Charset(isCIDFont);
        charset.format = format;
        if (isCIDFont) {
            charset.addCID(0, 0);
            charset.rangesCID2GID = (List<RangeMapping>)new ArrayList();
        }
        else {
            charset.addSID(0, 0, ".notdef");
        }
        int rangeLeft;
        for (int gid = 1; gid < nGlyphs; gid += rangeLeft, ++gid) {
            final int rangeFirst = dataInput.readSID();
            rangeLeft = dataInput.readCard8();
            if (!isCIDFont) {
                for (int j = 0; j < 1 + rangeLeft; ++j) {
                    final int sid = rangeFirst + j;
                    charset.addSID(gid + j, sid, this.readString(sid));
                }
            }
            else {
                charset.rangesCID2GID.add(new RangeMapping(gid, rangeFirst, rangeLeft));
            }
        }
        return charset;
    }
    
    private Format2Charset readFormat2Charset(final CFFDataInput dataInput, final int format, final int nGlyphs, final boolean isCIDFont) throws IOException {
        final Format2Charset charset = new Format2Charset(isCIDFont);
        charset.format = format;
        if (isCIDFont) {
            charset.addCID(0, 0);
            charset.rangesCID2GID = (List<RangeMapping>)new ArrayList();
        }
        else {
            charset.addSID(0, 0, ".notdef");
        }
        int nLeft;
        for (int gid = 1; gid < nGlyphs; gid += nLeft, ++gid) {
            final int first = dataInput.readSID();
            nLeft = dataInput.readCard16();
            if (!isCIDFont) {
                for (int j = 0; j < 1 + nLeft; ++j) {
                    final int sid = first + j;
                    charset.addSID(gid + j, sid, this.readString(sid));
                }
            }
            else {
                charset.rangesCID2GID.add(new RangeMapping(gid, first, nLeft));
            }
        }
        return charset;
    }
    
    @Override
    public String toString() {
        return this.getClass().getSimpleName() + "[" + this.debugFontName + "]";
    }
    
    static {
        LOG = LogFactory.getLog(CFFParser.class);
    }
    
    private static final class Format3FDSelect extends FDSelect
    {
        private int format;
        private int nbRanges;
        private Range3[] range3;
        private int sentinel;
        
        private Format3FDSelect(final CFFCIDFont owner) {
            super(owner);
        }
        
        @Override
        public int getFDIndex(final int gid) {
            for (int i = 0; i < this.nbRanges; ++i) {
                if (this.range3[i].first <= gid) {
                    if (i + 1 < this.nbRanges) {
                        if (this.range3[i + 1].first > gid) {
                            return this.range3[i].fd;
                        }
                    }
                    else {
                        if (this.sentinel > gid) {
                            return this.range3[i].fd;
                        }
                        return -1;
                    }
                }
            }
            return 0;
        }
        
        @Override
        public String toString() {
            return this.getClass().getName() + "[format=" + this.format + " nbRanges=" + this.nbRanges + ", range3=" + Arrays.toString(this.range3) + " sentinel=" + this.sentinel + "]";
        }
    }
    
    private static final class Range3
    {
        private int first;
        private int fd;
        
        @Override
        public String toString() {
            return this.getClass().getName() + "[first=" + this.first + ", fd=" + this.fd + "]";
        }
    }
    
    private static class Format0FDSelect extends FDSelect
    {
        private int format;
        private int[] fds;
        
        private Format0FDSelect(final CFFCIDFont owner) {
            super(owner);
        }
        
        @Override
        public int getFDIndex(final int gid) {
            if (gid < this.fds.length) {
                return this.fds[gid];
            }
            return 0;
        }
        
        @Override
        public String toString() {
            return this.getClass().getName() + "[fds=" + Arrays.toString(this.fds) + "]";
        }
    }
    
    private static class Header
    {
        private int major;
        private int minor;
        private int hdrSize;
        private int offSize;
        
        @Override
        public String toString() {
            return this.getClass().getName() + "[major=" + this.major + ", minor=" + this.minor + ", hdrSize=" + this.hdrSize + ", offSize=" + this.offSize + "]";
        }
    }
    
    private static class DictData
    {
        private final Map<String, Entry> entries;
        
        private DictData() {
            this.entries = new HashMap<String, Entry>();
        }
        
        public void add(final Entry entry) {
            if (entry.operator != null) {
                this.entries.put(entry.operator.getName(), entry);
            }
        }
        
        public Entry getEntry(final String name) {
            return this.entries.get(name);
        }
        
        public Boolean getBoolean(final String name, final boolean defaultValue) {
            final Entry entry = this.getEntry(name);
            return (entry != null && !entry.getArray().isEmpty()) ? entry.getBoolean(0) : defaultValue;
        }
        
        public List<Number> getArray(final String name, final List<Number> defaultValue) {
            final Entry entry = this.getEntry(name);
            return (entry != null && !entry.getArray().isEmpty()) ? entry.getArray() : defaultValue;
        }
        
        public Number getNumber(final String name, final Number defaultValue) {
            final Entry entry = this.getEntry(name);
            return (entry != null && !entry.getArray().isEmpty()) ? entry.getNumber(0) : defaultValue;
        }
        
        public List<Number> getDelta(final String name, final List<Number> defaultValue) {
            final Entry entry = this.getEntry(name);
            return (entry != null && !entry.getArray().isEmpty()) ? entry.getDelta() : defaultValue;
        }
        
        @Override
        public String toString() {
            return this.getClass().getName() + "[entries=" + this.entries + "]";
        }
        
        private static class Entry
        {
            private List<Number> operands;
            private CFFOperator operator;
            
            private Entry() {
                this.operands = new ArrayList<Number>();
                this.operator = null;
            }
            
            public Number getNumber(final int index) {
                return this.operands.get(index);
            }
            
            public Boolean getBoolean(final int index) {
                final Number operand = this.operands.get(index);
                if (operand instanceof Integer) {
                    switch (operand.intValue()) {
                        case 0: {
                            return Boolean.FALSE;
                        }
                        case 1: {
                            return Boolean.TRUE;
                        }
                    }
                }
                throw new IllegalArgumentException();
            }
            
            public List<Number> getArray() {
                return this.operands;
            }
            
            public List<Number> getDelta() {
                final List<Number> result = new ArrayList<Number>(this.operands);
                for (int i = 1; i < result.size(); ++i) {
                    final Number previous = result.get(i - 1);
                    final Number current = result.get(i);
                    final Integer sum = previous.intValue() + current.intValue();
                    result.set(i, sum);
                }
                return result;
            }
            
            @Override
            public String toString() {
                return this.getClass().getName() + "[operands=" + this.operands + ", operator=" + this.operator + "]";
            }
        }
    }
    
    abstract static class CFFBuiltInEncoding extends CFFEncoding
    {
        private int nSups;
        private Supplement[] supplement;
        
        static class Supplement
        {
            private int code;
            private int sid;
            private String name;
            
            public int getCode() {
                return this.code;
            }
            
            public int getSID() {
                return this.sid;
            }
            
            public String getName() {
                return this.name;
            }
            
            @Override
            public String toString() {
                return this.getClass().getName() + "[code=" + this.code + ", sid=" + this.sid + "]";
            }
        }
    }
    
    private static class Format0Encoding extends CFFBuiltInEncoding
    {
        private int format;
        private int nCodes;
        
        @Override
        public String toString() {
            return this.getClass().getName() + "[format=" + this.format + ", nCodes=" + this.nCodes + ", supplement=" + Arrays.toString(this.supplement) + "]";
        }
    }
    
    private static class Format1Encoding extends CFFBuiltInEncoding
    {
        private int format;
        private int nRanges;
        
        @Override
        public String toString() {
            return this.getClass().getName() + "[format=" + this.format + ", nRanges=" + this.nRanges + ", supplement=" + Arrays.toString(this.supplement) + "]";
        }
    }
    
    abstract static class EmbeddedCharset extends CFFCharset
    {
        protected EmbeddedCharset(final boolean isCIDFont) {
            super(isCIDFont);
        }
    }
    
    private static class EmptyCharset extends EmbeddedCharset
    {
        protected EmptyCharset(final int numCharStrings) {
            super(true);
            this.addCID(0, 0);
            for (int i = 1; i <= numCharStrings; ++i) {
                this.addCID(i, i);
            }
        }
        
        @Override
        public String toString() {
            return this.getClass().getName();
        }
    }
    
    private static class Format0Charset extends EmbeddedCharset
    {
        private int format;
        
        protected Format0Charset(final boolean isCIDFont) {
            super(isCIDFont);
        }
        
        @Override
        public String toString() {
            return this.getClass().getName() + "[format=" + this.format + "]";
        }
    }
    
    private static class Format1Charset extends EmbeddedCharset
    {
        private int format;
        private List<RangeMapping> rangesCID2GID;
        
        protected Format1Charset(final boolean isCIDFont) {
            super(isCIDFont);
        }
        
        @Override
        public int getCIDForGID(final int gid) {
            if (this.isCIDFont()) {
                for (final RangeMapping mapping : this.rangesCID2GID) {
                    if (mapping.isInRange(gid)) {
                        return mapping.mapValue(gid);
                    }
                }
            }
            return super.getCIDForGID(gid);
        }
        
        @Override
        public int getGIDForCID(final int cid) {
            if (this.isCIDFont()) {
                for (final RangeMapping mapping : this.rangesCID2GID) {
                    if (mapping.isInReverseRange(cid)) {
                        return mapping.mapReverseValue(cid);
                    }
                }
            }
            return super.getGIDForCID(cid);
        }
        
        @Override
        public String toString() {
            return this.getClass().getName() + "[format=" + this.format + "]";
        }
    }
    
    private static class Format2Charset extends EmbeddedCharset
    {
        private int format;
        private List<RangeMapping> rangesCID2GID;
        
        protected Format2Charset(final boolean isCIDFont) {
            super(isCIDFont);
        }
        
        @Override
        public int getCIDForGID(final int gid) {
            for (final RangeMapping mapping : this.rangesCID2GID) {
                if (mapping.isInRange(gid)) {
                    return mapping.mapValue(gid);
                }
            }
            return super.getCIDForGID(gid);
        }
        
        @Override
        public int getGIDForCID(final int cid) {
            for (final RangeMapping mapping : this.rangesCID2GID) {
                if (mapping.isInReverseRange(cid)) {
                    return mapping.mapReverseValue(cid);
                }
            }
            return super.getGIDForCID(cid);
        }
        
        @Override
        public String toString() {
            return this.getClass().getName() + "[format=" + this.format + "]";
        }
    }
    
    private static final class RangeMapping
    {
        private final int startValue;
        private final int endValue;
        private final int startMappedValue;
        private final int endMappedValue;
        
        private RangeMapping(final int startGID, final int first, final int nLeft) {
            this.startValue = startGID;
            this.endValue = this.startValue + nLeft;
            this.startMappedValue = first;
            this.endMappedValue = this.startMappedValue + nLeft;
        }
        
        boolean isInRange(final int value) {
            return value >= this.startValue && value <= this.endValue;
        }
        
        boolean isInReverseRange(final int value) {
            return value >= this.startMappedValue && value <= this.endMappedValue;
        }
        
        int mapValue(final int value) {
            if (this.isInRange(value)) {
                return this.startMappedValue + (value - this.startValue);
            }
            return 0;
        }
        
        int mapReverseValue(final int value) {
            if (this.isInReverseRange(value)) {
                return this.startValue + (value - this.startMappedValue);
            }
            return 0;
        }
        
        @Override
        public String toString() {
            return this.getClass().getName() + "[start value=" + this.startValue + ", end value=" + this.endValue + ", start mapped-value=" + this.startMappedValue + ", end mapped-value=" + this.endMappedValue + "]";
        }
    }
    
    public interface ByteSource
    {
        byte[] getBytes() throws IOException;
    }
}
