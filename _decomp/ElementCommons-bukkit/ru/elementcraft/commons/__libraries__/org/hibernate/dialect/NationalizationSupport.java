// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

public enum NationalizationSupport
{
    IMPLICIT(1, 12, -1, 2005), 
    EXPLICIT(-15, -9, -16, 2011), 
    UNSUPPORTED;
    
    private final int charVariantCode;
    private final int varcharVariantCode;
    private final int longVarcharVariantCode;
    private final int clobVariantCode;
    
    private NationalizationSupport() {
        this(-1, -1, -1, -1);
    }
    
    private NationalizationSupport(final int charVariantCode, final int varcharVariantCode, final int longVarcharVariantCode, final int clobVariantCode) {
        this.charVariantCode = charVariantCode;
        this.varcharVariantCode = varcharVariantCode;
        this.longVarcharVariantCode = longVarcharVariantCode;
        this.clobVariantCode = clobVariantCode;
    }
    
    public int getCharVariantCode() {
        return this.charVariantCode;
    }
    
    public int getVarcharVariantCode() {
        return this.varcharVariantCode;
    }
    
    public int getLongVarcharVariantCode() {
        return this.longVarcharVariantCode;
    }
    
    public int getClobVariantCode() {
        return this.clobVariantCode;
    }
}
