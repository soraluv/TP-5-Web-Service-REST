package org.example.resource;
import org.example.model.Product;
import org.example.service.ProductService;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.List;

@Path("/products")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ProductResource {

    private ProductService service = ProductService.getInstance();

    // GET /products — liste tous les produits
    @GET
    public Response getAllProducts() {
        List<Product> products = service.getAllProducts();
        return Response.ok(products).build();
    }

    // GET /products/{id} — récupérer un produit par ID (Question 9)
    @GET
    @Path("/{id}")
    public Response getProductById(@PathParam("id") Long id) {
        Product product = service.getProductById(id);
        if (product == null) {
            return Response.status(Response.Status.NOT_FOUND)
                           .entity("Produit non trouvé avec id: " + id)
                           .build();
        }
        return Response.ok(product).build();
    }

    // POST /products — créer un produit
    @POST
    public Response addProduct(Product product) {
        if (product.getName() == null || product.getName().trim().isEmpty()) {
            return Response.status(Response.Status.BAD_REQUEST)
                           .entity("Le nom du produit est obligatoire")
                           .build();
        }
        Product created = service.addProduct(product);
        return Response.status(Response.Status.CREATED).entity(created).build();
    }

    // PUT /products/{id} — mettre à jour un produit
    @PUT
    @Path("/{id}")
    public Response updateProduct(@PathParam("id") Long id, Product product) {
        Product updated = service.updateProduct(id, product);
        if (updated == null) {
            return Response.status(Response.Status.NOT_FOUND)
                           .entity("Produit non trouvé avec id: " + id)
                           .build();
        }
        return Response.ok(updated).build();
    }

    // DELETE /products/{id} — supprimer un produit
    @DELETE
    @Path("/{id}")
    public Response deleteProduct(@PathParam("id") Long id) {
        boolean deleted = service.deleteProduct(id);
        if (!deleted) {
            return Response.status(Response.Status.NOT_FOUND)
                           .entity("Produit non trouvé avec id: " + id)
                           .build();
        }
        return Response.noContent().build(); // 204 No Content
    }

    // GET /products/search?q=... — rechercher
    @GET
    @Path("/search")
    public Response searchProducts(@QueryParam("q") String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return Response.status(Response.Status.BAD_REQUEST)
                           .entity("Paramètre 'q' requis")
                           .build();
        }
        List<Product> results = service.searchProducts(keyword);
        return Response.ok(results).build();
    }

    // GET /products/count — compter les produits
    @GET
    @Path("/count")
    public Response countProducts() {
        int count = service.countProducts();
        return Response.ok("{\"count\": " + count + "}").build();
    }
}