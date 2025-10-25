package eu.delimata.bookstore.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.net.URI;
import lombok.Builder;

@Builder(toBuilder = true)
public record User(
    @JsonProperty("id") Integer id,
    @JsonProperty("userName") String userName,
    @JsonProperty("password") String password
) {
}
