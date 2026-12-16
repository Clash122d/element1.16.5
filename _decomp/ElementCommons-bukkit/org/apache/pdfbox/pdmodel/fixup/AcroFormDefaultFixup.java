// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.fixup;

import org.apache.pdfbox.pdmodel.interactive.form.PDAcroForm;
import org.apache.pdfbox.pdmodel.fixup.processor.AcroFormGenerateAppearancesProcessor;
import org.apache.pdfbox.pdmodel.fixup.processor.AcroFormOrphanWidgetsProcessor;
import org.apache.pdfbox.pdmodel.fixup.processor.AcroFormDefaultsProcessor;
import org.apache.pdfbox.pdmodel.PDDocument;

public class AcroFormDefaultFixup extends AbstractFixup
{
    public AcroFormDefaultFixup(final PDDocument document) {
        super(document);
    }
    
    @Override
    public void apply() {
        new AcroFormDefaultsProcessor(this.document).process();
        final PDAcroForm acroForm = this.document.getDocumentCatalog().getAcroForm(null);
        if (acroForm != null && acroForm.getNeedAppearances()) {
            if (acroForm.getFields().isEmpty()) {
                new AcroFormOrphanWidgetsProcessor(this.document).process();
            }
            new AcroFormGenerateAppearancesProcessor(this.document).process();
        }
    }
}
