// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi;

import java.sql.SQLException;

public interface SequenceInformationExtractor
{
    Iterable<SequenceInformation> extractMetadata(final ExtractionContext p0) throws SQLException;
}
