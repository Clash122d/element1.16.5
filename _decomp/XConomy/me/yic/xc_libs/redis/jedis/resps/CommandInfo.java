// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.resps;

import me.yic.xc_libs.redis.jedis.BuilderFactory;
import me.yic.xc_libs.redis.jedis.Builder;
import java.util.List;

public class CommandInfo
{
    private final long arity;
    private final List<String> flags;
    private final long firstKey;
    private final long lastKey;
    private final long step;
    private final List<String> aclCategories;
    private final List<String> tips;
    private final List<String> subcommands;
    public static final Builder<CommandInfo> COMMAND_INFO_BUILDER;
    
    public CommandInfo(final long arity, final List<String> flags, final long firstKey, final long lastKey, final long step, final List<String> aclCategories, final List<String> tips, final List<String> subcommands) {
        this.arity = arity;
        this.flags = flags;
        this.firstKey = firstKey;
        this.lastKey = lastKey;
        this.step = step;
        this.aclCategories = aclCategories;
        this.tips = tips;
        this.subcommands = subcommands;
    }
    
    public long getArity() {
        return this.arity;
    }
    
    public List<String> getFlags() {
        return this.flags;
    }
    
    public long getFirstKey() {
        return this.firstKey;
    }
    
    public long getLastKey() {
        return this.lastKey;
    }
    
    public long getStep() {
        return this.step;
    }
    
    public List<String> getAclCategories() {
        return this.aclCategories;
    }
    
    public List<String> getTips() {
        return this.tips;
    }
    
    public List<String> getSubcommands() {
        return this.subcommands;
    }
    
    static {
        COMMAND_INFO_BUILDER = new Builder<CommandInfo>() {
            @Override
            public CommandInfo build(final Object data) {
                final List<Object> commandData = (List<Object>)data;
                final long arity = BuilderFactory.LONG.build(commandData.get(1));
                final List<String> flags = BuilderFactory.STRING_LIST.build(commandData.get(2));
                final long firstKey = BuilderFactory.LONG.build(commandData.get(3));
                final long lastKey = BuilderFactory.LONG.build(commandData.get(4));
                final long step = BuilderFactory.LONG.build(commandData.get(5));
                final List<String> aclCategories = BuilderFactory.STRING_LIST.build(commandData.get(6));
                final List<String> tips = BuilderFactory.STRING_LIST.build(commandData.get(7));
                final List<String> subcommands = BuilderFactory.STRING_LIST.build(commandData.get(9));
                return new CommandInfo(arity, flags, firstKey, lastKey, step, aclCategories, tips, subcommands);
            }
        };
    }
}
