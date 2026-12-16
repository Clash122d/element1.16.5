// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.JDBCException;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.sql.NClob;
import java.sql.Clob;
import java.sql.Blob;
import java.util.ArrayList;
import java.sql.Statement;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.spi.JdbcObserver;
import java.sql.ResultSet;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.ResourceRegistry;

public final class ResourceRegistryStandardImpl implements ResourceRegistry
{
    private static final CoreMessageLogger log;
    private static final Object PRESENT;
    private static final HashMap<ResultSet, Object> EMPTY;
    private final JdbcObserver jdbcObserver;
    private final HashMap<Statement, HashMap<ResultSet, Object>> xref;
    private HashMap<ResultSet, Object> unassociatedResultSets;
    private ArrayList<Blob> blobs;
    private ArrayList<Clob> clobs;
    private ArrayList<NClob> nclobs;
    private Statement lastQuery;
    
    public ResourceRegistryStandardImpl() {
        this(null);
    }
    
    public ResourceRegistryStandardImpl(final JdbcObserver jdbcObserver) {
        this.xref = new HashMap<Statement, HashMap<ResultSet, Object>>();
        this.jdbcObserver = jdbcObserver;
    }
    
    @Override
    public boolean hasRegisteredResources() {
        return this.hasRegistered(this.xref) || this.hasRegistered(this.unassociatedResultSets) || this.hasRegistered(this.blobs) || this.hasRegistered(this.clobs) || this.hasRegistered(this.nclobs);
    }
    
    @Override
    public void register(final Statement statement, final boolean cancelable) {
        ResourceRegistryStandardImpl.log.tracef("Registering statement [%s]", statement);
        final HashMap<ResultSet, Object> previousValue = this.xref.putIfAbsent(statement, ResourceRegistryStandardImpl.EMPTY);
        if (previousValue != null) {
            throw new HibernateException("JDBC Statement already registered");
        }
        if (cancelable) {
            this.lastQuery = statement;
        }
    }
    
    @Override
    public void release(final Statement statement) {
        ResourceRegistryStandardImpl.log.tracev("Releasing statement [{0}]", statement);
        final HashMap<ResultSet, Object> resultSets = this.xref.remove(statement);
        if (resultSets != null) {
            closeAll(resultSets);
        }
        else {
            ResourceRegistryStandardImpl.log.unregisteredStatement();
        }
        close(statement);
        if (this.lastQuery == statement) {
            this.lastQuery = null;
        }
    }
    
    @Override
    public void release(final ResultSet resultSet, Statement statement) {
        ResourceRegistryStandardImpl.log.tracef("Releasing result set [%s]", resultSet);
        if (statement == null) {
            try {
                statement = resultSet.getStatement();
            }
            catch (final SQLException e) {
                throw this.convert(e, "unable to access Statement from ResultSet");
            }
        }
        if (statement != null) {
            final HashMap<ResultSet, Object> resultSets = this.xref.get(statement);
            if (resultSets == null) {
                ResourceRegistryStandardImpl.log.unregisteredStatement();
            }
            else {
                resultSets.remove(resultSet);
                if (resultSets.isEmpty()) {
                    try {
                        if (statement.isClosed()) {
                            this.xref.remove(statement);
                        }
                    }
                    catch (final SQLException e2) {
                        ResourceRegistryStandardImpl.log.debugf("Unable to release JDBC statement [%s]", e2.getMessage());
                    }
                }
            }
        }
        else {
            final Object removed = (this.unassociatedResultSets == null) ? null : this.unassociatedResultSets.remove(resultSet);
            if (removed == null) {
                ResourceRegistryStandardImpl.log.unregisteredResultSetWithoutStatement();
            }
        }
        close(resultSet);
    }
    
    private static void closeAll(final HashMap<ResultSet, Object> resultSets) {
        if (resultSets == null) {
            return;
        }
        resultSets.forEach((resultSet, o) -> close(resultSet));
        resultSets.clear();
    }
    
    private static void releaseXref(final Statement s, final HashMap<ResultSet, Object> r) {
        closeAll(r);
        close(s);
    }
    
    private static void close(final ResultSet resultSet) {
        ResourceRegistryStandardImpl.log.tracef("Closing result set [%s]", resultSet);
        try (resultSet) {}
        catch (final SQLException e) {
            ResourceRegistryStandardImpl.log.debugf("Unable to release JDBC result set [%s]", e.getMessage());
        }
        catch (final Exception e2) {
            ResourceRegistryStandardImpl.log.debugf("Unable to release JDBC result set [%s]", e2.getMessage());
        }
    }
    
    public static void close(final Statement statement) {
        ResourceRegistryStandardImpl.log.tracef("Closing prepared statement [%s]", statement);
        try {
            try {
                if (statement.getMaxRows() != 0) {
                    statement.setMaxRows(0);
                }
                if (statement.getQueryTimeout() != 0) {
                    statement.setQueryTimeout(0);
                }
            }
            catch (final SQLException sqle) {
                if (ResourceRegistryStandardImpl.log.isDebugEnabled()) {
                    ResourceRegistryStandardImpl.log.debugf("Exception clearing maxRows/queryTimeout [%s]", sqle.getMessage());
                }
                return;
            }
            statement.close();
        }
        catch (final SQLException e) {
            ResourceRegistryStandardImpl.log.debugf("Unable to release JDBC statement [%s]", e.getMessage());
        }
        catch (final Exception e2) {
            ResourceRegistryStandardImpl.log.debugf("Unable to release JDBC statement [%s]", e2.getMessage());
        }
    }
    
    @Override
    public void register(final ResultSet resultSet, Statement statement) {
        ResourceRegistryStandardImpl.log.tracef("Registering result set [%s]", resultSet);
        if (statement == null) {
            try {
                statement = resultSet.getStatement();
            }
            catch (final SQLException e) {
                throw this.convert(e, "unable to access Statement from ResultSet");
            }
        }
        if (statement != null) {
            HashMap<ResultSet, Object> resultSets = this.xref.get(statement);
            if (resultSets == null) {
                ResourceRegistryStandardImpl.log.debug("ResultSet statement was not registered (on register)");
            }
            if (resultSets == null || resultSets == ResourceRegistryStandardImpl.EMPTY) {
                resultSets = new HashMap<ResultSet, Object>();
                this.xref.put(statement, resultSets);
            }
            resultSets.put(resultSet, ResourceRegistryStandardImpl.PRESENT);
        }
        else {
            if (this.unassociatedResultSets == null) {
                this.unassociatedResultSets = new HashMap<ResultSet, Object>();
            }
            this.unassociatedResultSets.put(resultSet, ResourceRegistryStandardImpl.PRESENT);
        }
    }
    
    private JDBCException convert(final SQLException e, final String s) {
        return new JDBCException(s, e);
    }
    
    @Override
    public void register(final Blob blob) {
        if (this.blobs == null) {
            this.blobs = new ArrayList<Blob>();
        }
        this.blobs.add(blob);
    }
    
    @Override
    public void release(final Blob blob) {
        if (this.blobs == null) {
            ResourceRegistryStandardImpl.log.debug("Request to release Blob, but appears no Blobs have ever been registered");
            return;
        }
        this.blobs.remove(blob);
    }
    
    @Override
    public void register(final Clob clob) {
        if (this.clobs == null) {
            this.clobs = new ArrayList<Clob>();
        }
        this.clobs.add(clob);
    }
    
    @Override
    public void release(final Clob clob) {
        if (this.clobs == null) {
            ResourceRegistryStandardImpl.log.debug("Request to release Clob, but appears no Clobs have ever been registered");
            return;
        }
        this.clobs.remove(clob);
    }
    
    @Override
    public void register(final NClob nclob) {
        if (this.nclobs == null) {
            this.nclobs = new ArrayList<NClob>();
        }
        this.nclobs.add(nclob);
    }
    
    @Override
    public void release(final NClob nclob) {
        if (this.nclobs == null) {
            ResourceRegistryStandardImpl.log.debug("Request to release NClob, but appears no NClobs have ever been registered");
            return;
        }
        this.nclobs.remove(nclob);
    }
    
    @Override
    public void cancelLastQuery() {
        try {
            if (this.lastQuery != null) {
                this.lastQuery.cancel();
            }
        }
        catch (final SQLException e) {
            throw this.convert(e, "Cannot cancel query");
        }
        finally {
            this.lastQuery = null;
        }
    }
    
    @Override
    public void releaseResources() {
        ResourceRegistryStandardImpl.log.trace("Releasing JDBC resources");
        if (this.jdbcObserver != null) {
            this.jdbcObserver.jdbcReleaseRegistryResourcesStart();
        }
        this.xref.forEach(ResourceRegistryStandardImpl::releaseXref);
        this.xref.clear();
        closeAll(this.unassociatedResultSets);
        if (this.blobs != null) {
            this.blobs.forEach(blob -> {
                try {
                    blob.free();
                }
                catch (final SQLException e) {
                    ResourceRegistryStandardImpl.log.debugf("Unable to free JDBC Blob reference [%s]", e.getMessage());
                }
                return;
            });
            this.blobs = null;
        }
        if (this.clobs != null) {
            this.clobs.forEach(clob -> {
                try {
                    clob.free();
                }
                catch (final SQLException e2) {
                    ResourceRegistryStandardImpl.log.debugf("Unable to free JDBC Clob reference [%s]", e2.getMessage());
                }
                return;
            });
            this.clobs = null;
        }
        if (this.nclobs != null) {
            this.nclobs.forEach(nclob -> {
                try {
                    nclob.free();
                }
                catch (final SQLException e3) {
                    ResourceRegistryStandardImpl.log.debugf("Unable to free JDBC NClob reference [%s]", e3.getMessage());
                }
                return;
            });
            this.nclobs = null;
        }
    }
    
    private boolean hasRegistered(final HashMap resource) {
        return resource != null && !resource.isEmpty();
    }
    
    private boolean hasRegistered(final ArrayList resource) {
        return resource != null && !resource.isEmpty();
    }
    
    static {
        log = CoreLogging.messageLogger(ResourceRegistryStandardImpl.class);
        PRESENT = new Object();
        EMPTY = new HashMap<ResultSet, Object>(1, 0.2f);
    }
}
