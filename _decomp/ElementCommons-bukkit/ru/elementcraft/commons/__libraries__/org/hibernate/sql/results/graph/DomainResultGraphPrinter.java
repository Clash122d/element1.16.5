// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph;

import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.log.SubSystemLogging;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.StandardStack;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.Stack;

public class DomainResultGraphPrinter
{
    private final StringBuilder buffer;
    private final Stack<FetchParent> fetchParentStack;
    
    public static void logDomainResultGraph(final List<DomainResult<?>> domainResults) {
        logDomainResultGraph("DomainResult Graph", domainResults);
    }
    
    public static void logDomainResultGraph(final String header, final List<DomainResult<?>> domainResults) {
        if (!Logging.AST_LOGGER.isDebugEnabled()) {
            return;
        }
        final DomainResultGraphPrinter graphPrinter = new DomainResultGraphPrinter(header);
        graphPrinter.visitDomainResults(domainResults);
    }
    
    private DomainResultGraphPrinter(final String header) {
        this.fetchParentStack = new StandardStack<FetchParent>(FetchParent.class);
        this.buffer = new StringBuilder(header + ":" + System.lineSeparator());
    }
    
    private void visitDomainResults(final List<DomainResult<?>> domainResults) {
        for (int i = 0; i < domainResults.size(); ++i) {
            final DomainResult<?> domainResult = domainResults.get(i);
            assert this.fetchParentStack.isEmpty();
            final boolean lastInBranch = i + 1 == domainResults.size();
            this.visitGraphNode(domainResult, lastInBranch);
        }
        Logging.AST_LOGGER.debug(this.buffer.toString());
        if (Logging.AST_LOGGER.isTraceEnabled()) {
            Logging.AST_LOGGER.tracef(new Exception(), "Stack trace calling DomainResultGraphPrinter", new Object[0]);
        }
    }
    
    private void visitGraphNode(final DomainResultGraphNode node, final boolean lastInBranch) {
        this.visitGraphNode(node, lastInBranch, node.getClass().getSimpleName());
    }
    
    private void visitGraphNode(final DomainResultGraphNode node, final boolean lastInBranch, final String nodeText) {
        this.indentLine();
        if (lastInBranch) {
            this.buffer.append(" \\-");
        }
        else {
            this.buffer.append(" +-");
        }
        this.buffer.append(nodeText);
        if (node.getNavigablePath() != null) {
            this.buffer.append(" [").append(node.getNavigablePath().getFullPath()).append("]");
        }
        this.buffer.append('\n');
        if (node instanceof FetchParent) {
            this.visitFetches((FetchParent)node);
        }
    }
    
    private void visitKeyGraphNode(final DomainResultGraphNode node, final boolean lastInBranch) {
        this.visitGraphNode(node, lastInBranch, "(key) " + node.getClass().getSimpleName());
    }
    
    private void visitFetches(final FetchParent fetchParent) {
        this.fetchParentStack.push(fetchParent);
        try {
            final Iterator<Fetch> iterator = fetchParent.getFetches().iterator();
            while (iterator.hasNext()) {
                final Fetch fetch = iterator.next();
                final boolean lastInBranch = !iterator.hasNext();
                this.visitGraphNode(fetch, lastInBranch);
            }
        }
        finally {
            this.fetchParentStack.pop();
        }
    }
    
    private void indentLine() {
        this.fetchParentStack.visitRootFirst(fetchParent -> {
            final boolean hasSubFetches = !fetchParent.getFetches().isEmpty();
            if (hasSubFetches) {
                this.buffer.append(" | ");
            }
            else {
                this.buffer.append("   ");
            }
        });
    }
    
    @SubSystemLogging(name = "ru.elementcraft.commons.__libraries__.org.hibernate.orm.results.graph.AST", description = "Logging of `DomainResult` graphs")
    interface Logging
    {
        public static final String LOGGER_NAME = "ru.elementcraft.commons.__libraries__.org.hibernate.orm.results.graph.AST";
        public static final Logger AST_LOGGER = Logger.getLogger("ru.elementcraft.commons.__libraries__.org.hibernate.orm.results.graph.AST");
    }
}
