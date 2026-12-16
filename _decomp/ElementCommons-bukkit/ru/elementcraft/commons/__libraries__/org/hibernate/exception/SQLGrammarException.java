// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.exception;

import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.JDBCException;

public class SQLGrammarException extends JDBCException
{
    public SQLGrammarException(final String message, final SQLException root) {
        super(message, root);
    }
    
    public SQLGrammarException(final String message, final SQLException root, final String sql) {
        super(message, root, sql);
    }
}
