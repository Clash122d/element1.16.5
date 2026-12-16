// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import java.io.IOException;
import java.io.InputStream;

public class PDVisibleSigProperties
{
    private String signerName;
    private String signerLocation;
    private String signatureReason;
    private boolean visualSignEnabled;
    private int page;
    private int preferredSize;
    private InputStream visibleSignature;
    private PDVisibleSignDesigner pdVisibleSignature;
    
    public void buildSignature() throws IOException {
        final PDFTemplateBuilder builder = new PDVisibleSigBuilder();
        final PDFTemplateCreator creator = new PDFTemplateCreator(builder);
        this.setVisibleSignature(creator.buildPDF(this.getPdVisibleSignature()));
    }
    
    public String getSignerName() {
        return this.signerName;
    }
    
    public PDVisibleSigProperties signerName(final String signerName) {
        this.signerName = signerName;
        return this;
    }
    
    public String getSignerLocation() {
        return this.signerLocation;
    }
    
    public PDVisibleSigProperties signerLocation(final String signerLocation) {
        this.signerLocation = signerLocation;
        return this;
    }
    
    public String getSignatureReason() {
        return this.signatureReason;
    }
    
    public PDVisibleSigProperties signatureReason(final String signatureReason) {
        this.signatureReason = signatureReason;
        return this;
    }
    
    public int getPage() {
        return this.page;
    }
    
    public PDVisibleSigProperties page(final int page) {
        this.page = page;
        return this;
    }
    
    public int getPreferredSize() {
        return this.preferredSize;
    }
    
    public PDVisibleSigProperties preferredSize(final int preferredSize) {
        this.preferredSize = preferredSize;
        return this;
    }
    
    public boolean isVisualSignEnabled() {
        return this.visualSignEnabled;
    }
    
    public PDVisibleSigProperties visualSignEnabled(final boolean visualSignEnabled) {
        this.visualSignEnabled = visualSignEnabled;
        return this;
    }
    
    public PDVisibleSignDesigner getPdVisibleSignature() {
        return this.pdVisibleSignature;
    }
    
    public PDVisibleSigProperties setPdVisibleSignature(final PDVisibleSignDesigner pdVisibleSignature) {
        this.pdVisibleSignature = pdVisibleSignature;
        return this;
    }
    
    public InputStream getVisibleSignature() {
        return this.visibleSignature;
    }
    
    public void setVisibleSignature(final InputStream visibleSignature) {
        this.visibleSignature = visibleSignature;
    }
}
