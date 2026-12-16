// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementtitles.database;

import java.sql.ResultSet;
import java.sql.Statement;
import ru.elementcraft.elementtitles.database.callable.ResultCallback;
import java.sql.PreparedStatement;
import java.sql.Connection;

public class HikariStorageExecutor implements StorageExecutor
{
    private final HikariStorage storage;
    
    public HikariStorageExecutor(final HikariStorage storage) {
        this.storage = storage;
    }
    
    private String prepareSql(final String sql) {
        return sql.endsWith(";") ? sql : sql;
    }
    
    @Override
    public void update(final String sql, final Object... to) {
        try (final Connection connection = this.storage.getDataSource().getConnection();
             final PreparedStatement statement = connection.prepareStatement(this.prepareSql(sql))) {
            for (int x = 0; x < to.length; ++x) {
                statement.setObject(x + 1, to[x]);
            }
            statement.execute();
        }
        catch (final Exception exception) {
            exception.printStackTrace();
        }
    }
    
    @Override
    public void result(final String sql, final ResultCallback callback) {
        try (final Connection connection = this.storage.getDataSource().getConnection();
             final Statement statement = connection.createStatement();
             final ResultSet resultSet = statement.executeQuery(this.prepareSql(sql))) {
            callback.execute(resultSet);
        }
        catch (final Exception exception) {
            exception.printStackTrace();
        }
    }
    
    @Override
    public void result(final String sql, final ResultCallback callback, final Object... to) {
        try (final Connection connection = this.storage.getDataSource().getConnection();
             final PreparedStatement statement = connection.prepareStatement(this.prepareSql(sql))) {
            for (int x = 0; x < to.length; ++x) {
                statement.setObject(x + 1, to[x]);
            }
            try (final ResultSet resultSet = statement.executeQuery()) {
                callback.execute(resultSet);
            }
        }
        catch (final Exception exception) {
            exception.printStackTrace();
        }
    }
}
