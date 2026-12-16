// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.contentstream.operator.graphics;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.graphics.PDXObject;
import org.apache.pdfbox.pdmodel.graphics.form.PDTransparencyGroup;
import org.apache.pdfbox.pdmodel.graphics.form.PDFormXObject;
import org.apache.pdfbox.pdmodel.graphics.image.PDImage;
import org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject;
import org.apache.pdfbox.pdmodel.MissingResourceException;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.contentstream.operator.MissingOperandException;
import org.apache.pdfbox.cos.COSBase;
import java.util.List;
import org.apache.pdfbox.contentstream.operator.Operator;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

public final class DrawObject extends GraphicsOperatorProcessor
{
    private static final Log LOG;
    
    @Override
    public void process(final Operator operator, final List<COSBase> operands) throws IOException {
        if (operands.isEmpty()) {
            throw new MissingOperandException(operator, operands);
        }
        final COSBase base0 = operands.get(0);
        if (!(base0 instanceof COSName)) {
            return;
        }
        final COSName objectName = (COSName)base0;
        final PDXObject xobject = this.context.getResources().getXObject(objectName);
        if (xobject == null) {
            throw new MissingResourceException("Missing XObject: " + objectName.getName());
        }
        if (xobject instanceof PDImageXObject) {
            final PDImageXObject image = (PDImageXObject)xobject;
            this.context.drawImage(image);
        }
        else if (xobject instanceof PDFormXObject) {
            try {
                this.context.increaseLevel();
                if (this.context.getLevel() > 25) {
                    DrawObject.LOG.error("recursion is too deep, skipping form XObject");
                    return;
                }
                final PDFormXObject form = (PDFormXObject)xobject;
                if (form instanceof PDTransparencyGroup) {
                    this.context.showTransparencyGroup((PDTransparencyGroup)form);
                }
                else {
                    this.context.showForm(form);
                }
            }
            finally {
                this.context.decreaseLevel();
            }
        }
    }
    
    @Override
    public String getName() {
        return "Do";
    }
    
    static {
        LOG = LogFactory.getLog(DrawObject.class);
    }
}
