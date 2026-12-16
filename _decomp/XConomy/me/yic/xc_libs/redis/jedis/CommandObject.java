// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis;

public class CommandObject<T>
{
    private final CommandArguments arguments;
    private final Builder<T> builder;
    
    public CommandObject(final CommandArguments args, final Builder<T> builder) {
        this.arguments = args;
        this.builder = builder;
    }
    
    public CommandArguments getArguments() {
        return this.arguments;
    }
    
    public Builder<T> getBuilder() {
        return this.builder;
    }
}
