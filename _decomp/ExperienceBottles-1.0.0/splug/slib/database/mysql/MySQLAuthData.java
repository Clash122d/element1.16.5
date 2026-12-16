// 
// Decompiled by Procyon v0.6.0
// 

package splug.slib.database.mysql;

import lombok.Generated;

record MySQLAuthData(String host, String port, String username, String password, String database, int poolSize) {
    @Generated
    public static MySQLAuthDataBuilder builder() {
        return new MySQLAuthDataBuilder();
    }
    
    @Generated
    public static class MySQLAuthDataBuilder
    {
        @Generated
        private String host;
        @Generated
        private String port;
        @Generated
        private String username;
        @Generated
        private String password;
        @Generated
        private String database;
        @Generated
        private int poolSize;
        
        @Generated
        MySQLAuthDataBuilder() {
        }
        
        @Generated
        public MySQLAuthDataBuilder host(final String host) {
            this.host = host;
            return this;
        }
        
        @Generated
        public MySQLAuthDataBuilder port(final String port) {
            this.port = port;
            return this;
        }
        
        @Generated
        public MySQLAuthDataBuilder username(final String username) {
            this.username = username;
            return this;
        }
        
        @Generated
        public MySQLAuthDataBuilder password(final String password) {
            this.password = password;
            return this;
        }
        
        @Generated
        public MySQLAuthDataBuilder database(final String database) {
            this.database = database;
            return this;
        }
        
        @Generated
        public MySQLAuthDataBuilder poolSize(final int poolSize) {
            this.poolSize = poolSize;
            return this;
        }
        
        @Generated
        public MySQLAuthData build() {
            return new MySQLAuthData(this.host, this.port, this.username, this.password, this.database, this.poolSize);
        }
        
        @Generated
        @Override
        public String toString() {
            return "MySQLAuthData.MySQLAuthDataBuilder(host=" + this.host + ", port=" + this.port + ", username=" + this.username + ", password=" + this.password + ", database=" + this.database + ", poolSize=" + this.poolSize;
        }
    }
}
