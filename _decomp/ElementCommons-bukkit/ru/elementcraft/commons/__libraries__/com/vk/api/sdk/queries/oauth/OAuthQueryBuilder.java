// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.oauth;

import org.slf4j.LoggerFactory;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions.ApiException;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions.OAuthException;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonSyntaxException;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions.ClientException;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonElement;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.oauth.Error;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonParser;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonObject;
import java.io.Reader;
import ru.elementcraft.commons.__libraries__.com.google.gson.stream.JsonReader;
import java.io.StringReader;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import org.slf4j.Logger;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public abstract class OAuthQueryBuilder<T, R> extends AbstractQueryBuilder<T, R>
{
    private static final Logger LOG;
    
    public OAuthQueryBuilder(final VkApiClient client, final String endpoint, final String method, final Type type) {
        super(client, endpoint, method, type);
    }
    
    @Override
    public R execute() throws ApiException, ClientException {
        final String textResponse = this.executeAsString();
        final JsonReader jsonReader = new JsonReader(new StringReader(textResponse));
        final JsonObject json = (JsonObject)new JsonParser().parse(jsonReader);
        if (json.has("error")) {
            Error error;
            try {
                error = this.getGson().fromJson(json, Error.class);
            }
            catch (final JsonSyntaxException e) {
                OAuthQueryBuilder.LOG.error("Invalid JSON: " + textResponse, (Throwable)e);
                throw new ClientException("Can't parse json response");
            }
            final ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error errorExc = new ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error().setErrorCode(OAuthException.ERROR_CODE).setErrorText(error.getErrorDescription()).setErrorMsg("");
            final OAuthException exception = new OAuthException(errorExc, error.getRedirectUri());
            OAuthQueryBuilder.LOG.error("API error", (Throwable)exception);
            throw exception;
        }
        try {
            return this.getGson().fromJson(json, this.getResponseClass());
        }
        catch (final JsonSyntaxException e2) {
            OAuthQueryBuilder.LOG.error("Invalid JSON: " + textResponse, (Throwable)e2);
            throw new ClientException("Can't parse json response");
        }
    }
    
    static {
        LOG = LoggerFactory.getLogger((Class)OAuthQueryBuilder.class);
    }
}
