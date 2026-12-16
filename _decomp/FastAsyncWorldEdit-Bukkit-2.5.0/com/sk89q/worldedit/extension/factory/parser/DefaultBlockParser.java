// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.extension.factory.parser;

import com.sk89q.worldedit.world.block.BlockStateHolder;
import com.sk89q.worldedit.world.entity.EntityType;
import com.fastasyncworldedit.core.limit.FaweLimit;
import com.sk89q.worldedit.blocks.BaseItem;
import com.sk89q.worldedit.extent.inventory.BlockBag;
import com.sk89q.worldedit.world.World;
import com.sk89q.jnbt.CompoundTag;
import com.sk89q.worldedit.world.block.BlockState;
import com.sk89q.worldedit.blocks.SkullBlock;
import com.sk89q.worldedit.extension.platform.Capability;
import com.sk89q.worldedit.blocks.MobSpawnerBlock;
import com.sk89q.worldedit.world.entity.EntityTypes;
import com.sk89q.worldedit.blocks.SignBlock;
import com.sk89q.worldedit.world.block.BlockCategories;
import com.fastasyncworldedit.core.world.block.BlanketBaseBlock;
import com.fastasyncworldedit.core.jnbt.NBTException;
import com.fastasyncworldedit.core.jnbt.JSON2NBT;
import com.fastasyncworldedit.core.util.StringMan;
import com.sk89q.worldedit.world.block.FuzzyBlockState;
import com.fastasyncworldedit.core.extent.inventory.SlottableBlockBag;
import com.sk89q.worldedit.IncompleteRegionException;
import com.sk89q.worldedit.math.BlockVector3;
import com.fastasyncworldedit.core.util.MathMan;
import com.sk89q.worldedit.world.registry.LegacyMapper;
import com.sk89q.worldedit.command.util.SuggestionHelper;
import java.util.stream.Stream;
import java.util.Iterator;
import com.fastasyncworldedit.core.limit.PropertyRemap;
import com.sk89q.worldedit.extension.input.NoMatchException;
import com.google.common.collect.Maps;
import com.sk89q.worldedit.extension.input.DisallowedUsageException;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Arrays;
import java.util.Set;
import java.util.HashMap;
import com.sk89q.worldedit.registry.state.Property;
import java.util.Map;
import com.sk89q.worldedit.world.block.BlockType;
import com.sk89q.worldedit.world.block.BlockTypes;
import java.util.Locale;
import com.sk89q.worldedit.extension.input.ParserContext;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.fastasyncworldedit.core.configuration.Caption;
import com.sk89q.worldedit.NotABlockException;
import com.sk89q.worldedit.extension.input.InputParseException;
import com.sk89q.worldedit.entity.Player;
import com.sk89q.worldedit.util.HandSide;
import com.sk89q.worldedit.extension.platform.Actor;
import com.sk89q.worldedit.WorldEdit;
import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.worldedit.internal.registry.InputParser;

public class DefaultBlockParser extends InputParser<BaseBlock>
{
    private static final String[] EMPTY_STRING_ARRAY;
    
    public DefaultBlockParser(final WorldEdit worldEdit) {
        super(worldEdit);
    }
    
    private static BaseBlock getBlockInHand(final Actor actor, final HandSide handSide) throws InputParseException {
        if (actor instanceof final Player player) {
            try {
                return player.getBlockInHand(handSide);
            }
            catch (final NotABlockException e) {
                throw new InputParseException(e.getRichMessage());
            }
            catch (final WorldEditException e2) {
                throw new InputParseException(Caption.of("worldedit.error.unknown", e2.getRichMessage()), e2);
            }
        }
        throw new InputParseException(Caption.of("worldedit.error.parser.player-only", TextComponent.of((handSide == HandSide.MAIN_HAND) ? "hand" : "offhand")));
    }
    
    @Override
    public BaseBlock parseFromInput(String input, final ParserContext context) throws InputParseException {
        final String originalInput = input;
        input = input.replace(";", "|");
        Exception suppressed = null;
        try {
            final BaseBlock modified = this.parseLogic(input, context);
            if (modified != null) {
                return modified;
            }
        }
        catch (final Exception e) {
            suppressed = e;
        }
        try {
            return this.parseLogic(originalInput, context);
        }
        catch (final Exception e) {
            if (suppressed != null) {
                e.addSuppressed(suppressed);
            }
            throw e;
        }
    }
    
    private String woolMapper(final String string) {
        final String lowerCase = string.toLowerCase(Locale.ROOT);
        switch (lowerCase) {
            case "white": {
                return BlockTypes.WHITE_WOOL.getId();
            }
            case "black": {
                return BlockTypes.BLACK_WOOL.getId();
            }
            case "blue": {
                return BlockTypes.BLUE_WOOL.getId();
            }
            case "brown": {
                return BlockTypes.BROWN_WOOL.getId();
            }
            case "cyan": {
                return BlockTypes.CYAN_WOOL.getId();
            }
            case "gray":
            case "grey": {
                return BlockTypes.GRAY_WOOL.getId();
            }
            case "green": {
                return BlockTypes.GREEN_WOOL.getId();
            }
            case "light_blue":
            case "lightblue": {
                return BlockTypes.LIGHT_BLUE_WOOL.getId();
            }
            case "light_gray":
            case "light_grey":
            case "lightgray":
            case "lightgrey": {
                return BlockTypes.LIGHT_GRAY_WOOL.getId();
            }
            case "lime": {
                return BlockTypes.LIME_WOOL.getId();
            }
            case "magenta": {
                return BlockTypes.MAGENTA_WOOL.getId();
            }
            case "orange": {
                return BlockTypes.ORANGE_WOOL.getId();
            }
            case "pink": {
                return BlockTypes.PINK_WOOL.getId();
            }
            case "purple": {
                return BlockTypes.PURPLE_WOOL.getId();
            }
            case "yellow": {
                return BlockTypes.YELLOW_WOOL.getId();
            }
            case "red": {
                return BlockTypes.RED_WOOL.getId();
            }
            default: {
                return string;
            }
        }
    }
    
    public static Map<Property<?>, Object> parseProperties(final BlockType type, final String[] stateProperties, final ParserContext context, final boolean nullNotError) throws NoMatchException {
        final Map<Property<?>, Object> blockStates = new HashMap<Property<?>, Object>();
        if (context != null && context.getActor() != null && !context.getActor().getLimit().isUnlimited()) {
            for (final String input : context.getActor().getLimit().DISALLOWED_BLOCKS) {
                if (input.indexOf(91) == -1 && input.indexOf(93) == -1) {
                    continue;
                }
                if (!type.getId().equalsIgnoreCase(input.substring(0, input.indexOf(91)))) {
                    continue;
                }
                final String[] properties = input.substring(input.indexOf(91) + 1, input.indexOf(93)).split(",");
                final Set<String> blocked = Arrays.stream(properties).filter(s -> {
                    final int length2 = stateProperties.length;
                    int j = 0;
                    while (j < length2) {
                        final String in = stateProperties[j];
                        if (in.equalsIgnoreCase(s)) {
                            return true;
                        }
                        else {
                            ++j;
                        }
                    }
                    return false;
                }).collect((Collector<? super String, ?, Set<String>>)Collectors.toSet());
                if (!blocked.isEmpty()) {
                    throw new DisallowedUsageException(Caption.of("fawe.error.limit.disallowed-block", TextComponent.of(input)));
                }
            }
        }
        if (stateProperties.length > 0) {
            for (String parseableData : stateProperties) {
                try {
                    final String[] parts = parseableData.split("=");
                    if (parts.length != 2) {
                        if (nullNotError) {
                            return null;
                        }
                        throw new InputParseException(Caption.of("worldedit.error.parser.bad-state-format", TextComponent.of(parseableData)));
                    }
                    else {
                        final Property<Object> propertyKey = (Property<Object>)type.getPropertyMap().get(parts[0]);
                        if (propertyKey == null) {
                            if (context == null || context.getActor() == null) {
                                WorldEdit.logger.debug("Unknown property " + parts[0] + " for block " + type.getId());
                                return Maps.newHashMap();
                            }
                            if (nullNotError) {
                                return null;
                            }
                            throw new NoMatchException(Caption.of("worldedit.error.parser.unknown-property", TextComponent.of(parts[0]), TextComponent.of(type.getId())));
                        }
                        else if (blockStates.containsKey(propertyKey)) {
                            if (nullNotError) {
                                return null;
                            }
                            throw new InputParseException(Caption.of("worldedit.error.parser.duplicate-property", TextComponent.of(parts[0])));
                        }
                        else {
                            Object value;
                            try {
                                value = propertyKey.getValueFor(parts[1]);
                            }
                            catch (final IllegalArgumentException e) {
                                if (nullNotError) {
                                    return null;
                                }
                                throw new NoMatchException(Caption.of("worldedit.error.parser.unknown-value", TextComponent.of(parts[1]), TextComponent.of(propertyKey.getName())));
                            }
                            if (context != null && context.getActor() != null && !context.getActor().getLimit().isUnlimited() && context.getActor().getLimit().REMAP_PROPERTIES != null && !context.getActor().getLimit().REMAP_PROPERTIES.isEmpty()) {
                                for (final PropertyRemap remap : context.getActor().getLimit().REMAP_PROPERTIES) {
                                    final Object newValue = remap.apply(type, value);
                                    if (newValue != value) {
                                        value = newValue;
                                        break;
                                    }
                                }
                            }
                            blockStates.put(propertyKey, value);
                        }
                    }
                }
                catch (final NoMatchException | DisallowedUsageException e2) {
                    throw e2;
                }
                catch (final Exception e3) {
                    if (nullNotError) {
                        return null;
                    }
                    throw new InputParseException(Caption.of("worldedit.error.parser.bad-state-format", TextComponent.of(parseableData)));
                }
            }
        }
        return blockStates;
    }
    
    @Override
    public Stream<String> getSuggestions(final String input) {
        final int idx = input.lastIndexOf(91);
        if (idx < 0) {
            return SuggestionHelper.getNamespacedRegistrySuggestions(BlockType.REGISTRY, input);
        }
        final String blockType = input.substring(0, idx);
        final BlockType type = BlockTypes.get(blockType.toLowerCase(Locale.ROOT));
        if (type == null) {
            return Stream.empty();
        }
        final String props = input.substring(idx + 1);
        if (props.isEmpty()) {
            return type.getProperties().stream().map(p -> input + p.getName());
        }
        return SuggestionHelper.getBlockPropertySuggestions(blockType, props);
    }
    
    private BaseBlock parseLogic(final String input, final ParserContext context) throws InputParseException {
        final String[] blockAndExtraData = input.trim().split("\\|");
        blockAndExtraData[0] = this.woolMapper(blockAndExtraData[0]);
        final Map<Property<?>, Object> blockStates = new HashMap<Property<?>, Object>();
        BlockState state = null;
        if (context.isTryingLegacy()) {
            try {
                final String[] split = blockAndExtraData[0].split(":", 2);
                if (split.length == 0) {
                    throw new InputParseException(Caption.of("worldedit.error.parser.invalid-colon", new Object[0]));
                }
                if (split.length == 1) {
                    state = LegacyMapper.getInstance().getBlockFromLegacy(Integer.parseInt(split[0]));
                }
                else if (MathMan.isInteger(split[0])) {
                    final int id = Integer.parseInt(split[0]);
                    final int data = Integer.parseInt(split[1]);
                    if (data < 0 || data >= 16) {
                        throw new InputParseException(Caption.of("fawe.error.parser.invalid-data", TextComponent.of(data)));
                    }
                    state = LegacyMapper.getInstance().getBlockFromLegacy(id, data);
                }
                else {
                    final BlockType type = BlockTypes.get(split[0].toLowerCase(Locale.ROOT));
                    if (type != null) {
                        final int data = Integer.parseInt(split[1]);
                        if (data < 0 || data >= 16) {
                            throw new InputParseException(Caption.of("fawe.error.parser.invalid-data", TextComponent.of(data)));
                        }
                        state = LegacyMapper.getInstance().getBlockFromLegacy(type.getLegacyCombinedId() >> 4, data);
                    }
                }
            }
            catch (final NumberFormatException ex) {}
        }
        CompoundTag nbt = null;
        if (state == null) {
            String stateString = null;
            final int stateStart = blockAndExtraData[0].indexOf(91);
            String typeString;
            if (stateStart == -1) {
                typeString = blockAndExtraData[0];
            }
            else {
                typeString = blockAndExtraData[0].substring(0, stateStart);
                if (stateStart + 1 >= blockAndExtraData[0].length()) {
                    throw new InputParseException(Caption.of("worldedit.error.parser.hanging-lbracket", TextComponent.of(stateStart)));
                }
                final int stateEnd = blockAndExtraData[0].lastIndexOf(93);
                if (stateEnd < 0) {
                    throw new InputParseException(Caption.of("worldedit.error.parser.missing-rbracket", new Object[0]));
                }
                stateString = blockAndExtraData[0].substring(stateStart + 1, blockAndExtraData[0].length() - 1);
            }
            String[] stateProperties = DefaultBlockParser.EMPTY_STRING_ARRAY;
            if (stateString != null) {
                stateProperties = stateString.split(",");
            }
            if (typeString.isEmpty()) {
                throw new InputParseException(Caption.of("worldedit.error.parser.bad-state-format", TextComponent.of(blockAndExtraData[0])));
            }
            if ("hand".equalsIgnoreCase(typeString) || "h".equalsIgnoreCase(typeString)) {
                final BaseBlock blockInHand = getBlockInHand(context.requireActor(), HandSide.MAIN_HAND);
                state = blockInHand.toBlockState();
                nbt = blockInHand.getNbtData();
            }
            else if ("offhand".equalsIgnoreCase(typeString) || "oh".equalsIgnoreCase(typeString)) {
                final BaseBlock blockInHand = getBlockInHand(context.requireActor(), HandSide.OFF_HAND);
                state = blockInHand.toBlockState();
                nbt = blockInHand.getNbtData();
            }
            else if (typeString.matches("pos[0-9]+")) {
                final int index = Integer.parseInt(typeString.replaceAll("[a-z]+", ""));
                final World world = context.requireWorld();
                BlockVector3 primaryPosition;
                try {
                    primaryPosition = context.requireSession().getRegionSelector(world).getVertices().get(index - 1);
                }
                catch (final IncompleteRegionException e) {
                    throw new InputParseException(Caption.of("worldedit.error.incomplete-region", new Object[0]));
                }
                state = world.getBlock(primaryPosition);
                nbt = state.getNbtData();
            }
            else if (typeString.matches("slot[0-9]+")) {
                final int slot = Integer.parseInt(typeString.substring(4)) - 1;
                final Actor actor = context.requireActor();
                if (!(actor instanceof Player)) {
                    throw new InputParseException(Caption.of("worldedit.command.player-only", new Object[0]));
                }
                final Player player = (Player)actor;
                final BlockBag bag = player.getInventoryBlockBag();
                if (!(bag instanceof SlottableBlockBag)) {
                    throw new InputParseException(Caption.of("fawe.error.unsupported", new Object[0]));
                }
                final SlottableBlockBag slottable = (SlottableBlockBag)bag;
                final BaseItem item = slottable.getItem(slot);
                if (!item.getType().hasBlockType()) {
                    throw new InputParseException(Caption.of("worldedit.error.not-a-block", new Object[0]));
                }
                state = item.getType().getBlockType().getDefaultState();
                nbt = item.getNbtData();
            }
            else {
                final BlockType type2 = BlockTypes.parse(typeString.toLowerCase(Locale.ROOT), context);
                if (type2 != null) {
                    state = type2.getDefaultState();
                }
                if (state == null) {
                    throw new NoMatchException(Caption.of("fawe.error.invalid-block-type", TextComponent.of(input)));
                }
            }
            blockStates.putAll(parseProperties(state.getBlockType(), stateProperties, context, false));
            if (context.isPreferringWildcard()) {
                if (stateString == null || stateString.isEmpty()) {
                    state = new FuzzyBlockState(state);
                }
                else {
                    final FuzzyBlockState.Builder fuzzyBuilder = FuzzyBlockState.builder();
                    fuzzyBuilder.type(state.getBlockType());
                    for (final Map.Entry<Property<?>, Object> blockState : blockStates.entrySet()) {
                        final Property<Object> objProp = blockState.getKey();
                        fuzzyBuilder.withProperty(objProp, blockState.getValue());
                    }
                    state = fuzzyBuilder.build();
                }
            }
            else {
                for (final Map.Entry<Property<?>, Object> blockState2 : blockStates.entrySet()) {
                    final Property<Object> objProp2 = blockState2.getKey();
                    state = state.with(objProp2, blockState2.getValue());
                }
            }
        }
        if (state == null) {
            throw new NoMatchException(Caption.of("worldedit.error.unknown-block", TextComponent.of(input)));
        }
        if (blockAndExtraData.length > 1 && blockAndExtraData[1].startsWith("{")) {
            final String joined = StringMan.join(Arrays.copyOfRange(blockAndExtraData, 1, blockAndExtraData.length), "|");
            try {
                nbt = JSON2NBT.getTagFromJson(joined);
            }
            catch (final NBTException e2) {
                throw new NoMatchException(TextComponent.of(e2.getMessage()));
            }
        }
        final BlockType blockType = state.getBlockType();
        if (context.isRestricted()) {
            final Actor actor2 = context.requireActor();
            if (actor2 != null) {
                if (!actor2.hasPermission("worldedit.anyblock") && this.worldEdit.getConfiguration().disallowedBlocks.contains(blockType.getId().toLowerCase(Locale.ROOT))) {
                    throw new DisallowedUsageException(Caption.of("worldedit.error.disallowed-block", TextComponent.of(blockType.getId())));
                }
                final FaweLimit limit = actor2.getLimit();
                if (!limit.isUnlimited() && limit.DISALLOWED_BLOCKS.contains(blockType.getId().toLowerCase(Locale.ROOT))) {
                    throw new DisallowedUsageException(Caption.of("fawe.error.limit.disallowed-block", TextComponent.of(blockType.getId())));
                }
            }
        }
        if (nbt != null) {
            final BaseBlock result = (blockStates.size() > 0) ? state.toBaseBlock(nbt) : new BlanketBaseBlock(state, nbt);
            return this.validate(context, result);
        }
        if (blockType == BlockTypes.SIGN || blockType == BlockTypes.WALL_SIGN || BlockCategories.SIGNS.contains(blockType)) {
            final String[] text = { (blockAndExtraData.length > 1) ? blockAndExtraData[1] : "", (blockAndExtraData.length > 2) ? blockAndExtraData[2] : "", (blockAndExtraData.length > 3) ? blockAndExtraData[3] : "", (blockAndExtraData.length > 4) ? blockAndExtraData[4] : "" };
            return this.validate(context, new SignBlock(state, text));
        }
        if (blockType == BlockTypes.SPAWNER) {
            if (blockAndExtraData.length <= 1) {
                return this.validate(context, new MobSpawnerBlock(state, EntityTypes.PIG.getId()));
            }
            String mobName = blockAndExtraData[1];
            final EntityType ent = EntityTypes.get(mobName.toLowerCase(Locale.ROOT));
            if (ent == null) {
                throw new NoMatchException(Caption.of("worldedit.error.unknown-entity", TextComponent.of(mobName)));
            }
            mobName = ent.getId();
            if (!this.worldEdit.getPlatformManager().queryCapability(Capability.USER_COMMANDS).isValidMobType(mobName)) {
                throw new NoMatchException(Caption.of("worldedit.error.unknown-mob", TextComponent.of(mobName)));
            }
            return this.validate(context, new MobSpawnerBlock(state, mobName));
        }
        else {
            if (blockType != BlockTypes.PLAYER_HEAD && blockType != BlockTypes.PLAYER_WALL_HEAD) {
                nbt = state.getNbtData();
                BaseBlock result;
                if (nbt != null) {
                    result = ((blockStates.size() > 0) ? state.toBaseBlock(nbt) : new BlanketBaseBlock(state, nbt));
                }
                else {
                    result = ((blockStates.size() > 0) ? new BaseBlock(state) : state.toBaseBlock());
                }
                return this.validate(context, result);
            }
            if (blockAndExtraData.length <= 1) {
                return this.validate(context, new SkullBlock(state));
            }
            final String type3 = blockAndExtraData[1];
            return this.validate(context, new SkullBlock(state, type3.replace(" ", "_")));
        }
    }
    
    private <T extends BlockStateHolder> T validate(final ParserContext context, final T holder) {
        if (context.isRestricted()) {
            final Actor actor = context.requireActor();
            if (!actor.hasPermission("worldedit.anyblock") && this.worldEdit.getConfiguration().checkDisallowedBlocks(holder)) {
                throw new DisallowedUsageException(Caption.of("worldedit.error.disallowed-block", TextComponent.of(String.valueOf(holder))));
            }
            final CompoundTag nbt = holder.getNbtData();
            if (nbt != null && !actor.hasPermission("worldedit.anyblock.nbt")) {
                throw new DisallowedUsageException(Caption.of("fawe.error.nbt.forbidden", TextComponent.of("worldedit.anyblock.nbt")));
            }
        }
        return holder;
    }
    
    static {
        EMPTY_STRING_ARRAY = new String[0];
    }
}
