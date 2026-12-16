// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.contentstream.operator.state;

import java.io.IOException;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.contentstream.operator.MissingOperandException;
import org.apache.pdfbox.cos.COSBase;
import java.util.List;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.contentstream.operator.OperatorProcessor;

public class SetLineJoinStyle extends OperatorProcessor
{
    @Override
    public void process(final Operator operator, final List<COSBase> arguments) throws IOException {
        if (arguments.isEmpty()) {
            throw new MissingOperandException(operator, arguments);
        }
        final int lineJoinStyle = arguments.get(0).intValue();
        this.context.getGraphicsState().setLineJoin(lineJoinStyle);
    }
    
    @Override
    public String getName() {
        return "j";
    }
}
