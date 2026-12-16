// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.contentstream.operator.graphics;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.io.IOException;
import java.awt.geom.Point2D;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.contentstream.operator.MissingOperandException;
import org.apache.pdfbox.cos.COSBase;
import java.util.List;
import org.apache.pdfbox.contentstream.operator.Operator;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

public class CurveToReplicateInitialPoint extends GraphicsOperatorProcessor
{
    private static final Log LOG;
    
    @Override
    public void process(final Operator operator, final List<COSBase> operands) throws IOException {
        if (operands.size() < 4) {
            throw new MissingOperandException(operator, operands);
        }
        if (!this.checkArrayTypesClass(operands, COSNumber.class)) {
            return;
        }
        final COSNumber x2 = operands.get(0);
        final COSNumber y2 = operands.get(1);
        final COSNumber x3 = operands.get(2);
        final COSNumber y3 = operands.get(3);
        final Point2D currentPoint = this.context.getCurrentPoint();
        final Point2D.Float point2 = this.context.transformedPoint(x2.floatValue(), y2.floatValue());
        final Point2D.Float point3 = this.context.transformedPoint(x3.floatValue(), y3.floatValue());
        if (currentPoint == null) {
            CurveToReplicateInitialPoint.LOG.warn("curveTo (" + point3.x + "," + point3.y + ") without initial MoveTo");
            this.context.moveTo(point3.x, point3.y);
        }
        else {
            this.context.curveTo((float)currentPoint.getX(), (float)currentPoint.getY(), point2.x, point2.y, point3.x, point3.y);
        }
    }
    
    @Override
    public String getName() {
        return "v";
    }
    
    static {
        LOG = LogFactory.getLog(CurveToReplicateInitialPoint.class);
    }
}
