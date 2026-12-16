// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.misc;

import ru.elementcraft.commons.__libraries__.com.j256.ormlite.logger.LoggerFactory;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.CompiledStatement;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.logger.Logger;
import java.lang.reflect.InvocationHandler;

public class WrappedStatement implements InvocationHandler
{
    private static final Logger logger;
    private final CompiledStatement statement;
    private final CompiledStatement statementProxy;
    private boolean closeCalled;
    
    public WrappedStatement(final CompiledStatement statement) {
        this.statement = statement;
        this.statementProxy = (CompiledStatement)Proxy.newProxyInstance(this.getClass().getClassLoader(), new Class[] { CompiledStatement.class }, this);
    }
    
    public CompiledStatement getStatementProxy() {
        return this.statementProxy;
    }
    
    @Override
    public Object invoke(final Object proxy, final Method method, final Object[] args) throws Throwable {
        WrappedStatement.logger.trace("{}: running method on statement: {}", this, method.getName());
        try {
            final Object result = method.invoke(this.statement, args);
            if (method.getName().equals("close")) {
                this.closeCalled = true;
            }
            return result;
        }
        catch (final InvocationTargetException e) {
            throw e.getTargetException();
        }
    }
    
    public boolean isClosed() {
        if (this.closeCalled) {
            return true;
        }
        WrappedStatement.logger.error("{}: CompiledStatement was not closed: {}", this, this.statement);
        return false;
    }
    
    static {
        logger = LoggerFactory.getLogger(WrappedStatement.class);
    }
}
