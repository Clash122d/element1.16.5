// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.id.insert;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.TableMutation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.ColumnValueParameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal.TableInsertStandard;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.ColumnValueBinding;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.TableInsert;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityRowIdMapping;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.values.internal.GeneratedValuesHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.NullnessUtil;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.TableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.MutatingTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.PostInsertIdentityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ColumnReference;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.builder.AbstractTableInsertBuilder;

public class TableInsertReturningBuilder extends AbstractTableInsertBuilder
{
    private final List<ColumnReference> generatedColumns;
    
    @Deprecated(forRemoval = true, since = "6.5")
    public TableInsertReturningBuilder(final PostInsertIdentityPersister mutationTarget, final SessionFactoryImplementor sessionFactory) {
        this(mutationTarget, new MutatingTableReference(mutationTarget.getIdentifierTableMapping()), new ArrayList<ColumnReference>(), sessionFactory);
        final List<? extends ModelPart> insertGeneratedProperties = this.getMutationTarget().getInsertGeneratedProperties();
        for (final ModelPart prop : insertGeneratedProperties) {
            this.generatedColumns.add(new ColumnReference(this.getMutatingTable(), GeneratedValuesHelper.getActualGeneratedModelPart(NullnessUtil.castNonNull(prop.asBasicValuedModelPart()))));
        }
        final EntityRowIdMapping rowIdMapping = this.getMutationTarget().getRowIdMapping();
        if (rowIdMapping != null && this.getJdbcServices().getDialect().supportsInsertReturningRowId()) {
            this.generatedColumns.add(new ColumnReference(this.getMutatingTable(), rowIdMapping));
        }
    }
    
    public TableInsertReturningBuilder(final EntityPersister mutationTarget, final MutatingTableReference tableReference, final List<ColumnReference> generatedColumns, final SessionFactoryImplementor sessionFactory) {
        super(mutationTarget, tableReference, sessionFactory);
        this.generatedColumns = generatedColumns;
    }
    
    @Override
    protected EntityPersister getMutationTarget() {
        return (EntityPersister)super.getMutationTarget();
    }
    
    @Override
    public TableInsert buildMutation() {
        return new TableInsertStandard(this.getMutatingTable(), this.getMutationTarget(), this.combine(this.getValueBindingList(), this.getKeyBindingList(), this.getLobValueBindingList()), this.generatedColumns, this.getParameters());
    }
}
