// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.contentstream.operator.graphics;

import java.io.IOException;
import org.apache.pdfbox.pdmodel.graphics.image.PDImage;
import org.apache.pdfbox.pdmodel.graphics.image.PDInlineImage;
import org.apache.pdfbox.cos.COSBase;
import java.util.List;
import org.apache.pdfbox.contentstream.operator.Operator;

public final class BeginInlineImage extends GraphicsOperatorProcessor
{
    @Override
    public void process(final Operator operator, final List<COSBase> operands) throws IOException {
        if (operator.getImageData() == null || operator.getImageData().length == 0) {
            return;
        }
        final PDImage image = new PDInlineImage(operator.getImageParameters(), operator.getImageData(), this.context.getResources());
        this.context.drawImage(image);
    }
    
    @Override
    public String getName() {
        return "BI";
    }
}
