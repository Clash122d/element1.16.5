// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.contentstream.operator.text;

import java.io.IOException;
import org.apache.pdfbox.contentstream.operator.MissingOperandException;
import org.apache.pdfbox.cos.COSBase;
import java.util.List;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.contentstream.operator.OperatorProcessor;

public class ShowTextLineAndSpace extends OperatorProcessor
{
    @Override
    public void process(final Operator operator, final List<COSBase> arguments) throws IOException {
        if (arguments.size() < 3) {
            throw new MissingOperandException(operator, arguments);
        }
        this.context.processOperator("Tw", arguments.subList(0, 1));
        this.context.processOperator("Tc", arguments.subList(1, 2));
        this.context.processOperator("'", arguments.subList(2, 3));
    }
    
    @Override
    public String getName() {
        return "\"";
    }
}
