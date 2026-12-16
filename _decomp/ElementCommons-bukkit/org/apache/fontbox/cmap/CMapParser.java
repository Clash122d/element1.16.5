// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.fontbox.cmap;

import org.apache.fontbox.util.Charsets;
import java.util.Map;
import java.util.HashMap;
import java.util.ArrayList;
import java.io.BufferedInputStream;
import java.util.Iterator;
import java.util.List;
import java.io.PushbackInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.FileInputStream;
import java.io.File;

public class CMapParser
{
    private static final String MARK_END_OF_DICTIONARY = ">>";
    private static final String MARK_END_OF_ARRAY = "]";
    private final byte[] tokenParserByteBuffer;
    
    public CMapParser() {
        this.tokenParserByteBuffer = new byte[512];
    }
    
    public CMap parse(final File file) throws IOException {
        FileInputStream input = null;
        try {
            input = new FileInputStream(file);
            return this.parse(input);
        }
        finally {
            if (input != null) {
                input.close();
            }
        }
    }
    
    public CMap parsePredefined(final String name) throws IOException {
        InputStream input = null;
        try {
            input = this.getExternalCMap(name);
            return this.parse(input);
        }
        finally {
            if (input != null) {
                input.close();
            }
        }
    }
    
    public CMap parse(final InputStream input) throws IOException {
        final PushbackInputStream cmapStream = new PushbackInputStream(input);
        final CMap result = new CMap();
        Object previousToken = null;
        Object token;
        while ((token = this.parseNextToken(cmapStream)) != null) {
            if (token instanceof Operator) {
                final Operator op = (Operator)token;
                if (op.op.equals("endcmap")) {
                    break;
                }
                if (previousToken != null) {
                    if (op.op.equals("usecmap") && previousToken instanceof LiteralName) {
                        this.parseUsecmap((LiteralName)previousToken, result);
                    }
                    else if (op.op.equals("begincodespacerange") && previousToken instanceof Number) {
                        this.parseBegincodespacerange((Number)previousToken, cmapStream, result);
                    }
                    else if (op.op.equals("beginbfchar") && previousToken instanceof Number) {
                        this.parseBeginbfchar((Number)previousToken, cmapStream, result);
                    }
                    else if (op.op.equals("beginbfrange") && previousToken instanceof Number) {
                        this.parseBeginbfrange((Number)previousToken, cmapStream, result);
                    }
                    else if (op.op.equals("begincidchar") && previousToken instanceof Number) {
                        this.parseBegincidchar((Number)previousToken, cmapStream, result);
                    }
                    else if (op.op.equals("begincidrange") && previousToken instanceof Integer) {
                        this.parseBegincidrange((int)previousToken, cmapStream, result);
                    }
                }
            }
            else if (token instanceof LiteralName) {
                this.parseLiteralName((LiteralName)token, cmapStream, result);
            }
            previousToken = token;
        }
        return result;
    }
    
    private void parseUsecmap(final LiteralName useCmapName, final CMap result) throws IOException {
        final InputStream useStream = this.getExternalCMap(useCmapName.name);
        final CMap useCMap = this.parse(useStream);
        result.useCmap(useCMap);
    }
    
    private void parseLiteralName(final LiteralName literal, final PushbackInputStream cmapStream, final CMap result) throws IOException {
        if ("WMode".equals(literal.name)) {
            final Object next = this.parseNextToken(cmapStream);
            if (next instanceof Integer) {
                result.setWMode((int)next);
            }
        }
        else if ("CMapName".equals(literal.name)) {
            final Object next = this.parseNextToken(cmapStream);
            if (next instanceof LiteralName) {
                result.setName(((LiteralName)next).name);
            }
        }
        else if ("CMapVersion".equals(literal.name)) {
            final Object next = this.parseNextToken(cmapStream);
            if (next instanceof Number) {
                result.setVersion(next.toString());
            }
            else if (next instanceof String) {
                result.setVersion((String)next);
            }
        }
        else if ("CMapType".equals(literal.name)) {
            final Object next = this.parseNextToken(cmapStream);
            if (next instanceof Integer) {
                result.setType((int)next);
            }
        }
        else if ("Registry".equals(literal.name)) {
            final Object next = this.parseNextToken(cmapStream);
            if (next instanceof String) {
                result.setRegistry((String)next);
            }
        }
        else if ("Ordering".equals(literal.name)) {
            final Object next = this.parseNextToken(cmapStream);
            if (next instanceof String) {
                result.setOrdering((String)next);
            }
        }
        else if ("Supplement".equals(literal.name)) {
            final Object next = this.parseNextToken(cmapStream);
            if (next instanceof Integer) {
                result.setSupplement((int)next);
            }
        }
    }
    
    private void parseBegincodespacerange(final Number cosCount, final PushbackInputStream cmapStream, final CMap result) throws IOException {
        int j = 0;
        while (j < cosCount.intValue()) {
            final Object nextToken = this.parseNextToken(cmapStream);
            if (nextToken instanceof Operator) {
                if (!((Operator)nextToken).op.equals("endcodespacerange")) {
                    throw new IOException("Error : ~codespacerange contains an unexpected operator : " + ((Operator)nextToken).op);
                }
                break;
            }
            else {
                final byte[] startRange = (byte[])nextToken;
                final byte[] endRange = (byte[])this.parseNextToken(cmapStream);
                try {
                    result.addCodespaceRange(new CodespaceRange(startRange, endRange));
                }
                catch (final IllegalArgumentException ex) {
                    throw new IOException(ex);
                }
                ++j;
            }
        }
    }
    
    private void parseBeginbfchar(final Number cosCount, final PushbackInputStream cmapStream, final CMap result) throws IOException {
        int j = 0;
        while (j < cosCount.intValue()) {
            Object nextToken = this.parseNextToken(cmapStream);
            if (nextToken instanceof Operator) {
                if (!((Operator)nextToken).op.equals("endbfchar")) {
                    throw new IOException("Error : ~bfchar contains an unexpected operator : " + ((Operator)nextToken).op);
                }
                break;
            }
            else {
                final byte[] inputCode = (byte[])nextToken;
                nextToken = this.parseNextToken(cmapStream);
                if (nextToken instanceof byte[]) {
                    final byte[] bytes = (byte[])nextToken;
                    final String value = this.createStringFromBytes(bytes);
                    result.addCharMapping(inputCode, value);
                }
                else {
                    if (!(nextToken instanceof LiteralName)) {
                        throw new IOException("Error parsing CMap beginbfchar, expected{COSString or COSName} and not " + nextToken);
                    }
                    result.addCharMapping(inputCode, ((LiteralName)nextToken).name);
                }
                ++j;
            }
        }
    }
    
    private void parseBegincidrange(final int numberOfLines, final PushbackInputStream cmapStream, final CMap result) throws IOException {
        int n = 0;
        while (n < numberOfLines) {
            final Object nextToken = this.parseNextToken(cmapStream);
            if (nextToken instanceof Operator) {
                if (!((Operator)nextToken).op.equals("endcidrange")) {
                    throw new IOException("Error : ~cidrange contains an unexpected operator : " + ((Operator)nextToken).op);
                }
                break;
            }
            else {
                final byte[] startCode = (byte[])nextToken;
                final int start = this.createIntFromBytes(startCode);
                final byte[] endCode = (byte[])this.parseNextToken(cmapStream);
                final int end = this.createIntFromBytes(endCode);
                int mappedCode = (int)this.parseNextToken(cmapStream);
                if (startCode.length <= 2 && endCode.length <= 2) {
                    if (end == start) {
                        result.addCIDMapping(mappedCode, start);
                    }
                    else {
                        result.addCIDRange((char)start, (char)end, mappedCode);
                    }
                }
                else {
                    final int endOfMappings = mappedCode + end - start;
                    while (mappedCode <= endOfMappings) {
                        final int mappedCID = this.createIntFromBytes(startCode);
                        result.addCIDMapping(mappedCode++, mappedCID);
                        this.increment(startCode);
                    }
                }
                ++n;
            }
        }
    }
    
    private void parseBegincidchar(final Number cosCount, final PushbackInputStream cmapStream, final CMap result) throws IOException {
        int j = 0;
        while (j < cosCount.intValue()) {
            final Object nextToken = this.parseNextToken(cmapStream);
            if (nextToken instanceof Operator) {
                if (!((Operator)nextToken).op.equals("endcidchar")) {
                    throw new IOException("Error : ~cidchar contains an unexpected operator : " + ((Operator)nextToken).op);
                }
                break;
            }
            else {
                final byte[] inputCode = (byte[])nextToken;
                final int mappedCode = (int)this.parseNextToken(cmapStream);
                final int mappedCID = this.createIntFromBytes(inputCode);
                result.addCIDMapping(mappedCode, mappedCID);
                ++j;
            }
        }
    }
    
    private void parseBeginbfrange(final Number cosCount, final PushbackInputStream cmapStream, final CMap result) throws IOException {
        int j = 0;
        while (j < cosCount.intValue()) {
            Object nextToken = this.parseNextToken(cmapStream);
            if (nextToken instanceof Operator) {
                if (!((Operator)nextToken).op.equals("endbfrange")) {
                    throw new IOException("Error : ~bfrange contains an unexpected operator : " + ((Operator)nextToken).op);
                }
                break;
            }
            else {
                final byte[] startCode = (byte[])nextToken;
                final byte[] endCode = (byte[])this.parseNextToken(cmapStream);
                final int start = CMap.toInt(startCode, startCode.length);
                final int end = CMap.toInt(endCode, endCode.length);
                if (end < start) {
                    break;
                }
                nextToken = this.parseNextToken(cmapStream);
                if (nextToken instanceof List) {
                    final List<byte[]> array = (List<byte[]>)nextToken;
                    if (!array.isEmpty() && array.size() >= end - start) {
                        this.addMappingFrombfrange(result, startCode, array);
                    }
                }
                else if (nextToken instanceof byte[]) {
                    final byte[] tokenBytes = (byte[])nextToken;
                    if (tokenBytes.length > 0) {
                        if (tokenBytes.length == 2 && start == 0 && end == 65535 && tokenBytes[0] == 0 && tokenBytes[1] == 0) {
                            for (int i = 0; i < 256; ++i) {
                                startCode[1] = (byte)i;
                                tokenBytes[1] = (byte)i;
                                this.addMappingFrombfrange(result, startCode, 255, tokenBytes);
                            }
                        }
                        else {
                            final int values = Math.min(end - start, 255 - (tokenBytes[tokenBytes.length - 1] & 0xFF)) + 1;
                            this.addMappingFrombfrange(result, startCode, values, tokenBytes);
                        }
                    }
                }
                ++j;
            }
        }
    }
    
    private void addMappingFrombfrange(final CMap cmap, final byte[] startCode, final List<byte[]> tokenBytesList) {
        for (final byte[] tokenBytes : tokenBytesList) {
            final String value = this.createStringFromBytes(tokenBytes);
            cmap.addCharMapping(startCode, value);
            this.increment(startCode);
        }
    }
    
    private void addMappingFrombfrange(final CMap cmap, final byte[] startCode, final int values, final byte[] tokenBytes) {
        for (int i = 0; i < values; ++i) {
            final String value = this.createStringFromBytes(tokenBytes);
            cmap.addCharMapping(startCode, value);
            this.increment(startCode);
            this.increment(tokenBytes);
        }
    }
    
    protected InputStream getExternalCMap(final String name) throws IOException {
        return new BufferedInputStream(this.getClass().getResourceAsStream(name));
    }
    
    private Object parseNextToken(final PushbackInputStream is) throws IOException {
        Object retval = null;
        int nextByte;
        for (nextByte = is.read(); nextByte == 9 || nextByte == 32 || nextByte == 13 || nextByte == 10; nextByte = is.read()) {}
        switch (nextByte) {
            case 37: {
                final StringBuilder buffer = new StringBuilder();
                buffer.append((char)nextByte);
                this.readUntilEndOfLine(is, buffer);
                retval = buffer.toString();
                break;
            }
            case 40: {
                final StringBuilder buffer = new StringBuilder();
                for (int stringByte = is.read(); stringByte != -1 && stringByte != 41; stringByte = is.read()) {
                    buffer.append((char)stringByte);
                }
                retval = buffer.toString();
                break;
            }
            case 62: {
                final int secondCloseBrace = is.read();
                if (secondCloseBrace == 62) {
                    retval = ">>";
                    break;
                }
                throw new IOException("Error: expected the end of a dictionary.");
            }
            case 93: {
                retval = "]";
                break;
            }
            case 91: {
                final List<Object> list = new ArrayList<Object>();
                for (Object nextToken = this.parseNextToken(is); nextToken != null && !"]".equals(nextToken); nextToken = this.parseNextToken(is)) {
                    list.add(nextToken);
                }
                retval = list;
                break;
            }
            case 60: {
                int theNextByte = is.read();
                if (theNextByte == 60) {
                    final Map<String, Object> result = new HashMap<String, Object>();
                    for (Object key = this.parseNextToken(is); key instanceof LiteralName && !">>".equals(key); key = this.parseNextToken(is)) {
                        final Object value = this.parseNextToken(is);
                        result.put(((LiteralName)key).name, value);
                    }
                    retval = result;
                    break;
                }
                int multiplyer = 16;
                int bufferIndex = -1;
                while (theNextByte != -1 && theNextByte != 62) {
                    int intValue = 0;
                    if (theNextByte >= 48 && theNextByte <= 57) {
                        intValue = theNextByte - 48;
                    }
                    else if (theNextByte >= 65 && theNextByte <= 70) {
                        intValue = 10 + theNextByte - 65;
                    }
                    else if (theNextByte >= 97 && theNextByte <= 102) {
                        intValue = 10 + theNextByte - 97;
                    }
                    else {
                        if (this.isWhitespaceOrEOF(theNextByte)) {
                            theNextByte = is.read();
                            continue;
                        }
                        throw new IOException("Error: expected hex character and not " + (char)theNextByte + ":" + theNextByte);
                    }
                    intValue *= multiplyer;
                    if (multiplyer == 16) {
                        if (++bufferIndex >= this.tokenParserByteBuffer.length) {
                            throw new IOException("cmap token ist larger than buffer size " + this.tokenParserByteBuffer.length);
                        }
                        this.tokenParserByteBuffer[bufferIndex] = 0;
                        multiplyer = 1;
                    }
                    else {
                        multiplyer = 16;
                    }
                    final byte[] tokenParserByteBuffer = this.tokenParserByteBuffer;
                    final int n = bufferIndex;
                    tokenParserByteBuffer[n] += (byte)intValue;
                    theNextByte = is.read();
                }
                final byte[] finalResult = new byte[bufferIndex + 1];
                System.arraycopy(this.tokenParserByteBuffer, 0, finalResult, 0, bufferIndex + 1);
                retval = finalResult;
                break;
            }
            case 47: {
                final StringBuilder buffer = new StringBuilder();
                int stringByte;
                for (stringByte = is.read(); !this.isWhitespaceOrEOF(stringByte) && !this.isDelimiter(stringByte); stringByte = is.read()) {
                    buffer.append((char)stringByte);
                }
                if (this.isDelimiter(stringByte)) {
                    is.unread(stringByte);
                }
                retval = new LiteralName(buffer.toString());
                break;
            }
            case -1: {
                break;
            }
            case 48:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57: {
                final StringBuilder buffer = new StringBuilder();
                buffer.append((char)nextByte);
                for (nextByte = is.read(); !this.isWhitespaceOrEOF(nextByte) && (Character.isDigit((char)nextByte) || nextByte == 46); nextByte = is.read()) {
                    buffer.append((char)nextByte);
                }
                is.unread(nextByte);
                final String value2 = buffer.toString();
                if (value2.indexOf(46) >= 0) {
                    retval = Double.valueOf(value2);
                    break;
                }
                retval = Integer.valueOf(value2);
                break;
            }
            default: {
                final StringBuilder buffer = new StringBuilder();
                buffer.append((char)nextByte);
                for (nextByte = is.read(); !this.isWhitespaceOrEOF(nextByte) && !this.isDelimiter(nextByte) && !Character.isDigit(nextByte); nextByte = is.read()) {
                    buffer.append((char)nextByte);
                }
                if (this.isDelimiter(nextByte) || Character.isDigit(nextByte)) {
                    is.unread(nextByte);
                }
                retval = new Operator(buffer.toString());
                break;
            }
        }
        return retval;
    }
    
    private void readUntilEndOfLine(final InputStream is, final StringBuilder buf) throws IOException {
        for (int nextByte = is.read(); nextByte != -1 && nextByte != 13 && nextByte != 10; nextByte = is.read()) {
            buf.append((char)nextByte);
        }
    }
    
    private boolean isWhitespaceOrEOF(final int aByte) {
        return aByte == -1 || aByte == 32 || aByte == 13 || aByte == 10;
    }
    
    private boolean isDelimiter(final int aByte) {
        switch (aByte) {
            case 37:
            case 40:
            case 41:
            case 47:
            case 60:
            case 62:
            case 91:
            case 93:
            case 123:
            case 125: {
                return true;
            }
            default: {
                return false;
            }
        }
    }
    
    private void increment(final byte[] data) {
        this.increment(data, data.length - 1);
    }
    
    private void increment(final byte[] data, final int position) {
        if (position > 0 && (data[position] & 0xFF) == 0xFF) {
            data[position] = 0;
            this.increment(data, position - 1);
        }
        else {
            ++data[position];
        }
    }
    
    private int createIntFromBytes(final byte[] bytes) {
        int intValue = bytes[0] & 0xFF;
        if (bytes.length == 2) {
            intValue <<= 8;
            intValue += (bytes[1] & 0xFF);
        }
        return intValue;
    }
    
    private String createStringFromBytes(final byte[] bytes) {
        return new String(bytes, (bytes.length == 1) ? Charsets.ISO_8859_1 : Charsets.UTF_16BE);
    }
    
    private static final class LiteralName
    {
        private String name;
        
        private LiteralName(final String theName) {
            this.name = theName;
        }
    }
    
    private static final class Operator
    {
        private String op;
        
        private Operator(final String theOp) {
            this.op = theOp;
        }
    }
}
