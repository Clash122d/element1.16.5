// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.poifs.crypt;

public enum ChainingMode
{
    ecb("ECB", 1, (String)null), 
    cbc("CBC", 2, "ChainingModeCBC"), 
    cfb("CFB8", 3, "ChainingModeCFB");
    
    public final String jceId;
    public final int ecmaId;
    public final String xmlId;
    
    private ChainingMode(final String jceId, final int ecmaId, final String xmlId) {
        this.jceId = jceId;
        this.ecmaId = ecmaId;
        this.xmlId = xmlId;
    }
    
    public static ChainingMode fromXmlId(final String xmlId) {
        for (final ChainingMode cm : values()) {
            if (cm.xmlId != null && cm.xmlId.equals(xmlId)) {
                return cm;
            }
        }
        return null;
    }
}
