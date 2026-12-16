// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.contentstream.operator.state;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.util.Iterator;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.contentstream.operator.MissingOperandException;
import org.apache.pdfbox.cos.COSBase;
import java.util.List;
import org.apache.pdfbox.contentstream.operator.Operator;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;
import org.apache.pdfbox.contentstream.operator.OperatorProcessor;

public class SetLineDashPattern extends OperatorProcessor
{
    private static final Log LOG;
    
    @Override
    public void process(final Operator operator, final List<COSBase> arguments) throws MissingOperandException {
        if (arguments.size() < 2) {
            throw new MissingOperandException(operator, arguments);
        }
        final COSBase base0 = arguments.get(0);
        if (!(base0 instanceof COSArray)) {
            return;
        }
        final COSBase base2 = arguments.get(1);
        if (!(base2 instanceof COSNumber)) {
            return;
        }
        COSArray dashArray = (COSArray)base0;
        final int dashPhase = ((COSNumber)base2).intValue();
        boolean allZero = true;
        for (final COSBase base3 : dashArray) {
            if (!(base3 instanceof COSNumber)) {
                SetLineDashPattern.LOG.warn("dash array has non number element " + base3 + ", ignored");
                dashArray = new COSArray();
                break;
            }
            final COSNumber num = (COSNumber)base3;
            if (num.floatValue() != 0.0f) {
                allZero = false;
                break;
            }
        }
        if (dashArray.size() > 0 && allZero) {
            SetLineDashPattern.LOG.warn("dash lengths all zero, ignored");
            dashArray = new COSArray();
        }
        this.context.setLineDashPattern(dashArray, dashPhase);
    }
    
    @Override
    public String getName() {
        return "d";
    }
    
    static {
        LOG = LogFactory.getLog(SetLineDashPattern.class);
    }
}
