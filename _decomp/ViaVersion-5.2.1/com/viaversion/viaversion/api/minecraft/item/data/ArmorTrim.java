// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.minecraft.item.data;

import io.netty.buffer.ByteBuf;
import com.viaversion.viaversion.libs.fastutil.ints.Int2IntFunction;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.minecraft.Holder;

record ArmorTrim(Holder<ArmorTrimMaterial> material, Holder<ArmorTrimPattern> pattern, boolean showInTooltip) {
    public static final Type<ArmorTrim> TYPE1_20_5;
    public static final Type<ArmorTrim> TYPE1_21_2;
    public static final Type<ArmorTrim> TYPE1_21_4;
    
    public ArmorTrim rewrite(final Int2IntFunction idRewriteFunction) {
        Holder<ArmorTrimMaterial> material = this.material;
        if (material.isDirect()) {
            material = Holder.of(material.value().rewrite(idRewriteFunction));
        }
        Holder<ArmorTrimPattern> pattern = this.pattern;
        if (pattern.isDirect()) {
            pattern = Holder.of(pattern.value().rewrite(idRewriteFunction));
        }
        return new ArmorTrim(material, pattern, this.showInTooltip);
    }
    
    static {
        TYPE1_20_5 = new Type<ArmorTrim>() {
            @Override
            public ArmorTrim read(final ByteBuf buffer) {
                final Holder<ArmorTrimMaterial> material = ArmorTrimMaterial.TYPE1_20_5.read(buffer);
                final Holder<ArmorTrimPattern> pattern = ArmorTrimPattern.TYPE.read(buffer);
                final boolean showInTooltip = buffer.readBoolean();
                return new ArmorTrim(material, pattern, showInTooltip);
            }
            
            @Override
            public void write(final ByteBuf buffer, final ArmorTrim value) {
                ArmorTrimMaterial.TYPE1_20_5.write(buffer, value.material);
                ArmorTrimPattern.TYPE.write(buffer, value.pattern);
                buffer.writeBoolean(value.showInTooltip);
            }
        };
        TYPE1_21_2 = new Type<ArmorTrim>() {
            @Override
            public ArmorTrim read(final ByteBuf buffer) {
                final Holder<ArmorTrimMaterial> material = ArmorTrimMaterial.TYPE1_21_2.read(buffer);
                final Holder<ArmorTrimPattern> pattern = ArmorTrimPattern.TYPE.read(buffer);
                final boolean showInTooltip = buffer.readBoolean();
                return new ArmorTrim(material, pattern, showInTooltip);
            }
            
            @Override
            public void write(final ByteBuf buffer, final ArmorTrim value) {
                ArmorTrimMaterial.TYPE1_21_2.write(buffer, value.material);
                ArmorTrimPattern.TYPE.write(buffer, value.pattern);
                buffer.writeBoolean(value.showInTooltip);
            }
        };
        TYPE1_21_4 = new Type<ArmorTrim>() {
            @Override
            public ArmorTrim read(final ByteBuf buffer) {
                final Holder<ArmorTrimMaterial> material = ArmorTrimMaterial.TYPE1_21_4.read(buffer);
                final Holder<ArmorTrimPattern> pattern = ArmorTrimPattern.TYPE.read(buffer);
                final boolean showInTooltip = buffer.readBoolean();
                return new ArmorTrim(material, pattern, showInTooltip);
            }
            
            @Override
            public void write(final ByteBuf buffer, final ArmorTrim value) {
                ArmorTrimMaterial.TYPE1_21_4.write(buffer, value.material);
                ArmorTrimPattern.TYPE.write(buffer, value.pattern);
                buffer.writeBoolean(value.showInTooltip);
            }
        };
    }
}
