// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.graph;

import java.util.Iterator;
import java.util.Collection;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.List;
import me.yic.xc_libs.redis.jedis.BuilderFactory;
import java.util.Map;
import me.yic.xc_libs.redis.jedis.commands.ProtocolCommand;
import me.yic.xc_libs.redis.jedis.CommandArguments;
import me.yic.xc_libs.redis.jedis.CommandObject;
import me.yic.xc_libs.redis.jedis.Builder;
import java.util.concurrent.ConcurrentHashMap;
import me.yic.xc_libs.redis.jedis.providers.ConnectionProvider;
import me.yic.xc_libs.redis.jedis.Connection;

public class GraphCommandObjects
{
    private final RedisGraphCommands graph;
    private final Connection connection;
    private final ConnectionProvider provider;
    private final ConcurrentHashMap<String, Builder<ResultSet>> builders;
    
    public GraphCommandObjects(final RedisGraphCommands graphCommands) {
        this.builders = new ConcurrentHashMap<String, Builder<ResultSet>>();
        this.graph = graphCommands;
        this.connection = null;
        this.provider = null;
    }
    
    public GraphCommandObjects(final Connection connection) {
        this.builders = new ConcurrentHashMap<String, Builder<ResultSet>>();
        this.connection = connection;
        this.provider = null;
        this.graph = null;
    }
    
    public GraphCommandObjects(final ConnectionProvider provider) {
        this.builders = new ConcurrentHashMap<String, Builder<ResultSet>>();
        this.provider = provider;
        this.connection = null;
        this.graph = null;
    }
    
    public final CommandObject<ResultSet> graphQuery(final String name, final String query) {
        return new CommandObject<ResultSet>(new CommandArguments(GraphProtocol.GraphCommand.QUERY).key(name).add(query).add(GraphProtocol.GraphKeyword.__COMPACT), this.getBuilder(name));
    }
    
    public final CommandObject<ResultSet> graphReadonlyQuery(final String name, final String query) {
        return new CommandObject<ResultSet>(new CommandArguments(GraphProtocol.GraphCommand.RO_QUERY).key(name).add(query).add(GraphProtocol.GraphKeyword.__COMPACT), this.getBuilder(name));
    }
    
    public final CommandObject<ResultSet> graphQuery(final String name, final String query, final long timeout) {
        return this.graphQuery(name, GraphQueryParams.queryParams(query).timeout(timeout));
    }
    
    public final CommandObject<ResultSet> graphReadonlyQuery(final String name, final String query, final long timeout) {
        return this.graphQuery(name, GraphQueryParams.queryParams().readonly().query(query).timeout(timeout));
    }
    
    public final CommandObject<ResultSet> graphQuery(final String name, final String query, final Map<String, Object> params) {
        return this.graphQuery(name, GraphQueryParams.queryParams(query).params(params));
    }
    
    public final CommandObject<ResultSet> graphReadonlyQuery(final String name, final String query, final Map<String, Object> params) {
        return this.graphQuery(name, GraphQueryParams.queryParams().readonly().query(query).params(params));
    }
    
    public final CommandObject<ResultSet> graphQuery(final String name, final String query, final Map<String, Object> params, final long timeout) {
        return this.graphQuery(name, GraphQueryParams.queryParams(query).params(params).timeout(timeout));
    }
    
    public final CommandObject<ResultSet> graphReadonlyQuery(final String name, final String query, final Map<String, Object> params, final long timeout) {
        return this.graphQuery(name, GraphQueryParams.queryParams().readonly().query(query).params(params).timeout(timeout));
    }
    
    private CommandObject<ResultSet> graphQuery(final String name, final GraphQueryParams params) {
        return new CommandObject<ResultSet>(params.getArguments(name), this.getBuilder(name));
    }
    
    public final CommandObject<String> graphDelete(final String name) {
        return new CommandObject<String>(new CommandArguments(GraphProtocol.GraphCommand.DELETE).key(name), BuilderFactory.STRING);
    }
    
    private Builder<ResultSet> getBuilder(final String graphName) {
        if (!this.builders.containsKey(graphName)) {
            this.createBuilder(graphName);
        }
        return this.builders.get(graphName);
    }
    
    private void createBuilder(final String graphName) {
        synchronized (this.builders) {
            this.builders.putIfAbsent(graphName, new ResultSetBuilder(new GraphCacheImpl(graphName)));
        }
    }
    
    private class GraphCacheImpl implements GraphCache
    {
        private final GraphCacheList labels;
        private final GraphCacheList propertyNames;
        private final GraphCacheList relationshipTypes;
        
        public GraphCacheImpl(final String graphName) {
            this.labels = new GraphCacheList(graphName, "db.labels");
            this.propertyNames = new GraphCacheList(graphName, "db.propertyKeys");
            this.relationshipTypes = new GraphCacheList(graphName, "db.relationshipTypes");
        }
        
        @Override
        public String getLabel(final int index) {
            return this.labels.getCachedData(index);
        }
        
        @Override
        public String getRelationshipType(final int index) {
            return this.relationshipTypes.getCachedData(index);
        }
        
        @Override
        public String getPropertyName(final int index) {
            return this.propertyNames.getCachedData(index);
        }
    }
    
    private class GraphCacheList
    {
        private final String name;
        private final String query;
        private final List<String> data;
        
        public GraphCacheList(final String name, final String procedure) {
            this.data = new CopyOnWriteArrayList<String>();
            this.name = name;
            this.query = "CALL " + procedure + "()";
        }
        
        public String getCachedData(final int index) {
            if (index >= this.data.size()) {
                synchronized (this.data) {
                    if (index >= this.data.size()) {
                        this.getProcedureInfo();
                    }
                }
            }
            return this.data.get(index);
        }
        
        private void getProcedureInfo() {
            final ResultSet resultSet = this.callProcedure();
            final Iterator<Record> it = resultSet.iterator();
            final List<String> newData = new ArrayList<String>();
            int i = 0;
            while (it.hasNext()) {
                final Record record = it.next();
                if (i >= this.data.size()) {
                    newData.add(record.getString(0));
                }
                ++i;
            }
            this.data.addAll(newData);
        }
        
        private ResultSet callProcedure() {
            if (GraphCommandObjects.this.graph != null) {
                return GraphCommandObjects.this.graph.graphQuery(this.name, this.query);
            }
            final CommandObject<ResultSet> commandObject = new CommandObject<ResultSet>(new CommandArguments(GraphProtocol.GraphCommand.QUERY).key(this.name).add(this.query).add(GraphProtocol.GraphKeyword.__COMPACT), GraphCommandObjects.this.getBuilder(this.name));
            if (GraphCommandObjects.this.connection != null) {
                return GraphCommandObjects.this.connection.executeCommand(commandObject);
            }
            try (final Connection provided = GraphCommandObjects.this.provider.getConnection(commandObject.getArguments())) {
                return provided.executeCommand(commandObject);
            }
        }
    }
}
