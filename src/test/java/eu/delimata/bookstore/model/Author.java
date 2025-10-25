package eu.delimata.bookstore.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.net.URI;
import lombok.Builder;

@Builder(toBuilder = true)
public record Author(
    @JsonProperty("id") Integer id,
    @JsonProperty("idBook") Integer idBook,
    @JsonProperty("firstName") String firstName,
    @JsonProperty("lastName") String lastName
) {
}
