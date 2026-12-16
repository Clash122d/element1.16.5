// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.graph;

import me.yic.xc_libs.redis.jedis.commands.ProtocolCommand;
import me.yic.xc_libs.redis.jedis.exceptions.JedisException;
import me.yic.xc_libs.redis.jedis.CommandArguments;
import java.util.HashMap;
import java.util.Map;
import me.yic.xc_libs.redis.jedis.params.IParams;

public class GraphQueryParams implements IParams
{
    private boolean readonly;
    private String query;
    private Map<String, Object> params;
    private Long timeout;
    
    public GraphQueryParams() {
    }
    
    public static GraphQueryParams queryParams() {
        return new GraphQueryParams();
    }
    
    public GraphQueryParams(final String query) {
        this.query = query;
    }
    
    public static GraphQueryParams queryParams(final String query) {
        return new GraphQueryParams(query);
    }
    
    public GraphQueryParams readonly() {
        return this.readonly(true);
    }
    
    public GraphQueryParams readonly(final boolean readonly) {
        this.readonly = readonly;
        return this;
    }
    
    public GraphQueryParams query(final String queryStr) {
        this.query = queryStr;
        return this;
    }
    
    public GraphQueryParams params(final Map<String, Object> params) {
        this.params = params;
        return this;
    }
    
    public GraphQueryParams addParam(final String key, final Object value) {
        if (this.params == null) {
            this.params = new HashMap<String, Object>();
        }
        this.params.put(key, value);
        return this;
    }
    
    public GraphQueryParams timeout(final long timeout) {
        this.timeout = timeout;
        return this;
    }
    
    @Override
    public void addParams(final CommandArguments args) {
        if (this.query == null) {
            throw new JedisException("Query string must be set.");
        }
        if (this.params == null) {
            args.add(this.query);
        }
        else {
            args.add(RedisGraphQueryUtil.prepareQuery(this.query, this.params));
        }
        args.add(GraphProtocol.GraphKeyword.__COMPACT);
        if (this.timeout != null) {
            args.add(GraphProtocol.GraphKeyword.TIMEOUT).add(this.timeout).blocking();
        }
    }
    
    public CommandArguments getArguments(final String graphName) {
        return new CommandArguments(this.readonly ? GraphProtocol.GraphCommand.RO_QUERY : GraphProtocol.GraphCommand.QUERY).key(graphName).addParams(this);
    }
}
