// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.apache.pdfbox.pdmodel.common.COSObjectable;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.common.filespecification.PDFileSpecification;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;

public class PDAnnotationFileAttachment extends PDAnnotationMarkup
{
    public static final String ATTACHMENT_NAME_PUSH_PIN = "PushPin";
    public static final String ATTACHMENT_NAME_GRAPH = "Graph";
    public static final String ATTACHMENT_NAME_PAPERCLIP = "Paperclip";
    public static final String ATTACHMENT_NAME_TAG = "Tag";
    public static final String SUB_TYPE = "FileAttachment";
    
    public PDAnnotationFileAttachment() {
        this.getCOSObject().setName(COSName.SUBTYPE, "FileAttachment");
    }
    
    public PDAnnotationFileAttachment(final COSDictionary field) {
        super(field);
    }
    
    public PDFileSpecification getFile() throws IOException {
        return PDFileSpecification.createFS(this.getCOSObject().getDictionaryObject("FS"));
    }
    
    public void setFile(final PDFileSpecification file) {
        this.getCOSObject().setItem("FS", file);
    }
    
    public String getAttachmentName() {
        return this.getCOSObject().getNameAsString(COSName.NAME, "PushPin");
    }
    
    @Deprecated
    public void setAttachementName(final String name) {
        this.getCOSObject().setName(COSName.NAME, name);
    }
    
    public void setAttachmentName(final String name) {
        this.getCOSObject().setName(COSName.NAME, name);
    }
}
