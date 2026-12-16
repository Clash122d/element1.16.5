// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Exportable;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.QualifiedSequenceName;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.SqlStringGenerationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.Metadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Sequence;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.Exporter;

public class StandardSequenceExporter implements Exporter<Sequence>
{
    private final Dialect dialect;
    
    public StandardSequenceExporter(final Dialect dialect) {
        this.dialect = dialect;
    }
    
    @Override
    public String[] getSqlCreateStrings(final Sequence sequence, final Metadata metadata, final SqlStringGenerationContext context) {
        return this.dialect.getSequenceSupport().getCreateSequenceStrings(this.getFormattedSequenceName(sequence.getName(), metadata, context), sequence.getInitialValue(), sequence.getIncrementSize());
    }
    
    @Override
    public String[] getSqlDropStrings(final Sequence sequence, final Metadata metadata, final SqlStringGenerationContext context) {
        return this.dialect.getSequenceSupport().getDropSequenceStrings(this.getFormattedSequenceName(sequence.getName(), metadata, context));
    }
    
    protected String getFormattedSequenceName(final QualifiedSequenceName name, final Metadata metadata, final SqlStringGenerationContext context) {
        return context.format(name);
    }
}
