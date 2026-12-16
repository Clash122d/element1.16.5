// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.HqlLogging;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.Token;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.TokenStream;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.TokenSource;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.CommonTokenStream;
import ru.elementcraft.commons.__libraries__.org.hibernate.grammars.hql.HqlParser;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.CharStream;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.CharStreams;
import ru.elementcraft.commons.__libraries__.org.hibernate.grammars.hql.HqlLexer;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;

public class HqlParseTreeBuilder
{
    private static final Logger LOGGER;
    private static final boolean DEBUG_ENABLED;
    public static final HqlParseTreeBuilder INSTANCE;
    
    public HqlLexer buildHqlLexer(final String hql) {
        return new HqlLexer(CharStreams.fromString(hql));
    }
    
    public HqlParser buildHqlParser(final String hql, final HqlLexer hqlLexer) {
        return new HqlParser(new CommonTokenStream(hqlLexer)) {
            @Override
            protected void logUseOfReservedWordAsIdentifier(final Token token) {
                if (HqlParseTreeBuilder.DEBUG_ENABLED) {
                    HqlParseTreeBuilder.LOGGER.debugf("Encountered use of reserved word as identifier : %s", token.getText());
                }
            }
        };
    }
    
    static {
        LOGGER = HqlLogging.subLogger("reservedWordAsIdentifier");
        DEBUG_ENABLED = HqlParseTreeBuilder.LOGGER.isDebugEnabled();
        INSTANCE = new HqlParseTreeBuilder();
    }
}
