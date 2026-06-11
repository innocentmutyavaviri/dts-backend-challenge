package dts.developer.challenge.repository;

import dts.developer.challenge.domain.Case;
import dts.developer.challenge.dto.CaseRequest;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface RepositoryFacade {
  Optional<Case> insertCase(final UUID caseNumber, final CaseRequest caseRequest);

  Optional<Case> existsById(final UUID caseNumber);

  boolean updateCase(final Case caseRequest);

  boolean deleteCase(final UUID caseNumber);

  List<Case> getAllCaseWorks();
}
