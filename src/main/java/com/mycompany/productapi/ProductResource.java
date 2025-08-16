package com.mycompany.productapi;

import com.mycompany.models.Product;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.*;
import java.util.*;

@Path("/products")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ProductResource {

    private static List<Product> products = new ArrayList<>();
    private static int id = 1;

    @GET
    public List<Product> getAll() {
        return products;
    }

    @POST
    public Response add(Product p) {
        p.setId(++id);
        products.add(p);
        return Response.status(Response.Status.CREATED).entity(p).build();
    }

    @PUT
    @Path("{id}")
    public Response update(@PathParam("id") int id, Product p) {
        for (Product prod : products) {
            if (prod.getId() == id) {
                prod.setName(p.getName());
                prod.setPrice(p.getPrice());
                return Response.ok(prod).build();
            }
        }
        return Response.status(Response.Status.NOT_FOUND).build();
    }

    @DELETE
    @Path("{id}")
    public Response delete(@PathParam("id") int id) {
        boolean removed = products.removeIf(p -> p.getId() == id);
        return removed ? Response.noContent().build() : Response.status(Response.Status.NOT_FOUND).build();
    }
}
