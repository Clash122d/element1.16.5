// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.contentstream.operator.text;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import org.apache.pdfbox.util.Matrix;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.contentstream.operator.MissingOperandException;
import org.apache.pdfbox.cos.COSBase;
import java.util.List;
import org.apache.pdfbox.contentstream.operator.Operator;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;
import org.apache.pdfbox.contentstream.operator.OperatorProcessor;

public class MoveText extends OperatorProcessor
{
    private static final Log LOG;
    
    @Override
    public void process(final Operator operator, final List<COSBase> arguments) throws MissingOperandException {
        if (arguments.size() < 2) {
            throw new MissingOperandException(operator, arguments);
        }
        final Matrix textLineMatrix = this.context.getTextLineMatrix();
        if (textLineMatrix == null) {
            MoveText.LOG.warn("TextLineMatrix is null, " + this.getName() + " operator will be ignored");
            return;
        }
        final COSBase base0 = arguments.get(0);
        final COSBase base2 = arguments.get(1);
        if (!(base0 instanceof COSNumber)) {
            return;
        }
        if (!(base2 instanceof COSNumber)) {
            return;
        }
        final COSNumber x = (COSNumber)base0;
        final COSNumber y = (COSNumber)base2;
        final Matrix matrix = new Matrix(1.0f, 0.0f, 0.0f, 1.0f, x.floatValue(), y.floatValue());
        textLineMatrix.concatenate(matrix);
        this.context.setTextMatrix(textLineMatrix.clone());
    }
    
    @Override
    public String getName() {
        return "Td";
    }
    
    static {
        LOG = LogFactory.getLog(MoveText.class);
    }
}
