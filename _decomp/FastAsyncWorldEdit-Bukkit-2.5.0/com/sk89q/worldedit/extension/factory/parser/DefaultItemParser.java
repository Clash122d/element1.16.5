// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.extension.factory.parser;

import com.sk89q.worldedit.entity.Player;
import com.sk89q.worldedit.extension.platform.Actor;
import com.sk89q.worldedit.blocks.BaseItemStack;
import com.sk89q.worldedit.util.nbt.CompoundBinaryTag;
import com.sk89q.worldedit.util.concurrency.LazyReference;
import java.io.IOException;
import com.sk89q.worldedit.util.nbt.BinaryTag;
import java.util.Map;
import com.fastasyncworldedit.core.util.NbtUtils;
import com.sk89q.worldedit.util.nbt.TagStringIO;
import com.sk89q.worldedit.extension.input.NoMatchException;
import com.sk89q.worldedit.world.item.ItemTypes;
import java.util.Locale;
import com.sk89q.worldedit.util.HandSide;
import com.sk89q.worldedit.util.formatting.text.TranslatableComponent;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.world.registry.LegacyMapper;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.extension.input.InputParseException;
import com.fastasyncworldedit.core.configuration.Caption;
import com.sk89q.worldedit.extension.input.ParserContext;
import com.sk89q.worldedit.command.util.SuggestionHelper;
import com.sk89q.worldedit.world.item.ItemType;
import java.util.stream.Stream;
import com.sk89q.worldedit.WorldEdit;
import com.sk89q.worldedit.blocks.BaseItem;
import com.sk89q.worldedit.internal.registry.InputParser;

public class DefaultItemParser extends InputParser<BaseItem>
{
    public DefaultItemParser(final WorldEdit worldEdit) {
        super(worldEdit);
    }
    
    @Override
    public Stream<String> getSuggestions(final String input) {
        return SuggestionHelper.getNamespacedRegistrySuggestions(ItemType.REGISTRY, input);
    }
    
    @Override
    public BaseItem parseFromInput(final String input, final ParserContext context) throws InputParseException {
        CompoundBinaryTag itemNbtData = null;
        BaseItem item = null;
        if (context.isTryingLegacy()) {
            try {
                final String[] split = input.split(":");
                if (split.length == 0) {
                    throw new InputParseException(Caption.of("worldedit.error.parser.invalid-colon", new Object[0]));
                }
                ItemType itemType;
                if (split.length == 1) {
                    itemType = LegacyMapper.getInstance().getItemFromLegacy(Integer.parseInt(split[0]));
                }
                else {
                    itemType = LegacyMapper.getInstance().getItemFromLegacy(Integer.parseInt(split[0]), Integer.parseInt(split[1]));
                }
                if (itemType != null) {
                    item = new BaseItem(itemType);
                }
            }
            catch (final NumberFormatException ex) {}
        }
        if (item == null) {
            String nbtString = null;
            final int nbtStart = input.indexOf(123);
            String typeString;
            if (nbtStart == -1) {
                typeString = input;
            }
            else {
                typeString = input.substring(0, nbtStart);
                if (nbtStart + 1 >= input.length()) {
                    throw new InputParseException(TranslatableComponent.of("worldedit.error.parser.hanging-lbracket", TextComponent.of(nbtStart)));
                }
                final int stateEnd = input.lastIndexOf(125);
                if (stateEnd < 0) {
                    throw new InputParseException(TranslatableComponent.of("worldedit.error.parser.missing-rbracket"));
                }
                nbtString = input.substring(nbtStart);
            }
            ItemType itemType;
            if ("hand".equalsIgnoreCase(typeString) || "h".equalsIgnoreCase(typeString)) {
                final BaseItemStack heldItem = this.getItemInHand(context.requireActor(), HandSide.MAIN_HAND);
                itemType = heldItem.getType();
                itemNbtData = heldItem.getNbt();
            }
            else if ("offhand".equalsIgnoreCase(typeString) || "oh".equalsIgnoreCase(typeString)) {
                final BaseItemStack heldItem = this.getItemInHand(context.requireActor(), HandSide.OFF_HAND);
                itemType = heldItem.getType();
                itemNbtData = heldItem.getNbt();
            }
            else {
                itemType = ItemTypes.get(typeString.toLowerCase(Locale.ROOT));
            }
            if (itemType == null) {
                throw new NoMatchException(TranslatableComponent.of("worldedit.error.unknown-item", TextComponent.of(input)));
            }
            if (nbtString != null) {
                try {
                    final CompoundBinaryTag otherTag = TagStringIO.get().asCompound(nbtString);
                    if (itemNbtData == null) {
                        itemNbtData = otherTag;
                    }
                    else {
                        itemNbtData.put(NbtUtils.getCompoundBinaryTagValues(otherTag));
                    }
                }
                catch (final IOException e) {
                    throw new NoMatchException(TranslatableComponent.of("worldedit.error.invalid-nbt", TextComponent.of(input), TextComponent.of(e.getMessage())));
                }
            }
            item = new BaseItem(itemType, (itemNbtData == null) ? null : LazyReference.computed(itemNbtData));
        }
        return item;
    }
    
    private BaseItemStack getItemInHand(final Actor actor, final HandSide handSide) throws InputParseException {
        if (actor instanceof final Player player) {
            return player.getItemInHand(handSide);
        }
        throw new InputParseException(Caption.of("worldedit.error.parser.player-only", TextComponent.of((handSide == HandSide.MAIN_HAND) ? "hand" : "offhand")));
    }
}
