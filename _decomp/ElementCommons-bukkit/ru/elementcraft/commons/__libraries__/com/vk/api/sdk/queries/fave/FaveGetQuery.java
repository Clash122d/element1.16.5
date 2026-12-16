// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.fave;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.Fields;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.fave.GetItemType;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.fave.responses.GetResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class FaveGetQuery extends AbstractQueryBuilder<FaveGetQuery, GetResponse>
{
    public FaveGetQuery(final VkApiClient client, final UserActor actor) {
        super(client, "fave.get", GetResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("extended")
    public FaveGetQuery extended(final Boolean value) {
        return ((AbstractQueryBuilder<FaveGetQuery, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("item_type")
    public FaveGetQuery itemType(final GetItemType value) {
        return ((AbstractQueryBuilder<FaveGetQuery, R>)this).unsafeParam("item_type", (EnumParam)value);
    }
    
    @ApiParam("tag_id")
    public FaveGetQuery tagId(final Integer value) {
        return ((AbstractQueryBuilder<FaveGetQuery, R>)this).unsafeParam("tag_id", (int)value);
    }
    
    @ApiParam("offset")
    public FaveGetQuery offset(final Integer value) {
        return ((AbstractQueryBuilder<FaveGetQuery, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public FaveGetQuery count(final Integer value) {
        return ((AbstractQueryBuilder<FaveGetQuery, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("is_from_snackbar")
    public FaveGetQuery isFromSnackbar(final Boolean value) {
        return ((AbstractQueryBuilder<FaveGetQuery, R>)this).unsafeParam("is_from_snackbar", (boolean)value);
    }
    
    @ApiParam("fields")
    public FaveGetQuery fields(final Fields... value) {
        return ((AbstractQueryBuilder<FaveGetQuery, R>)this).unsafeParam("fields", (EnumParam[])value);
    }
    
    @ApiParam("fields")
    public FaveGetQuery fields(final List<Fields> value) {
        return ((AbstractQueryBuilder<FaveGetQuery, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected FaveGetQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
