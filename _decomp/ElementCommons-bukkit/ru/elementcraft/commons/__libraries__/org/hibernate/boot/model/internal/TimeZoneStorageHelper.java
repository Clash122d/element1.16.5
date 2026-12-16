// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal;

import java.time.ZonedDateTime;
import java.time.OffsetDateTime;
import java.time.OffsetTime;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.TimeZoneSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.TimeZoneStorageStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.TimeZoneStorage;
import ru.elementcraft.commons.__libraries__.org.hibernate.usertype.internal.OffsetTimeCompositeUserType;
import ru.elementcraft.commons.__libraries__.org.hibernate.usertype.internal.ZonedDateTimeCompositeUserType;
import ru.elementcraft.commons.__libraries__.org.hibernate.usertype.internal.OffsetDateTimeCompositeUserType;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XAnnotatedElement;
import ru.elementcraft.commons.__libraries__.org.hibernate.usertype.CompositeUserType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XProperty;

public class TimeZoneStorageHelper
{
    private static final String OFFSET_TIME_CLASS;
    private static final String OFFSET_DATETIME_CLASS;
    private static final String ZONED_DATETIME_CLASS;
    
    static Class<? extends CompositeUserType<?>> resolveTimeZoneStorageCompositeUserType(final XProperty property, final XClass returnedClass, final MetadataBuildingContext context) {
        if (useColumnForTimeZoneStorage(property, context)) {
            final String returnedClassName = returnedClass.getName();
            if (TimeZoneStorageHelper.OFFSET_DATETIME_CLASS.equals(returnedClassName)) {
                return OffsetDateTimeCompositeUserType.class;
            }
            if (TimeZoneStorageHelper.ZONED_DATETIME_CLASS.equals(returnedClassName)) {
                return ZonedDateTimeCompositeUserType.class;
            }
            if (TimeZoneStorageHelper.OFFSET_TIME_CLASS.equals(returnedClassName)) {
                return OffsetTimeCompositeUserType.class;
            }
        }
        return null;
    }
    
    private static boolean isTemporalWithTimeZoneClass(final String returnedClassName) {
        return TimeZoneStorageHelper.OFFSET_DATETIME_CLASS.equals(returnedClassName) || TimeZoneStorageHelper.ZONED_DATETIME_CLASS.equals(returnedClassName) || isOffsetTimeClass(returnedClassName);
    }
    
    public static boolean isOffsetTimeClass(final XAnnotatedElement element) {
        if (element instanceof XProperty) {
            final XProperty property = (XProperty)element;
            return isOffsetTimeClass(property.getType().getName());
        }
        return false;
    }
    
    private static boolean isOffsetTimeClass(final String returnedClassName) {
        return TimeZoneStorageHelper.OFFSET_TIME_CLASS.equals(returnedClassName);
    }
    
    static boolean useColumnForTimeZoneStorage(final XAnnotatedElement element, final MetadataBuildingContext context) {
        final TimeZoneStorage timeZoneStorage = element.getAnnotation(TimeZoneStorage.class);
        if (timeZoneStorage == null) {
            if (element instanceof XProperty) {
                final XProperty property = (XProperty)element;
                return isTemporalWithTimeZoneClass(property.getType().getName()) && context.getBuildingOptions().getDefaultTimeZoneStorage() == TimeZoneStorageStrategy.COLUMN;
            }
            return false;
        }
        else {
            switch (timeZoneStorage.value()) {
                case COLUMN: {
                    return true;
                }
                case AUTO: {
                    return context.getBuildingOptions().getTimeZoneSupport() != TimeZoneSupport.NATIVE;
                }
                default: {
                    return false;
                }
            }
        }
    }
    
    static {
        OFFSET_TIME_CLASS = OffsetTime.class.getName();
        OFFSET_DATETIME_CLASS = OffsetDateTime.class.getName();
        ZONED_DATETIME_CLASS = ZonedDateTime.class.getName();
    }
}
