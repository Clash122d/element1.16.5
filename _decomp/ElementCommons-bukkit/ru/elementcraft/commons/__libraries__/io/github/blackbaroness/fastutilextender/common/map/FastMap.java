// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.map;

import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs.Long2LongSortedMaps;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs.Long2LongLinkedOpenHashMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs.Long2LongSortedMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs.Long2LongMaps;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs.Long2LongMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs.Long2ByteSortedMaps;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs.Long2ByteSortedMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs.Long2ByteMaps;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs.Long2ByteOpenHashMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs.Long2ByteMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs.Long2ShortSortedMaps;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs.Long2ShortLinkedOpenHashMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs.Long2ShortSortedMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs.Long2ShortMaps;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs.Long2ShortMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs.Long2ObjectSortedMaps;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs.Long2ObjectLinkedOpenHashMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs.Long2ObjectSortedMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs.Long2ObjectMaps;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs.Long2FloatSortedMaps;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs.Long2FloatSortedMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs.Long2FloatMaps;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs.Long2FloatMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs.Long2BooleanSortedMaps;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs.Long2BooleanLinkedOpenHashMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs.Long2BooleanSortedMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs.Long2BooleanMaps;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs.Long2BooleanOpenHashMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs.Long2BooleanMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs.Long2IntSortedMaps;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs.Long2IntLinkedOpenHashMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs.Long2IntSortedMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs.Long2IntMaps;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs.Long2IntOpenHashMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs.Long2IntMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes.Byte2LongSortedMaps;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes.Byte2LongSortedMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes.Byte2LongMaps;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes.Byte2LongOpenHashMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes.Byte2LongMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes.Byte2ByteSortedMaps;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes.Byte2ByteLinkedOpenHashMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes.Byte2ByteSortedMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes.Byte2ByteMaps;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes.Byte2ByteMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes.Byte2ShortSortedMaps;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes.Byte2ShortLinkedOpenHashMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes.Byte2ShortSortedMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes.Byte2ShortMaps;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes.Byte2ShortOpenHashMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes.Byte2ShortMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes.Byte2ObjectSortedMaps;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes.Byte2ObjectLinkedOpenHashMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes.Byte2ObjectSortedMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes.Byte2ObjectMaps;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes.Byte2ObjectOpenHashMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes.Byte2ObjectMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes.Byte2FloatSortedMaps;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes.Byte2FloatLinkedOpenHashMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes.Byte2FloatSortedMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes.Byte2FloatMaps;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes.Byte2FloatOpenHashMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes.Byte2FloatMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes.Byte2BooleanSortedMaps;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes.Byte2BooleanLinkedOpenHashMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes.Byte2BooleanSortedMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes.Byte2BooleanMaps;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes.Byte2BooleanOpenHashMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes.Byte2BooleanMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes.Byte2IntSortedMaps;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes.Byte2IntLinkedOpenHashMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes.Byte2IntSortedMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes.Byte2IntMaps;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes.Byte2IntOpenHashMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes.Byte2IntMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts.Short2LongSortedMaps;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts.Short2LongLinkedOpenHashMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts.Short2LongSortedMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts.Short2LongMaps;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts.Short2LongOpenHashMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts.Short2LongMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts.Short2ByteSortedMaps;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts.Short2ByteLinkedOpenHashMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts.Short2ByteSortedMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts.Short2ByteMaps;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts.Short2ByteOpenHashMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts.Short2ByteMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts.Short2ShortSortedMaps;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts.Short2ShortLinkedOpenHashMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts.Short2ShortSortedMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts.Short2ShortMaps;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts.Short2ShortOpenHashMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts.Short2ShortMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts.Short2ObjectSortedMaps;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts.Short2ObjectLinkedOpenHashMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts.Short2ObjectSortedMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts.Short2ObjectMaps;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts.Short2ObjectOpenHashMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts.Short2ObjectMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts.Short2FloatSortedMaps;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts.Short2FloatLinkedOpenHashMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts.Short2FloatSortedMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts.Short2FloatMaps;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts.Short2FloatOpenHashMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts.Short2FloatMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts.Short2BooleanSortedMaps;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts.Short2BooleanLinkedOpenHashMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts.Short2BooleanSortedMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts.Short2BooleanMaps;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts.Short2BooleanMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts.Short2IntSortedMaps;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts.Short2IntSortedMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts.Short2IntMaps;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts.Short2IntMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Object2LongSortedMaps;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Object2LongSortedMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Object2LongMaps;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Object2LongMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Object2ByteSortedMaps;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Object2ByteLinkedOpenHashMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Object2ByteSortedMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Object2ByteMaps;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Object2ByteOpenHashMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Object2ByteMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Object2ShortSortedMaps;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Object2ShortLinkedOpenHashMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Object2ShortSortedMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Object2ShortMaps;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Object2ShortOpenHashMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Object2ShortMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Object2ObjectSortedMaps;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Object2ObjectSortedMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Object2ObjectMaps;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Object2ObjectMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Object2FloatSortedMaps;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenHashMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Object2FloatSortedMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Object2FloatMaps;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Object2FloatOpenHashMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Object2FloatMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Object2BooleanSortedMaps;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Object2BooleanSortedMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Object2BooleanMaps;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Object2BooleanOpenHashMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Object2BooleanMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Object2IntSortedMaps;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Object2IntLinkedOpenHashMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Object2IntSortedMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Object2IntMaps;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Object2IntMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats.Float2LongSortedMaps;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats.Float2LongLinkedOpenHashMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats.Float2LongSortedMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats.Float2LongMaps;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats.Float2LongMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats.Float2ByteSortedMaps;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats.Float2ByteLinkedOpenHashMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats.Float2ByteSortedMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats.Float2ByteMaps;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats.Float2ByteOpenHashMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats.Float2ByteMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats.Float2ShortSortedMaps;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats.Float2ShortSortedMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats.Float2ShortMaps;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats.Float2ShortOpenHashMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats.Float2ShortMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats.Float2ObjectSortedMaps;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats.Float2ObjectLinkedOpenHashMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats.Float2ObjectSortedMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats.Float2ObjectMaps;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats.Float2ObjectOpenHashMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats.Float2ObjectMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats.Float2FloatSortedMaps;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats.Float2FloatLinkedOpenHashMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats.Float2FloatSortedMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats.Float2FloatMaps;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats.Float2FloatMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats.Float2BooleanSortedMaps;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats.Float2BooleanSortedMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats.Float2BooleanMaps;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats.Float2BooleanOpenHashMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats.Float2BooleanMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats.Float2IntSortedMaps;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats.Float2IntLinkedOpenHashMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats.Float2IntSortedMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats.Float2IntMaps;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats.Float2IntOpenHashMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats.Float2IntMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.Int2LongSortedMaps;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.Int2LongLinkedOpenHashMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.Int2LongSortedMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.Int2LongMaps;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.Int2LongOpenHashMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.Int2LongMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.Int2ByteSortedMaps;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.Int2ByteLinkedOpenHashMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.Int2ByteSortedMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.Int2ByteMaps;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.Int2ByteOpenHashMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.Int2ByteMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.Int2ShortSortedMaps;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.Int2ShortLinkedOpenHashMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.Int2ShortSortedMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.Int2ShortMaps;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.Int2ShortOpenHashMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.Int2ShortMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars.Char2ObjectSortedMaps;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars.Char2ObjectLinkedOpenHashMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars.Char2ObjectSortedMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars.Char2ObjectMaps;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars.CharObjectPair;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars.Char2ObjectOpenHashMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars.Char2ObjectMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.Int2ObjectSortedMaps;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.Int2ObjectLinkedOpenHashMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.Int2ObjectSortedMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.Int2ObjectMaps;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.Int2FloatSortedMaps;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.Int2FloatLinkedOpenHashMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.Int2FloatSortedMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.Int2FloatMaps;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.Int2FloatOpenHashMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.Int2FloatMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.Int2BooleanSortedMaps;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.Int2BooleanLinkedOpenHashMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.Int2BooleanSortedMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.Int2BooleanMaps;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.Int2BooleanOpenHashMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.Int2BooleanMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.Int2IntSortedMaps;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.Int2IntLinkedOpenHashMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.Int2IntSortedMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.Int2IntMaps;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.Int2IntOpenHashMap;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Contract;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.Int2IntMap;

public final class FastMap
{
    private static final int defaultSize = 16;
    private static final float factor = 0.25f;
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public static Int2IntMap newInt2IntMap() {
        return newInt2IntMap(16);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Int2IntMap newInt2IntMap(final int size) {
        return new Int2IntOpenHashMap(size, 0.25f);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Int2IntMap synchronize(@NotNull final Int2IntMap map) {
        return Int2IntMaps.synchronize(map);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Int2IntMap unmodifiable(@NotNull final Int2IntMap map) {
        return Int2IntMaps.unmodifiable(map);
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public static Int2IntSortedMap newInt2IntSortedMap() {
        return newInt2IntSortedMap(16);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Int2IntSortedMap newInt2IntSortedMap(final int size) {
        return new Int2IntLinkedOpenHashMap(size, 0.25f);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Int2IntSortedMap synchronize(@NotNull final Int2IntSortedMap map) {
        return Int2IntSortedMaps.synchronize(map);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Int2IntSortedMap unmodifiable(@NotNull final Int2IntSortedMap map) {
        return Int2IntSortedMaps.unmodifiable(map);
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public static Int2BooleanMap newInt2BooleanMap() {
        return newInt2BooleanMap(16);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Int2BooleanMap newInt2BooleanMap(final int size) {
        return new Int2BooleanOpenHashMap(size, 0.25f);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Int2BooleanMap synchronize(@NotNull final Int2BooleanMap map) {
        return Int2BooleanMaps.synchronize(map);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Int2BooleanMap unmodifiable(@NotNull final Int2BooleanMap map) {
        return Int2BooleanMaps.unmodifiable(map);
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public static Int2BooleanSortedMap newInt2BooleanSortedMap() {
        return newInt2BooleanSortedMap(16);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Int2BooleanSortedMap newInt2BooleanSortedMap(final int size) {
        return new Int2BooleanLinkedOpenHashMap(size, 0.25f);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Int2BooleanSortedMap synchronize(@NotNull final Int2BooleanSortedMap map) {
        return Int2BooleanSortedMaps.synchronize(map);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Int2BooleanSortedMap unmodifiable(@NotNull final Int2BooleanSortedMap map) {
        return Int2BooleanSortedMaps.unmodifiable(map);
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public static Int2FloatMap newInt2FloatMap() {
        return newInt2FloatMap(16);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Int2FloatMap newInt2FloatMap(final int size) {
        return new Int2FloatOpenHashMap(size, 0.25f);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Int2FloatMap synchronize(@NotNull final Int2FloatMap map) {
        return Int2FloatMaps.synchronize(map);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Int2FloatMap unmodifiable(@NotNull final Int2FloatMap map) {
        return Int2FloatMaps.unmodifiable(map);
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public static Int2FloatSortedMap newInt2FloatSortedMap() {
        return newInt2FloatSortedMap(16);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Int2FloatSortedMap newInt2FloatSortedMap(final int size) {
        return new Int2FloatLinkedOpenHashMap(size, 0.25f);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Int2FloatSortedMap synchronize(@NotNull final Int2FloatSortedMap map) {
        return Int2FloatSortedMaps.synchronize(map);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Int2FloatSortedMap unmodifiable(@NotNull final Int2FloatSortedMap map) {
        return Int2FloatSortedMaps.unmodifiable(map);
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public static <T> Int2ObjectMap<T> newInt2ObjectMap() {
        return newInt2ObjectMap(16);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static <T> Int2ObjectMap<T> newInt2ObjectMap(final int size) {
        return new Int2ObjectOpenHashMap<T>(size, 0.25f);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static <T> Int2ObjectMap<T> synchronize(@NotNull final Int2ObjectMap<T> map) {
        return Int2ObjectMaps.synchronize(map);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static <T> Int2ObjectMap<T> unmodifiable(@NotNull final Int2ObjectMap<T> map) {
        return Int2ObjectMaps.unmodifiable((Int2ObjectMap<? extends T>)map);
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public static <T> Int2ObjectSortedMap<T> newInt2ObjectSortedMap() {
        return newInt2ObjectSortedMap(16);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static <T> Int2ObjectSortedMap<T> newInt2ObjectSortedMap(final int size) {
        return new Int2ObjectLinkedOpenHashMap<T>(size, 0.25f);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static <T> Int2ObjectSortedMap<T> synchronize(@NotNull final Int2ObjectSortedMap<T> map) {
        return Int2ObjectSortedMaps.synchronize(map);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static <T> Int2ObjectSortedMap<T> unmodifiable(@NotNull final Int2ObjectSortedMap<T> map) {
        return Int2ObjectSortedMaps.unmodifiable((Int2ObjectSortedMap<? extends T>)map);
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public static <T> Char2ObjectMap<T> newChar2ObjectMap() {
        return newChar2ObjectMap(16);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static <T> Char2ObjectMap<T> newChar2ObjectMap(final int size) {
        return new Char2ObjectOpenHashMap<T>(size, 0.25f);
    }
    
    @SafeVarargs
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static <T> Char2ObjectMap<T> newChar2ObjectMap(@NotNull final CharObjectPair<T>... pairs) {
        final Char2ObjectMap<T> result = newChar2ObjectMap(pairs.length);
        for (final CharObjectPair<T> pair : pairs) {
            result.put(pair.leftChar(), pair.value());
        }
        return result;
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static <T> Char2ObjectMap<T> synchronize(@NotNull final Char2ObjectMap<T> map) {
        return Char2ObjectMaps.synchronize(map);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static <T> Char2ObjectMap<T> unmodifiable(@NotNull final Char2ObjectMap<T> map) {
        return Char2ObjectMaps.unmodifiable((Char2ObjectMap<? extends T>)map);
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public static <T> Char2ObjectSortedMap<T> newChar2ObjectSortedMap() {
        return newChar2ObjectSortedMap(16);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static <T> Char2ObjectSortedMap<T> newChar2ObjectSortedMap(final int size) {
        return new Char2ObjectLinkedOpenHashMap<T>(size, 0.25f);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static <T> Char2ObjectSortedMap<T> synchronize(@NotNull final Char2ObjectSortedMap<T> map) {
        return Char2ObjectSortedMaps.synchronize(map);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static <T> Char2ObjectSortedMap<T> unmodifiable(@NotNull final Char2ObjectSortedMap<T> map) {
        return Char2ObjectSortedMaps.unmodifiable((Char2ObjectSortedMap<? extends T>)map);
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public static Int2ShortMap newInt2ShortMap() {
        return newInt2ShortMap(16);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Int2ShortMap newInt2ShortMap(final int size) {
        return new Int2ShortOpenHashMap(size, 0.25f);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Int2ShortMap synchronize(@NotNull final Int2ShortMap map) {
        return Int2ShortMaps.synchronize(map);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Int2ShortMap unmodifiable(@NotNull final Int2ShortMap map) {
        return Int2ShortMaps.unmodifiable(map);
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public static Int2ShortSortedMap newInt2ShortSortedMap() {
        return newInt2ShortSortedMap(16);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Int2ShortSortedMap newInt2ShortSortedMap(final int size) {
        return new Int2ShortLinkedOpenHashMap(size, 0.25f);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Int2ShortSortedMap synchronize(@NotNull final Int2ShortSortedMap map) {
        return Int2ShortSortedMaps.synchronize(map);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Int2ShortSortedMap unmodifiable(@NotNull final Int2ShortSortedMap map) {
        return Int2ShortSortedMaps.unmodifiable(map);
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public static Int2ByteMap newInt2ByteMap() {
        return newInt2ByteMap(16);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Int2ByteMap newInt2ByteMap(final int size) {
        return new Int2ByteOpenHashMap(size, 0.25f);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Int2ByteMap synchronize(@NotNull final Int2ByteMap map) {
        return Int2ByteMaps.synchronize(map);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Int2ByteMap unmodifiable(@NotNull final Int2ByteMap map) {
        return Int2ByteMaps.unmodifiable(map);
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public static Int2ByteSortedMap newInt2ByteSortedMap() {
        return newInt2ByteSortedMap(16);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Int2ByteSortedMap newInt2ByteSortedMap(final int size) {
        return new Int2ByteLinkedOpenHashMap(size, 0.25f);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Int2ByteSortedMap synchronize(@NotNull final Int2ByteSortedMap map) {
        return Int2ByteSortedMaps.synchronize(map);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Int2ByteSortedMap unmodifiable(@NotNull final Int2ByteSortedMap map) {
        return Int2ByteSortedMaps.unmodifiable(map);
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public static Int2LongMap newInt2LongMap() {
        return newInt2LongMap(16);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Int2LongMap newInt2LongMap(final int size) {
        return new Int2LongOpenHashMap(size, 0.25f);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Int2LongMap synchronize(@NotNull final Int2LongMap map) {
        return Int2LongMaps.synchronize(map);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Int2LongMap unmodifiable(@NotNull final Int2LongMap map) {
        return Int2LongMaps.unmodifiable(map);
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public static Int2LongSortedMap newInt2LongSortedMap() {
        return newInt2LongSortedMap(16);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Int2LongSortedMap newInt2LongSortedMap(final int size) {
        return new Int2LongLinkedOpenHashMap(size, 0.25f);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Int2LongSortedMap synchronize(@NotNull final Int2LongSortedMap map) {
        return Int2LongSortedMaps.synchronize(map);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Int2LongSortedMap unmodifiable(@NotNull final Int2LongSortedMap map) {
        return Int2LongSortedMaps.unmodifiable(map);
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public static Float2IntMap newFloat2IntMap() {
        return newFloat2IntMap(16);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Float2IntMap newFloat2IntMap(final int size) {
        return new Float2IntOpenHashMap(size, 0.25f);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Float2IntMap synchronize(@NotNull final Float2IntMap map) {
        return Float2IntMaps.synchronize(map);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Float2IntMap unmodifiable(@NotNull final Float2IntMap map) {
        return Float2IntMaps.unmodifiable(map);
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public static Float2IntSortedMap newFloat2IntSortedMap() {
        return newFloat2IntSortedMap(16);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Float2IntSortedMap newFloat2IntSortedMap(final int size) {
        return new Float2IntLinkedOpenHashMap(size, 0.25f);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Float2IntSortedMap synchronize(@NotNull final Float2IntSortedMap map) {
        return Float2IntSortedMaps.synchronize(map);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Float2IntSortedMap unmodifiable(@NotNull final Float2IntSortedMap map) {
        return Float2IntSortedMaps.unmodifiable(map);
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public static Float2BooleanMap newFloat2BooleanMap() {
        return newFloat2BooleanMap(16);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Float2BooleanMap newFloat2BooleanMap(final int size) {
        return new Float2BooleanOpenHashMap(size, 0.25f);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Float2BooleanMap synchronize(@NotNull final Float2BooleanMap map) {
        return Float2BooleanMaps.synchronize(map);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Float2BooleanMap unmodifiable(@NotNull final Float2BooleanMap map) {
        return Float2BooleanMaps.unmodifiable(map);
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public static Float2BooleanSortedMap newFloat2BooleanSortedMap() {
        return newFloat2BooleanSortedMap(16);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Float2BooleanSortedMap newFloat2BooleanSortedMap(final int size) {
        return new Float2BooleanLinkedOpenHashMap(size, 0.25f);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Float2BooleanSortedMap synchronize(@NotNull final Float2BooleanSortedMap map) {
        return Float2BooleanSortedMaps.synchronize(map);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Float2BooleanSortedMap unmodifiable(@NotNull final Float2BooleanSortedMap map) {
        return Float2BooleanSortedMaps.unmodifiable(map);
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public static Float2FloatMap newFloat2FloatMap() {
        return newFloat2FloatMap(16);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Float2FloatMap newFloat2FloatMap(final int size) {
        return new Float2FloatOpenHashMap(size, 0.25f);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Float2FloatMap synchronize(@NotNull final Float2FloatMap map) {
        return Float2FloatMaps.synchronize(map);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Float2FloatMap unmodifiable(@NotNull final Float2FloatMap map) {
        return Float2FloatMaps.unmodifiable(map);
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public static Float2FloatSortedMap newFloat2FloatSortedMap() {
        return newFloat2FloatSortedMap(16);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Float2FloatSortedMap newFloat2FloatSortedMap(final int size) {
        return new Float2FloatLinkedOpenHashMap(size, 0.25f);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Float2FloatSortedMap synchronize(@NotNull final Float2FloatSortedMap map) {
        return Float2FloatSortedMaps.synchronize(map);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Float2FloatSortedMap unmodifiable(@NotNull final Float2FloatSortedMap map) {
        return Float2FloatSortedMaps.unmodifiable(map);
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public static <T> Float2ObjectMap<T> newFloat2ObjectMap() {
        return newFloat2ObjectMap(16);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static <T> Float2ObjectMap<T> newFloat2ObjectMap(final int size) {
        return new Float2ObjectOpenHashMap<T>(size, 0.25f);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static <T> Float2ObjectMap<T> synchronize(@NotNull final Float2ObjectMap<T> map) {
        return Float2ObjectMaps.synchronize(map);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static <T> Float2ObjectMap<T> unmodifiable(@NotNull final Float2ObjectMap<T> map) {
        return Float2ObjectMaps.unmodifiable((Float2ObjectMap<? extends T>)map);
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public static <T> Float2ObjectSortedMap<T> newFloat2ObjectSortedMap() {
        return newFloat2ObjectSortedMap(16);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static <T> Float2ObjectSortedMap<T> newFloat2ObjectSortedMap(final int size) {
        return new Float2ObjectLinkedOpenHashMap<T>(size, 0.25f);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static <T> Float2ObjectSortedMap<T> synchronize(@NotNull final Float2ObjectSortedMap<T> map) {
        return Float2ObjectSortedMaps.synchronize(map);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static <T> Float2ObjectSortedMap<T> unmodifiable(@NotNull final Float2ObjectSortedMap<T> map) {
        return Float2ObjectSortedMaps.unmodifiable((Float2ObjectSortedMap<? extends T>)map);
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public static Float2ShortMap newFloat2ShortMap() {
        return newFloat2ShortMap(16);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Float2ShortMap newFloat2ShortMap(final int size) {
        return new Float2ShortOpenHashMap(size, 0.25f);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Float2ShortMap synchronize(@NotNull final Float2ShortMap map) {
        return Float2ShortMaps.synchronize(map);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Float2ShortMap unmodifiable(@NotNull final Float2ShortMap map) {
        return Float2ShortMaps.unmodifiable(map);
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public static Float2ShortSortedMap newFloat2ShortSortedMap() {
        return newFloat2ShortSortedMap(16);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Float2ShortSortedMap newFloat2ShortSortedMap(final int size) {
        return new Float2ShortLinkedOpenHashMap(size, 0.25f);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Float2ShortSortedMap synchronize(@NotNull final Float2ShortSortedMap map) {
        return Float2ShortSortedMaps.synchronize(map);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Float2ShortSortedMap unmodifiable(@NotNull final Float2ShortSortedMap map) {
        return Float2ShortSortedMaps.unmodifiable(map);
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public static Float2ByteMap newFloat2ByteMap() {
        return newFloat2ByteMap(16);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Float2ByteMap newFloat2ByteMap(final int size) {
        return new Float2ByteOpenHashMap(size, 0.25f);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Float2ByteMap synchronize(@NotNull final Float2ByteMap map) {
        return Float2ByteMaps.synchronize(map);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Float2ByteMap unmodifiable(@NotNull final Float2ByteMap map) {
        return Float2ByteMaps.unmodifiable(map);
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public static Float2ByteSortedMap newFloat2ByteSortedMap() {
        return newFloat2ByteSortedMap(16);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Float2ByteSortedMap newFloat2ByteSortedMap(final int size) {
        return new Float2ByteLinkedOpenHashMap(size, 0.25f);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Float2ByteSortedMap synchronize(@NotNull final Float2ByteSortedMap map) {
        return Float2ByteSortedMaps.synchronize(map);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Float2ByteSortedMap unmodifiable(@NotNull final Float2ByteSortedMap map) {
        return Float2ByteSortedMaps.unmodifiable(map);
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public static Float2LongMap newFloat2LongMap() {
        return newFloat2LongMap(16);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Float2LongMap newFloat2LongMap(final int size) {
        return new Float2LongOpenHashMap(size, 0.25f);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Float2LongMap synchronize(@NotNull final Float2LongMap map) {
        return Float2LongMaps.synchronize(map);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Float2LongMap unmodifiable(@NotNull final Float2LongMap map) {
        return Float2LongMaps.unmodifiable(map);
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public static Float2LongSortedMap newFloat2LongSortedMap() {
        return newFloat2LongSortedMap(16);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Float2LongSortedMap newFloat2LongSortedMap(final int size) {
        return new Float2LongLinkedOpenHashMap(size, 0.25f);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Float2LongSortedMap synchronize(@NotNull final Float2LongSortedMap map) {
        return Float2LongSortedMaps.synchronize(map);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Float2LongSortedMap unmodifiable(@NotNull final Float2LongSortedMap map) {
        return Float2LongSortedMaps.unmodifiable(map);
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public static <T> Object2IntMap<T> newObject2IntMap() {
        return newObject2IntMap(16);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static <T> Object2IntMap<T> newObject2IntMap(final int size) {
        return new Object2IntOpenHashMap<T>(size, 0.25f);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static <T> Object2IntMap<T> synchronize(@NotNull final Object2IntMap<T> map) {
        return Object2IntMaps.synchronize(map);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static <T> Object2IntMap<T> unmodifiable(@NotNull final Object2IntMap<T> map) {
        return Object2IntMaps.unmodifiable((Object2IntMap<? extends T>)map);
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public static <T> Object2IntSortedMap<T> newObject2IntSortedMap() {
        return newObject2IntSortedMap(16);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static <T> Object2IntSortedMap<T> newObject2IntSortedMap(final int size) {
        return new Object2IntLinkedOpenHashMap<T>(size, 0.25f);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static <T> Object2IntSortedMap<T> synchronize(@NotNull final Object2IntSortedMap<T> map) {
        return Object2IntSortedMaps.synchronize(map);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static <T> Object2IntSortedMap<T> unmodifiable(@NotNull final Object2IntSortedMap<T> map) {
        return Object2IntSortedMaps.unmodifiable(map);
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public static <T> Object2BooleanMap<T> newObject2BooleanMap() {
        return newObject2BooleanMap(16);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static <T> Object2BooleanMap<T> newObject2BooleanMap(final int size) {
        return new Object2BooleanOpenHashMap<T>(size, 0.25f);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static <T> Object2BooleanMap<T> synchronize(@NotNull final Object2BooleanMap<T> map) {
        return Object2BooleanMaps.synchronize(map);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static <T> Object2BooleanMap<T> unmodifiable(@NotNull final Object2BooleanMap<T> map) {
        return Object2BooleanMaps.unmodifiable((Object2BooleanMap<? extends T>)map);
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public static <T> Object2BooleanSortedMap<T> newObject2BooleanSortedMap() {
        return newObject2BooleanSortedMap(16);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static <T> Object2BooleanSortedMap<T> newObject2BooleanSortedMap(final int size) {
        return new Object2BooleanLinkedOpenHashMap<T>(size, 0.25f);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static <T> Object2BooleanSortedMap<T> synchronize(@NotNull final Object2BooleanSortedMap<T> map) {
        return Object2BooleanSortedMaps.synchronize(map);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static <T> Object2BooleanSortedMap<T> unmodifiable(@NotNull final Object2BooleanSortedMap<T> map) {
        return Object2BooleanSortedMaps.unmodifiable(map);
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public static <T> Object2FloatMap<T> newObject2FloatMap() {
        return newObject2FloatMap(16);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static <T> Object2FloatMap<T> newObject2FloatMap(final int size) {
        return new Object2FloatOpenHashMap<T>(size, 0.25f);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static <T> Object2FloatMap<T> synchronize(@NotNull final Object2FloatMap<T> map) {
        return Object2FloatMaps.synchronize(map);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static <T> Object2FloatMap<T> unmodifiable(@NotNull final Object2FloatMap<T> map) {
        return Object2FloatMaps.unmodifiable((Object2FloatMap<? extends T>)map);
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public static <T> Object2FloatSortedMap<T> newObject2FloatSortedMap() {
        return newObject2FloatSortedMap(16);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static <T> Object2FloatSortedMap<T> newObject2FloatSortedMap(final int size) {
        return new Object2FloatLinkedOpenHashMap<T>(size, 0.25f);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static <T> Object2FloatSortedMap<T> synchronize(@NotNull final Object2FloatSortedMap<T> map) {
        return Object2FloatSortedMaps.synchronize(map);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static <T> Object2FloatSortedMap<T> unmodifiable(@NotNull final Object2FloatSortedMap<T> map) {
        return Object2FloatSortedMaps.unmodifiable(map);
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public static <K, V> Object2ObjectMap<K, V> newMap() {
        return newMap(16);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static <K, V> Object2ObjectMap<K, V> newMap(final int size) {
        return new Object2ObjectOpenHashMap<K, V>(size, 0.25f);
    }
    
    @SafeVarargs
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static <K, V> Object2ObjectMap<K, V> newMap(@NotNull final Pair<K, V>... pairs) {
        final Object2ObjectMap<K, V> result = newMap(pairs.length);
        for (final Pair<K, V> pair : pairs) {
            result.put(pair.first(), pair.second());
        }
        return result;
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static <K, V> Object2ObjectMap<K, V> synchronize(@NotNull final Object2ObjectMap<K, V> map) {
        return Object2ObjectMaps.synchronize(map);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static <K, V> Object2ObjectMap<K, V> unmodifiable(@NotNull final Object2ObjectMap<K, V> map) {
        return Object2ObjectMaps.unmodifiable((Object2ObjectMap<? extends K, ? extends V>)map);
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public static <K, V> Object2ObjectSortedMap<K, V> newObject2ObjectSortedMap() {
        return newObject2ObjectSortedMap(16);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static <K, V> Object2ObjectSortedMap<K, V> newObject2ObjectSortedMap(final int size) {
        return new Object2ObjectLinkedOpenHashMap<K, V>(size, 0.25f);
    }
    
    @SafeVarargs
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static <K, V> Object2ObjectSortedMap<K, V> newObject2ObjectSortedMap(@NotNull final Pair<K, V>... pairs) {
        final Object2ObjectSortedMap<K, V> result = newObject2ObjectSortedMap(pairs.length);
        for (final Pair<K, V> pair : pairs) {
            result.put(pair.first(), pair.second());
        }
        return result;
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static <K, V> Object2ObjectSortedMap<K, V> synchronize(@NotNull final Object2ObjectSortedMap<K, V> map) {
        return Object2ObjectSortedMaps.synchronize(map);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static <K, V> Object2ObjectSortedMap<K, V> unmodifiable(@NotNull final Object2ObjectSortedMap<K, V> map) {
        return Object2ObjectSortedMaps.unmodifiable((Object2ObjectSortedMap<K, ? extends V>)map);
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public static <T> Object2ShortMap<T> newObject2ShortMap() {
        return newObject2ShortMap(16);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static <T> Object2ShortMap<T> newObject2ShortMap(final int size) {
        return new Object2ShortOpenHashMap<T>(size, 0.25f);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static <T> Object2ShortMap<T> synchronize(@NotNull final Object2ShortMap<T> map) {
        return Object2ShortMaps.synchronize(map);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static <T> Object2ShortMap<T> unmodifiable(@NotNull final Object2ShortMap<T> map) {
        return Object2ShortMaps.unmodifiable((Object2ShortMap<? extends T>)map);
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public static <T> Object2ShortSortedMap<T> newObject2ShortSortedMap() {
        return newObject2ShortSortedMap(16);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static <T> Object2ShortSortedMap<T> newObject2ShortSortedMap(final int size) {
        return new Object2ShortLinkedOpenHashMap<T>(size, 0.25f);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static <T> Object2ShortSortedMap<T> synchronize(@NotNull final Object2ShortSortedMap<T> map) {
        return Object2ShortSortedMaps.synchronize(map);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static <T> Object2ShortSortedMap<T> unmodifiable(@NotNull final Object2ShortSortedMap<T> map) {
        return Object2ShortSortedMaps.unmodifiable(map);
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public static <T> Object2ByteMap<T> newObject2ByteMap() {
        return newObject2ByteMap(16);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static <T> Object2ByteMap<T> newObject2ByteMap(final int size) {
        return new Object2ByteOpenHashMap<T>(size, 0.25f);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static <T> Object2ByteMap<T> synchronize(@NotNull final Object2ByteMap<T> map) {
        return Object2ByteMaps.synchronize(map);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static <T> Object2ByteMap<T> unmodifiable(@NotNull final Object2ByteMap<T> map) {
        return Object2ByteMaps.unmodifiable((Object2ByteMap<? extends T>)map);
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public static <T> Object2ByteSortedMap<T> newObject2ByteSortedMap() {
        return newObject2ByteSortedMap(16);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static <T> Object2ByteSortedMap<T> newObject2ByteSortedMap(final int size) {
        return new Object2ByteLinkedOpenHashMap<T>(size, 0.25f);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static <T> Object2ByteSortedMap<T> synchronize(@NotNull final Object2ByteSortedMap<T> map) {
        return Object2ByteSortedMaps.synchronize(map);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static <T> Object2ByteSortedMap<T> unmodifiable(@NotNull final Object2ByteSortedMap<T> map) {
        return Object2ByteSortedMaps.unmodifiable(map);
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public static <T> Object2LongMap<T> newObject2LongMap() {
        return newObject2LongMap(16);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static <T> Object2LongMap<T> newObject2LongMap(final int size) {
        return new Object2LongOpenHashMap<T>(size, 0.25f);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static <T> Object2LongMap<T> synchronize(@NotNull final Object2LongMap<T> map) {
        return Object2LongMaps.synchronize(map);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static <T> Object2LongMap<T> unmodifiable(@NotNull final Object2LongMap<T> map) {
        return Object2LongMaps.unmodifiable((Object2LongMap<? extends T>)map);
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public static <T> Object2LongSortedMap<T> newObject2LongSortedMap() {
        return newObject2LongSortedMap(16);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static <T> Object2LongSortedMap<T> newObject2LongSortedMap(final int size) {
        return new Object2LongLinkedOpenHashMap<T>(size, 0.25f);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static <T> Object2LongSortedMap<T> synchronize(@NotNull final Object2LongSortedMap<T> map) {
        return Object2LongSortedMaps.synchronize(map);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static <T> Object2LongSortedMap<T> unmodifiable(@NotNull final Object2LongSortedMap<T> map) {
        return Object2LongSortedMaps.unmodifiable(map);
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public static Short2IntMap newShort2IntMap() {
        return newShort2IntMap(16);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Short2IntMap newShort2IntMap(final int size) {
        return new Short2IntOpenHashMap(size, 0.25f);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Short2IntMap synchronize(@NotNull final Short2IntMap map) {
        return Short2IntMaps.synchronize(map);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Short2IntMap unmodifiable(@NotNull final Short2IntMap map) {
        return Short2IntMaps.unmodifiable(map);
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public static Short2IntSortedMap newShort2IntSortedMap() {
        return newShort2IntSortedMap(16);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Short2IntSortedMap newShort2IntSortedMap(final int size) {
        return new Short2IntLinkedOpenHashMap(size, 0.25f);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Short2IntSortedMap synchronize(@NotNull final Short2IntSortedMap map) {
        return Short2IntSortedMaps.synchronize(map);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Short2IntSortedMap unmodifiable(@NotNull final Short2IntSortedMap map) {
        return Short2IntSortedMaps.unmodifiable(map);
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public static Short2BooleanMap newShort2BooleanMap() {
        return newShort2BooleanMap(16);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Short2BooleanMap newShort2BooleanMap(final int size) {
        return new Short2BooleanOpenHashMap(size, 0.25f);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Short2BooleanMap synchronize(@NotNull final Short2BooleanMap map) {
        return Short2BooleanMaps.synchronize(map);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Short2BooleanMap unmodifiable(@NotNull final Short2BooleanMap map) {
        return Short2BooleanMaps.unmodifiable(map);
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public static Short2BooleanSortedMap newShort2BooleanSortedMap() {
        return newShort2BooleanSortedMap(16);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Short2BooleanSortedMap newShort2BooleanSortedMap(final int size) {
        return new Short2BooleanLinkedOpenHashMap(size, 0.25f);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Short2BooleanSortedMap synchronize(@NotNull final Short2BooleanSortedMap map) {
        return Short2BooleanSortedMaps.synchronize(map);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Short2BooleanSortedMap unmodifiable(@NotNull final Short2BooleanSortedMap map) {
        return Short2BooleanSortedMaps.unmodifiable(map);
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public static Short2FloatMap newShort2FloatMap() {
        return newShort2FloatMap(16);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Short2FloatMap newShort2FloatMap(final int size) {
        return new Short2FloatOpenHashMap(size, 0.25f);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Short2FloatMap synchronize(@NotNull final Short2FloatMap map) {
        return Short2FloatMaps.synchronize(map);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Short2FloatMap unmodifiable(@NotNull final Short2FloatMap map) {
        return Short2FloatMaps.unmodifiable(map);
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public static Short2FloatSortedMap newShort2FloatSortedMap() {
        return newShort2FloatSortedMap(16);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Short2FloatSortedMap newShort2FloatSortedMap(final int size) {
        return new Short2FloatLinkedOpenHashMap(size, 0.25f);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Short2FloatSortedMap synchronize(@NotNull final Short2FloatSortedMap map) {
        return Short2FloatSortedMaps.synchronize(map);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Short2FloatSortedMap unmodifiable(@NotNull final Short2FloatSortedMap map) {
        return Short2FloatSortedMaps.unmodifiable(map);
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public static <T> Short2ObjectMap<T> newShort2ObjectMap() {
        return newShort2ObjectMap(16);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static <T> Short2ObjectMap<T> newShort2ObjectMap(final int size) {
        return new Short2ObjectOpenHashMap<T>(size, 0.25f);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static <T> Short2ObjectMap<T> synchronize(@NotNull final Short2ObjectMap<T> map) {
        return Short2ObjectMaps.synchronize(map);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static <T> Short2ObjectMap<T> unmodifiable(@NotNull final Short2ObjectMap<T> map) {
        return Short2ObjectMaps.unmodifiable((Short2ObjectMap<? extends T>)map);
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public static <T> Short2ObjectSortedMap<T> newShort2ObjectSortedMap() {
        return newShort2ObjectSortedMap(16);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static <T> Short2ObjectSortedMap<T> newShort2ObjectSortedMap(final int size) {
        return new Short2ObjectLinkedOpenHashMap<T>(size, 0.25f);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static <T> Short2ObjectSortedMap<T> synchronize(@NotNull final Short2ObjectSortedMap<T> map) {
        return Short2ObjectSortedMaps.synchronize(map);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static <T> Short2ObjectSortedMap<T> unmodifiable(@NotNull final Short2ObjectSortedMap<T> map) {
        return Short2ObjectSortedMaps.unmodifiable((Short2ObjectSortedMap<? extends T>)map);
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public static Short2ShortMap newShort2ShortMap() {
        return newShort2ShortMap(16);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Short2ShortMap newShort2ShortMap(final int size) {
        return new Short2ShortOpenHashMap(size, 0.25f);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Short2ShortMap synchronize(@NotNull final Short2ShortMap map) {
        return Short2ShortMaps.synchronize(map);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Short2ShortMap unmodifiable(@NotNull final Short2ShortMap map) {
        return Short2ShortMaps.unmodifiable(map);
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public static Short2ShortSortedMap newShort2ShortSortedMap() {
        return newShort2ShortSortedMap(16);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Short2ShortSortedMap newShort2ShortSortedMap(final int size) {
        return new Short2ShortLinkedOpenHashMap(size, 0.25f);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Short2ShortSortedMap synchronize(@NotNull final Short2ShortSortedMap map) {
        return Short2ShortSortedMaps.synchronize(map);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Short2ShortSortedMap unmodifiable(@NotNull final Short2ShortSortedMap map) {
        return Short2ShortSortedMaps.unmodifiable(map);
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public static Short2ByteMap newShort2ByteMap() {
        return newShort2ByteMap(16);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Short2ByteMap newShort2ByteMap(final int size) {
        return new Short2ByteOpenHashMap(size, 0.25f);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Short2ByteMap synchronize(@NotNull final Short2ByteMap map) {
        return Short2ByteMaps.synchronize(map);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Short2ByteMap unmodifiable(@NotNull final Short2ByteMap map) {
        return Short2ByteMaps.unmodifiable(map);
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public static Short2ByteSortedMap newShort2ByteSortedMap() {
        return newShort2ByteSortedMap(16);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Short2ByteSortedMap newShort2ByteSortedMap(final int size) {
        return new Short2ByteLinkedOpenHashMap(size, 0.25f);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Short2ByteSortedMap synchronize(@NotNull final Short2ByteSortedMap map) {
        return Short2ByteSortedMaps.synchronize(map);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Short2ByteSortedMap unmodifiable(@NotNull final Short2ByteSortedMap map) {
        return Short2ByteSortedMaps.unmodifiable(map);
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public static Short2LongMap newShort2LongMap() {
        return newShort2LongMap(16);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Short2LongMap newShort2LongMap(final int size) {
        return new Short2LongOpenHashMap(size, 0.25f);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Short2LongMap synchronize(@NotNull final Short2LongMap map) {
        return Short2LongMaps.synchronize(map);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Short2LongMap unmodifiable(@NotNull final Short2LongMap map) {
        return Short2LongMaps.unmodifiable(map);
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public static Short2LongSortedMap newShort2LongSortedMap() {
        return newShort2LongSortedMap(16);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Short2LongSortedMap newShort2LongSortedMap(final int size) {
        return new Short2LongLinkedOpenHashMap(size, 0.25f);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Short2LongSortedMap synchronize(@NotNull final Short2LongSortedMap map) {
        return Short2LongSortedMaps.synchronize(map);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Short2LongSortedMap unmodifiable(@NotNull final Short2LongSortedMap map) {
        return Short2LongSortedMaps.unmodifiable(map);
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public static Byte2IntMap newByte2IntMap() {
        return newByte2IntMap(16);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Byte2IntMap newByte2IntMap(final int size) {
        return new Byte2IntOpenHashMap(size, 0.25f);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Byte2IntMap synchronize(@NotNull final Byte2IntMap map) {
        return Byte2IntMaps.synchronize(map);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Byte2IntMap unmodifiable(@NotNull final Byte2IntMap map) {
        return Byte2IntMaps.unmodifiable(map);
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public static Byte2IntSortedMap newByte2IntSortedMap() {
        return newByte2IntSortedMap(16);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Byte2IntSortedMap newByte2IntSortedMap(final int size) {
        return new Byte2IntLinkedOpenHashMap(size, 0.25f);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Byte2IntSortedMap synchronize(@NotNull final Byte2IntSortedMap map) {
        return Byte2IntSortedMaps.synchronize(map);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Byte2IntSortedMap unmodifiable(@NotNull final Byte2IntSortedMap map) {
        return Byte2IntSortedMaps.unmodifiable(map);
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public static Byte2BooleanMap newByte2BooleanMap() {
        return newByte2BooleanMap(16);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Byte2BooleanMap newByte2BooleanMap(final int size) {
        return new Byte2BooleanOpenHashMap(size, 0.25f);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Byte2BooleanMap synchronize(@NotNull final Byte2BooleanMap map) {
        return Byte2BooleanMaps.synchronize(map);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Byte2BooleanMap unmodifiable(@NotNull final Byte2BooleanMap map) {
        return Byte2BooleanMaps.unmodifiable(map);
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public static Byte2BooleanSortedMap newByte2BooleanSortedMap() {
        return newByte2BooleanSortedMap(16);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Byte2BooleanSortedMap newByte2BooleanSortedMap(final int size) {
        return new Byte2BooleanLinkedOpenHashMap(size, 0.25f);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Byte2BooleanSortedMap synchronize(@NotNull final Byte2BooleanSortedMap map) {
        return Byte2BooleanSortedMaps.synchronize(map);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Byte2BooleanSortedMap unmodifiable(@NotNull final Byte2BooleanSortedMap map) {
        return Byte2BooleanSortedMaps.unmodifiable(map);
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public static Byte2FloatMap newByte2FloatMap() {
        return newByte2FloatMap(16);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Byte2FloatMap newByte2FloatMap(final int size) {
        return new Byte2FloatOpenHashMap(size, 0.25f);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Byte2FloatMap synchronize(@NotNull final Byte2FloatMap map) {
        return Byte2FloatMaps.synchronize(map);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Byte2FloatMap unmodifiable(@NotNull final Byte2FloatMap map) {
        return Byte2FloatMaps.unmodifiable(map);
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public static Byte2FloatSortedMap newByte2FloatSortedMap() {
        return newByte2FloatSortedMap(16);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Byte2FloatSortedMap newByte2FloatSortedMap(final int size) {
        return new Byte2FloatLinkedOpenHashMap(size, 0.25f);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Byte2FloatSortedMap synchronize(@NotNull final Byte2FloatSortedMap map) {
        return Byte2FloatSortedMaps.synchronize(map);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Byte2FloatSortedMap unmodifiable(@NotNull final Byte2FloatSortedMap map) {
        return Byte2FloatSortedMaps.unmodifiable(map);
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public static <T> Byte2ObjectMap<T> newByte2ObjectMap() {
        return newByte2ObjectMap(16);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static <T> Byte2ObjectMap<T> newByte2ObjectMap(final int size) {
        return new Byte2ObjectOpenHashMap<T>(size, 0.25f);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static <T> Byte2ObjectMap<T> synchronize(@NotNull final Byte2ObjectMap<T> map) {
        return Byte2ObjectMaps.synchronize(map);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static <T> Byte2ObjectMap<T> unmodifiable(@NotNull final Byte2ObjectMap<T> map) {
        return Byte2ObjectMaps.unmodifiable((Byte2ObjectMap<? extends T>)map);
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public static <T> Byte2ObjectSortedMap<T> newByte2ObjectSortedMap() {
        return newByte2ObjectSortedMap(16);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static <T> Byte2ObjectSortedMap<T> newByte2ObjectSortedMap(final int size) {
        return new Byte2ObjectLinkedOpenHashMap<T>(size, 0.25f);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static <T> Byte2ObjectSortedMap<T> synchronize(@NotNull final Byte2ObjectSortedMap<T> map) {
        return Byte2ObjectSortedMaps.synchronize(map);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static <T> Byte2ObjectSortedMap<T> unmodifiable(@NotNull final Byte2ObjectSortedMap<T> map) {
        return Byte2ObjectSortedMaps.unmodifiable((Byte2ObjectSortedMap<? extends T>)map);
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public static Byte2ShortMap newByte2ShortMap() {
        return newByte2ShortMap(16);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Byte2ShortMap newByte2ShortMap(final int size) {
        return new Byte2ShortOpenHashMap(size, 0.25f);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Byte2ShortMap synchronize(@NotNull final Byte2ShortMap map) {
        return Byte2ShortMaps.synchronize(map);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Byte2ShortMap unmodifiable(@NotNull final Byte2ShortMap map) {
        return Byte2ShortMaps.unmodifiable(map);
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public static Byte2ShortSortedMap newByte2ShortSortedMap() {
        return newByte2ShortSortedMap(16);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Byte2ShortSortedMap newByte2ShortSortedMap(final int size) {
        return new Byte2ShortLinkedOpenHashMap(size, 0.25f);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Byte2ShortSortedMap synchronize(@NotNull final Byte2ShortSortedMap map) {
        return Byte2ShortSortedMaps.synchronize(map);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Byte2ShortSortedMap unmodifiable(@NotNull final Byte2ShortSortedMap map) {
        return Byte2ShortSortedMaps.unmodifiable(map);
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public static Byte2ByteMap newByte2ByteMap() {
        return newByte2ByteMap(16);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Byte2ByteMap newByte2ByteMap(final int size) {
        return new Byte2ByteOpenHashMap(size, 0.25f);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Byte2ByteMap synchronize(@NotNull final Byte2ByteMap map) {
        return Byte2ByteMaps.synchronize(map);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Byte2ByteMap unmodifiable(@NotNull final Byte2ByteMap map) {
        return Byte2ByteMaps.unmodifiable(map);
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public static Byte2ByteSortedMap newByte2ByteSortedMap() {
        return newByte2ByteSortedMap(16);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Byte2ByteSortedMap newByte2ByteSortedMap(final int size) {
        return new Byte2ByteLinkedOpenHashMap(size, 0.25f);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Byte2ByteSortedMap synchronize(@NotNull final Byte2ByteSortedMap map) {
        return Byte2ByteSortedMaps.synchronize(map);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Byte2ByteSortedMap unmodifiable(@NotNull final Byte2ByteSortedMap map) {
        return Byte2ByteSortedMaps.unmodifiable(map);
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public static Byte2LongMap newByte2LongMap() {
        return newByte2LongMap(16);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Byte2LongMap newByte2LongMap(final int size) {
        return new Byte2LongOpenHashMap(size, 0.25f);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Byte2LongMap synchronize(@NotNull final Byte2LongMap map) {
        return Byte2LongMaps.synchronize(map);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Byte2LongMap unmodifiable(@NotNull final Byte2LongMap map) {
        return Byte2LongMaps.unmodifiable(map);
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public static Byte2LongSortedMap newByte2LongSortedMap() {
        return newByte2LongSortedMap(16);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Byte2LongSortedMap newByte2LongSortedMap(final int size) {
        return new Byte2LongLinkedOpenHashMap(size, 0.25f);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Byte2LongSortedMap synchronize(@NotNull final Byte2LongSortedMap map) {
        return Byte2LongSortedMaps.synchronize(map);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Byte2LongSortedMap unmodifiable(@NotNull final Byte2LongSortedMap map) {
        return Byte2LongSortedMaps.unmodifiable(map);
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public static Long2IntMap newLong2IntMap() {
        return newLong2IntMap(16);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Long2IntMap newLong2IntMap(final int size) {
        return new Long2IntOpenHashMap(size, 0.25f);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Long2IntMap synchronize(@NotNull final Long2IntMap map) {
        return Long2IntMaps.synchronize(map);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Long2IntMap unmodifiable(@NotNull final Long2IntMap map) {
        return Long2IntMaps.unmodifiable(map);
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public static Long2IntSortedMap newLong2IntSortedMap() {
        return newLong2IntSortedMap(16);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Long2IntSortedMap newLong2IntSortedMap(final int size) {
        return new Long2IntLinkedOpenHashMap(size, 0.25f);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Long2IntSortedMap synchronize(@NotNull final Long2IntSortedMap map) {
        return Long2IntSortedMaps.synchronize(map);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Long2IntSortedMap unmodifiable(@NotNull final Long2IntSortedMap map) {
        return Long2IntSortedMaps.unmodifiable(map);
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public static Long2BooleanMap newLong2BooleanMap() {
        return newLong2BooleanMap(16);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Long2BooleanMap newLong2BooleanMap(final int size) {
        return new Long2BooleanOpenHashMap(size, 0.25f);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Long2BooleanMap synchronize(@NotNull final Long2BooleanMap map) {
        return Long2BooleanMaps.synchronize(map);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Long2BooleanMap unmodifiable(@NotNull final Long2BooleanMap map) {
        return Long2BooleanMaps.unmodifiable(map);
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public static Long2BooleanSortedMap newLong2BooleanSortedMap() {
        return newLong2BooleanSortedMap(16);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Long2BooleanSortedMap newLong2BooleanSortedMap(final int size) {
        return new Long2BooleanLinkedOpenHashMap(size, 0.25f);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Long2BooleanSortedMap synchronize(@NotNull final Long2BooleanSortedMap map) {
        return Long2BooleanSortedMaps.synchronize(map);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Long2BooleanSortedMap unmodifiable(@NotNull final Long2BooleanSortedMap map) {
        return Long2BooleanSortedMaps.unmodifiable(map);
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public static Long2FloatMap newLong2FloatMap() {
        return newLong2FloatMap(16);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Long2FloatMap newLong2FloatMap(final int size) {
        return new Long2FloatOpenHashMap(size, 0.25f);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Long2FloatMap synchronize(@NotNull final Long2FloatMap map) {
        return Long2FloatMaps.synchronize(map);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Long2FloatMap unmodifiable(@NotNull final Long2FloatMap map) {
        return Long2FloatMaps.unmodifiable(map);
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public static Long2FloatSortedMap newLong2FloatSortedMap() {
        return newLong2FloatSortedMap(16);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Long2FloatSortedMap newLong2FloatSortedMap(final int size) {
        return new Long2FloatLinkedOpenHashMap(size, 0.25f);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Long2FloatSortedMap synchronize(@NotNull final Long2FloatSortedMap map) {
        return Long2FloatSortedMaps.synchronize(map);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Long2FloatSortedMap unmodifiable(@NotNull final Long2FloatSortedMap map) {
        return Long2FloatSortedMaps.unmodifiable(map);
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public static <T> Long2ObjectMap<T> newLong2ObjectMap() {
        return newLong2ObjectMap(16);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static <T> Long2ObjectMap<T> newLong2ObjectMap(final int size) {
        return new Long2ObjectOpenHashMap<T>(size, 0.25f);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static <T> Long2ObjectMap<T> synchronize(@NotNull final Long2ObjectMap<T> map) {
        return Long2ObjectMaps.synchronize(map);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static <T> Long2ObjectMap<T> unmodifiable(@NotNull final Long2ObjectMap<T> map) {
        return Long2ObjectMaps.unmodifiable((Long2ObjectMap<? extends T>)map);
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public static <T> Long2ObjectSortedMap<T> newLong2ObjectSortedMap() {
        return newLong2ObjectSortedMap(16);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static <T> Long2ObjectSortedMap<T> newLong2ObjectSortedMap(final int size) {
        return new Long2ObjectLinkedOpenHashMap<T>(size, 0.25f);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static <T> Long2ObjectSortedMap<T> synchronize(@NotNull final Long2ObjectSortedMap<T> map) {
        return Long2ObjectSortedMaps.synchronize(map);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static <T> Long2ObjectSortedMap<T> unmodifiable(@NotNull final Long2ObjectSortedMap<T> map) {
        return Long2ObjectSortedMaps.unmodifiable((Long2ObjectSortedMap<? extends T>)map);
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public static Long2ShortMap newLong2ShortMap() {
        return newLong2ShortMap(16);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Long2ShortMap newLong2ShortMap(final int size) {
        return new Long2ShortOpenHashMap(size, 0.25f);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Long2ShortMap synchronize(@NotNull final Long2ShortMap map) {
        return Long2ShortMaps.synchronize(map);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Long2ShortMap unmodifiable(@NotNull final Long2ShortMap map) {
        return Long2ShortMaps.unmodifiable(map);
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public static Long2ShortSortedMap newLong2ShortSortedMap() {
        return newLong2ShortSortedMap(16);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Long2ShortSortedMap newLong2ShortSortedMap(final int size) {
        return new Long2ShortLinkedOpenHashMap(size, 0.25f);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Long2ShortSortedMap synchronize(@NotNull final Long2ShortSortedMap map) {
        return Long2ShortSortedMaps.synchronize(map);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Long2ShortSortedMap unmodifiable(@NotNull final Long2ShortSortedMap map) {
        return Long2ShortSortedMaps.unmodifiable(map);
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public static Long2ByteMap newLong2ByteMap() {
        return newLong2ByteMap(16);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Long2ByteMap newLong2ByteMap(final int size) {
        return new Long2ByteOpenHashMap(size, 0.25f);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Long2ByteMap synchronize(@NotNull final Long2ByteMap map) {
        return Long2ByteMaps.synchronize(map);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Long2ByteMap unmodifiable(@NotNull final Long2ByteMap map) {
        return Long2ByteMaps.unmodifiable(map);
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public static Long2ByteSortedMap newLong2ByteSortedMap() {
        return newLong2ByteSortedMap(16);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Long2ByteSortedMap newLong2ByteSortedMap(final int size) {
        return new Long2ByteLinkedOpenHashMap(size, 0.25f);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Long2ByteSortedMap synchronize(@NotNull final Long2ByteSortedMap map) {
        return Long2ByteSortedMaps.synchronize(map);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Long2ByteSortedMap unmodifiable(@NotNull final Long2ByteSortedMap map) {
        return Long2ByteSortedMaps.unmodifiable(map);
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public static Long2LongMap newLong2LongMap() {
        return newLong2LongMap(16);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Long2LongMap newLong2LongMap(final int size) {
        return new Long2LongOpenHashMap(size, 0.25f);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Long2LongMap synchronize(@NotNull final Long2LongMap map) {
        return Long2LongMaps.synchronize(map);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Long2LongMap unmodifiable(@NotNull final Long2LongMap map) {
        return Long2LongMaps.unmodifiable(map);
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public static Long2LongSortedMap newLong2LongSortedMap() {
        return newLong2LongSortedMap(16);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Long2LongSortedMap newLong2LongSortedMap(final int size) {
        return new Long2LongLinkedOpenHashMap(size, 0.25f);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Long2LongSortedMap synchronize(@NotNull final Long2LongSortedMap map) {
        return Long2LongSortedMaps.synchronize(map);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Long2LongSortedMap unmodifiable(@NotNull final Long2LongSortedMap map) {
        return Long2LongSortedMaps.unmodifiable(map);
    }
    
    private FastMap() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
}
