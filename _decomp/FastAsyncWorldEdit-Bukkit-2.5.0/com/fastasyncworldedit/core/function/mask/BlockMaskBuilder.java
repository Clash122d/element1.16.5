// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.function.mask;

import com.sk89q.worldedit.function.mask.BlockMask;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.world.block.BlockState;
import com.fastasyncworldedit.core.world.block.BlanketBaseBlock;
import java.util.AbstractMap;
import java.util.Map;
import java.util.function.BiPredicate;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import java.util.function.Predicate;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Comparator;
import java.util.function.Function;
import com.fastasyncworldedit.core.registry.state.PropertyKeySet;
import com.fastasyncworldedit.core.math.FastBitSet;
import com.sk89q.worldedit.registry.state.AbstractProperty;
import java.util.Iterator;
import java.util.concurrent.Future;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.HashSet;
import com.fastasyncworldedit.core.command.SuggestInputParseException;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import com.sk89q.worldedit.world.block.BlockTypesCache;
import java.util.ArrayList;
import com.fastasyncworldedit.core.util.MutableCharSequence;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.fastasyncworldedit.core.configuration.Caption;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.extension.input.InputParseException;
import java.util.concurrent.Executors;
import com.fastasyncworldedit.core.util.StringMan;
import java.util.List;
import com.sk89q.worldedit.registry.state.Property;
import com.fastasyncworldedit.core.registry.state.PropertyKey;
import com.sk89q.worldedit.world.block.BlockType;
import com.sk89q.worldedit.world.block.BlockTypes;

public class BlockMaskBuilder
{
    private static final Operator GREATER;
    private static final Operator LESS;
    private static final Operator EQUAL;
    private static final Operator EQUAL_OR_NULL;
    private static final Operator GREATER_EQUAL;
    private static final Operator LESS_EQUAL;
    private static final Operator NOT;
    private static final long[] ALL;
    private final long[][] bitSets;
    private boolean[] ordinals;
    private boolean optimizedStates;
    
    public BlockMaskBuilder() {
        this(new long[BlockTypes.size()][]);
    }
    
    protected BlockMaskBuilder(final long[][] bitSets) {
        this.optimizedStates = true;
        this.bitSets = bitSets;
    }
    
    private boolean filterRegex(final BlockType blockType, final PropertyKey key, final String regex) {
        final Property<Object> property = blockType.getProperty(key);
        if (property == null) {
            return false;
        }
        final List<Object> values = property.getValues();
        boolean result = false;
        for (int i = 0; i < values.size(); ++i) {
            final Object value = values.get(i);
            if (!value.toString().matches(regex) && this.has(blockType, property, i)) {
                this.filter(blockType, property, i);
                result = true;
            }
        }
        return result;
    }
    
    private boolean filterOperator(final BlockType blockType, final PropertyKey key, final Operator operator, final CharSequence value) {
        final Property<Object> property = blockType.getProperty(key);
        if (property == null) {
            return false;
        }
        final int index = property.getIndexFor(value);
        final List<Object> values = property.getValues();
        boolean result = false;
        for (int i = 0; i < values.size(); ++i) {
            if (!operator.test(index, i) && this.has(blockType, property, i)) {
                this.filter(blockType, property, i);
                result = true;
            }
        }
        return result;
    }
    
    private boolean filterRegexOrOperator(final BlockType type, final PropertyKey key, final Operator operator, final CharSequence value) {
        boolean result = false;
        if (!type.hasProperty(key)) {
            if (operator == BlockMaskBuilder.EQUAL) {
                result = (this.bitSets[type.getInternalId()] != null);
                this.remove(type);
            }
        }
        else {
            if (value.length() == 0) {
                return result;
            }
            if ((operator == BlockMaskBuilder.EQUAL || operator == BlockMaskBuilder.EQUAL_OR_NULL) && !StringMan.isAlphanumericUnd(value)) {
                result = this.filterRegex(type, key, value.toString());
            }
            else {
                result = this.filterOperator(type, key, operator, value);
            }
        }
        return result;
    }
    
    public BlockMaskBuilder addRegex(final String input) throws InputParseException {
        final ExecutorService executor = Executors.newSingleThreadExecutor();
        final Future<?> fut = executor.submit(() -> {
            if (input.charAt(input.length() - 1) == ']') {
                final int propStart = StringMan.findMatchingBracket(input, input.length() - 1);
                if (propStart == -1) {
                    new InputParseException(Caption.of("fawe.error.no-block-found", TextComponent.of(input)));
                    throw;
                }
                else {
                    final MutableCharSequence charSequence = MutableCharSequence.getTemporal();
                    charSequence.setString(input);
                    charSequence.setSubstring(0, propStart);
                    BlockType type = null;
                    List<BlockType> blockTypeList = null;
                    BlockType[] values = null;
                    if (StringMan.isAlphanumericUnd(charSequence)) {
                        type = BlockTypes.parse(charSequence.toString());
                        this.add(type);
                    }
                    else {
                        final String regex = charSequence.toString();
                        blockTypeList = new ArrayList<BlockType>();
                        values = BlockTypesCache.values;
                        int j = 0;
                        for (int length2 = values.length; j < length2; ++j) {
                            final BlockType myType = values[j];
                            if (myType.getId().matches(regex)) {
                                blockTypeList.add(myType);
                                this.add(myType);
                            }
                        }
                        if (blockTypeList.isEmpty()) {
                            new InputParseException(Caption.of("fawe.error.no-block-found", TextComponent.of(input)));
                            throw;
                        }
                        else if (blockTypeList.size() == 1) {
                            type = blockTypeList.get(0);
                        }
                    }
                    charSequence.setSubstring(0, 0);
                    PropertyKey key = null;
                    final int length = input.length();
                    int last = propStart + 1;
                    Operator operator = null;
                    for (int i = last; i < length; ++i) {
                        final char c = input.charAt(i);
                        switch (c) {
                            case '(':
                            case '[':
                            case '{': {
                                final int next = StringMan.findMatchingBracket(input, i);
                                if (next != -1) {
                                    i = next;
                                }
                                break;
                            }
                            case ',':
                            case ']': {
                                charSequence.setSubstring(last, i);
                                if (key == null && PropertyKey.getByName(charSequence) == null) {
                                    this.suggest(input, charSequence.toString(), (Collection<BlockType>)((type != null) ? Collections.singleton(type) : blockTypeList));
                                }
                                if (operator == null) {
                                    throw new SuggestInputParseException("No operator for " + input, "", () -> Arrays.asList("=", "~", "!", "<", ">", "<=", ">="));
                                }
                                else {
                                    boolean filtered = false;
                                    if (type != null) {
                                        filtered = this.filterRegexOrOperator(type, key, operator, charSequence);
                                    }
                                    else {
                                        blockTypeList.iterator();
                                        final Iterator iterator;
                                        while (iterator.hasNext()) {
                                            final BlockType myType2 = iterator.next();
                                            filtered |= this.filterRegexOrOperator(myType2, key, operator, charSequence);
                                        }
                                    }
                                    if (!filtered) {
                                        final String value = charSequence.toString();
                                        final PropertyKey fKey = key;
                                        final Collection<BlockType> types = (Collection<BlockType>)((type != null) ? Collections.singleton(type) : blockTypeList);
                                        throw new SuggestInputParseException("No value for " + input, input, () -> {
                                            final HashSet<String> values3 = new HashSet<String>();
                                            types.stream().filter(t -> t.hasProperty(fKey)).forEach(t -> {
                                                final Property<Object> p = t.getProperty(fKey);
                                                for (int l = 0; l < p.getValues().size(); ++l) {
                                                    if (this.has(t, p, l)) {
                                                        final String o = p.getValues().get(l).toString();
                                                        if (o.startsWith(value)) {
                                                            values.add(o);
                                                        }
                                                    }
                                                }
                                                return;
                                            });
                                            return new ArrayList(values3);
                                        });
                                    }
                                    else {
                                        key = null;
                                        operator = null;
                                        last = i + 1;
                                        break;
                                    }
                                }
                                break;
                            }
                            case '!':
                            case '<':
                            case '=':
                            case '>':
                            case '~': {
                                charSequence.setSubstring(last, i);
                                final boolean extra = input.charAt(i + 1) == '=';
                                if (extra) {
                                    ++i;
                                }
                                Operator operator2 = null;
                                switch (c) {
                                    case '~': {
                                        operator2 = BlockMaskBuilder.EQUAL_OR_NULL;
                                        break;
                                    }
                                    case '!': {
                                        operator2 = BlockMaskBuilder.NOT;
                                        break;
                                    }
                                    case '=': {
                                        operator2 = BlockMaskBuilder.EQUAL;
                                        break;
                                    }
                                    case '<': {
                                        operator2 = (extra ? BlockMaskBuilder.LESS_EQUAL : BlockMaskBuilder.LESS);
                                        break;
                                    }
                                    case '>': {
                                        operator2 = (extra ? BlockMaskBuilder.GREATER_EQUAL : BlockMaskBuilder.GREATER);
                                        break;
                                    }
                                    default: {
                                        break;
                                    }
                                }
                                operator = operator2;
                                if (charSequence.length() > 0 || key == null) {
                                    key = PropertyKey.getByName(charSequence);
                                    if (key == null) {
                                        this.suggest(input, charSequence.toString(), (Collection<BlockType>)((type != null) ? Collections.singleton(type) : blockTypeList));
                                    }
                                }
                                last = i + 1;
                                break;
                            }
                        }
                    }
                }
            }
            else if (StringMan.isAlphanumericUnd(input)) {
                this.add(BlockTypes.parse(input));
            }
            else {
                boolean success = false;
                final BlockType[] values2 = BlockTypesCache.values;
                int k = 0;
                for (int length3 = values2.length; k < length3; ++k) {
                    final BlockType myType3 = values2[k];
                    if (myType3.getId().matches(input)) {
                        this.add(myType3);
                        success = true;
                    }
                }
                if (!success) {
                    new InputParseException(Caption.of("fawe.error.no-block-found", TextComponent.of(input)));
                    throw;
                }
            }
            return;
        });
        try {
            fut.get(5L, TimeUnit.MILLISECONDS);
        }
        catch (final ExecutionException e) {
            if (e.getCause() instanceof final InputParseException ex2) {
                throw ex2;
            }
            return this;
        }
        catch (final InterruptedException | TimeoutException ex) {}
        finally {
            executor.shutdown();
        }
        return this;
    }
    
    private <T> boolean has(final BlockType type, final Property<T> property, final int index) {
        final AbstractProperty<T> prop = (AbstractProperty)property;
        final long[] states = this.bitSets[type.getInternalId()];
        if (states == null) {
            return false;
        }
        final int localI = index << prop.getBitOffset() >> BlockTypesCache.BIT_OFFSET;
        return states == BlockMaskBuilder.ALL || FastBitSet.get(states, localI);
    }
    
    private void suggest(final String input, final String property, final Collection<BlockType> finalTypes) throws InputParseException {
        throw new SuggestInputParseException(input + " does not have: " + property, input, () -> {
            final Set<PropertyKey> keys = PropertyKeySet.empty();
            finalTypes.forEach(t -> t.getProperties().forEach(p -> keys.add(p.getKey())));
            return (List<? super Object>)keys.stream().map((Function<? super Object, ?>)PropertyKey::getName).filter(p -> StringMan.blockStateMatches(property, p)).sorted((Comparator<? super Object>)StringMan.blockStateComparator(property)).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList());
        });
    }
    
    public boolean isEmpty() {
        return Arrays.stream(this.bitSets).noneMatch(Objects::nonNull);
    }
    
    public BlockMaskBuilder addAll() {
        Arrays.fill(this.bitSets, BlockMaskBuilder.ALL);
        this.reset(true);
        return this;
    }
    
    private void reset(final boolean optimized) {
        this.ordinals = null;
        this.optimizedStates = optimized;
    }
    
    public BlockMaskBuilder clear() {
        Arrays.fill(this.bitSets, null);
        this.reset(true);
        return this;
    }
    
    public BlockMaskBuilder remove(final BlockType type) {
        this.bitSets[type.getInternalId()] = null;
        return this;
    }
    
    public <T extends BlockStateHolder<T>> BlockMaskBuilder remove(final BlockStateHolder<T> state) {
        final BlockType type = state.getBlockType();
        final int i = type.getInternalId();
        long[] states = this.bitSets[i];
        if (states != null) {
            if (states == BlockMaskBuilder.ALL) {
                states = (this.bitSets[i] = FastBitSet.create(type.getMaxStateId() + 1));
                Arrays.fill(states, -1L);
            }
            final int stateId = state.getInternalPropertiesId();
            FastBitSet.clear(states, stateId);
            this.reset(false);
        }
        return this;
    }
    
    public BlockMaskBuilder filter(final BlockType type) {
        for (int i = 0; i < this.bitSets.length; ++i) {
            if (i != type.getInternalId()) {
                this.bitSets[i] = null;
            }
        }
        return this;
    }
    
    public <T extends BlockStateHolder<T>> BlockMaskBuilder filter(final BlockStateHolder<T> state) {
        this.filter(state.getBlockType());
        final BlockType type = state.getBlockType();
        final int i = type.getInternalId();
        long[] states = this.bitSets[i];
        if (states != null) {
            final int stateId = state.getInternalPropertiesId();
            boolean set = true;
            if (states == BlockMaskBuilder.ALL) {
                states = (this.bitSets[i] = FastBitSet.create(type.getMaxStateId() + 1));
            }
            else {
                set = FastBitSet.get(states, stateId);
                Arrays.fill(states, 0L);
            }
            if (set) {
                FastBitSet.set(states, stateId);
            }
            else {
                this.bitSets[i] = null;
            }
            this.reset(true);
        }
        return this;
    }
    
    public BlockMaskBuilder filter(final Predicate<BlockType> allow) {
        for (int i = 0; i < this.bitSets.length; ++i) {
            final BlockType type = BlockTypes.get(i);
            if (!allow.test(type)) {
                this.bitSets[i] = null;
            }
        }
        return this;
    }
    
    public <T> BlockMaskBuilder filter(final Predicate<BlockType> typePredicate, final BiPredicate<BlockType, Map.Entry<Property<T>, T>> allowed) {
        for (int i = 0; i < this.bitSets.length; ++i) {
            long[] states = this.bitSets[i];
            if (states != null) {
                final BlockType type = BlockTypes.get(i);
                if (!typePredicate.test(type)) {
                    this.bitSets[i] = null;
                }
                else {
                    final List<AbstractProperty<?>> properties = (List<AbstractProperty<?>>)type.getProperties();
                    for (final AbstractProperty<?> prop : properties) {
                        final List<?> values = prop.getValues();
                        for (int j = 0; j < values.size(); ++j) {
                            final int localI = j << prop.getBitOffset() >> BlockTypesCache.BIT_OFFSET;
                            if ((states == BlockMaskBuilder.ALL || FastBitSet.get(states, localI)) && !allowed.test(type, new AbstractMap.SimpleEntry<Property<T>, T>((Property<T>)prop, (T)values.get(j)))) {
                                if (states == BlockMaskBuilder.ALL) {
                                    states = (this.bitSets[i] = FastBitSet.create(type.getMaxStateId() + 1));
                                    FastBitSet.setAll(states);
                                }
                                FastBitSet.clear(states, localI);
                                this.reset(false);
                            }
                        }
                    }
                }
            }
        }
        return this;
    }
    
    public BlockMaskBuilder add(final BlockType type) {
        this.bitSets[type.getInternalId()] = BlockMaskBuilder.ALL;
        return this;
    }
    
    public <T extends BlockStateHolder<T>> BlockMaskBuilder add(final BlockStateHolder<T> state) {
        final BlockType type = state.getBlockType();
        if (state instanceof BlanketBaseBlock) {
            return this.add(type);
        }
        final int i = type.getInternalId();
        long[] states = this.bitSets[i];
        if (states != BlockMaskBuilder.ALL) {
            if (states == null) {
                states = (this.bitSets[i] = FastBitSet.create(type.getMaxStateId() + 1));
            }
            final int stateId = state.getInternalPropertiesId();
            FastBitSet.set(states, stateId);
            this.reset(false);
        }
        return this;
    }
    
    public <T extends BlockStateHolder<T>> BlockMaskBuilder addBlocks(final Collection<T> blocks) {
        for (final BlockStateHolder<T> block : blocks) {
            this.add(block);
        }
        return this;
    }
    
    public BlockMaskBuilder addTypes(final Collection<BlockType> blocks) {
        for (final BlockType block : blocks) {
            this.add(block);
        }
        return this;
    }
    
    public <T extends BlockStateHolder<T>> BlockMaskBuilder addBlocks(final T... blocks) {
        for (final BlockStateHolder<T> block : blocks) {
            this.add(block);
        }
        return this;
    }
    
    public BlockMaskBuilder addTypes(final BlockType... blocks) {
        for (final BlockType block : blocks) {
            this.add(block);
        }
        return this;
    }
    
    public BlockMaskBuilder addAll(final Predicate<BlockType> allow) {
        for (int i = 0; i < this.bitSets.length; ++i) {
            final BlockType type = BlockTypes.get(i);
            if (allow.test(type)) {
                this.bitSets[i] = BlockMaskBuilder.ALL;
            }
        }
        return this;
    }
    
    public BlockMaskBuilder addAll(final Predicate<BlockType> typePredicate, final BiPredicate<BlockType, Map.Entry<Property<?>, ?>> propPredicate) {
        for (int i = 0; i < this.bitSets.length; ++i) {
            long[] states = this.bitSets[i];
            if (states != BlockMaskBuilder.ALL) {
                final BlockType type = BlockTypes.get(i);
                if (typePredicate.test(type)) {
                    for (final AbstractProperty<?> prop : type.getProperties()) {
                        final List<?> values = prop.getValues();
                        for (int j = 0; j < values.size(); ++j) {
                            final int localI = j << prop.getBitOffset() >> BlockTypesCache.BIT_OFFSET;
                            if ((states == null || !FastBitSet.get(states, localI)) && propPredicate.test(type, new AbstractMap.SimpleEntry<Property<?>, Object>(prop, values.get(j)))) {
                                if (states == null) {
                                    states = (this.bitSets[i] = FastBitSet.create(type.getMaxStateId() + 1));
                                }
                                FastBitSet.set(states, localI);
                                this.reset(false);
                            }
                        }
                    }
                }
            }
        }
        return this;
    }
    
    public <T> BlockMaskBuilder add(final BlockType type, final Property<T> property, final int index) {
        final AbstractProperty<T> prop = (AbstractProperty)property;
        long[] states = this.bitSets[type.getInternalId()];
        if (states == BlockMaskBuilder.ALL) {
            return this;
        }
        final List<T> values = property.getValues();
        final int localI = index << prop.getBitOffset() >> BlockTypesCache.BIT_OFFSET;
        if (states == null || !FastBitSet.get(states, localI)) {
            if (states == null) {
                states = (this.bitSets[type.getInternalId()] = FastBitSet.create(type.getMaxStateId() + 1));
            }
            this.set(type, states, property, index);
            this.reset(false);
        }
        return this;
    }
    
    public <T> BlockMaskBuilder filter(final BlockType type, final Property<T> property, final int index) {
        final AbstractProperty<T> prop = (AbstractProperty)property;
        long[] states = this.bitSets[type.getInternalId()];
        if (states == null) {
            return this;
        }
        final List<T> values = property.getValues();
        final int localI = index << prop.getBitOffset() >> BlockTypesCache.BIT_OFFSET;
        if (states == BlockMaskBuilder.ALL || FastBitSet.get(states, localI)) {
            if (states == BlockMaskBuilder.ALL) {
                states = (this.bitSets[type.getInternalId()] = FastBitSet.create(type.getMaxStateId() + 1));
                FastBitSet.setAll(states);
            }
            this.clear(type, states, property, index);
            this.reset(false);
        }
        return this;
    }
    
    private void applyRecursive(final List<Property> properties, final int propertiesIndex, final int state, final long[] states, final boolean set) {
        final AbstractProperty current = properties.get(propertiesIndex);
        final List values = current.getValues();
        if (propertiesIndex + 1 < properties.size()) {
            for (int i = 0; i < values.size(); ++i) {
                final int newState = current.modifyIndex(state, i);
                this.applyRecursive(properties, propertiesIndex + 1, newState, states, set);
            }
        }
        else {
            for (int i = 0; i < values.size(); ++i) {
                final int index = current.modifyIndex(state, i) >> BlockTypesCache.BIT_OFFSET;
                if (set) {
                    FastBitSet.set(states, index);
                }
                else {
                    FastBitSet.clear(states, index);
                }
            }
        }
    }
    
    private void set(final BlockType type, final long[] bitSet, final Property property, final int index) {
        FastBitSet.set(bitSet, index);
        if (type.getProperties().size() > 1) {
            final ArrayList<Property> properties = new ArrayList<Property>(type.getProperties());
            properties.remove(property);
            final int state = ((AbstractProperty)property).modifyIndex(type.getInternalId(), index);
            this.applyRecursive(properties, 0, state, bitSet, true);
        }
    }
    
    private void clear(final BlockType type, final long[] bitSet, final Property property, final int index) {
        FastBitSet.clear(bitSet, index);
        if (type.getProperties().size() > 1) {
            final ArrayList<Property> properties = new ArrayList<Property>(type.getProperties());
            properties.remove(property);
            final int state = ((AbstractProperty)property).modifyIndex(type.getInternalId(), index);
            this.applyRecursive(properties, 0, state, bitSet, false);
        }
    }
    
    public BlockMaskBuilder optimize() {
        if (!this.optimizedStates) {
            for (int i = 0; i < this.bitSets.length; ++i) {
                final long[] bitSet = this.bitSets[i];
                if (bitSet != null) {
                    if (bitSet != BlockMaskBuilder.ALL) {
                        final BlockType type = BlockTypes.get(i);
                        final int maxStateId = type.getMaxStateId();
                        if (maxStateId == 0) {
                            if (bitSet[0] == 0L) {
                                this.bitSets[i] = null;
                            }
                            else {
                                this.bitSets[i] = BlockMaskBuilder.ALL;
                            }
                        }
                        else {
                            int set = 0;
                            int clear = 0;
                            for (final AbstractProperty<?> prop : type.getProperties()) {
                                final List<?> values = prop.getValues();
                                for (int j = 0; j < values.size(); ++j) {
                                    final int localI = j << prop.getBitOffset() >> BlockTypesCache.BIT_OFFSET;
                                    if (FastBitSet.get(bitSet, localI)) {
                                        ++set;
                                    }
                                    else {
                                        ++clear;
                                    }
                                }
                            }
                            if (set == 0) {
                                this.bitSets[i] = null;
                            }
                            else if (clear == 0) {
                                this.bitSets[i] = BlockMaskBuilder.ALL;
                            }
                        }
                    }
                }
            }
            this.reset(true);
        }
        return this;
    }
    
    private boolean[] getOrdinals() {
        if (this.ordinals == null) {
            this.ordinals = new boolean[BlockTypesCache.states.length];
            for (int i = 0; i < BlockTypesCache.values.length; ++i) {
                final long[] bitSet = this.bitSets[i];
                if (bitSet != null) {
                    final BlockType type = BlockTypesCache.values[i];
                    if (bitSet == BlockMaskBuilder.ALL) {
                        for (final BlockState state : type.getAllStates()) {
                            this.ordinals[state.getOrdinal()] = true;
                        }
                    }
                    else {
                        for (final BlockState state : type.getAllStates()) {
                            if (FastBitSet.get(bitSet, state.getInternalPropertiesId())) {
                                this.ordinals[state.getOrdinal()] = true;
                            }
                        }
                    }
                }
            }
        }
        return this.ordinals;
    }
    
    public BlockMask build(final Extent extent) {
        return new BlockMask(extent, this.getOrdinals());
    }
    
    static {
        GREATER = ((a, b) -> a > b);
        LESS = ((a, b) -> a < b);
        EQUAL = ((a, b) -> a == b);
        EQUAL_OR_NULL = ((a, b) -> a == b);
        GREATER_EQUAL = ((a, b) -> a >= b);
        LESS_EQUAL = ((a, b) -> a <= b);
        NOT = ((a, b) -> a != b);
        ALL = new long[0];
    }
    
    private interface Operator
    {
        boolean test(final int left, final int right);
    }
}
