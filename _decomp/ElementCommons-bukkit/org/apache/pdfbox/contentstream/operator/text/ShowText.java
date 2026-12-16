// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.contentstream.operator.text;

import java.io.IOException;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.cos.COSBase;
import java.util.List;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.contentstream.operator.OperatorProcessor;

public class ShowText extends OperatorProcessor
{
    @Override
    public void process(final Operator operator, final List<COSBase> arguments) throws IOException {
        if (arguments.isEmpty()) {
            return;
        }
        final COSBase base = arguments.get(0);
        if (!(base instanceof COSString)) {
            return;
        }
        if (this.context.getTextMatrix() == null) {
            return;
        }
        final COSString string = (COSString)base;
        this.context.showTextString(string.getBytes());
    }
    
    @Override
    public String getName() {
        return "Tj";
    }
}
