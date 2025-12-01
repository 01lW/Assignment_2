/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/*
 * RESTful API for the Orb entity.
 * Provides endpoints to Create, Read, Update, and Delete Orbs.
 * Each response includes the proper HTTP status code.
 */
package cst8218.nguy1078.orbgame.service;

import cst8218.nguy1078.orbgame.entity.Orb;
import cst8218.nguy1078.orbgame.business.OrbFacade;
import jakarta.ejb.EJB;
import jakarta.ejb.Stateless;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;

@Stateless
@Path("orb")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class OrbFacadeREST {

    @EJB
    private OrbFacade orbFacade;

    // ---------------------------------------------------------------
    // GET all Orbs
    // ---------------------------------------------------------------
    @GET
    public Response findAllOrbs() {
        List<Orb> list = orbFacade.findAll();
        return Response.ok(list).build(); // 200 OK
    }

    // ---------------------------------------------------------------
    // GET Orb by id
    // ---------------------------------------------------------------
    @GET
    @Path("{id}")
    public Response findOrb(@PathParam("id") Long id) {
        Orb o = orbFacade.find(id);
        if (o == null) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("Orb with id " + id + " not found").build();
        }
        return Response.ok(o).build(); // 200 OK
    }

    // ---------------------------------------------------------------
    // GET count of Orbs in database
    // ---------------------------------------------------------------
    @GET
    @Path("count")
    @Produces(MediaType.TEXT_PLAIN)
    public Response countOrbs() {
        int count = orbFacade.findAll().size();
        return Response.ok(String.valueOf(count)).build(); // 200 OK
    }

    // ---------------------------------------------------------------
    // POST new Orb (create)
    // ---------------------------------------------------------------
    @POST
    public Response createOrb(Orb entity) {
        if (entity.getId() != null) {
            // client tried to set id manually
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("New Orb must not have an id").build();
        }
        orbFacade.create(entity);
        return Response.status(Response.Status.CREATED).entity(entity).build();
    }

    // ---------------------------------------------------------------
    // PATCH update selected fields
    // ---------------------------------------------------------------
    @PATCH
    @Path("{id}")
    public Response patchOrb(@PathParam("id") Long id, Orb updates) {
        Orb existing = orbFacade.find(id);
        if (existing == null) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("Orb with id " + id + " not found").build();
        }
        if (updates.getId() != null && !updates.getId().equals(id)) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("ID mismatch between URL and body").build();
        }

        // Update only non-null fields
        if (updates.getX() != null) existing.setX(updates.getX());
        if (updates.getY() != null) existing.setY(updates.getY());
        if (updates.getxSpeed() != null) existing.setxSpeed(updates.getxSpeed());
        if (updates.getySpeed() != null) existing.setySpeed(updates.getySpeed());
        if (updates.getSize() != null) existing.setSize(updates.getSize());

        orbFacade.edit(existing);
        return Response.ok(existing).build(); // 200 OK
    }

    // ---------------------------------------------------------------
    // PUT replace an Orb completely
    // ---------------------------------------------------------------
    @PUT
    @Path("{id}")
    public Response putOrb(@PathParam("id") Long id, Orb newOrb) {
        Orb existing = orbFacade.find(id);
        if (existing == null) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("Orb with id " + id + " not found").build();
        }
        if (newOrb.getId() != null && !newOrb.getId().equals(id)) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("ID mismatch between URL and body").build();
        }

        // Replace everything; set defaults for missing values
        if (newOrb.getX() == null) newOrb.setX(0);
        if (newOrb.getY() == null) newOrb.setY(0);
        if (newOrb.getxSpeed() == null) newOrb.setxSpeed(0);
        if (newOrb.getySpeed() == null) newOrb.setySpeed(0);
        if (newOrb.getSize() == null) newOrb.setSize(Orb.INITIAL_SIZE);

        newOrb.setId(id);
        orbFacade.edit(newOrb);
        return Response.ok(newOrb).build(); // 200 OK
    }

    // ---------------------------------------------------------------
    // PUT on root (not allowed)
    // ---------------------------------------------------------------
    @PUT
    public Response putNotAllowed() {
        return Response.status(Response.Status.METHOD_NOT_ALLOWED)
                .entity("PUT on the root resource is not allowed").build();
    }

    // ---------------------------------------------------------------
    // DELETE Orb
    // ---------------------------------------------------------------
    @DELETE
    @Path("{id}")
    public Response removeOrb(@PathParam("id") Long id) {
        Orb o = orbFacade.find(id);
        if (o == null) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("Orb with id " + id + " not found").build();
        }
        orbFacade.remove(o);
        return Response.noContent().build(); // 204 No Content
    }
}

