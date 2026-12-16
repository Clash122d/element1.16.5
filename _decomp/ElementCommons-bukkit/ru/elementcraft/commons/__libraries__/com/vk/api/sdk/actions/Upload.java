// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.actions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.upload.UploadVideoStoryQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.upload.UploadPhotoStoryQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.upload.UploadDocQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.upload.UploadAppImageQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.upload.UploadVideoExternalQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.upload.UploadVideoQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.upload.UploadPhotoWallQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.upload.UploadPhotoOwnerCoverQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.upload.UploadPhotoOwnerQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.upload.UploadPhotoMessageQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.upload.UploadPhotoMarketQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.upload.UploadPhotoMarketAlbumQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.upload.UploadPhotoStringQuery;
import java.util.Map;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.upload.UploadPhotoQuery;
import java.io.File;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractAction;

public class Upload extends AbstractAction
{
    public Upload(final VkApiClient client) {
        super(client);
    }
    
    public UploadPhotoQuery photo(final String uploadUrl, final File file) {
        return new UploadPhotoQuery(this.getClient(), uploadUrl, Collections.singletonMap("photo", file));
    }
    
    public UploadPhotoQuery photo(final String uploadUrl, final Map<String, File> files) {
        return new UploadPhotoQuery(this.getClient(), uploadUrl, files);
    }
    
    public UploadPhotoStringQuery photoAsString(final String uploadUrl, final File file) {
        return new UploadPhotoStringQuery(this.getClient(), uploadUrl, Collections.singletonMap("photo", file));
    }
    
    public UploadPhotoStringQuery photoAsString(final String uploadUrl, final Map<String, File> files) {
        return new UploadPhotoStringQuery(this.getClient(), uploadUrl, files);
    }
    
    public UploadPhotoMarketAlbumQuery photoMarketAlbum(final String uploadUrl, final File file) {
        return new UploadPhotoMarketAlbumQuery(this.getClient(), uploadUrl, Collections.singletonMap("photo", file));
    }
    
    public UploadPhotoMarketAlbumQuery photoMarketAlbum(final String uploadUrl, final Map<String, File> files) {
        return new UploadPhotoMarketAlbumQuery(this.getClient(), uploadUrl, files);
    }
    
    public UploadPhotoMarketQuery photoMarket(final String uploadUrl, final File file) {
        return new UploadPhotoMarketQuery(this.getClient(), uploadUrl, Collections.singletonMap("photo", file));
    }
    
    public UploadPhotoMarketQuery photoMarket(final String uploadUrl, final Map<String, File> files) {
        return new UploadPhotoMarketQuery(this.getClient(), uploadUrl, files);
    }
    
    public UploadPhotoMessageQuery photoMessage(final String uploadUrl, final File file) {
        return new UploadPhotoMessageQuery(this.getClient(), uploadUrl, Collections.singletonMap("photo", file));
    }
    
    public UploadPhotoMessageQuery photoMessage(final String uploadUrl, final Map<String, File> files) {
        return new UploadPhotoMessageQuery(this.getClient(), uploadUrl, files);
    }
    
    public UploadPhotoOwnerQuery photoOwner(final String uploadUrl, final File file) {
        return new UploadPhotoOwnerQuery(this.getClient(), uploadUrl, Collections.singletonMap("photo", file));
    }
    
    public UploadPhotoOwnerQuery photoOwner(final String uploadUrl, final Map<String, File> files) {
        return new UploadPhotoOwnerQuery(this.getClient(), uploadUrl, files);
    }
    
    public UploadPhotoOwnerCoverQuery photoOwnerCover(final String uploadUrl, final File file) {
        return new UploadPhotoOwnerCoverQuery(this.getClient(), uploadUrl, Collections.singletonMap("photo", file));
    }
    
    public UploadPhotoOwnerCoverQuery photoOwnerCover(final String uploadUrl, final Map<String, File> files) {
        return new UploadPhotoOwnerCoverQuery(this.getClient(), uploadUrl, files);
    }
    
    public UploadPhotoWallQuery photoWall(final String uploadUrl, final File file) {
        return new UploadPhotoWallQuery(this.getClient(), uploadUrl, Collections.singletonMap("photo", file));
    }
    
    public UploadPhotoWallQuery photoWall(final String uploadUrl, final Map<String, File> files) {
        return new UploadPhotoWallQuery(this.getClient(), uploadUrl, files);
    }
    
    public UploadVideoQuery video(final String uploadUrl) {
        return new UploadVideoQuery(this.getClient(), uploadUrl, null);
    }
    
    public UploadVideoQuery video(final String uploadUrl, final File file) {
        if (file != null) {
            return new UploadVideoQuery(this.getClient(), uploadUrl, Collections.singletonMap("video_file", file));
        }
        return this.video(uploadUrl);
    }
    
    public UploadVideoQuery video(final String uploadUrl, final Map<String, File> files) {
        return new UploadVideoQuery(this.getClient(), uploadUrl, files);
    }
    
    public UploadVideoExternalQuery videoExternal(final String uploadUrl) {
        return new UploadVideoExternalQuery(this.getClient(), uploadUrl);
    }
    
    public UploadAppImageQuery appImage(final String uploadUrl, final File file) {
        return new UploadAppImageQuery(this.getClient(), uploadUrl, Collections.singletonMap("image", file));
    }
    
    public UploadAppImageQuery appImage(final String uploadUrl, final Map<String, File> files) {
        return new UploadAppImageQuery(this.getClient(), uploadUrl, files);
    }
    
    public UploadDocQuery doc(final String uploadUrl, final File file) {
        return new UploadDocQuery(this.getClient(), uploadUrl, Collections.singletonMap("file", file));
    }
    
    public UploadDocQuery doc(final String uploadUrl, final Map<String, File> files) {
        return new UploadDocQuery(this.getClient(), uploadUrl, files);
    }
    
    public UploadPhotoStoryQuery photoStory(final String uploadUrl, final File file) {
        return new UploadPhotoStoryQuery(this.getClient(), uploadUrl, Collections.singletonMap("file", file));
    }
    
    public UploadPhotoStoryQuery photoStory(final String uploadUrl, final Map<String, File> files) {
        return new UploadPhotoStoryQuery(this.getClient(), uploadUrl, files);
    }
    
    public UploadVideoStoryQuery videoStory(final String uploadUrl, final File file) {
        return new UploadVideoStoryQuery(this.getClient(), uploadUrl, Collections.singletonMap("video_file", file));
    }
    
    public UploadVideoStoryQuery videoStory(final String uploadUrl, final Map<String, File> files) {
        return new UploadVideoStoryQuery(this.getClient(), uploadUrl, files);
    }
}
