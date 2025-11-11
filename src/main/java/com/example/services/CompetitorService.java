package com.example.services;

import com.example.PersistenceManager;
import com.example.models.Competitor;
import com.example.models.CompetitorDTO;
import com.example.models.Product;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.*;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import java.util.List;
import org.json.simple.JSONObject;

@Path("/competitors")
@Produces(MediaType.APPLICATION_JSON)
public class CompetitorService {

    private EntityManager getEntityManager() {
        return PersistenceManager.getInstance()
                .getEntityManagerFactory()
                .createEntityManager();
    }

    @GET
    public Response getAll() {
        EntityManager em = getEntityManager();
        List<Competitor> competitors = em.createQuery("SELECT u FROM Competitor u ORDER BY u.surname ASC", Competitor.class)
                                         .getResultList();
        em.close();

        return Response.ok(competitors)
                .header("Access-Control-Allow-Origin", "*")
                .build();
    }

    @GET
    @Path("/{name}")
    public Response getByName(@PathParam("name") String name) {
        EntityManager em = getEntityManager();
        Query q = em.createQuery("SELECT c FROM Competitor c WHERE c.name = :name");
        q.setParameter("name", name);
        List<Competitor> competitors = q.getResultList();
        em.close();

        return Response.ok(competitors)
                .header("Access-Control-Allow-Origin", "*")
                .build();
    }

    @POST
    @Path("/add")
    public Response createCompetitor(CompetitorDTO dto) {
        EntityManager em = getEntityManager();
        JSONObject rta = new JSONObject();

        Competitor c = new Competitor();
        c.setName(dto.getName());
        c.setSurname(dto.getSurname());
        c.setAge(dto.getAge());
        c.setTelephone(dto.getTelephone());
        c.setCellphone(dto.getCellphone());
        c.setAddress(dto.getAddress());
        c.setCity(dto.getCity());
        c.setCountry(dto.getCountry());
        c.setVehicle(dto.getVehicle());
        c.setProduct(dto.getProduct());

        try {
            em.getTransaction().begin();
            em.persist(c);
            em.getTransaction().commit();
            em.refresh(c);
            rta.put("competitor_id", c.getId());
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
            return Response.serverError()
                    .entity("Error al crear Competitor: " + e.getMessage())
                    .build();
        } finally {
            em.close();
        }

        return Response.ok(rta.toJSONString())
                .header("Access-Control-Allow-Origin", "*")
                .build();
    }

    @GET
    @Path("/startswithA")
    public Response getCompetitorsStartingWithA() {
        EntityManager em = getEntityManager();
        List<Competitor> competitors = em.createQuery(
                "SELECT c FROM Competitor c WHERE UPPER(c.name) LIKE 'A%' ORDER BY c.name ASC",
                Competitor.class
        ).getResultList();
        em.close();

        return Response.ok(competitors)
                .header("Access-Control-Allow-Origin", "*")
                .build();
    }

    @GET
    @Path("/products")
    public Response getAllProducts() {
        EntityManager em = getEntityManager();
        List<Competitor> competitors = em.createQuery("SELECT c FROM Competitor c", Competitor.class)
                                         .getResultList();
        em.close();

        List<Product> products = competitors.stream()
                                            .map(Competitor::getProduct)
                                            .filter(p -> p != null)
                                            .toList();

        return Response.ok(products)
                .header("Access-Control-Allow-Origin", "*")
                .build();
    }

    @OPTIONS
    public Response cors(@Context HttpHeaders headers) {
        return Response.ok()
                .header("Access-Control-Allow-Origin", "*")
                .header("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS")
                .header("Access-Control-Allow-Headers", "AUTHORIZATION, content-type, accept")
                .build();
    }
}
