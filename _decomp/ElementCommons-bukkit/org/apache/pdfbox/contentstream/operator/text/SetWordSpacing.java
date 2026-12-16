// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.contentstream.operator.text;

import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.cos.COSBase;
import java.util.List;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.contentstream.operator.OperatorProcessor;

public class SetWordSpacing extends OperatorProcessor
{
    @Override
    public void process(final Operator operator, final List<COSBase> arguments) {
        if (arguments.isEmpty()) {
            return;
        }
        final COSBase base = arguments.get(0);
        if (!(base instanceof COSNumber)) {
            return;
        }
        final COSNumber wordSpacing = (COSNumber)base;
        this.context.getGraphicsState().getTextState().setWordSpacing(wordSpacing.floatValue());
    }
    
    @Override
    public String getName() {
        return "Tw";
    }
}
