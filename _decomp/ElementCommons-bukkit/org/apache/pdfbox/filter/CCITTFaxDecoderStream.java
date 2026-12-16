// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.filter;

import java.util.Arrays;
import java.io.IOException;
import java.io.EOFException;
import java.io.InputStream;
import java.io.FilterInputStream;

final class CCITTFaxDecoderStream extends FilterInputStream
{
    private final int columns;
    private final byte[] decodedRow;
    private int decodedLength;
    private int decodedPos;
    private final int fillOrder;
    private final int type;
    private int[] changesReferenceRow;
    private int[] changesCurrentRow;
    private int changesReferenceRowCount;
    private int changesCurrentRowCount;
    private int lastChangingElement;
    private boolean optionG32D;
    private boolean optionG3Fill;
    private boolean optionUncompressed;
    private boolean optionByteAligned;
    int buffer;
    int bufferPos;
    static final short[][] BLACK_CODES;
    static final short[][] BLACK_RUN_LENGTHS;
    public static final short[][] WHITE_CODES;
    public static final short[][] WHITE_RUN_LENGTHS;
    static final Node EOL;
    static final Node FILL;
    static final Tree blackRunTree;
    static final Tree whiteRunTree;
    static final Tree eolOnlyTree;
    static final Tree codeTree;
    static final int VALUE_EOL = -2000;
    static final int VALUE_FILL = -1000;
    static final int VALUE_PASSMODE = -3000;
    static final int VALUE_HMODE = -4000;
    
    CCITTFaxDecoderStream(final InputStream stream, final int columns, final int type, final int fillOrder, final long options) {
        super(stream);
        this.lastChangingElement = 0;
        this.optionG32D = false;
        this.optionG3Fill = false;
        this.optionUncompressed = false;
        this.optionByteAligned = false;
        this.buffer = -1;
        this.bufferPos = -1;
        this.columns = columns;
        this.decodedRow = new byte[(columns + 7) / 8];
        this.type = type;
        this.fillOrder = fillOrder;
        this.changesReferenceRow = new int[columns + 2];
        this.changesCurrentRow = new int[columns + 2];
        switch (type) {
            case 2: {
                this.optionByteAligned = ((options & 0x8L) != 0x0L);
                break;
            }
            case 3: {
                this.optionG32D = ((options & 0x1L) != 0x0L);
                this.optionG3Fill = ((options & 0x4L) != 0x0L);
                this.optionUncompressed = ((options & 0x2L) != 0x0L);
                this.optionByteAligned = ((options & 0x8L) != 0x0L);
                break;
            }
            case 4: {
                this.optionUncompressed = ((options & 0x2L) != 0x0L);
                this.optionByteAligned = ((options & 0x4L) != 0x0L);
                break;
            }
        }
    }
    
    private void fetch() throws IOException {
        if (this.decodedPos >= this.decodedLength) {
            this.decodedLength = 0;
            try {
                this.decodeRow();
            }
            catch (final EOFException e) {
                if (this.decodedLength != 0) {
                    throw e;
                }
                this.decodedLength = -1;
            }
            this.decodedPos = 0;
        }
    }
    
    private void decode1D() throws IOException {
        int index = 0;
        boolean white = true;
        this.changesCurrentRowCount = 0;
        do {
            int completeRun;
            if (white) {
                completeRun = this.decodeRun(CCITTFaxDecoderStream.whiteRunTree);
            }
            else {
                completeRun = this.decodeRun(CCITTFaxDecoderStream.blackRunTree);
            }
            if (completeRun == -2000) {
                continue;
            }
            index += completeRun;
            this.changesCurrentRow[this.changesCurrentRowCount++] = index;
            white = !white;
        } while (index < this.columns);
    }
    
    private void decode2D() throws IOException {
        this.changesReferenceRowCount = this.changesCurrentRowCount;
        final int[] tmp = this.changesCurrentRow;
        this.changesCurrentRow = this.changesReferenceRow;
        this.changesReferenceRow = tmp;
        boolean white = true;
        int index = 0;
        this.changesCurrentRowCount = 0;
    Label_0035:
        while (index < this.columns) {
            Node n = CCITTFaxDecoderStream.codeTree.root;
            do {
                n = n.walk(this.readBit());
                if (n == null) {
                    continue Label_0035;
                }
            } while (!n.isLeaf);
            switch (n.value) {
                case -4000: {
                    int runLength = this.decodeRun(white ? CCITTFaxDecoderStream.whiteRunTree : CCITTFaxDecoderStream.blackRunTree);
                    index += runLength;
                    this.changesCurrentRow[this.changesCurrentRowCount++] = index;
                    runLength = this.decodeRun(white ? CCITTFaxDecoderStream.blackRunTree : CCITTFaxDecoderStream.whiteRunTree);
                    index += runLength;
                    this.changesCurrentRow[this.changesCurrentRowCount++] = index;
                    continue;
                }
                case -3000: {
                    final int pChangingElement = this.getNextChangingElement(index, white) + 1;
                    if (pChangingElement >= this.changesReferenceRowCount) {
                        index = this.columns;
                        continue;
                    }
                    index = this.changesReferenceRow[pChangingElement];
                    continue;
                }
                default: {
                    final int vChangingElement = this.getNextChangingElement(index, white);
                    if (vChangingElement >= this.changesReferenceRowCount || vChangingElement == -1) {
                        index = this.columns + n.value;
                    }
                    else {
                        index = this.changesReferenceRow[vChangingElement] + n.value;
                    }
                    this.changesCurrentRow[this.changesCurrentRowCount] = index;
                    ++this.changesCurrentRowCount;
                    white = !white;
                    continue;
                }
            }
        }
    }
    
    private int getNextChangingElement(final int a0, final boolean white) {
        int start = (this.lastChangingElement & 0xFFFFFFFE) + (white ? 0 : 1);
        if (start > 2) {
            start -= 2;
        }
        if (a0 == 0) {
            return start;
        }
        for (int i = start; i < this.changesReferenceRowCount; i += 2) {
            if (a0 < this.changesReferenceRow[i]) {
                return this.lastChangingElement = i;
            }
        }
        return -1;
    }
    
    private void decodeRowType2() throws IOException {
        if (this.optionByteAligned) {
            this.resetBuffer();
        }
        this.decode1D();
    }
    
    private void decodeRowType4() throws IOException {
        if (this.optionByteAligned) {
            this.resetBuffer();
        }
    Label_0011:
        while (true) {
            Node n = CCITTFaxDecoderStream.eolOnlyTree.root;
            do {
                n = n.walk(this.readBit());
                if (n == null) {
                    continue Label_0011;
                }
            } while (!n.isLeaf);
            break;
        }
        if (!this.optionG32D || this.readBit()) {
            this.decode1D();
        }
        else {
            this.decode2D();
        }
    }
    
    private void decodeRowType6() throws IOException {
        if (this.optionByteAligned) {
            this.resetBuffer();
        }
        this.decode2D();
    }
    
    private void decodeRow() throws IOException {
        switch (this.type) {
            case 2: {
                this.decodeRowType2();
                break;
            }
            case 3: {
                this.decodeRowType4();
                break;
            }
            case 4: {
                this.decodeRowType6();
                break;
            }
        }
        int index = 0;
        boolean white = true;
        this.lastChangingElement = 0;
        for (int i = 0; i <= this.changesCurrentRowCount; ++i) {
            int nextChange = this.columns;
            if (i != this.changesCurrentRowCount) {
                nextChange = this.changesCurrentRow[i];
            }
            if (nextChange > this.columns) {
                nextChange = this.columns;
            }
            int byteIndex = index / 8;
            while (index % 8 != 0 && nextChange - index > 0) {
                final byte[] decodedRow = this.decodedRow;
                final int n = byteIndex;
                decodedRow[n] |= (byte)(white ? 0 : (1 << 7 - index % 8));
                ++index;
            }
            if (index % 8 == 0) {
                byteIndex = index / 8;
                final byte value = (byte)(white ? 0 : 255);
                while (nextChange - index > 7) {
                    this.decodedRow[byteIndex] = value;
                    index += 8;
                    ++byteIndex;
                }
            }
            while (nextChange - index > 0) {
                if (index % 8 == 0) {
                    this.decodedRow[byteIndex] = 0;
                }
                final byte[] decodedRow2 = this.decodedRow;
                final int n2 = byteIndex;
                decodedRow2[n2] |= (byte)(white ? 0 : (1 << 7 - index % 8));
                ++index;
            }
            white = !white;
        }
        if (index != this.columns) {
            throw new IOException("Sum of run-lengths does not equal scan line width: " + index + " > " + this.columns);
        }
        this.decodedLength = (index + 7) / 8;
    }
    
    private int decodeRun(final Tree tree) throws IOException {
        int total = 0;
        Node n = tree.root;
        while (true) {
            final boolean bit = this.readBit();
            n = n.walk(bit);
            if (n == null) {
                throw new IOException("Unknown code in Huffman RLE stream");
            }
            if (!n.isLeaf) {
                continue;
            }
            total += n.value;
            if (n.value < 64) {
                return total;
            }
            n = tree.root;
        }
    }
    
    private void resetBuffer() {
        this.bufferPos = -1;
    }
    
    private boolean readBit() throws IOException {
        if (this.bufferPos < 0 || this.bufferPos > 7) {
            this.buffer = this.in.read();
            if (this.buffer == -1) {
                throw new EOFException("Unexpected end of Huffman RLE stream");
            }
            this.bufferPos = 0;
        }
        boolean isSet;
        if (this.fillOrder == 1) {
            isSet = ((this.buffer >> 7 - this.bufferPos & 0x1) == 0x1);
        }
        else {
            isSet = ((this.buffer >> this.bufferPos & 0x1) == 0x1);
        }
        ++this.bufferPos;
        if (this.bufferPos > 7) {
            this.bufferPos = -1;
        }
        return isSet;
    }
    
    @Override
    public int read() throws IOException {
        if (this.decodedLength < 0) {
            return 0;
        }
        if (this.decodedPos >= this.decodedLength) {
            this.fetch();
            if (this.decodedLength < 0) {
                return 0;
            }
        }
        return this.decodedRow[this.decodedPos++] & 0xFF;
    }
    
    @Override
    public int read(final byte[] b, final int off, final int len) throws IOException {
        if (this.decodedLength < 0) {
            Arrays.fill(b, off, off + len, (byte)0);
            return len;
        }
        if (this.decodedPos >= this.decodedLength) {
            this.fetch();
            if (this.decodedLength < 0) {
                Arrays.fill(b, off, off + len, (byte)0);
                return len;
            }
        }
        final int read = Math.min(this.decodedLength - this.decodedPos, len);
        System.arraycopy(this.decodedRow, this.decodedPos, b, off, read);
        this.decodedPos += read;
        return read;
    }
    
    @Override
    public long skip(final long n) throws IOException {
        if (this.decodedLength < 0) {
            return -1L;
        }
        if (this.decodedPos >= this.decodedLength) {
            this.fetch();
            if (this.decodedLength < 0) {
                return -1L;
            }
        }
        final int skipped = (int)Math.min(this.decodedLength - this.decodedPos, n);
        this.decodedPos += skipped;
        return skipped;
    }
    
    @Override
    public boolean markSupported() {
        return false;
    }
    
    @Override
    public synchronized void reset() throws IOException {
        throw new IOException("mark/reset not supported");
    }
    
    static {
        BLACK_CODES = new short[][] { { 2, 3 }, { 2, 3 }, { 2, 3 }, { 3 }, { 4, 5 }, { 4, 5, 7 }, { 4, 7 }, { 24 }, { 23, 24, 55, 8, 15 }, { 23, 24, 40, 55, 103, 104, 108, 8, 12, 13 }, { 18, 19, 20, 21, 22, 23, 28, 29, 30, 31, 36, 39, 40, 43, 44, 51, 52, 53, 55, 56, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 200, 201, 202, 203, 204, 205, 210, 211, 212, 213, 214, 215, 218, 219 }, { 74, 75, 76, 77, 82, 83, 84, 85, 90, 91, 100, 101, 108, 109, 114, 115, 116, 117, 118, 119 } };
        BLACK_RUN_LENGTHS = new short[][] { { 3, 2 }, { 1, 4 }, { 6, 5 }, { 7 }, { 9, 8 }, { 10, 11, 12 }, { 13, 14 }, { 15 }, { 16, 17, 0, 18, 64 }, { 24, 25, 23, 22, 19, 20, 21, 1792, 1856, 1920 }, { 1984, 2048, 2112, 2176, 2240, 2304, 2368, 2432, 2496, 2560, 52, 55, 56, 59, 60, 320, 384, 448, 53, 54, 50, 51, 44, 45, 46, 47, 57, 58, 61, 256, 48, 49, 62, 63, 30, 31, 32, 33, 40, 41, 128, 192, 26, 27, 28, 29, 34, 35, 36, 37, 38, 39, 42, 43 }, { 640, 704, 768, 832, 1280, 1344, 1408, 1472, 1536, 1600, 1664, 1728, 512, 576, 896, 960, 1024, 1088, 1152, 1216 } };
        WHITE_CODES = new short[][] { { 7, 8, 11, 12, 14, 15 }, { 18, 19, 20, 27, 7, 8 }, { 23, 24, 42, 43, 3, 52, 53, 7, 8 }, { 19, 23, 24, 36, 39, 40, 43, 3, 55, 4, 8, 12 }, { 18, 19, 20, 21, 22, 23, 26, 27, 2, 36, 37, 40, 41, 42, 43, 44, 45, 3, 50, 51, 52, 53, 54, 55, 4, 74, 75, 5, 82, 83, 84, 85, 88, 89, 90, 91, 100, 101, 103, 104, 10, 11 }, { 152, 153, 154, 155, 204, 205, 210, 211, 212, 213, 214, 215, 216, 217, 218, 219 }, new short[0], { 8, 12, 13 }, { 18, 19, 20, 21, 22, 23, 28, 29, 30, 31 } };
        WHITE_RUN_LENGTHS = new short[][] { { 2, 3, 4, 5, 6, 7 }, { 128, 8, 9, 64, 10, 11 }, { 192, 1664, 16, 17, 13, 14, 15, 1, 12 }, { 26, 21, 28, 27, 18, 24, 25, 22, 256, 23, 20, 19 }, { 33, 34, 35, 36, 37, 38, 31, 32, 29, 53, 54, 39, 40, 41, 42, 43, 44, 30, 61, 62, 63, 0, 320, 384, 45, 59, 60, 46, 49, 50, 51, 52, 55, 56, 57, 58, 448, 512, 640, 576, 47, 48 }, { 1472, 1536, 1600, 1728, 704, 768, 832, 896, 960, 1024, 1088, 1152, 1216, 1280, 1344, 1408 }, new short[0], { 1792, 1856, 1920 }, { 1984, 2048, 2112, 2176, 2240, 2304, 2368, 2432, 2496, 2560 } };
        EOL = new Node();
        CCITTFaxDecoderStream.EOL.isLeaf = true;
        CCITTFaxDecoderStream.EOL.value = -2000;
        FILL = new Node();
        CCITTFaxDecoderStream.FILL.value = -1000;
        CCITTFaxDecoderStream.FILL.left = CCITTFaxDecoderStream.FILL;
        CCITTFaxDecoderStream.FILL.right = CCITTFaxDecoderStream.EOL;
        eolOnlyTree = new Tree();
        try {
            CCITTFaxDecoderStream.eolOnlyTree.fill(12, 0, CCITTFaxDecoderStream.FILL);
            CCITTFaxDecoderStream.eolOnlyTree.fill(12, 1, CCITTFaxDecoderStream.EOL);
        }
        catch (final IOException e) {
            throw new AssertionError((Object)e);
        }
        blackRunTree = new Tree();
        try {
            for (int i = 0; i < CCITTFaxDecoderStream.BLACK_CODES.length; ++i) {
                for (int j = 0; j < CCITTFaxDecoderStream.BLACK_CODES[i].length; ++j) {
                    CCITTFaxDecoderStream.blackRunTree.fill(i + 2, CCITTFaxDecoderStream.BLACK_CODES[i][j], CCITTFaxDecoderStream.BLACK_RUN_LENGTHS[i][j]);
                }
            }
            CCITTFaxDecoderStream.blackRunTree.fill(12, 0, CCITTFaxDecoderStream.FILL);
            CCITTFaxDecoderStream.blackRunTree.fill(12, 1, CCITTFaxDecoderStream.EOL);
        }
        catch (final IOException e) {
            throw new AssertionError((Object)e);
        }
        whiteRunTree = new Tree();
        try {
            for (int i = 0; i < CCITTFaxDecoderStream.WHITE_CODES.length; ++i) {
                for (int j = 0; j < CCITTFaxDecoderStream.WHITE_CODES[i].length; ++j) {
                    CCITTFaxDecoderStream.whiteRunTree.fill(i + 4, CCITTFaxDecoderStream.WHITE_CODES[i][j], CCITTFaxDecoderStream.WHITE_RUN_LENGTHS[i][j]);
                }
            }
            CCITTFaxDecoderStream.whiteRunTree.fill(12, 0, CCITTFaxDecoderStream.FILL);
            CCITTFaxDecoderStream.whiteRunTree.fill(12, 1, CCITTFaxDecoderStream.EOL);
        }
        catch (final IOException e) {
            throw new AssertionError((Object)e);
        }
        codeTree = new Tree();
        try {
            CCITTFaxDecoderStream.codeTree.fill(4, 1, -3000);
            CCITTFaxDecoderStream.codeTree.fill(3, 1, -4000);
            CCITTFaxDecoderStream.codeTree.fill(1, 1, 0);
            CCITTFaxDecoderStream.codeTree.fill(3, 3, 1);
            CCITTFaxDecoderStream.codeTree.fill(6, 3, 2);
            CCITTFaxDecoderStream.codeTree.fill(7, 3, 3);
            CCITTFaxDecoderStream.codeTree.fill(3, 2, -1);
            CCITTFaxDecoderStream.codeTree.fill(6, 2, -2);
            CCITTFaxDecoderStream.codeTree.fill(7, 2, -3);
        }
        catch (final IOException e) {
            throw new AssertionError((Object)e);
        }
    }
    
    private static final class Node
    {
        Node left;
        Node right;
        int value;
        boolean canBeFill;
        boolean isLeaf;
        
        private Node() {
            this.canBeFill = false;
            this.isLeaf = false;
        }
        
        void set(final boolean next, final Node node) {
            if (!next) {
                this.left = node;
            }
            else {
                this.right = node;
            }
        }
        
        Node walk(final boolean next) {
            return next ? this.right : this.left;
        }
        
        @Override
        public String toString() {
            return "[leaf=" + this.isLeaf + ", value=" + this.value + ", canBeFill=" + this.canBeFill + "]";
        }
    }
    
    private static final class Tree
    {
        final Node root;
        
        private Tree() {
            this.root = new Node();
        }
        
        void fill(final int depth, final int path, final int value) throws IOException {
            Node current = this.root;
            for (int i = 0; i < depth; ++i) {
                final int bitPos = depth - 1 - i;
                final boolean isSet = (path >> bitPos & 0x1) == 0x1;
                Node next = current.walk(isSet);
                if (next == null) {
                    next = new Node();
                    if (i == depth - 1) {
                        next.value = value;
                        next.isLeaf = true;
                    }
                    if (path == 0) {
                        next.canBeFill = true;
                    }
                    current.set(isSet, next);
                }
                else if (next.isLeaf) {
                    throw new IOException("node is leaf, no other following");
                }
                current = next;
            }
        }
        
        void fill(final int depth, final int path, final Node node) throws IOException {
            Node current = this.root;
            for (int i = 0; i < depth; ++i) {
                final int bitPos = depth - 1 - i;
                final boolean isSet = (path >> bitPos & 0x1) == 0x1;
                Node next = current.walk(isSet);
                if (next == null) {
                    if (i == depth - 1) {
                        next = node;
                    }
                    else {
                        next = new Node();
                    }
                    if (path == 0) {
                        next.canBeFill = true;
                    }
                    current.set(isSet, next);
                }
                else if (next.isLeaf) {
                    throw new IOException("node is leaf, no other following");
                }
                current = next;
            }
        }
    }
}
