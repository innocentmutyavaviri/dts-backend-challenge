package dts.developer.challenge.service;

import dts.developer.challenge.domain.Case;
import dts.developer.challenge.dto.CaseRequest;
import dts.developer.challenge.repository.RepositoryFacade;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.function.Supplier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class CaseService {

  private final RepositoryFacade repositoryFacade;
  private final Supplier<UUID> orderSupplierId;
  private static final Logger LOGGER = LoggerFactory.getLogger(CaseService.class);

  public CaseService(
      final RepositoryFacade repositoryFacade, final Supplier<UUID> orderSupplierId) {
    this.repositoryFacade = repositoryFacade;
    this.orderSupplierId = orderSupplierId;
  }

  public Optional<Case> addCase(final CaseRequest caseRequest) {
    var caseNumber = getId();

    return repositoryFacade.insertCase(caseNumber, caseRequest);
  }

  public Optional<Case> fetchCase(final UUID caseNumber) {
    return repositoryFacade.existsById(caseNumber);
  }

  public boolean updateCaseWork(UUID caseNumber, Case caseWork) {
    var caseWorkToUpdate = repositoryFacade.existsById(caseNumber);

    if (caseWorkToUpdate.isEmpty()) {
      LOGGER.warn("Case Work with case number {} not found!", caseNumber);
      return false;
    }
    return repositoryFacade.updateCase(caseWork);
  }

  private UUID getId() {
    return orderSupplierId.get();
  }

  public boolean deleteCase(UUID caseNumber) {
    var caseWorkToDelete = repositoryFacade.existsById(caseNumber);

    if (caseWorkToDelete.isEmpty()) {
      LOGGER.warn("Case Work with case number {} not found!", caseNumber);
      return false;
    }
    return repositoryFacade.deleteCase(caseNumber);
  }

  public List<Case> getAllCaseWorks() {
    return repositoryFacade.getAllCaseWorks();
  }
}
