// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.params;

import me.yic.xc_libs.redis.jedis.Protocol;
import me.yic.xc_libs.redis.jedis.CommandArguments;

public class MigrateParams implements IParams
{
    private boolean copy;
    private boolean replace;
    private String username;
    private String passowrd;
    
    public MigrateParams() {
        this.copy = false;
        this.replace = false;
        this.username = null;
        this.passowrd = null;
    }
    
    public static MigrateParams migrateParams() {
        return new MigrateParams();
    }
    
    public MigrateParams copy() {
        this.copy = true;
        return this;
    }
    
    public MigrateParams replace() {
        this.replace = true;
        return this;
    }
    
    public MigrateParams auth(final String password) {
        this.passowrd = password;
        return this;
    }
    
    public MigrateParams auth2(final String username, final String password) {
        this.username = username;
        this.passowrd = password;
        return this;
    }
    
    @Override
    public void addParams(final CommandArguments args) {
        if (this.copy) {
            args.add(Protocol.Keyword.COPY);
        }
        if (this.replace) {
            args.add(Protocol.Keyword.REPLACE);
        }
        if (this.username != null) {
            args.add(Protocol.Keyword.AUTH2).add(this.username).add(this.passowrd);
        }
        else if (this.passowrd != null) {
            args.add(Protocol.Keyword.AUTH).add(this.passowrd);
        }
    }
}
