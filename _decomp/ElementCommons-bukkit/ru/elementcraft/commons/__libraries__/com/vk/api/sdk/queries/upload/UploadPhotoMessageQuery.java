// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.upload;

import java.lang.reflect.Type;
import java.io.File;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.photos.responses.MessageUploadResponse;

public class UploadPhotoMessageQuery extends UploadQueryBuilder<UploadPhotoMessageQuery, MessageUploadResponse>
{
    public UploadPhotoMessageQuery(final VkApiClient client, final String uploadUrl, final Map<String, File> files) {
        super(client, uploadUrl, files, MessageUploadResponse.class);
    }
    
    @Override
    protected UploadPhotoMessageQuery getThis() {
        return this;
    }
}
