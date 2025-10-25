package eu.delimata.bookstore.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.net.URI;
import lombok.Builder;

@Builder(toBuilder = true)
public record Activity(
    @JsonProperty("id") Integer id,
    @JsonProperty("title") String title,
    @JsonProperty("dueDate") String dueDate,
    @JsonProperty("completed") Boolean completed
) {
}
