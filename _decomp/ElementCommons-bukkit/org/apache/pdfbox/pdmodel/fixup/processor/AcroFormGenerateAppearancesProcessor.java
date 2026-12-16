// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.fixup.processor;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import org.apache.pdfbox.pdmodel.interactive.form.PDAcroForm;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.fixup.PDDocumentFixup;
import org.apache.pdfbox.pdmodel.PDDocument;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

public class AcroFormGenerateAppearancesProcessor extends AbstractProcessor
{
    private static final Log LOG;
    
    public AcroFormGenerateAppearancesProcessor(final PDDocument document) {
        super(document);
    }
    
    @Override
    public void process() {
        final PDAcroForm acroForm = this.document.getDocumentCatalog().getAcroForm(null);
        if (acroForm != null && acroForm.getNeedAppearances()) {
            try {
                AcroFormGenerateAppearancesProcessor.LOG.debug("trying to generate appearance streams for fields as NeedAppearances is true()");
                acroForm.refreshAppearances();
                acroForm.setNeedAppearances(false);
            }
            catch (final IOException ioe) {
                AcroFormGenerateAppearancesProcessor.LOG.debug("couldn't generate appearance stream for some fields - check output");
                AcroFormGenerateAppearancesProcessor.LOG.debug(ioe.getMessage());
            }
            catch (final IllegalArgumentException iae) {
                AcroFormGenerateAppearancesProcessor.LOG.debug("couldn't generate appearance stream for some fields - check output");
                AcroFormGenerateAppearancesProcessor.LOG.debug(iae.getMessage());
            }
        }
    }
    
    static {
        LOG = LogFactory.getLog(AcroFormGenerateAppearancesProcessor.class);
    }
}
