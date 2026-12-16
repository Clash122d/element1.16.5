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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.fave.responses.GetExtendedResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class FaveGetQueryWithExtended extends AbstractQueryBuilder<FaveGetQueryWithExtended, GetExtendedResponse>
{
    public FaveGetQueryWithExtended(final VkApiClient client, final UserActor actor) {
        super(client, "fave.get", GetExtendedResponse.class);
        this.accessToken(actor.getAccessToken());
        this.extended(true);
    }
    
    @ApiParam("extended")
    protected FaveGetQueryWithExtended extended(final Boolean value) {
        return ((AbstractQueryBuilder<FaveGetQueryWithExtended, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("item_type")
    public FaveGetQueryWithExtended itemType(final GetItemType value) {
        return ((AbstractQueryBuilder<FaveGetQueryWithExtended, R>)this).unsafeParam("item_type", (EnumParam)value);
    }
    
    @ApiParam("tag_id")
    public FaveGetQueryWithExtended tagId(final Integer value) {
        return ((AbstractQueryBuilder<FaveGetQueryWithExtended, R>)this).unsafeParam("tag_id", (int)value);
    }
    
    @ApiParam("offset")
    public FaveGetQueryWithExtended offset(final Integer value) {
        return ((AbstractQueryBuilder<FaveGetQueryWithExtended, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public FaveGetQueryWithExtended count(final Integer value) {
        return ((AbstractQueryBuilder<FaveGetQueryWithExtended, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("is_from_snackbar")
    public FaveGetQueryWithExtended isFromSnackbar(final Boolean value) {
        return ((AbstractQueryBuilder<FaveGetQueryWithExtended, R>)this).unsafeParam("is_from_snackbar", (boolean)value);
    }
    
    @ApiParam("fields")
    public FaveGetQueryWithExtended fields(final Fields... value) {
        return ((AbstractQueryBuilder<FaveGetQueryWithExtended, R>)this).unsafeParam("fields", (EnumParam[])value);
    }
    
    @ApiParam("fields")
    public FaveGetQueryWithExtended fields(final List<Fields> value) {
        return ((AbstractQueryBuilder<FaveGetQueryWithExtended, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected FaveGetQueryWithExtended getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
