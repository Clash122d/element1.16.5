// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.request;

import java.io.Serializable;

public class InlineQueryResultCachedSticker extends InlineQueryResult<InlineQueryResultCachedSticker> implements Serializable
{
    private static final long serialVersionUID = 0L;
    private String sticker_file_id;
    
    public InlineQueryResultCachedSticker(final String id, final String fileId) {
        super("sticker", id);
        this.sticker_file_id = fileId;
    }
}
