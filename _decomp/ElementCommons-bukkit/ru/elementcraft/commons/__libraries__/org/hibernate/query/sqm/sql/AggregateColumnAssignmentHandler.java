// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.AggregateJdbcType;
import java.util.List;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.update.Assignable;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.AggregateColumnWriteExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.update.Assignment;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ColumnReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ManagedMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import java.util.BitSet;
import java.util.LinkedHashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectablePath;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.aggregate.AggregateSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;

public class AggregateColumnAssignmentHandler
{
    private final TypeConfiguration typeConfiguration;
    private final AggregateSupport aggregateSupport;
    private final HashMap<SelectablePath, EmbeddableMappingType> rootAggregates;
    private final int assignmentCount;
    private final LinkedHashMap<EmbeddableMappingType, BitSet> aggregateAssignmentPositions;
    
    private AggregateColumnAssignmentHandler(final EntityPersister entityDescriptor, final int assignmentCount) {
        final HashMap<SelectablePath, EmbeddableMappingType> rootAggregates = new HashMap<SelectablePath, EmbeddableMappingType>();
        collectRootAggregates(rootAggregates, entityDescriptor);
        this.typeConfiguration = entityDescriptor.getFactory().getTypeConfiguration();
        this.aggregateSupport = entityDescriptor.getFactory().getJdbcServices().getDialect().getAggregateSupport();
        this.rootAggregates = rootAggregates;
        this.assignmentCount = assignmentCount;
        this.aggregateAssignmentPositions = new LinkedHashMap<EmbeddableMappingType, BitSet>();
    }
    
    private static void collectRootAggregates(final HashMap<SelectablePath, EmbeddableMappingType> rootAggregates, final ManagedMappingType mappingType) {
        for (int numberOfAttributeMappings = mappingType.getNumberOfAttributeMappings(), i = 0; i < numberOfAttributeMappings; ++i) {
            final AttributeMapping attributeMapping = mappingType.getAttributeMapping(i);
            final MappingType mappedType = attributeMapping.getMappedType();
            if (mappedType instanceof EmbeddableMappingType) {
                final EmbeddableMappingType embeddableMappingType = (EmbeddableMappingType)mappedType;
                final SelectableMapping aggregateMapping = embeddableMappingType.getAggregateMapping();
                if (aggregateMapping == null) {
                    collectRootAggregates(rootAggregates, embeddableMappingType);
                }
                else {
                    rootAggregates.put(aggregateMapping.getSelectablePath(), embeddableMappingType);
                }
            }
        }
    }
    
    static AggregateColumnAssignmentHandler forEntityDescriptor(final EntityPersister entityDescriptor, final int size) {
        if (entityDescriptor.anyRequiresAggregateColumnWriter()) {
            return new AggregateColumnAssignmentHandler(entityDescriptor, size);
        }
        return null;
    }
    
    public void addAssignment(final int position, final ColumnReference columnReference) {
        final EmbeddableMappingType aggregateType = this.findAggregateToCombine(columnReference.getSelectablePath());
        if (aggregateType == null) {
            return;
        }
        assert aggregateType.requiresAggregateColumnWriter();
        BitSet positions = this.aggregateAssignmentPositions.get(aggregateType);
        if (positions == null) {
            positions = new BitSet(this.assignmentCount);
            this.aggregateAssignmentPositions.put(aggregateType, positions);
        }
        positions.set(position);
    }
    
    public void aggregateAssignments(final ArrayList<Assignment> assignments) {
        final ArrayList<Assignment> aggregateAssignments = new ArrayList<Assignment>(this.aggregateAssignmentPositions.size());
        final BitSet consumedPositions = new BitSet(this.assignmentCount);
        for (final Map.Entry<EmbeddableMappingType, BitSet> entry : this.aggregateAssignmentPositions.entrySet()) {
            final EmbeddableMappingType aggregateType = entry.getKey();
            final BitSet assignmentPositions = entry.getValue();
            final int assignmentsPositionCount = assignmentPositions.cardinality();
            final SelectableMapping aggregateMapping = aggregateType.getAggregateMapping();
            final ColumnReference aggregateColumnReference = new ColumnReference(assignments.get(assignmentPositions.nextSetBit(0)).getAssignable().getColumnReferences().get(0).getQualifier(), aggregateMapping);
            final SelectableMapping[] columnMappings = new SelectableMapping[assignmentsPositionCount];
            final Expression[] valueExpressions = new Expression[assignmentsPositionCount];
            for (int assignmentPosition = assignmentPositions.nextSetBit(0), i = 0; assignmentPosition >= 0; assignmentPosition = assignmentPositions.nextSetBit(assignmentPosition + 1), ++i) {
                final Assignment assignment = assignments.get(assignmentPosition);
                final List<ColumnReference> columnReferences = assignment.getAssignable().getColumnReferences();
                assert columnReferences.size() == 1;
                columnMappings[i] = this.findSelectable(aggregateType, columnReferences.get(0));
                valueExpressions[i] = assignment.getAssignedValue();
                consumedPositions.set(assignmentPosition);
            }
            final AggregateSupport.WriteExpressionRenderer writeExpression = this.aggregateSupport.aggregateCustomWriteExpressionRenderer(aggregateMapping, columnMappings, this.typeConfiguration);
            aggregateAssignments.add(new Assignment(aggregateColumnReference, new AggregateColumnWriteExpression(aggregateColumnReference, writeExpression, columnMappings, valueExpressions)));
        }
        if (aggregateAssignments.isEmpty()) {
            return;
        }
        int endIndex = this.assignmentCount - 1;
        int aggregateAssignmentIndex = aggregateAssignments.size() - 1;
        int aggregateEndIndex = consumedPositions.previousSetBit(endIndex);
        do {
            final int assignmentEndIndex = consumedPositions.previousClearBit(aggregateEndIndex);
            final int aggregateStartIndex = assignmentEndIndex + 1;
            int j;
            int regularAssignments;
            for (regularAssignments = (j = endIndex - aggregateEndIndex); j != 0; --j) {
                assignments.set(aggregateStartIndex + j, assignments.remove(aggregateEndIndex + j));
            }
            for (int newEnd = aggregateStartIndex + regularAssignments + 1, k = aggregateEndIndex - regularAssignments; k >= newEnd; --k) {
                assignments.remove(k);
            }
            assignments.set(aggregateStartIndex, aggregateAssignments.get(aggregateAssignmentIndex));
            endIndex = assignmentEndIndex;
            aggregateEndIndex = consumedPositions.previousSetBit(endIndex);
            --aggregateAssignmentIndex;
        } while (aggregateEndIndex != -1);
        assert aggregateAssignmentIndex == -1;
    }
    
    private SelectableMapping findSelectable(EmbeddableMappingType aggregateType, final ColumnReference columnReference) {
        final SelectablePath aggregateSelectablePath = aggregateType.getAggregateMapping().getSelectablePath();
        final SelectablePath[] relativeSelectablePaths = columnReference.getSelectablePath().relativize(aggregateSelectablePath);
        final int end = relativeSelectablePaths.length - 1;
        for (int i = 0; i < end; ++i) {
            final SelectableMapping selectable = aggregateType.getJdbcValueSelectable(aggregateType.getSelectableIndex(relativeSelectablePaths[i].getSelectableName()));
            aggregateType = ((AggregateJdbcType)selectable.getJdbcMapping().getJdbcType()).getEmbeddableMappingType();
        }
        return aggregateType.getJdbcValueSelectable(aggregateType.getSelectableIndex(relativeSelectablePaths[end].getSelectableName()));
    }
    
    private EmbeddableMappingType findAggregateToCombine(final SelectablePath selectablePath) {
        final SelectablePath[] parts = selectablePath.getParts();
        for (int i = parts.length - 2; i >= 0; --i) {
            final EmbeddableMappingType embeddableMappingType = this.rootAggregates.get(parts[i]);
            if (embeddableMappingType != null && embeddableMappingType.requiresAggregateColumnWriter()) {
                return embeddableMappingType;
            }
        }
        return null;
    }
}
