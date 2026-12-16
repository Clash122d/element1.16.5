// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.contentstream.operator.state;

import java.io.IOException;
import org.apache.pdfbox.pdmodel.graphics.state.RenderingIntent;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.contentstream.operator.MissingOperandException;
import org.apache.pdfbox.cos.COSBase;
import java.util.List;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.contentstream.operator.OperatorProcessor;

public class SetRenderingIntent extends OperatorProcessor
{
    @Override
    public void process(final Operator operator, final List<COSBase> operands) throws IOException {
        if (operands.isEmpty()) {
            throw new MissingOperandException(operator, operands);
        }
        final COSBase base = operands.get(0);
        if (!(base instanceof COSName)) {
            return;
        }
        this.context.getGraphicsState().setRenderingIntent(RenderingIntent.fromString(((COSName)base).getName()));
    }
    
    @Override
    public String getName() {
        return "ri";
    }
}
