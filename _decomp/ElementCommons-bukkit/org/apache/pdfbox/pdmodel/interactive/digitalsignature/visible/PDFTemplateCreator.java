// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.io.ByteArrayInputStream;
import java.io.OutputStream;
import org.apache.pdfbox.pdfwriter.COSWriter;
import java.io.ByteArrayOutputStream;
import org.apache.pdfbox.cos.COSDocument;
import java.io.IOException;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.graphics.form.PDFormXObject;
import org.apache.pdfbox.pdmodel.PDResources;
import org.apache.pdfbox.pdmodel.common.PDStream;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import java.awt.geom.AffineTransform;
import org.apache.pdfbox.pdmodel.interactive.form.PDSignatureField;
import org.apache.pdfbox.pdmodel.interactive.form.PDAcroForm;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import java.io.InputStream;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

public class PDFTemplateCreator
{
    private final PDFTemplateBuilder pdfBuilder;
    private static final Log LOG;
    
    public PDFTemplateCreator(final PDFTemplateBuilder templateBuilder) {
        this.pdfBuilder = templateBuilder;
    }
    
    public PDFTemplateStructure getPdfStructure() {
        return this.pdfBuilder.getStructure();
    }
    
    public InputStream buildPDF(final PDVisibleSignDesigner properties) throws IOException {
        PDFTemplateCreator.LOG.info("pdf building has been started");
        final PDFTemplateStructure pdfStructure = this.pdfBuilder.getStructure();
        this.pdfBuilder.createProcSetArray();
        this.pdfBuilder.createPage(properties);
        final PDPage page = pdfStructure.getPage();
        this.pdfBuilder.createTemplate(page);
        final PDDocument template = pdfStructure.getTemplate();
        this.pdfBuilder.createAcroForm(template);
        final PDAcroForm acroForm = pdfStructure.getAcroForm();
        this.pdfBuilder.createSignatureField(acroForm);
        final PDSignatureField pdSignatureField = pdfStructure.getSignatureField();
        this.pdfBuilder.createSignature(pdSignatureField, page, "");
        this.pdfBuilder.createAcroFormDictionary(acroForm, pdSignatureField);
        this.pdfBuilder.createAffineTransform(properties.getTransform());
        final AffineTransform transform = pdfStructure.getAffineTransform();
        this.pdfBuilder.createSignatureRectangle(pdSignatureField, properties);
        this.pdfBuilder.createFormatterRectangle(properties.getFormatterRectangleParameters());
        final PDRectangle bbox = pdfStructure.getFormatterRectangle();
        this.pdfBuilder.createSignatureImage(template, properties.getImage());
        this.pdfBuilder.createHolderFormStream(template);
        final PDStream holderFormStream = pdfStructure.getHolderFormStream();
        this.pdfBuilder.createHolderFormResources();
        final PDResources holderFormResources = pdfStructure.getHolderFormResources();
        this.pdfBuilder.createHolderForm(holderFormResources, holderFormStream, bbox);
        this.pdfBuilder.createAppearanceDictionary(pdfStructure.getHolderForm(), pdSignatureField);
        this.pdfBuilder.createInnerFormStream(template);
        this.pdfBuilder.createInnerFormResource();
        final PDResources innerFormResource = pdfStructure.getInnerFormResources();
        this.pdfBuilder.createInnerForm(innerFormResource, pdfStructure.getInnerFormStream(), bbox);
        final PDFormXObject innerForm = pdfStructure.getInnerForm();
        this.pdfBuilder.insertInnerFormToHolderResources(innerForm, holderFormResources);
        this.pdfBuilder.createImageFormStream(template);
        final PDStream imageFormStream = pdfStructure.getImageFormStream();
        this.pdfBuilder.createImageFormResources();
        final PDResources imageFormResources = pdfStructure.getImageFormResources();
        this.pdfBuilder.createImageForm(imageFormResources, innerFormResource, imageFormStream, bbox, transform, pdfStructure.getImage());
        this.pdfBuilder.createBackgroundLayerForm(innerFormResource, bbox);
        this.pdfBuilder.injectProcSetArray(innerForm, page, innerFormResource, imageFormResources, holderFormResources, pdfStructure.getProcSet());
        final COSName imageFormName = pdfStructure.getImageFormName();
        final COSName imageName = pdfStructure.getImageName();
        final COSName innerFormName = pdfStructure.getInnerFormName();
        this.pdfBuilder.injectAppearanceStreams(holderFormStream, imageFormStream, imageFormStream, imageFormName, imageName, innerFormName, properties);
        this.pdfBuilder.createVisualSignature(template);
        this.pdfBuilder.createWidgetDictionary(pdSignatureField, holderFormResources);
        final InputStream in = this.getVisualSignatureAsStream(pdfStructure.getVisualSignature());
        PDFTemplateCreator.LOG.info("stream returning started, size= " + in.available());
        template.close();
        return in;
    }
    
    private InputStream getVisualSignatureAsStream(final COSDocument visualSignature) throws IOException {
        final ByteArrayOutputStream baos = new ByteArrayOutputStream();
        final COSWriter writer = new COSWriter(baos);
        writer.write(visualSignature);
        writer.close();
        return new ByteArrayInputStream(baos.toByteArray());
    }
    
    static {
        LOG = LogFactory.getLog(PDFTemplateCreator.class);
    }
}
