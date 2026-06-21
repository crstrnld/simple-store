package org.acme.store.resource;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import java.util.List;
import org.acme.store.entity.Customer;
import org.acme.store.repository.CustomerRepository;

@Path("/customers")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class CustomerResource {

    @Inject
    CustomerRepository repository;

    @GET
    public List<Customer> list() {
        return repository.listAll();
    }

    @POST
    public void add(Customer customer) {
        repository.persist(customer);
    }
}
