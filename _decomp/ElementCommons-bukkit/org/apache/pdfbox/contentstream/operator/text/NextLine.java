// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.contentstream.operator.text;

import java.io.IOException;
import org.apache.pdfbox.cos.COSFloat;
import java.util.ArrayList;
import org.apache.pdfbox.cos.COSBase;
import java.util.List;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.contentstream.operator.OperatorProcessor;

public class NextLine extends OperatorProcessor
{
    @Override
    public void process(final Operator operator, final List<COSBase> arguments) throws IOException {
        final List<COSBase> args = new ArrayList<COSBase>();
        args.add(new COSFloat(0.0f));
        args.add(new COSFloat(-1.0f * this.context.getGraphicsState().getTextState().getLeading()));
        this.context.processOperator("Td", args);
    }
    
    @Override
    public String getName() {
        return "T*";
    }
}
