// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import java.io.IOException;
import java.io.OutputStream;
import org.apache.pdfbox.pdfwriter.COSWriter;
import java.io.ByteArrayOutputStream;
import java.io.ByteArrayInputStream;
import org.apache.pdfbox.cos.COSDocument;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.interactive.form.PDField;
import java.util.List;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAppearanceDictionary;
import org.apache.pdfbox.pdmodel.graphics.form.PDFormXObject;
import org.apache.pdfbox.pdmodel.PDResources;
import org.apache.pdfbox.pdmodel.common.PDStream;
import org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject;
import org.apache.pdfbox.cos.COSArray;
import java.awt.geom.AffineTransform;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.interactive.digitalsignature.PDSignature;
import org.apache.pdfbox.pdmodel.interactive.form.PDSignatureField;
import org.apache.pdfbox.pdmodel.interactive.form.PDAcroForm;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;

public class PDFTemplateStructure
{
    private PDPage page;
    private PDDocument template;
    private PDAcroForm acroForm;
    private PDSignatureField signatureField;
    private PDSignature pdSignature;
    private COSDictionary acroFormDictionary;
    private PDRectangle signatureRectangle;
    private AffineTransform affineTransform;
    private COSArray procSet;
    private PDImageXObject image;
    private PDRectangle formatterRectangle;
    private PDStream holderFormStream;
    private PDResources holderFormResources;
    private PDFormXObject holderForm;
    private PDAppearanceDictionary appearanceDictionary;
    private PDStream innerFormStream;
    private PDResources innerFormResources;
    private PDFormXObject innerForm;
    private PDStream imageFormStream;
    private PDResources imageFormResources;
    private List<PDField> acroFormFields;
    private COSName innerFormName;
    private COSName imageFormName;
    private COSName imageName;
    private COSDocument visualSignature;
    private PDFormXObject imageForm;
    private COSDictionary widgetDictionary;
    
    public PDPage getPage() {
        return this.page;
    }
    
    public void setPage(final PDPage page) {
        this.page = page;
    }
    
    public PDDocument getTemplate() {
        return this.template;
    }
    
    public void setTemplate(final PDDocument template) {
        this.template = template;
    }
    
    public PDAcroForm getAcroForm() {
        return this.acroForm;
    }
    
    public void setAcroForm(final PDAcroForm acroForm) {
        this.acroForm = acroForm;
    }
    
    public PDSignatureField getSignatureField() {
        return this.signatureField;
    }
    
    public void setSignatureField(final PDSignatureField signatureField) {
        this.signatureField = signatureField;
    }
    
    public PDSignature getPdSignature() {
        return this.pdSignature;
    }
    
    public void setPdSignature(final PDSignature pdSignature) {
        this.pdSignature = pdSignature;
    }
    
    public COSDictionary getAcroFormDictionary() {
        return this.acroFormDictionary;
    }
    
    public void setAcroFormDictionary(final COSDictionary acroFormDictionary) {
        this.acroFormDictionary = acroFormDictionary;
    }
    
    public PDRectangle getSignatureRectangle() {
        return this.signatureRectangle;
    }
    
    public void setSignatureRectangle(final PDRectangle signatureRectangle) {
        this.signatureRectangle = signatureRectangle;
    }
    
    public AffineTransform getAffineTransform() {
        return this.affineTransform;
    }
    
    public void setAffineTransform(final AffineTransform affineTransform) {
        this.affineTransform = affineTransform;
    }
    
    public COSArray getProcSet() {
        return this.procSet;
    }
    
    public void setProcSet(final COSArray procSet) {
        this.procSet = procSet;
    }
    
    public PDImageXObject getImage() {
        return this.image;
    }
    
    public void setImage(final PDImageXObject image) {
        this.image = image;
    }
    
    public PDRectangle getFormatterRectangle() {
        return this.formatterRectangle;
    }
    
    public void setFormatterRectangle(final PDRectangle formatterRectangle) {
        this.formatterRectangle = formatterRectangle;
    }
    
    public PDStream getHolderFormStream() {
        return this.holderFormStream;
    }
    
    public void setHolderFormStream(final PDStream holderFormStream) {
        this.holderFormStream = holderFormStream;
    }
    
    public PDFormXObject getHolderForm() {
        return this.holderForm;
    }
    
    public void setHolderForm(final PDFormXObject holderForm) {
        this.holderForm = holderForm;
    }
    
    public PDResources getHolderFormResources() {
        return this.holderFormResources;
    }
    
    public void setHolderFormResources(final PDResources holderFormResources) {
        this.holderFormResources = holderFormResources;
    }
    
    public PDAppearanceDictionary getAppearanceDictionary() {
        return this.appearanceDictionary;
    }
    
    public void setAppearanceDictionary(final PDAppearanceDictionary appearanceDictionary) {
        this.appearanceDictionary = appearanceDictionary;
    }
    
    public PDStream getInnerFormStream() {
        return this.innerFormStream;
    }
    
    public void setInnterFormStream(final PDStream innerFormStream) {
        this.innerFormStream = innerFormStream;
    }
    
    public PDResources getInnerFormResources() {
        return this.innerFormResources;
    }
    
    public void setInnerFormResources(final PDResources innerFormResources) {
        this.innerFormResources = innerFormResources;
    }
    
    public PDFormXObject getInnerForm() {
        return this.innerForm;
    }
    
    public void setInnerForm(final PDFormXObject innerForm) {
        this.innerForm = innerForm;
    }
    
    public COSName getInnerFormName() {
        return this.innerFormName;
    }
    
    public void setInnerFormName(final COSName innerFormName) {
        this.innerFormName = innerFormName;
    }
    
    public PDStream getImageFormStream() {
        return this.imageFormStream;
    }
    
    public void setImageFormStream(final PDStream imageFormStream) {
        this.imageFormStream = imageFormStream;
    }
    
    public PDResources getImageFormResources() {
        return this.imageFormResources;
    }
    
    public void setImageFormResources(final PDResources imageFormResources) {
        this.imageFormResources = imageFormResources;
    }
    
    public PDFormXObject getImageForm() {
        return this.imageForm;
    }
    
    public void setImageForm(final PDFormXObject imageForm) {
        this.imageForm = imageForm;
    }
    
    public COSName getImageFormName() {
        return this.imageFormName;
    }
    
    public void setImageFormName(final COSName imageFormName) {
        this.imageFormName = imageFormName;
    }
    
    public COSName getImageName() {
        return this.imageName;
    }
    
    public void setImageName(final COSName imageName) {
        this.imageName = imageName;
    }
    
    public COSDocument getVisualSignature() {
        return this.visualSignature;
    }
    
    public void setVisualSignature(final COSDocument visualSignature) {
        this.visualSignature = visualSignature;
    }
    
    public List<PDField> getAcroFormFields() {
        return this.acroFormFields;
    }
    
    public void setAcroFormFields(final List<PDField> acroFormFields) {
        this.acroFormFields = acroFormFields;
    }
    
    @Deprecated
    public ByteArrayInputStream getTemplateAppearanceStream() throws IOException {
        final COSDocument visualSignature = this.getVisualSignature();
        final ByteArrayOutputStream memoryOut = new ByteArrayOutputStream();
        final COSWriter memoryWriter = new COSWriter(memoryOut);
        memoryWriter.write(visualSignature);
        final ByteArrayInputStream input = new ByteArrayInputStream(memoryOut.toByteArray());
        this.getTemplate().close();
        return input;
    }
    
    public COSDictionary getWidgetDictionary() {
        return this.widgetDictionary;
    }
    
    public void setWidgetDictionary(final COSDictionary widgetDictionary) {
        this.widgetDictionary = widgetDictionary;
    }
}
