// 
// Decompiled by Procyon v0.6.0
// 

package splug.slib.database.mysql;

import lombok.Generated;
import java.sql.SQLException;
import java.sql.Connection;
import com.zaxxer.hikari.HikariConfig;
import lombok.NonNull;
import com.zaxxer.hikari.HikariDataSource;

public class MySQLHandler
{
    private final HikariDataSource dataSource;
    
    public MySQLHandler(final MySQLAuthData authData, @NonNull final String poolName) {
        if (poolName == null) {
            throw new NullPointerException("poolName is marked non-null but is null");
        }
        final HikariConfig config = new HikariConfig();
        config.setJdbcUrl("jdbc:mysql://%s:%s/%s?useSSL=true&verifyServerCertificate=false".formatted(authData.host(), authData.port(), authData.database()));
        config.setPoolName("Hikari-pool-%s".formatted(poolName));
        config.setUsername(authData.username());
        config.setPassword(authData.password());
        config.setMaximumPoolSize(authData.poolSize());
        this.dataSource = new HikariDataSource(config);
    }
    
    public void unload() {
        this.dataSource.close();
    }
    
    public Connection getConn() throws SQLException {
        return this.dataSource.getConnection();
    }
    
    @Generated
    public HikariDataSource getDataSource() {
        return this.dataSource;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof MySQLHandler)) {
            return false;
        }
        final MySQLHandler other = (MySQLHandler)o;
        if (!other.canEqual(this)) {
            return false;
        }
        final Object this$dataSource = this.getDataSource();
        final Object other$dataSource = other.getDataSource();
        if (this$dataSource == null) {
            if (other$dataSource == null) {
                return true;
            }
        }
        else if (this$dataSource.equals(other$dataSource)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof MySQLHandler;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $dataSource = this.getDataSource();
        result = result * 59 + (($dataSource == null) ? 43 : $dataSource.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "MySQLHandler(dataSource=" + String.valueOf(this.getDataSource());
    }
}
