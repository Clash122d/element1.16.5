// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.graphics.color;

import java.io.ByteArrayInputStream;
import java.awt.color.ICC_Profile;
import org.apache.pdfbox.cos.COSStream;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.common.PDStream;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import java.io.InputStream;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.common.COSObjectable;

public final class PDOutputIntent implements COSObjectable
{
    private final COSDictionary dictionary;
    
    public PDOutputIntent(final PDDocument doc, final InputStream colorProfile) throws IOException {
        (this.dictionary = new COSDictionary()).setItem(COSName.TYPE, COSName.OUTPUT_INTENT);
        this.dictionary.setItem(COSName.S, COSName.GTS_PDFA1);
        final PDStream destOutputIntent = this.configureOutputProfile(doc, colorProfile);
        this.dictionary.setItem(COSName.DEST_OUTPUT_PROFILE, destOutputIntent);
    }
    
    public PDOutputIntent(final COSDictionary dictionary) {
        this.dictionary = dictionary;
    }
    
    @Override
    public COSBase getCOSObject() {
        return this.dictionary;
    }
    
    public COSStream getDestOutputIntent() {
        return (COSStream)this.dictionary.getDictionaryObject(COSName.DEST_OUTPUT_PROFILE);
    }
    
    public String getInfo() {
        return this.dictionary.getString(COSName.INFO);
    }
    
    public void setInfo(final String value) {
        this.dictionary.setString(COSName.INFO, value);
    }
    
    public String getOutputCondition() {
        return this.dictionary.getString(COSName.OUTPUT_CONDITION);
    }
    
    public void setOutputCondition(final String value) {
        this.dictionary.setString(COSName.OUTPUT_CONDITION, value);
    }
    
    public String getOutputConditionIdentifier() {
        return this.dictionary.getString(COSName.OUTPUT_CONDITION_IDENTIFIER);
    }
    
    public void setOutputConditionIdentifier(final String value) {
        this.dictionary.setString(COSName.OUTPUT_CONDITION_IDENTIFIER, value);
    }
    
    public String getRegistryName() {
        return this.dictionary.getString(COSName.REGISTRY_NAME);
    }
    
    public void setRegistryName(final String value) {
        this.dictionary.setString(COSName.REGISTRY_NAME, value);
    }
    
    private PDStream configureOutputProfile(final PDDocument doc, final InputStream colorProfile) throws IOException {
        final ICC_Profile icc = ICC_Profile.getInstance(colorProfile);
        final PDStream stream = new PDStream(doc, new ByteArrayInputStream(icc.getData()), COSName.FLATE_DECODE);
        stream.getCOSObject().setInt(COSName.N, icc.getNumComponents());
        return stream;
    }
}
