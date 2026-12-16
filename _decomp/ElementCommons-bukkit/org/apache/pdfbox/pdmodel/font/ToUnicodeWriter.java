// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.font;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import org.apache.pdfbox.util.Hex;
import java.util.ArrayList;
import java.io.Writer;
import java.io.BufferedWriter;
import java.io.OutputStreamWriter;
import org.apache.pdfbox.util.Charsets;
import java.io.OutputStream;
import java.util.TreeMap;
import java.util.Map;

final class ToUnicodeWriter
{
    private final Map<Integer, String> cidToUnicode;
    private int wMode;
    static final int MAX_ENTRIES_PER_OPERATOR = 100;
    
    ToUnicodeWriter() {
        this.cidToUnicode = new TreeMap<Integer, String>();
        this.wMode = 0;
    }
    
    public void setWMode(final int wMode) {
        this.wMode = wMode;
    }
    
    public void add(final int cid, final String text) {
        if (cid < 0 || cid > 65535) {
            throw new IllegalArgumentException("CID is not valid");
        }
        if (text == null || text.isEmpty()) {
            throw new IllegalArgumentException("Text is null or empty");
        }
        this.cidToUnicode.put(cid, text);
    }
    
    public void writeTo(final OutputStream out) throws IOException {
        final BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(out, Charsets.US_ASCII));
        this.writeLine(writer, "/CIDInit /ProcSet findresource begin");
        this.writeLine(writer, "12 dict begin\n");
        this.writeLine(writer, "begincmap");
        this.writeLine(writer, "/CIDSystemInfo");
        this.writeLine(writer, "<< /Registry (Adobe)");
        this.writeLine(writer, "/Ordering (UCS)");
        this.writeLine(writer, "/Supplement 0");
        this.writeLine(writer, ">> def\n");
        this.writeLine(writer, "/CMapName /Adobe-Identity-UCS def");
        this.writeLine(writer, "/CMapType 2 def\n");
        if (this.wMode != 0) {
            this.writeLine(writer, "/WMode /" + this.wMode + " def");
        }
        this.writeLine(writer, "1 begincodespacerange");
        this.writeLine(writer, "<0000> <FFFF>");
        this.writeLine(writer, "endcodespacerange\n");
        final List<Integer> srcFrom = new ArrayList<Integer>();
        final List<Integer> srcTo = new ArrayList<Integer>();
        final List<String> dstString = new ArrayList<String>();
        int srcPrev = -1;
        String dstPrev = null;
        int srcCode1 = -1;
        for (final Map.Entry<Integer, String> entry : this.cidToUnicode.entrySet()) {
            final int cid = entry.getKey();
            final String text = entry.getValue();
            if (cid == srcPrev + 1 && dstPrev.codePointCount(0, dstPrev.length()) == 1 && text.codePointAt(0) == dstPrev.codePointAt(0) + 1 && dstPrev.codePointAt(0) + 1 <= 255 - (cid - srcCode1)) {
                srcTo.set(srcTo.size() - 1, cid);
            }
            else {
                srcCode1 = cid;
                srcFrom.add(cid);
                srcTo.add(cid);
                dstString.add(text);
            }
            srcPrev = cid;
            dstPrev = text;
        }
        for (int batchCount = (int)Math.ceil(srcFrom.size() / 100.0), batch = 0; batch < batchCount; ++batch) {
            final int count = (batch == batchCount - 1) ? (srcFrom.size() - 100 * batch) : 100;
            writer.write(count + " beginbfrange\n");
            for (int j = 0; j < count; ++j) {
                final int index = batch * 100 + j;
                writer.write(60);
                writer.write(Hex.getChars(srcFrom.get(index).shortValue()));
                writer.write("> ");
                writer.write(60);
                writer.write(Hex.getChars(srcTo.get(index).shortValue()));
                writer.write("> ");
                writer.write(60);
                writer.write(Hex.getCharsUTF16BE(dstString.get(index)));
                writer.write(">\n");
            }
            this.writeLine(writer, "endbfrange\n");
        }
        this.writeLine(writer, "endcmap");
        this.writeLine(writer, "CMapName currentdict /CMap defineresource pop");
        this.writeLine(writer, "end");
        this.writeLine(writer, "end");
        writer.flush();
    }
    
    private void writeLine(final BufferedWriter writer, final String text) throws IOException {
        writer.write(text);
        writer.write(10);
    }
}
