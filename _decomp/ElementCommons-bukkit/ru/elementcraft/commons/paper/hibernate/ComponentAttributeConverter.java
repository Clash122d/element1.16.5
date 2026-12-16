// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.paper.hibernate;

import net.kyori.adventure.text.serializer.ComponentSerializer;
import net.kyori.adventure.text.serializer.gson.GsonComponentSerializer;
import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import net.kyori.adventure.text.Component;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.AttributeConverter;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000\u001c
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u000e
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\u0006\u001a	\u0018\u00010\u0003¢\u0006\u0002\b\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016J\u0019\u0010	\u001a	\u0018\u00010\u0002¢\u0006\u0002\b\u00072\b\u0010
                                                   \u001a\u0004\u0018\u00010\u0003H\u0016¨\u0006\u000b""" }, d2 = { "Lru/elementcraft/commons/paper/hibernate/ComponentAttributeConverter;", "Lru/elementcraft/commons/__libraries__/jakarta/persistence/AttributeConverter;", "Lnet/kyori/adventure/text/Component;", "", "<init>", "()V", "convertToDatabaseColumn", "Lorg/jetbrains/annotations/NotNull;", "attribute", "convertToEntityAttribute", "dbData", "paper" })
@SourceDebugExtension({ """
                        SMAP
                        ComponentAttributeConverter.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 ComponentAttributeConverter.kt
                        ru/elementcraft/commons/paper/hibernate/ComponentAttributeConverter
                        + 2 fake.kt
                        kotlin/jvm/internal/FakeKt
                        *L
                        1#1,15:1
                        1#2:16
                        *E
                        """ })
public final class ComponentAttributeConverter implements AttributeConverter<Component, String>
{
    @Nullable
    @Override
    public String convertToDatabaseColumn(@Nullable final Component attribute) {
        String s;
        if (attribute != null) {
            final Component it = attribute;
            final int n = 0;
            s = ((ComponentSerializer<Component, O, String>)GsonComponentSerializer.gson()).serialize(it);
        }
        else {
            s = null;
        }
        return s;
    }
    
    @Nullable
    @Override
    public Component convertToEntityAttribute(@Nullable final String dbData) {
        Component deserialize;
        if (dbData != null) {
            final String it = dbData;
            final int n = 0;
            deserialize = ((ComponentSerializer<I, Component, String>)GsonComponentSerializer.gson()).deserialize(it);
        }
        else {
            deserialize = null;
        }
        return deserialize;
    }
}
