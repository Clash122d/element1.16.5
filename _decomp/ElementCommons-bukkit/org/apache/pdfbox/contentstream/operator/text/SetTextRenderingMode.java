// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.contentstream.operator.text;

import java.io.IOException;
import org.apache.pdfbox.pdmodel.graphics.state.RenderingMode;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.contentstream.operator.MissingOperandException;
import org.apache.pdfbox.cos.COSBase;
import java.util.List;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.contentstream.operator.OperatorProcessor;

public class SetTextRenderingMode extends OperatorProcessor
{
    @Override
    public void process(final Operator operator, final List<COSBase> arguments) throws IOException {
        if (arguments.isEmpty()) {
            throw new MissingOperandException(operator, arguments);
        }
        final COSBase base0 = arguments.get(0);
        if (!(base0 instanceof COSNumber)) {
            return;
        }
        final COSNumber mode = (COSNumber)base0;
        final int val = mode.intValue();
        if (val < 0 || val >= RenderingMode.values().length) {
            return;
        }
        final RenderingMode renderingMode = RenderingMode.fromInt(val);
        this.context.getGraphicsState().getTextState().setRenderingMode(renderingMode);
    }
    
    @Override
    public String getName() {
        return "Tr";
    }
}
