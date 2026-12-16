// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.schema;

import ru.elementcraft.commons.__libraries__.h2.value.DataType;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import java.sql.SQLException;
import java.sql.Connection;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.api.AggregateFunction;
import ru.elementcraft.commons.__libraries__.h2.util.JdbcUtils;
import ru.elementcraft.commons.__libraries__.h2.api.Aggregate;

public final class UserAggregate extends UserDefinedFunction
{
    private Class<?> javaClass;
    
    public UserAggregate(final Schema schema, final int n, final String s, final String className, final boolean b) {
        super(schema, n, s, 3);
        this.className = className;
        if (!b) {
            this.getInstance();
        }
    }
    
    public Aggregate getInstance() {
        if (this.javaClass == null) {
            this.javaClass = JdbcUtils.loadUserClass(this.className);
        }
        try {
            final Object instance = this.javaClass.getDeclaredConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]);
            Aggregate aggregate;
            if (instance instanceof Aggregate) {
                aggregate = (Aggregate)instance;
            }
            else {
                aggregate = new AggregateWrapper((AggregateFunction)instance);
            }
            return aggregate;
        }
        catch (final Exception ex) {
            throw DbException.convert(ex);
        }
    }
    
    @Override
    public String getDropSQL() {
        return this.getSQL(new StringBuilder("DROP AGGREGATE IF EXISTS "), 0).toString();
    }
    
    @Override
    public String getCreateSQL() {
        final StringBuilder sb = new StringBuilder("CREATE FORCE AGGREGATE ");
        this.getSQL(sb, 0).append(" FOR ");
        return StringUtils.quoteStringSQL(sb, this.className).toString();
    }
    
    @Override
    public int getType() {
        return 14;
    }
    
    @Override
    public synchronized void removeChildrenAndResources(final SessionLocal sessionLocal) {
        this.database.removeMeta(sessionLocal, this.getId());
        this.className = null;
        this.javaClass = null;
        this.invalidate();
    }
    
    private static class AggregateWrapper implements Aggregate
    {
        private final AggregateFunction aggregateFunction;
        
        AggregateWrapper(final AggregateFunction aggregateFunction) {
            this.aggregateFunction = aggregateFunction;
        }
        
        @Override
        public void init(final Connection connection) throws SQLException {
            this.aggregateFunction.init(connection);
        }
        
        @Override
        public int getInternalType(final int[] array) throws SQLException {
            final int[] array2 = new int[array.length];
            for (int i = 0; i < array.length; ++i) {
                array2[i] = DataType.convertTypeToSQLType(TypeInfo.getTypeInfo(array[i]));
            }
            return DataType.convertSQLTypeToValueType(this.aggregateFunction.getType(array2));
        }
        
        @Override
        public void add(final Object o) throws SQLException {
            this.aggregateFunction.add(o);
        }
        
        @Override
        public Object getResult() throws SQLException {
            return this.aggregateFunction.getResult();
        }
    }
}
