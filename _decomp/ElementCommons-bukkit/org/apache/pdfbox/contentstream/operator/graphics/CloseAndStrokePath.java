// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.contentstream.operator.graphics;

import java.io.IOException;
import org.apache.pdfbox.cos.COSBase;
import java.util.List;
import org.apache.pdfbox.contentstream.operator.Operator;

public class CloseAndStrokePath extends GraphicsOperatorProcessor
{
    @Override
    public void process(final Operator operator, final List<COSBase> arguments) throws IOException {
        this.context.processOperator("h", arguments);
        this.context.processOperator("S", arguments);
    }
    
    @Override
    public String getName() {
        return "s";
    }
}
