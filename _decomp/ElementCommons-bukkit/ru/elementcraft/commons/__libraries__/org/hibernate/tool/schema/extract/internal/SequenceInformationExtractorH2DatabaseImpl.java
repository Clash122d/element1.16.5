// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.internal;

public class SequenceInformationExtractorH2DatabaseImpl extends SequenceInformationExtractorLegacyImpl
{
    public static final SequenceInformationExtractorH2DatabaseImpl INSTANCE;
    
    @Override
    protected String sequenceStartValueColumn() {
        return null;
    }
    
    @Override
    protected String sequenceMinValueColumn() {
        return "min_value";
    }
    
    @Override
    protected String sequenceMaxValueColumn() {
        return "max_value";
    }
    
    static {
        INSTANCE = new SequenceInformationExtractorH2DatabaseImpl();
    }
}
