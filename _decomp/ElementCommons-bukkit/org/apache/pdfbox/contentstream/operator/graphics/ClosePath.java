// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.contentstream.operator.graphics;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.io.IOException;
import org.apache.pdfbox.cos.COSBase;
import java.util.List;
import org.apache.pdfbox.contentstream.operator.Operator;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

public final class ClosePath extends GraphicsOperatorProcessor
{
    private static final Log LOG;
    
    @Override
    public void process(final Operator operator, final List<COSBase> operands) throws IOException {
        if (this.context.getCurrentPoint() == null) {
            ClosePath.LOG.warn("ClosePath without initial MoveTo");
            return;
        }
        this.context.closePath();
    }
    
    @Override
    public String getName() {
        return "h";
    }
    
    static {
        LOG = LogFactory.getLog(ClosePath.class);
    }
}
