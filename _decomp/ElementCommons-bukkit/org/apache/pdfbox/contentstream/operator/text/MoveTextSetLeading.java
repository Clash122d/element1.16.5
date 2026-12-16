// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.contentstream.operator.text;

import java.io.IOException;
import org.apache.pdfbox.cos.COSFloat;
import java.util.ArrayList;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.contentstream.operator.MissingOperandException;
import org.apache.pdfbox.cos.COSBase;
import java.util.List;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.contentstream.operator.OperatorProcessor;

public class MoveTextSetLeading extends OperatorProcessor
{
    @Override
    public void process(final Operator operator, final List<COSBase> arguments) throws IOException {
        if (arguments.size() < 2) {
            throw new MissingOperandException(operator, arguments);
        }
        final COSBase base1 = arguments.get(1);
        if (!(base1 instanceof COSNumber)) {
            return;
        }
        final COSNumber y = (COSNumber)base1;
        final List<COSBase> args = new ArrayList<COSBase>();
        args.add(new COSFloat(-1.0f * y.floatValue()));
        this.context.processOperator("TL", args);
        this.context.processOperator("Td", arguments);
    }
    
    @Override
    public String getName() {
        return "TD";
    }
}
