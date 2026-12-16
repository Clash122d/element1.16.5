// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ordering.ast;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.internal.BasicDotIdentifierConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ordering.TranslationContext;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;

public class PathConsumer
{
    private static final Logger log;
    private final TranslationContext translationContext;
    private final SequencePart rootSequencePart;
    private StringBuilder pathSoFar;
    private SequencePart currentPart;
    
    public PathConsumer(final PluralAttributeMapping pluralAttributeMapping, final TranslationContext translationContext) {
        this.pathSoFar = new StringBuilder();
        this.translationContext = translationContext;
        this.rootSequencePart = new RootSequencePart(pluralAttributeMapping);
    }
    
    public SequencePart getConsumedPart() {
        return this.currentPart;
    }
    
    public void consumeIdentifier(final String unquotedIdentifier, final String identifier, final boolean isBase, final boolean isTerminal) {
        if (isBase) {
            this.reset();
        }
        if (this.pathSoFar.length() != 0) {
            this.pathSoFar.append('.');
        }
        this.pathSoFar.append(unquotedIdentifier);
        PathConsumer.log.tracef("BasicDotIdentifierHandler#consumeIdentifier( %s, %s, %s ) - %s", unquotedIdentifier, isBase, isTerminal, this.pathSoFar);
        this.currentPart = this.currentPart.resolvePathPart(unquotedIdentifier, identifier, isTerminal, this.translationContext);
    }
    
    private void reset() {
        this.pathSoFar.setLength();
        this.currentPart = this.rootSequencePart;
    }
    
    static {
        log = Logger.getLogger(BasicDotIdentifierConsumer.class);
    }
}
