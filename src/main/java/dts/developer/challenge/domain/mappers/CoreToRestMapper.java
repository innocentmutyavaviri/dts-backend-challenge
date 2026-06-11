package dts.developer.challenge.domain.mappers;

import dts.developer.challenge.domain.Case;
import dts.developer.challenge.dto.CaseWorkerResponse;
import dts.developer.challenge.dto.CaseWorkerResponseBuilder;
import org.springframework.stereotype.Component;

@Component
public class CoreToRestMapper {

  public CaseWorkerResponse toDto(Case caseWork) {
    return new CaseWorkerResponseBuilder()
        .caseNumber(caseWork.id())
        .title(caseWork.title())
        .description(caseWork.description())
        .status(caseWork.status().name())
        .dueDate(caseWork.dueDate().toString())
        .build();
  }
}
