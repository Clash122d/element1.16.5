// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.Clause;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Star;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Distinct;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SortSpecification;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import java.util.List;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstNodeRenderingMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;

public class PatternRenderer
{
    private static final CoreMessageLogger LOG;
    private final String[] chunks;
    private final int[] paramIndexes;
    private final int varargParam;
    private final int maxParamIndex;
    private final SqlAstNodeRenderingMode[] argumentRenderingModes;
    
    public PatternRenderer(final String pattern) {
        this(pattern, SqlAstNodeRenderingMode.DEFAULT);
    }
    
    public PatternRenderer(final String pattern, final SqlAstNodeRenderingMode argumentRenderingMode) {
        this(pattern, new SqlAstNodeRenderingMode[] { argumentRenderingMode });
    }
    
    public PatternRenderer(final String pattern, final SqlAstNodeRenderingMode[] argumentRenderingModes) {
        final List<String> chunkList = new ArrayList<String>();
        final List<Integer> paramList = new ArrayList<Integer>();
        final StringBuilder chunk = new StringBuilder(10);
        final StringBuilder index = new StringBuilder(2);
        int vararg = -1;
        int max = 0;
        for (int i = 0, len = pattern.length(); i < len; ++i) {
            char c = pattern.charAt(i);
            if (c == '?') {
                chunkList.add(chunk.toString());
                chunk.setLength();
                while (++i < pattern.length()) {
                    c = pattern.charAt(i);
                    if (Character.isDigit(c)) {
                        index.append(c);
                    }
                    else if (c == '.') {
                        index.append(c);
                    }
                    else {
                        if (c == '?') {
                            --i;
                            break;
                        }
                        chunk.append(c);
                        break;
                    }
                }
                if (index.toString().endsWith("...")) {
                    vararg = paramList.size();
                }
                else {
                    final int paramNumber = Integer.parseInt(index.toString());
                    paramList.add(paramNumber);
                    index.setLength();
                    if (paramNumber > max) {
                        max = paramNumber;
                    }
                }
            }
            else {
                chunk.append(c);
            }
        }
        if (chunk.length() > 0) {
            chunkList.add(chunk.toString());
        }
        this.varargParam = vararg;
        this.maxParamIndex = max;
        this.chunks = chunkList.toArray(new String[chunkList.size()]);
        final int[] paramIndexes = new int[paramList.size()];
        for (int i = 0; i < paramIndexes.length; ++i) {
            paramIndexes[i] = paramList.get(i);
        }
        this.paramIndexes = paramIndexes;
        this.argumentRenderingModes = argumentRenderingModes;
    }
    
    public boolean hasVarargs() {
        return this.varargParam >= 0;
    }
    
    public int getParamCount() {
        return this.maxParamIndex;
    }
    
    public void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> args, final SqlAstTranslator<?> translator) {
        this.render(sqlAppender, args, null, Collections.emptyList(), translator);
    }
    
    public void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> args, final Predicate filter, final SqlAstTranslator<?> translator) {
        this.render(sqlAppender, args, filter, Collections.emptyList(), null, null, translator);
    }
    
    public void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> args, final Predicate filter, final List<SortSpecification> withinGroup, final SqlAstTranslator<?> translator) {
        this.render(sqlAppender, args, filter, withinGroup, null, null, translator);
    }
    
    public void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> args, final Predicate filter, final Boolean respectNulls, final Boolean fromFirst, final SqlAstTranslator<?> translator) {
        this.render(sqlAppender, args, filter, Collections.emptyList(), respectNulls, fromFirst, translator);
    }
    
    private void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> args, final Predicate filter, final List<SortSpecification> withinGroup, final Boolean respectNulls, final Boolean fromFirst, final SqlAstTranslator<?> translator) {
        final int numberOfArguments = args.size();
        final boolean caseWrapper = filter != null && !translator.supportsFilterClause();
        if (numberOfArguments < this.maxParamIndex) {
            PatternRenderer.LOG.missingArguments(this.maxParamIndex, numberOfArguments);
        }
        for (int i = 0; i < this.chunks.length; ++i) {
            if (i == this.varargParam) {
                final SqlAstNodeRenderingMode argumentRenderingMode = this.getArgumentRenderingMode(this.varargParam - 1);
                for (int j = i; j < numberOfArguments; ++j) {
                    final SqlAstNode arg = (SqlAstNode)args.get(j);
                    if (arg != null) {
                        sqlAppender.appendSql(this.chunks[i]);
                        if (caseWrapper && !(arg instanceof Distinct) && !(arg instanceof Star)) {
                            translator.getCurrentClauseStack().push(Clause.WHERE);
                            sqlAppender.appendSql("case when ");
                            filter.accept(translator);
                            translator.getCurrentClauseStack().pop();
                            sqlAppender.appendSql(" then ");
                            translator.render(arg, argumentRenderingMode);
                            sqlAppender.appendSql(" else null end");
                        }
                        else {
                            translator.render(arg, argumentRenderingMode);
                        }
                    }
                }
            }
            else if (i < this.paramIndexes.length) {
                final int index = this.paramIndexes[i] - 1;
                final SqlAstNode arg2 = (index < numberOfArguments) ? ((SqlAstNode)args.get(index)) : null;
                if (arg2 != null || i == 0) {
                    sqlAppender.appendSql(this.chunks[i]);
                }
                if (arg2 != null) {
                    if (caseWrapper && !(arg2 instanceof Distinct) && !(arg2 instanceof Star)) {
                        translator.getCurrentClauseStack().push(Clause.WHERE);
                        sqlAppender.appendSql("case when ");
                        filter.accept(translator);
                        translator.getCurrentClauseStack().pop();
                        sqlAppender.appendSql(" then ");
                        translator.render(arg2, this.getArgumentRenderingMode(index));
                        sqlAppender.appendSql(" else null end");
                    }
                    else {
                        translator.render(arg2, this.getArgumentRenderingMode(index));
                    }
                }
            }
            else {
                sqlAppender.appendSql(this.chunks[i]);
            }
        }
        if (withinGroup != null && !withinGroup.isEmpty()) {
            translator.getCurrentClauseStack().push(Clause.WITHIN_GROUP);
            sqlAppender.appendSql(" within group (order by");
            translator.render(withinGroup.get(0), this.getArgumentRenderingMode(0));
            for (int i = 1; i < withinGroup.size(); ++i) {
                sqlAppender.appendSql(',');
                translator.render(withinGroup.get(0), this.getArgumentRenderingMode(0));
            }
            sqlAppender.appendSql(')');
            translator.getCurrentClauseStack().pop();
        }
        if (fromFirst != null) {
            if (fromFirst) {
                sqlAppender.appendSql(" from first");
            }
            else {
                sqlAppender.appendSql(" from last");
            }
        }
        if (respectNulls != null) {
            if (respectNulls) {
                sqlAppender.appendSql(" respect nulls");
            }
            else {
                sqlAppender.appendSql(" ignore nulls");
            }
        }
        if (filter != null && !caseWrapper) {
            translator.getCurrentClauseStack().push(Clause.WHERE);
            sqlAppender.appendSql(" filter (where ");
            filter.accept(translator);
            sqlAppender.appendSql(')');
            translator.getCurrentClauseStack().pop();
        }
    }
    
    private SqlAstNodeRenderingMode getArgumentRenderingMode(final int index) {
        if (index < this.argumentRenderingModes.length) {
            return this.argumentRenderingModes[index];
        }
        return this.argumentRenderingModes[this.argumentRenderingModes.length - 1];
    }
    
    static {
        LOG = CoreLogging.messageLogger(PatternRenderer.class);
    }
}
