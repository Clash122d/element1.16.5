// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.derived;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.cte.CteColumn;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.cte.SqmCteStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.FromClauseAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.cte.SqmCteTable;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public class CteTupleTableGroupProducer extends AnonymousTupleTableGroupProducer
{
    private final AnonymousTupleBasicValuedModelPart searchModelPart;
    private final AnonymousTupleBasicValuedModelPart cycleMarkModelPart;
    private final AnonymousTupleBasicValuedModelPart cyclePathModelPart;
    
    public CteTupleTableGroupProducer(final SqmCteTable<?> sqmCteTable, final String aliasStem, final List<SqlSelection> sqlSelections, final FromClauseAccess fromClauseAccess) {
        super(sqmCteTable, aliasStem, sqlSelections, fromClauseAccess);
        final SqmCteStatement<?> cteStatement = sqmCteTable.getCteStatement();
        final BasicType<String> stringType = cteStatement.nodeBuilder().getTypeConfiguration().getBasicTypeForJavaType(String.class);
        this.searchModelPart = createModelPart(this, cteStatement.getSearchAttributeName(), stringType);
        this.cycleMarkModelPart = createModelPart(this, cteStatement.getCycleMarkAttributeName(), (cteStatement.getCycleLiteral() == null) ? null : ((BasicType)cteStatement.getCycleLiteral().getNodeType()));
        this.cyclePathModelPart = createModelPart(this, cteStatement.getCyclePathAttributeName(), stringType);
    }
    
    private static AnonymousTupleBasicValuedModelPart createModelPart(final MappingType declaringType, final String attributeName, final BasicType<?> basicType) {
        if (attributeName != null) {
            return new AnonymousTupleBasicValuedModelPart(declaringType, attributeName, attributeName, basicType, basicType, -1);
        }
        return null;
    }
    
    public List<CteColumn> determineCteColumns() {
        final List<CteColumn> columns = new ArrayList<CteColumn>(this.getModelParts().size());
        this.forEachSelectable((selectionIndex, selectableMapping) -> columns.add(new CteColumn(selectableMapping.getSelectionExpression(), selectableMapping.getJdbcMapping())));
        return columns;
    }
    
    @Override
    public ModelPart findSubPart(final String name, final EntityMappingType treatTargetType) {
        final ModelPart subPart = super.findSubPart(name, treatTargetType);
        if (subPart != null) {
            return subPart;
        }
        if (this.searchModelPart != null && name.equals(this.searchModelPart.getPartName())) {
            return this.searchModelPart;
        }
        if (this.cycleMarkModelPart != null && name.equals(this.cycleMarkModelPart.getPartName())) {
            return this.cycleMarkModelPart;
        }
        if (this.cyclePathModelPart != null && name.equals(this.cyclePathModelPart.getPartName())) {
            return this.cyclePathModelPart;
        }
        return null;
    }
}
