// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.internal.hbm;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.CustomSql;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmOnDeleteEnum;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmFetchStyleEnum;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchStyle;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.InLineViewSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.MappingException;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.TableSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.TableInformationContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.EntityNamingSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.ColumnSource;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.TableSpecificationSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmSecondaryTableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.SecondaryTableSource;

class SecondaryTableSourceImpl extends AbstractHbmSourceNode implements SecondaryTableSource
{
    private final JaxbHbmSecondaryTableType jaxbSecondaryTableMapping;
    private final TableSpecificationSource joinTable;
    private final String logicalTableName;
    private final List<ColumnSource> keyColumnSources;
    
    public SecondaryTableSourceImpl(final MappingDocument sourceMappingDocument, final JaxbHbmSecondaryTableType jaxbSecondaryTableMapping, final EntityNamingSource entityNamingSource, final Helper.InLineViewNameInferrer inLineViewNameInferrer) {
        super(sourceMappingDocument);
        this.jaxbSecondaryTableMapping = jaxbSecondaryTableMapping;
        this.joinTable = Helper.createTableSource(sourceMappingDocument, jaxbSecondaryTableMapping, inLineViewNameInferrer);
        if (this.joinTable instanceof TableSource && StringHelper.isEmpty(((TableSource)this.joinTable).getExplicitTableName())) {
            throw new MappingException(String.format(Locale.ENGLISH, "Secondary table (<join/>) must explicitly name table or sub-select, but neither specified for entity [%s]", entityNamingSource.getEntityName()), sourceMappingDocument.getOrigin());
        }
        this.logicalTableName = ((this.joinTable instanceof TableSource) ? ((TableSource)this.joinTable).getExplicitTableName() : ((InLineViewSource)this.joinTable).getLogicalName());
        this.keyColumnSources = RelationalValueSourceHelper.buildColumnSources(sourceMappingDocument, this.logicalTableName, new RelationalValueSourceHelper.AbstractColumnsAndFormulasSource() {
            @Override
            public XmlElementMetadata getSourceType() {
                return XmlElementMetadata.KEY;
            }
            
            @Override
            public String getSourceName() {
                return null;
            }
            
            @Override
            public String getColumnAttribute() {
                return jaxbSecondaryTableMapping.getKey().getColumnAttribute();
            }
            
            @Override
            public List getColumnOrFormulaElements() {
                return jaxbSecondaryTableMapping.getKey().getColumn();
            }
            
            @Override
            public Boolean isNullable() {
                return false;
            }
        });
    }
    
    @Override
    public TableSpecificationSource getTableSource() {
        return this.joinTable;
    }
    
    @Override
    public List<ColumnSource> getPrimaryKeyColumnSources() {
        return this.keyColumnSources;
    }
    
    @Override
    public String getLogicalTableNameForContainedColumns() {
        return this.logicalTableName;
    }
    
    @Override
    public String getComment() {
        return this.jaxbSecondaryTableMapping.getComment();
    }
    
    @Override
    public FetchStyle getFetchStyle() {
        return (this.jaxbSecondaryTableMapping.getFetch() == JaxbHbmFetchStyleEnum.JOIN) ? FetchStyle.JOIN : FetchStyle.SELECT;
    }
    
    @Override
    public boolean isInverse() {
        return this.jaxbSecondaryTableMapping.isInverse();
    }
    
    @Override
    public boolean isOptional() {
        return this.jaxbSecondaryTableMapping.isOptional();
    }
    
    @Override
    public boolean isCascadeDeleteEnabled() {
        return this.jaxbSecondaryTableMapping.getKey().getOnDelete() == JaxbHbmOnDeleteEnum.CASCADE;
    }
    
    @Override
    public String getExplicitForeignKeyName() {
        return this.jaxbSecondaryTableMapping.getKey().getForeignKey();
    }
    
    @Override
    public boolean createForeignKeyConstraint() {
        return true;
    }
    
    @Override
    public CustomSql getCustomSqlInsert() {
        return Helper.buildCustomSql(this.jaxbSecondaryTableMapping.getSqlInsert());
    }
    
    @Override
    public CustomSql getCustomSqlUpdate() {
        return Helper.buildCustomSql(this.jaxbSecondaryTableMapping.getSqlUpdate());
    }
    
    @Override
    public CustomSql getCustomSqlDelete() {
        return Helper.buildCustomSql(this.jaxbSecondaryTableMapping.getSqlDelete());
    }
}
