// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.contentstream.operator.color;

import java.io.IOException;
import org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSBase;
import java.util.List;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.contentstream.operator.OperatorProcessor;

public class SetNonStrokingColorSpace extends OperatorProcessor
{
    @Override
    public void process(final Operator operator, final List<COSBase> arguments) throws IOException {
        final COSBase base = arguments.get(0);
        if (!(base instanceof COSName)) {
            return;
        }
        final PDColorSpace cs = this.context.getResources().getColorSpace((COSName)base);
        this.context.getGraphicsState().setNonStrokingColorSpace(cs);
        this.context.getGraphicsState().setNonStrokingColor(cs.getInitialColor());
    }
    
    @Override
    public String getName() {
        return "cs";
    }
}
