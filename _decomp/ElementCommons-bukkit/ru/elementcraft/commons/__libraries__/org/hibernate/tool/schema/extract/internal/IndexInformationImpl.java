// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.internal;

import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.SchemaManagementException;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.ColumnInformation;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.IndexInformation;

public class IndexInformationImpl implements IndexInformation
{
    private final Identifier indexIdentifier;
    private final List<ColumnInformation> columnList;
    
    public IndexInformationImpl(final Identifier indexIdentifier, final List<ColumnInformation> columnList) {
        this.indexIdentifier = indexIdentifier;
        this.columnList = columnList;
    }
    
    @Override
    public Identifier getIndexIdentifier() {
        return this.indexIdentifier;
    }
    
    @Override
    public List<ColumnInformation> getIndexedColumns() {
        return this.columnList;
    }
    
    public static Builder builder(final Identifier indexIdentifier) {
        return new Builder(indexIdentifier);
    }
    
    public static class Builder
    {
        private final Identifier indexIdentifier;
        private final List<ColumnInformation> columnList;
        
        public Builder(final Identifier indexIdentifier) {
            this.columnList = new ArrayList<ColumnInformation>();
            this.indexIdentifier = indexIdentifier;
        }
        
        public Builder addColumn(final ColumnInformation columnInformation) {
            this.columnList.add(columnInformation);
            return this;
        }
        
        public IndexInformationImpl build() {
            if (this.columnList.isEmpty()) {
                throw new SchemaManagementException("Attempt to resolve JDBC metadata failed to find columns for index [" + this.indexIdentifier.getText());
            }
            return new IndexInformationImpl(this.indexIdentifier, Collections.unmodifiableList((List<? extends ColumnInformation>)this.columnList));
        }
    }
}
