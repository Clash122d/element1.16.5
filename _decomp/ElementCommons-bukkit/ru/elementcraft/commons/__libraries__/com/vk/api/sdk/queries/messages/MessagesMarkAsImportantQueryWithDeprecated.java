// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.messages;

import java.util.Arrays;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.Utils;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class MessagesMarkAsImportantQueryWithDeprecated extends AbstractQueryBuilder<MessagesMarkAsImportantQueryWithDeprecated, List<Integer>>
{
    public MessagesMarkAsImportantQueryWithDeprecated(final VkApiClient client, final UserActor actor) {
        super(client, "messages.markAsImportant", Utils.buildParametrizedType(List.class, Integer.class));
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("important")
    public MessagesMarkAsImportantQueryWithDeprecated important(final Integer value) {
        return ((AbstractQueryBuilder<MessagesMarkAsImportantQueryWithDeprecated, R>)this).unsafeParam("important", (int)value);
    }
    
    @ApiParam("message_ids")
    public MessagesMarkAsImportantQueryWithDeprecated messageIds(final Integer... value) {
        return ((AbstractQueryBuilder<MessagesMarkAsImportantQueryWithDeprecated, R>)this).unsafeParam("message_ids", value);
    }
    
    @ApiParam("message_ids")
    public MessagesMarkAsImportantQueryWithDeprecated messageIds(final List<Integer> value) {
        return ((AbstractQueryBuilder<MessagesMarkAsImportantQueryWithDeprecated, R>)this).unsafeParam("message_ids", value);
    }
    
    @Override
    protected MessagesMarkAsImportantQueryWithDeprecated getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
