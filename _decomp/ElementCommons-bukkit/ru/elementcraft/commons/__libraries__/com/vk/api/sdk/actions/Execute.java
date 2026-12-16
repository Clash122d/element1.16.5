// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.actions;

import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.apache.commons.text.translate.LookupTranslator;
import java.util.HashMap;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.execute.ExecuteBatchQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.execute.ExecuteStorageFunctionQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.execute.ExecuteCodeQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.org.apache.commons.text.translate.CharSequenceTranslator;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractAction;

public class Execute extends AbstractAction
{
    private static final CharSequenceTranslator ESCAPE_VKSCRIPT;
    
    public Execute(final VkApiClient client) {
        super(client);
    }
    
    public ExecuteCodeQuery code(final UserActor actor, final String code) {
        return new ExecuteCodeQuery(this.getClient(), actor, code);
    }
    
    public ExecuteCodeQuery code(final GroupActor actor, final String code) {
        return new ExecuteCodeQuery(this.getClient(), actor, code);
    }
    
    public ExecuteStorageFunctionQuery storageFunction(final UserActor actor, final String storageFunctionName) {
        return new ExecuteStorageFunctionQuery(this.getClient(), actor, storageFunctionName);
    }
    
    public ExecuteStorageFunctionQuery storageFunction(final GroupActor actor, final String storageFunctionName) {
        return new ExecuteStorageFunctionQuery(this.getClient(), actor, storageFunctionName);
    }
    
    public ExecuteBatchQuery batch(final UserActor actor, final AbstractQueryBuilder... request) {
        return new ExecuteBatchQuery(this.getClient(), actor, request);
    }
    
    public ExecuteBatchQuery batch(final GroupActor actor, final AbstractQueryBuilder... request) {
        return new ExecuteBatchQuery(this.getClient(), actor, request);
    }
    
    public ExecuteBatchQuery batch(final UserActor actor, final List<AbstractQueryBuilder> requests) {
        return new ExecuteBatchQuery(this.getClient(), actor, (AbstractQueryBuilder[])requests.toArray(new AbstractQueryBuilder[requests.size()]));
    }
    
    public ExecuteBatchQuery batch(final GroupActor actor, final List<AbstractQueryBuilder> requests) {
        return new ExecuteBatchQuery(this.getClient(), actor, (AbstractQueryBuilder[])requests.toArray(new AbstractQueryBuilder[requests.size()]));
    }
    
    static {
        ESCAPE_VKSCRIPT = new LookupTranslator(new HashMap<CharSequence, CharSequence>() {
            private static final long serialVersionUID = 1L;
            
            {
                ((HashMap<String, String>)this).put("\"", "\\\"");
                ((HashMap<String, String>)this).put("\n", "\\n");
                ((HashMap<String, String>)this).put("\r", "\\r");
                ((HashMap<String, String>)this).put("\\", "\\\\");
            }
        });
    }
}
