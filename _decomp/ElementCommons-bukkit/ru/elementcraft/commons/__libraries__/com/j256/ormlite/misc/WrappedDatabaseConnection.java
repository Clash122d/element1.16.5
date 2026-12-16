// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.misc;

import ru.elementcraft.commons.__libraries__.com.j256.ormlite.logger.LoggerFactory;
import java.util.Iterator;
import java.lang.reflect.InvocationTargetException;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.CompiledStatement;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.DatabaseConnection;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.logger.Logger;
import java.lang.reflect.InvocationHandler;

public class WrappedDatabaseConnection implements InvocationHandler
{
    private static final Logger logger;
    protected final DatabaseConnection connection;
    protected final DatabaseConnection connectionProxy;
    protected final List<WrappedStatement> wrappedStatements;
    
    public WrappedDatabaseConnection(final DatabaseConnection connection) {
        this.wrappedStatements = new ArrayList<WrappedStatement>();
        this.connection = connection;
        this.connectionProxy = (DatabaseConnection)Proxy.newProxyInstance(this.getClass().getClassLoader(), new Class[] { DatabaseConnection.class }, this);
    }
    
    public DatabaseConnection getDatabaseConnection() {
        return this.connection;
    }
    
    public DatabaseConnection getDatabaseConnectionProxy() {
        return this.connectionProxy;
    }
    
    @Override
    public Object invoke(final Object proxy, final Method method, final Object[] args) throws Throwable {
        WrappedDatabaseConnection.logger.trace("{}: running method on connection: {}", this, method.getName());
        try {
            Object result = method.invoke(this.connection, args);
            if (method.getName().equals("compileStatement") && result instanceof CompiledStatement) {
                final WrappedStatement wrappedStatement = new WrappedStatement((CompiledStatement)result);
                this.wrappedStatements.add(wrappedStatement);
                WrappedDatabaseConnection.logger.trace("{}: connection is wrapping statement: {}", this, result);
                result = wrappedStatement.getStatementProxy();
            }
            return result;
        }
        catch (final InvocationTargetException e) {
            throw e.getTargetException();
        }
    }
    
    public boolean isAllStatementsClosed() {
        for (final WrappedStatement wrappedStatement : this.wrappedStatements) {
            if (!wrappedStatement.isClosed()) {
                return false;
            }
        }
        return true;
    }
    
    public void close() {
        this.wrappedStatements.clear();
    }
    
    static {
        logger = LoggerFactory.getLogger(WrappedDatabaseConnection.class);
    }
}
