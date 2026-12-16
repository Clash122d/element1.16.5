// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.contentstream.operator.text;

import java.io.IOException;
import org.apache.pdfbox.cos.COSBase;
import java.util.List;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.contentstream.operator.OperatorProcessor;

public class ShowTextLine extends OperatorProcessor
{
    @Override
    public void process(final Operator operator, final List<COSBase> arguments) throws IOException {
        this.context.processOperator("T*", null);
        this.context.processOperator("Tj", arguments);
    }
    
    @Override
    public String getName() {
        return "'";
    }
}
