// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.contentstream.operator.state;

import java.io.IOException;
import org.apache.pdfbox.util.Matrix;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.contentstream.operator.MissingOperandException;
import org.apache.pdfbox.cos.COSBase;
import java.util.List;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.contentstream.operator.OperatorProcessor;

public class Concatenate extends OperatorProcessor
{
    @Override
    public void process(final Operator operator, final List<COSBase> arguments) throws IOException {
        if (arguments.size() < 6) {
            throw new MissingOperandException(operator, arguments);
        }
        if (!this.checkArrayTypesClass(arguments, COSNumber.class)) {
            return;
        }
        final COSNumber a = arguments.get(0);
        final COSNumber b = arguments.get(1);
        final COSNumber c = arguments.get(2);
        final COSNumber d = arguments.get(3);
        final COSNumber e = arguments.get(4);
        final COSNumber f = arguments.get(5);
        final Matrix matrix = new Matrix(a.floatValue(), b.floatValue(), c.floatValue(), d.floatValue(), e.floatValue(), f.floatValue());
        this.context.getGraphicsState().getCurrentTransformationMatrix().concatenate(matrix);
    }
    
    @Override
    public String getName() {
        return "cm";
    }
}
