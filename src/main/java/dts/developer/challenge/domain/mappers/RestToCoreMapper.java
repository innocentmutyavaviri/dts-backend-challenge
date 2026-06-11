package dts.developer.challenge.domain.mappers;

import dts.developer.challenge.domain.Case;
import dts.developer.challenge.domain.ImmutableCase;
import dts.developer.challenge.domain.Status;
import dts.developer.challenge.dto.CaseRequest;
import java.util.UUID;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RestToCoreMapper {
  public Case toDomain(final CaseRequest caseRequest, final UUID caseNumber) {
    return ImmutableCase.builder()
        .id(caseNumber)
        .title(caseRequest.title())
        .description(caseRequest.description())
        .dueDate(caseRequest.dueDate())
        .status(Status.PENDING)
        .build();
  }
}
