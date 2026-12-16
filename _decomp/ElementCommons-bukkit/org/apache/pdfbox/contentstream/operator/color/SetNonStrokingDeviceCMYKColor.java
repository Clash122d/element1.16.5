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

public class SetNonStrokingDeviceCMYKColor extends SetNonStrokingColor
{
    @Override
    public void process(final Operator operator, final List<COSBase> arguments) throws IOException {
        final PDColorSpace cs = this.context.getResources().getColorSpace(COSName.DEVICECMYK);
        this.context.getGraphicsState().setNonStrokingColorSpace(cs);
        super.process(operator, arguments);
    }
    
    @Override
    public String getName() {
        return "k";
    }
}
