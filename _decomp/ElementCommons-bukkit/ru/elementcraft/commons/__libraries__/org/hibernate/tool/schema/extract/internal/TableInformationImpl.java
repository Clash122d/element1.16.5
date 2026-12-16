// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.internal;

import java.util.Iterator;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.ColumnInformation;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.IndexInformation;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.ForeignKeyInformation;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.PrimaryKeyInformation;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.QualifiedTableName;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.IdentifierHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.InformationExtractor;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.TableInformation;

public class TableInformationImpl implements TableInformation
{
    private final InformationExtractor extractor;
    private final IdentifierHelper identifierHelper;
    private final QualifiedTableName tableName;
    private final boolean physicalTable;
    private final String comment;
    private PrimaryKeyInformation primaryKey;
    private Map<Identifier, ForeignKeyInformation> foreignKeys;
    private Map<Identifier, IndexInformation> indexes;
    private Map<Identifier, ColumnInformation> columns;
    private boolean wasPrimaryKeyLoaded;
    
    public TableInformationImpl(final InformationExtractor extractor, final IdentifierHelper identifierHelper, final QualifiedTableName tableName, final boolean physicalTable, final String comment) {
        this.columns = new HashMap<Identifier, ColumnInformation>();
        this.wasPrimaryKeyLoaded = false;
        this.extractor = extractor;
        this.identifierHelper = identifierHelper;
        this.tableName = tableName;
        this.physicalTable = physicalTable;
        this.comment = comment;
    }
    
    @Override
    public QualifiedTableName getName() {
        return this.tableName;
    }
    
    @Override
    public boolean isPhysicalTable() {
        return this.physicalTable;
    }
    
    @Override
    public String getComment() {
        return this.comment;
    }
    
    @Override
    public ColumnInformation getColumn(final Identifier columnIdentifier) {
        return this.columns.get(new Identifier(this.identifierHelper.toMetaDataObjectName(columnIdentifier), false));
    }
    
    @Override
    public PrimaryKeyInformation getPrimaryKey() {
        if (!this.wasPrimaryKeyLoaded) {
            this.primaryKey = this.extractor.getPrimaryKey(this);
            this.wasPrimaryKeyLoaded = true;
        }
        return this.primaryKey;
    }
    
    @Override
    public Iterable<ForeignKeyInformation> getForeignKeys() {
        return this.foreignKeys().values();
    }
    
    protected Map<Identifier, ForeignKeyInformation> foreignKeys() {
        if (this.foreignKeys == null) {
            final Map<Identifier, ForeignKeyInformation> fkMap = new HashMap<Identifier, ForeignKeyInformation>();
            final Iterable<ForeignKeyInformation> fks = this.extractor.getForeignKeys(this);
            for (final ForeignKeyInformation fk : fks) {
                fkMap.put(fk.getForeignKeyIdentifier(), fk);
            }
            this.foreignKeys = fkMap;
        }
        return this.foreignKeys;
    }
    
    @Override
    public ForeignKeyInformation getForeignKey(final Identifier fkIdentifier) {
        return this.foreignKeys().get(new Identifier(this.identifierHelper.toMetaDataObjectName(fkIdentifier), false));
    }
    
    @Override
    public Iterable<IndexInformation> getIndexes() {
        return this.indexes().values();
    }
    
    protected Map<Identifier, IndexInformation> indexes() {
        if (this.indexes == null) {
            final Map<Identifier, IndexInformation> indexMap = new HashMap<Identifier, IndexInformation>();
            final Iterable<IndexInformation> indexes = this.extractor.getIndexes(this);
            for (final IndexInformation index : indexes) {
                indexMap.put(index.getIndexIdentifier(), index);
            }
            this.indexes = indexMap;
        }
        return this.indexes;
    }
    
    @Override
    public void addColumn(final ColumnInformation columnIdentifier) {
        this.columns.put(columnIdentifier.getColumnIdentifier(), columnIdentifier);
    }
    
    @Override
    public IndexInformation getIndex(final Identifier indexName) {
        return this.indexes().get(new Identifier(this.identifierHelper.toMetaDataObjectName(indexName), false));
    }
    
    @Override
    public String toString() {
        return "TableInformationImpl(" + this.tableName.toString();
    }
}
