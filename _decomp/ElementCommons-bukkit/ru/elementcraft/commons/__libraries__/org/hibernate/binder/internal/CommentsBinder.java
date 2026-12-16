// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.binder.internal;

import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Component;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Comment;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.AnnotationException;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Property;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.binder.AttributeBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Comments;
import ru.elementcraft.commons.__libraries__.org.hibernate.binder.TypeBinder;

public class CommentsBinder implements TypeBinder<Comments>, AttributeBinder<Comments>
{
    @Override
    public void bind(final Comments comments, final MetadataBuildingContext context, final PersistentClass entity, final Property property) {
        final CommentBinder commentBinder = new CommentBinder();
        final Set<String> ons = new HashSet<String>(comments.value().length);
        for (final Comment comment : comments.value()) {
            if (!ons.add(comment.on())) {
                throw new AnnotationException("Multiple '@Comment' annotations of '" + property.getName() + "' had the same 'on'");
            }
            commentBinder.bind(comment, context, entity, property);
        }
    }
    
    @Override
    public void bind(final Comments comments, final MetadataBuildingContext context, final PersistentClass entity) {
        final CommentBinder commentBinder = new CommentBinder();
        final Set<String> ons = new HashSet<String>(comments.value().length);
        for (final Comment comment : comments.value()) {
            if (!ons.add(comment.on())) {
                throw new AnnotationException("Multiple '@Comment' annotations of entity '" + entity.getEntityName() + "' had the same 'on'");
            }
            commentBinder.bind(comment, context, entity);
        }
    }
    
    @Override
    public void bind(final Comments comments, final MetadataBuildingContext context, final Component embeddable) {
        throw new AnnotationException("Embeddable class '" + embeddable.getComponentClassName() + "' was annotated '@Comment' (annotate its attributes instead)");
    }
}
