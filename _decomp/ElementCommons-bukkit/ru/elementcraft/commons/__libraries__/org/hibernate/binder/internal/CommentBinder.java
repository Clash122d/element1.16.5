// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.binder.internal;

import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Component;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Join;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Table;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Value;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Column;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.AnnotationException;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.OneToMany;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Property;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.binder.TypeBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Comment;
import ru.elementcraft.commons.__libraries__.org.hibernate.binder.AttributeBinder;

public class CommentBinder implements AttributeBinder<Comment>, TypeBinder<Comment>
{
    @Override
    public void bind(final Comment comment, final MetadataBuildingContext context, final PersistentClass entity, final Property property) {
        final String text = comment.value();
        final String on = comment.on();
        final Value value = property.getValue();
        if (value instanceof OneToMany) {
            throw new AnnotationException("One to many association '" + property.getName() + "' was annotated '@Comment'");
        }
        if (!(value instanceof Collection)) {
            for (final Column column : value.getColumns()) {
                if (on.isEmpty() || column.getName().equalsIgnoreCase(on)) {
                    column.setComment(text);
                    return;
                }
            }
            throw new AnnotationException("No matching column for '@Comment(on=\"" + on + "\")'");
        }
        final Collection collection = (Collection)value;
        final Table table = collection.getCollectionTable();
        if (on.isEmpty() || table.getName().equalsIgnoreCase(on)) {
            table.setComment(text);
            return;
        }
        for (final Column column2 : table.getColumns()) {
            if (column2.getName().equalsIgnoreCase(on)) {
                column2.setComment(text);
                return;
            }
        }
        throw new AnnotationException("No matching column for '@Comment(on=\"" + on + "\")'");
    }
    
    @Override
    public void bind(final Comment comment, final MetadataBuildingContext context, final PersistentClass entity) {
        final String text = comment.value();
        final String on = comment.on();
        final Table primary = entity.getTable();
        if (on.isEmpty() || primary.getName().equalsIgnoreCase(on)) {
            primary.setComment(text);
            return;
        }
        for (final Join join : entity.getJoins()) {
            final Table secondary = join.getTable();
            if (secondary.getName().equalsIgnoreCase(on)) {
                secondary.setComment(text);
                return;
            }
        }
        throw new AnnotationException("No matching column for '@Comment(on=\"" + on + "\")'");
    }
    
    @Override
    public void bind(final Comment comment, final MetadataBuildingContext context, final Component embeddable) {
        throw new AnnotationException("Embeddable class '" + embeddable.getComponentClassName() + "' was annotated '@Comment' (annotate its attributes instead)");
    }
}
