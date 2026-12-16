// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.contentstream.operator.text;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.font.PDFont;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.contentstream.operator.MissingOperandException;
import org.apache.pdfbox.cos.COSBase;
import java.util.List;
import org.apache.pdfbox.contentstream.operator.Operator;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;
import org.apache.pdfbox.contentstream.operator.OperatorProcessor;

public class SetFontAndSize extends OperatorProcessor
{
    private static final Log LOG;
    
    @Override
    public void process(final Operator operator, final List<COSBase> arguments) throws IOException {
        if (arguments.size() < 2) {
            throw new MissingOperandException(operator, arguments);
        }
        final COSBase base0 = arguments.get(0);
        final COSBase base2 = arguments.get(1);
        if (!(base0 instanceof COSName)) {
            return;
        }
        if (!(base2 instanceof COSNumber)) {
            return;
        }
        final COSName fontName = (COSName)base0;
        final float fontSize = ((COSNumber)base2).floatValue();
        this.context.getGraphicsState().getTextState().setFontSize(fontSize);
        final PDFont font = this.context.getResources().getFont(fontName);
        if (font == null) {
            SetFontAndSize.LOG.warn("font '" + fontName.getName() + "' not found in resources");
        }
        this.context.getGraphicsState().getTextState().setFont(font);
    }
    
    @Override
    public String getName() {
        return "Tf";
    }
    
    static {
        LOG = LogFactory.getLog(SetFontAndSize.class);
    }
}
