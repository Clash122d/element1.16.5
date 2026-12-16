// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.internal;

public class SequenceInformationExtractorDB2DatabaseImpl extends SequenceInformationExtractorLegacyImpl
{
    public static final SequenceInformationExtractorDB2DatabaseImpl INSTANCE;
    
    @Override
    protected String sequenceNameColumn() {
        return "seqname";
    }
    
    @Override
    protected String sequenceCatalogColumn() {
        return null;
    }
    
    @Override
    protected String sequenceSchemaColumn() {
        return "seqschema";
    }
    
    @Override
    protected String sequenceStartValueColumn() {
        return "start";
    }
    
    @Override
    protected String sequenceMinValueColumn() {
        return "minvalue";
    }
    
    @Override
    protected String sequenceMaxValueColumn() {
        return "maxvalue";
    }
    
    static {
        INSTANCE = new SequenceInformationExtractorDB2DatabaseImpl();
    }
}
