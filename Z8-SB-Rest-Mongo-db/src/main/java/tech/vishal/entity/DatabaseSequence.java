package tech.vishal.entity;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "sequences")
@Data
public class DatabaseSequence {
    @Id
    private String id;
    private long seq;
}
