// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.xmp.schemas;

import org.apache.xmlgraphics.xmp.PropertyAccess;
import org.apache.xmlgraphics.xmp.XMPArrayType;
import org.apache.xmlgraphics.xmp.XMPStructure;
import org.apache.xmlgraphics.xmp.XMPProperty;
import org.apache.xmlgraphics.xmp.XMPConstants;
import java.util.Date;
import org.apache.xmlgraphics.xmp.XMPSchemaRegistry;
import org.apache.xmlgraphics.xmp.Metadata;
import org.apache.xmlgraphics.xmp.XMPSchemaAdapter;

public class XMPBasicAdapter extends XMPSchemaAdapter
{
    private static final String ADVISORY = "Advisory";
    private static final String BASE_URL = "BaseURL";
    private static final String CREATE_DATE = "CreateDate";
    private static final String CREATOR_TOOL = "CreatorTool";
    private static final String IDENTIFIER = "Identifier";
    private static final String LABEL = "Label";
    private static final String METADATA_DATE = "MetadataDate";
    private static final String MODIFY_DATE = "ModifyDate";
    private static final String NICKNAME = "Nickname";
    private static final String RATING = "Rating";
    private static final String THUMBNAILS = "Thumbnails";
    
    public XMPBasicAdapter(final Metadata meta, final String namespace) {
        super(meta, XMPSchemaRegistry.getInstance().getSchema(namespace));
    }
    
    public void setBaseUrl(final String value) {
        this.setValue("BaseURL", value);
    }
    
    public String getBaseUrl() {
        return this.getValue("BaseURL");
    }
    
    public void setCreateDate(final Date creationDate) {
        this.setDateValue("CreateDate", creationDate);
    }
    
    public Date getCreateDate() {
        return this.getDateValue("CreateDate");
    }
    
    public void setCreatorTool(final String value) {
        this.setValue("CreatorTool", value);
    }
    
    public String getCreatorTool() {
        return this.getValue("CreatorTool");
    }
    
    public void addIdentifier(final String value) {
        this.addStringToBag("Identifier", value);
    }
    
    public void setIdentifier(final String value, final String qualifier) {
        final PropertyAccess pa = this.findQualifiedStructure("Identifier", XMPBasicSchema.SCHEME_QUALIFIER, qualifier);
        if (pa != null) {
            pa.setProperty(new XMPProperty(XMPConstants.RDF_VALUE, value));
        }
        else {
            final XMPStructure struct = new XMPStructure();
            struct.setProperty(new XMPProperty(XMPConstants.RDF_VALUE, value));
            struct.setProperty(new XMPProperty(XMPBasicSchema.SCHEME_QUALIFIER, qualifier));
            this.addObjectToArray("Identifier", struct, XMPArrayType.BAG);
        }
    }
    
    public String[] getIdentifiers() {
        return this.getStringArray("Identifier");
    }
    
    public String getIdentifier(final String qualifier) {
        final Object value = this.findQualifiedValue("Identifier", XMPBasicSchema.SCHEME_QUALIFIER, qualifier);
        return (value != null) ? value.toString() : null;
    }
    
    public void setModifyDate(final Date modifyDate) {
        this.setDateValue("ModifyDate", modifyDate);
    }
    
    public Date getModifyDate() {
        return this.getDateValue("ModifyDate");
    }
    
    public void setMetadataDate(final Date metadataDate) {
        this.setDateValue("MetadataDate", metadataDate);
    }
    
    public Date getMetadataDate() {
        return this.getDateValue("MetadataDate");
    }
}
