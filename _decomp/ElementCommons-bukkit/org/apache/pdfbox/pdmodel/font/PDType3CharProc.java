// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.font;

import org.apache.pdfbox.util.Matrix;
import java.util.List;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.cos.COSObject;
import org.apache.pdfbox.pdfparser.PDFStreamParser;
import org.apache.pdfbox.cos.COSBase;
import java.util.ArrayList;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.PDResources;
import java.io.IOException;
import java.io.InputStream;
import org.apache.pdfbox.pdmodel.common.PDStream;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.contentstream.PDContentStream;
import org.apache.pdfbox.pdmodel.common.COSObjectable;

public final class PDType3CharProc implements COSObjectable, PDContentStream
{
    private final PDType3Font font;
    private final COSStream charStream;
    
    public PDType3CharProc(final PDType3Font font, final COSStream charStream) {
        this.font = font;
        this.charStream = charStream;
    }
    
    @Override
    public COSStream getCOSObject() {
        return this.charStream;
    }
    
    public PDType3Font getFont() {
        return this.font;
    }
    
    public PDStream getContentStream() {
        return new PDStream(this.charStream);
    }
    
    @Override
    public InputStream getContents() throws IOException {
        return this.charStream.createInputStream();
    }
    
    @Override
    public PDResources getResources() {
        return this.font.getResources();
    }
    
    @Override
    public PDRectangle getBBox() {
        return this.font.getFontBBox();
    }
    
    public PDRectangle getGlyphBBox() throws IOException {
        final List<COSBase> arguments = new ArrayList<COSBase>();
        final PDFStreamParser parser = new PDFStreamParser(this);
        for (Object token = parser.parseNextToken(); token != null; token = parser.parseNextToken()) {
            if (token instanceof COSObject) {
                arguments.add(((COSObject)token).getObject());
            }
            else if (token instanceof Operator) {
                if (((Operator)token).getName().equals("d1") && arguments.size() == 6) {
                    for (int i = 0; i < 6; ++i) {
                        if (!(arguments.get(i) instanceof COSNumber)) {
                            return null;
                        }
                    }
                    return new PDRectangle(arguments.get(2).floatValue(), arguments.get(3).floatValue(), arguments.get(4).floatValue() - arguments.get(2).floatValue(), arguments.get(5).floatValue() - arguments.get(3).floatValue());
                }
                return null;
            }
            else {
                arguments.add((COSBase)token);
            }
        }
        return null;
    }
    
    @Override
    public Matrix getMatrix() {
        return this.font.getFontMatrix();
    }
    
    public float getWidth() throws IOException {
        final List<COSBase> arguments = new ArrayList<COSBase>();
        final PDFStreamParser parser = new PDFStreamParser(this);
        for (Object token = parser.parseNextToken(); token != null; token = parser.parseNextToken()) {
            if (token instanceof COSObject) {
                arguments.add(((COSObject)token).getObject());
            }
            else {
                if (token instanceof Operator) {
                    return this.parseWidth((Operator)token, arguments);
                }
                arguments.add((COSBase)token);
            }
        }
        throw new IOException("Unexpected end of stream");
    }
    
    private float parseWidth(final Operator operator, final List<COSBase> arguments) throws IOException {
        if (!operator.getName().equals("d0") && !operator.getName().equals("d1")) {
            throw new IOException("First operator must be d0 or d1");
        }
        final COSBase obj = arguments.get(0);
        if (obj instanceof COSNumber) {
            return ((COSNumber)obj).floatValue();
        }
        throw new IOException("Unexpected argument type: " + obj.getClass().getName());
    }
}
