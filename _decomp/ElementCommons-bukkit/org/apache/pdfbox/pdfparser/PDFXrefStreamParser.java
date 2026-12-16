// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdfparser;

import org.apache.pdfbox.cos.COSObjectKey;
import java.util.Iterator;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import java.io.IOException;
import java.util.ArrayList;
import java.io.InputStream;
import org.apache.pdfbox.cos.COSDocument;
import org.apache.pdfbox.cos.COSStream;
import java.util.List;

public class PDFXrefStreamParser extends BaseParser
{
    private final XrefTrailerResolver xrefTrailerResolver;
    private final int[] w;
    private final List<Long> objNums;
    
    public PDFXrefStreamParser(final COSStream stream, final COSDocument document, final XrefTrailerResolver resolver) throws IOException {
        super(new InputStreamSource(stream.createInputStream()));
        this.w = new int[3];
        this.objNums = new ArrayList<Long>();
        this.document = document;
        this.xrefTrailerResolver = resolver;
        try {
            this.initParserValues(stream);
        }
        catch (final IOException exception) {
            this.close();
        }
    }
    
    private void initParserValues(final COSStream stream) throws IOException {
        final COSArray wArray = stream.getCOSArray(COSName.W);
        if (wArray == null) {
            throw new IOException("/W array is missing in Xref stream");
        }
        for (int i = 0; i < 3; ++i) {
            this.w[i] = wArray.getInt(i, 0);
        }
        COSArray indexArray = stream.getCOSArray(COSName.INDEX);
        if (indexArray == null) {
            indexArray = new COSArray();
            indexArray.add(COSInteger.ZERO);
            indexArray.add(COSInteger.get(stream.getInt(COSName.SIZE, 0)));
        }
        final Iterator<COSBase> indexIter = indexArray.iterator();
        while (indexIter.hasNext()) {
            COSBase base = indexIter.next();
            if (!(base instanceof COSInteger)) {
                throw new IOException("Xref stream must have integer in /Index array");
            }
            final long objID = ((COSInteger)base).longValue();
            if (!indexIter.hasNext()) {
                break;
            }
            base = indexIter.next();
            if (!(base instanceof COSInteger)) {
                throw new IOException("Xref stream must have integer in /Index array");
            }
            for (int size = ((COSInteger)base).intValue(), j = 0; j < size; ++j) {
                this.objNums.add(objID + j);
            }
        }
    }
    
    private void close() throws IOException {
        if (this.seqSource != null) {
            this.seqSource.close();
        }
        this.document = null;
        this.objNums.clear();
    }
    
    public void parse() throws IOException {
        final Iterator<Long> objIter = this.objNums.iterator();
        final byte[] currLine = new byte[this.w[0] + this.w[1] + this.w[2]];
        while (!this.seqSource.isEOF() && objIter.hasNext()) {
            this.seqSource.read(currLine);
            final Long objID = objIter.next();
            final int type = (this.w[0] == 0) ? 1 : ((int)this.parseValue(currLine, 0, this.w[0]));
            if (type == 0) {
                continue;
            }
            final long offset = this.parseValue(currLine, this.w[0], this.w[1]);
            final int genNum = (type == 1) ? ((int)this.parseValue(currLine, this.w[0] + this.w[1], this.w[2])) : 0;
            final COSObjectKey objKey = new COSObjectKey(objID, genNum);
            if (type == 1) {
                this.xrefTrailerResolver.setXRef(objKey, offset);
            }
            else {
                this.xrefTrailerResolver.setXRef(objKey, -offset);
            }
        }
        this.close();
    }
    
    private long parseValue(final byte[] data, final int start, final int length) {
        long value = 0L;
        for (int i = 0; i < length; ++i) {
            value += ((long)data[i + start] & 0xFFL) << (length - i - 1) * 8;
        }
        return value;
    }
}
