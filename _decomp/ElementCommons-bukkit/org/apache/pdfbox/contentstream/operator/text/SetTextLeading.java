// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.contentstream.operator.text;

import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.cos.COSBase;
import java.util.List;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.contentstream.operator.OperatorProcessor;

public class SetTextLeading extends OperatorProcessor
{
    @Override
    public void process(final Operator operator, final List<COSBase> arguments) {
        final COSNumber leading = arguments.get(0);
        this.context.getGraphicsState().getTextState().setLeading(leading.floatValue());
    }
    
    @Override
    public String getName() {
        return "TL";
    }
}
