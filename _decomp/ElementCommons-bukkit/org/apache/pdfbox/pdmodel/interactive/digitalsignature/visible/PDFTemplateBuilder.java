// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject;
import org.apache.pdfbox.pdmodel.graphics.form.PDFormXObject;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.common.PDStream;
import org.apache.pdfbox.pdmodel.PDResources;
import java.awt.image.BufferedImage;
import org.apache.pdfbox.pdmodel.interactive.form.PDSignatureField;
import org.apache.pdfbox.pdmodel.interactive.form.PDAcroForm;
import org.apache.pdfbox.pdmodel.PDDocument;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDPage;
import java.awt.geom.AffineTransform;

public interface PDFTemplateBuilder
{
    @Deprecated
    void createAffineTransform(final byte[] p0);
    
    void createAffineTransform(final AffineTransform p0);
    
    void createPage(final PDVisibleSignDesigner p0);
    
    void createTemplate(final PDPage p0) throws IOException;
    
    void createAcroForm(final PDDocument p0);
    
    void createSignatureField(final PDAcroForm p0) throws IOException;
    
    void createSignature(final PDSignatureField p0, final PDPage p1, final String p2) throws IOException;
    
    void createAcroFormDictionary(final PDAcroForm p0, final PDSignatureField p1) throws IOException;
    
    void createSignatureRectangle(final PDSignatureField p0, final PDVisibleSignDesigner p1) throws IOException;
    
    void createProcSetArray();
    
    void createSignatureImage(final PDDocument p0, final BufferedImage p1) throws IOException;
    
    @Deprecated
    void createFormatterRectangle(final byte[] p0);
    
    void createFormatterRectangle(final int[] p0);
    
    void createHolderFormStream(final PDDocument p0);
    
    void createHolderFormResources();
    
    void createHolderForm(final PDResources p0, final PDStream p1, final PDRectangle p2);
    
    void createAppearanceDictionary(final PDFormXObject p0, final PDSignatureField p1) throws IOException;
    
    void createInnerFormStream(final PDDocument p0);
    
    void createInnerFormResource();
    
    void createInnerForm(final PDResources p0, final PDStream p1, final PDRectangle p2);
    
    void insertInnerFormToHolderResources(final PDFormXObject p0, final PDResources p1);
    
    void createImageFormStream(final PDDocument p0);
    
    void createImageFormResources();
    
    void createImageForm(final PDResources p0, final PDResources p1, final PDStream p2, final PDRectangle p3, final AffineTransform p4, final PDImageXObject p5) throws IOException;
    
    void createBackgroundLayerForm(final PDResources p0, final PDRectangle p1) throws IOException;
    
    void injectProcSetArray(final PDFormXObject p0, final PDPage p1, final PDResources p2, final PDResources p3, final PDResources p4, final COSArray p5);
    
    void injectAppearanceStreams(final PDStream p0, final PDStream p1, final PDStream p2, final COSName p3, final COSName p4, final COSName p5, final PDVisibleSignDesigner p6) throws IOException;
    
    void createVisualSignature(final PDDocument p0);
    
    void createWidgetDictionary(final PDSignatureField p0, final PDResources p1) throws IOException;
    
    PDFTemplateStructure getStructure();
    
    void closeTemplate(final PDDocument p0) throws IOException;
}
