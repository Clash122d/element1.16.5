// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.internal;

import java.sql.SQLException;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.SequenceInformation;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.ExtractionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.SequenceInformationExtractor;

public class SequenceInformationExtractorNoOpImpl implements SequenceInformationExtractor
{
    public static final SequenceInformationExtractorNoOpImpl INSTANCE;
    
    @Override
    public Iterable<SequenceInformation> extractMetadata(final ExtractionContext extractionContext) throws SQLException {
        return (Iterable<SequenceInformation>)Collections.emptyList();
    }
    
    static {
        INSTANCE = new SequenceInformationExtractorNoOpImpl();
    }
}
