// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.resps;

import java.util.Iterator;
import java.util.ArrayList;
import me.yic.xc_libs.redis.jedis.BuilderFactory;
import me.yic.xc_libs.redis.jedis.Builder;
import java.util.List;

public class CommandDocument
{
    private final String summary;
    private final String since;
    private final String group;
    private final String complexity;
    private final List<String> history;
    public static final Builder<CommandDocument> COMMAND_DOCUMENT_BUILDER;
    
    public CommandDocument(final String summary, final String since, final String group, final String complexity, final List<String> history) {
        this.summary = summary;
        this.since = since;
        this.group = group;
        this.complexity = complexity;
        this.history = history;
    }
    
    public String getSummary() {
        return this.summary;
    }
    
    public String getSince() {
        return this.since;
    }
    
    public String getGroup() {
        return this.group;
    }
    
    public String getComplexity() {
        return this.complexity;
    }
    
    public List<String> getHistory() {
        return this.history;
    }
    
    static {
        COMMAND_DOCUMENT_BUILDER = new Builder<CommandDocument>() {
            @Override
            public CommandDocument build(final Object data) {
                final List<Object> commandData = (List<Object>)data;
                final String summary = BuilderFactory.STRING.build(commandData.get(1));
                final String since = BuilderFactory.STRING.build(commandData.get(3));
                final String group = BuilderFactory.STRING.build(commandData.get(5));
                final String complexity = BuilderFactory.STRING.build(commandData.get(7));
                List<String> history = null;
                if (BuilderFactory.STRING.build(commandData.get(8)).equals("history")) {
                    final List<List<Object>> rawHistory = commandData.get(9);
                    history = new ArrayList<String>(rawHistory.size());
                    for (final List<Object> timePoint : rawHistory) {
                        history.add(BuilderFactory.STRING.build(timePoint.get(0)) + ": " + BuilderFactory.STRING.build(timePoint.get(1)));
                    }
                }
                return new CommandDocument(summary, since, group, complexity, history);
            }
        };
    }
}
