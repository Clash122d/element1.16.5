// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.collection.internal.SetInitializerProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.collection.internal.MapInitializerProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.collection.internal.ListInitializerProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.collection.internal.BagInitializerProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.collection.internal.ArrayInitializerProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetchable;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchTiming;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.CollectionPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.CollectionClassification;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public class InitializerProducerBuilder
{
    public static CollectionInitializerProducer createInitializerProducer(final NavigablePath navigablePath, final PluralAttributeMapping attributeMapping, final CollectionClassification classification, final FetchParent fetchParent, final boolean selected, final Fetch indexFetch, final Fetch elementFetch, final DomainResultCreationState creationState) {
        switch (classification) {
            case ARRAY: {
                return createArrayInitializerProducer(navigablePath, attributeMapping, fetchParent, selected, indexFetch, elementFetch, creationState);
            }
            case BAG:
            case ID_BAG: {
                return createBagInitializerProducer(navigablePath, attributeMapping, fetchParent, selected, elementFetch, creationState);
            }
            case LIST: {
                return createListInitializerProducer(navigablePath, attributeMapping, fetchParent, selected, indexFetch, elementFetch, creationState);
            }
            case MAP:
            case ORDERED_MAP:
            case SORTED_MAP: {
                return createMapInitializerProducer(navigablePath, attributeMapping, fetchParent, selected, indexFetch, elementFetch, creationState);
            }
            case SET:
            case ORDERED_SET:
            case SORTED_SET: {
                return createSetInitializerProducer(navigablePath, attributeMapping, fetchParent, selected, elementFetch, creationState);
            }
            default: {
                throw new IllegalArgumentException("Unknown CollectionClassification : " + classification);
            }
        }
    }
    
    public static CollectionInitializerProducer createArrayInitializerProducer(final NavigablePath navigablePath, final PluralAttributeMapping attributeMapping, final FetchParent fetchParent, final boolean selected, Fetch indexFetch, Fetch elementFetch, final DomainResultCreationState creationState) {
        if (indexFetch == null) {
            indexFetch = fetchParent.generateFetchableFetch(attributeMapping.getIndexDescriptor(), navigablePath.append(CollectionPart.Nature.INDEX.getName()), FetchTiming.IMMEDIATE, selected, null, creationState);
        }
        if (elementFetch == null) {
            elementFetch = fetchParent.generateFetchableFetch(attributeMapping.getElementDescriptor(), navigablePath.append(CollectionPart.Nature.ELEMENT.getName()), FetchTiming.IMMEDIATE, selected, null, creationState);
        }
        return new ArrayInitializerProducer(attributeMapping, indexFetch, elementFetch);
    }
    
    public static CollectionInitializerProducer createBagInitializerProducer(final NavigablePath navigablePath, final PluralAttributeMapping attributeMapping, final FetchParent fetchParent, final boolean selected, Fetch elementFetch, final DomainResultCreationState creationState) {
        Fetch idBagIdFetch;
        if (attributeMapping.getIdentifierDescriptor() != null) {
            idBagIdFetch = fetchParent.generateFetchableFetch(attributeMapping.getIdentifierDescriptor(), navigablePath.append(CollectionPart.Nature.ID.getName()), FetchTiming.IMMEDIATE, selected, null, creationState);
        }
        else {
            idBagIdFetch = null;
        }
        if (elementFetch == null) {
            elementFetch = fetchParent.generateFetchableFetch(attributeMapping.getElementDescriptor(), navigablePath.append(CollectionPart.Nature.ELEMENT.getName()), FetchTiming.IMMEDIATE, selected, null, creationState);
        }
        return new BagInitializerProducer(attributeMapping, idBagIdFetch, elementFetch);
    }
    
    public static CollectionInitializerProducer createListInitializerProducer(final NavigablePath navigablePath, final PluralAttributeMapping attributeMapping, final FetchParent fetchParent, final boolean selected, Fetch indexFetch, Fetch elementFetch, final DomainResultCreationState creationState) {
        if (indexFetch == null) {
            indexFetch = fetchParent.generateFetchableFetch(attributeMapping.getIndexDescriptor(), navigablePath.append(CollectionPart.Nature.INDEX.getName()), FetchTiming.IMMEDIATE, selected, null, creationState);
        }
        if (elementFetch == null) {
            elementFetch = fetchParent.generateFetchableFetch(attributeMapping.getElementDescriptor(), navigablePath.append(CollectionPart.Nature.ELEMENT.getName()), FetchTiming.IMMEDIATE, selected, null, creationState);
        }
        return new ListInitializerProducer(attributeMapping, indexFetch, elementFetch);
    }
    
    public static CollectionInitializerProducer createMapInitializerProducer(final NavigablePath navigablePath, final PluralAttributeMapping attributeMapping, final FetchParent fetchParent, final boolean selected, Fetch indexFetch, Fetch elementFetch, final DomainResultCreationState creationState) {
        assert attributeMapping.getIndexDescriptor() != null;
        if (indexFetch == null) {
            indexFetch = fetchParent.generateFetchableFetch(attributeMapping.getIndexDescriptor(), navigablePath.append(CollectionPart.Nature.INDEX.getName()), FetchTiming.IMMEDIATE, selected, null, creationState);
        }
        if (elementFetch == null) {
            elementFetch = fetchParent.generateFetchableFetch(attributeMapping.getElementDescriptor(), navigablePath.append(CollectionPart.Nature.ELEMENT.getName()), FetchTiming.IMMEDIATE, selected, null, creationState);
        }
        return new MapInitializerProducer(attributeMapping, indexFetch, elementFetch);
    }
    
    public static CollectionInitializerProducer createSetInitializerProducer(final NavigablePath navigablePath, final PluralAttributeMapping attributeMapping, final FetchParent fetchParent, final boolean selected, Fetch elementFetch, final DomainResultCreationState creationState) {
        if (elementFetch == null) {
            elementFetch = fetchParent.generateFetchableFetch(attributeMapping.getElementDescriptor(), navigablePath.append(CollectionPart.Nature.ELEMENT.getName()), FetchTiming.IMMEDIATE, selected, null, creationState);
        }
        return new SetInitializerProducer(attributeMapping, elementFetch);
    }
    
    public static CollectionInitializerProducer createCollectionTypeWrapperInitializerProducer(final NavigablePath navigablePath, final PluralAttributeMapping attributeMapping, final CollectionClassification classification, final FetchParent fetchParent, final boolean selected, final Fetch indexFetch, final Fetch elementFetch, final DomainResultCreationState creationState) {
        switch (classification) {
            case ARRAY: {
                return createArrayInitializerProducer(navigablePath, attributeMapping, fetchParent, selected, indexFetch, elementFetch, creationState);
            }
            case BAG:
            case ID_BAG: {
                assert indexFetch == null;
                return createBagInitializerProducer(navigablePath, attributeMapping, fetchParent, selected, elementFetch, creationState);
            }
            case LIST: {
                return createListInitializerProducer(navigablePath, attributeMapping, fetchParent, selected, indexFetch, elementFetch, creationState);
            }
            case MAP:
            case ORDERED_MAP:
            case SORTED_MAP: {
                return createMapInitializerProducer(navigablePath, attributeMapping, fetchParent, selected, indexFetch, elementFetch, creationState);
            }
            case SET:
            case ORDERED_SET:
            case SORTED_SET: {
                return createSetInitializerProducer(navigablePath, attributeMapping, fetchParent, selected, elementFetch, creationState);
            }
            default: {
                throw new IllegalArgumentException("Unknown CollectionClassification : " + classification);
            }
        }
    }
    
    private InitializerProducerBuilder() {
    }
}
