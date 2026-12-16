// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.internal.flywaydb.core.internal.dbsupport.oracle;

import com.sk89q.worldguard.internal.flywaydb.core.internal.util.logging.LogFactory;
import java.util.ArrayList;
import java.util.List;
import com.sk89q.worldguard.internal.flywaydb.core.internal.dbsupport.Table;
import java.util.Iterator;
import com.sk89q.worldguard.internal.flywaydb.core.api.FlywayException;
import java.sql.SQLException;
import com.sk89q.worldguard.internal.flywaydb.core.internal.dbsupport.DbSupport;
import com.sk89q.worldguard.internal.flywaydb.core.internal.dbsupport.JdbcTemplate;
import com.sk89q.worldguard.internal.flywaydb.core.internal.util.logging.Log;
import com.sk89q.worldguard.internal.flywaydb.core.internal.dbsupport.Schema;

public class OracleSchema extends Schema
{
    private static final Log LOG;
    
    public OracleSchema(final JdbcTemplate jdbcTemplate, final DbSupport dbSupport, final String name) {
        super(jdbcTemplate, dbSupport, name);
    }
    
    @Override
    protected boolean doExists() throws SQLException {
        return this.jdbcTemplate.queryForInt("SELECT COUNT(*) FROM all_users WHERE username=?", this.name) > 0;
    }
    
    @Override
    protected boolean doEmpty() throws SQLException {
        return this.jdbcTemplate.queryForInt("SELECT count(*) FROM all_objects WHERE owner = ?", this.name) == 0;
    }
    
    @Override
    protected void doCreate() throws SQLException {
        this.jdbcTemplate.execute("CREATE USER " + this.dbSupport.quote(this.name) + " IDENTIFIED BY flyway", new Object[0]);
        this.jdbcTemplate.execute("GRANT RESOURCE TO " + this.dbSupport.quote(this.name), new Object[0]);
    }
    
    @Override
    protected void doDrop() throws SQLException {
        this.jdbcTemplate.execute("DROP USER " + this.dbSupport.quote(this.name) + " CASCADE", new Object[0]);
    }
    
    @Override
    protected void doClean() throws SQLException {
        if ("SYSTEM".equals(this.name.toUpperCase())) {
            throw new FlywayException("Clean \u043d\u0435 \u043f\u043e\u0434\u0434\u0435\u0440\u0436\u0438\u0432\u0430\u0435\u0442\u0441\u044f \u0432 Oracle \u0434\u043b\u044f \u043f\u043e\u043b\u044c\u0437\u043e\u0432\u0430\u0442\u0435\u043b\u044f 'SYSTEM'! \u0412\u044b \u041d\u0418\u041a\u041e\u0413\u0414\u0410 \u043d\u0435 \u0434\u043e\u043b\u0436\u043d\u044b \u0434\u043e\u0431\u0430\u0432\u043b\u044f\u0442\u044c \u0441\u0432\u043e\u0438 \u0441\u043e\u0431\u0441\u0442\u0432\u0435\u043d\u043d\u044b\u0435 \u043e\u0431\u044a\u0435\u043a\u0442\u044b \u0432 \u0441\u0445\u0435\u043c\u0443 SYSTEM!");
        }
        this.jdbcTemplate.execute("PURGE RECYCLEBIN", new Object[0]);
        for (final String statement : this.generateDropStatementsForSpatialExtensions()) {
            this.jdbcTemplate.execute(statement, new Object[0]);
        }
        for (final String statement : this.generateDropStatementsForQueueTables()) {
            this.jdbcTemplate.execute(statement, new Object[0]);
        }
        if (this.flashbackAvailable()) {
            this.executeAlterStatementsForFlashbackTables();
        }
        for (final String statement : this.generateDropStatementsForObjectType("TRIGGER", "")) {
            this.jdbcTemplate.execute(statement, new Object[0]);
        }
        for (final String statement : this.generateDropStatementsForObjectType("SEQUENCE", "")) {
            this.jdbcTemplate.execute(statement, new Object[0]);
        }
        for (final String statement : this.generateDropStatementsForObjectType("FUNCTION", "")) {
            this.jdbcTemplate.execute(statement, new Object[0]);
        }
        for (final String statement : this.generateDropStatementsForObjectType("MATERIALIZED VIEW", "PRESERVE TABLE")) {
            this.jdbcTemplate.execute(statement, new Object[0]);
        }
        for (final String statement : this.generateDropStatementsForObjectType("PACKAGE", "")) {
            this.jdbcTemplate.execute(statement, new Object[0]);
        }
        for (final String statement : this.generateDropStatementsForObjectType("PROCEDURE", "")) {
            this.jdbcTemplate.execute(statement, new Object[0]);
        }
        for (final String statement : this.generateDropStatementsForObjectType("SYNONYM", "")) {
            this.jdbcTemplate.execute(statement, new Object[0]);
        }
        for (final String statement : this.generateDropStatementsForObjectType("VIEW", "CASCADE CONSTRAINTS")) {
            this.jdbcTemplate.execute(statement, new Object[0]);
        }
        for (final Table table : this.allTables()) {
            table.drop();
        }
        for (final String statement : this.generateDropStatementsForXmlTables()) {
            this.jdbcTemplate.execute(statement, new Object[0]);
        }
        for (final String statement : this.generateDropStatementsForObjectType("CLUSTER", "")) {
            this.jdbcTemplate.execute(statement, new Object[0]);
        }
        for (final String statement : this.generateDropStatementsForObjectType("TYPE", "FORCE")) {
            this.jdbcTemplate.execute(statement, new Object[0]);
        }
        for (final String statement : this.generateDropStatementsForObjectType("JAVA SOURCE", "")) {
            this.jdbcTemplate.execute(statement, new Object[0]);
        }
    }
    
    private void executeAlterStatementsForFlashbackTables() throws SQLException {
        final List<String> tableNames = this.jdbcTemplate.queryForStringList("SELECT table_name FROM DBA_FLASHBACK_ARCHIVE_TABLES WHERE owner_name = ?", this.name);
        for (final String tableName : tableNames) {
            this.jdbcTemplate.execute("ALTER TABLE " + this.dbSupport.quote(this.name, tableName) + " NO FLASHBACK ARCHIVE", new Object[0]);
            final String queryForOracleTechnicalTables = "SELECT count(archive_table_name) FROM user_flashback_archive_tables WHERE table_name = ?";
            while (this.jdbcTemplate.queryForInt(queryForOracleTechnicalTables, tableName) > 0) {
                try {
                    OracleSchema.LOG.debug("Actively waiting for Flashback cleanup on table: " + tableName);
                    Thread.sleep(1000L);
                    continue;
                }
                catch (final InterruptedException e) {
                    throw new FlywayException("Waiting for Flashback cleanup interrupted", e);
                }
                break;
            }
        }
    }
    
    private boolean flashbackAvailable() throws SQLException {
        return this.jdbcTemplate.queryForInt("select count(*) from all_objects where object_name like 'DBA_FLASHBACK_ARCHIVE_TABLES'", new String[0]) > 0;
    }
    
    private List<String> generateDropStatementsForXmlTables() throws SQLException {
        final List<String> dropStatements = new ArrayList<String>();
        if (!this.xmlDBExtensionsAvailable()) {
            OracleSchema.LOG.debug("Oracle XML DB Extensions are not available. No cleaning of XML tables.");
            return dropStatements;
        }
        final List<String> objectNames = this.jdbcTemplate.queryForStringList("SELECT table_name FROM all_xml_tables WHERE owner = ?", this.name);
        for (final String objectName : objectNames) {
            dropStatements.add("DROP TABLE " + this.dbSupport.quote(this.name, objectName) + " PURGE");
        }
        return dropStatements;
    }
    
    private boolean xmlDBExtensionsAvailable() throws SQLException {
        return this.jdbcTemplate.queryForInt("SELECT COUNT(*) FROM all_users WHERE username = 'XDB'", new String[0]) > 0 && this.jdbcTemplate.queryForInt("SELECT COUNT(*) FROM all_views WHERE view_name = 'RESOURCE_VIEW'", new String[0]) > 0;
    }
    
    private List<String> generateDropStatementsForObjectType(final String objectType, final String extraArguments) throws SQLException {
        final String query = "SELECT object_name FROM all_objects WHERE object_type = ? AND owner = ? AND object_name NOT LIKE 'MDRS_%$'";
        final List<String> objectNames = this.jdbcTemplate.queryForStringList(query, objectType, this.name);
        final List<String> dropStatements = new ArrayList<String>();
        for (final String objectName : objectNames) {
            dropStatements.add("DROP " + objectType + " " + this.dbSupport.quote(this.name, objectName) + " " + extraArguments);
        }
        return dropStatements;
    }
    
    private List<String> generateDropStatementsForSpatialExtensions() throws SQLException {
        final List<String> statements = new ArrayList<String>();
        if (!this.spatialExtensionsAvailable()) {
            OracleSchema.LOG.debug("Oracle Spatial Extensions are not available. No cleaning of MDSYS tables and views.");
            return statements;
        }
        if (!this.dbSupport.getCurrentSchema().getName().equalsIgnoreCase(this.name)) {
            int count = this.jdbcTemplate.queryForInt("SELECT COUNT (*) FROM all_sdo_geom_metadata WHERE owner=?", this.name);
            count += this.jdbcTemplate.queryForInt("SELECT COUNT (*) FROM all_sdo_index_info WHERE sdo_index_owner=?", this.name);
            if (count > 0) {
                OracleSchema.LOG.warn("Unable to clean Oracle Spatial objects for schema '" + this.name + "' as they do not belong to the default schema for this connection!");
            }
            return statements;
        }
        statements.add("DELETE FROM mdsys.user_sdo_geom_metadata");
        final List<String> indexNames = this.jdbcTemplate.queryForStringList("select INDEX_NAME from USER_SDO_INDEX_INFO", new String[0]);
        for (final String indexName : indexNames) {
            statements.add("DROP INDEX \"" + indexName + "\"");
        }
        return statements;
    }
    
    private List<String> generateDropStatementsForQueueTables() throws SQLException {
        final List<String> statements = new ArrayList<String>();
        final List<String> queueTblNames = this.jdbcTemplate.queryForStringList("select QUEUE_TABLE from USER_QUEUE_TABLES", new String[0]);
        for (final String queueTblName : queueTblNames) {
            statements.add("begin DBMS_AQADM.drop_queue_table (queue_table=> '" + queueTblName + "', FORCE => TRUE); end;");
        }
        return statements;
    }
    
    private boolean spatialExtensionsAvailable() throws SQLException {
        return this.jdbcTemplate.queryForInt("SELECT COUNT(*) FROM all_views WHERE owner = 'MDSYS' AND view_name = 'USER_SDO_GEOM_METADATA'", new String[0]) > 0;
    }
    
    @Override
    protected Table[] doAllTables() throws SQLException {
        final List<String> tableNames = this.jdbcTemplate.queryForStringList("SELECT table_name FROM all_tables WHERE owner = ? AND table_name NOT LIKE 'BIN$%' AND table_name NOT LIKE 'MDRT_%$' AND table_name NOT LIKE 'MLOG$%' AND table_name NOT LIKE 'RUPD$%' AND table_name NOT LIKE 'DR$%' AND table_name NOT LIKE 'SYS_IOT_OVER_%' AND nested != 'YES' AND secondary != 'Y'", this.name);
        final Table[] tables = new Table[tableNames.size()];
        for (int i = 0; i < tableNames.size(); ++i) {
            tables[i] = new OracleTable(this.jdbcTemplate, this.dbSupport, this, tableNames.get(i));
        }
        return tables;
    }
    
    @Override
    public Table getTable(final String tableName) {
        return new OracleTable(this.jdbcTemplate, this.dbSupport, this, tableName);
    }
    
    static {
        LOG = LogFactory.getLog(OracleSchema.class);
    }
}
