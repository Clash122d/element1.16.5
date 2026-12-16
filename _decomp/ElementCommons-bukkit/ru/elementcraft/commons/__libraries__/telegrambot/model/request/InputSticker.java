// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.request;

import java.util.Arrays;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.telegrambot.AttachName;
import ru.elementcraft.commons.__libraries__.telegrambot.model.Sticker;
import ru.elementcraft.commons.__libraries__.telegrambot.model.MaskPosition;
import java.io.Serializable;

public class InputSticker implements Serializable
{
    private static final long serialVersionUID = 0L;
    private String sticker;
    private String[] emoji_list;
    private MaskPosition mask_position;
    private String[] keywords;
    private Sticker.Format format;
    private transient String attachName;
    private transient Object attach;
    
    public InputSticker(final Object sticker, final Sticker.Format format, final String[] emojiList) {
        this.format = format;
        this.emoji_list = emojiList;
        if (sticker instanceof String) {
            this.sticker = (String)sticker;
        }
        else {
            this.attach = sticker;
            this.attachName = AttachName.next();
            this.sticker = "attach://" + this.attachName;
        }
    }
    
    public String getAttachName() {
        return this.attachName;
    }
    
    public Object getAttachment() {
        return this.attach;
    }
    
    public InputSticker maskPosition(final MaskPosition maskPosition) {
        this.mask_position = maskPosition;
        return this;
    }
    
    public InputSticker keywords(final String[] keywords) {
        this.keywords = keywords;
        return this;
    }
    
    public InputSticker format(final Sticker.Format format) {
        this.format = format;
        return this;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof InputSticker)) {
            return false;
        }
        final InputSticker that = (InputSticker)o;
        return Objects.equals(this.sticker, that.sticker) && Arrays.equals(this.emoji_list, that.emoji_list) && Objects.equals(this.mask_position, that.mask_position) && Arrays.equals(this.keywords, that.keywords) && Objects.equals(this.format, that.format) && Objects.equals(this.attachName, that.attachName) && Objects.equals(this.attach, that.attach);
    }
    
    @Override
    public int hashCode() {
        int result = Objects.hash(this.sticker, this.mask_position, this.format, this.attachName, this.attach);
        result = 31 * result + Arrays.hashCode(this.emoji_list);
        result = 31 * result + Arrays.hashCode(this.keywords);
        return result;
    }
    
    @Override
    public String toString() {
        return "InputSticker{sticker='" + this.sticker + '\'' + ", emoji_list=" + Arrays.toString(this.emoji_list) + ", mask_position=" + this.mask_position + ", keywords=" + Arrays.toString(this.keywords) + ", format=" + this.format + ", attachName='" + this.attachName + '\'' + ", attach=" + this.attach + '}';
    }
}
