// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client;

import java.util.Map;

public class ClientResponse extends ClientResponseTypeable<String>
{
    public ClientResponse(final int statusCode, final String content, final Map<String, String> headers) {
        super(statusCode, content, headers);
    }
}
