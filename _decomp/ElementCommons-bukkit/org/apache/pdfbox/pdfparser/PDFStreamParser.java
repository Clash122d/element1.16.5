// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdfparser;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.io.ByteArrayOutputStream;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSObject;
import org.apache.pdfbox.cos.COSBoolean;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.cos.COSNull;
import org.apache.pdfbox.io.RandomAccessRead;
import org.apache.pdfbox.io.RandomAccessBuffer;
import org.apache.pdfbox.contentstream.PDContentStream;
import org.apache.pdfbox.cos.COSStream;
import java.io.IOException;
import java.util.ArrayList;
import java.io.InputStream;
import org.apache.pdfbox.pdmodel.common.PDStream;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

public class PDFStreamParser extends BaseParser
{
    private static final Log LOG;
    private final List<Object> streamObjects;
    private static final int MAX_BIN_CHAR_TEST_LENGTH = 10;
    private final byte[] binCharTestArr;
    
    @Deprecated
    public PDFStreamParser(final PDStream stream) throws IOException {
        super(new InputStreamSource(stream.createInputStream()));
        this.streamObjects = new ArrayList<Object>(100);
        this.binCharTestArr = new byte[10];
    }
    
    @Deprecated
    public PDFStreamParser(final COSStream stream) throws IOException {
        super(new InputStreamSource(stream.createInputStream()));
        this.streamObjects = new ArrayList<Object>(100);
        this.binCharTestArr = new byte[10];
    }
    
    public PDFStreamParser(final PDContentStream contentStream) throws IOException {
        super(new InputStreamSource(contentStream.getContents()));
        this.streamObjects = new ArrayList<Object>(100);
        this.binCharTestArr = new byte[10];
    }
    
    public PDFStreamParser(final byte[] bytes) throws IOException {
        super(new RandomAccessSource(new RandomAccessBuffer(bytes)));
        this.streamObjects = new ArrayList<Object>(100);
        this.binCharTestArr = new byte[10];
    }
    
    public void parse() throws IOException {
        Object token;
        while ((token = this.parseNextToken()) != null) {
            this.streamObjects.add(token);
        }
    }
    
    public List<Object> getTokens() {
        return this.streamObjects;
    }
    
    public Object parseNextToken() throws IOException {
        this.skipSpaces();
        if (this.seqSource.isEOF()) {
            return null;
        }
        char c = (char)this.seqSource.peek();
        switch (c) {
            case '<': {
                final int leftBracket = this.seqSource.read();
                c = (char)this.seqSource.peek();
                this.seqSource.unread(leftBracket);
                if (c == '<') {
                    return this.parseCOSDictionary();
                }
                return this.parseCOSString();
            }
            case '[': {
                return this.parseCOSArray();
            }
            case '(': {
                return this.parseCOSString();
            }
            case '/': {
                return this.parseCOSName();
            }
            case 'n': {
                final String nullString = this.readString();
                if (nullString.equals("null")) {
                    return COSNull.NULL;
                }
                return Operator.getOperator(nullString);
            }
            case 'f':
            case 't': {
                final String next = this.readString();
                if (next.equals("true")) {
                    return COSBoolean.TRUE;
                }
                if (next.equals("false")) {
                    return COSBoolean.FALSE;
                }
                return Operator.getOperator(next);
            }
            case 'R': {
                final String line = this.readString();
                if (line.equals("R")) {
                    return new COSObject(null);
                }
                return Operator.getOperator(line);
            }
            case '+':
            case '-':
            case '.':
            case '0':
            case '1':
            case '2':
            case '3':
            case '4':
            case '5':
            case '6':
            case '7':
            case '8':
            case '9': {
                final StringBuilder buf = new StringBuilder();
                buf.append(c);
                this.seqSource.read();
                if (c == '-' && this.seqSource.peek() == c) {
                    this.seqSource.read();
                }
                for (boolean dotNotRead = c != '.'; Character.isDigit(c = (char)this.seqSource.peek()) || (dotNotRead && c == '.') || c == '-'; dotNotRead = false) {
                    if (c != '-') {
                        buf.append(c);
                    }
                    this.seqSource.read();
                    if (dotNotRead && c == '.') {}
                }
                return COSNumber.get(buf.toString());
            }
            case 'B': {
                final String nextOperator = this.readString();
                final Operator beginImageOP = Operator.getOperator(nextOperator);
                if (nextOperator.equals("BI")) {
                    final COSDictionary imageParams = new COSDictionary();
                    beginImageOP.setImageParameters(imageParams);
                    Object nextToken = null;
                    while ((nextToken = this.parseNextToken()) instanceof COSName) {
                        final Object value = this.parseNextToken();
                        imageParams.setItem((COSName)nextToken, (COSBase)value);
                    }
                    if (nextToken instanceof Operator) {
                        final Operator imageData = (Operator)nextToken;
                        if (imageData.getImageData() == null || imageData.getImageData().length == 0) {
                            PDFStreamParser.LOG.warn("empty inline image at stream offset " + this.seqSource.getPosition());
                        }
                        beginImageOP.setImageData(imageData.getImageData());
                    }
                }
                return beginImageOP;
            }
            case 'I': {
                final String id = Character.toString((char)this.seqSource.read()) + (char)this.seqSource.read();
                if (!id.equals("ID")) {
                    throw new IOException("Error: Expected operator 'ID' actual='" + id + "' at stream offset " + this.seqSource.getPosition());
                }
                final ByteArrayOutputStream imageData2 = new ByteArrayOutputStream();
                if (this.isWhitespace()) {
                    this.seqSource.read();
                }
                for (int lastByte = this.seqSource.read(), currentByte = this.seqSource.read(); (lastByte != 69 || currentByte != 73 || !this.hasNextSpaceOrReturn() || !this.hasNoFollowingBinData(this.seqSource)) && !this.seqSource.isEOF(); lastByte = currentByte, currentByte = this.seqSource.read()) {
                    imageData2.write(lastByte);
                }
                final Operator beginImageDataOP = Operator.getOperator("ID");
                beginImageDataOP.setImageData(imageData2.toByteArray());
                return beginImageDataOP;
            }
            case ']': {
                this.seqSource.read();
                return COSNull.NULL;
            }
            default: {
                final String operator = this.readOperator();
                if (operator.trim().length() > 0) {
                    return Operator.getOperator(operator);
                }
                return null;
            }
        }
    }
    
    private boolean hasNoFollowingBinData(final SequentialSource pdfSource) throws IOException {
        final int readBytes = pdfSource.read(this.binCharTestArr, 0, 10);
        boolean noBinData = true;
        int startOpIdx = -1;
        int endOpIdx = -1;
        if (readBytes > 0) {
            for (int bIdx = 0; bIdx < readBytes; ++bIdx) {
                final byte b = this.binCharTestArr[bIdx];
                if ((b != 0 && b < 9) || (b > 10 && b < 32 && b != 13)) {
                    noBinData = false;
                    break;
                }
                if (startOpIdx == -1 && b != 0 && b != 9 && b != 32 && b != 10 && b != 13) {
                    startOpIdx = bIdx;
                }
                else if (startOpIdx != -1 && endOpIdx == -1 && (b == 0 || b == 9 || b == 32 || b == 10 || b == 13)) {
                    endOpIdx = bIdx;
                }
            }
            if (endOpIdx != -1 && startOpIdx != -1) {
                final String s = new String(this.binCharTestArr, startOpIdx, endOpIdx - startOpIdx);
                if (!"Q".equals(s) && !"EMC".equals(s) && !"S".equals(s)) {
                    noBinData = false;
                }
            }
            if (readBytes == 10) {
                if (startOpIdx != -1 && endOpIdx == -1) {
                    endOpIdx = 10;
                }
                if (endOpIdx != -1 && startOpIdx != -1 && endOpIdx - startOpIdx > 3) {
                    noBinData = false;
                }
            }
            pdfSource.unread(this.binCharTestArr, 0, readBytes);
        }
        if (!noBinData) {
            PDFStreamParser.LOG.warn("ignoring 'EI' assumed to be in the middle of inline image at stream offset " + pdfSource.getPosition());
        }
        return noBinData;
    }
    
    protected String readOperator() throws IOException {
        this.skipSpaces();
        final StringBuilder buffer = new StringBuilder(4);
        for (int nextChar = this.seqSource.peek(); nextChar != -1 && !this.isWhitespace(nextChar) && !this.isClosing(nextChar) && nextChar != 91 && nextChar != 60 && nextChar != 40 && nextChar != 47 && (nextChar < 48 || nextChar > 57); nextChar = this.seqSource.peek()) {
            final char currentChar = (char)this.seqSource.read();
            nextChar = this.seqSource.peek();
            buffer.append(currentChar);
            if (currentChar == 'd' && (nextChar == 48 || nextChar == 49)) {
                buffer.append((char)this.seqSource.read());
            }
        }
        return buffer.toString();
    }
    
    private boolean isSpaceOrReturn(final int c) {
        return c == 10 || c == 13 || c == 32;
    }
    
    private boolean hasNextSpaceOrReturn() throws IOException {
        return this.isSpaceOrReturn(this.seqSource.peek());
    }
    
    static {
        LOG = LogFactory.getLog(PDFStreamParser.class);
    }
}
