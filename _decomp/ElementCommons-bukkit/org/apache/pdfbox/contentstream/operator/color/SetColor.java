// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.contentstream.operator.color;

import java.io.IOException;
import org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace;
import org.apache.pdfbox.pdmodel.graphics.color.PDColor;
import java.util.Collection;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.contentstream.operator.MissingOperandException;
import org.apache.pdfbox.pdmodel.graphics.color.PDPattern;
import org.apache.pdfbox.cos.COSBase;
import java.util.List;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.contentstream.operator.OperatorProcessor;

public abstract class SetColor extends OperatorProcessor
{
    @Override
    public void process(final Operator operator, final List<COSBase> arguments) throws IOException {
        final PDColorSpace colorSpace = this.getColorSpace();
        if (!(colorSpace instanceof PDPattern)) {
            if (arguments.size() < colorSpace.getNumberOfComponents()) {
                throw new MissingOperandException(operator, arguments);
            }
            if (!this.checkArrayTypesClass(arguments, COSNumber.class)) {
                return;
            }
        }
        final COSArray array = new COSArray();
        array.addAll(arguments);
        this.setColor(new PDColor(array, colorSpace));
    }
    
    protected abstract PDColor getColor();
    
    protected abstract void setColor(final PDColor p0);
    
    protected abstract PDColorSpace getColorSpace();
}
