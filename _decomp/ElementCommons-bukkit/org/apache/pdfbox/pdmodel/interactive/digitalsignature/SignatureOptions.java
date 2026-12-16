// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.interactive.digitalsignature;

import org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible.PDVisibleSigProperties;
import org.apache.pdfbox.pdfparser.PDFParser;
import org.apache.pdfbox.io.RandomAccessBuffer;
import java.io.InputStream;
import java.io.IOException;
import org.apache.pdfbox.io.RandomAccessBufferedFileInputStream;
import java.io.File;
import org.apache.pdfbox.io.RandomAccessRead;
import org.apache.pdfbox.cos.COSDocument;
import java.io.Closeable;

public class SignatureOptions implements Closeable
{
    private COSDocument visualSignature;
    private int preferredSignatureSize;
    private int pageNo;
    private RandomAccessRead pdfSource;
    public static final int DEFAULT_SIGNATURE_SIZE = 9472;
    
    public SignatureOptions() {
        this.pdfSource = null;
        this.pageNo = 0;
    }
    
    public void setPage(final int pageNo) {
        this.pageNo = pageNo;
    }
    
    public int getPage() {
        return this.pageNo;
    }
    
    public void setVisualSignature(final File file) throws IOException {
        this.initFromRandomAccessRead(new RandomAccessBufferedFileInputStream(file));
    }
    
    public void setVisualSignature(final InputStream is) throws IOException {
        this.initFromRandomAccessRead(new RandomAccessBuffer(is));
    }
    
    private void initFromRandomAccessRead(final RandomAccessRead rar) throws IOException {
        this.pdfSource = rar;
        final PDFParser parser = new PDFParser(this.pdfSource);
        parser.parse();
        this.visualSignature = parser.getDocument();
    }
    
    public void setVisualSignature(final PDVisibleSigProperties visSignatureProperties) throws IOException {
        this.setVisualSignature(visSignatureProperties.getVisibleSignature());
    }
    
    public COSDocument getVisualSignature() {
        return this.visualSignature;
    }
    
    public int getPreferredSignatureSize() {
        return this.preferredSignatureSize;
    }
    
    public void setPreferredSignatureSize(final int size) {
        if (size > 0) {
            this.preferredSignatureSize = size;
        }
    }
    
    @Override
    public void close() throws IOException {
        if (this.visualSignature != null) {
            this.visualSignature.close();
        }
        if (this.pdfSource != null) {
            this.pdfSource.close();
        }
    }
}
