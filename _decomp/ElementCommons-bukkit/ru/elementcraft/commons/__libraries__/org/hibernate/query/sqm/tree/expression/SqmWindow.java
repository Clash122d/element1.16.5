// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Order;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaWindowFrame;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.FrameExclusion;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.FrameKind;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.FrameMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSortSpecification;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmVisitableNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaWindow;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.AbstractSqmNode;

@Incubating
public class SqmWindow extends AbstractSqmNode implements JpaWindow, SqmVisitableNode
{
    private final List<SqmExpression<?>> partitions;
    private final List<SqmSortSpecification> orderList;
    private FrameMode mode;
    private FrameKind startKind;
    private SqmExpression<?> startExpression;
    private FrameKind endKind;
    private SqmExpression<?> endExpression;
    private FrameExclusion exclusion;
    
    public SqmWindow(final NodeBuilder nodeBuilder) {
        this(nodeBuilder, new ArrayList<SqmExpression<?>>(), new ArrayList<SqmSortSpecification>(), FrameMode.RANGE, FrameKind.UNBOUNDED_PRECEDING, null, FrameKind.CURRENT_ROW, null, FrameExclusion.NO_OTHERS);
    }
    
    public SqmWindow(final NodeBuilder nodeBuilder, final List<SqmExpression<?>> partitions, final List<SqmSortSpecification> orderList, final FrameMode mode, final FrameKind startKind, final SqmExpression<?> startExpression, final FrameKind endKind, final SqmExpression<?> endExpression, final FrameExclusion exclusion) {
        super(nodeBuilder);
        this.partitions = partitions;
        this.orderList = orderList;
        this.mode = mode;
        this.startKind = startKind;
        this.startExpression = startExpression;
        this.endKind = endKind;
        this.endExpression = endExpression;
        this.exclusion = exclusion;
    }
    
    public List<SqmExpression<?>> getPartitions() {
        return this.partitions;
    }
    
    public List<SqmSortSpecification> getOrderList() {
        return this.orderList;
    }
    
    public SqmExpression<?> getStartExpression() {
        return this.startExpression;
    }
    
    public SqmExpression<?> getEndExpression() {
        return this.endExpression;
    }
    
    public FrameMode getMode() {
        return this.mode;
    }
    
    public FrameKind getStartKind() {
        return this.startKind;
    }
    
    public FrameKind getEndKind() {
        return this.endKind;
    }
    
    public FrameExclusion getExclusion() {
        return this.exclusion;
    }
    
    @Override
    public JpaWindow frameRows(final JpaWindowFrame startFrame, final JpaWindowFrame endFrame) {
        return this.setFrames(FrameMode.ROWS, startFrame, endFrame);
    }
    
    @Override
    public JpaWindow frameRange(final JpaWindowFrame startFrame, final JpaWindowFrame endFrame) {
        return this.setFrames(FrameMode.RANGE, startFrame, endFrame);
    }
    
    @Override
    public JpaWindow frameGroups(final JpaWindowFrame startFrame, final JpaWindowFrame endFrame) {
        return this.setFrames(FrameMode.GROUPS, startFrame, endFrame);
    }
    
    private SqmWindow setFrames(final FrameMode frameMode, final JpaWindowFrame startFrame, final JpaWindowFrame endFrame) {
        this.mode = frameMode;
        if (startFrame != null) {
            this.startKind = startFrame.getKind();
            this.startExpression = (SqmExpression)startFrame.getExpression();
        }
        if (endFrame != null) {
            this.endKind = endFrame.getKind();
            this.endExpression = (SqmExpression)endFrame.getExpression();
        }
        return this;
    }
    
    @Override
    public JpaWindow frameExclude(final FrameExclusion frameExclusion) {
        this.exclusion = frameExclusion;
        return this;
    }
    
    @Override
    public JpaWindow partitionBy(final Expression<?>... expressions) {
        for (final Expression<?> expression : expressions) {
            this.partitions.add((SqmExpression)expression);
        }
        return this;
    }
    
    @Override
    public JpaWindow orderBy(final Order... orders) {
        for (final Order order : orders) {
            this.orderList.add((SqmSortSpecification)order);
        }
        return this;
    }
    
    @Override
    public SqmWindow copy(final SqmCopyContext context) {
        final SqmWindow existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        final List<SqmExpression<?>> partitionsCopy = new ArrayList<SqmExpression<?>>(this.partitions.size());
        for (final SqmExpression<?> partition : this.partitions) {
            partitionsCopy.add(partition.copy(context));
        }
        final List<SqmSortSpecification> orderListCopy = new ArrayList<SqmSortSpecification>(this.orderList.size());
        for (final SqmSortSpecification sortSpecification : this.orderList) {
            orderListCopy.add(sortSpecification.copy(context));
        }
        return context.registerCopy(this, new SqmWindow(this.nodeBuilder(), partitionsCopy, orderListCopy, this.mode, this.startKind, (this.startExpression == null) ? null : this.startExpression.copy(context), this.endKind, (this.endExpression == null) ? null : this.endExpression.copy(context), this.exclusion));
    }
    
    @Override
    public <X> X accept(final SemanticQueryWalker<X> walker) {
        return walker.visitWindow(this);
    }
    
    @Override
    public void appendHqlString(final StringBuilder sb) {
        boolean needsWhitespace = false;
        if (!this.partitions.isEmpty()) {
            needsWhitespace = true;
            sb.append("partition by ");
            this.partitions.get(0).appendHqlString(sb);
            for (int i = 1; i < this.partitions.size(); ++i) {
                sb.append(',');
                this.partitions.get(i).appendHqlString(sb);
            }
        }
        if (!this.orderList.isEmpty()) {
            if (needsWhitespace) {
                sb.append(' ');
            }
            needsWhitespace = true;
            sb.append("order by ");
            this.orderList.get(0).appendHqlString(sb);
            for (int i = 1; i < this.orderList.size(); ++i) {
                sb.append(',');
                this.orderList.get(i).appendHqlString(sb);
            }
        }
        if (this.mode != FrameMode.RANGE || this.startKind != FrameKind.UNBOUNDED_PRECEDING || this.endKind != FrameKind.CURRENT_ROW || this.exclusion != FrameExclusion.NO_OTHERS) {
            if (needsWhitespace) {
                sb.append(' ');
            }
            switch (this.mode) {
                case GROUPS: {
                    sb.append("groups ");
                    break;
                }
                case RANGE: {
                    sb.append("range ");
                    break;
                }
                case ROWS: {
                    sb.append("rows ");
                    break;
                }
            }
            if (this.endKind == FrameKind.CURRENT_ROW) {
                renderFrameKind(sb, this.startKind, this.startExpression);
            }
            else {
                sb.append("between ");
                renderFrameKind(sb, this.startKind, this.startExpression);
                sb.append(" and ");
                renderFrameKind(sb, this.endKind, this.endExpression);
            }
            switch (this.exclusion) {
                case TIES: {
                    sb.append(" exclude ties");
                    break;
                }
                case CURRENT_ROW: {
                    sb.append(" exclude current row");
                    break;
                }
                case GROUP: {
                    sb.append(" exclude group");
                    break;
                }
            }
        }
    }
    
    private static void renderFrameKind(final StringBuilder sb, final FrameKind kind, final SqmExpression<?> expression) {
        switch (kind) {
            case CURRENT_ROW: {
                sb.append("current row");
                break;
            }
            case UNBOUNDED_PRECEDING: {
                sb.append("unbounded preceding");
                break;
            }
            case UNBOUNDED_FOLLOWING: {
                sb.append("unbounded following");
                break;
            }
            case OFFSET_PRECEDING: {
                expression.appendHqlString(sb);
                sb.append(" preceding");
                break;
            }
            case OFFSET_FOLLOWING: {
                expression.appendHqlString(sb);
                sb.append(" following");
                break;
            }
            default: {
                throw new UnsupportedOperationException("Unsupported frame kind: " + kind);
            }
        }
    }
}
