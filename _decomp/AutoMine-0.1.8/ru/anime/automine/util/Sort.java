// 
// Decompiled by Procyon v0.6.0
// 

package ru.anime.automine.util;

import java.util.Iterator;
import java.util.Collections;
import java.util.Comparator;
import ru.anime.automine.automine.TypeMine;
import java.util.List;

public class Sort
{
    public static List<TypeMine> sort(final List<TypeMine> typeMineList) {
        Collections.sort(typeMineList, new Comparator<TypeMine>() {
            @Override
            public int compare(final TypeMine type1, final TypeMine type2) {
                return Integer.compare(type1.getChance(), type2.getChance());
            }
        });
        for (final TypeMine typeMine : typeMineList) {
            Collections.sort(typeMine.getBlockList(), new Comparator<Pair<Float, String>>() {
                @Override
                public int compare(final Pair<Float, String> pair1, final Pair<Float, String> pair2) {
                    return Float.compare(pair1.getKey(), pair2.getKey());
                }
            });
        }
        return typeMineList;
    }
}
