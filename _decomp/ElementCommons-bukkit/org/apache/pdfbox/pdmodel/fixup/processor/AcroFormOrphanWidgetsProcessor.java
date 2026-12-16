// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.fixup.processor;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import org.apache.pdfbox.pdmodel.font.FontMapping;
import org.apache.pdfbox.pdmodel.font.FontMapper;
import org.apache.pdfbox.pdmodel.font.PDFont;
import org.apache.pdfbox.pdmodel.font.PDType0Font;
import org.apache.fontbox.ttf.TrueTypeFont;
import org.apache.pdfbox.pdmodel.font.PDFontDescriptor;
import org.apache.pdfbox.pdmodel.font.FontMappers;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAppearanceStream;
import org.apache.pdfbox.pdmodel.PDResources;
import org.apache.pdfbox.pdmodel.interactive.form.PDNonTerminalField;
import org.apache.pdfbox.pdmodel.interactive.form.PDFieldFactory;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationWidget;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotation;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.apache.pdfbox.pdmodel.interactive.form.PDVariableText;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDPage;
import java.util.ArrayList;
import org.apache.pdfbox.pdmodel.interactive.form.PDField;
import java.util.HashMap;
import org.apache.pdfbox.pdmodel.interactive.form.PDAcroForm;
import org.apache.pdfbox.pdmodel.fixup.PDDocumentFixup;
import org.apache.pdfbox.pdmodel.PDDocument;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

public class AcroFormOrphanWidgetsProcessor extends AbstractProcessor
{
    private static final Log LOG;
    
    public AcroFormOrphanWidgetsProcessor(final PDDocument document) {
        super(document);
    }
    
    @Override
    public void process() {
        final PDAcroForm acroForm = this.document.getDocumentCatalog().getAcroForm(null);
        if (acroForm != null) {
            this.resolveFieldsFromWidgets(acroForm);
        }
    }
    
    private void resolveFieldsFromWidgets(final PDAcroForm acroForm) {
        final Map<String, PDField> nonTerminalFieldsMap = new HashMap<String, PDField>();
        AcroFormOrphanWidgetsProcessor.LOG.debug("rebuilding fields from widgets");
        final List<PDField> fields = new ArrayList<PDField>();
        for (final PDPage page : this.document.getPages()) {
            try {
                this.handleAnnotations(acroForm, fields, page.getAnnotations(), nonTerminalFieldsMap);
            }
            catch (final IOException ioe) {
                AcroFormOrphanWidgetsProcessor.LOG.debug("couldn't read annotations for page " + ioe.getMessage());
            }
        }
        acroForm.setFields(fields);
        for (final PDField field : acroForm.getFieldTree()) {
            if (field instanceof PDVariableText) {
                this.ensureFontResources(acroForm.getDefaultResources(), (PDVariableText)field);
            }
        }
    }
    
    private void handleAnnotations(final PDAcroForm acroForm, final List<PDField> fields, final List<PDAnnotation> annotations, final Map<String, PDField> nonTerminalFieldsMap) {
        final PDResources acroFormResources = acroForm.getDefaultResources();
        for (final PDAnnotation annot : annotations) {
            if (annot instanceof PDAnnotationWidget) {
                this.addFontFromWidget(acroFormResources, annot);
                if (annot.getCOSObject().containsKey(COSName.PARENT)) {
                    final PDField resolvedField = this.resolveNonRootField(acroForm, (PDAnnotationWidget)annot, nonTerminalFieldsMap);
                    if (resolvedField == null) {
                        continue;
                    }
                    fields.add(resolvedField);
                }
                else {
                    fields.add(PDFieldFactory.createField(acroForm, annot.getCOSObject(), null));
                }
            }
        }
    }
    
    private void addFontFromWidget(final PDResources acroFormResources, final PDAnnotation annotation) {
        final PDAppearanceStream normalAppearanceStream = annotation.getNormalAppearanceStream();
        if (normalAppearanceStream != null && normalAppearanceStream.getResources() != null) {
            final PDResources widgetResources = normalAppearanceStream.getResources();
            for (final COSName fontName : widgetResources.getFontNames()) {
                if (!fontName.getName().startsWith("+")) {
                    try {
                        if (acroFormResources.getFont(fontName) != null) {
                            continue;
                        }
                        acroFormResources.put(fontName, widgetResources.getFont(fontName));
                        AcroFormOrphanWidgetsProcessor.LOG.debug("qdded font resource to AcroForm from widget for font name " + fontName.getName());
                    }
                    catch (final IOException ioe) {
                        AcroFormOrphanWidgetsProcessor.LOG.debug("unable to add font to AcroForm for font name " + fontName.getName());
                    }
                }
                else {
                    AcroFormOrphanWidgetsProcessor.LOG.debug("font resource for widget was a subsetted font - ignored: " + fontName.getName());
                }
            }
        }
    }
    
    private PDField resolveNonRootField(final PDAcroForm acroForm, final PDAnnotationWidget widget, final Map<String, PDField> nonTerminalFieldsMap) {
        COSDictionary parent;
        for (parent = widget.getCOSObject().getCOSDictionary(COSName.PARENT); parent.containsKey(COSName.PARENT); parent = parent.getCOSDictionary(COSName.PARENT)) {}
        if (nonTerminalFieldsMap.get(parent.getString(COSName.T)) == null) {
            final PDField field = PDFieldFactory.createField(acroForm, parent, null);
            nonTerminalFieldsMap.put(field.getFullyQualifiedName(), field);
            return field;
        }
        return null;
    }
    
    private void ensureFontResources(final PDResources defaultResources, final PDVariableText field) {
        final String daString = field.getDefaultAppearance();
        if (daString.startsWith("/") && daString.length() > 1) {
            final COSName fontName = COSName.getPDFName(daString.substring(1, daString.indexOf(" ")));
            try {
                if (defaultResources != null && defaultResources.getFont(fontName) == null) {
                    AcroFormOrphanWidgetsProcessor.LOG.debug("trying to add missing font resource for field " + field.getFullyQualifiedName());
                    final FontMapper mapper = FontMappers.instance();
                    final FontMapping<TrueTypeFont> fontMapping = mapper.getTrueTypeFont(fontName.getName(), null);
                    if (fontMapping != null) {
                        final PDType0Font pdFont = PDType0Font.load(this.document, fontMapping.getFont(), false);
                        AcroFormOrphanWidgetsProcessor.LOG.debug("looked up font for " + fontName.getName() + " - found " + fontMapping.getFont().getName());
                        defaultResources.put(fontName, pdFont);
                    }
                    else {
                        AcroFormOrphanWidgetsProcessor.LOG.debug("no suitable font found for field " + field.getFullyQualifiedName() + " for font name " + fontName.getName());
                    }
                }
            }
            catch (final IOException ioe) {
                AcroFormOrphanWidgetsProcessor.LOG.debug("Unable to handle font resources for field " + field.getFullyQualifiedName() + ": " + ioe.getMessage());
            }
        }
    }
    
    static {
        LOG = LogFactory.getLog(AcroFormOrphanWidgetsProcessor.class);
    }
}
