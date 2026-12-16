// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.contentstream.operator.graphics;

import java.io.IOException;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.contentstream.operator.MissingOperandException;
import org.apache.pdfbox.cos.COSBase;
import java.util.List;
import org.apache.pdfbox.contentstream.operator.Operator;

public final class ShadingFill extends GraphicsOperatorProcessor
{
    @Override
    public void process(final Operator operator, final List<COSBase> operands) throws IOException {
        if (operands.isEmpty()) {
            throw new MissingOperandException(operator, operands);
        }
        this.context.shadingFill(operands.get(0));
    }
    
    @Override
    public String getName() {
        return "sh";
    }
}
