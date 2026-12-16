// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdfwriter;

import org.apache.pdfbox.cos.COSNull;
import java.util.Map;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSBoolean;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSString;
import java.util.Iterator;
import java.util.List;
import org.apache.pdfbox.util.Charsets;
import org.apache.pdfbox.contentstream.operator.Operator;
import java.io.IOException;
import org.apache.pdfbox.cos.COSBase;
import java.io.OutputStream;

public class ContentStreamWriter
{
    private final OutputStream output;
    public static final byte[] SPACE;
    public static final byte[] EOL;
    
    public ContentStreamWriter(final OutputStream out) {
        this.output = out;
    }
    
    public void writeToken(final COSBase base) throws IOException {
        this.writeObject(base);
    }
    
    public void writeToken(final Operator op) throws IOException {
        this.writeObject(op);
    }
    
    public void writeTokens(final Object... tokens) throws IOException {
        for (final Object token : tokens) {
            this.writeObject(token);
        }
        this.output.write("\n".getBytes(Charsets.US_ASCII));
    }
    
    public void writeTokens(final List<?> tokens) throws IOException {
        for (final Object token : tokens) {
            this.writeObject(token);
        }
    }
    
    private void writeObject(final Object o) throws IOException {
        if (o instanceof COSString) {
            COSWriter.writeString((COSString)o, this.output);
            this.output.write(ContentStreamWriter.SPACE);
        }
        else if (o instanceof COSFloat) {
            ((COSFloat)o).writePDF(this.output);
            this.output.write(ContentStreamWriter.SPACE);
        }
        else if (o instanceof COSInteger) {
            ((COSInteger)o).writePDF(this.output);
            this.output.write(ContentStreamWriter.SPACE);
        }
        else if (o instanceof COSBoolean) {
            ((COSBoolean)o).writePDF(this.output);
            this.output.write(ContentStreamWriter.SPACE);
        }
        else if (o instanceof COSName) {
            ((COSName)o).writePDF(this.output);
            this.output.write(ContentStreamWriter.SPACE);
        }
        else if (o instanceof COSArray) {
            final COSArray array = (COSArray)o;
            this.output.write(COSWriter.ARRAY_OPEN);
            for (int i = 0; i < array.size(); ++i) {
                this.writeObject(array.get(i));
            }
            this.output.write(COSWriter.ARRAY_CLOSE);
            this.output.write(ContentStreamWriter.SPACE);
        }
        else if (o instanceof COSDictionary) {
            final COSDictionary obj = (COSDictionary)o;
            this.output.write(COSWriter.DICT_OPEN);
            for (final Map.Entry<COSName, COSBase> entry : obj.entrySet()) {
                if (entry.getValue() != null) {
                    this.writeObject(entry.getKey());
                    this.writeObject(entry.getValue());
                }
            }
            this.output.write(COSWriter.DICT_CLOSE);
            this.output.write(ContentStreamWriter.SPACE);
        }
        else if (o instanceof Operator) {
            final Operator op = (Operator)o;
            if (op.getName().equals("BI")) {
                this.output.write("BI".getBytes(Charsets.ISO_8859_1));
                this.output.write(ContentStreamWriter.EOL);
                final COSDictionary dic = op.getImageParameters();
                for (final COSName key : dic.keySet()) {
                    final Object value = dic.getDictionaryObject(key);
                    key.writePDF(this.output);
                    this.output.write(ContentStreamWriter.SPACE);
                    this.writeObject(value);
                    this.output.write(ContentStreamWriter.EOL);
                }
                this.output.write("ID".getBytes(Charsets.ISO_8859_1));
                this.output.write(ContentStreamWriter.EOL);
                this.output.write(op.getImageData());
                this.output.write(ContentStreamWriter.EOL);
                this.output.write("EI".getBytes(Charsets.ISO_8859_1));
                this.output.write(ContentStreamWriter.EOL);
            }
            else {
                this.output.write(op.getName().getBytes(Charsets.ISO_8859_1));
                this.output.write(ContentStreamWriter.EOL);
            }
        }
        else {
            if (!(o instanceof COSNull)) {
                throw new IOException("Error:Unknown type in content stream:" + o);
            }
            this.output.write("null".getBytes(Charsets.ISO_8859_1));
            this.output.write(ContentStreamWriter.SPACE);
        }
    }
    
    static {
        SPACE = new byte[] { 32 };
        EOL = new byte[] { 10 };
    }
}
