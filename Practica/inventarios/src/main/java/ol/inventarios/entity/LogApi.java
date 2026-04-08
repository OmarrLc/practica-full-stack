package ol.inventarios.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@Builder
public class LogApi{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) 
    Integer idLog;
    String traceId;
    String uri;
    @Lob
    @Column(columnDefinition = "LONGTEXT")
    String requestBody;
    @Lob
    @Column(columnDefinition = "LONGTEXT")
    String responseBody;
    String responseStatus;
    String timeString;

}
