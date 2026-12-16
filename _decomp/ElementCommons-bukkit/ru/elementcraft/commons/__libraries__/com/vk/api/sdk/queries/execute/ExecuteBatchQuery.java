// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.execute;

import ru.elementcraft.commons.__libraries__.org.apache.commons.text.translate.LookupTranslator;
import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import java.util.Iterator;
import java.util.Map;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.org.apache.commons.text.translate.CharSequenceTranslator;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonElement;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class ExecuteBatchQuery extends AbstractQueryBuilder<ExecuteBatchQuery, JsonElement>
{
    private static final CharSequenceTranslator ESCAPE_VKSCRIPT;
    
    public ExecuteBatchQuery(final VkApiClient client, final UserActor actor, final AbstractQueryBuilder... requests) {
        super(client, "execute", JsonElement.class);
        this.accessToken(actor.getAccessToken());
        this.requests(requests);
    }
    
    public ExecuteBatchQuery(final VkApiClient client, final GroupActor actor, final AbstractQueryBuilder... requests) {
        super(client, "execute", JsonElement.class);
        this.accessToken(actor.getAccessToken());
        this.requests(requests);
    }
    
    protected ExecuteBatchQuery requests(final AbstractQueryBuilder... value) {
        final StringBuilder builder = new StringBuilder();
        builder.append("return [");
        int requestIndex = 0;
        for (final AbstractQueryBuilder request : value) {
            builder.append("API.").append(request.getMethod()).append("(");
            final Map<String, String> params = new HashMap<String, String>(request.build());
            params.remove("access_token");
            params.remove("v");
            if (!params.isEmpty()) {
                builder.append("{");
                int paramIndex = 0;
                for (final Map.Entry<String, String> param : params.entrySet()) {
                    builder.append("\"").append(param.getKey()).append("\":").append("\"").append(ExecuteBatchQuery.ESCAPE_VKSCRIPT.translate(param.getValue())).append("\"");
                    if (paramIndex < params.size() - 1) {
                        builder.append(",");
                    }
                    ++paramIndex;
                }
                builder.append("}");
            }
            builder.append(")");
            if (requestIndex < value.length - 1) {
                builder.append(",");
            }
            ++requestIndex;
        }
        builder.append("];");
        return ((AbstractQueryBuilder<ExecuteBatchQuery, R>)this).unsafeParam("code", builder.toString());
    }
    
    @Override
    protected ExecuteBatchQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("code");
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
