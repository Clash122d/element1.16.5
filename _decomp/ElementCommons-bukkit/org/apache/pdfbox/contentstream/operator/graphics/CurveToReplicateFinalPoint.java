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

public final class CurveToReplicateFinalPoint extends GraphicsOperatorProcessor
{
    @Override
    public void process(final Operator operator, final List<COSBase> operands) throws IOException {
        if (operands.size() < 4) {
            throw new MissingOperandException(operator, operands);
        }
        if (!this.checkArrayTypesClass(operands, COSNumber.class)) {
            return;
        }
        final COSNumber x1 = operands.get(0);
        final COSNumber y1 = operands.get(1);
        final COSNumber x2 = operands.get(2);
        final COSNumber y2 = operands.get(3);
        final Point2D.Float point1 = this.context.transformedPoint(x1.floatValue(), y1.floatValue());
        final Point2D.Float point2 = this.context.transformedPoint(x2.floatValue(), y2.floatValue());
        this.context.curveTo(point1.x, point1.y, point2.x, point2.y, point2.x, point2.y);
    }
    
    @Override
    public String getName() {
        return "y";
    }
}
