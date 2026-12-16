// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.interactive.action;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.util.Charsets;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;

public class PDActionURI extends PDAction
{
    public static final String SUB_TYPE = "URI";
    
    public PDActionURI() {
        this.setSubType("URI");
    }
    
    public PDActionURI(final COSDictionary a) {
        super(a);
    }
    
    @Deprecated
    public String getS() {
        return this.action.getNameAsString(COSName.S);
    }
    
    @Deprecated
    public void setS(final String s) {
        this.action.setName(COSName.S, s);
    }
    
    public String getURI() {
        final COSBase base = this.action.getDictionaryObject(COSName.URI);
        if (base instanceof COSString) {
            final byte[] bytes = ((COSString)base).getBytes();
            if (bytes.length >= 2) {
                if ((bytes[0] & 0xFF) == 0xFE && (bytes[1] & 0xFF) == 0xFF) {
                    return this.action.getString(COSName.URI);
                }
                if ((bytes[0] & 0xFF) == 0xFF && (bytes[1] & 0xFF) == 0xFE) {
                    return this.action.getString(COSName.URI);
                }
            }
            return new String(bytes, Charsets.UTF_8);
        }
        return null;
    }
    
    public void setURI(final String uri) {
        this.action.setString(COSName.URI, uri);
    }
    
    public boolean shouldTrackMousePosition() {
        return this.action.getBoolean("IsMap", false);
    }
    
    public void setTrackMousePosition(final boolean value) {
        this.action.setBoolean("IsMap", value);
    }
}
