// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroupJoin;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReferenceJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.QueryPartTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.FunctionTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.ValuesTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.NamedTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.FromClause;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QuerySpec;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QueryGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QueryPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.insert.InsertStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.insert.InsertSelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.update.UpdateStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.delete.DeleteStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstTreeLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.Statement;

public class SqlTreePrinter
{
    private final StringBuffer buffer;
    private int depth;
    
    public static void logSqlAst(final Statement sqlAstStatement) {
        if (!SqlAstTreeLogger.INSTANCE.isDebugEnabled()) {
            return;
        }
        final SqlTreePrinter printer = new SqlTreePrinter();
        printer.visitStatement(sqlAstStatement);
        SqlAstTreeLogger.INSTANCE.debugf("SQL AST Tree:%n%s", printer.buffer);
    }
    
    private SqlTreePrinter() {
        this.buffer = new StringBuffer();
        this.depth = 2;
    }
    
    private void visitStatement(final Statement sqlAstStatement) {
        if (sqlAstStatement instanceof SelectStatement) {
            final SelectStatement selectStatement = (SelectStatement)sqlAstStatement;
            this.logNode("SelectStatement", () -> this.visitQueryPart(selectStatement.getQueryPart()));
        }
        else if (sqlAstStatement instanceof DeleteStatement) {
            final DeleteStatement deleteStatement = (DeleteStatement)sqlAstStatement;
            this.logNode("DeleteStatement", () -> this.logWithIndentation("target : " + deleteStatement.getTargetTable().getTableExpression()));
        }
        else if (sqlAstStatement instanceof UpdateStatement) {
            final UpdateStatement updateStatement = (UpdateStatement)sqlAstStatement;
            this.logNode("UpdateStatement", () -> this.logWithIndentation("target : " + updateStatement.getTargetTable().getTableExpression()));
        }
        else {
            if (!(sqlAstStatement instanceof InsertSelectStatement)) {
                throw new UnsupportedOperationException("Printing for this type of SQL AST not supported : " + sqlAstStatement);
            }
            final InsertStatement insertStatement = (InsertStatement)sqlAstStatement;
            this.logNode("InsertStatement", () -> this.logWithIndentation("target : " + insertStatement.getTargetTable().getTableExpression()));
        }
    }
    
    private void visitQueryPart(final QueryPart queryPart) {
        if (queryPart instanceof QueryGroup) {
            this.visitQueryGroup((QueryGroup)queryPart);
        }
        else {
            this.visitQuerySpec((QuerySpec)queryPart);
        }
    }
    
    private void visitQueryGroup(final QueryGroup queryGroup) {
        this.logNode("QueryGroup: " + queryGroup.getSetOperator(), () -> {
            queryGroup.getQueryParts().iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final QueryPart queryPart = iterator.next();
                this.visitQueryPart(queryPart);
            }
        });
    }
    
    private void visitQuerySpec(final QuerySpec querySpec) {
        this.visitFromClause(querySpec.getFromClause());
    }
    
    private void visitFromClause(final FromClause fromClause) {
        this.logNode("FromClause", () -> fromClause.visitRoots(this::visitTableGroup));
    }
    
    private void visitTableGroup(final TableGroup tableGroup) {
        this.logNode(this.toDisplayText(tableGroup), () -> this.logTableGroupDetails(tableGroup));
    }
    
    private String toDisplayText(final TableGroup tableGroup) {
        return tableGroup.getClass().getSimpleName() + " (" + tableGroup.getGroupAlias() + " : " + tableGroup.getNavigablePath();
    }
    
    private void logTableGroupDetails(final TableGroup tableGroup) {
        if (!tableGroup.isInitialized()) {
            return;
        }
        if (tableGroup.getPrimaryTableReference() instanceof NamedTableReference) {
            this.logWithIndentation("primaryTableReference : %s as %s", tableGroup.getPrimaryTableReference().getTableId(), tableGroup.getPrimaryTableReference().getIdentificationVariable());
        }
        else if (tableGroup.getPrimaryTableReference() instanceof ValuesTableReference) {
            this.logWithIndentation("primaryTableReference : values (..) as %s", tableGroup.getPrimaryTableReference().getIdentificationVariable());
        }
        else if (tableGroup.getPrimaryTableReference() instanceof FunctionTableReference) {
            this.logWithIndentation("primaryTableReference : %s(...) as %s", ((FunctionTableReference)tableGroup.getPrimaryTableReference()).getFunctionExpression().getFunctionName(), tableGroup.getPrimaryTableReference().getIdentificationVariable());
        }
        else {
            this.logNode("PrimaryTableReference as " + tableGroup.getPrimaryTableReference().getIdentificationVariable(), () -> {
                final Statement statement = ((QueryPartTableReference)tableGroup.getPrimaryTableReference()).getStatement();
                this.visitStatement(statement);
                return;
            });
        }
        final List<TableReferenceJoin> tableReferenceJoins = tableGroup.getTableReferenceJoins();
        if (!tableReferenceJoins.isEmpty()) {
            this.logNode("TableReferenceJoins", () -> {
                tableReferenceJoins.iterator();
                final Iterator iterator;
                while (iterator.hasNext()) {
                    final TableReferenceJoin join = iterator.next();
                    this.logWithIndentation("%s join %s as %s", join.getJoinType().getText(), join.getJoinedTableReference().getTableExpression(), join.getJoinedTableReference().getIdentificationVariable());
                }
                return;
            });
        }
        final List<TableGroupJoin> nestedTableGroupJoins = tableGroup.getNestedTableGroupJoins();
        if (!nestedTableGroupJoins.isEmpty()) {
            this.logNode("NestedTableGroupJoins", () -> tableGroup.visitNestedTableGroupJoins(this::visitTableGroupJoin));
        }
        final List<TableGroupJoin> tableGroupJoins = tableGroup.getTableGroupJoins();
        if (!tableGroupJoins.isEmpty()) {
            this.logNode("TableGroupJoins", () -> tableGroup.visitTableGroupJoins(this::visitTableGroupJoin));
        }
    }
    
    private void visitTableGroupJoin(final TableGroupJoin tableGroupJoin) {
        this.logNode(tableGroupJoin.getJoinType().getText() + " join " + this.toDisplayText(tableGroupJoin.getJoinedGroup()), () -> this.logTableGroupDetails(tableGroupJoin.getJoinedGroup()));
    }
    
    private void logNode(final String text) {
        this.logWithIndentation("%s", text);
    }
    
    private void logNode(final String text, final Runnable subTreeHandler) {
        this.logNode(text, subTreeHandler, false);
    }
    
    private void logNode(final String text, final Runnable subTreeHandler, final boolean indentContinuation) {
        this.logWithIndentation("%s {", text);
        ++this.depth;
        try {
            if (indentContinuation) {
                ++this.depth;
            }
            subTreeHandler.run();
        }
        catch (final Exception e) {
            SqlAstTreeLogger.INSTANCE.debugf(e, "Error processing node {%s}", text);
        }
        finally {
            if (indentContinuation) {
                --this.depth;
            }
        }
        --this.depth;
        this.logWithIndentation("}", text);
    }
    
    private void logWithIndentation(final Object line) {
        this.pad(this.depth);
        this.buffer.append(line).append(System.lineSeparator());
    }
    
    private void logWithIndentation(final String pattern, final Object arg1) {
        this.logWithIndentation(String.format(pattern, arg1));
    }
    
    private void logWithIndentation(final String pattern, final Object arg1, final Object arg2) {
        this.logWithIndentation(String.format(pattern, arg1, arg2));
    }
    
    private void logWithIndentation(final String pattern, final Object arg1, final Object arg2, final Object arg3) {
        this.logWithIndentation(String.format(pattern, arg1, arg2, arg3));
    }
    
    private void pad(final int depth) {
        for (int i = 0; i < depth; ++i) {
            this.buffer.append("  ");
        }
    }
}
