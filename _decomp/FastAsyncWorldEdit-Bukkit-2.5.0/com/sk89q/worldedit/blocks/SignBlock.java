// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.blocks;

import java.util.Map;
import com.sk89q.jnbt.StringTag;
import com.sk89q.jnbt.Tag;
import java.util.HashMap;
import com.sk89q.jnbt.CompoundTag;
import com.sk89q.worldedit.util.gson.GsonUtil;
import com.sk89q.worldedit.world.block.BlockState;
import com.sk89q.worldedit.world.block.BaseBlock;

@Deprecated(forRemoval = true)
public class SignBlock extends BaseBlock
{
    private String[] text;
    private static String EMPTY;
    
    public SignBlock(final BlockState blockState, final String[] text) {
        super(blockState);
        if (text == null) {
            this.text = new String[] { SignBlock.EMPTY, SignBlock.EMPTY, SignBlock.EMPTY, SignBlock.EMPTY };
            return;
        }
        for (int i = 0; i < text.length; ++i) {
            if (text[i].isEmpty()) {
                text[i] = SignBlock.EMPTY;
            }
            else {
                text[i] = "{\"text\":" + GsonUtil.stringValue(text[i]);
            }
        }
        this.text = text;
    }
    
    public String[] getText() {
        return this.text;
    }
    
    public void setText(final String[] text) {
        if (text == null) {
            throw new IllegalArgumentException("Can't set null text for a sign");
        }
        this.text = text;
    }
    
    @Override
    public boolean hasNbtData() {
        return true;
    }
    
    @Override
    public String getNbtId() {
        return "minecraft:sign";
    }
    
    @Override
    public CompoundTag getNbtData() {
        final Map<String, Tag> values = new HashMap<String, Tag>();
        values.put("Text1", new StringTag(this.text[0]));
        values.put("Text2", new StringTag(this.text[1]));
        values.put("Text3", new StringTag(this.text[2]));
        values.put("Text4", new StringTag(this.text[3]));
        return new CompoundTag(values);
    }
    
    @Override
    public void setNbtData(final CompoundTag rootTag) {
        if (rootTag == null) {
            return;
        }
        final Map<String, Tag> values = rootTag.getValue();
        this.text = new String[] { SignBlock.EMPTY, SignBlock.EMPTY, SignBlock.EMPTY, SignBlock.EMPTY };
        Tag t = values.get("id");
        if (!(t instanceof StringTag) || !((StringTag)t).getValue().equals(this.getNbtId())) {
            throw new RuntimeException(String.format("'%s' tile entity expected", this.getNbtId()));
        }
        t = values.get("Text1");
        if (t instanceof final StringTag stringTag) {
            this.text[0] = stringTag.getValue();
        }
        t = values.get("Text2");
        if (t instanceof final StringTag stringTag2) {
            this.text[1] = stringTag2.getValue();
        }
        t = values.get("Text3");
        if (t instanceof final StringTag stringTag3) {
            this.text[2] = stringTag3.getValue();
        }
        t = values.get("Text4");
        if (t instanceof final StringTag stringTag4) {
            this.text[3] = stringTag4.getValue();
        }
    }
    
    static {
        SignBlock.EMPTY = "{\"text\":\"\"}";
    }
}
