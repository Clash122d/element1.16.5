// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.common.COSObjectable;

public class PDMarkedContentReference implements COSObjectable
{
    public static final String TYPE = "MCR";
    private final COSDictionary dictionary;
    
    public PDMarkedContentReference() {
        (this.dictionary = new COSDictionary()).setName(COSName.TYPE, "MCR");
    }
    
    public PDMarkedContentReference(final COSDictionary dictionary) {
        this.dictionary = dictionary;
    }
    
    @Override
    public COSDictionary getCOSObject() {
        return this.dictionary;
    }
    
    public PDPage getPage() {
        final COSDictionary pg = (COSDictionary)this.getCOSObject().getDictionaryObject(COSName.PG);
        if (pg != null) {
            return new PDPage(pg);
        }
        return null;
    }
    
    public void setPage(final PDPage page) {
        this.getCOSObject().setItem(COSName.PG, page);
    }
    
    public int getMCID() {
        return this.getCOSObject().getInt(COSName.MCID);
    }
    
    public void setMCID(final int mcid) {
        this.getCOSObject().setInt(COSName.MCID, mcid);
    }
    
    @Override
    public String toString() {
        return "mcid=" + this.getMCID();
    }
}
