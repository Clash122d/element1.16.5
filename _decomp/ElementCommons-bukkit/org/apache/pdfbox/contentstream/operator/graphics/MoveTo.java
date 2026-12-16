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

public final class MoveTo extends GraphicsOperatorProcessor
{
    @Override
    public void process(final Operator operator, final List<COSBase> operands) throws IOException {
        if (operands.size() < 2) {
            throw new MissingOperandException(operator, operands);
        }
        final COSBase base0 = operands.get(0);
        if (!(base0 instanceof COSNumber)) {
            return;
        }
        final COSBase base2 = operands.get(1);
        if (!(base2 instanceof COSNumber)) {
            return;
        }
        final COSNumber x = (COSNumber)base0;
        final COSNumber y = (COSNumber)base2;
        final Point2D.Float pos = this.context.transformedPoint(x.floatValue(), y.floatValue());
        this.context.moveTo(pos.x, pos.y);
    }
    
    @Override
    public String getName() {
        return "m";
    }
}
