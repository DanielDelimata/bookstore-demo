package eu.delimata.bookstore.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.net.URI;
import lombok.Builder;

@Builder(toBuilder = true)
public record Book(
    @JsonProperty("id") Integer id,
    @JsonProperty("title") String title,
    @JsonProperty("description") String description,
    @JsonProperty("pageCount") Integer pageCount,
    @JsonProperty("excerpt") String excerpt,
    @JsonProperty("publishDate") String publishDate
) {
}
