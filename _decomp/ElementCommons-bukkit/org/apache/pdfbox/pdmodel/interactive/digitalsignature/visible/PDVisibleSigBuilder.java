// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.io.OutputStream;
import org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject;
import org.apache.pdfbox.pdmodel.graphics.PDXObject;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAppearanceStream;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAppearanceDictionary;
import org.apache.pdfbox.pdmodel.graphics.form.PDFormXObject;
import org.apache.pdfbox.pdmodel.PDResources;
import org.apache.pdfbox.pdmodel.common.PDStream;
import org.apache.pdfbox.pdmodel.graphics.image.LosslessFactory;
import java.awt.image.BufferedImage;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSArray;
import java.awt.geom.AffineTransform;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.interactive.form.PDField;
import java.util.List;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationWidget;
import org.apache.pdfbox.pdmodel.interactive.digitalsignature.PDSignature;
import org.apache.pdfbox.pdmodel.interactive.form.PDSignatureField;
import org.apache.pdfbox.pdmodel.interactive.form.PDAcroForm;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

public class PDVisibleSigBuilder implements PDFTemplateBuilder
{
    private final PDFTemplateStructure pdfStructure;
    private static final Log LOG;
    
    public PDVisibleSigBuilder() {
        this.pdfStructure = new PDFTemplateStructure();
        PDVisibleSigBuilder.LOG.info("PDF Structure has been created");
    }
    
    @Override
    public void createPage(final PDVisibleSignDesigner properties) {
        final PDPage page = new PDPage(new PDRectangle(properties.getPageWidth(), properties.getPageHeight()));
        this.pdfStructure.setPage(page);
        PDVisibleSigBuilder.LOG.info("PDF page has been created");
    }
    
    @Override
    public void createTemplate(final PDPage page) throws IOException {
        final PDDocument template = new PDDocument();
        template.addPage(page);
        this.pdfStructure.setTemplate(template);
    }
    
    @Override
    public void createAcroForm(final PDDocument template) {
        final PDAcroForm theAcroForm = new PDAcroForm(template);
        template.getDocumentCatalog().setAcroForm(theAcroForm);
        this.pdfStructure.setAcroForm(theAcroForm);
        PDVisibleSigBuilder.LOG.info("AcroForm has been created");
    }
    
    @Override
    public PDFTemplateStructure getStructure() {
        return this.pdfStructure;
    }
    
    @Override
    public void createSignatureField(final PDAcroForm acroForm) throws IOException {
        final PDSignatureField sf = new PDSignatureField(acroForm);
        this.pdfStructure.setSignatureField(sf);
        PDVisibleSigBuilder.LOG.info("Signature field has been created");
    }
    
    @Override
    public void createSignature(final PDSignatureField pdSignatureField, final PDPage page, final String signerName) throws IOException {
        final PDSignature pdSignature = new PDSignature();
        final PDAnnotationWidget widget = pdSignatureField.getWidgets().get(0);
        pdSignatureField.setValue(pdSignature);
        widget.setPage(page);
        page.getAnnotations().add(widget);
        if (!signerName.isEmpty()) {
            pdSignature.setName(signerName);
        }
        this.pdfStructure.setPdSignature(pdSignature);
        PDVisibleSigBuilder.LOG.info("PDSignature has been created");
    }
    
    @Override
    public void createAcroFormDictionary(final PDAcroForm acroForm, final PDSignatureField signatureField) throws IOException {
        final List<PDField> acroFormFields = acroForm.getFields();
        final COSDictionary acroFormDict = acroForm.getCOSObject();
        acroForm.setSignaturesExist(true);
        acroForm.setAppendOnly(true);
        acroFormDict.setDirect(true);
        acroFormFields.add(signatureField);
        acroForm.setDefaultAppearance("/sylfaen 0 Tf 0 g");
        this.pdfStructure.setAcroFormFields(acroFormFields);
        this.pdfStructure.setAcroFormDictionary(acroFormDict);
        PDVisibleSigBuilder.LOG.info("AcroForm dictionary has been created");
    }
    
    @Override
    public void createSignatureRectangle(final PDSignatureField signatureField, final PDVisibleSignDesigner properties) throws IOException {
        final PDRectangle rect = new PDRectangle();
        rect.setUpperRightX(properties.getxAxis() + properties.getWidth());
        rect.setUpperRightY(properties.getTemplateHeight() - properties.getyAxis());
        rect.setLowerLeftY(properties.getTemplateHeight() - properties.getyAxis() - properties.getHeight());
        rect.setLowerLeftX(properties.getxAxis());
        signatureField.getWidgets().get(0).setRectangle(rect);
        this.pdfStructure.setSignatureRectangle(rect);
        PDVisibleSigBuilder.LOG.info("Signature rectangle has been created");
    }
    
    @Deprecated
    @Override
    public void createAffineTransform(final byte[] params) {
        final AffineTransform transform = new AffineTransform(params[0], params[1], params[2], params[3], params[4], params[5]);
        this.pdfStructure.setAffineTransform(transform);
        PDVisibleSigBuilder.LOG.info("Matrix has been added");
    }
    
    @Override
    public void createAffineTransform(final AffineTransform affineTransform) {
        this.pdfStructure.setAffineTransform(affineTransform);
        PDVisibleSigBuilder.LOG.info("Matrix has been added");
    }
    
    @Override
    public void createProcSetArray() {
        final COSArray procSetArr = new COSArray();
        procSetArr.add(COSName.getPDFName("PDF"));
        procSetArr.add(COSName.getPDFName("Text"));
        procSetArr.add(COSName.getPDFName("ImageB"));
        procSetArr.add(COSName.getPDFName("ImageC"));
        procSetArr.add(COSName.getPDFName("ImageI"));
        this.pdfStructure.setProcSet(procSetArr);
        PDVisibleSigBuilder.LOG.info("ProcSet array has been created");
    }
    
    @Override
    public void createSignatureImage(final PDDocument template, final BufferedImage image) throws IOException {
        this.pdfStructure.setImage(LosslessFactory.createFromImage(template, image));
        PDVisibleSigBuilder.LOG.info("Visible Signature Image has been created");
    }
    
    @Deprecated
    @Override
    public void createFormatterRectangle(final byte[] params) {
        final PDRectangle formatterRectangle = new PDRectangle();
        formatterRectangle.setLowerLeftX((float)Math.min(params[0], params[2]));
        formatterRectangle.setLowerLeftY((float)Math.min(params[1], params[3]));
        formatterRectangle.setUpperRightX((float)Math.max(params[0], params[2]));
        formatterRectangle.setUpperRightY((float)Math.max(params[1], params[3]));
        this.pdfStructure.setFormatterRectangle(formatterRectangle);
        PDVisibleSigBuilder.LOG.info("Formatter rectangle has been created");
    }
    
    @Override
    public void createFormatterRectangle(final int[] params) {
        final PDRectangle formatterRectangle = new PDRectangle();
        formatterRectangle.setLowerLeftX((float)Math.min(params[0], params[2]));
        formatterRectangle.setLowerLeftY((float)Math.min(params[1], params[3]));
        formatterRectangle.setUpperRightX((float)Math.max(params[0], params[2]));
        formatterRectangle.setUpperRightY((float)Math.max(params[1], params[3]));
        this.pdfStructure.setFormatterRectangle(formatterRectangle);
        PDVisibleSigBuilder.LOG.info("Formatter rectangle has been created");
    }
    
    @Override
    public void createHolderFormStream(final PDDocument template) {
        final PDStream holderForm = new PDStream(template);
        this.pdfStructure.setHolderFormStream(holderForm);
        PDVisibleSigBuilder.LOG.info("Holder form stream has been created");
    }
    
    @Override
    public void createHolderFormResources() {
        final PDResources holderFormResources = new PDResources();
        this.pdfStructure.setHolderFormResources(holderFormResources);
        PDVisibleSigBuilder.LOG.info("Holder form resources have been created");
    }
    
    @Override
    public void createHolderForm(final PDResources holderFormResources, final PDStream holderFormStream, final PDRectangle bbox) {
        final PDFormXObject holderForm = new PDFormXObject(holderFormStream);
        holderForm.setResources(holderFormResources);
        holderForm.setBBox(bbox);
        holderForm.setFormType(1);
        this.pdfStructure.setHolderForm(holderForm);
        PDVisibleSigBuilder.LOG.info("Holder form has been created");
    }
    
    @Override
    public void createAppearanceDictionary(final PDFormXObject holderForml, final PDSignatureField signatureField) throws IOException {
        final PDAppearanceDictionary appearance = new PDAppearanceDictionary();
        appearance.getCOSObject().setDirect(true);
        final PDAppearanceStream appearanceStream = new PDAppearanceStream(holderForml.getCOSObject());
        appearance.setNormalAppearance(appearanceStream);
        signatureField.getWidgets().get(0).setAppearance(appearance);
        this.pdfStructure.setAppearanceDictionary(appearance);
        PDVisibleSigBuilder.LOG.info("PDF appearance dictionary has been created");
    }
    
    @Override
    public void createInnerFormStream(final PDDocument template) {
        final PDStream innerFormStream = new PDStream(template);
        this.pdfStructure.setInnterFormStream(innerFormStream);
        PDVisibleSigBuilder.LOG.info("Stream of another form (inner form - it will be inside holder form) has been created");
    }
    
    @Override
    public void createInnerFormResource() {
        final PDResources innerFormResources = new PDResources();
        this.pdfStructure.setInnerFormResources(innerFormResources);
        PDVisibleSigBuilder.LOG.info("Resources of another form (inner form - it will be inside holder form)have been created");
    }
    
    @Override
    public void createInnerForm(final PDResources innerFormResources, final PDStream innerFormStream, final PDRectangle bbox) {
        final PDFormXObject innerForm = new PDFormXObject(innerFormStream);
        innerForm.setResources(innerFormResources);
        innerForm.setBBox(bbox);
        innerForm.setFormType(1);
        this.pdfStructure.setInnerForm(innerForm);
        PDVisibleSigBuilder.LOG.info("Another form (inner form - it will be inside holder form) has been created");
    }
    
    @Override
    public void insertInnerFormToHolderResources(final PDFormXObject innerForm, final PDResources holderFormResources) {
        holderFormResources.put(COSName.FRM, innerForm);
        this.pdfStructure.setInnerFormName(COSName.FRM);
        PDVisibleSigBuilder.LOG.info("Now inserted inner form inside holder form");
    }
    
    @Override
    public void createImageFormStream(final PDDocument template) {
        final PDStream imageFormStream = new PDStream(template);
        this.pdfStructure.setImageFormStream(imageFormStream);
        PDVisibleSigBuilder.LOG.info("Created image form stream");
    }
    
    @Override
    public void createImageFormResources() {
        final PDResources imageFormResources = new PDResources();
        this.pdfStructure.setImageFormResources(imageFormResources);
        PDVisibleSigBuilder.LOG.info("Created image form resources");
    }
    
    @Override
    public void createImageForm(final PDResources imageFormResources, final PDResources innerFormResource, final PDStream imageFormStream, final PDRectangle bbox, final AffineTransform at, final PDImageXObject img) throws IOException {
        final PDFormXObject imageForm = new PDFormXObject(imageFormStream);
        imageForm.setBBox(bbox);
        imageForm.setMatrix(at);
        imageForm.setResources(imageFormResources);
        imageForm.setFormType(1);
        imageFormResources.getCOSObject().setDirect(true);
        final COSName imageFormName = COSName.getPDFName("n2");
        innerFormResource.put(imageFormName, imageForm);
        final COSName imageName = imageFormResources.add(img, "img");
        this.pdfStructure.setImageForm(imageForm);
        this.pdfStructure.setImageFormName(imageFormName);
        this.pdfStructure.setImageName(imageName);
        PDVisibleSigBuilder.LOG.info("Created image form");
    }
    
    @Override
    public void createBackgroundLayerForm(final PDResources innerFormResource, final PDRectangle bbox) throws IOException {
        final PDFormXObject n0Form = new PDFormXObject(this.pdfStructure.getTemplate().getDocument().createCOSStream());
        n0Form.setBBox(bbox);
        n0Form.setResources(new PDResources());
        n0Form.setFormType(1);
        innerFormResource.put(COSName.getPDFName("n0"), n0Form);
        PDVisibleSigBuilder.LOG.info("Created background layer form");
    }
    
    @Override
    public void injectProcSetArray(final PDFormXObject innerForm, final PDPage page, final PDResources innerFormResources, final PDResources imageFormResources, final PDResources holderFormResources, final COSArray procSet) {
        innerForm.getResources().getCOSObject().setItem(COSName.PROC_SET, procSet);
        page.getCOSObject().setItem(COSName.PROC_SET, procSet);
        innerFormResources.getCOSObject().setItem(COSName.PROC_SET, procSet);
        imageFormResources.getCOSObject().setItem(COSName.PROC_SET, procSet);
        holderFormResources.getCOSObject().setItem(COSName.PROC_SET, procSet);
        PDVisibleSigBuilder.LOG.info("Inserted ProcSet to PDF");
    }
    
    @Override
    public void injectAppearanceStreams(final PDStream holderFormStream, final PDStream innerFormStream, final PDStream imageFormStream, final COSName imageFormName, final COSName imageName, final COSName innerFormName, final PDVisibleSignDesigner properties) throws IOException {
        final int width = (int)this.getStructure().getFormatterRectangle().getWidth();
        final int height = (int)this.getStructure().getFormatterRectangle().getHeight();
        final String imgFormContent = "q " + width + " 0 0 " + height + " 0 0 cm /" + imageName.getName() + " Do Q\n";
        final String holderFormContent = "q 1 0 0 1 0 0 cm /" + innerFormName.getName() + " Do Q\n";
        final String innerFormContent = "q 1 0 0 1 0 0 cm /n0 Do Q q 1 0 0 1 0 0 cm /" + imageFormName.getName() + " Do Q\n";
        this.appendRawCommands(this.pdfStructure.getHolderFormStream().createOutputStream(), holderFormContent);
        this.appendRawCommands(this.pdfStructure.getInnerFormStream().createOutputStream(), innerFormContent);
        this.appendRawCommands(this.pdfStructure.getImageFormStream().createOutputStream(), imgFormContent);
        PDVisibleSigBuilder.LOG.info("Injected appearance stream to pdf");
    }
    
    public void appendRawCommands(final OutputStream os, final String commands) throws IOException {
        os.write(commands.getBytes("UTF-8"));
        os.close();
    }
    
    @Override
    public void createVisualSignature(final PDDocument template) {
        this.pdfStructure.setVisualSignature(template.getDocument());
        PDVisibleSigBuilder.LOG.info("Visible signature has been created");
    }
    
    @Override
    public void createWidgetDictionary(final PDSignatureField signatureField, final PDResources holderFormResources) throws IOException {
        final COSDictionary widgetDict = signatureField.getWidgets().get(0).getCOSObject();
        widgetDict.setNeedToBeUpdated(true);
        widgetDict.setItem(COSName.DR, holderFormResources.getCOSObject());
        this.pdfStructure.setWidgetDictionary(widgetDict);
        PDVisibleSigBuilder.LOG.info("WidgetDictionary has been created");
    }
    
    @Override
    public void closeTemplate(final PDDocument template) throws IOException {
        template.close();
        this.pdfStructure.getTemplate().close();
    }
    
    static {
        LOG = LogFactory.getLog(PDVisibleSigBuilder.class);
    }
}
