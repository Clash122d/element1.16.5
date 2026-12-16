// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.actions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.database.DatabaseGetUniversitiesQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.database.DatabaseGetSchoolsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.database.DatabaseGetSchoolClassesQueryWithNew;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.database.DatabaseGetRegionsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.database.DatabaseGetMetroStationsByIdQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.database.DatabaseGetMetroStationsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.database.DatabaseGetFacultiesQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.database.DatabaseGetCountriesByIdQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.database.DatabaseGetCountriesQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.database.DatabaseGetCitiesByIdQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.database.DatabaseGetCitiesQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiMethod;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.database.DatabaseGetChairsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractAction;

public class Database extends AbstractAction
{
    public Database(final VkApiClient client) {
        super(client);
    }
    
    @ApiMethod("database.getChairs")
    public DatabaseGetChairsQuery getChairs(final UserActor actor, final Integer facultyId) {
        return new DatabaseGetChairsQuery(this.getClient(), actor, facultyId);
    }
    
    @ApiMethod("database.getChairs")
    public DatabaseGetChairsQuery getChairs(final UserActor actor) {
        return new DatabaseGetChairsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("database.getChairs")
    public DatabaseGetChairsQuery getChairs(final ServiceActor actor, final Integer facultyId) {
        return new DatabaseGetChairsQuery(this.getClient(), actor, facultyId);
    }
    
    @ApiMethod("database.getChairs")
    public DatabaseGetChairsQuery getChairs(final ServiceActor actor) {
        return new DatabaseGetChairsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("database.getCities")
    public DatabaseGetCitiesQuery getCities(final UserActor actor) {
        return new DatabaseGetCitiesQuery(this.getClient(), actor);
    }
    
    @ApiMethod("database.getCitiesById")
    public DatabaseGetCitiesByIdQuery getCitiesById(final UserActor actor) {
        return new DatabaseGetCitiesByIdQuery(this.getClient(), actor);
    }
    
    @ApiMethod("database.getCitiesById")
    public DatabaseGetCitiesByIdQuery getCitiesById(final ServiceActor actor) {
        return new DatabaseGetCitiesByIdQuery(this.getClient(), actor);
    }
    
    @ApiMethod("database.getCountries")
    public DatabaseGetCountriesQuery getCountries(final UserActor actor) {
        return new DatabaseGetCountriesQuery(this.getClient(), actor);
    }
    
    @ApiMethod("database.getCountriesById")
    public DatabaseGetCountriesByIdQuery getCountriesById(final UserActor actor) {
        return new DatabaseGetCountriesByIdQuery(this.getClient(), actor);
    }
    
    @ApiMethod("database.getCountriesById")
    public DatabaseGetCountriesByIdQuery getCountriesById(final ServiceActor actor) {
        return new DatabaseGetCountriesByIdQuery(this.getClient(), actor);
    }
    
    @ApiMethod("database.getFaculties")
    public DatabaseGetFacultiesQuery getFaculties(final UserActor actor, final Integer universityId) {
        return new DatabaseGetFacultiesQuery(this.getClient(), actor, universityId);
    }
    
    @ApiMethod("database.getFaculties")
    public DatabaseGetFacultiesQuery getFaculties(final UserActor actor) {
        return new DatabaseGetFacultiesQuery(this.getClient(), actor);
    }
    
    @ApiMethod("database.getFaculties")
    public DatabaseGetFacultiesQuery getFaculties(final ServiceActor actor, final Integer universityId) {
        return new DatabaseGetFacultiesQuery(this.getClient(), actor, universityId);
    }
    
    @ApiMethod("database.getFaculties")
    public DatabaseGetFacultiesQuery getFaculties(final ServiceActor actor) {
        return new DatabaseGetFacultiesQuery(this.getClient(), actor);
    }
    
    @ApiMethod("database.getMetroStations")
    public DatabaseGetMetroStationsQuery getMetroStations(final UserActor actor, final Integer cityId) {
        return new DatabaseGetMetroStationsQuery(this.getClient(), actor, cityId);
    }
    
    @ApiMethod("database.getMetroStations")
    public DatabaseGetMetroStationsQuery getMetroStations(final UserActor actor) {
        return new DatabaseGetMetroStationsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("database.getMetroStations")
    public DatabaseGetMetroStationsQuery getMetroStations(final ServiceActor actor, final Integer cityId) {
        return new DatabaseGetMetroStationsQuery(this.getClient(), actor, cityId);
    }
    
    @ApiMethod("database.getMetroStations")
    public DatabaseGetMetroStationsQuery getMetroStations(final ServiceActor actor) {
        return new DatabaseGetMetroStationsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("database.getMetroStationsById")
    public DatabaseGetMetroStationsByIdQuery getMetroStationsById(final UserActor actor) {
        return new DatabaseGetMetroStationsByIdQuery(this.getClient(), actor);
    }
    
    @ApiMethod("database.getMetroStationsById")
    public DatabaseGetMetroStationsByIdQuery getMetroStationsById(final ServiceActor actor) {
        return new DatabaseGetMetroStationsByIdQuery(this.getClient(), actor);
    }
    
    @ApiMethod("database.getRegions")
    public DatabaseGetRegionsQuery getRegions(final UserActor actor) {
        return new DatabaseGetRegionsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("database.getRegions")
    public DatabaseGetRegionsQuery getRegions(final ServiceActor actor) {
        return new DatabaseGetRegionsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("database.getSchoolClasses")
    public DatabaseGetSchoolClassesQueryWithNew getSchoolClassesNew(final UserActor actor) {
        return new DatabaseGetSchoolClassesQueryWithNew(this.getClient(), actor);
    }
    
    @ApiMethod("database.getSchoolClasses")
    public DatabaseGetSchoolClassesQueryWithNew getSchoolClassesNew(final ServiceActor actor) {
        return new DatabaseGetSchoolClassesQueryWithNew(this.getClient(), actor);
    }
    
    @ApiMethod("database.getSchools")
    public DatabaseGetSchoolsQuery getSchools(final UserActor actor, final Integer cityId) {
        return new DatabaseGetSchoolsQuery(this.getClient(), actor, cityId);
    }
    
    @ApiMethod("database.getSchools")
    public DatabaseGetSchoolsQuery getSchools(final UserActor actor) {
        return new DatabaseGetSchoolsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("database.getSchools")
    public DatabaseGetSchoolsQuery getSchools(final ServiceActor actor, final Integer cityId) {
        return new DatabaseGetSchoolsQuery(this.getClient(), actor, cityId);
    }
    
    @ApiMethod("database.getSchools")
    public DatabaseGetSchoolsQuery getSchools(final ServiceActor actor) {
        return new DatabaseGetSchoolsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("database.getUniversities")
    public DatabaseGetUniversitiesQuery getUniversities(final UserActor actor) {
        return new DatabaseGetUniversitiesQuery(this.getClient(), actor);
    }
    
    @ApiMethod("database.getUniversities")
    public DatabaseGetUniversitiesQuery getUniversities(final ServiceActor actor) {
        return new DatabaseGetUniversitiesQuery(this.getClient(), actor);
    }
}
