// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.contentstream.operator.markedcontent;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.graphics.PDXObject;
import org.apache.pdfbox.pdmodel.graphics.form.PDTransparencyGroup;
import org.apache.pdfbox.pdmodel.graphics.form.PDFormXObject;
import org.apache.pdfbox.text.PDFMarkedContentExtractor;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.contentstream.operator.MissingOperandException;
import org.apache.pdfbox.cos.COSBase;
import java.util.List;
import org.apache.pdfbox.contentstream.operator.Operator;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;
import org.apache.pdfbox.contentstream.operator.OperatorProcessor;

public class DrawObject extends OperatorProcessor
{
    private static final Log LOG;
    
    @Override
    public void process(final Operator operator, final List<COSBase> arguments) throws IOException {
        if (arguments.isEmpty()) {
            throw new MissingOperandException(operator, arguments);
        }
        final COSBase base0 = arguments.get(0);
        if (!(base0 instanceof COSName)) {
            return;
        }
        final COSName name = (COSName)base0;
        final PDXObject xobject = this.context.getResources().getXObject(name);
        ((PDFMarkedContentExtractor)this.context).xobject(xobject);
        if (xobject instanceof PDFormXObject) {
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
