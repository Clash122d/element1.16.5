// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.contentstream.operator.text;

import java.io.IOException;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import java.util.List;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.contentstream.operator.OperatorProcessor;

public class ShowTextAdjusted extends OperatorProcessor
{
    @Override
    public void process(final Operator operator, final List<COSBase> arguments) throws IOException {
        if (arguments.isEmpty()) {
            return;
        }
        final COSBase base = arguments.get(0);
        if (!(base instanceof COSArray)) {
            return;
        }
        if (this.context.getTextMatrix() == null) {
            return;
        }
        final COSArray array = (COSArray)base;
        this.context.showTextStrings(array);
    }
    
    @Override
    public String getName() {
        return "TJ";
    }
}
