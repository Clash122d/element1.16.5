// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.contentstream.operator.state;

import org.apache.pdfbox.cos.COSBase;
import java.util.List;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.contentstream.operator.OperatorProcessor;

public class Save extends OperatorProcessor
{
    @Override
    public void process(final Operator operator, final List<COSBase> arguments) {
        this.context.saveGraphicsState();
    }
    
    @Override
    public String getName() {
        return "q";
    }
}
