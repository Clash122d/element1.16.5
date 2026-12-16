// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.contentstream.operator.graphics;

import java.io.IOException;
import java.awt.geom.Point2D;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.contentstream.operator.MissingOperandException;
import org.apache.pdfbox.cos.COSBase;
import java.util.List;
import org.apache.pdfbox.contentstream.operator.Operator;

public final class AppendRectangleToPath extends GraphicsOperatorProcessor
{
    @Override
    public void process(final Operator operator, final List<COSBase> operands) throws IOException {
        if (operands.size() < 4) {
            throw new MissingOperandException(operator, operands);
        }
        if (!this.checkArrayTypesClass(operands, COSNumber.class)) {
            return;
        }
        final COSNumber x = operands.get(0);
        final COSNumber y = operands.get(1);
        final COSNumber w = operands.get(2);
        final COSNumber h = operands.get(3);
        final float x2 = x.floatValue();
        final float y2 = y.floatValue();
        final float x3 = w.floatValue() + x2;
        final float y3 = h.floatValue() + y2;
        final Point2D p0 = this.context.transformedPoint(x2, y2);
        final Point2D p2 = this.context.transformedPoint(x3, y2);
        final Point2D p3 = this.context.transformedPoint(x3, y3);
        final Point2D p4 = this.context.transformedPoint(x2, y3);
        this.context.appendRectangle(p0, p2, p3, p4);
    }
    
    @Override
    public String getName() {
        return "re";
    }
}
