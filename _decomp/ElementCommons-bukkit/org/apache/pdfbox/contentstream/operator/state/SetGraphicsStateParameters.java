// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.contentstream.operator.state;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.graphics.state.PDExtendedGraphicsState;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.contentstream.operator.MissingOperandException;
import org.apache.pdfbox.cos.COSBase;
import java.util.List;
import org.apache.pdfbox.contentstream.operator.Operator;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;
import org.apache.pdfbox.contentstream.operator.OperatorProcessor;

public class SetGraphicsStateParameters extends OperatorProcessor
{
    private static final Log LOG;
    
    @Override
    public void process(final Operator operator, final List<COSBase> arguments) throws IOException {
        if (arguments.isEmpty()) {
            throw new MissingOperandException(operator, arguments);
        }
        final COSBase base0 = arguments.get(0);
        if (!(base0 instanceof COSName)) {
            return;
        }
        final COSName graphicsName = (COSName)base0;
        final PDExtendedGraphicsState gs = this.context.getResources().getExtGState(graphicsName);
        if (gs == null) {
            SetGraphicsStateParameters.LOG.error("name for 'gs' operator not found in resources: /" + graphicsName.getName());
            return;
        }
        gs.copyIntoGraphicsState(this.context.getGraphicsState());
    }
    
    @Override
    public String getName() {
        return "gs";
    }
    
    static {
        LOG = LogFactory.getLog(SetGraphicsStateParameters.class);
    }
}
