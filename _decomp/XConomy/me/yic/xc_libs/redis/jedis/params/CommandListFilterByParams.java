// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.params;

import me.yic.xc_libs.redis.jedis.exceptions.JedisDataException;
import me.yic.xc_libs.redis.jedis.Protocol;
import me.yic.xc_libs.redis.jedis.CommandArguments;

public class CommandListFilterByParams implements IParams
{
    private String moduleName;
    private String category;
    private String pattern;
    
    public static CommandListFilterByParams commandListFilterByParams() {
        return new CommandListFilterByParams();
    }
    
    public CommandListFilterByParams filterByModule(final String moduleName) {
        this.moduleName = moduleName;
        return this;
    }
    
    public CommandListFilterByParams filterByAclCat(final String category) {
        this.category = category;
        return this;
    }
    
    public CommandListFilterByParams filterByPattern(final String pattern) {
        this.pattern = pattern;
        return this;
    }
    
    @Override
    public void addParams(final CommandArguments args) {
        args.add(Protocol.Keyword.FILTERBY);
        if (this.moduleName != null && this.category == null && this.pattern == null) {
            args.add(Protocol.Keyword.MODULE);
            args.add(this.moduleName);
        }
        else if (this.moduleName == null && this.category != null && this.pattern == null) {
            args.add(Protocol.Keyword.ACLCAT);
            args.add(this.category);
        }
        else {
            if (this.moduleName != null || this.category != null || this.pattern == null) {
                throw new JedisDataException("Must choose exactly one filter");
            }
            args.add(Protocol.Keyword.PATTERN);
            args.add(this.pattern);
        }
    }
}
